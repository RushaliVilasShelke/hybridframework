
/**
 * @author ${Kartik Gavhale}
 *
 * ${Automation}
 */
package utility;

import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;


import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;

import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import Base.SMIBaseclass;



//String date = d.toString().replace(":", "_");
//spark = new ExtentSparkReporter("./ExtentReport/" + date + ".html");
//spark.config().setDocumentTitle("QA reports");
//spark.config().setReportName(rc.getProjectName());
//spark.config().setTheme(Theme.STANDARD);

public class Utility extends SMIBaseclass {

	static String concatinate = ".";

	public static String readXL(int i, int j, String sheet)  {
		String path = System.getProperty("user.dir") + "/Resource/Database.xlsx";
		File src = new File(path);
		try {
		FileInputStream f = new FileInputStream(src);
		Sheet sh = WorkbookFactory.create(f).getSheet(sheet);
		Cell cell = sh.getRow(i).getCell(j);
		CellType type = cell.getCellType();
		String type1 = type.toString();
		if (type1 == "STRING") {
			String value = cell.getStringCellValue();
			return value;
		} else {
			if (type1 == "NUMERIC") {
				double val = cell.getNumericCellValue();
				long valu = (long) val;
				String value = String.valueOf(valu);
				return value;
			} else {
				boolean val = cell.getBooleanCellValue();
				String value = String.valueOf(val);
				return value;
			}
		}
		}catch(IllegalArgumentException  | NullPointerException 	e)
		{
			System.out.println("returing space");
			
			return " ";
		}catch(EncryptedDocumentException | IOException e)
		{
			System.out.println(" something wrong reading excel");
			return null;
		}
	}

	public static int xlNextRow(String sheet) {

		String path = System.getProperty("user.dir") + "/Resource/Database.xlsx";
		File src = new File(path);
		Workbook WB = null;
		try {
		FileInputStream f = new FileInputStream(src);
		 WB = WorkbookFactory.create(f);
		}catch(Exception e)
		{
			System.out.println("Error while getting last row ni databas excel");
		}
		Sheet sh = WB.getSheet(sheet);
		int row = sh.getLastRowNum();
		int addedRow = row + 1;
		return addedRow;
	}

	public static void deleterow(int i, String sheet) throws Exception {
		String path = System.getProperty("user.dir") + "/Resource/Database.xlsx";
		File src = new File(path);
		FileInputStream f = new FileInputStream(src);
		Workbook WB = WorkbookFactory.create(f);
		Sheet sh = WB.getSheet(sheet);
		Row row = sh.getRow(i);
		sh.removeRow(row);
	}

	public static void writeXL_lstRow(int i, int j, String sheet, String value, char q) {
		if (i != 0) {
			String path = System.getProperty("user.dir") + "/Resource/Database.xlsx";
			File src = new File(path);

			Utility.implicit(2);
			try {
			FileInputStream f = new FileInputStream(src);
			Workbook WB = WorkbookFactory.create(f);
			
			Sheet sh = WB.getSheet(sheet);
			Row row;
			if (q == 'y' || q =='Y') {
				row = sh.createRow(i);
			} else {
				row = sh.getRow(i);
			}
			row.createCell(j).setCellValue(value);
			FileOutputStream fo = new FileOutputStream(src);
			WB.write(fo);
			WB.close();
			}catch(Exception e)
			{
				System.out.println("Error While writing in datasheet-"+sheet +" for value -"+ value +" at row-"+i+" in col-"+j);
			}
		}

	}

	public static String getEmail() {
		String preffix = RandomStringUtils.randomAlphabetic(5, 10);
		String mid = RandomStringUtils.randomAlphabetic(1, 4);
		String suffix = RandomStringUtils.randomAlphabetic(2, 4);
		return preffix + "@" + mid + "." + suffix;
	}

	public static String randStringmax(int max) {
		return RandomStringUtils.randomAlphabetic(max);
	}

	public static String randString(int i) {
		return RandomStringUtils.randomAlphabetic(Utility.randNumber(5, i));
	}

	public String randString(int min, int max) {
		return RandomStringUtils.randomAlphabetic(min, max);
	}

	public static String randAlphaNumericString(int min, int max) {
		return RandomStringUtils.randomAlphanumeric(min, max);
	}

	public static String getNumber(int i) {
		return RandomStringUtils.randomNumeric(i);

	}

	public static int randNumber(int i, int j) {
		ThreadLocalRandom random = ThreadLocalRandom.current();
		return random.nextInt(i, j);
	}

