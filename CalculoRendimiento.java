/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deportistamejorado;

/**
 *
 * @author PC
 */
// Principio Aplicado: - L - Liskov Substitution Principle (LSP)
public class CalculoRendimiento extends Deportista implements ICalcularPromedio, 
        IRendimientoAlto, IMejora, ReporteRendimiento{
    //Método heredado de la interfaz ICalcularPromedio
    @Override
    public double calcularPromedio(double[] marcas) {
        double suma = 0;
        for (int i = 0; i < marcas.length; i++) {
            suma += marcas[i];
        }
        return suma / marcas.length;
    }
//Método heredado de la interfaz IRendimientoAlto
    @Override
    public boolean rendimientoAlto(double promedio) {
        return promedio >= 80;
    }
//Método heredado de la interfaz IMejora
    @Override
    public double aplicarMejora(double promedio) {
        return promedio + 5;
    }
//Método heredado de la interfaz ReporteRendimiento
    @Override
    public void mostrar(Deportista d, double promedio, boolean alto) {
        System.out.println("===DATOS===");
        System.out.println("Deportista: " + d.nombre);
        System.out.println("Rendimiento promedio: " + promedio);
        System.out.println("Nivel: " + (alto ? "ALTO" : "BAJO"));
        System.out.println("----------------");
    }
}
