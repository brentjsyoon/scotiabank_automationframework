package com.fdmgroup.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {
	
	private static final String SCREENSHOT_DIR = "target/screenshots/";

	public static void takeScreenshot(WebDriver driver, String name) {

		File dir = new File(SCREENSHOT_DIR);
	    if (!dir.exists()) {
	        dir.mkdirs();
	    }

	    String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS")
	            .format(new Date());

	    String safeName = name.replaceAll("[^a-zA-Z0-9-_]", "_");
	    String fileName = safeName + "_" + timestamp + ".png";

	    File src = ((TakesScreenshot) driver)
	            .getScreenshotAs(OutputType.FILE);

	    File dest = new File(SCREENSHOT_DIR + fileName);

	    try {
	        FileUtils.copyFile(src, dest);
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
    }
}