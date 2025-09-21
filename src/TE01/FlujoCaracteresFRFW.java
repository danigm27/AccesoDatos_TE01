package TE01;

import java.io.*;
import java.util.*;

/******************************************************************************************************************
 * 
 * Nombre: Daniel 
 * Fecha: 21/09/2025 
 * Modulo: Acceso Datos. 
 * UD: UD01 Introduccion y manejor de ficheros. 
 * Tarea: Tarea Evaluación 01. 1.	Flujos de caracteres: (FileReader, FileWriter) 
 * 
 * Escribe un programa en Java que lea una línea de texto desde un archivo y devuelva la misma línea, pero con las 
 * palabras invertidas individualmente. Es decir, si el archivo contiene "Hola Mundo", el archivo de salida debería 
 * contener "aloH odnuM".
 * 
 *******************************************************************************************************************/


public class FlujoCaracteresFRFW {

	public static void main(String[] args) throws IOException{
		//Flujo Entrada
		File ficheroIn = new File("./src/TE01/FlujoCaracteresIn.txt");
		FileReader ficheroInFlujo = new FileReader(ficheroIn);
		//Flujo Salida
		File ficheroOut = new File("./src/TE01/FlujoCaracteresOutFW.txt");
		FileWriter ficheroOutFlujo = new FileWriter(ficheroOut);
		
		// Extraer palabras
		int i;
		boolean flagEnd = false;
		ArrayList<char[]> numCar = new ArrayList<>();
    	ArrayList<Character> palabra = new ArrayList<>();

	    while ((i = ficheroInFlujo.read()) != -1 ) {
	    	if((char) i != ' ' && (char) i != ','&& (char) i != '.' ) {
	    		char letter = (char) i;
		    	palabra.add(letter);
		    	flagEnd = true;
	    	}else if(palabra.size()!=0){
	    		flagEnd = false;
	    		numCar.add(convertToArray(palabra));
	    		palabra = new ArrayList<>();};	    	
    	}
	    
	    if(flagEnd) {numCar.add(convertToArray(palabra));}
	    ficheroInFlujo.close();
	    
	    //Escribir palabras en fichero
	    for(int n = 0; n < numCar.size();n++) {
	    	char[] palabraOrden = numCar.get(n);
	    	for(int l = (palabraOrden.length - 1); l>=0; l--) {
	    		//System.out.print(palabraOrden[l]);
	    		ficheroOutFlujo.write(palabraOrden[l]);
	    	}
	    	if(n!=numCar.size()-1) {
	    		//System.out.print(' ');
	    		ficheroOutFlujo.write(' ');}
	    }
	    ficheroOutFlujo.close();
	}
	
	//Pasar de character arraylist a char array
	public static char[] convertToArray(ArrayList<Character> list){
	    char[] array = new char[list.size()];
	    for(int i = 0; i < array.length; i++)
	        array[i] = list.get(i);
	    return array;
	}
	
}
