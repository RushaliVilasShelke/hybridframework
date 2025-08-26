package utility;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadDataFromJsonFile {

	public static void main(String[] args) throws IOException, ParseException{
	
		JSONParser jsonparser=new JSONParser();//pass json file .\\Resource\\JsonFile
		
		 FileReader reader=new FileReader("./jsonfiles/employee.json");//before parsing load data from json file
		
		Object obj= jsonparser.parse(reader); //using object parsedata from json file//this normal object
		
		//now convert into json object:(convert java to json object)
		
		JSONObject empjsonobj=(JSONObject)obj;
		
		String fname=(String)empjsonobj.get("FirstName") ; //extract and return the value in string
		
		String lname=(String)empjsonobj.get("lastName") ; 
		
		System.out.println("First name:"+fname);
		System.out.println("Last name:"+lname);
		
		//address-json array-array-consists of multiple address
		
		JSONArray array=(JSONArray)empjsonobj.get("address");//this is basically array contain 2 arrays this json array that why we have to typecast here
		
		//we have to iterate how many element are their in the array:
		
		for(int i=0;i<array.size();i++) {
		
			JSONObject address=(JSONObject)array.get(i);//this element are json array that why we used typecasting here
			//address : from this address we extract city and state,street
			
		   String street=(String)address.get("Street");
		   String city=(String)address.get("city");
		   String state=(String)address.get("State");
		   
		   System.out.println("Address of "+i+"is...................");
		   System.out.println("Street:"+street);
		   System.out.println("city:"+city);
		   System.out.println("State:"+state);
			
		}
		
			
	}

}
