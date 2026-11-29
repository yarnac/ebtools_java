package com.eb.domain.woerterbuch.formatter;

import java.util.List;

public interface IVokabelListFormatter <T>{
	
	public void setMaxVokabeln(int n);
	public String getString(List<T> vokabelListe);

}
