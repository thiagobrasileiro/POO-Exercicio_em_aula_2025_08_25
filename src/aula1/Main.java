package aula1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
//        String titular1;//"thiago"
//        Conta conta;
//        //construir conta
//        conta = new Conta();
//        //setter
//        conta.setNumero(01);
//        conta.setTitular("Thiago");
//        conta.setSaldo(1100000);
//        conta.imprimirDados();
//
//        // criar conta2
//        //pedir pro usuario digitar os dados
//
//
//        String titular2;
//        Conta conta2;
//
//        conta2 = new Conta();
//        System.out.println("Digite o número da conta:");
//        conta2.setNumero(scanner.nextInt());
//        System.out.println("Digite o nome do titular da conta:");
//        conta2.setTitular(scanner.next());
//
//        conta2.setSaldo(0);
//
//        conta2.depositar();
//
//        conta2.sacar();
//
//        conta2.imprimirDados();

//        Cliente cliente;
//        cliente = new Cliente();
//        cliente.formulario();
//        System.out.println(cliente.toString());

        Funcionario funcionario;
        funcionario=new Funcionario();
        funcionario.imprimirDados();
        funcionario.calculo();
        System.out.println(funcionario.toString());

//       Maquina maquina;
//        maquina= new Maquina();
//        maquina.yesOrNo();
//        maquina.calculo();
//        System.out.println(maquina.toString());
    }
}
