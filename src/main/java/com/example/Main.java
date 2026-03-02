package com.example;

public class Main {

    public static void main(String[] args) {

        // =========================
        // CUENTA BANCARIA
        // =========================
        CuentaBancaria cuenta = new CuentaBancaria("Carlos", 500);

        cuenta.depositar(200);
        cuenta.retirar(100);

        System.out.println("Titular: " + cuenta.getTitular());
        System.out.println("Saldo actual: " + cuenta.getSaldo());

        System.out.println("-------------------------");

        // =========================
        // ESTUDIANTE
        // =========================
        Estudiante estudiante = new Estudiante("Ana", 20, 4.5);

        estudiante.mostrarInfo();

        System.out.println("-------------------------");

        // =========================
        // LIBRO
        // =========================
        Libro libro = new Libro("El Principito", "Antoine de Saint-Exupéry", 96);

        libro.mostrarDetalles();
    }
}
