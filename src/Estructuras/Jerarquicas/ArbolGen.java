package Estructuras.Jerarquicas;

import Estructuras.Lineales.Dinamicas.*;

public class ArbolGen {
    private NodoGen raiz;

    public ArbolGen(){
        this.raiz=null;
    }

    public boolean insertar(Object elemNuevo, Object elemPadre){
        boolean exito;
        if(!esVacio()){
            exito=insertarAux(this.raiz,elemNuevo, elemPadre);
        }else{
            this.raiz=new NodoGen(elemNuevo, null, null);
            exito=true;
        }
        return exito;
    }
    
    private boolean insertarAux(NodoGen n, Object elemento, Object padre){
        boolean resultado=false;
        if (n.getElemento().equals(padre)) {
            NodoGen nuevoNodo= new NodoGen(elemento, null, null);
            //primer caso. donde no tiene hijo izquierdo
            if (n.getHijoIzquierdo()==null) {
                n.setHijoIzquierdo(nuevoNodo);
            }else{
                //segundo caso, donde uso un aux para posicionarme en hijo de mas a la derecha
                NodoGen aux=n.getHijoIzquierdo();
                while (aux.getHermanoDerecho()!=null) { 
                   aux=aux.getHermanoDerecho();
                }
                aux.setHermanoDerecho(nuevoNodo);
            }
            resultado=true;
        }else{
            //recorrido recursivo
            NodoGen hijo=n.getHijoIzquierdo();
            while (!resultado && hijo!=null ) { 
                resultado=insertarAux(hijo, elemento, padre);
                hijo=hijo.getHermanoDerecho();
            }
        }
        return resultado;
    }
    
    //metodo que dice si un nodo pertenece o no al arbol
    public boolean pertenece(Object elemento){
        boolean retorno=false;
        //mientras el arbol no este vacio. procedera a buscar el elemento
        if(!esVacio()){
            retorno=perteneceAux(this.raiz, elemento);
        }
        return retorno;
    }

    /*metodo privado que busca el elemento que se indica y confirma si el
    elemento existe o no dentro del arbol*/
    private boolean perteneceAux(NodoGen n, Object elemento){
        boolean retorno=false;
        if(n.getElemento().equals(elemento)){
            retorno=true;
        } else{
            NodoGen hijo=n.getHijoIzquierdo();
        
            while(hijo!=null && !retorno){
                retorno =perteneceAux(hijo, elemento);
                hijo=hijo.getHermanoDerecho();
            }
        }
        return retorno;
    }
    
    public Object padre(Object elemento){
        Object resultado=null;
        if (!esVacio()) {
            resultado=buscarPadre(this.raiz, elemento);
        }
        return resultado;
    }
    private Object buscarPadre(NodoGen n, Object buscado){
        Object retorno=null;
        if (n != null) {
            NodoGen hijo=n.getHijoIzquierdo();

            while (retorno==null && hijo!=null) { 
                //de esta forma me aseguro que exista un hijo izquierdo antes de preguntar si es el buscado
                if (hijo.getElemento().equals(buscado)) {
                    //si el hijo es buscado, entonces guardo en retorno el valor de N (que seria el padre)
                    retorno=n.getElemento();
                }
                else{
                    //si el hijo izquierdo no es el buscado entonces busco recursivamente usando el hijo izquierdo
                    retorno=buscarPadre(hijo, buscado);
                }
                //busco en los hijos del nodo
                hijo= hijo.getHermanoDerecho();
            }
        }
        return retorno;
    }

    public int nivel(Object elemento){
        int resultado=-1;
        if (!this.esVacio()) {
            resultado=calcularNivel(this.raiz, elemento);
        }
        return resultado;
    }
    private int calcularNivel(NodoGen n, Object buscado){
        int nivel=-1;
        if(n != null){
            if(n.getElemento().equals(buscado)){
                //si encuentro el elemento buscado entonces el nivel se incrementa en uno y lo retorna
                nivel++;
            }
            else{
                NodoGen hijo=n.getHijoIzquierdo();
                while (hijo!= null && nivel==-1) { 
                    nivel=calcularNivel(hijo, buscado);
                    hijo= hijo.getHermanoDerecho();
                }
                if(nivel>-1){
                    //en caso de que el contador de nivel se haya incrementado entonces empieza a sumar 1 por cada nivel
                    nivel++;
                }
            }
        } 
        return nivel;
    }
    
