package com.eb.model.ebooks.tobj;


import com.eb.model.woerterbuch.domain.WoerterbuchSession;

@FunctionalInterface
public interface IShowUebersetzung {
	void showUebersetzung(WoerterbuchSession session, String word);
}
