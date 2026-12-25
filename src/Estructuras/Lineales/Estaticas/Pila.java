package Estructuras.Lineales.Estaticas;

public class Pila {
    
    private Object[] arreglo;
    private int tope;
    private static final int TAMANIO=20;

    public Pila(){
        this.arreglo= new Object[TAMANIO];
        this.tope=-1;
    }

    public boolean apilar(Object elemento){
        boolean exito;
        if(this.tope+1>=TAMANIO){
            exito=false;
        }else{
            this.tope++;
            this.arreglo[tope]=elemento;
            exito=true;
        }
        return exito;
    }

    public boolean desapilar(){
        boolean exito=false;
        if(!esVacia()){
            arreglo[this.tope]=null;
            this.tope--;
            exito=true;
        }
        return exito;
    }

    public Object obtenerTope(){
        Object elemento=null;
        if(!esVacia()){
            //verificamos que la pila no este vacia
            //si la pila esta vacia deberia retornar un null, ya que no hay elementos en la pila
            elemento=arreglo[this.tope];
        }
        
        return elemento;
    }

    public boolean esVacia(){
        //si la posicion de tope es -1 quiere decir que esta vacia
        return this.tope==-1;
    }

    
    public void vaciar(){
        //para vaciar la pila estatica, recorro uno por uno los elementos poniendo en null cada casillero
        //la pila tiene un tamaño fijo asique uso un for que recorre desde la posicion tope hasta la posicion 0
        for(int i=this.tope; i>=0; i--){
            arreglo[i]=null;
        }
        this.tope=-1; //al finalizar pongo el valor de tope en -1 para terminar de completar el metodo vaciar
    }

    public Pila clone(){
        Pila pilaClon= new Pila();
        //la pila estatica tiene una cantidad fija de elementos que siempre va desde 0 asta la posicion de tope
        for(int i=0; i<=this.tope; i++){
            //uso un for que recorre desde la primera posicion asta tope, y apilo los elementos en dicho orden
            pilaClon.arreglo[i]=this.arreglo[i];
        }
        pilaClon.tope=this.tope; //actualizo el tope de la pilaClon al mismo valor del tope de la pila original
        return pilaClon;
    
    }
    
    /* 
   @Override
    public String toString() {
        String s = "";

        if (esVacia()) {
            s = "[]";
        } else {
            int aux = this.tope;
            s ="[";
            while (aux >=0) {
                s += arreglo[aux].toString();
                aux--; 

                if (aux >=0) { 
                    s += ",";
                }
            }
            s +="]";
        }
        return s;
    }*/

}
