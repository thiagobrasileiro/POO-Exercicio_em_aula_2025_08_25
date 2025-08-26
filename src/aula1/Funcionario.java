package aula1;

import java.util.Scanner;

public class Funcionario {
    private String nome;
    private String matricula;
    private String turno;
    private double salarioBase;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }



    public void imprimirDados(){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Digite o seu nome: ");
        setNome(scanner.next());
        System.out.println("Digite sua matricula: ");
        setMatricula(scanner.next());
        System.out.println("Digite seu turno: " +
                "Manhã;" +
                "Tarde;" +
                "Noite.");
        setTurno(scanner.next());
        System.out.println("Digite seu salario: ");
        setSalarioBase(scanner.nextDouble());



    }
    public void calculo(){
        if (turno.equalsIgnoreCase("noite"));
        System.out.println("salario: ");
        salarioBase = salarioBase*1.2;
    }
    @Override
    public String toString() {
        return "Funcionario{" +
                "nome='" + nome + '\'' +
                ", matricula='" + matricula + '\'' +
                ", turno='" + turno + '\'' +
                ", salarioBase=" + salarioBase +
                '}';
    }
}

