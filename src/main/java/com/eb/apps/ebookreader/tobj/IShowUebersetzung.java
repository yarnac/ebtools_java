package com.eb.apps.ebookreader.tobj;


import com.eb.model.woerterbuch.domain.WoerterbuchSession;

@FunctionalInterface
public interface IShowUebersetzung {
	void showUebersetzung(WoerterbuchSession session, String word);
}
