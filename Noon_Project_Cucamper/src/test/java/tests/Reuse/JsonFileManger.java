
package tests.Reuse;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public class JsonFileManger {
    public LinkedHashMap <String,Object> jsonData;
    public JsonFileManger(String path){
        try {
            jsonData = new Gson().fromJson(
                    new FileReader(path),new TypeToken<LinkedHashMap<String, Object>>() {}.getType());

        }
        catch (Exception e) {
            e.printStackTrace();
        }

    }
    public Object  getValue(String key){
        return  jsonData.get(key);
    }
    public ArrayList getArrayList(String Key){
        return ((ArrayList<String>)jsonData.get(Key));
    }

}
