package View;

import controller.CitaController;
import model.Cita;

import javax.swing.*;
import java.awt.*;

public class RegistrarCitaFrame extends JFrame {
  private final JTextField txtNss = new JTextField(12);
  private final JButton btnBuscar = new JButton("Buscar");
  private final JList<String> lstMedicos = new JList<>();
  private final JTextArea txtDetalle = new JTextArea(12, 36);
  private final JButton btnApartar = new JButton("Apartar slot demo");
  private final CitaController controller = CitaController.defaultController();

  public RegistrarCitaFrame() {
    super("Registrar cita médica");
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setSize(900, 560);
    setLocationRelativeTo(null);

    JPanel left = new JPanel(new BorderLayout(8,8));
    JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
    top.add(new JLabel("NSS:"));
    top.add(txtNss);
    top.add(btnBuscar);
    left.add(top, BorderLayout.NORTH);
    left.add(new JScrollPane(lstMedicos), BorderLayout.CENTER);

    JPanel right = new JPanel(new BorderLayout(8,8));
    txtDetalle.setEditable(false);
    right.add(new JScrollPane(txtDetalle), BorderLayout.CENTER);
    right.add(btnApartar, BorderLayout.SOUTH);

    JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, right);
    split.setDividerLocation(340);
    add(split);

    // eventos
    btnBuscar.addActionListener(e -> {
      try {
        var data = controller.buscarPorNss(txtNss.getText().trim());
        txtDetalle.setText(data.pacienteInfo());
        lstMedicos.setListData(data.nombresMedicos());
      } catch (IllegalArgumentException ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
      }
    });

    lstMedicos.addListSelectionListener(e -> {
      if (!e.getValueIsAdjusting()) {
        var idx = lstMedicos.getSelectedIndex();
        if (idx >= 0) txtDetalle.setText(controller.detalleMedico(idx));
      }
    });

    btnApartar.addActionListener(e -> {
      int idx = lstMedicos.getSelectedIndex();
      if (idx < 0) {
        JOptionPane.showMessageDialog(this, "Selecciona un médico", "Aviso", JOptionPane.INFORMATION_MESSAGE);
        return;
      }
      Cita cita = controller.apartarDemo(idx); // slot de ejemplo
      JOptionPane.showMessageDialog(this,
          "Cita creada:\n" + cita.toString(), "Confirmación", JOptionPane.INFORMATION_MESSAGE);
    });
  }
}
