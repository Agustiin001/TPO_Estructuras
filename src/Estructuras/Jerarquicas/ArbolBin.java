package Estructuras.Jerarquicas;
import Estructuras.Lineales.Dinamicas.*;//el arbol binario va a usar lista y cola

public class ArbolBin {
    
    private NodoBin raiz;

    public ArbolBin(){
        this.raiz = null;
    }


    public boolean insertar(Object elemNuevo, Object elemPadre, char lugar){
        boolean exito=true;
        if(this.raiz == null){
            //si la raiz es nula. el primer elemento se almacena en la raiz
            this.raiz = new NodoBin (elemNuevo, null, null);
        }else{
            //si el arbol no esta vacio. busco el nodo padre
            NodoBin nPadre = obtenerNodo(this.raiz, elemPadre);

            if (nPadre != null) {
                if (lugar == 'I' && nPadre.getIzquierdo() == null) {
                    nPadre.setIzquierdo(new NodoBin(elemNuevo, null, null));

                }else if (lugar == 'D' && nPadre.getDerecho() == null) {
                    nPadre.setDerecho(new NodoBin(elemNuevo, null, null));
                
                }else{
                    exito = false;
                }
            }else{
                exito = false;
            }
        }

        return exito;
    }

    private NodoBin obtenerNodo(NodoBin nodo, Object buscado){
        NodoBin resultado = null;
        if (nodo != null) {
            if (nodo.getElemento().equals(buscado)) {
                //si el elemento del nodo actual es el buscado, entonces lo retorna
                resultado = nodo;
            }else{
                //en caso contrario, sigue buscando. empezando primero por el hijo izquierdo
                resultado = obtenerNodo(nodo.getIzquierdo(), buscado);

                if(resultado==null){
                    //si buscado por el lado izquierdo no lo encontro, entonces busca por el lado derecho
                    resultado = obtenerNodo(nodo.getDerecho(), buscado);
                }
            }
        }
        return resultado;
    }

    public boolean insertarPorPosicion(Object elemNuevo, int posPadre, char posHijo) {
        boolean exito = false;
        if (this.raiz != null) {
            int[] contador = {1}; // contador de posición preorden
            NodoBin nodoPadre = obtenerNodoPorPosicion(this.raiz, posPadre, contador);
    
            if (nodoPadre != null) {
                if (posHijo == 'I' && nodoPadre.getIzquierdo() == null) {
                    nodoPadre.setIzquierdo(new NodoBin(elemNuevo, null, null));
                    exito = true;
                } else if (posHijo == 'D' && nodoPadre.getDerecho() == null) {
                    nodoPadre.setDerecho(new NodoBin(elemNuevo, null, null));
                    exito = true;
                }
            }
        }
    
        return exito;
    }
    private NodoBin obtenerNodoPorPosicion(NodoBin nodo, int posicionBuscada, int[] contador) {
        NodoBin resultado = null;
    
        if (nodo != null) {
            if (contador[0] == posicionBuscada) {
                resultado = nodo;
            } else {
                contador[0]++;
    
                resultado = obtenerNodoPorPosicion(nodo.getIzquierdo(), posicionBuscada, contador);
    
                if (resultado == null) {
                    resultado = obtenerNodoPorPosicion(nodo.getDerecho(), posicionBuscada, contador);
                }
            }
        }
        return resultado;
    }

    public Object padre(Object elemento) {
       /*este metodo recibe un elemento y devuelve los datos del nodo padre si es que lo tiene*/
        Object elementoPadre = null;
        // Si el árbol no está vacío
        if (!esVacio()) {
            elementoPadre = buscarPadre(this.raiz, elemento);
        }
        return elementoPadre;
    }
    
