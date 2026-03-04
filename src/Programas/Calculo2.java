/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Programas;
import java.util.Scanner;
/**
 *
 * @author Usuario
 */
public class Calculo2 {
    public static void main(String[] args){
        String vendedor;
        double venta1, venta2, venta3, totalVentas, promedioVentas;
        Scanner lectura = new Scanner(System.in);
        
        System.out.println("Programa de registro de ventas");
        
        // Registrar nombre del vendedor
        System.out.print("Ingresar nombre del vendedor: ");
        vendedor = lectura.nextLine();
        
        // Registrar las tres ventas
        System.out.print("Ingresar venta1: ");
        venta1 = lectura.nextDouble();
        System.out.print("Ingresar venta2: ");
        venta2 = lectura.nextDouble();
        System.out.print("Ingresar venta3: ");
        venta3 = lectura.nextDouble();
        
        // Calcular total y promedio
        totalVentas = venta1 + venta2 + venta3;
        promedioVentas = totalVentas / 3;
        
        // Mostrar resultados
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Vendedor: " + vendedor);
        System.out.println("Total de ventas: " + totalVentas);
        System.out.println("Promedio de ventas: " + promedioVentas);
        
        lectura.close();
    }
}