/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fields;

import ai_2022_0202.person_app.AttributeField;
import java.awt.Component;
import javax.swing.JComponent;
import javax.swing.JTextField;


public class FieldText extends Field {

    private AttributeField txtField;
    public FieldText(String label, String[] values){
    
        super(label,values);
       txtField = new PnlInputName(label);
        Component  component = this.add((Component)txtField);
          ((JComponent)component).setAlignmentX(Component.LEFT_ALIGNMENT); 
          
       
       
    
    }
    
    @Override
    public String returnName() {
    return label;   
    }

    @Override
    public String returnValue() {
        return txtField.returnValue();
 }
    
}
