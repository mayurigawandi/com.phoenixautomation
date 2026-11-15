package com.api.utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {
	
	private ConfigManager() {
		//Now this is the private constructor which will be created only in this class. So we are creating the restriction for other class that they should not create object.
	}

	private static Properties prop=new Properties(); //Created the object only once so created with static.
	private static String path="config/config.properties";
	private static String env="";
	static {
		//Now to insted of making that path too lenghty we will use the contextclassLoader() and getResourceAsStream method and which return the input Stream 
		env = System.getProperty("env","qa");//if env is not passed then use default as qa passed here 
		env=env.toLowerCase().trim();
		System.out.println("-----------------Env-----------------"+env);
		
	switch("env") {
	case "qa":
		if(env=="qa") {
			path="config/config.qa.properties";
			break;
		}
		case "dev":
			if(env=="dev") {
				path="config/config.dev.properties";
				break;
				}
		default:
			path="config/config"
					+ ".properties";
			break;
	
	}
		
		InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
		if(input==null) {
			throw new RuntimeException("The file is not found at path "+path);
		}
		try {
			
			prop.load(input);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}//this is the static block because file loading operation to be happened only once so created for that


	public static String readProperty(String key) throws IOException {

		return prop.getProperty(key);


	}

}
