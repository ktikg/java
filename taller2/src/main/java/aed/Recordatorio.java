package aed;

public class Recordatorio {
    private String mensaje ;
    private Fecha fecha ;
    private Horario horario ;

    public Recordatorio(String mensaje, Fecha fecha, Horario horario) {
        this.mensaje = mensaje ;
        this.fecha = new Fecha (fecha);
        this.horario = horario ;
    }

    public Horario horario() {
        
        return horario;
    }

    public Fecha fecha() {
        Fecha fechaCopiada = new Fecha(fecha) ;
        return fechaCopiada;
    }

    public String mensaje() {

        return mensaje;
    }

    @Override
    public String toString() {
        String recordatorioMensaje = mensaje + " @ " + fecha + " " + horario ;
        return recordatorioMensaje;
    }

    @Override
    public boolean equals(Object otro) {
        boolean otroEsNull = (otro == null) ;
        boolean claseDistinta = (otro.getClass() != this.getClass()) ;
        if (otroEsNull || claseDistinta) {
            return false ;
        }
        Recordatorio otrorRecordatorio = (Recordatorio) otro ;
        return (otrorRecordatorio.mensaje == mensaje) && (otrorRecordatorio.fecha == fecha) && 
               (otrorRecordatorio.horario == horario) ;
    }
}