	public static String randomAscii(int i) {
		return RandomStringUtils.randomAscii(i);
	}

	public void JS(WebElement ele) {
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", ele);
	}

	public void Mouse_click( WebElement ele) {

		Actions act = new Actions(driver);
		act.moveToElement(ele).click().build().perform();

	}

	public static String ScreenShot(String filename) throws Exception {
		try {
			Date d = new Date();
			File org = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String path = "./Report/Screenshots/" + filename + "_" + d.toString().replaceAll(":", "_") + ".png"; // --------->modify
			File f = new File(path);
			FileHandler.copy(org, f);
			return path;

		} catch (UnhandledAlertException e) {
			Date d = new Date();
			BufferedImage bi = new Robot()
					.createScreenCapture(new Rectangle(Toolkit.getDefaultToolkit().getScreenSize()));
			String path = "./Report/Screenshots/" + filename + "_" + d.toString().replaceAll(":", "_") + ".png"; // --------->modify
			ImageIO.write(bi, "jpg", new File(path));
			String Rpath = concatinate + path;
			return Rpath;
		}

	}

	public static String SScreenShot() throws Exception {
		try {
			Date d = new Date();
			File org = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String path = "./Report/Screenshots/" + d.toString().replaceAll(":", "_") + ".png"; // --------->modify
			File f = new File(path);
			FileHandler.copy(org, f);
			return path;

		} catch (UnhandledAlertException e) {
			Date d = new Date();
			BufferedImage bi = new Robot()
					.createScreenCapture(new Rectangle(Toolkit.getDefaultToolkit().getScreenSize()));
			String path = "./Report/Screenshots/" + d.toString().replaceAll(":", "_") + ".png"; // --------->modify
			ImageIO.write(bi, "jpg", new File(path));
			String Rpath = concatinate + path;
			return Rpath;
		}

	}
//	public static boolean alertCheck(String expectmessage)
//	{
//		try {
//			Alert alert = driver.switchTo().alert();
//			String alertText=alert.getText();
//			if(alertText.equals(expectmessage))
//			{
//				Utility.ExtentLogPass("Alert message present as expected");
//				alert.accept();
//				return true;
//			}else {
//				Utility.ExtentLogFail("Alert message incorect");
//				Utility.ExtentLogInfo("Expected message -"+expectmessage + "    Actual message -"+alertText);
//				alert.accept();
//				return true;
//			}
//		}catch(NoAlertPresentException e)
//		{
//			Utility.ExtentLogFail("Expected alert not prompted");
//			return false;
//		}
//		
//	}

//	public static boolean checksorting(WebElement element, int i) {
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
//		boolean con;
//		int a = Utility.randNumber(1, 2);
//		if (a == 1) {
//			element.click();
//		} else {
//			Actions act = new Actions(driver);
//			act.doubleClick(element).perform();
//		}
//		if (element.getAttribute("aria-sort").equals("ascending")) {
//			con = Utility.Assendingfuction(i);
//			if (con == false) {
//				String message = "sorting failed for ascending function - " + element.getText();
//				Utility.ExtentLogFail(message);
//			} else {
//				String message = "sorting passed for ascending function - " + element.getText();
//				Utility.ExtentLogPass(message);
//			}
//			return con;
//		} else {
//			con = Utility.Decendingfuction(i);
//			if (con == false) {
//				String message = "sorting failed for descending function - " + element.getText();
//				Utility.ExtentLogFail(message);
//			} else {
//				String message = "sorting passed for descending function - " + element.getText();
//				Utility.ExtentLogPass(message);
//			}
//			return con;
//		}
//	}


	public static boolean pageVerification(String expectedUrl, String expectTitle, String actualUrl,
			String actualTitle) {
		boolean con;
		if (actualUrl.equals(expectedUrl)) {
			if (actualTitle.equals(expectTitle)) {
				con = true;
				return con;
			} else {
				con = false;
				return con;
			}
		} else {
			con = false;
			return con;
		}
	}

	public static int findRow(Sheet sheetnumber, String cellContent) {
		int rowNum = 0;
		for (Row row : sheetnumber) {
			for (Cell cell : row) {
				switch (cell.getCellType()) {
				case STRING:
					if (cell.getStringCellValue().equals(cellContent)) {
						rowNum = row.getRowNum();
						System.out.println(rowNum);
					}
				default:
					break;
				}
			}
		}
		return rowNum;
	}

