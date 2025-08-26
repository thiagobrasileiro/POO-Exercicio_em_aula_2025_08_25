package aula1;

import java.util.Scanner;

// servir de molde
public class Conta {
    private int numero;
     private String titular;
     private double saldo;
//getter- pegar o conteúdo da variável


    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getNumero() {
        return numero;
    }
    //Setter - setar o conteúdo,atribuir,declarar,informar.

    public void setNumero(int numero){
        this.numero = numero;
    }

    //métodos ou funções da conta
    public void imprimirDados(){
        System.out.println("*** Dados da Conta ***");
        System.out.println("número da conta: "+ this.numero);
        System.out.println("Nome do Titular: "+ this.titular);
        System.out.println("Saldo: "+ this.saldo);
    }
    public void sacar(){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Qual o valor você deseja sacar: ");
        double valorSaque= scanner.nextDouble();
        if (valorSaque > this.saldo) {
            System.out.println("Valor de saque inválido");
        } else if (valorSaque <= this.saldo) {
            this.saldo -=valorSaque;
            System.out.println("Saldo atual:" + this.saldo);
        }
    }
    public void depositar(){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Digite um valor para depositar?");
        double valorDeposito= scanner.nextDouble();
        this.saldo += valorDeposito;
        System.out.println("Saldo atual: "+ this.saldo);


    }
}
