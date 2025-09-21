package TE01;

import java.io.*;


/******************************************************************************************************************
 * 
 * Nombre: Daniel 
 * Fecha: 21/09/2025 
 * Modulo: Acceso Datos. 
 * UD: UD01 Introduccion y manejor de ficheros. 
 * Tarea: Tarea Evaluación 01. Acceso Aleatorio: RandomAccessFile
 * 
 * Desde la editorial quieren tener controlado el peso de sus personajes, ya que últimamente han hecho algún 
 * exceso que otro. Realiza un programa en java que te permita modificar los datos de un personaje. El programa 
 * recibe desde la línea de comandos el dni y el peso del último mes. Si el personaje no existe devolverá un mensaje 
 * de error, sino mostrará en la consola el nombre del personaje y cuantos kilos ha engordado, adelgazado o si se 
 * mantiene en su peso.
 * 
 *******************************************************************************************************************/

public class AccesoAleatorioB {

	public static final int TAM_MAX_DNI = 9;
	public static final int TAM_MAX_NOMBRE = 20;//Modificado para que no se corten los nombres
	public static final int TAM_MAX_TIPO = 10;
	public static final int TAM_MAX_ID = 20;
	
	
	public static void main(String[] args) throws IOException  {
		
		//Bytes por personaje
		int bytesPersonaje = 4+(TAM_MAX_DNI+TAM_MAX_NOMBRE+TAM_MAX_TIPO+TAM_MAX_ID)*2+4*2;
		char[] dniCharPersonaje = new char[TAM_MAX_DNI];
		char[] nombreCharPersonaje = new char[TAM_MAX_NOMBRE];
		String dniPersonaje, nombrePersonaje;
		int pesoPersonaje;
		
		//Input teclado
		BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
		//Flujo aleatorio
		File fichero = new File("./src/TE01/Marvel.dat");
		RandomAccessFile ficheroRandom = new RandomAccessFile(fichero,"rw");
		
		//Pedir datos
		System.out.println("Introduzca el DNI (con letra) del personaje para control de peso:");
		String dni = teclado.readLine();
		System.out.println("Introduzca su peso actual");
		int peso = Integer.valueOf(teclado.readLine());
		
		//Lectura de archivo
		int posicion = 4;
		ficheroRandom.seek(posicion);
		boolean encontrado = false;

		while (ficheroRandom.getFilePointer() < ficheroRandom.length() && !encontrado) {
			
			for (int i = 0; i < dniCharPersonaje.length; i++) {         
				dniCharPersonaje[i] = ficheroRandom.readChar(); 
			}
			dniPersonaje = new String(dniCharPersonaje).trim();
			
			if(dni.equals(dniPersonaje)) {
				encontrado=true;
			}else{
				posicion += bytesPersonaje;
				ficheroRandom.seek(posicion); 
			};
		}
		
		if (!encontrado) {
			System.out.println("El dni introducido no se corresponde con el de ningun personaje.");
		}else {
			
			//Obtener Nombre
			posicion += TAM_MAX_DNI*2;
			ficheroRandom.seek(posicion);
			for (int i = 0; i < nombreCharPersonaje.length; i++) {         
				nombreCharPersonaje[i] = ficheroRandom.readChar(); 
			}
			nombrePersonaje = new String(nombreCharPersonaje).trim();
			
			//Obtener peso, comparar y sustituir
			posicion += (TAM_MAX_NOMBRE+TAM_MAX_TIPO+TAM_MAX_ID)*2;
			ficheroRandom.seek(posicion);
			pesoPersonaje = ficheroRandom.readInt();
			ficheroRandom.seek(posicion);
			ficheroRandom.writeInt(peso);
			ficheroRandom.close();
			
			if(peso==pesoPersonaje){
				System.out.println(nombrePersonaje + " se mantiene en su peso anterior.");
			}else if(peso>pesoPersonaje){
				System.out.println(nombrePersonaje + " ha engordado " + (peso-pesoPersonaje) +" kilos.");
			}else{
				System.out.println(nombrePersonaje + " ha adelgazado " + (-peso+pesoPersonaje) +" kilos.");
			}

		}
	}
}
