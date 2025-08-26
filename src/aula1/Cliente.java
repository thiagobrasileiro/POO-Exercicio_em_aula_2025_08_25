package aula1;

import java.util.Date;
import java.util.Scanner;

//deixar tudo private e criar os getters e setter
//Criar um obejeto cliente no main
public class Cliente {

    private String nome;
    private String cpf;
    private String telefone;
    private String dataNascimento;
    private String email;
    private String senha;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public void formulario(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o seu nome:");
        setNome(scanner.next());
        System.out.println("Digite seu cpf:");
        setCpf(scanner.next());
        System.out.println("Digite o seu telefone:");
        setTelefone(scanner.next());
        System.out.println("Digite a sua data de nascimento:");
        setDataNascimento(scanner.next());
        System.out.println("Digite o seu email:");
        setEmail(scanner.next());
        System.out.println("Digite sua senha:");
        setSenha(scanner.next());
    }

    @Override
    public String toString() {
          return "Cliente{" +
                 "nome='" + nome + '\'' +
                 ", cpf='" + cpf + '\'' +
                 ", telefone='" + telefone + '\'' +
                 ", dataNascimento='" + dataNascimento + '\'' +
                 ", email='" + email + '\'' +
                 ", senha='" + senha + '\'' +
                 '}';
    }
}
