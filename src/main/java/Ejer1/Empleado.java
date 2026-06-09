/*
 CLASE EMPLEADO
 */
package Ejer1;

/**
 *
 * @author Diego Adrian Cesarin
 * 
 */
public class Empleado {
    
    private String nombre;
    private String apellido;
    private double salario;
    
    Empleado(){
        
    }
    Empleado(String n , String a , double s){
        nombre = n;
        apellido = a;
        salario = s;   
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
       if(salario <0){
           return;
        }else{
        this.salario = salario;
        }
    }

    @Override
    public String toString() {
        return "Empleado{" + "nombre=" + nombre + ", apellido=" + apellido + ", salario=" + salario + '}';
    }
    
   public double mostrarSalarioAnual(){
       
       return 12* getSalario();
   } 
    
}
