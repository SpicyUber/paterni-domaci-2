/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fields;

import static java.awt.Component.LEFT_ALIGNMENT;
import java.awt.Dimension;
import java.awt.Font;
import java.util.LinkedList;
import java.util.List;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import static javax.swing.SwingConstants.*;

/**
 *
 * @author ilank
 */
public class FieldRadio extends Field {

    private List<JRadioButton> buttons;
    public FieldRadio(String label, String[] values) {
        super(label, values);
        
        JLabel lbl = new JLabel(label+" :  ");
        this.add(lbl);
        lbl.setFont(lbl.getFont().deriveFont(Font.BOLD));
        lbl.setAlignmentX(LEFT_ALIGNMENT);
        
        
        buttons = new LinkedList<>();
        ButtonGroup group = new ButtonGroup();
        if(values.length==0)return;
        JRadioButton rb = new JRadioButton(values[0],true);
        group.add(rb);
        rb.setAlignmentX(LEFT);
        buttons.add(rb);
        add(rb);
        for(int i =1;i<values.length;i++){ rb = new JRadioButton(values[i]);rb.setAlignmentX(LEFT);
        rb.setPreferredSize(new Dimension(64, rb.getPreferredSize().height));
        rb.setMinimumSize(new Dimension(32,rb.getPreferredSize().height));
        rb.setMaximumSize(new Dimension(128, rb.getPreferredSize().height));
        buttons.add(rb);add(rb);group.add(rb);}
    }

    @Override
    public String returnName() {
       return label.replace(" ", "");   }

    @Override
    public String returnValue() {
       for(JRadioButton rb : buttons){
       if(rb.isSelected())return rb.getText();
       } return "None"; }
    
}
