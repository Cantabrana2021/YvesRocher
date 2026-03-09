import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class CustomQuantityEditor extends DefaultCellEditor {
    private JTextField textField;

    public CustomQuantityEditor() {
        super(new JTextField());
        textField = (JTextField) getComponent();
        textField.setHorizontalAlignment(SwingConstants.RIGHT);

        textField.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != KeyEvent.VK_BACK_SPACE) {
                    e.consume();  // Ignorar la tecla si no es un número o tecla de retroceso
                }
            }

            @Override
            public void keyPressed(KeyEvent e) {
                // No es necesario implementar en este contexto
            }

            @Override
            public void keyReleased(KeyEvent e) {
                // No es necesario implementar en este contexto
            }
        });
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        textField.setText((value != null) ? value.toString() : "");
        return textField;
    }

    @Override
    public Object getCellEditorValue() {
        String input = textField.getText().trim();
        return input.isEmpty() ? null : Integer.parseInt(input);
    }
}
