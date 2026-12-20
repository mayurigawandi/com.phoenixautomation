package com.api.utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigManagerOLD {

	private ConfigManagerOLD() {
		// Now this is the private constructor which will be created only in this class.
		// So we are creating the restriction for other class that they should not
		// create object.
	}

	// This is most memory efficient code why becaues if 100 of tests are there they
	// reading the properties so hundread time object will be created.
	// Hundread times the readProperty method will call and every time the
	// properties object, file object, fileReadr object will be created but the file
	// is same
	// so why we have to read it again and agian so static variable, mehtod and
	// block used to save memory

	private static Properties prop = new Properties(); // Created the object only once so created with static.
	static {
		// What does the file seprator is doing it make the path comaptible with any of
		// the machine though it windows, MAC and linux
		File configFile = new File(System.getProperty("user.dir") + File.separator + "src" + File.separator + "test"
				+ File.separator + "resources" + File.separator + "config" + File.separator + "config.properties");
		FileReader fileReader = null;
		try {
			fileReader = new FileReader(configFile);
			prop.load(fileReader);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}// this is the static block because file loading operation to be happened only
		// once so created for that

	public static String readProperty(String key) throws IOException {

		return prop.getProperty(key);

	}

}
