/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ai_2022_0202.person_app;

import fields.FieldType;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
 

/**
 *
 * @author ilank
 */
public class Configuration {
    private static Configuration instance;
private static FieldType genderFieldType, countryFieldType;
    private static void update() throws IOException {
        genderFieldType = FieldType.TEXT;
        countryFieldType = FieldType.TEXT;
       File file = new File("config.bin");
       if(!file.exists())return;
       FileInputStream is = new FileInputStream(file);
      byte[] bytes = is.readAllBytes();
      String data = new String(bytes);
      String[] tokens = data.split(";");
      if(tokens.length<2)return;
      int[] enums = new int[tokens.length];
      genderFieldType= FieldType.values()[Integer.parseInt(tokens[0])];
      countryFieldType= FieldType.values()[Integer.parseInt(tokens[1])];
      
      
    
    }
    
    private Configuration(){
   
        
    
    }
    public static Configuration GetConfiguration() throws IOException{
    
        
        if(instance == null){update();instance = new Configuration();}
        
        
        return instance;
    }
    
    public FieldType GetGenderFieldType(){return genderFieldType;}
    public FieldType GetCountryFieldType(){return countryFieldType;}
    
    public void save(FieldType genderFieldType,FieldType countryFieldType) throws FileNotFoundException, IOException{
        this.genderFieldType = genderFieldType;
        this.countryFieldType = countryFieldType;
        File file = new File("config.bin");
        file.createNewFile();
        String data = ""+(genderFieldType.ordinal())+ ";"+(countryFieldType.ordinal());
        FileOutputStream os = new FileOutputStream(file);
        os.write(data.getBytes());
        
        
    
    }
}
