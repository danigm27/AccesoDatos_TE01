package TE01;

import java.io.*;


/******************************************************************************************************************
 * 
 * Nombre: Daniel 
 * Fecha: 21/09/2025 
 * Modulo: Acceso Datos. 
 * UD: UD01 Introduccion y manejor de ficheros. 
 * Tarea: Tarea Evaluación 01. Flujos de caracteres: (BufferedReader, BufferedWriter) 
 * 
 * Crea un programa en Java que lea un archivo de texto y determine cuál es la palabra más larga que contiene. 
 * El programa debe mostrar esa palabra por pantalla.
 * 
 *******************************************************************************************************************/


public class FlujoCaracteresBRBW {

	public static void main(String[] args) throws IOException {
		//Flujo Entrada
		File ficheroIn = new File("./src/TE01/FlujoCaracteresIn.txt");
		FileReader ficheroInFlujo = new FileReader(ficheroIn);
		BufferedReader ficheroInFlujoBuff = new BufferedReader(ficheroInFlujo);
		//Flujo Salida
		File ficheroOut = new File("./src/TE01/FlujoCaracteresOutBW.txt");
		FileWriter ficheroOutFlujo = new FileWriter(ficheroOut);
		BufferedWriter ficheroOutFlujoBuff = new BufferedWriter(ficheroOutFlujo);

		//Leer lineas, dividir y obtener máximo tamaño de palabra
		String linea;
		String palabraMasLarga="";
		int tamanoPalabra = 0;
		while((linea = ficheroInFlujoBuff.readLine())!=null) { 
			//Dividir linea en palabras, segun estos posibles caracteres
			String regex = "[,\\.\\s]";
			String[] palabrasLinea = linea.split(regex);
			//Buscar palabra mas grande
			for (String p : palabrasLinea) {
				if(p.length()>tamanoPalabra) {
					palabraMasLarga=p;
					tamanoPalabra=p.length();
				}
			}
        }
		
		//Escribir en archivo y en pantalla
		String textoSalida = "La palabra más larga del fichero es: " + palabraMasLarga +" con " + tamanoPalabra +" caracteres\n" ;
		//Archivo
		ficheroOutFlujoBuff.write(textoSalida);
		//Pantalla
		System.out.print(textoSalida);
		
		ficheroInFlujoBuff.close();
		ficheroOutFlujoBuff.close();
	}

}
