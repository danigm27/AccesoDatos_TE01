package TE01;

import java.io.*;
import java.util.Arrays;

/******************************************************************************************************************
 * 
 * Nombre: Daniel 
 * Fecha: 21/09/2025 
 * Modulo: Acceso Datos. 
 * UD: UD01 Introduccion y manejor de ficheros. 
 * Tarea: Tarea Evaluación 01. Flujos binarios:InputStream
 * 
 * Realiza un programa en Java que lea la cabecera de un fichero PDF y verifique si realmente se trata de un 
 * archivo PDF válido. Para que un archivo sea un PDF válido, debe comenzar con la siguiente secuencia de bytes:
 * {37, 80, 68, 70}. Si la cabecera no coincide con esta secuencia, el programa debe informar al usuario de que 
 * el archivo no es válido 
 * 
 *******************************************************************************************************************/

public class FlujoBinarios {

	public static void main(String[] args) throws FileNotFoundException, IOException{
		//Flujo Entrada
		File ficheroIn = new File("./src/TE01/InputStream.pdf");
		FileInputStream ficheroInFBinario = new FileInputStream(ficheroIn);
		
		//Obtener los 4 primeros bytes del archivo PDF y comparar con valores de tipo PDF
		byte[] cabeceraRef = {37, 80, 68, 70};
		byte[] cabeceraIn = new byte[cabeceraRef.length];
		ficheroInFBinario.read(cabeceraIn);
		
		if (Arrays.equals(cabeceraRef, cabeceraIn)) {
			System.out.println("El archivo introducido es un archivo PDF válido.");
		}else {
			System.out.println("El archivo introducido NO es un archivo PDF válido.");
		}
		
		ficheroInFBinario.close();
	}

}
