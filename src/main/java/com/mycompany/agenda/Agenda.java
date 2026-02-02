/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.agenda;
import java.io.*;
import java.util.HashMap;
import java.util.Map;
public class Agenda {
        private HashMap<String, String> contacts;
    private final String fileName = "contacts.txt";

    public Agenda() {
        contacts = new HashMap<>();
    }

    // Cargar contactos desde archivo
    public void load() {
        File file = new File(fileName);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 2) {
                    contacts.put(data[0], data[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar contactos.");
        }
    }

    // Guardar contactos en archivo
    public void save() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (Map.Entry<String, String> entry : contacts.entrySet()) {
                pw.println(entry.getKey() + "," + entry.getValue());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar contactos.");
        }
    }

    // Listar contactos
    public void list() {
        System.out.println("\nContactos:");
        if (contacts.isEmpty()) {
            System.out.println("No hay contactos registrados.");
        } else {
            for (Map.Entry<String, String> entry : contacts.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
    }

    // Crear contacto
    public void create(String number, String name) {
        contacts.put(number, name);
        save();
        System.out.println("Contacto agregado correctamente.");
    }

    // Eliminar contacto
    public void delete(String number) {
        if (contacts.remove(number) != null) {
            save();
            System.out.println("Contacto eliminado.");
        } else {
            System.out.println("El número no existe.");
        }
    }
   
}
