package Estructuras.Jerarquicas;

public class NodoBin {
    
    private Object elemento;
    private NodoBin izquierdo;
    private NodoBin derecho;

    public NodoBin(Object elemento, NodoBin izquierdo, NodoBin derecho){
        this.elemento=elemento;
        this.izquierdo=izquierdo;
        this.derecho=derecho;

    }

    //visualizadores
    public Object getElemento(){
        return elemento;
    }
    public NodoBin getIzquierdo(){
        return izquierdo;
    }
    public NodoBin getDerecho(){
        return derecho;
    }

    //modificadores
    public void setElemento(Object elementoNuevo){
        this.elemento=elementoNuevo;
    }

    public void setIzquierdo(NodoBin nuevoIzquierdo){
        this.izquierdo=nuevoIzquierdo;
    }
    public void setDerecho(NodoBin nuevoDerecho){
        this.derecho=nuevoDerecho;
    }

}
