package junit_pkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

import org.junit.Test;

public class Linkvalidation {
	
	String url="https://www.google.com/";
	@Test
	public void linktest() throws Exception
	{
		URI ob=new URI(url);    //verify the text is in link format
		URL link=ob.toURL();   //convert URI to URL 
		HttpURLConnection con=(HttpURLConnection)link.openConnection();
		
		int respcode=con.getResponseCode();
		System.out.println("response code"+respcode);
		
	}

}
