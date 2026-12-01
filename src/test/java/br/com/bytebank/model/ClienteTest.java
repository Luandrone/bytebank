package br.com.bytebank.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class ClienteTest {
      @Test 
      public void deveCriarClienteComDadosNoFormatoEsperado(){
            Cliente cliente = new Cliente("Luan", 31, "12345678901");

            assertEquals("Luan", cliente.getNome());
            assertEquals(31, cliente.getIdade());
            assertEquals("12345678901", cliente.getCpf());
      }

      @Test 
      public void deveRejeitarClienteComNomeNulo(){
                  assertThrows(IllegalArgumentException.class, () ->{
                        new Cliente(null, 31, "12345678901");
                  });
      }

      @Test 
      public void deveRejeitarClienteComNomeEmBranco(){
            assertThrows(IllegalArgumentException.class, () -> {
                  new Cliente("     ", 31, "12345678901");
            });
      }

      @Test 
      public void deveRejeitarClienteComIdadeZero(){
            assertThrows(IllegalArgumentException.class, () -> {
                  new Cliente("Luan", 0, "12345678901");
            });
      }

      @Test 
      public void deveRejeitarClienteComIdadeNegativa(){
            assertThrows(IllegalArgumentException.class, () -> {
                  new Cliente("Luan", -5, "12345678901");
            });
      }

      @Test 
      public void deveRejeitarClienteComCpfNulo(){
            assertThrows(IllegalArgumentException.class, () -> {
                  new Cliente("Luan", 31, null);
            });
      }

      @Test 
      public void deveRejeitarClienteComCpfEmBranco(){
            assertThrows(IllegalArgumentException.class, () -> {
                  new Cliente("Luan", 31, "       ");
            });
      }
      
      @Test 
      public void deveRejeitarCpfComMenosDeOnzeDigitos(){
            assertThrows(IllegalArgumentException.class, () -> {
                  new Cliente("Luan", 31, "1234567890");
            });
      }

      @Test
      public void deveRejeitarCpfComCaracteresNaoNumericos(){
            assertThrows(IllegalArgumentException.class, () -> {
                  new Cliente("Luan", 31, "1234567890A");
            });
      }

      @Test 
      public void deveRejeitarCpfComMaisDeOnzeDigitos(){
            assertThrows(IllegalArgumentException.class, () -> {
                  new Cliente("Luan", 31, "123456789012");
            });
      }
}
