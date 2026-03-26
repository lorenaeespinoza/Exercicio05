package Exercicios;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Veiculo[] veiculo = new Veiculo[5];
    static int indexVeiculo;
    static Registro[] registro = new Registro[10];
    static int indexRegisro;

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("#### Estacionamento ParkEasy ####");
            System.out.println("#### [1] Entrada do veículo ####");
            System.out.println("#### [2] Saída do veículo ####");
            System.out.println("#### [3] veículos estacionados ####");
            System.out.println("#### [4] Imprimir a receita ####");
            System.out.println("#### [5] Finalizar ####");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> registrarEntrada();
                case 2 -> registrarSaida();
                case 3 -> imprimirEstacionados();
                case 4 -> imprimirReceita ();
                case 5 -> System.out.println("Park Easy agradece");
            }
        } while (opcao != 5);
    }

    private static void imprimirReceita() {
        double valor = 0;
        for (int i =0; i< indexRegisro; i++){
            if (registro[i].horaSaida != null){
                valor += registro[i].calcularValor();
            }
        }
        System.out.println("Valor total R$ "+valor);
    }

    private static void registrarSaida() {
        String horaSaida;
        double valor;
        Registro registro = pesquisarRegistro();
        if (registro!= null){
            System.out.println("Hora de saída (hh:mm) -->");
            horaSaida = sc.next();
            registro.horaEntrada=horaSaida;
            valor = registro.calcularValor();
            System.out.println("Valor total a pagar R$ -->" +valor);
        }
    }

    private static Registro pesquisarRegistro() {
        String placa;
        System.out.println("Pesquisar placa -->");
        placa = sc.next().toUpperCase(); //Para a palavra ficar maíuscula
        for (int i = 0; i < indexRegisro; i++) {
            if (registro[i].veiculo.placa.equals(placa)){
                return registro[i];
            }
        }

        System.out.println("Placa não encontrada");
        return null;
    }

    private static void imprimirEstacionados() {
        for (int i = 0; i < indexRegisro; i++) {
            if (registro[i].horaSaida == null){
                System.out.println(registro[i].veiculo.placa);
            }
        }
    }

    private static void registrarEntrada() {
        String nome;
        String marca, modelo, placa;
        long cpf;
        String horaDeEntrada;

        Veiculo veiculoEncontrado = pesquisar();

        if (veiculoEncontrado == null) {
            System.out.println("Nome do proprietário --> ");
            nome = sc.next();
            System.out.println("CPF -->");
            cpf = sc.nextLong();
            System.out.println("Marca -->");
            marca = sc.next();
            System.out.println("Placa -->");
            placa = sc.next().toUpperCase();
            System.out.println("Modelo -->");
            modelo = sc.next();

            Proprietario proprietario = new Proprietario(nome, cpf);

            veiculo[indexVeiculo++] = new Veiculo(placa, modelo, marca, proprietario);

            veiculoEncontrado = veiculo[indexVeiculo];
            indexVeiculo++;
        }
            System.out.println("Hora de entrada (hh:mm)");
            horaDeEntrada = sc.next();
            registro[indexRegisro++] = new Registro(veiculoEncontrado, horaDeEntrada);

    }

    private static Veiculo pesquisar() {
        String placa;
        System.out.println("Pesquisar placa -->");
        placa = sc.next().toUpperCase(); //Para a palavra ficar maíuscula
        for (int i = 0; i < indexVeiculo; i++) {
            if (veiculo[i].placa.equals(placa)) {
                return veiculo[i];
            }
        }
        System.out.println("Placa não encontrada");
        return null;
    }
}
