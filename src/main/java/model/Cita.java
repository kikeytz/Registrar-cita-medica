package model;
import java.time.LocalDateTime;
public class Cita {
  private final String id; private final Paciente paciente; private final Medico medico;
  private final LocalDateTime fechaHora; private final String estado;
  public Cita(String id, Paciente p, Medico m, LocalDateTime fh, String estado){
    this.id=id; this.paciente=p; this.medico=m; this.fechaHora=fh; this.estado=estado;
  }
  @Override public String toString(){
    return "Folio: "+id+"\nPaciente: "+paciente.getNombre()+"\nMédico: "+medico.getNombre()+
           "\nConsultorio: "+medico.getConsultorio()+"\nFecha/hora: "+fechaHora+"\nEstado: "+estado;
  }
}
