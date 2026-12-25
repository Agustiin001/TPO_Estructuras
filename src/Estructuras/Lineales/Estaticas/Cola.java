package Estructuras.Lineales.Estaticas;

public class Cola {
    
    private Object[] arreglo;
    private int frente;
    private int fin;
    private static final int TAMANIO=20;

    public Cola (){
        this.arreglo=new Object[TAMANIO];
        this.frente=0;
        this.fin=0;

    }

    public boolean poner(Object elemento){
        boolean exito=true;
        if(this.frente==(this.fin+1)%TAMANIO){
            //el caso donde la cola esta llena
            exito=false;
        }else{
            this.arreglo[this.fin]=elemento;
           this.fin=(this.fin+1)%TAMANIO;
        }
        return exito;
        
    }

    public boolean sacar(){
        boolean exito=true;
        if(this.esVacia()){
            exito=false;
        }
        else{
            this.arreglo[this.frente]=null;
            this.frente=(this.frente+1)%TAMANIO;
            //poner una condicion para sacar el ultimo elemento?
        }
        return exito;
    }
    
    public Object obtenerFrente(){
       Object elemento=null;
       if(!esVacia()){
            elemento=this.arreglo[this.frente];
       }
       return elemento;
    }

    public boolean esVacia(){
        //cuando la dirreccion de frente es igual a final, entonces la cola esta vacia
        return this.frente==this.fin;
    
    }
    
    public void vaciar(){

        while(!esVacia()){
            arreglo[this.frente]=null;//seteo el frente a nulo
            this.frente=(frente+1)%TAMANIO; //modifico su frente

        }
        //reseteo los parametros de final y frente
        this.frente=0;
        this.fin=0;
        

    }

    @Override
    public Cola clone() {
        Cola clon=new Cola();
        int aux=this.frente;
        int i=0;

        while (aux != this.fin) {
            /*mientra la cola tenga elemento frente deberia ser distinto que fin, por ende si la lista esta vacia desde el principio
            el while no entraria*/
            clon.arreglo[i]=this.arreglo[aux];
            aux=(aux+1)%TAMANIO;//Modifico el fin de la cola para que cuadre con el final del la cola original
            i++;
        }
        clon.frente=0;
        clon.fin=i;
        return clon;
    }

        
    
    /* 
    @Override
    public String toString(){
        String s="";
        if(this.esVacia()){
            s="[]";
        }else{
            s+="[";
            int aux=this.frente;
            
            while(aux!=this.fin){
                //mientra el aux que recorra la cola sea distinta a la posicion fin que es nula, se seguira ejecutando
                s+=arreglo[aux].toString();
                aux=(aux+1)%TAMANIO;//ajusto la posicion de aux dependiendo del arreglo

                if(aux!=this.fin){
                    //depues de sumar el aux en 1, vuelvo a verificar que no sea igual al final
                    //indica que hay otro elemento que agregar
                    s+=",";
                }
            }
            s+="]";
        }
        return s;
    }*/

        
}
