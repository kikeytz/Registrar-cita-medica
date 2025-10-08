package controller;

import model.*;
import repo.mem.*;

import java.time.LocalDateTime;
import java.util.List;

public class CitaController {
  private final PacienteRepoMem pacienteRepo;
  private final MedicoRepoMem medicoRepo;
  private final CitaRepoMem citaRepo;
  private Paciente ultimoPacienteBuscado = null;

  public static CitaController defaultController() {
    return new CitaController(new PacienteRepoMem(), new MedicoRepoMem(), new CitaRepoMem());
  }

  public CitaController(PacienteRepoMem p, MedicoRepoMem m, CitaRepoMem c) {
    this.pacienteRepo = p; this.medicoRepo = m; this.citaRepo = c;
  }

  public ResultadoBusqueda buscarPorNss(String nss) {
    var pac = pacienteRepo.findByNss(nss).orElseThrow(() -> new IllegalArgumentException("NSS no encontrado"));
    ultimoPacienteBuscado = pac;
    var medicos = medicoRepo.list();
    return new ResultadoBusqueda(pac, medicos);
  }

  public String detalleMedico(int index) {
    var m = medicoRepo.list().get(index);
    return "Médico: %s\nEspecialidad: %s\nConsultorio: %s\nDisponibilidad: %s"
        .formatted(m.getNombre(), m.getEspecialidad(), m.getConsultorio(), "Lun–Vie 9–14, 16–18");
  }

  public Cita apartarDemo(int indexMedico) {
    var pac = ultimoPacienteBuscado != null ? ultimoPacienteBuscado : pacienteRepo.any();
    var med = medicoRepo.list().get(indexMedico);
    var fechaHora = LocalDateTime.now().plusDays(1).withHour(9).withMinute(0).withSecond(0).withNano(0);
    var cita = new Cita("C-" + System.currentTimeMillis(), pac, med, fechaHora, "CONFIRMADA");
    citaRepo.create(cita);
    return cita;
  }

  // --- DTO simple ---
  public record ResultadoBusqueda(Paciente paciente, List<Medico> medicos) {
    public String pacienteInfo() { return "Paciente: %s\nNSS: %s".formatted(paciente.getNombre(), paciente.getNss()); }
    public String[] nombresMedicos() { return medicos.stream().map(Medico::getNombre).toArray(String[]::new); }
  }
}