    private Object buscarPadre(NodoBin nodo, Object elemento) {
    /*metodo privado que recorrera el arbol en busca del elemento dado para retoranar los valores del padre */
        Object resultado = null;
        if (nodo != null) {
            // Verificamos hijo izquierdo
            if (nodo.getIzquierdo() != null) {
                //compruebo que el arbol tenga hijo izquierdo
                if (nodo.getIzquierdo().getElemento().equals(elemento)) {
                    //si dicho hijo es el elemento dado asigno a resultado el elemento del nodo, que seria su padre
                    resultado = nodo.getElemento();
                } else {
                    //sino bajo a su hijo izquierdo
                    resultado = buscarPadre(nodo.getIzquierdo(), elemento);
                }
            }
            // Si no se encontró en el izquierdo, buscamos en el derecho
            //en caso de encontrar el elemento por la parte izquierda, resultado ya no sera nulo entonces la condicion no se ejecutara.
            if (resultado == null && nodo.getDerecho() != null) {
                //pregunto si el hijo derecho es el elemento buscado
                if (nodo.getDerecho().getElemento().equals(elemento)) {
                    resultado = nodo.getElemento(); //si es asi, asigno a resultado el elemento del nodo.
                } else {
                    //sino bajo por su parte derecha 
                    resultado = buscarPadre(nodo.getDerecho(), elemento);
                }
            }
        }
        return resultado;
    }

    public int nivel(Object elemento) {
        /*este metodo recibe un elemento y despues retorna a que altura esta dicho elemento */
        int nivelElemento = -1;
        //si el arbol esta vacio el elemento que deberia retornar es -1
        if (!esVacio()) {
            //si partimos de la raiz entonces el nivel seria 0, pero si el elemento no esta en el arbol retorna -1
            nivelElemento = calcularNivel(this.raiz, elemento, 0); 
        }
        return nivelElemento;
    }

    private int calcularNivel(NodoBin nodo, Object elemento, int nivelActual) {
        int resultado = -1;
        if (nodo != null) {
            if (nodo.getElemento().equals(elemento)) {
                //si el elemento en donde estamos parados es el buscado entonces asignamos a resultado el nivelActual que tengamos en el momento
                resultado = nivelActual;
            }else {
                //sino empiezo a bajar por el lado izquierdo sumando 1 al nivel actual (porque bajamos en el arbol a otro nivel)
                resultado = calcularNivel(nodo.getIzquierdo(), elemento, nivelActual + 1);
                if (resultado == -1) {
                    //si no encontramos al elemento bajando por la izquierda el valor de resultado sera -1(porque todavia no se encontro)
                    //bajamos para el lado derecho del arbol
                    resultado = calcularNivel(nodo.getDerecho(), elemento, nivelActual + 1);
                }
            }
        }
        return resultado;
    }

    public int altura() {
        //devuelve la altura del arbol
        int alturaArbol=-1;
        if(!esVacio()){
            //si el arbol no esta vacio calculara su altura. si el arbol esta vacio su altura sera de -1 indicando que esta vacio
            alturaArbol=alturaAux(this.raiz);
        }
        return alturaArbol;
    }

    private int alturaAux(NodoBin nodo){
        int resultado;
        if(nodo == null) {
            //cuando el nodo sea nulo indica que es una hoja por lo que el resultado es -1
            resultado = -1;
        }else {
            int alturaIzquierda = alturaAux(nodo.getIzquierdo());//recorro primero la parte izquierda
            int alturaDerecha = alturaAux(nodo.getDerecho());
            resultado = Math.max(alturaIzquierda, alturaDerecha) + 1; //comparo a ambas alturas y a la altura mayor le sumo uno y lo almaceno
        }
        return resultado;
    }

    public Boolean esVacio(){
        //si la raiz es nula, entonces el arbol esta vacio
        return this.raiz==null;
    }

    public void vaciar(){
        /*pongo el valor de la raiz en nulo, de esta manera se perdera la referencia a los 
         hijos de dicha raiz (si es que lo tiene). vaciando el arbol por completo*/
        this.raiz=null;
    }

    public Lista listarPreorden(){
        Lista list = new Lista();
        listarPreordenAux(this.raiz, list);
        return list;
    }
    private void listarPreordenAux(NodoBin nodo, Lista lis){
        if (nodo != null) {
            lis.insertar(nodo.getElemento(), lis.longitud()+1);

            //recorre a sus hijos en preorden
            listarPreordenAux(nodo.getIzquierdo(), lis);
            listarPreordenAux(nodo.getDerecho(), lis);     
           }

    }