	public static boolean verifyMaxCharactor(WebElement details) {
		boolean con;
		int le = Integer.valueOf(details.getAttribute("maxlength"));
		int incrementedlength = le + 1;
		String random = Utility.randStringmax(incrementedlength);
		details.sendKeys(random + Keys.TAB);
		String entered = details.getAttribute("value");
		if (random.equals(entered)) {
			con = false;
			return con;
		} else {
			con = true;
			return con;
		}
	}

	public static void implicit(int sec) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
	}

	public static void explicit(int sec, WebElement ele) {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(sec));
		w.until(ExpectedConditions.elementToBeClickable(ele));
	}

	public static void fluentClickable(int i, WebElement el) {
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		wait.withTimeout(Duration.ofSeconds(i));
		wait.pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);
		wait.until(ExpectedConditions.elementToBeClickable(el));
	}
	public static void fluentVisibility(int i, WebElement el) {
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		wait.withTimeout(Duration.ofSeconds(i));
		wait.pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);
		wait.until(ExpectedConditions.visibilityOf(el));
	}
	public static boolean Assendingfuction(int i) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		boolean con = true;
		List<WebElement> list = driver.findElements(By.xpath("//*[@id='DataTables_Table_0']/tbody/tr/td[" + i + "]"));

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		int last = list.size();
		for (int j = 0; j < last - 1; j++) {
			String a = list.get(j).getText();
			String b = list.get(j + 1).getText();
			if (a.compareToIgnoreCase(b) > 0) {
				con = false;
				break;

			} else {
				con = true;
			}
		}
		return con;
	}
	
	public static String getJsonData(String jsonFilePath) throws IOException {
				String jsonContent = FileUtils.readFileToString(new File(jsonFilePath),StandardCharsets.UTF_8);
				return jsonContent;
			}

	public static boolean Decendingfuction(int i) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		boolean con = true;
		List<WebElement> list = driver.findElements(By.xpath("//*[@id='DataTables_Table_0']/tbody/tr/td[" + i + "]"));
		int last = list.size();
		for (int j = 0; j < last - 1; j++) {
			String a = list.get(j).getText();
			String b = list.get(j + 1).getText();
			if (a.compareToIgnoreCase(b) < 0) {
				con = false;
				break;

			} else {
				con = true;
			}

		}
		return con;
	}

//	public static void ExtentLogPass(String message) {
//		try {
//			ExtentReport.test.log(Status.PASS, message);
//		} catch (Exception e) {
//			System.out.println(message);
//		}
//	}
//
//	public static void ExtentLogFail(String message) {
//		try {
//			ExtentReport.test.log(Status.FAIL, message,
//					MediaEntityBuilder.createScreenCaptureFromPath("." + Utility.SScreenShot()).build());
//		} catch (Exception e) {
//			System.out.println(message);
//		}
//	}

//	public static void ExtentLogWarn(String message) {
//		try {
//			ExtentReport.test.log(Status.WARNING, message,
//					MediaEntityBuilder.createScreenCaptureFromPath("." + Utility.SScreenShot()).build());
//		} catch (Exception e) {
//			System.out.println(message);
//		}
//	}
//
//	public static void ExtentLogInfo(String message) {
//		try {
//			ExtentReport.test.log(Status.INFO, message);
//		} catch (Exception e) {
//			System.out.println(message);
//		}
//	}

	public static boolean validateEmailformat(String val) {
		if (val == null || val.isEmpty()) {
			return false;
		}
		String emailRegex = "^[a-zA-Z0-9_+&+-]+(?:\\." + "[a-zA-Z0-9_+&* -]+)*@"
				+ "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";

		Pattern p = Pattern.compile(emailRegex);
		if (p.matcher(val).matches()) {
			return true;
		} else {
			return false;
		}
	}

	public static boolean mobileFormatValidation(String val) {
		String mobileregex = "^[6-9][0-9]{9}$";
		Pattern p = Pattern.compile(mobileregex);
		return p.matcher(val).matches();
	}

