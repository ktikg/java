package aed;

public class Horario {
    private int hora ;
    private int minutos ;

    public Horario(int hora, int minutos) {
        this.hora = hora ;
        this.minutos = minutos ;
    }

    public int hora() {
        return hora;
    }

    public int minutos() {
        return minutos;
    }

    @Override
    public String toString() {
        String Horario = hora + ":" + minutos ;
        return Horario;
    }

    @Override
    public boolean equals(Object otro) {
        boolean otroEsNull = (otro == null) ;
        boolean claseDistinta = (otro.getClass() != this.getClass()) ;
        if (otroEsNull || claseDistinta) {
            return false ;
        }
        Horario otroHorario = (Horario) otro ;
        return (otroHorario.hora == hora) && (otroHorario.minutos == minutos) ;
    }

}
