package App;

import Modelo.*;
import Persistencia.IORegistroAsistencia;

import java.time.LocalTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        IORegistroAsistencia io =
                IORegistroAsistencia.getInstance();

        int opcion;

        do {

            System.out.println("\n===== MENÚ =====");
            System.out.println("1. Registrar ingreso");
            System.out.println("2. Registrar salida");
            System.out.println("3. Ver ingresos");
            System.out.println("4. Ver salidas");
            System.out.println("5. Salir");
            System.out.print("Opción: ");

            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {

                case 1:

                    System.out.print("Rut: ");
                    String rutIngreso =
                            sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombreIngreso =
                            sc.nextLine();

                    System.out.print("Hora (HH:mm): ");
                    LocalTime horaIngreso =
                            LocalTime.parse(
                                    sc.nextLine());

                    Funcionario funcionarioIngreso =
                            new Funcionario(
                                    rutIngreso,
                                    nombreIngreso);

                    RegistroAsistencia ingreso =
                            new RegistroAsistencia(
                                    funcionarioIngreso,
                                    horaIngreso,
                                    true);

                    io.guardarRegistro(ingreso);

                    System.out.println(
                            "Ingreso registrado.");

                    break;

                case 2:

                    System.out.print("Rut: ");
                    String rutSalida =
                            sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombreSalida =
                            sc.nextLine();

                    System.out.print("Hora (HH:mm): ");
                    LocalTime horaSalida =
                            LocalTime.parse(
                                    sc.nextLine());

                    Funcionario funcionarioSalida =
                            new Funcionario(
                                    rutSalida,
                                    nombreSalida);

                    RegistroAsistencia salida =
                            new RegistroAsistencia(
                                    funcionarioSalida,
                                    horaSalida,
                                    false);

                    io.guardarRegistro(salida);

                    System.out.println(
                            "Salida registrada.");

                    break;

                case 3:

                    io.leerArchivo(true);

                    break;

                case 4:

                    io.leerArchivo(false);

                    break;

                case 5:

                    System.out.println(
                            "Programa finalizado.");

                    break;

                default:

                    System.out.println(
                            "Opción inválida.");
            }

        } while (opcion != 5);

    }
}