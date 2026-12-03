package br.com.bytebank.model;

import java.math.BigDecimal;

public class ContaCorrente extends Conta {
      public ContaCorrente(Long id, Cliente cliente, BigDecimal saldo) {
            super(id, cliente, saldo);
      }

      @Override 
      public String getTipo(){
            return "Conta Corrente";
      }
}
