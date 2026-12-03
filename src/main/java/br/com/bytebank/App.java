package br.com.bytebank;

import java.math.BigDecimal;

import br.com.bytebank.model.Cliente;
import br.com.bytebank.model.Conta;
import br.com.bytebank.model.ContaCorrente;
import br.com.bytebank.model.ContaPoupanca;

public class App {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Luan", 31, "12345678901");
        Conta conta = new ContaCorrente(1L, cliente, new BigDecimal("100.00"));
        System.out.println(conta.getSaldo());

        try {
            conta.depositar(new BigDecimal("0.00"));
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println(conta.getSaldo());

        Conta conta2 = new ContaPoupanca(2L, cliente, new BigDecimal("100.00"));

        try {
            conta2.sacar(new BigDecimal("150.00"));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        
        System.out.println(conta2.getSaldo());

        System.out.println(conta.getTipo());
        System.out.println(conta2.getTipo());

       
    }
}
