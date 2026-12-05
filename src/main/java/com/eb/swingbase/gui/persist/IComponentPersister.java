package com.eb.swingbase.gui.persist;

public interface IComponentPersister {

    void addComponentItem(Object component, String key);

    void addComponentItemCrypted(Object newComponent, String key);

    void removeComponentItem(Object component);
    Object getComponentItem(String key);
    void persistComponentItems();
    void loadAndSetComponentItems();
}
