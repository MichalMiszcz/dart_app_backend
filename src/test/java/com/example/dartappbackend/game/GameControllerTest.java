package com.example.dartappbackend.game;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class GameControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private String createGame() throws Exception {
        String response = mockMvc.perform(post("/api/games")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"numberOfPlayers":2, "startingScore":101, "legsToWinSet":1, "setsToWinMatch":1}
                        """))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        return JsonPath.read(response, "$.id");
    }

    private ResultActions submitThrow(String id, int points) throws Exception {
        return mockMvc.perform(post("/api/games/" + id + "/throws")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"points\":" + points + "}"));
    }


    @Test
    void throwSubtractsPoints() throws Exception {
        String id = createGame();

        submitThrow(id, 60)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.players[0].remaining").value(41));
    }

    @Test
    void throwAfterEnd() throws Exception {
        String id = createGame();

        submitThrow(id, 60)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.players[0].remaining").value(41))
                .andExpect(jsonPath("$.winnerId").isEmpty());

        submitThrow(id, 41)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.players[0].remaining").value(101))
                .andExpect(jsonPath("$.players[0].sets").value(1))
                .andExpect(jsonPath("$.matchFinished").value(true))
                .andExpect(jsonPath("$.winnerId").value(0));

        submitThrow(id, 1)
                .andExpect(status().isConflict());
    }

    @Test
    void secondPlayerWins() throws Exception {
        String id = createGame();

        submitThrow(id, 60)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.players[0].remaining").value(41))
                .andExpect(jsonPath("$.winnerId").isEmpty());

        submitThrow(id, 1)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.players[0].remaining").value(40))
                .andExpect(jsonPath("$.matchFinished").value(false))
                .andExpect(jsonPath("$.winnerId").isEmpty());

        submitThrow(id, 1)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.players[0].remaining").value(39))
                .andExpect(jsonPath("$.matchFinished").value(false))
                .andExpect(jsonPath("$.winnerId").isEmpty());

        submitThrow(id, 41)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.players[1].remaining").value(60))
                .andExpect(jsonPath("$.matchFinished").value(false))
                .andExpect(jsonPath("$.winnerId").isEmpty());

        submitThrow(id, 60)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.players[1].remaining").value(101))
                .andExpect(jsonPath("$.matchFinished").value(true))
                .andExpect(jsonPath("$.winnerId").value(1));
    }

    @Test
    void invalidThrow() throws Exception {
        String id = createGame();

        submitThrow(id, 61)
                .andExpect(status().isBadRequest());
    }

    @Test
    void unknownGameReturns404() throws Exception {
        mockMvc.perform(get("/api/games/abc"))
                .andExpect(status().isNotFound());
    }

    @Test
    void checkExistingGame() throws Exception {
        String id = createGame();

        mockMvc.perform(get("/api/games/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.players[0].remaining").value(101))
                .andExpect(jsonPath("$.players[1].remaining").value(101));
    }

    @Test
    void checkInvalidGame() throws Exception {
        mockMvc.perform(post("/api/games")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"numberOfPlayers":0, "startingScore":101, "legsToWinSet":1, "setsToWinMatch":1}
                                """))
                        .andExpect(status().isBadRequest());
    }
}
