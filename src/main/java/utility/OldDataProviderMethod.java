package utility;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

//public class DataProviderMethod {
//	
//		
//	@DataProvider(name="dp")
//    public String[] readJson() throws IOException, ParseException
//   {
//	JSONParser jsonParser=new JSONParser();
//	FileReader reader= new FileReader(".\\jsonfile\\employee.json");
//	
//	Object obj= jsonParser.parse(reader); //using object parsedata from json file//this normal object
//	
//	//now convert into json object:(convert java to json object)
//	
//	JSONObject empjsonobj=(JSONObject)obj;
//	
//	JSONArray userdetails=(JSONArray)empjsonobj.get("details");//return json array that why we used here typecast
//	
//	String arr[]=new String[userdetails.size()];//read the data from json array and save the data from java array
//	
//	for(int i=0;i<userdetails.size();i++)
//	{
//		//inside the array every element is an json array:
//		
//		JSONObject user=(JSONObject)userdetails.get(i);//etracting the variable stored into the json object
//		String userget=(String)user.get("username");
//		
//		String pwdget=(String)user.get("password");
//		
//		String PortOrigin=(String)user.get("Port of Origin");
//		
//		String Portdeparture=(String)user.get("Port of Departure");
//		
//		String number=(String)user.get("number");
//		
//		
//		
//		//add usernamepwd java array:
//		
//		arr[i]=userget+","+pwdget;//saved into 1st index
//		
//	}
//	return arr;
//	
//	
//   }
//	
//		
//}	
	
	
	
	
	
	
	
	
	
	
	



