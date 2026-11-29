package com.eb.model.woerterbuch.tobj.newsearcher;

import com.eb.model.woerterbuch.domain.Vokabel;
import com.eb.model.woerterbuch.tobj.searcher.IIndexer;

public class NewSearcherFactory {
	
	public static NewSearcher createFirsCharsSearcher () {
		return new NewSearcher() {
	
			@Override public boolean matches(Vokabel obj, String unifiedWord) {return obj.getUnifiedWort().startsWith(unifiedWord);}
			@Override public IIndexer<Vokabel> createIndexer() {return VokabelIIndexerFactory.createFirstCharsIndex();}
			
		};
	}

}
