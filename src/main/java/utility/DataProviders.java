package utility;

import java.io.IOException;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import pojo.DetailsTest;



public class DataProviders{
	
	@DataProvider(name="employeejson")
	public Object[][] getemployeedata() throws IOException
	{
		String jsonPath = "/jsonfiles/employee.json";   // ------please change the path for json folder
		                                     // ------please change the path for json folder
		List<DetailsTest> data = new Gson().fromJson(Utility.getJsonData(System.getProperty("user.dir")+jsonPath),
				new TypeToken<List<DetailsTest>>(){}.getType());//convert json into a list of userdetails
		return data.stream()
		        .map(DetailsTest -> new Object[] { DetailsTest })                           //----------Change the object as per requirement
		        .toArray(Object[][]::new);		

	}
	
	

}
