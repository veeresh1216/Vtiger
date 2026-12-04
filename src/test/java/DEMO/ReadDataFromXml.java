package DEMO;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class ReadDataFromXml {
@Test
public void readData(XmlTest test) {
	String browser = test.getParameter("browser");
	String url = test.getParameter("url");
	System.out.println(browser);
	System.out.println(url);
}
}
