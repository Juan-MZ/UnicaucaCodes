package dominio;
import java.io.*;
import java.util.ArrayList;
public class Archivo {
	
	private File archivo;
	private BufferedReader archivoEntrada;
	private PrintWriter archivoSalida;
	
	public Archivo() {
		archivo=new File("src\\Archivo.txt");
		if(archivo.exists()==false) {
			try {
				archivo.createNewFile();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
	}
	
	/*public void Archivo2(){
		
		try {
			archivoEntrada= new BufferedReader(new FileReader("src\\Entrada.txt"));
			archivoSalida =new PrintWriter(new FileWriter("src\\Salida.txt")); 
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	*/
	public ArrayList<String[]> leerArchivo(){
		
		String lineaArchivo="";
		String[] lineaPartida=null;
		ArrayList<String[]> lineas= new ArrayList<String[]>();
		
		try {
			archivoEntrada= new BufferedReader(new FileReader(archivo));
			while(lineaArchivo!=null){
				lineaArchivo=archivoEntrada.readLine();
				if(lineaArchivo!=null) {
					
					lineaPartida=lineaArchivo.split(" ");
					lineas.add(lineaPartida);
					/*for (int i = 0; i < lineaPartida.length; i++) {
						lineas.add(lineaPartida[i]);
					}*/
				}
			}
			archivoEntrada.close();
			
		} catch (Exception e) {
			System.out.println("¡Ha ocurrido un error!");
			e.getMessage();
		}
		
		return lineas;
	}
	
	public void escribirArchivo(String cadena) {
		try {
			archivoSalida= new PrintWriter(new FileWriter(archivo,true));
			archivoSalida.println(cadena);
			archivoSalida.close();
		} catch (IOException e) {
			System.out.println("Ha ocurrido un error");
			e.printStackTrace();
		}
		
	}
/*	public String[] leerArchivoUnaLinea(){
		
		String [] contenedor=null;
		ArrayList<String>lineasPartida=new ArrayList<String>();
		
		for (int i = 0; i < lineas.size(); i++) {
			contenedor= (lineas.get(i).toString()).split(" ");
			for (int j = 0; j < contenedor.length; j++) {
				lineasPartida.add(contenedor[j]);
			}
		}
		for (int i = 0; i < lineasPartida.size(); i++) {
			System.out.println("---"+lineasPartida.get(i));
		}
		
		
		//return contenedor;
	}*/

}
