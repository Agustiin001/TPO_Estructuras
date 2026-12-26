package Estructuras.Conjuntistas.Estaticas;

public class HeapMin {
    
    private Comparable[] heap;
    private int ultimo;
    private int TAMANIO = 20;

    public HeapMin(){
        this.heap = new Comparable[TAMANIO];
        this.ultimo = 0;

    }
    public boolean insertar(Comparable elemento){
        boolean exito=false;
        if (this.ultimo<TAMANIO-1) {
          //mientras tenga espacio en el arreglo inserto el elemnto
           this.ultimo++;
            heap[ultimo]=elemento;
            hacerSubir(ultimo);
            exito=true;
        }
        return exito;
    }
    private void hacerSubir(int posElemento){
        //metodo privado en donde hago subir al elemento si es necesario
        int posPadre;
        Comparable temp = this.heap[posElemento];
        boolean salir = false;
        
        while(!salir && posElemento>1){
            posPadre = posElemento / 2; //obteno la posicion del padre del nodo
            
            if (this.heap[posElemento].compareTo(this.heap[posPadre]) < 0) {
                //el elemento es menor que su padre. por lo que hay que cambiarlos
                this.heap[posElemento]= this.heap[posPadre];
                this.heap[posPadre] = temp;
                posElemento = posPadre; // si el elemento fue cambiado, entonces se encontrara en la posicion de su padre
            }else{
                salir=true;
            }

        }

        
    }

    public boolean eliminarCima(){
        boolean exito;
        if(this.esVacio()){
            //arbol vacio
            exito=false;
        }else{
            //saca la raiz y pone la ultima hoja en su lugar
            this.heap[1] = this.heap[ultimo];
            this.ultimo--;
            //reestablece la propiedad de heap minimo
            hacerBajar(1);
            exito=true;            
        }
        return exito;
    }
    private void hacerBajar(int posPadre){
        int posH;
        Comparable temp = this.heap[posPadre];
        boolean salir = false;

        while(!salir){
            //asignamos a posH el valor de la posicion del HI
            posH = posPadre * 2;
            if (posH <= this.ultimo) {
                //tiene hijo izquierdo
                if(posH < this.ultimo){
                    //tiene hijo derecho
                    if (this.heap[posH+1].compareTo(this.heap[posH]) < 0) {
                        posH++;
                        
                    }
                }
            
                //compara al hijo menor con el padre
                if(this.heap[posH].compareTo(temp) < 0){
                    //el hijo es menor que el padre. los intercambia
                    this.heap[posPadre] = this.heap[posH];
                    this.heap[posH] = temp;
                    posPadre = posH;
                }else{
                    //el padre es manor que sus hijos, esta bien ubicado
                    salir = true;
                }

            }else{
                //el temp es hoja, esta bien ubicado
                salir = true;
            }

            
        }

    }
    public boolean esVacio(){
        return this.ultimo==0;
    }

    public void vaciar(){
        for(int i = 1; i<=this.ultimo; i++){
            //pongo en null todos los elementos del arreglo
            heap[i]=null;
        }
        ultimo=0; //el valor de ultimo de un arbol vacio es 0
    }

    public Comparable recuperarCima(){
        Comparable elemento= null;
        if(!esVacio()){
            //solo si el arbol no esta vacio 
            elemento=this.heap[1]; // la posicion 1 sera mi cima o raiz
        }
        return elemento;
    }

      
    public HeapMin clone(){
         HeapMin clon = new  HeapMin();
        //clonamos toda la estrcutura del arreglo
        for (int i = 1; i <= this.ultimo; i++) {
            clon.heap[i] = this.heap[i]; 
        }
        //clonamos la referencia a la ultima pocision insertada
        clon.ultimo = this.ultimo;
        //retornamos el arbol clonado
        return clon;
    }

    /* 
    @Override
    public String toString(){
        String retorno=" ";
        if (!this.esVacio()) {
            int i=1;
            while(i<=ultimo){
                retorno += this.heap[i]+"-> HI: ";

                //hijo izquierdo
                if(i * 2  <= this.ultimo){
                    //caso de que tenga hijo izquierdo
                    retorno += this.heap[i*2];
                }else{
                    retorno+= "-";
                }

                retorno += " HD: ";
                //hijo derecho
                if(i*2 + 1 <= this.ultimo){
                    retorno += this.heap[i*2 +1];
                }else{
                    retorno += "-";
                }

                retorno += "\n"; //salto de linea
                i++; 
            }
        }
        return retorno;
    }*/

}
