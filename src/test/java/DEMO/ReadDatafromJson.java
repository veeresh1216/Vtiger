package DEMO;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;

public class ReadDatafromJson {
@Test
public void readdata() throws FileNotFoundException, IOException, ParseException {
	
	JSONParser parser=new JSONParser();
	Object obj=parser.parse(new FileReader(".\\src\\test\\resources\\commonData.json"));
	JSONObject jobj=(JSONObject)obj;
	System.out.println(jobj.get("browser"));
	System.out.println(jobj.get("username"));
	System.out.println(jobj.get("password"));
	System.out.println(jobj.get("url"));
	
}
}
