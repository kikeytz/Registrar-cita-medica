package repo.mem;
import model.Cita;
import java.util.*;
public class CitaRepoMem {
  private final List<Cita> citas = new ArrayList<>();
  public void create(Cita c){ citas.add(c); }
  public List<Cita> all(){ return List.copyOf(citas); }
}
