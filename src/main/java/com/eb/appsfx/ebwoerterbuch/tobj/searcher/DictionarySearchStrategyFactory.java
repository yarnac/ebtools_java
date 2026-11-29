package com.eb.appsfx.ebwoerterbuch.tobj.searcher;

import com.eb.appsfx.ebwoerterbuch.gobj.Vokabel;
import com.eb.base.system.StringUnifier;

import java.util.ArrayList;
import java.util.List;

public class DictionarySearchStrategyFactory
{
	public static List<IDictionarySearchStrategy<Vokabel>> createDirectorySearcherList()
	{
		List<IDictionarySearchStrategy<Vokabel>> res = new ArrayList<IDictionarySearchStrategy<Vokabel>>();


		res.add(new IDictionarySearchStrategy<Vokabel>() {										
			@Override public String getKey(Vokabel obj) { return getKey(obj.getWort());}
			@Override public String getLabel() {return "x*";}
			@Override public List<String> getKeys(Vokabel obj) { return getAllKeySubstrrings(obj,"BEGIN ", 3);}			
			@Override public String getKey(String str) { return "BEGIN " + getFirst3Chars(StringUnifier.getUnifiedString(str));}	
			@Override public boolean matches(Vokabel obj, String unifiedWord) {return obj.getUnifiedWort().startsWith(unifiedWord);}
			@Override public boolean elementsAreEqual(Vokabel element1, Vokabel element2) {return element1.isSameVokabel(element2);}
			});

		res.add(new IDictionarySearchStrategy<Vokabel>() {					
			@Override public String getLabel() {return "*x";}			
			@Override public String getKey(Vokabel obj) { return getKey(obj.getWort());}
			@Override public List<String> getKeys(Vokabel obj) { return getAllKeySubstrrings(obj,"END ", 3);}
			@Override public String getKey(String str) { return "END " + reverse(str, 3);}
			@Override public boolean elementsAreEqual(Vokabel element1, Vokabel element2) {return element1.isSameVokabel(element2);}
			@Override public boolean matches(Vokabel obj, String str) {return reverse(obj.getUnifiedWort()).startsWith(reverse(StringUnifier.getUnifiedString(str)));}});
		
		
		res.add(new IDictionarySearchStrategy<Vokabel>() {					
			@Override public String getLabel() {return "*x*";}			
			@Override public String getKey(Vokabel obj) { return getKey(obj.getWort());}
			@Override public String getKey(String str) { return "* flatList *";}
			@Override public boolean isUsingGrundliste() {return true;	}
			@Override public boolean elementsAreEqual(Vokabel element1, Vokabel element2) {return element1.isSameVokabel(element2);}
			@Override public boolean matches(Vokabel obj, String str) {return obj.getUnifiedWort().contains(StringUnifier.getUnifiedString(str));}});
		
		// ist identisch benutzt den gleichen Index wie beginnt mit
		res.add(new IDictionarySearchStrategy<Vokabel>() {					
			@Override public boolean isUsingOwnIndex() {return false;}
			@Override public String getLabel() {return "x";}			
			@Override public String getKey(Vokabel obj) { return getKey(obj.getWort());}
			@Override public List<String> getKeys(Vokabel obj) { return getAllKeySubstrrings(obj,"BEGIN ", 3);}			
			@Override public String getKey(String str) { return "BEGIN " + getFirst3Chars(StringUnifier.getUnifiedString(str));}	
			@Override public boolean elementsAreEqual(Vokabel element1, Vokabel element2) {return element1.isSameVokabel(element2);}
			@Override public boolean matches(Vokabel obj, String str) {return obj.getUnifiedWort().equals(StringUnifier.getUnifiedString(str));}});

		return res;
	}
	
	public static IDictionarySearchStrategy<Vokabel> createDirectorySearcherList(String aktModus) {
		return createDirectorySearcherList()
				.stream()
				.filter(x->x.getLabel().equals(aktModus))
				.findAny().get();
	}
	
	private static String getFirst3Chars(String str)
	{
		return str.length()< 3 ? str : str.substring(0, 3);
	}
	
	private static String reverse(String getUnifiedWort) {

		StringBuffer strb = new StringBuffer();
		for (int i=getUnifiedWort.length()-1;i>=0;i--)
			strb.append(getUnifiedWort.charAt(i));
		return strb.toString();	
	}

	private static String reverse(String getUnifiedWort, int len) {

		StringBuffer strb = new StringBuffer();
		int j=0;
		for (int i=getUnifiedWort.length()-1;i>=0;i--) {
			strb.append(getUnifiedWort.charAt(i));
			j++;
			if (j >= len)
				break;
		}
		return strb.toString();
	}

	public static IDictionarySearchStrategy<Vokabel> defaultSearcher() {
		return createDirectorySearcherList().get(0);
	}

	
}