package TE01;

import java.io.*;
import java.util.*;

/******************************************************************************************************************
 * 
 * Nombre: Daniel 
 * Fecha: 21/09/2025 
 * Modulo: Acceso Datos. 
 * UD: UD01 Introduccion y manejor de ficheros. 
 * Tarea: Tarea Evaluación 01. Acceso Aleatorio: RandomAccessFile
 * 
 * Realiza un programa en Java que te permita visualizar los personajes de un tipo concreto (héroe o villano). 
 * El programa recibe desde la línea de comandos el tipo de personaje y visualiza cuantos personajes hay de dicho 
 * tipo y todos los datos de dichos personajes. Verifica que exista dicho tipo en el fichero, si no existe saca 
 * un mensaje de error por pantalla.
 * 
 *******************************************************************************************************************/ 

public class AccesoAleatorioC {
	
	public static final int TAM_MAX_DNI = 9;
	public static final int TAM_MAX_NOMBRE = 20;//Modificado para que no se corten los nombres
	public static final int TAM_MAX_TIPO = 10;
	public static final int TAM_MAX_ID = 20;

	public static void main(String[] args) throws IOException{
		
		//Bytes por personaje
		int bytesPersonaje = 4+(TAM_MAX_DNI+TAM_MAX_NOMBRE+TAM_MAX_TIPO+TAM_MAX_ID)*2+4*2;
		ArrayList<Integer> posicionTipo = new ArrayList<>();
		String tipoPersonaje;
		
		//Input teclado
		BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
		//Flujo aleatorio
		File fichero = new File("./src/TE01/Marvel.dat");
		RandomAccessFile ficheroRandom = new RandomAccessFile(fichero,"r");
		
		//Pedir datos
		System.out.print("Introduce un tipo de personaje: ");
		String tipo = teclado.readLine();
		
		//Lectura de archivo
		int posicion = 4+(TAM_MAX_DNI+TAM_MAX_NOMBRE+TAM_MAX_ID)*2;
		ficheroRandom.seek(posicion);
		boolean encontrado = false;

		while (ficheroRandom.getFilePointer() < ficheroRandom.length()) {
			
			tipoPersonaje = leerDatoString(ficheroRandom, posicion, TAM_MAX_TIPO);
			
			if(tipo.toLowerCase().equals(tipoPersonaje.toLowerCase())) {
				encontrado=true;
				posicionTipo.add(posicion-(4+(TAM_MAX_DNI+TAM_MAX_NOMBRE+TAM_MAX_ID)*2));
			}
			posicion += bytesPersonaje;
			ficheroRandom.seek(posicion); 
		}

		if (!encontrado) {
			System.out.println("No existen personajes tipo " + tipo + " en el fichero");
		}else {
			System.out.println("Se han encontrado " + posicionTipo.size()+ " personajes tipo " + tipo + " en el fichero");
			for(int pos : posicionTipo) {
				escribirPersonaje(ficheroRandom, pos);
			}

		}
	}
	
	
	//Metodo escribir datos de personaje formateados
	public static void escribirPersonaje(RandomAccessFile ficheroRandom, int posPersonaje) throws IOException{
		
			ficheroRandom.seek(posPersonaje);
			ficheroRandom.readInt();
			String dniStringPersonaje = leerDatoString(ficheroRandom, -1, TAM_MAX_DNI);
			String nombreStringPersonaje = leerDatoString(ficheroRandom, -1 , TAM_MAX_NOMBRE);
			String IDSecretaStringPersonaje = leerDatoString(ficheroRandom, -1, TAM_MAX_ID);
			String tipoStringPersonaje = leerDatoString(ficheroRandom, -1, TAM_MAX_TIPO);
			int peso = ficheroRandom.readInt();
			int altura = ficheroRandom.readInt();

		System.out.printf("Personaje [dni= %-9s, nombre: %-20s, identidad: %-20s, tipo: %-10s, peso: %d, altura: %d]\n", dniStringPersonaje, nombreStringPersonaje,
				IDSecretaStringPersonaje,tipoStringPersonaje,peso,altura);
	}
	
	
	//Metodo para obtener string tras lectura char de archivo
	public static String leerDatoString(RandomAccessFile ficheroRandom, int posPersonaje, int longDato) throws IOException{
		
		char[] datoCharPersonaje = new char[longDato];
		String datoPersonaje;

		if(posPersonaje>=0) {
			ficheroRandom.seek(posPersonaje);
		}
		
		for (int i = 0; i < datoCharPersonaje.length; i++) {         
			datoCharPersonaje[i] = ficheroRandom.readChar(); 
		}
		datoPersonaje = new String(datoCharPersonaje).trim();
		
		return datoPersonaje;
	}

}
