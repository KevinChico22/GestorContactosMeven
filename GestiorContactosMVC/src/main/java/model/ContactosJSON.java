package model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;
import java.util.ArrayList;

public class ContactosJSON {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    // SERIALIZAR JSON
    public static void guardarJSON(ArrayList<contactos> lista, String ruta) {

        try (FileWriter writer = new FileWriter(ruta)) {

            gson.toJson(lista, writer);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // DESERIALIZAR lee JSON
    public static ArrayList<contactos> cargarJSON(String ruta) {

        try (BufferedReader reader = new BufferedReader(new FileReader(ruta))) {

            contactos[] array = gson.fromJson(reader, contactos[].class);

            if (array != null) {
                ArrayList<contactos> lista = new ArrayList<>();
                for (contactos c : array) {
                    lista.add(c);
                }
                return lista;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return new ArrayList<>();
    }
}