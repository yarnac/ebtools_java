package com.eb.base.crypt.algorithmes.deprecated;

import com.eb.base.crypt.algorithmes.AbstractCrypter;

/*
 *  Für den Übergang von Twofish auf AES256.
 *  TwoFishToAesCrypter kann das alte Format Twofish-Format entschlüsseln schreibt aber immer das neue AES256
 */

/*
 *  Wird noch für das alte Format und die Passwortgenerierung auch für das neue Format benötigt.
 *  Bei neuen Aufrufen mit neuem Passwortgenerator und AES256 ersetzeb
 */
@Deprecated
public class Twofish_Crypter
	extends AbstractCrypter {


	public byte[] encryptBytes(byte[] data, String keys)
	{
		return new TwoFishToAesCrypter().encryptBytes(data, keys);
	}

	public byte[] decrypt_bytes(byte[] data, String keys)
	{

		TwoFishToAesCrypter twoFishToAesCrypter = new TwoFishToAesCrypter();
		byte[] result = twoFishToAesCrypter.decrypt_bytes(data, keys);
		lastDecryptionUsedFallback = twoFishToAesCrypter.getLastDecryptionUsedFallback();
		return result;
	}
}