    /* TENGO QUE REVISAR CUAL METODO ES MEJOR
    private int calcularNivel2(NodoGen n, Object buscado, int nivelActual){
        //variante de calcularNivel
        int nivelEncontrado=-1;
        if (n != null) {
            if(n.getElemento().equals(buscado)){
                //cuando encuentra al elemento le asigna el nivelActual
                nivelEncontrado=nivelActual;
            }else{
                //si no encuentro al elemento empiezo a recorrer el arbol
                NodoGen hijo = n.getHijoIzquierdo();

                while (hijo!=null && nivelEncontrado==-1) { 
                    
                    nivelEncontrado=calcularNivel2(n, buscado, nivelActual+1);
                    hijo = hijo.getHermanoDerecho();
                }
            }
        }
        return nivelEncontrado;
    }*/

    public int altura(){
        int altura=-1;
        if (!esVacio()) {
            altura=calcularAltura(this.raiz);
        }
        return altura;
    }

   //metodo recursivo que se usa para calcular la altura
   private int calcularAltura(NodoGen n) {
        int aux=-1;
        int res=-1;
        if (n != null) {
            NodoGen hijo=n.getHijoIzquierdo();
            while (hijo != null) { 
                aux=calcularAltura(hijo);
                if (aux > res) {
                    res=aux;
                }
                hijo=hijo.getHermanoDerecho();
            }
            res++;

        }
        return res;
    }

    /*Metodo que crea una lista con el camino de elementos que hay
   entre el elemento ingresado y la raiz del arbol*/
    public Lista ancestros(Object elemento){
        Lista retorno = new Lista();
        //si la raiz es nula, deberia retornar solo la lista nula
        if(this.raiz != null){
            ancestrosAux(this.raiz, elemento, retorno);
        }
        return retorno;
    }

    /*Metodo recursivo que recorrera el arbol y armara la lista*/
    private boolean ancestrosAux(NodoGen raiz, Object elemento, Lista lista){
        boolean retorno=false;
        //usa un boolean para comprobar que la lista fue creada de manera exitosa
        //vamos a recorrer el arbol en preorden asta encontrar el elemento
        if(raiz!=null){
            //en caso de que el elemento este en raiz, lo agrega
            //incluyendo que en el paso recursivo la nueva raiz lo tenga
            if(raiz.getElemento().equals(elemento)){
                lista.insertar(raiz.getElemento(), lista.longitud()+1);
                retorno= true;
            } else{
                //parte del recorrido del arbol
                NodoGen hijo=raiz.getHijoIzquierdo();
                while(!retorno && hijo!=null){
                    //se ejecutara mientras no haya encontrado al elemento buscado y "hijo" tenga hermanos derechos
                    retorno = ancestrosAux(hijo, elemento, lista);
                    hijo=hijo.getHermanoDerecho();
                }
                if(retorno){
                    //este if sirve para agregar a todos los nodos que son ancestros del nodo buscado
                    lista.insertar(raiz.getElemento(), lista.longitud()+1);
                }
            }
        
        }
        return retorno;
    }

    public void vaciar(){
        this.raiz=null;
    }

    public boolean esVacio(){
        return this.raiz==null;
    }

    public ArbolGen clone(){
        ArbolGen clon = new ArbolGen();
        if(!this.esVacio()){
            //verifico que el arbol no esta vacio
            //luego clono la raiz del arbol
            clon.raiz = new NodoGen(this.raiz.getElemento(), null, null);
            //relizamos el llamado recursivo
            cloneAux(this.raiz, clon.raiz);
        }
        return clon;
    }
    private void cloneAux(NodoGen raiz, NodoGen raizClone){ 
        if(raiz != null){
            //vamos a evaluar que el nodo raiz no se anull
            //en este caso vamos a clonar el elemento de los hijos de raiz
            NodoGen aux = raiz.getHijoIzquierdo();
            if(aux != null){
                //si el hijo izquierdo el arbol original no es nulo entonces
                //al hijo izquierdo de la raiz del clon lo seteo con un nuevo nodo con el elemento del hijo izquierdo del arbol original
                raizClone.setHijoIzquierdo(new NodoGen(aux.getElemento(), null, null));
                //nos pocicionamos en el HI de el nodoClon
                NodoGen auxClone = raizClone.getHijoIzquierdo();
                while(aux.getHermanoDerecho() != null){
                    //sin contar con el hijo izquierdo, clono los demas hijos de la raiz, osea mientra exista hermano derechos
                    aux = aux.getHermanoDerecho();
                    auxClone.setHermanoDerecho(new NodoGen(aux.getElemento(), null, null));
                    auxClone = auxClone.getHermanoDerecho();
                }
                //reseteo los valores de aux y auxClone para que tengan el hijo izquierdo de la raiz
                aux = raiz.getHijoIzquierdo();
                auxClone = raizClone.getHijoIzquierdo();
                while(aux != null){
                    //empiezo la llamadas recursiva
                    cloneAux(aux, auxClone);
                    aux = aux.getHermanoDerecho();
                    auxClone = auxClone.getHermanoDerecho();
                }
            }
        }
    }
    
