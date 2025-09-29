/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBClasses;

/**
 *
 * @author josue
 */
public class Empleado {
    
   private int id;
   private String name;
   private String department; 
    
     public Empleado(String name, String department) {
        this.name = name;
        this.department = department;
    } 
     public Empleado(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    } 
      public int getId() {
        return id;
    }

    public String getNombre() {
        return name;
    }

    public String getDepartamento() {
        return department;
    }
     
    

    
    
}
