package Estructuras.Lineales.Dinamicas;

public class Lista {
    private Nodo cabecera;

    public Lista(){}

    public boolean insertar(Object nuevoElemento, int pos){
        boolean exito=true;
        if(pos < 1 || pos > this.longitud()+1){
            //en caso de que quiera poner en una posicion invalida
            exito = false;
        }else{
            if(pos==1){
                //si la posicion es la primera entonces apunto la cabecera al nodo nuevo
                //a su ves pongo el enlace del nodo nuevo apuntando al nodo que la cabecera apuntaba antes
                this.cabecera=new Nodo(nuevoElemento, this.cabecera);
            }
            else{
                Nodo aux = this.cabecera;
                int i=1;
                while(i < pos-1){
                    //apunto aux al nodo anterior a la posicion seleccionada
                    aux=aux.getEnlace();
                    i++;
                }
                Nodo nuevo = new Nodo (nuevoElemento, aux.getEnlace()); //conecto al nodo nuevo con el que estaba en la pos elegida
                aux.setEnlace(nuevo);   //conecto el nodo de la pos anterior con el nuevo nodo
            }
        }
        return exito;
    }

    public boolean eliminar(int pos){
        boolean exito=false;
        if(!esVacia() && (pos>0 && pos<longitud()+1)){
            //primero verifico que la lista no sea vacia y que la posicion a eleminar sea una posicion valida de lo contrario el exito queda en false
            exito=true;
            if(pos==1){
                //el caso de que la posicion a eliminar sea la primera
                this.cabecera=cabecera.getEnlace();
            }else{
                Nodo aux=this.cabecera;
                int i=1; 
                while(i+1<pos){
                    //posiciono a aux en un nodo anterior al nodo a eliminar
                    aux=aux.getEnlace();
                    i++;
                }
                aux.setEnlace(aux.getEnlace().getEnlace()); //seteo ese enlace al nodo siguiente del nodo a eliminar
            }
          
        }
        return exito;
    }

    public Object recuperar(int pos){
        //recupera un elemento de una posicion especifica, la precondicion es que la posicion sea valida
        Object elemento=null;
       
        if(!esVacia() && (pos>=1 && pos<=longitud())){
            Nodo aux=this.cabecera;
            int i=1;
            while(i!=pos){
                //mientras que i no se encuentre en la posicion, seguira buscando
                aux=aux.getEnlace();
                i++;
            }
            elemento=aux.getElem();

        }
        return elemento;  

    }

    public int localizar(Object elementoBuscado){
        int posicion=-1;
        
        if(!esVacia()){
            //primero verifico que la lista no esta vacia
            Nodo aux = this.cabecera;
            boolean encontrado=false;
            int i=1;

            while(aux!=null && !encontrado){
                //se ejecutara hasta que encuentre la primera aparacion del elemento
                //o hasta que se quede sin elemento en la lista
                if(aux.getElem().equals(elementoBuscado)){
                    encontrado=true;
                    posicion=i;
                }
                i++;
                aux=aux.getEnlace();
            }
        }
        return posicion;
    }

    public int longitud(){
        int cantidad=0;
        Nodo aux=this.cabecera;
        while (aux!=null) {
            cantidad++;
            aux=aux.getEnlace();
        }
        return cantidad;
    }

    public boolean esVacia(){
        //si la cabecera es nula, la lista esta vacia
        return this.cabecera==null;
    }

    public void vaciar(){
        //para vaciar la lista, solo basta con apuntar la cabera a null
        this.cabecera=null;
    }

    public Lista clone(){
        Lista clon = new Lista();
        if(!esVacia()){
            //antes de clonar la lista, me aseguro que la lista no este vacia
            clon.cabecera=new Nodo(this.cabecera.getElem(),null);//a la cabecera del clon le asigno el elemento de la cabecera original
            Nodo aux= this.cabecera.getEnlace();
            Nodo aux2=clon.cabecera;
            while(aux != null){
                aux2.setEnlace(new Nodo(aux.getElem(), null));//seteo el enlace del aux2 a un nuevo nodo con el elemento aux que es sig elemt en la lista
                //avanzo una posicion en aux y aux2
                aux=aux.getEnlace();
                aux2=aux2.getEnlace();
            }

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
            Nodo aux = this.cabecera;
            s+="[";
            while(aux != null){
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