    /* 
    @Override
    public String toString(){
        return toStringAux(this.raiz);
    }*/
    private String toStringAux(NodoGen n){
        String s="";
        if(n != null){
            //visita del nodo n
            s+=n.getElemento().toString()+ "-->";
            NodoGen hijo = n.getHijoIzquierdo();
            while(hijo != null){
                s +=hijo.getElemento().toString();
                if(hijo.getHermanoDerecho()!=null){
                    s+=",";
                }
                hijo = hijo.getHermanoDerecho();
            }
            //comienza recorrido de los hijos de n llamado recursivamente
            //para que cada hijo agregue su subcadena a la general
            hijo = n.getHijoIzquierdo();
            while(hijo != null){
                s+="\n" + toStringAux(hijo);
                hijo = hijo.getHermanoDerecho();
            }
            return s;
        }
        return s;
    }



    public Lista listarPreorden(){
        Lista salida = new Lista();
        listarPreordenAux(this.raiz, salida);
        return salida;
    }
    private void listarPreordenAux(NodoGen n, Lista ls){
        if(n != null){
            //visita el nodo n
            ls.insertar(n.getElemento(), ls.longitud()+1);
            //llamados recursivos con los hijos de n
            NodoGen hijo = n.getHijoIzquierdo();
            while(hijo != null){
                listarPreordenAux(hijo, ls);
                hijo = hijo.getHermanoDerecho();
            }
            
        }
    }
    
    public Lista listarInorden(){
            Lista salida = new Lista();
            listarInordenAux(this.raiz, salida);
            return salida;
    }
    private void listarInordenAux(NodoGen n, Lista lista){
        if(n != null){
            //llamado recursivo con el primer hijo de n
            if(n.getHijoIzquierdo() != null){
                listarInordenAux(n.getHijoIzquierdo(), lista);
            }
            lista.insertar(n.getElemento(), lista.longitud()+1);
            if(n.getHijoIzquierdo() != null){
                NodoGen hijo = n.getHijoIzquierdo().getHermanoDerecho();
                while(hijo != null){
                    listarInordenAux(hijo, lista);
                    hijo = hijo.getHermanoDerecho();
                }
            }
        }
    }

    public Lista listarPosorden(){
        Lista salida = new Lista();
        listarPosordenAux(this.raiz, salida);
        return salida;

    }
    private void listarPosordenAux(NodoGen n, Lista lista){
        if(n != null){
            NodoGen aux = n.getHijoIzquierdo();
            while(aux != null){
                listarPosordenAux(aux, lista);
                aux = aux.getHermanoDerecho();
            }
            lista.insertar(n.getElemento(), lista.longitud() +1);
        }
    }

    public Lista listarNiveles(){
        //vamos a usar una cola para iterar
        Lista lista = new Lista();
        Cola q = new Cola();
        if(this.raiz !=null){
            //si el arbol no esta vacio entonces agrega la raiz como primer elemento
            q.poner(this.raiz);
        }
        
        while(!q.esVacia()){
            NodoGen aux = (NodoGen) q.obtenerFrente();
            q.sacar();
            lista.insertar(aux.getElemento(), lista.longitud() + 1);
            aux = aux.getHijoIzquierdo();
            while(aux != null){
                q.poner(aux);
                aux = aux.getHermanoDerecho();
            }
        }
        return lista;
    }

}
