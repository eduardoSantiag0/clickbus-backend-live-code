package br.com.clickbus.challenge.service;

import br.com.clickbus.challenge.entity.Place;
import br.com.clickbus.challenge.repository.PlaceRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PlaceServiceFindAllTest {

    private List<Place> places = new ArrayList<>();

    @Mock
    private PlaceRepository repository;

    @InjectMocks
    private PlaceService placeService;

    @BeforeEach
    void setup() {
        Place place1 = new Place(
                "Terminal Rodoviário do Tietê",
                "terminal-rodoviario-do-tiete",
                "São Paulo",
                "SP"
        );

        Place place2 = new Place(
                "Rodoviária Novo Rio",
                "rodoviaria-novo-rio",
                "Rio de Janeiro",
                "RJ"
        );

        Place place3 = new Place(
                "Estação Rodoviária de Belo Horizonte",
                "estacao-rodoviaria-de-belo-horizonte",
                "Belo Horizonte",
                "MG"
        );

        places = new ArrayList<>(Arrays.asList(place1, place2, place3));

    }

    @Test
    void quandoChamado_DeveRetornarTodosOsPlaces() {
        when(repository.findAll()).thenReturn(places);

        List<Place> actualList = placeService.findAll();

        Assertions.assertEquals(actualList, places);
        Assertions.assertSame(places.size(), actualList.size());

    }

    @Test
    void quandoNaoExisteNenhumPlace_DeveRetornarListaVazia() {
        when(repository.findAll()).thenReturn(new ArrayList<>());

        List<Place> emptyList = placeService.findAll();

        Assertions.assertTrue(emptyList.isEmpty());
    }

    @Test
    void quandoPossuiUmElemento_DeveRetornarListaComUmElemento() {
        when(repository.findAll()).thenReturn(new ArrayList<>(Arrays.asList(new Place(
                "Estação Rodoviária de Belo Horizonte",
                "estacao-rodoviaria-de-belo-horizonte","Belo Horizonte","MG"))));

        List<Place> actualList = placeService.findAll();
        Assertions.assertEquals(1, actualList.size());
    }

    @Test
    void deveChamarRepositorioFindAllUmaVez() {

        placeService.findAll();

        verify(repository, times(1)).findAll();
    }


}