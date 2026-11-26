package rpg.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class HeroControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void nameFilterReturnsRobin() throws Exception {
        mockMvc.perform(get("/heroes?name=robin"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].role").value("archer"));
    }

    @Test
    void unknownNameReturns404() throws Exception {
        mockMvc.perform(get("/heroes?name=gimli"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Aucun héros ne correspond à votre recherche"));
    }

    @Test
    void roleFilterReturnsTheMages() throws Exception {
        mockMvc.perform(get("/heroes?role=mage"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }
}
