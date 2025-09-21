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
 * Realiza un programa en java para guardar datos de personajes en un fichero aleatorio, dale el nombre Marvel.dat. 
 * Introduce la información de los personajes a partir de los arrays que se te proporcionan en la plataforma Moodle. 
 * Cuando termine de realizar la carga de datos deberá informar al usuario de que la carga se ha realizado 
 * satisfactoriamente o no
 * 
 *******************************************************************************************************************/

public class AccesoAleatorioA {
		
	public static final int TAM_MAX_DNI = 9;
	public static final int TAM_MAX_NOMBRE = 20;//Modificado para que no se corten los nombres
	public static final int TAM_MAX_TIPO = 10;
	public static final int TAM_MAX_ID = 20;

	public static void main(String[] args) throws FileNotFoundException{
		
		//Array de Marvel
		int [] ids= {1, 2, 3, 4, 5, 6, 7};
		String[] dnis= {"01010101A", "03030303C", "05050505E", "07070707G", "02020202B", "04040404D", "06060606F"};
		String[] noms= {"Spiderman", "Green Goblin", "Storm", "Wolverine", "Mystique", "IronMan", "Mandarin"};
		String[] identidades = {"Peter Parker", "Norman Osborn", "Ororo Munroe","James Howlett", "Raven Darkholme", "Tony Stark", "Zhang Tong"};
		String[] tipos = {"heroe","villano","heroe","heroe","villano","heroe","villano"};
		int[] pesos = {76,84,66,136,78,102,70};
		int[] alturas = {178,183,156,152,177,182,188};
		
		//Flujo aleatorio
		File fichero = new File("./src/TE01/Marvel.dat");
		RandomAccessFile ficheroRandom = new RandomAccessFile(fichero,"rw");
		
		//Escritura, asumiendo que todos los tamaños de arrays son correctos e iguales
		int numData = ids.length;
		
		try {
			for(int i=0;i<numData;i++) {
				ficheroRandom.writeInt(ids[i]);
				ficheroRandom.writeChars(adaptarSBuffer(dnis,i,TAM_MAX_DNI).toString());
			    ficheroRandom.writeChars(adaptarSBuffer(noms,i,TAM_MAX_NOMBRE).toString());
			    ficheroRandom.writeChars(adaptarSBuffer(identidades,i,TAM_MAX_ID).toString());
			    ficheroRandom.writeChars(adaptarSBuffer(tipos,i,TAM_MAX_TIPO).toString());
				ficheroRandom.writeInt(pesos[i]);
				ficheroRandom.writeInt(alturas[i]);
			}
			System.out.println("La carga de los personajes ha terminado correctamente.");
			ficheroRandom.close();
			
		}catch(IOException ioe) {
			ioe.printStackTrace();
			System.out.println("La carga de los personajes no ha podido realizarse.");
		}
	}
	
	//Adaptar tamaño a un valor fijo
	public static StringBuffer adaptarSBuffer(String[] list, int idString, int longString) {
		StringBuffer buffer = new StringBuffer(list[idString]);      
    	buffer.setLength(longString);
    	return buffer;
	}
}
