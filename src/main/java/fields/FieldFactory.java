/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fields;

/**
 *
 * @author ilank
 */
public class FieldFactory {
    public static Field Generate(FieldType type,String label,String[] values){
        
        switch(type){
            
            case FieldType.TEXT: return new FieldText(label,values);
            case FieldType.COMBO: return new FieldCombo(label,values);
            case FieldType.RADIO: return new FieldRadio(label,values);
        
        }
    return null;
    }
}
