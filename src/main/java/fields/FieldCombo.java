/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fields;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.geom.AffineTransform;
import javax.swing.JComboBox;
import javax.swing.JLabel;

/**
 *
 * @author ilank
 */
public class FieldCombo extends Field {

    private JComboBox comboBox;

    public FieldCombo(String label, String[] values) {
        super(label, values);

        JLabel lbl = new JLabel(label+" :  ");
        this.add(lbl);
        lbl.setFont(lbl.getFont().deriveFont(Font.BOLD));
        lbl.setAlignmentX(LEFT_ALIGNMENT);

        comboBox = new JComboBox(values);

        this.add(comboBox);
        comboBox.setAlignmentX(LEFT_ALIGNMENT);
            comboBox.setPreferredSize(new Dimension(64, comboBox.getPreferredSize().height));
        comboBox.setMinimumSize(new Dimension(64, comboBox.getPreferredSize().height));
        comboBox.setMaximumSize(new Dimension(128, comboBox.getPreferredSize().height));
        
    }

    @Override
    public String returnName() {
        return label.replace(" ", "");
    }

    @Override
    public String returnValue() {
  return comboBox.getSelectedItem().toString(); }
    
}
