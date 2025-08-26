package Test;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.SMIBaseclass;
import page.CargoInformationpage;
import page.ConsigneeInformationPage;
import page.HeaderSectionPage;
import page.Invoicepage;
import page.OptionalChargesPage;
import page.PaymentPage;
import page.SMIHomePage1;
import page.SMIpage;
import page.ShipperInformationPage;
import page.ShippingOriginToDeparture;
import page.shippingLinePage;
import pojo.DetailsTest;
import utility.DataProviders;


//@Listeners(utility.Listener.class)--without xml file execute the test using listener class


public class InvoiceTest extends SMIBaseclass{
	HeaderSectionPage hsec;
    @BeforeMethod
	
	public void initialization()  {
		
		init();
		SMIpage SMIpg= new SMIpage(driver);
		SMIpg.loginclick();
		SMIpg.setuserpwdsmt();
		
}
    @Test(priority=1 , dataProvider= "employeejson", dataProviderClass = DataProviders.class)
    public void invoicecheck(DetailsTest input) {
    
    
    	SMIHomePage1 home= new SMIHomePage1(driver);
		home.logoCheck();
    	home.origin();
    	home.designation();
    	home.date();
    	home.from();
   	    home.shipment(input.getNumber());
     	home.clickship();
     	shippingLinePage shipline= new shippingLinePage(driver);
     	shipline.img();	
    	shipline.button();
    	shipline.filter();
    	shipline.labelcheck1();
    	shipline.labelcheck2();
    	shipline.labelcheck3();
    	shipline.labelcheck4();
    	shipline.labelcheck5();
    	shipline.dropdownbutton();
        //shipline.showmoreshipline();
    	shipline.loadpage();
    	shipline.afterfilter();
    	
    	ShippingOriginToDeparture oritodep=new ShippingOriginToDeparture(driver);
    	 oritodep.Quotations();
		 oritodep.logos();
		 oritodep.details();
		 oritodep.pricedetails();
		 oritodep.info();
		 oritodep.label();
		 oritodep.clickbtn();
    	
		 CargoInformationpage cargoinfo =new CargoInformationpage(driver);
		 cargoinfo.displayQuotSummary();
	     cargoinfo.selectelementfromdrp(input.getSelectcargocommity());
	     cargoinfo.blselect(input.getBL());
	     cargoinfo.nextbtn();
	     
	     ShipperInformationPage shiptest=new ShipperInformationPage(driver);
	     shiptest.shiperingoquot();
		 shiptest.selectshipinfodate();
		 shiptest.id(input.getPurchaseOrder());
		 shiptest.select();
		 shiptest.infobutton();
		 shiptest.previousbtn();
		 shiptest.clickonbtn();
	     shiptest.entercompany(input.getComapnyName());
	     shiptest.personname(input.getPersoncName());
		 shiptest.enternunber(input.getPhoneNumber());
		 shiptest.emailid(input.getEmailAddress());
	     shiptest.listofnxtbutton();
	
	     ConsigneeInformationPage consign =  new ConsigneeInformationPage(driver);
	     consign.clickoncheckbox();
		 consign.pagedisplay();
		 consign.nxtconsigneepage();
		 consign.prvbtn();
			consign.btnconsignee();
			consign.fullname(input.getFullName());
			consign.mobile(input.getPhone());
			consign.address(input.getAddress());
			consign.enterpin(input.getPincodes());
			consign.cityname(input.getCityname());
			consign.countryselecountry(input.getCountrys());
			consign.selectstate(input.getState());
			consign.no(input.getGstno());
			consign.iecnumber(input.getIECno());
			consign.pan(input.getPanid());
			consign.clickbtn();
		 
		 OptionalChargesPage oc= new OptionalChargesPage(driver);
		 oc.infomention();
		 oc.title();
		 oc.checklabel();
		 oc.clickpaybutton();
		 
		 Invoicepage iv=new Invoicepage(driver);
    	iv.info1();
    	iv.info2();
    	iv.info3();
    	iv.info4();
    	iv.info5();
    	iv.info6();
    	iv.pay();
    	
    	PaymentPage p=new PaymentPage(driver);
    	
     	 p.validatepaymode();
    	 p.validatepaymentinfo();
     	 p.validatelogout();
     	 
     	 hsec=new HeaderSectionPage(driver);
     	 AssertJUnit.assertTrue(hsec.footerimg());
     	 
     	 hsec.add();
     	 hsec.navigatehomepage();
     	 hsec.emailaddres();
     	 
     	 
     	 hsec.contact(input.getContactfirstname(),input.getContactLastName(),input.getContactmobilenumber(),input.getContactemailid());
     	 hsec.selectcntinfo(input.getContactreferedto());
     	 hsec.entermesg(input.getContactmesg());
     	 hsec.valiadtethankyoumesg();
     	 hsec.backclick();
   }

    
}
