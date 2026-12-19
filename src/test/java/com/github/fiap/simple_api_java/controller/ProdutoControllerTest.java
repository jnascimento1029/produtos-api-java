package com.github.fiap.simple_api_java.controller;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.github.fiap.simple_api_java.model.Produto;
import com.github.fiap.simple_api_java.service.ProdutoService;

@WebMvcTest
public class ProdutoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProdutoService service;

    @DisplayName("test create produto")
    @Test
    void testGivenNewProduto_whenCreate_thenSavedProduto() throws Exception {
        given(service.saveOrUpdate(any(Produto.class)))
            .willAnswer(invocation -> invocation.getArguments()[0]);

        mockMvc.perform(MockMvcRequestBuilders.post("/produtos")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nome\":\"Maçã\"}"))
            .andExpect(status().isOk());
    }

    @DisplayName("test update produto inexistente")
    @Test
    void testGivenInvalidId_whenUpdate_thenNotFound() throws Exception {
        given(service.existsById(999L)).willReturn(false);

        mockMvc.perform(MockMvcRequestBuilders.put("/produtos/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nome\":\"Maçã\"}"))
            .andExpect(status().isNotFound());
    }
}