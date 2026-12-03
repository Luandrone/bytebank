package br.com.bytebank.model;

import java.math.BigDecimal;

public class ContaPoupanca extends Conta {
      public ContaPoupanca(Long id, Cliente cliente, BigDecimal saldo){
            super(id, cliente, saldo);
      }

      @Override 
      public String getTipo(){
            return "Conta Poupança";
      }
}
