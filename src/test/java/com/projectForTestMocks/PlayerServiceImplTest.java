package com.projectForTestMocks;

import com.projectForTestMocks.persistence.Player;

import com.projectForTestMocks.persistence.repository.PlayerRepositoryImpl;
import com.projectForTestMocks.service.PlayerServiceImpl;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class PlayerServiceImplTest {

    // creo el mock de la dependencia
    @Mock
    private PlayerRepositoryImpl playerRepository;
    //inyecto el mock en la clase
    @InjectMocks
    private PlayerServiceImpl playerService;

    @Test
    public void testFindAll(){

        //PlayerRepositoryImpl mock = mock(PlayerRepositoryImpl.class);
        //PlayerServiceImpl playerService = new PlayerServiceImpl(mock);

        //defino el comportamiento del mock
        when(playerRepository.findAll()).thenReturn(DataProvider.playerListMock());

        //verifico y ejecuto pruebas con junit
        List<Player> result = playerService.findAll();

        assertFalse(result.isEmpty());
        assertEquals("Kevin",result.get(0).getName());
        assertEquals("BARCA",result.get(0).getTeam());

        //verifico que se llamo al metodo del mock
        verify(playerRepository).findAll();

    }
    @Test
    public void testFindById(){
        Long id = 1L;
        when(playerRepository.findById(id)).thenReturn(DataProvider.playerMock(id));
        Player player = playerService.findById(id);

        assertNotNull(player);
        assertEquals("Kevin",player.getName());
        assertEquals("BARCA",player.getTeam());

        verify(playerRepository).findById(anyLong());
    }

    //para metodos que retornan nulo
    @Test
    public void testSavePlayer(){
        Player player = DataProvider.newPlayer();

        playerService.savePlayer(player);

        // toma los datos de la clase DTO que especifiques previamente mandando el objeto al servicio claro
        ArgumentCaptor<Player> playerArgumentCaptor = ArgumentCaptor.forClass(Player.class);


        verify(playerRepository).savePlayer(any(Player.class));
        verify(playerRepository).savePlayer(playerArgumentCaptor.capture());

        assertEquals(Long.valueOf(5), playerArgumentCaptor.getValue().getId());
        assertEquals("Freya",playerArgumentCaptor.getValue().getName());

    }

    @Test
    public void testDeleteById(){
        Long id = 1L;

        playerService.deleteById(id);
        ArgumentCaptor<Long> argumentCaptor = ArgumentCaptor.forClass(Long.class);

        verify(playerRepository).deleteById(anyLong());
        verify(playerRepository).deleteById(argumentCaptor.capture());

        assertEquals(1L,argumentCaptor.getValue().longValue());

    }

    @Test
    public void testTest(){
        Long id = 1L;

        playerService.deleteById(id);

        ArgumentCaptor<Long> argumentCaptor = ArgumentCaptor.forClass(Long.class);

        verify(playerRepository).deleteById(anyLong());
        verify(playerRepository).deleteById(argumentCaptor.capture());


        assertNotNull(id);
        assertEquals(1L,argumentCaptor.getValue().longValue());

    }
}
