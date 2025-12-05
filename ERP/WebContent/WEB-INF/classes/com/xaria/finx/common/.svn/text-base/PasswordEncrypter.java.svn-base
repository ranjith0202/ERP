package com.xaria.finx.common;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Guna
 *
 */
public class PasswordEncrypter {

	/**
	 * Method Decypt.
	 *
	 * @param intEmpNo int
	 * @param strPassword String
	 * @return finalString String
	 */
	public static String decryptPassword(String strPassword) {
		String finalString = "";
		if (!strPassword.equals("")) {
			String fromDatabase = strPassword;
			int convert1, count;
			char cc;
			int value = 521;
			String tempStr = Integer.toString(value);
			String tempStrOne = tempStr.substring(0, 1);
			String tempStrTwo = tempStr.substring(1, 2);
			int first = Integer.parseInt(tempStrOne) + Integer.parseInt(
				tempStrTwo);
			if (first > 9) {
				String strFirst = Integer.toString(first);
				int one = Integer.parseInt(strFirst.substring(0, 1));
				int two = first % 10;
				first = one + two;
			}

			int last1 = value % 10;
			int newValue = value / 10;
			int last2 = newValue % 10;
			int last = last1 + last2;
			if (last > 9) {
				String strLast = Integer.toString(last);
				int lastOne = Integer.parseInt(strLast.substring(0, 1));
				int lastTwo = last % 10;
				last = lastOne + lastTwo;
			}

			for (count = 0; count < fromDatabase.length(); count++) {
				cc = fromDatabase.charAt(count);
				if (count % 2 == 0) {
					convert1 = (int) cc - first;
				} else {
					convert1 = (int) cc - last;
				}
				finalString = finalString + (char) convert1;
			}
		}
		return finalString;
	}

	/**
	 * Method encryptPassword.
	 *
	 * @param strPassword String
	 * @return arrlPassword ArrayList
	 */
	@SuppressWarnings("unchecked")
	public static String encryptPassword(String strPassword) {
		List arrlPassword = new ArrayList();
		String toDatabase = "";
		int count, temp1;
		char cc;
		int enpass = 521;
		//enpass = convertASCII(strPassword);

		String numStr = Integer.toString(enpass);
		String numStrOne = numStr.substring(0, 1);
		String numStrTwo = numStr.substring(1, 2);

		int first = Integer.parseInt(numStrOne) + Integer.parseInt(numStrTwo);
		if (first > 9) {
			String strFirst = Integer.toString(first);
			int one = Integer.parseInt(strFirst.substring(0, 1));
			int two = first % 10;
			first = one + two;
		}

		int last1 = enpass % 10;
		int newEnpass = enpass / 10;
		int last2 = newEnpass % 10;
		int last = last1 + last2;
		if (last > 9) {
			String strLast = Integer.toString(last);
			int lastOne = Integer.parseInt(strLast.substring(0, 1));
			int lastTwo = last % 10;
			last = lastOne + lastTwo;
		}

		for (count = 0; count < strPassword.length(); count++) {
			cc = strPassword.charAt(count);
			if (count % 2 == 0) {
				temp1 = (int) cc + first;
			} else {
				temp1 = (int) cc + last;
			}
			toDatabase = toDatabase + (char) temp1;
		}

		arrlPassword.add(enpass + "");
		arrlPassword.add(toDatabase);

		return toDatabase;
	}

	/**
	 * Method convertASCII.
	 *
	 * @param str String
	 * @return enpass int
	 */
	public static int convertASCII(String str) {
		int i, aa;
		char bb;
		String temp = str;
		int enpass = 0;
		for (i = 0; i < temp.length(); i++) {
			bb = temp.charAt(i);
			aa = (int) bb;
			enpass = enpass + aa;
		}
		////System.out.println("Enpass ... " + enpass);
		return enpass;
	}
	public static void main(String[] args) {
		//System.out.println("Password ... " + PasswordEncrypter.encryptPassword("run"));
		//System.out.println("Password ... " + PasswordEncrypter.decryptPassword("njn"));
	}

}
