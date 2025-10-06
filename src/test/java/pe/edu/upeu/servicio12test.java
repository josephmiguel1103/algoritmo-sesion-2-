package pe.edu.upeu;

import org.junit.jupiter.api.*;
import org.mockito.Mockito;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class servicio12test {

    @Order(1)
    @Test
    void testSubirEscalerasMockSimple() {
        Algoritmos12 mockAlgoritmo = Mockito.mock(Algoritmos12.class);
        Mockito.when(mockAlgoritmo.subirEscaleras(5)).thenReturn(8);
        int resultado = mockAlgoritmo.subirEscaleras(5);
        Assertions.assertEquals(8, resultado);
        Mockito.verify(mockAlgoritmo, Mockito.times(1)).subirEscaleras(5);
    }

    @Order(2)
    @Test
    void testSubirEscalerasVariosCasosMock() {
        Algoritmos12 mockAlgoritmo = Mockito.mock(Algoritmos12.class);
        Mockito.when(mockAlgoritmo.subirEscaleras(1)).thenReturn(1);
        Mockito.when(mockAlgoritmo.subirEscaleras(3)).thenReturn(3);
        Mockito.when(mockAlgoritmo.subirEscaleras(5)).thenReturn(8);
        Assertions.assertEquals(1, mockAlgoritmo.subirEscaleras(1));
        Assertions.assertEquals(3, mockAlgoritmo.subirEscaleras(3));
        Assertions.assertEquals(8, mockAlgoritmo.subirEscaleras(5));
        Mockito.verify(mockAlgoritmo, Mockito.times(3)).subirEscaleras(Mockito.anyInt());
    }

    @Order(3)
    @Test
    void testSubirEscalerasSpy() {
        Algoritmos12 spyAlgoritmo = Mockito.spy(new Algoritmos12());

        int resultadoReal = spyAlgoritmo.subirEscaleras(4);
        Assertions.assertEquals(5, resultadoReal);

        Mockito.when(spyAlgoritmo.subirEscaleras(3)).thenReturn(100);
        Assertions.assertEquals(100, spyAlgoritmo.subirEscaleras(3));
        Assertions.assertEquals(5, spyAlgoritmo.subirEscaleras(4));


        Mockito.verify(spyAlgoritmo, Mockito.times(2)).subirEscaleras(4);
        Mockito.verify(spyAlgoritmo, Mockito.times(1)).subirEscaleras(3);
    }


    @Order(4)
    @Test
    void testSubirEscalerasVerificacion() {
        Algoritmos12 mockAlgoritmo = Mockito.mock(Algoritmos12.class);
        mockAlgoritmo.subirEscaleras(2);
        mockAlgoritmo.subirEscaleras(5);
        Mockito.verify(mockAlgoritmo).subirEscaleras(2);
        Mockito.verify(mockAlgoritmo).subirEscaleras(5);
        Mockito.verify(mockAlgoritmo, Mockito.never()).subirEscaleras(10);
    }
}
