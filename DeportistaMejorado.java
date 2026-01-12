/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package deportistamejorado;
import java.util.Scanner;
/**
 *
 * @author PC
 */
public class DeportistaMejorado {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean continuar = true;
        do{
        CalculoRendimiento rendimiento = new CalculoRendimiento();
        //Ingresar nombre
        System.out.print("Ingrese el nombre del deportista: ");
        rendimiento.nombre = sc.nextLine();
        //Ingresar el número de marcas
        System.out.print("Ingrese la cantidad de marcas: ");
        int n = sc.nextInt(); sc.nextLine();
        //Generar el arreglo
        double[] marcas = new double[n];
        
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la marca " + (i + 1) + ": ");
            marcas[i] = sc.nextDouble(); sc.nextLine();
        }
        //Calcular el promedio
        double promedio = rendimiento.calcularPromedio(marcas);
        //Verificar si el rendimiento es alto
        boolean rendiAlto = rendimiento.rendimientoAlto(promedio);
        //Determinar si se aplica la mejora al promedio
         System.out.print("¿Desea aplicar mejora? (1=Sí / 0=No): ");
        int op = sc.nextInt(); sc.nextLine();

        if (op == 1) {
            promedio = rendimiento.aplicarMejora(promedio);
        }
        //Imprimir los resultados
        rendimiento.mostrar(rendimiento, promedio, rendiAlto);
        
            System.out.println("¿Desea calcular el rendimiento de otro deportista (si/no)?");
            String x = sc.nextLine();
            
            if(x.equals("no")){
                continuar = false;
            }
        }while(continuar);
    }
}
