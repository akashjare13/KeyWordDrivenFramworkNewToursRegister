package UiOperationEx;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadPropertyFile {
	
	public Properties getProperty() throws IOException {
		
		File file = new File("C:\\Users\\Akash\\eclipse-workspace\\KeyWordDrivenFramworkNewToursRegister\\src\\test\\java\\ObjectProperty\\objectProperties.Properties");
		FileInputStream fis = new FileInputStream(file);
		Properties p = new Properties();
		p.load(fis);
		return p;
	}

}