    public ArbolBin clone() {
        ArbolBin clon = new ArbolBin();
        if (this.raiz != null) {
            clon.raiz = new NodoBin(this.raiz.getElemento(), null, null);
            auxClone(this.raiz, clon.raiz);
        }
        return clon;
    }
    
    
    private void auxClone(NodoBin original, NodoBin clon) {
        //este metodo que es privado va a clonar el arbol
        // clonar parte izquierda
        if (original.getIzquierdo() != null) {
            //si el subArbol tiene hijo izquierdo entonces va crear un nuevo nodo con los valores del nodo del arbol original y lo va a conectar al lado izquierdo del arbol clon
            NodoBin izquierdoClon = new NodoBin(original.getIzquierdo().getElemento(), null, null); 
            clon.setIzquierdo(izquierdoClon); 
            //avanza por el lado izquierdo
            auxClone(original.getIzquierdo(), izquierdoClon);
        }
        //clonar parte derecha
        if (original.getDerecho() != null) {
            //hace lo mismo pero con los elementos de la derecha en caso de que tenga
            NodoBin derechoClon = new NodoBin(original.getDerecho().getElemento(), null, null);
            clon.setDerecho(derechoClon);
            //avanza por el lado derecho
            auxClone(original.getDerecho(), derechoClon);
        }
    }

    /* 
    @Override
    public String toString() {
        String resultado = "";
    
        if (!esVacio()) {   
            resultado = auxToString(this.raiz);
        }
        return resultado;
    }*/
    private String auxToString(NodoBin nodo) {
        String resultado = "";
        if (nodo != null) {
            resultado += nodo.getElemento().toString() + ":"; //agrego el elemento del nodo y ':' para luego definir HI e HD si es que tiene
            NodoBin izquierdo = nodo.getIzquierdo();
            NodoBin derecho = nodo.getDerecho();
            // Concatenamos la información de los hijos (si es que tiene)
            //primero del hijo izquierdo
            if (izquierdo != null) {
                resultado += " HI:" + izquierdo.getElemento().toString();
            } else {
                //si no tiene hijo izquierdo agrega '-' para decir que no tiene
                resultado += " HI:-";
            }
            //segundo del hijo derecho
            if (derecho != null) {
                resultado += " HD:" + derecho.getElemento().toString();
            } else {
                resultado += " HD:-";
            }
            resultado += "\n"; // la cadena hace un salto de linea
            // Recorremos hijos recursivamente
            resultado += auxToString(izquierdo);
            resultado += auxToString(derecho);
        }
        return resultado;
    }

    public Lista listarInorden(){
        Lista list = new Lista();
        listarInordenAux(this.raiz, list);
        return list;
    }
    private void listarInordenAux(NodoBin nodo, Lista lis){
        if(nodo != null ){
            listarInordenAux(nodo.getIzquierdo(), lis);
            lis.insertar(nodo.getElemento(), lis.longitud()+1);
            listarInordenAux(nodo.getDerecho(), lis);

        }
    }

    public Lista listarPosorden(){
        Lista list = new Lista();
        listarPosordenAux(this.raiz, list);
        return list;
    }

    private void listarPosordenAux(NodoBin nodo, Lista lis){
        if (nodo != null ) {
            listarPosordenAux(nodo.getIzquierdo(), lis);
            listarPosordenAux(nodo.getDerecho(), lis);
            lis.insertar(nodo.getElemento(), lis.longitud()+1);
        }
        
    }

    public Lista listarPorNiveles(){
        Cola cola = new Cola();
        Lista list = new Lista();

        if(this.raiz != null){
            //siempre que el arbol no este vacio
            cola.poner(this.raiz);//el primer elemento sera la raiz
        }
       

        while (!cola.esVacia()) { 
            //mientra la cola no este vacia repetira su ejecucion listando todos los elementos en la lista
            NodoBin nodoActual = (NodoBin) cola.obtenerFrente();  //nodoActual apunta al frente de la cola. conforme avanze la ejecucion el frente de la cola ira modificando sus valores
            list.insertar(nodoActual.getElemento(), list.longitud()+1); // guardo el elemento en la lista
            cola.sacar();//saco el frente que ya fue almacenado
            if(nodoActual.getIzquierdo()!=null){
                //verifico que el nodoActual (que es un nodo de arbol) tiene hijo izquierdo
                cola.poner(nodoActual.getIzquierdo());//si tiene hijo izquierdo entonces lo almaceno en la cola
            }
            if(nodoActual.getDerecho()!=null){
                //lo mismo que el bloque anterior pero con el hijo derecho
                cola.poner(nodoActual.getDerecho());
            }
        }
        return list;
    }

}
