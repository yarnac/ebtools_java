package com.eb.domain.tobj.newsearcher;

import com.eb.domain.woerterbuch.Vokabel;
import com.eb.domain.tobj.searcher.IIndexer;

public class NewSearcherFactory {
	
	public static NewSearcher createFirsCharsSearcher () {
		return new NewSearcher() {
	
			@Override public boolean matches(Vokabel obj, String unifiedWord) {return obj.getUnifiedWort().startsWith(unifiedWord);}
			@Override public IIndexer<Vokabel> createIndexer() {return VokabelIIndexerFactory.createFirstCharsIndex();}
			
		};
	}

}
