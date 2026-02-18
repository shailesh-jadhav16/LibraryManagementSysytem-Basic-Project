package util;

import java.sql.Date;

public class FineUtil {

	public static int calculateFine(Date issuedDate,Date returnDate)
	{
		long days=(returnDate.getTime()-issuedDate.getTime())/(1000*60860*24);
		
		if(days>7)
		return (int)((days-7)*10);
		
		return 0;
	}
}
