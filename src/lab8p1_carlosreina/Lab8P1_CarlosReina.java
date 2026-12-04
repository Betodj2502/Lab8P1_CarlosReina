/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab8p1_carlosreina;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;
/**
 *
 * @author betob
 */
class Videojuego {
    private int codigo;
    private String nombre;
    private String plataforma;
    private double precio;
    private int stock;
    private String estado;
    private String modalidad;
    
    public Videojuego(int codigo, String nombre,
            String plataforma, double precio, int stock,
            String estado, String modalidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.plataforma = plataforma;
        this.estado = estado;
        
        setPrecio(precio);
        setStock(stock);
        setModalidad(modalidad);
        sincronizarEstado();
    }
    
    public int getCodigo(){
        return codigo;
    }
    
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    
    public String  getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        if (!nombre.trim().isEmpty()) {
            this.nombre = nombre;
        }
    }
    
    public String getPlataforma() {
        return plataforma;
    }
    
    public double getPrecio(){
        return precio;
        
    }
    
    public void setPrecio(double precio) {
        if (precio >= 0){
            this.precio = precio;
        }
    }
    
    public int getStock() {
        return stock;
    }
    
    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
            sincronizarEstado();
        }
    }
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        if (estado.equalsIgnoreCase("No disponible")) {
            stock = 0;
            sincronizarEstado();
        } 
        if (estado.equalsIgnoreCase("Disponible")){
            
            if (stock > 0) {
                sincronizarEstado();
            } else {
                System.out.println("Primero debe asignar stock mayor a 0");
            }
        }
    }
    
    public String getModalidad() {
        return modalidad;
    }
    
    public void  setModalidad() {
        if (modalidad.equalsIgnoreCase("Digital")) {
            this.modalidad = "Digital";
        }
        
        if (modalidad.equalsIgnoreCase("Fisico")) {
            this.modalidad = "Fisico";
        }
    }
    
    private void sincronizarEstado() {
        if (stock > 0) {
            estado = "Disponible";
        } else {
            estado = "No disponible";
        }
    }
    
   public String toString() {
       
       return "Codigo: " + codigo
               + "\nNombre: " +nombre
               + "\nPlataforma: " + plataforma
               + "\nPrecio: L." + precio
               +"\nStock: " + stock 
               + "\nEstado: " + estado
               + "\nModalidad: " + modalidad;
               
   }

}
    public static void main(String[] args) {
    
    }
    



