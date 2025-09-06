package aed;
// elem1.compareTo(elem2) devuelve un entero. Si es mayor a 0, entonces elem1 > elem2

public class ABB<T extends Comparable<T>> implements Conjunto<T> {
    private Nodo _raiz;
    private int _cardinal;

    private class Nodo {
        T valor;
        Nodo izquierdo;
        Nodo derecho;
        Nodo padre;

    
        Nodo(T v) { 
            valor = v;
            izquierdo = null;
            derecho = null;
            padre = null;
        }
        
    }

    public ABB() {
        _raiz = null;
        _cardinal = 0;
    }

    public int cardinal() {
        return _cardinal;
    }

    public T minimo(){
        Nodo actual = _raiz ;
        while (actual != null && actual.izquierdo != null) {
            actual = actual.izquierdo;
        }
        return actual.valor;
    }   

    public T maximo(){
        Nodo actual = _raiz ;
        while (actual != null && actual.derecho != null) {
            actual = actual.derecho;
        }
        return actual.valor;
    }

    public void insertar(T elem){
        Nodo actual = _raiz;
        Nodo padre = actual;
        Nodo nuevo = new Nodo(elem);
        if (_raiz == null) {
            _raiz = nuevo ;
            _cardinal = 1;
        }else {
            if(pertenece(elem) == false) {
                _cardinal += 1;
                while (actual != null){
                    padre = actual;
                    if (elem.compareTo(actual.valor) > 0) {
                        actual = actual.derecho;
                    }else {
                        actual = actual.izquierdo;
                    }  
                }
                  
                nuevo.padre = padre;
                if (elem.compareTo(padre.valor) > 0) {
                    padre.derecho = nuevo;
                }else {
                    padre.izquierdo = nuevo;
                }
            }
        }
    }

    

    public boolean pertenece(T elem){
        boolean res = false;
        Nodo actual = _raiz;
        while (actual != null || res != true){
            if(actual == null || _cardinal == 0) {
                return false;
            }
            if (elem.compareTo(actual.valor) == 0){
                return true;
            } else if (elem.compareTo(actual.valor) > 0) {
                actual = actual.derecho;
            }else {
                actual = actual.izquierdo;
            }
        }

        return res;
    }

    public void eliminar(T elem){
        Nodo elimiNodo = _raiz;
        Nodo elimiNodoPadre = _raiz;
        if (pertenece(elem) == true) {
            _cardinal -= 1;
            while (elem.compareTo(elimiNodo.valor) != 0){
                elimiNodoPadre = elimiNodo ;
                if (elem.compareTo(elimiNodo.valor)>0) {
                    elimiNodo = elimiNodo.derecho;
                }else {
                    elimiNodo = elimiNodo.izquierdo;
                }
            }
            if (elem == _raiz.valor){
                if (_raiz.izquierdo == null && _raiz.derecho == null) {
                    _raiz = null ;
                } else if (_raiz.izquierdo != null && _raiz.derecho == null) {
                    _raiz = _raiz.izquierdo ;
                } else if (_raiz.izquierdo == null && _raiz.derecho != null){
                    _raiz = _raiz.derecho ;
                } 
            
            } else {
                if (elimiNodo.izquierdo == null && elimiNodo.derecho==null){
                    if (elem.compareTo(elimiNodoPadre.valor) > 0) {
                        elimiNodoPadre.derecho = null;
                    }else {
                        elimiNodoPadre.izquierdo = null;
                    }
                } else if (elimiNodo.izquierdo != null && elimiNodo.derecho == null) {
                    if (elem.compareTo(elimiNodoPadre.valor) > 0){
                        elimiNodoPadre.derecho = elimiNodo.izquierdo ;
                    }else {
                        elimiNodoPadre.izquierdo = elimiNodo.izquierdo ;
                    }
                } else if (elimiNodo.izquierdo == null && elimiNodo.derecho != null) {
                    if (elem.compareTo(elimiNodoPadre.valor) > 0){
                        elimiNodoPadre.derecho = elimiNodo.derecho ;
                    }else {
                        elimiNodoPadre.izquierdo = elimiNodo.derecho ;
                    }
                }   
            }
            if (elimiNodo.izquierdo != null && elimiNodo.derecho!= null) {
                Nodo miniNodo = elimiNodo.derecho ;
                while (miniNodo.izquierdo != null) {
                    miniNodo = miniNodo.izquierdo;
                }
                eliminar(miniNodo.valor);
                elimiNodo.valor = miniNodo.valor;
                _cardinal += 1;
            }
        }
    }
    


    public String toString(){
        String res = "{" ;
        java.util.List<T> a = new java.util.ArrayList<>(_cardinal);
        while (_raiz != null) {
            T minimo = minimo();
            if (_cardinal != 1) {
                res += minimo + ",";
            } else {
                res += minimo ;
            }
            a.add(minimo);
            eliminar(minimo);
        }
        for (int i = 0 ; i < a.size() ; i++){
            insertar(a.get(i));
        }
        res += "}";
        return res;
    }

    private class ABB_Iterador implements Iterador<T> {
        private Nodo _actual;

        public ABB_Iterador() {
            _actual = null ;
        }

        public boolean haySiguiente() {            
            return _actual.derecho != null;
        }
    
        public T siguiente() {
            if (_actual == null){
                _actual = _raiz;
                while (_actual.izquierdo != null) {
                    _actual = _actual.izquierdo;
                }
                return _actual.valor;
            } else { 
                if (_actual.derecho != null) {
                    _actual = _actual.derecho;
                    while (_actual.izquierdo != null) {
                        _actual = _actual.izquierdo;
                    }
                    return _actual.valor;
                } else {
                    Nodo y = _actual.padre;
                    
                    if (_actual == y.izquierdo){
                        _actual = y;
                        return _actual.valor;
                    }
                    while (y!= null && _actual==y.derecho){
                        _actual = y;
                        y = y.padre;
                    }
                    if (_actual == y.izquierdo) {
                        _actual=_actual.padre;
                    }
                    return _actual.valor;
                }
            }
        }
    }



    public Iterador<T> iterador() {
        return new ABB_Iterador();
    }

}
