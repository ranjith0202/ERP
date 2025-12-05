package com.xaria.finx.util;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

public class XTCryptoService {


	private static  byte[] SALT = { (byte)0xc8, (byte)0x13, (byte)0x21, (byte)0x1c, (byte)0x7e, (byte)0xc2, (byte)0xee, (byte)0x94 };

	 
	
	 public static String encrypt(String str) throws NoSuchAlgorithmException, NoSuchPaddingException, 
	 InvalidKeyException, InvalidKeySpecException, UnsupportedEncodingException, IllegalBlockSizeException, 
	 BadPaddingException {
	        
	            // Encode the string into bytes using utf-8
	            byte[] utf8 = str.getBytes("UTF8");
	            
	            SecretKeyFactory skf = SecretKeyFactory.getInstance("DES");
	    		SecretKey key = skf.generateSecret(new DESKeySpec(SALT));
	    		Cipher cipher = Cipher.getInstance("DES");
	    		cipher.init(Cipher.ENCRYPT_MODE, key);

	            //Cipher cipher=Cipher.getInstance("DES");
	            // Encrypt
	            byte[] enc = cipher.doFinal(utf8);

	            // Encode bytes to base64 to get a string
	            return new sun.misc.BASE64Encoder().encode(enc);
	         
	    }

	    public static String decrypt(String str) throws NoSuchAlgorithmException, 
	    NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException, IOException, 
	    IllegalBlockSizeException, BadPaddingException {
	    
	        
	            // Decode base64 to get bytes
	            byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(str);

	            SecretKeyFactory skf = SecretKeyFactory.getInstance("DES");
	    		SecretKey key = skf.generateSecret(new DESKeySpec(SALT));
	    		Cipher cipher = Cipher.getInstance("DES");
	    		cipher.init(Cipher.DECRYPT_MODE, key);

	    		
	            //Cipher cipher=Cipher.getInstance("DES");
	            // Decrypt
	            byte[] utf8 = cipher.doFinal(dec);

	            // Decode using utf-8
	            return new String(utf8, "UTF8");
	        
	       
	    }
	 

 

	public static void main(String[] args) throws Exception {
		 
		
		System.out.println(encrypt("GG"));
		
		System.out.println(decrypt("f6URd34/aXg="));
	}

	
}
