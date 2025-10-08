package repo.mem;
import model.Medico;
import java.util.*;
public class MedicoRepoMem {
  private final List<Medico> data = List.of(
    new Medico("M1","Dr. Ramos","Cardiología","201"),
    new Medico("M2","Dra. Pérez","Medicina Interna","105"),
    new Medico("M3","Dr. Vázquez","Dermatología","310"));
  public List<Medico> list(){ return data; }
}