//	public static void verifyMobileField(WebElement el1, WebElement el2) {
//		boolean flag = true;
//		String val1 = null;
//		String val2 = null;
//		while (flag) {
//			val1 = Utility.getNumber(10);
//			if (Utility.mobileFormatValidation(val1)) {
//				flag = false;
//			} else {
//				flag = true;
//			}
//		}
//		el1.sendKeys(val1 + Keys.TAB);
//		if (!el2.isDisplayed()) {
//			Utility.ExtentLogPass("mobile input field validation for positive input, PASSED");
//		} else {
//			Utility.ExtentLogFail(
//					"mobile input field validation for positive input FAILED, Error mesage still present.");
//		}
//		el1.clear();
//		while (flag) {
//			val2 = Utility.getNumber(10);
//			if (!Utility.mobileFormatValidation(val1)) {
//				flag = false;
//			} else {
//				flag = true;
//			}
//		}
//		el1.sepublic static void verifyMobileField(WebElement el1, WebElement el2) {
//			boolean flag = true;
//			String val1 = null;
//			String val2 = null;
//			while (flag) {
//				val1 = Utility.getNumber(10);
//				if (Utility.mobileFormatValidation(val1)) {
//					flag = false;
//				} else {
//					flag = true;
//				}
//			}
//			el1.sendKeys(val1 + Keys.TAB);
//			if (!el2.isDisplayed()) {
//				Utility.ExtentLogPass("mobile input field validation for positive input, PASSED");
//			} else {
//				Utility.ExtentLogFail(
//						"mobile input field validation for positive input FAILED, Error mesage still present.");
//			}
//			el1.clear();
//			while (flag) {
//				val2 = Utility.getNumber(10);
//				if (!Utility.mobileFormatValidation(val1)) {
//					flag = false;
//				} else {
//					flag = true;
//				}
//			}
//			el1.sendKeys(val2 + Keys.TAB);
//			if (el2.isDisplayed()) {
//				Utility.ExtentLogPass("mobile input field validation for Negetive input of 10 digits, Passed ");
//			} else {
//				Utility.ExtentLogFail(
//						"mobile ndKeys(val2 + Keys.TAB);
//		if (el2.isDisplayed()) {
//			Utility.ExtentLogPass("mobile input field validation for Negetive input of 10 digits, Passed ");
//		} else {
//			Utility.ExtentLogFail(
//					"mobile input field validation for Negetive input of 10 digit, Error mesage Not present.");
//		}
//		el1.clear();
//		String val3 = Utility.getNumber(9);
//		el1.sendKeys(val3 + Keys.TAB);
//		if (el2.isDisplayed()) {
//			Utility.ExtentLogPass("mobile input field validation for Negetive input of 9 digits , PASSED");
//		} else {
//			Utility.ExtentLogFail(
//					"mobile input field validation for Negetive input of 9 digit, Error mesage Not present.");
//		}
//		el1.clear();
//		String val4 = Utility.getNumber(11);
//		el1.sendKeys(val4 + Keys.TAB);
//		if (el1.getAttribute("value").equals(val4)) {
//			Utility.ExtentLogInfo("Mobile input is taking 11 digit value, checking for validation error.");
//			if (el2.isDisplayed()) {
//				Utility.ExtentLogPass("mobile input field validation for Negetive input of 11 digits ");
//			} else {
//				Utility.ExtentLogFail(
//						"mobile input field validation for Negetive input of 11 digit, Error mesage Not present.");
//			}
//		} else {
//			Utility.ExtentLogPass("mobile input field do not accept more than 10 digits");
//		}
//		el1.clear();
//		String val5 = Utility.randString(10);
//		el1.sendKeys(val5 + Keys.TAB);
//		if (el2.isDisplayed()) {
//			Utility.ExtentLogPass("mobile input field validation for aphabetic input, PASSED ");
//		} else {
//			Utility.ExtentLogFail("mobile input field validation for aphabetic input. Error message not present.");
//		}
//		el1.clear();
//	}

