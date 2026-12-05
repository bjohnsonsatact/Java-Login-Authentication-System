/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package util;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.FileSystems;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import org.json.simple.parser.JSONParser;

/**
 *
 * @author nbarn
 */
public class DataMgr {

    //used to store the file name
    private final String fileDir = "Data/";
    private String filePath = "";

    public DataMgr(String fileName)
    {
        //create the 'Data' folder to store the json files
        //if it doesn't exist
        File theDir = new File(fileDir);
        if (!theDir.exists()){
            theDir.mkdirs();
        }

        //store the name of the json file 
        filePath = FileSystems.getDefault().getPath(fileDir + fileName + ".json").toAbsolutePath().toString();        
    }
    
    
    public void writeToJson(ArrayList<?> dataList)
    {            
        try
        {
            //convert the list to json format
            Gson gson = new Gson();  //create Gson object
            String jsonDataList = gson.toJson(dataList); 
 
            //write the string to the file
            try (Writer writer = new FileWriter(filePath)) 
            {
               gson.toJson(jsonDataList, writer);
               writer.close();
            }            
        }
        catch (Exception ex)
        {
            //JOptionPane.showMessageDialog(null, ex.getStackTrace());
        }
    }
    
    
    public ArrayList<?> readFromJson(TypeToken listDataTypeToken)
    {
        try
        {
            // Check if the specified file exists or not
            File file = new File(filePath); 
            if (!file.exists()) { return new ArrayList<>(); }                
                
            //read everything in the file
            try(Reader reader = new FileReader(filePath))
            {
                Gson gson = new Gson(); //create Gson object
                JSONParser parser = new JSONParser(); //create JSONParser
                Object obj = parser.parse(reader); // parse the json files
                reader.close(); //close the reader
                
                //return the created list
                return gson.fromJson(obj.toString(), listDataTypeToken.getType() ); 
            }          
        }
        catch (Exception ex)
        {
            //JOptionPane.showMessageDialog(null, ex.getStackTrace());
        }

        return null;
    }
          
}
