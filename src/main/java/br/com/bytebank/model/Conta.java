package br.com.bytebank.model;
import java.math.BigDecimal;

public abstract class Conta {
      private Long id;
      private Cliente cliente;
      private BigDecimal saldo;

      public Conta(Long id, Cliente cliente, BigDecimal saldo) {
            if (cliente == null){
                  throw new IllegalArgumentException("Cliente obrigatório");
            }

            if (saldo == null || saldo.compareTo(BigDecimal.ZERO) < 0){
                  throw new IllegalArgumentException("O valor digitado não pode ser menor que zero ou vazio");
            }

            this.id = id;
            this.cliente = cliente;
            this.saldo = saldo;
            
      }

      public BigDecimal getSaldo() {
            return this.saldo;
      }

      public void depositar(BigDecimal valor) {
            if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0){
                  throw new IllegalArgumentException("O valor não pode ser menor ou igual a zero");
            }
            
            this.saldo = this.saldo.add(valor);
            
            
      }

      public void sacar(BigDecimal valor) {
            if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0){
                  throw new IllegalArgumentException("O valor não pode ser menor ou igual a zero");
            }

            if (this.saldo.compareTo(valor) < 0){
                  throw new IllegalArgumentException("O valor não pode ser maior que o saldo");
            }

             
            this.saldo = this.saldo.subtract(valor);
            
      }

      public void transferir(BigDecimal valor, Conta conta){
            if (conta == null) {
                  throw new IllegalArgumentException("Conta destino obrigatória");
            }

            if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0){
                  throw new IllegalArgumentException("O valor não pode ser menor ou igual a zero");
            }

            this.sacar(valor);
            conta.depositar(valor);
      }

      public abstract String getTipo();
}
