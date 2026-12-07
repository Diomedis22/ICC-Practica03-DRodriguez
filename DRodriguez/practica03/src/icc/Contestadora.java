import java.util.Scanner;
/**
 *Programa que simula una contestadora
 *Objetivo trabajr con la creacion de arreglos
 *@athor Rodriguez Espinosa Diomedis Estefany
 *@version 1.0
 */
public class Contestadora{
    private Mensaje[] mensajes;

    /**
     *Constructor por omision
     */
    public Contestadora(){
	this.mensajes = new Mensaje[10];
    }

    /**Constructor que recibe la capacidad de mensajes de la contestadora
     *@param maximo - tamaño de la contestadora
     */
    public Contestadora(int maximo){
	if(maximo > 0){
	    mensajes = new Mensaje[maximo];
	}else{
	    throw new Error( "Ese no es un numero maximo valido para una contestadora");
	}
    }

    /**Metodo que añade mensajes a la contestadora
     *@param nuevoMensaje - nuevo mensaje añadido
     */
    public void agregarMensaje(Mensaje nuevoMensaje){
	for(int i=0; i< mensajes.length; i++){
	    if(mensajes[i] == null || mensajes[i].fueEscuchado()){
		mensajes[i] = nuevoMensaje;
		return;
	    }
	}
	System.out.println("La Contestadora esta llena!");	
    }

    /**Metodo que te muestra el mensaje mas reciente en la contestadora
     */
    public void escucharMensaje(){
	for(int i = mensajes.length -1; i>=0; i--){
	    if(mensajes[i] != null && mensajes[i].fueEscuchado() == false){
		System.out.println(mensajes[i].escuchar());
		return;
	    }
	}
	System.out.println("Todos los mensajes fueron escuchados");
	
    }
    /**
     *Metodo que te muestra los mensajes no nulos de la contestadora
     *y que no hayan sido escuchados
     */
    public void escucharMensajes(){
        int contador = 0;
        for (int i = 0; i < mensajes.length; i++) {
            if (mensajes[i] != null && mensajes[i].fueEscuchado() == false) {
                contador++;
                System.out.println("Mensaje " + contador + ": " + mensajes[i].escuchar());
            }
        }

        if(contador > 0){
            System.out.println(contador + " mensaje(s) escuchados");
        }else{
            System.out.println("No hay mensajes");
        }
    }

    /**
     *Metodo principal que ejecuta le menu de la contestadora
     */
    public static void main(String [] args){
	Contestadora c = new Contestadora();
	Scanner in = new Scanner(System.in);
	int respuesta= 0;
	while(respuesta !=4){
	    System.out.println("Contestadora");
	    System.out.println("1. Agregar mensaje");
	    System.out.println("2. Revisar mensaje reciente");
	    System.out.println("3. Revisar mensajes");
	    System.out.println("4. Salir");
	    System.out.print("Selecciona la opcion --> ");
            respuesta = in.nextInt();
	    if(respuesta == 1){
		String contenido;
	        System.out.print("Introduce Mensaje --> ");
		in.nextLine();
	        contenido = in.nextLine();
	        Mensaje m = new Mensaje(contenido);
	        c.agregarMensaje(m);
	    }else if(respuesta == 2){
		c.escucharMensaje();
   	    }else if(respuesta == 3){
		c.escucharMensajes();
	    }else if(respuesta == 4){
		System.out.println("Saliendo..");
	    }else{
		System.out.println("Opcion no valida");
	    }
	}
    }
}
