package Estructuras.Lineales.Dinamicas;

public class Nodo {
    private Object elemento;
    private Nodo enlace;

    public Nodo(Object elemento, Nodo enlace){
        this.elemento=elemento;
        this.enlace=enlace;
    }
    //modificadores
    public void setElemento(Object elemento){
        this.elemento=elemento;
    }

    public void setEnlace(Nodo enlace){
        this.enlace=enlace;
    }

    //visualizadores
    public Object getElem(){
        return elemento;
    }
    public Nodo getEnlace(){
        return enlace;
    }

}
