package com.projectForTestMocks;

import com.projectForTestMocks.service.CalculatorServiceImpl;
import com.projectForTestMocks.service.Operations;
import org.junit.Ignore;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.*;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class MockitoApplicationTests {

	@Test
	 public void sumTest() {
		//crear el mock
		Operations mockOperations = mock(Operations.class);


		//definir comportamiento del objeto simulado
		when(mockOperations.sum(2,3)).thenReturn(5);

		// Inyectar el mock en el servicio
		CalculatorServiceImpl calculatorService = new CalculatorServiceImpl(mockOperations);

		// Ejecutar y verificar
		int resultado = calculatorService.calculateSum(2, 3);
		assertEquals(5, resultado);

		// Verificar que el método fue llamado
		verify(mockOperations).sum(2, 3);

	}

	@Mock
	private Operations mockOperations;

	@InjectMocks
	private CalculatorServiceImpl calculatorService;

	@Test
	public void testCalcularSuma() {
		// Definir comportamiento del mock
		when(mockOperations.sum(5, 7)).thenReturn(42);

		// Ejecutar método bajo prueba
		int resultado = calculatorService.calculateSum(5, 7);

		// Verificar resultado
		assertEquals(42, resultado);

		// Verificar que se llamó al método del mock
		verify(mockOperations).sum(5, 7);
}
}
