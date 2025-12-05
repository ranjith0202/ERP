package com.xaria.finx.util;

import java.math.BigDecimal;

public class AmountConvertPaise {

	public static void main(String args[]){
		AmountConvertPaise obj = new AmountConvertPaise();
		BigDecimal sss = BigDecimal.valueOf(101000000.01); 
		
		String text = obj.inWords(sss);
		System.out.println("Words..."+text);
	}

	public String inWordsP(String val) {
		int val1=0;
		
		String actAmt=String.valueOf(val);	

		actAmt=actAmt.replace(".", ",");		
		String[] paiseAmt=actAmt.split(",");
		
		String amt = " Paise";
		val1=Integer.valueOf(paiseAmt[1]);
			
		if(val1 <= 9  && !"0".equals(String.valueOf(paiseAmt[1].charAt(0)))) {
			val1= val1 * 10;
		}
		
		amt = " And "+convert1(val1)+""+ amt;

		return amt;
	}




	public String inWords(BigDecimal val) {
		BigDecimal fraction = val.remainder(BigDecimal.ONE);
		
		double a=Double.parseDouble(val.toString());
		BigDecimal iCrore = val.divide(new BigDecimal(10000000));
		long crore = iCrore.longValue();

		val = val.subtract(new BigDecimal(crore).multiply(new BigDecimal(10000000)));
		BigDecimal iLac = val.divide(new BigDecimal(100000));
		int lac = iLac.intValue();

		val = val.subtract(new BigDecimal(lac).multiply(new BigDecimal(100000)));
		
		BigDecimal ithousand = val.divide(new BigDecimal(1000));
		int thousand = ithousand.intValue();

		BigDecimal ihundred1 = (val.subtract(new BigDecimal(thousand).multiply(new BigDecimal(1000))));
		int hundred = Math.abs(ihundred1.intValue());
		String return_str="";
	
		if(fraction.compareTo(new BigDecimal(0)) != 0) {
			String str_Paise = inWordsP(fraction.toString());
			if (return_str == "")
				return_str = str_Paise + " ";
			else
				return_str = str_Paise + " " + return_str;
		}
		
		return_str = convert1(hundred)+""+return_str;


		
		// Check whether currency value is greater than thousand
		if (thousand != 0) {
			String str_thousand= convert1(thousand);

			if (return_str == "")
				return_str = str_thousand + " Thousand";
			else
				return_str = str_thousand + " Thousand  " + return_str;

		}

		// Check whether currency value is greater than million
		if (lac != 0) {

			String str_million = convert1(lac);

			if (return_str == "") {
				if(lac == 1) {
					return_str = str_million + " lakh";
				} else {
					return_str = str_million + " lakhs";
				}
			 
			}else{
				if(lac == 1) {
					return_str = str_million + " lakh  " + return_str;
				} else {
					return_str = str_million + " lakhs  " + return_str;
				}
			}
		}

		// Check whether currency value is greater than billion
		if (crore != 0) {

			String str_billion = convert1(crore);

			if (return_str == "")
				return_str = str_billion + " crore";
			else
				return_str = str_billion + " crore  " + return_str;

		}
		
		
		return return_str;

	}


	public String inWordsShareCount(long val) {

		double ibillion = val / 1000000000;

		long billion = (long) (ibillion);

		val = val - billion * 1000000000;

		float imillion = val / 1000000;

		int million = (int) (imillion);

		val = val - million * 1000000;

		float ithousand = val / 1000;

		int thousand = (int) ithousand;

		float ihundred = (val - (thousand * 1000));

		int hundred = Math.abs((int) (ihundred));

		String return_str = convert1(hundred);

		// Check whether currency value is greater than thousand
		if (thousand != 0) {
			String str_thousand = convert1(thousand);

			if (return_str == "")
				return_str = str_thousand + " Thousand";
			else
				return_str = str_thousand + " Thousand  " + return_str;

		}

		// Check whether currency value is greater than million
		if (million != 0) {

			String str_million = convert1(million);
			if (return_str == "")
				return_str = str_million + " million";
			else
				return_str = str_million + " Million  " + return_str;

		}

		// Check whether currency value is greater than billion
		if (billion != 0) {

			String str_billion = convert1(billion);

			if (return_str == "")
				return_str = str_billion + " Billion";
			else
				return_str = str_billion + " Billion  " + return_str;

		}
		return return_str;

	}

	/**
		 * Method to convert amount in words
		 * @param value
		 * @return amount in words
		 */
	private String convert1(long value) {
		float ihundred;
		int ten;
		long val;
		val = value;
		String convert = null;

		// Check if the amount is greater than hundred
		// if true append a string equalent to currency
		if (val > 99) {
			ihundred = val / 100;
			int hundred = (int) ihundred;
			val = (val - (hundred * 100));
			String str_hundred = "";

			if (hundred >= 1)
				str_hundred = convert1(hundred);

			if (val == 0)
				convert = str_hundred + " Hundred ";

			else
				convert = str_hundred + " Hundred " + convert1(val);

		} else {

			if (val > 19) {
				float iten = (val / 10);
				ten = (int) iten;
				val = (val - (ten * 10));

				// Append string equalent to currency
				switch (ten) {
					case 1 :
						convert = " Ten " + convert1(val);
						break;
					
					case 2 :
						convert = " Twenty " + convert1(val);
						break;
					case 3 :
						convert = " Thirty " + convert1(val);
						break;
					case 4 :
						convert = " Fourty " + convert1(val);
						break;
					case 5 :
						convert = " Fifty " + convert1(val);
						break;
					case 6 :
						convert = " Sixty " + convert1(val);
						break;
					case 7 :
						convert = " Seventy " + convert1(val);
						break;
					case 8 :
						convert = " Eighty " + convert1(val);
						break;
					case 9 :
						convert = " Ninety " + convert1(val);
						break;

				}

			} else {

				// Append string equalent to currency
				switch ((int) val) {
					case 1 :
						convert = " One ";
						break;
					case 2 :
						convert = " Two ";
						break;
					case 3 :
						convert = " Three ";
						break;
					case 4 :
						convert = " Four ";
						break;
					case 5 :
						convert = " Five ";
						break;
					case 6 :
						convert = " Six ";
						break;
					case 7 :
						convert = " Seven ";
						break;
					case 8 :
						convert = " Eight ";
						break;
					case 9 :
						convert = " Nine ";
						break;
					case 10 :
						convert = " Ten ";
						break;
					case 11 :
						convert = " Eleven ";
						break;
					case 12 :
						convert = " Twelve ";
						break;
					case 13 :
						convert = " Thirteen ";
						break;
					case 14 :
						convert = " Fourteen ";
						break;
					case 15 :
						convert = " Fifteen ";
						break;
					case 16 :
						convert = " Sixteen ";
						break;
					case 17 :
						convert = " Seventeen ";
						break;
					case 18 :
						convert = " Eighteen ";
						break;
					case 19 :
						convert = " Nineteen ";
						break;
					default :
						convert = "";

				}

			}

		}
		return convert;

	}
}

