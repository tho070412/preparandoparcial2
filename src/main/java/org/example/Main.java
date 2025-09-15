package org.example;

import org.example.modelos.Cliente;
import org.example.modelos.Pokemon;
import org.example.modelos.Vendedor;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Pokemon objeto = new Pokemon(1,"Picachu","Carta","Electrico",30000.0, "Mejor amigo de Ash");
        Pokemon objetoDos = new Pokemon(2,"Charmander","peluche","fuego",160000.0,"Mejor pokemon de la historia");
        Cliente objetoCliente = new Cliente(1,"Alberto", LocalDate.of(2004,10,06),"Alemania","Berlin",4.0);
        Cliente objetoClientedos = new Cliente();

        Vendedor objetoVendedor = new Vendedor(1, "Alberto", "3016839867", "nose@gmail.com", 2000.0,10);
        Vendedor objetoVendedordos = new Vendedor(2, "Zapata", "3122501795", "casi@gmail.com", 5000.0, 50);


    }

}
