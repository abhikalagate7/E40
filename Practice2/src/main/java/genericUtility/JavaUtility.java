package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	public String expecteddate() {
		Date d = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		String currentdate = sim.format(d);
		Calendar cal = sim.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 15);
		String reqdate = sim.format(cal.getTime());
		return reqdate;
	}
	
	public String randomalphabet() {
		Random rand = new Random();
		char upper = (char)('A'+rand.nextInt(26));
		char lower = (char) (upper+32);
		String alphabet = ""+upper+lower;
		return alphabet;
	}

	public int randomcount() {
		Random rand = new Random();
		int Count = rand.nextInt(1000);
		return Count;
	}
	
}
