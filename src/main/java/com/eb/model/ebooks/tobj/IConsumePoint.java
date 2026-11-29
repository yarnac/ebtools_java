package com.eb.model.ebooks.tobj;
@FunctionalInterface
public interface IConsumePoint {
	void accept(int x, int y, boolean addPoint);
}
