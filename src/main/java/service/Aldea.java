/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author genesis
 */
import model.Mission;
import java.util.ArrayList;
public class Aldea {
    private String nombre;
    private ArrayList<Mission>missiones;

public Aldea(String Nombre){
    this.nombre = Nombre;
    missiones=new ArrayList<>();
    
    }
    public void agregarMission(Mission m){
        missiones.add(m);
    }
    
    public void mostrarMissiones(){
        System.out.println("Aldea:" + nombre);
        for (Mission m:missiones){
            m.mostrarMission(); 
            System.out.println("----------------------");
         }
     }    
            
 }            
            
            
            
            
    
    

