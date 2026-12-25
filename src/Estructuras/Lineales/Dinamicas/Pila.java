package Estructuras.Lineales.Dinamicas;

public class Pila {
    
    private Nodo tope;

    public Pila(){
        this.tope=null;
    }

    public boolean apilar(Object nuevoElemen){
        Nodo nuevo = new Nodo(nuevoElemen, this.tope);//creo un nuevo Nodo con el nuevoElemen y apuntando al tope actual de la pila
        this.tope=nuevo;//apunto el tope al nuevo nodo para terminar de enganchar a los nodos
        return true;
    }
    
    public boolean desapilar(){
        boolean exito=false;
        if(!esVacia()){
            //mientras la pila no este vacia se podra desapilar
            this.tope=tope.getEnlace(); //apunto el tope al siguiente nodo en la pila
            exito=true; 
        }
        return exito;
    }

    public Object obtenerTope(){
        //este metodo devuelve el elemento que se encuentra en el tope de la pila
        Object elemento=null; //asigno el tope en nulo en caso de que la pila este vacia, deberia devolver un null
        if(!esVacia()){
            elemento=this.tope.getElem();//asigno a la variable elemento el valor que tiene tope
        }
        return elemento;
    }

    public boolean esVacia(){
        //la pila solo esta vacia cuando el tope es nulo
        return this.tope==null;
    }

    public void vaciar(){
        //para vaciar por completo la pila solo tengo que setear el tope en nulo
        this.tope=null;
    }

    public Pila clone() {
        Pila clon= new Pila();
        if(!esVacia()){
            //primero me aseguro que la pila a clonar no es vacia
            clon.tope = new Nodo(this.tope.getElem(), null);//al tope de la pila clonada le asigno el elemento tope de la pila original
            Nodo aux1=this.tope.getEnlace();//aux1 apunta al siguiente elemento de la pila original
            Nodo aux2=clon.tope;//aux2 apunta al tope de la pila clonada
            while(aux1!=null){
                //mientras exista un elemento en la pila original, va a ejecutar
                Nodo nuevo = new Nodo(aux1.getElem(), null); 
                aux2.setEnlace(nuevo);
                aux2=nuevo;
                aux1=aux1.getEnlace();
            }
        }
        return clon;
    }

    /* 
    @Override
    public String toString(){
        String s="";
        if(this.tope==null){
            s="[]";
        }else{
            Nodo aux = this.tope;
            s="[";

            while(aux !=null){
                s+=aux.getElem().toString();
                aux=aux.getEnlace();
                
                if(aux!=null){
                    s+=",";
                }
            }
            s +="]";
        }
        return s;
    }*/

}
