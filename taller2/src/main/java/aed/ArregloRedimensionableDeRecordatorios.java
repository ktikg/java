package aed;

class ArregloRedimensionableDeRecordatorios {
    private Recordatorio [] arregloDeRecordatorios ;
    private int longitud ;
    private int capacidad ;


    public ArregloRedimensionableDeRecordatorios() {
        this.longitud = 0 ;
        this.capacidad = 2 ;
        this.arregloDeRecordatorios = new Recordatorio[capacidad] ;

    }

    public int longitud() {
        return longitud;
    }

    public void agregarAtras(Recordatorio i) {
        if (longitud == capacidad) {
            capacidad += 1 ;
            Recordatorio[] nuevoArreglo = new Recordatorio[capacidad] ;
            for ( int n = 0; n < longitud ; n ++) {
                nuevoArreglo[n] = arregloDeRecordatorios[n];
            }
            nuevoArreglo[longitud] = i ;
            arregloDeRecordatorios = nuevoArreglo ;
        }
        else {
            arregloDeRecordatorios[longitud ] = i ;
        }
        longitud += 1 ;
    }

    public Recordatorio obtener(int i) {
        return arregloDeRecordatorios[i];
    }

    public void quitarAtras() {
        Recordatorio [] nuevoArreglo = new Recordatorio[capacidad] ;
        for (int i = 0; i < (longitud - 1) ; i++) {
            nuevoArreglo [i] = arregloDeRecordatorios[i] ;
        }
        arregloDeRecordatorios = nuevoArreglo ;
        longitud -= 1;
    }

    public void modificarPosicion(int indice, Recordatorio valor) {
        arregloDeRecordatorios[indice] = valor ;
    }

    public ArregloRedimensionableDeRecordatorios(ArregloRedimensionableDeRecordatorios vector) {
        ArregloRedimensionableDeRecordatorios nuevoArreglo = new ArregloRedimensionableDeRecordatorios () ;
        for (int i = 0; i < longitud; i++) {
            nuevoArreglo[i] = vector[i] ;
        }
    }

    public ArregloRedimensionableDeRecordatorios copiar() {
        // Implementar
        return null;
    }
}
