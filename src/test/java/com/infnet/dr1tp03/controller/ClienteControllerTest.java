package com.infnet.dr1tp03.controller;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.infnet.dr1tp03.model.Cliente;
import com.infnet.dr1tp03.service.ClienteService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

class ClienteControllerTest {

    @Mock
    private ClienteService clienteService;

    @InjectMocks
    private ClienteController clienteController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void deveRetornarListaDeClientes() {
        Cliente c1 = new Cliente(1L, "Pedro", "48999991111", "pedro@gmail.com");
        Cliente c2 = new Cliente(1L, "Joao", "4888881111", "joao@gmail.com");

        when(clienteService.getAll()).thenReturn(Arrays.asList(c1, c2));

        List<Cliente> resultado = clienteController.getAll().getBody();

        assertEquals(2, resultado.size());
        assertEquals("Pedro", resultado.get(0).getNome());
        verify(clienteService, times(1)).getAll();

    }
}