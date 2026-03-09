/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author genesis
 */
import java.util.ArrayList;
public class Mission {
  private static int contador=0;
private int id;
private String descripcion;
private RangoMission rango;
private ArrayList<Ninja>equipo;
private boolean completada;

     public Mission (String descripcion ,RangoMission rango){
        this.id=++contador;
        this.descripcion =descripcion;
        this.rango = rango;
        this.equipo=new ArrayList<>();
        this.completada=false;
    }
     
     public void agregarNinja (Ninja ninja){
equipo.add(ninja);
}
     
public void completarMission(){
    if (!completada){
        completada=true;
        for(Ninja n:equipo){
            n.ganarExperiencia(50);
        }
    }     
 }       
   public void mostrarMission (){
     System.out.println("Mission ID:"+id);
     System.out.println("Descripcio:"+descripcion);
     System.out.println("Rango:"+rango);
     System.out.println("Estado:"+(completada?"completada":"pendiente"));
     System.out.println("Equipo:");
     for (Ninja n:equipo){
     n.mostrarInfor();
       } 
   }       
}    
           
        
            
    
    

    

