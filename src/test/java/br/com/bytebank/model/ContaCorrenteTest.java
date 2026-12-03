package br.com.bytebank.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class ContaCorrenteTest {
      @Test 
      public void devePermitirDepositoEmContaCorrente(){
      Cliente cliente = new Cliente("Luan", 31, "12345678901");
      ContaCorrente contaCorrente = new ContaCorrente(1L, cliente, new BigDecimal("100.00"));

            contaCorrente.depositar(new BigDecimal("50.00"));

            assertEquals(new BigDecimal("150.00"), contaCorrente.getSaldo());
      }

      @Test 
      public void devePermitirSaqueEmContaCorrente(){
      Cliente cliente = new Cliente("Luan", 31, "12345678901");
      ContaCorrente contaCorrente = new ContaCorrente(1L, cliente, new BigDecimal("100.00"));
            contaCorrente.sacar(new BigDecimal("30.00"));

            assertEquals(new BigDecimal("70.00"), contaCorrente.getSaldo());
      }

      @Test 
      public void deveTransferirValorParaContaPoupanca(){
            Cliente cliente = new Cliente("Luan", 31, "12345678901");
            ContaCorrente contaCorrente = new ContaCorrente(1L, cliente, new BigDecimal("200.00"));
            ContaPoupanca contaPoupanca = new ContaPoupanca(2L, cliente, new BigDecimal("100.00"));

            contaCorrente.transferir(new BigDecimal("50.00"), contaPoupanca);

            assertEquals(new BigDecimal("150.00"), contaCorrente.getSaldo());
            assertEquals(new BigDecimal("150.00"), contaPoupanca.getSaldo());
      }

      @Test 
      public void deveNegarTransferenciaQuandoSaldoForInsuficiente(){
            Cliente cliente = new Cliente("Luan", 31, "12345678901");
            ContaCorrente contaCorrente = new ContaCorrente(1L, cliente, new BigDecimal("100.00"));
            ContaPoupanca contaPoupanca = new ContaPoupanca(2L, cliente, new BigDecimal("50.00"));

            assertThrows(IllegalArgumentException.class, () -> {
                  contaCorrente.transferir(new BigDecimal("150.00"), contaPoupanca);
            });

            assertEquals(new BigDecimal("100.00"), contaCorrente.getSaldo());
            assertEquals(new BigDecimal("50.00"), contaPoupanca.getSaldo());
      }

      @Test 
      public void deveRejeitarTransferenciaSemContaDestino(){
            Cliente cliente = new Cliente("Luan", 31, "12345678901");
            ContaCorrente contaCorrente = new ContaCorrente(1L, cliente, new BigDecimal("100.00"));
            
            assertThrows(IllegalArgumentException.class, () -> {
                  contaCorrente.transferir(new BigDecimal("50.00"), null);
            });

            assertEquals(new BigDecimal("100.00"), contaCorrente.getSaldo());

      }

      @Test 
      public void deveRejeitarTransferenciaComValorZero(){
            Cliente cliente = new Cliente("Luan", 31, "12345678901");
            ContaCorrente contaCorrente = new ContaCorrente(1L, cliente, new BigDecimal("100.00"));
            ContaPoupanca contaPoupanca = new ContaPoupanca(2L, cliente, new BigDecimal("50.00"));

            assertThrows(IllegalArgumentException.class, () -> {
                  contaCorrente.transferir(new BigDecimal("0.00"), contaPoupanca);
            });

            assertEquals(new BigDecimal("100.00"), contaCorrente.getSaldo());
            assertEquals(new BigDecimal("50.00"), contaPoupanca.getSaldo());
      }

      @Test 
      public void deveRejeitarTransferenciaComValorNegativo(){
            Cliente cliente = new Cliente("Luan", 31, "12345678901");
            ContaCorrente contaCorrente = new ContaCorrente(1L, cliente, new BigDecimal("100.00"));
            ContaPoupanca contaPoupanca = new ContaPoupanca(2L, cliente, new BigDecimal("50.00"));

            assertThrows(IllegalArgumentException.class, () -> {
                  contaCorrente.transferir(new BigDecimal("-50.00"), contaPoupanca);
            });

            assertEquals(new BigDecimal("100.00"), contaCorrente.getSaldo());
            assertEquals(new BigDecimal("50.00"), contaPoupanca.getSaldo());
      }

      @Test 
      public void deveRejeitarTransferenciaComValorNulo(){
            Cliente cliente = new Cliente("Luan", 31, "12345678901");
            ContaCorrente contaCorrente = new ContaCorrente(1L, cliente, new BigDecimal("100.00"));
            ContaPoupanca contaPoupanca = new ContaPoupanca(2L, cliente, new BigDecimal("50.00"));

            assertThrows(IllegalArgumentException.class, () -> {
                  contaCorrente.transferir(null, contaPoupanca);
            });

            assertEquals(new BigDecimal("100.00"), contaCorrente.getSaldo());
            assertEquals(new BigDecimal("50.00"), contaPoupanca.getSaldo());
      }

      @Test 
      public void deveRetornarTipoContaCorrente(){
            Cliente cliente = new Cliente("Luan", 31, "12345678901");
            ContaCorrente contaCorrente = new ContaCorrente(1L, cliente, new BigDecimal("100.00"));

            assertEquals("Conta Corrente", contaCorrente.getTipo());
      }
}
