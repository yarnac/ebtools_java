package com.eb.apps.ebookreader.tobj;


import com.eb.domain.woerterbuch.WoerterbuchSession;

@FunctionalInterface
public interface IShowUebersetzung {
	void showUebersetzung(WoerterbuchSession session, String word);
}
