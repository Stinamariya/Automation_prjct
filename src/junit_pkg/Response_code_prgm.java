package junit_pkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

import org.junit.Test;

public class Response_code_prgm {

	
	String url="https://www.google.com/";
	@Test
	public void linktest() throws Exception{
		URI ob=new URI(url);
		URL link=ob.toURL();		//convert URI to URL (used to open connections)
		HttpURLConnection con=(HttpURLConnection)link.openConnection();		//used to send request and get response
		
		
		int respcode=con.getResponseCode();
		
		System.out.println("Response code "+respcode);
	}
}
