package testpkg;

import org.testng.annotations.Test;

import basepkg.BCmuscle;

import pagepkg.PCmuscle;
import utilities.utilmuscle;

public class TCmuscle extends BCmuscle  {
	@Test
	public void testing() throws Exception {
		
		PCmuscle ob=new PCmuscle (driver);
		ob.logoVerification();
		ob.Scroll();
		ob.accLogin();
		
		String xl="C:\\Users\\jaganath\\Desktop\\Book(Sheet1).xlsx";
		String sheet="sheet1";
		int rowCount=utilmuscle.getRowCount(xl, sheet);
		for(int i=1;i<=rowCount;i++) {
			String userName=utilmuscle.getCellValue(xl, sheet, i, 0);
			System.out.println("Username: "+userName);
			String passWord=utilmuscle.getCellValue(xl, sheet, i, 1);
			System.out.println("Password : "+passWord);
			
			ob.Login(userName, passWord);
			ob.LoginButton();
			

	}
		ob.screenShot();
		
	}
}



