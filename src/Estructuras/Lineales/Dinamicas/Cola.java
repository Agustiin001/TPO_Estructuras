package Estructuras.Lineales.Dinamicas;

public class Cola {
    
    private Nodo fin;
    private Nodo frente;

    public Cola(){}

    public boolean poner(Object elementoNuevo){
        boolean exito=true;
        Nodo nuevo= new Nodo(elementoNuevo,null);
        if(esVacia()){
            //cuando la cola esta vacia, al agregar un elemento nuevo, el frente y el fin deberia apuntar al elemento nuevo
            this.frente=nuevo;
        }
        else{
            this.fin.setEnlace(nuevo);//seteo el enlace del ultimo nodo para que apunte al nodo nuevo
        }
        this.fin=nuevo; //en cualquiera de lo dos dos casos hay que modificar el fin para que apunte al nuevo nodo
        return exito;
    }

    public boolean sacar(){
        boolean exito=true;
        if(this.frente==null){
            //si el frente es nulo entonces la cola esta vacia
            exito=false;
        }
        else{
            //el nodo que aputa a frente, pasa a apuntar al siguiete elemento
            this.frente=this.frente.getEnlace();
            if(this.frente==null){
                //si al momento de desapilar, la cola queda vacia entonces seteo el fin a nulo
                this.fin=null;
            }
        }
        return exito;
    }
    
    public Object obtenerFrente(){
        //retorna el frente de la fila
        Object elemento= null;
        if(!esVacia()){
            elemento=this.frente.getElem();
        }
        return elemento;
    }

    public void vaciar(){
        this.frente=null;
        this.frente=null;

    }
    public boolean esVacia(){
        //si el frente es nulo entonces la cola esta vacia
        return this.frente==null;
    }

    public Cola clone(){
        Cola clon = new Cola();
        if(!esVacia()){
            clon.frente= new Nodo(this.frente.getElem(), null);//al frente del clon le agrego un nuevo nodo con el elemento que tiene el frente de la cola original
            Nodo aux1=this.frente.getEnlace();//aux1 apunta al siguiente nodo de la cola original
            Nodo aux2=clon.frente;
            while(aux1!=null){
                //mientras aux1 sea distinto a nulo la cola tendra elementos para seguir copiando
               Nodo nuevo = new Nodo(aux1.getElem(), null);//primero creo un nodo con el elemento de aux1 
               aux2.setEnlace(nuevo);   //conecto al nodo de aux2 con el nuevo nodo
               aux2=nuevo;  //aux2 pasa a apuntar al nuevo nodo
               aux1=aux1.getEnlace();   
            }
            clon.fin=aux2;  //una vez que se copian todos los elementos, apunto el fin del clon a aux2 que fue el ultimo elemento que cargo a la cola
        }
        return clon;
    }

   /* 
    @Override
    public String toString(){
        String s="";
        if(esVacia()){
            s="[]";
        }
        else{
            Nodo aux = this.frente;
            s+="[";
            while(aux!=null){
                s+=aux.getElem().toString();
                aux=aux.getEnlace();
                if(aux!=null){
                    s+=",";
                }

            }
            s+="]";
        }
        return s;
    }*/

}
