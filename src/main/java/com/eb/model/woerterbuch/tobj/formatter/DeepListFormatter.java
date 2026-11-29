package com.eb.model.woerterbuch.tobj.formatter;

import java.util.List;
import java.util.function.Function;

public class DeepListFormatter <T> implements IVokabelListFormatter<T>  {
	
	double prozentAbgeschnitteneVokabeln;
	private ItemWithListAdapter<T> adapter;
	
	public DeepListFormatter(ItemWithListAdapter<T> newadapter)
	{		
		adapter = newadapter;
	}
	
	
	int icall;
	private int maxCount;
	@Override
	public String getString(List<T> itemListe) {
		
		StringBuffer strb = new StringBuffer();
		
				
		int j=0;
		for (T item : itemListe) {
			
			if (j++>=maxCount)
				continue;
			
			String str = adapter.getName(item);
			
			strb.append(str);
			
			strb.append("\n");
			
			List<String> strings = adapter.getStrings(item);
			for (String bed : strings) {
				strb.append("\t\t");
				strb.append(bed);
				strb.append("\n");
				
			}
			strb.append("\n");
		}			
		
		return strb.toString();
							
	}
		



	@Override
	public void setMaxVokabeln(int n) {
		maxCount = n;
	}


    public static class ItemWithListAdapter <T> {
        private Function<T, String> getNameFunction;
        private Function<T, List<String>> getListFunction;

        public ItemWithListAdapter (Function<T, String> name, Function<T, List<String>> liste)
        {
            getNameFunction = name;
            getListFunction = liste;
        }

        public String getName(T obj)
        {
            return getNameFunction.apply(obj);
        }

        public List<String> getStrings(T obj)
        {
            return getListFunction.apply(obj);
        }


    }
}
