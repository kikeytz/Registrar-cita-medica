/*
@autor kike
*/
package app;

import View.RegistrarCitaFrame;

public class Main {
  public static void main(String[] args) {
    javax.swing.SwingUtilities.invokeLater(() -> new RegistrarCitaFrame().setVisible(true));
  }
}
