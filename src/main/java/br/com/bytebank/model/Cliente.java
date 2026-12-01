package br.com.bytebank.model;

public class Cliente {
      private String nome;
      private int idade;
      private String cpf;

      public Cliente (String nome, int idade, String cpf){

            if (nome == null || nome.isBlank()){
                  throw new IllegalArgumentException("Nome inválido");
            }

            if (idade <= 0){
                  throw new IllegalArgumentException("Idade inválida");
            }

            if (cpf == null || cpf.isBlank()){
                  throw new IllegalArgumentException("CPF inválido");
            }
            
            if (!cpf.matches("\\d{11}") ){
                  throw new IllegalArgumentException("CPF inválido");
            }

            this.nome = nome;
            this.idade = idade;
            this.cpf = cpf;
      }

      public String getNome(){
            return this.nome;
      }

      public int getIdade(){
            return this.idade;
      }

      public String getCpf(){
            return this.cpf;
      }
}
