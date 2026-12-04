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

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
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

    public double getPrecio() {
        return precio;

    }

    public void setPrecio(double precio) {
        if (precio >= 0) {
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
        if (estado.equalsIgnoreCase("Disponible")) {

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

    public void setModalidad(String modalidad1) {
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
                + "\nNombre: " + nombre
                + "\nPlataforma: " + plataforma
                + "\nPrecio: L." + precio
                + "\nStock: " + stock
                + "\nEstado: " + estado
                + "\nModalidad: " + modalidad;

    }

    String setStock() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}

public class GameStop {

    static Scanner leer = new Scanner(System.in);
    static Arraylist<Videojuego> juegos = ArrayList;
    static Random random = new Random();
    private static Arraylist<Videojuego> ArrayList;

    public static void main(String[] args) {

        int opc = -1;

        while (opc != 0) {
            System.out.println("\nGAMESTOP Main Menu");
            System.out.println("1. Registrar videojuego");
            System.out.println("2. Mostrar videojuegos");
            System.out.println("3. Buscar videojuego por codigo");
            System.out.println("4. Actualizar videojuego");
            System.out.println("5. Eliminar videojuego");
            System.out.println("6. Mostrar videojuegos con poco stock");
            System.out.println("7. Simulacion: dia de ventas [Bonus]");
            System.out.println("0. Salir");

            System.out.print("Seleccione una opcion: ");
            opc = pedirEntero();

            switch (opc) {
                case 1:
                    registrarVideojuego();
                    break;
                case 2:
                    mostrarVideojuegos();
                    break;
                case 3:
                    buscarVideojuego();
                    break;
                case 4:
                    actualizarVideojuego();
                    break;
                case 5:
                    eliminarVideojuego();
                    break;
                case 6:
                    mostrarPocoStock();
                    break;
                case 7:
                    simularDiaDeVentas();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion Incorrecta");
            }
        }

    }

    public static void registrarVideojuego() {

        System.out.println("\nRegistrar Videojuego");

        System.out.println("Codigo; ");
        int codigo = pedirEntero();

        while (existeCodigo(codigo)) {
            System.out.println("Codigo repetido. Ingrese otro: ");
            codigo = pedirEntero();
        }

        System.out.print("Nombre: ");
        String nombre = pedirTexto();

        System.out.println("Plataforma: ");
        String plataforma = pedirTexto();

        System.out.print("Precio: ");
        double precio = pedirDouble();

        while (precio < 0) {
            System.out.println("Ingrese un precio valido: ");
            precio = pedirDouble();
        }

        System.out.println("Stock: ");
        int stock = pedirEntero();

        while (stock < 0) {
            System.out.println("Ingrese un stock valido: ");
            stock = pedirEntero();
        }

        System.out.print("Modalidad (Digital/Fisico): ");
        Sting modalidad = validarModalidad();

        Videojuego juego = new Videojuego(
                codigo, nombre, plataforma, precio, stock, "", modalidad);

        juegos.add(juego);

        System.out.println("Videojuego registrado correctamente");
    }

    public static void mostrarVideojuegos() {
        System.out.println("\nVideojuegos Registrados");

        if (juegos.isEmpty()) {

            System.out.println("No hay videojuegos registrados");
        } else {
            for (int i = 0; i < juegos.size(); i++) {
                System.out.println(juegos.get(i).toString);
                System.out.println();
            }
        }
    }

    public static void buscarVideojuego() {

        System.out.println("\nBuscar Videojuego");

        System.out.println("Ingrese el codigo: ");
        int codigo = pedirEntero();

        Videojuego juego = buscarPorCodigo(codigo);

        if (juego != null) {
            System.out.println("Videojuego encontrado");
            System.out.println(juego.toString());
        } else {
            System.out.println("No existe un videojuego con ese codigo");

        }

    }

    public static void actualizarVideojuego() {

        System.out.println("Ingrese el codigo: ");
        int codigo = pedirEntero();

        Videojuego juego = buscarPorCodigo(codigo);

        if (juego != null) {
            System.out.println("Videojuego: " + juego.getNombre());
            System.out.println("Precio actual: " + juego.getPrecio());
            System.out.println("Nuevo Precio: ");
            double precio = pedirDouble();

            while (precio < 0) {
                System.out.println("Ingrese un precio valido: ");
                precio = pedirDouble();
            }
            juego.setPrecio(precio);

            System.out.println("Stock actual: " + juego.getStock());
            System.out.println("Nuevo stock: ");
            int stock = pedirEntero();

            while (stock < 0) {
                System.out.println("Ingrese un stock valido: ");
                stock = pedirEntero();
            }
            juego.setStock(stock);
            System.out.println("Modalidad actual: " + juego.getModalidad());
            System.out.print("Desea cambiar la modalidad? (s/n): ");
            String respuesta = pedirTexto();

            if (respuesta.equalsIgnoreCase("s")) {
                System.out.println("Nueva modalidad: ");
                String modalidad = validarModalidad();

                juego.setModalidad(modalidad);
            }
            System.out.println("Estado actual: " + juego.getEstado());

            System.out.println("Desea cambiar el estado? (s/n): ");
            respuesta = pedirTexto();

            if (respuesta.equalsIgnoreCase("s")) {
                System.out.println("Nuevo estado (Disponible/No Disponible): ");
                String estado = pedirTexto();

                while (!estado.equalsIgnoreCase("Disponible")
                        && juego.getStock() == 0) {
                    System.out.println("No se puede cambiar el estado sin stock");

                    System.out.println("Ingrese nuevo stock: ");
                    stock = pedirEntero();
                }
                juego.setStock(stock);
            }
            juego.setEstado(estado);

        }
        System.out.println("Videojuego actualizado correctaente");
    }

    
        else { 
            System.out.println("No existe un videojuego con ese codigo");
    }

    public static void eliminarVideojuego() {

        System.out.println("Eliminar Videojuego");

        System.out.print("Ingrese el codigo: ");
        int codigo = pedirEntero();

        Videojuego juego = buscarPorCodigo(codigo);
        if (juego != null) {
            juegos.remove(juego);

            System.out.println(juego.getNombre()
                    + "eliminado correctamente");
        } else {
            System.out.println("No existe un videojuego con ese codigo");
        }
    }

    public static void mostrarPocoStock() {
        System.out.println("\nVideojuegos con poco stock");

        int contador = 0;

        for (int i = 0; i < juegos.size(); i++) {
            Videojuego juego = juegod.get(i);

            if (juego.getStock() > 0
                    && juego.getStock() <= 2
                    && juego.getEstado().equals("Disponible")) {
                System.out.println(juego.toString());
                System.out.println();

                contador++;
            }
        }
        if (contador == 0) {
            System.out.println("No hay videojuegos con poco stock");
        }
    }

    public static void simularDiaDeVentas() {
        System.out.println("\nDia de Ventas en Gamestop");

        if (juegos.isEmpty()) {
            System.out.println("No hay videojuegos registrados");
            return;
        }

        System.out.println("Cantidad de clientes: ");
        int clientes = pedirEntero();

        while (clientes <= 0 || clientes > 10) {
            System.out.print("Ingrese entre 1 a 10 clientes: ");
            clientes = pedirEntero();
        }

        int compras = 0;
        int noCompraron = 0;
        int noDisponible = 0;
        int unidades = 0;
        double total = 0;

        for (int i = 1; i <= clientes; i++) {
            System.out.println("\nCLIENTE #" + i);

            int posicion = random.nextInt(juegos.size());
            Videojuego juego = juegos.get(posicion);

            System.out.println("Videojuego" + juego.getNombre());
            if (juego.getEstado().equals("No disponible")
                    || juego.getStock() == 0) {

                System.out.println("Videojuego no disponible");

                noDisponible++;
            } else {
                int evento = random.nextInt(100);

                if (evento < 20) {
                    System.out.println("El cliente no compro");

                    noCompraron++;
                } else {
                    int cantidad = random.nextInt(3) + 1;

                    int descuento = random.nextInt(100);
                    int extra = random.nextInt(100);

                    if (extra < 10) {
                        cantidad++;
                        System.out.println("Cliente lleva una extra");
                    }
                    if (cantidad > juego.getStock()) {
                        System.out.println("Stock insuficiente");
                        System.out.println("Se venderan las unidades disponibles");

                        cantidad = juego.getStock();
                    }
                    double pago = cantidad * juego.getPrecio();

                    if (descuento < 10) {
                        pago = pago * 0.90;

                        System.out.println("Descuento del 10% aplicado");
                    }

                    juego.setStock(juego.setStock() - cantidad);

                    compras++;

                    unidades = unidades + cantidad;

                    total = total + pago;

                    System.out.println("Unidades compradas: " + cantidad);
                    System.out.println("Total a pagar: L. " + pago);
                    System.out.println("Stock restante: " + juego.setStock());
                    System.out.println("Estado: " + juego.getEstado());

                }
            }
        }

        System.out.println("\nREPORTE DEL DIA");

        System.out.println("Clientes simulados: " + clientes);
        System.out.println("Compras realizadas: " + compras);
        System.out.println("Clientes que no compraron: " + noCompraron);
        System.out.println("Clientes con videojuego no disponible: " + noDisponible);
        System.out.println("Unidades vendidas: " + unidades);
        System.out.println("Dinero recaudado: L. " + total);
    }

    
    public static Videojuego buscarPorCodigo(int codigo) {
        for (int i = 0; i < juegos.size(); i++) {
            if (juegos.get(i).getCodigo() == codigo) {
                return juegos.get(i);
            }
        }
        return null;
    }
    public static boolean existeCodigo(int codigo) {
        if (buscarPorCodigo(codigo) != null) {
            return true;
        }
        return false;
    }
    public static String validarModalidad() {
        String modalidad = pedirTexto();
        while (!modalidad.equalsIgnoreCase("Fisico")) {
            System.out.println("Ingrese Digital o Fisico: ");
            modalidad = pedirTexto();
        }
        return modalidad;
    }
    public static int pedirEntero() {
        while (!leer.hasNextInt()) {
            System.out.println("Ingrese un numero entero: ");
            leer.nextLine();
        }
        int numero = leer.nextInt();
        leer.nextLine();
        return numero;
    }
    public static double pedirDouble(){
        while (!leer.hasNextDouble()) {
            System.out.println("Ingrese un numero valido: ");
            leer.nextLine();
        }
        double numero = leer.nextDouble();
        leer.nextLine();
        while (Double.isNaN(numero)|| Double.isInfinite(numero)) {
            System.out.println("Ingrese un numero valido: ");
            while (!leer.hasNextDouble()) {
                leer.nextLine();
                System.out.println("Ingrese un numero valido: ");
            }
            numero = leer.nextDouble();
            
            leer.nextLine();
        }
        return numero;
    }
    public static String pedirTexto() {
        String texto = leer.nextLine().trim();
        while (texto.isEmpty()) {
            System.out.println("El texto no puede estar vacio: ");
            texto = leer.nextLine().trim();
        }
        return texto;
    }

}

