package repo.mem;
import model.Paciente;
import java.util.*;
public class PacienteRepoMem {
  private final List<Paciente> data = List.of(new Paciente("1234567890", "Ana López"));
  public Optional<Paciente> findByNss(String nss){ return data.stream().filter(p->p.getNss().equals(nss)).findFirst(); }
  public Paciente any(){ return data.get(0); }
}