//	public static void verifyEmailField(WebElement el1, WebElement el2) {
//		boolean flag = true;
//		String val2 = null;
//		String val1 = null;
//		while (flag) {
//			val1 = Utility.getEmail();
//			if (Utility.validateEmailformat(val1)) {
//				flag = false;
//			} else {
//				flag = true;
//			}
//		}
//		el1.sendKeys(val1 + Keys.TAB);
//		if (!el2.isDisplayed()) {
//			Utility.ExtentLogPass("Email input field validation for Posivite input, PASSED");
//		} else {
//			Utility.ExtentLogFail(
//					"Email input field validation for Positive input, FAILED. Error mesage still present.");
//		}
//		el1.clear();
//		val2 = Utility.randomAscii(10) + "@" + Utility.randomAscii(5);
//		el1.sendKeys(val2 + Keys.TAB);
//		if (el2.isDisplayed()) {
//			Utility.ExtentLogPass("Email input field validation for negetive input, PASSED");
//		} else {
//			Utility.ExtentLogFail(
//					"Email input field validation for negetive input, FAILED. Error message not present.");
//		}
//		el1.clear();
//	}

	public static void Datepicker(String Date) {
		Utility.implicit(5);
		WebElement Dclass = driver.findElement(By.xpath(
				"//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-top']"));
		WebElement Dclass_days = Dclass.findElement(By.xpath("./div[@class='datepicker-days']"));
		WebElement first_switch = Dclass_days.findElement(By.xpath(".//thead/tr/th[@class='datepicker-switch']"));
		WebElement previous = Dclass_days.findElement(By.xpath(".//th[@class='prev']"));
		WebElement next = Dclass_days.findElement(By.xpath(".//th[@class='next']"));
		String[] date = Date.split(" ");
		String day = date[0];
		String month = date[1];
		int year = Integer.parseInt(date[2]);
		String monthyear = first_switch.getText();
		String[] month_yr = monthyear.split(" ");
		String monthCal = month_yr[0];
		int yearCal = Integer.parseInt(month_yr[1]);
		Map<String, Integer> mo = new HashMap<String, Integer>();
		mo.put("January", 1);mo.put("February", 2);mo.put("March", 3);mo.put("April", 4);mo.put("May", 5);mo.put("June", 6);mo.put("July", 7);mo.put("August", 8);mo.put("September", 9);
		mo.put("October", 10);mo.put("November", 11);mo.put("December", 12);mo.put("Jan", 1);mo.put("Feb", 2);mo.put("Mar", 3);mo.put("Apr", 1);
		mo.put("Jun", 6);mo.put("Jul", 7);mo.put("Aug", 8);mo.put("Sept", 9);mo.put("Oct", 10);mo.put("Nov", 11);mo.put("Dec", 12);
		int j = year - yearCal;
		if (j < 0) {
			for (int i = 1; i <= 12 * (-j); i++) {
				previous.click();
			}
		} else if (j > 0) {
			for (int i = 1; i <= 12 * j; i++) {
				next.click();
			}
		}
		int k = mo.get(month) - mo.get(monthCal);
		if (k < 0) {
			for (int i = 1; i <= (-k); i++) {
				previous.click();
			}
		} else if (j > 0) {
			for (int i = 1; i <= k; i++) {
				next.click();
			}
		}
		List<WebElement> days = Dclass_days.findElements(By.xpath(".//td[@class='day']"));
		for (WebElement el : days) {
			try {
				if (el.getText().equals(day)) {
					el.click();
				}
			} catch (Exception e) {
			}
		}
	}

	public static boolean valueInDropdown(WebElement el, String val) {

		List<WebElement> list = el.findElements(By.xpath("./following-sibling::div/ul/li/a"));
		List<String> l1 = new ArrayList<String>();
		for (WebElement e : list) {
			l1.add(e.getText());
		}
		boolean con = l1.contains(val);
		list.clear();
		l1.clear();
		return con;
	}
	public static void selectRandomDD(WebElement el,int start)
	{
		List<WebElement> list = el.findElements(By.xpath("./following-sibling::div/ul/li/a"));
		int size = list.size();
		int index = Utility.randNumber(start, size);
		Utility.fluentClickable(5, list.get(index));
		list.get(index).click();
	}
	
	public static String randomDate(int startyear, int endyear) {
		List<String> mo = new ArrayList<String>();
		mo.add("Jan");
		mo.add("Feb");
		mo.add("Mar");
		mo.add("Apr");
		mo.add("May");
		mo.add("Jun");
		mo.add("Jul");
		mo.add("Aug");
		mo.add("Sept");
		mo.add("Oct");
		mo.add("Nov");
		mo.add("Dec");

		int d = Utility.randNumber(1, 28);
		int y = Utility.randNumber(startyear, endyear);
//		String m = m[ind];
		String month = mo.get(Utility.randNumber(0, mo.size() - 1));
		String date = String.valueOf(d);
		String year = String.valueOf(y);
		return date + " " + month + " " + year;
		

	}
	
	public static void scrollIntoView(WebElement element) {
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}
	
	public static String selectCurrentDate() {
		DateFormat sdf= new SimpleDateFormat("dd MMM yyyy");
		Date d=new Date();
		String date1=sdf.format(d);
		return date1;
	}
	
	public static void scrolltopofpage() {
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0, 0);");
		

		
		}
		
		
	
	//===================================================================================================
}

	

