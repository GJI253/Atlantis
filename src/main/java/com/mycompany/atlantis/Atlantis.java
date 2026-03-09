/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.atlantis;

import model.*;
import service.*;
import java.util.Scanner;
/**
 *
 * @author genesis
 */
public class Atlantis {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Aldea Konoha=new Aldea("konoha");
        System.out.println("===Registro de Mission===");
        System.out.println("===Descipcion de la Mission");
        String descripcion=sc.nextLine();

        System.out.println("Rango(C,D,B,A,S");
        RangoMission rango=RangoMission.valueOf(sc.nextLine().toUpperCase());

        Mission mission =new Mission(descripcion, rango);

        System.out.println("¿cuantos ninjas agregaras?");
        int cantidad=sc.nextInt();
        sc.nextLine();//limpiar buffer

        for (int i=0;i<cantidad;i++) {
            System.out.println("Ninja #" + (i + 1));
            System.out.print("Nombre: ");
            String nombre =sc.nextLine();
            System.out.print("Rango (Geninn/Chunnin):");
            String rangoNinja = sc.nextLine();

            System.out.print("Chakra: ");
            int chakra = sc.nextInt();
            sc.nextLine();
            Ninja ninja=new Ninja(nombre, rangoNinja, chakra);
            mission.agregarNinja(ninja);
        }

        System.out.print("¿Completar misión?(s/n): ");
        String completar = sc.nextLine();

        if (completar.equalsIgnoreCase("s")) {
            mission.completarMission();
        }

        Konoha.agregarMission(mission);
        System.out.println("\n=== RESULTADO FINAL ===");
        Konoha.mostrarMissiones();
        
        sc.close();
    }
}     
        
