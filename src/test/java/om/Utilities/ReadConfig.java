package om.Utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class ReadConfig {


	public static Properties properties;
	public ReadConfig() {
		File file = new File("./Configuration/data.properties");
		FileInputStream fs;
		try {
			fs = new FileInputStream(file);
			properties = new Properties();
			properties.load(fs);
		}
		 catch (Exception e) {
				e.printStackTrace();
			}
		
	}
	
	public String getApplicationurl() {
		String url = properties.getProperty("applicationurl");
		return url;
	}
	
	public String getBrowser() {
		String browser = properties.getProperty("browser");
		return browser;
	}
	
	public String getuserName() {
		String username = properties.getProperty("username");
		return username;
	}
	
	public String getPassword() {
		String password = properties.getProperty("password");
		return password;
	}
	
}
