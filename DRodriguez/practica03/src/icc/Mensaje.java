/**
 *Programa que simula los mensajes de una contestadora con sus respectivas caracteristicas
 *Objetivo trabajar con la creacion de metodos
 *@author Rodriguez Espinosa Diomedis Estefany
 *@version 1.0
 */
public class Mensaje{
    private String contenido;
    private boolean escuchado;

    /**Metodo constructor que recibe el contenido de un mensaje
     *@param mensaje - contenido del mensaje
     */
    public Mensaje(String mensaje){
	contenido = mensaje;
	escuchado = false;	
    }

    /**Metodo constructor que recibe un mensaje y si fue escuchado
     *@param mensaje - contenido del mensaje
     *@param escuchado - si fue escuchado el mensaje o no
     */
    public Mensaje(String mensaje, boolean escuchado){
	this.contenido = mensaje;
	this.escuchado = escuchado;
    }

    /**Metodo de acceso a el contenido
     *@return mensaje
     */
    public String getContenido(){
	return contenido;
    }

    /**Metodo modificador del mensaje
     *@param mensaje - contenido del mensaje
     */
    public void setContenido(String mensaje){
	contenido = mensaje;
    }

    /**Metodo para saber si el mensaje fue escuchado o no
     *@return - Si fue escuchado o no, true o false
     */
    public boolean getEscuchado(){
	return escuchado;
    }

    /**Metodo modificador de escuchado
     *@param escuchado - saber si el mensaje fue escuchado
     */
    public void setEscuchado(boolean escuchado){
	this.escuchado = escuchado;
    }

    /**Metodo que devuelve el cuerpo del mensaje y cambia el valor de escuchado
     *@return el contenido del  mensaje
     */
    public String escuchar(){
	escuchado = true;
	return contenido;
    }
    /**Metodo que verifica el valor actual de escuchado
     *@return true o false
     */
    public boolean fueEscuchado(){
	return this.escuchado;
    }
}
