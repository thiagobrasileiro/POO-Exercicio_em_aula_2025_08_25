package aula1;

import java.util.Scanner;

public class Maquina {
    private double cpcdMaximaDeHoraTrabalhada = 100;
    private String status = "desligada";
    private double horasTrabalhadas;

    public double getCpcdMaximaDeHoraTrabalhada() {
        return cpcdMaximaDeHoraTrabalhada;
    }

    public void setCpcdMaximaDeHoraTrabalhada(double cpcdMaximaDeHoraTrabalhada) {
        this.cpcdMaximaDeHoraTrabalhada = cpcdMaximaDeHoraTrabalhada;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(double horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public void yesOrNo() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite se você quer ligar ou delisgar a maquina:   " +
                "1)Ligar      " +
                "2)Desligar ");
        setStatus(scanner.next());
        System.out.println("Digite quantas horas a maquina trabalhou no dia: ");
        setHorasTrabalhadas(scanner.nextDouble());
    }

    public void calculo() {
        if (status.equals("2")) {
            System.out.println("maquina desligada");
            cpcdMaximaDeHoraTrabalhada = cpcdMaximaDeHoraTrabalhada * horasTrabalhadas;

        } else if (status.equals("1")) {
            System.out.println("Maquina ligada");
        }
    }

    @Override
    public String toString() {
        return "Maquina{" +
                "cpcdMaximaDeHoraTrabalhada=" + cpcdMaximaDeHoraTrabalhada +
                ", status='" + status + '\'' +
                ", horasTrabalhadas=" + horasTrabalhadas +
                '}';
    }
}
