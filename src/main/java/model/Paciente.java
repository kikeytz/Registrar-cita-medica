package model;
public class Paciente {
  private final String nss; private final String nombre;
  public Paciente(String nss, String nombre){ this.nss=nss; this.nombre=nombre; }
  public String getNss(){ return nss; } public String getNombre(){ return nombre; }
}
