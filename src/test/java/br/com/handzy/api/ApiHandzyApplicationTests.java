package br.com.handzy.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ApiHandzyApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void fluxoCompletoCrudClientesProdutosEPedidos() throws Exception {
        // 1. Criar cliente
        mockMvc.perform(post("/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Evandro Batista da Silva 5156801\",\"clienteDesde\":\"2026-11-29\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.nome").value("Evandro Batista da Silva 5156801"));

        // 2. Criar produto
        mockMvc.perform(post("/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Gestão de Tráfego Pago - Google e Meta Ads\",\"preco\":2500.00,\"estoque\":true}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.nome").value("Gestão de Tráfego Pago - Google e Meta Ads"));

        // 3. Criar pedido
        mockMvc.perform(post("/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"clienteId\":1,\"produtoId\":1,\"quantidade\":3}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.quantidade").value(3));

        // 4. Listar todos
        mockMvc.perform(get("/clientes")).andExpect(status().isOk()).andExpect(jsonPath("$[0].nome").value("Evandro Batista da Silva 5156801"));
        mockMvc.perform(get("/produtos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].estoque").value(true));
        mockMvc.perform(get("/pedidos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].quantidade").value(3));

        // 5. Consultar por ID
        mockMvc.perform(get("/clientes/1")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
        mockMvc.perform(get("/produtos/1")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
        mockMvc.perform(get("/pedidos/1")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));

        // 6. Atualizar (PUT)
        mockMvc.perform(put("/pedidos/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"clienteId\":1,\"produtoId\":1,\"quantidade\":6}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quantidade").value(6));

        // 7. Deletar e confirmar 404 após remoção
        mockMvc.perform(delete("/pedidos/1")).andExpect(status().isNoContent());
        mockMvc.perform(get("/pedidos/1")).andExpect(status().isNotFound());
        mockMvc.perform(delete("/produtos/1")).andExpect(status().isNoContent());
        mockMvc.perform(delete("/clientes/1")).andExpect(status().isNoContent());
    }
}
