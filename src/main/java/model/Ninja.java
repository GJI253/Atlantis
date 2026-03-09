/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author genesis
 */
public class Ninja {
    private String nombre;
    private String rango;//chunni,gennin.
    private int chakra;
    private int experiencia;
    
public Ninja (String nombre,String rango, int chakra){
     this.nombre = nombre;
     this.rango = rango;
     this.chakra = chakra;
     this.experiencia=0;
}
    public int calcularpoder(){
        if (rango.equalsIgnoreCase("chunnin")){
             return chakra*2+experiencia;
        }
        
    return chakra+experiencia;
    }
    public void ganarExperiencia(int puntos){
        experiencia+=puntos;
    }
    public String getNombre(){
        return nombre;
    }
    public void mostrarInfor(){
        System.out.println(nombre + 
                " Rango"+rango+
                " chakra"+chakra+
                " experiencia"+experiencia+
                " poder"+calcularpoder());
    }     
}       
               
                 
          