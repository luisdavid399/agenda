/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenda;

import java.util.Scanner;


public class Main {
 public static void main(String[] args) {

        Agenda agenda = new Agenda();
        agenda.load();

        Scanner sc = new Scanner(System.in);
        int option;

        do {
            System.out.println("\n--- AGENDA TELEFÓNICA ---");
            System.out.println("1. Listar contactos");
            System.out.println("2. Crear contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            option = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (option) {
                case 1:
                    agenda.list();
                    break;

                case 2:
                    System.out.print("Número telefónico: ");
                    String number = sc.nextLine();
                    System.out.print("Nombre: ");
                    String name = sc.nextLine();
                    agenda.create(number, name);
                    break;

                case 3:
                    System.out.print("Número a eliminar: ");
                    String deleteNumber = sc.nextLine();
                    agenda.delete(deleteNumber);
                    break;

                case 4:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (option != 4);

        sc.close();
    }
}
