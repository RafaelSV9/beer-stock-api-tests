package com.rafaelsv9.beerstock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class BeerServiceTest {

    @Mock
    private BeerRepository repository;

    @InjectMocks
    private BeerService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldCreateBeerSuccessfully() {
        Beer beer = new Beer(1L, "Heineken", "Heineken", 50, 10);
        when(repository.save(any(Beer.class))).thenReturn(beer);

        Beer created = service.createBeer(beer);

        assertEquals("Heineken", created.getName());
        verify(repository, times(1)).save(any(Beer.class));
    }
}