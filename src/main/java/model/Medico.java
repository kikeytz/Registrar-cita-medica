package model;
public class Medico {
  private final String id, nombre, especialidad, consultorio;
  public Medico(String id, String nombre, String esp, String cons){
    this.id=id; this.nombre=nombre; this.especialidad=esp; this.consultorio=cons;
  }
  public String getId(){ return id; } public String getNombre(){ return nombre; }
  public String getEspecialidad(){ return especialidad; } public String getConsultorio(){ return consultorio; }
}
