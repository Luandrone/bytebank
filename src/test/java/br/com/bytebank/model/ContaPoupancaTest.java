package br.com.bytebank.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class ContaPoupancaTest {
      @Test 
      public void devePermitirDepositoEmContaPoupanca(){
           Cliente cliente = new Cliente("Luan", 31, "12345678901");
           ContaPoupanca contaPoupanca = new ContaPoupanca(1L, cliente, new BigDecimal("100.00")); 

           contaPoupanca.depositar(new BigDecimal("50.00"));

           assertEquals(new BigDecimal("150.00"), contaPoupanca.getSaldo());
      }

      @Test 
      public void devePermitirSaqueEmContaPoupanca(){
            Cliente cliente = new Cliente("Luan", 31, "12345678901");
            ContaPoupanca contaPoupanca = new ContaPoupanca(1L, cliente, new BigDecimal("100.00")); 

            contaPoupanca.sacar(new BigDecimal("30.00"));

            assertEquals(new BigDecimal("70.00"), contaPoupanca.getSaldo());
      }

      @Test 
      public void deveRetornarTipoContaPoupanca(){
            Cliente cliente = new Cliente("Luan", 31, "12345678901");
            ContaPoupanca contaPoupanca = new ContaPoupanca(1L, cliente, new BigDecimal("100.00")); 

            assertEquals("Conta Poupança", contaPoupanca.getTipo());

      }
}
