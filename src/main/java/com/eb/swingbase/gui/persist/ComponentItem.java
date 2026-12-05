package com.eb.swingbase.gui.persist;

import lombok.Getter;
import lombok.Setter;

import java.util.function.Consumer;
import java.util.function.Supplier;

@Getter
@Setter
class ComponentItem <T>  {
    T component;
    String key;
    Supplier<String> getValue;
    Consumer<String> setValue;
    boolean crypted;

    @Override
    public String toString(){
        return component.getClass().getSimpleName() + " " + getKey() + " " + getValue.get();
    }


    public ComponentItem(T component, String key, Supplier<String> getValue, Consumer<String> setValue)
    {
        this.component = component;
        this.key = key;
        this.getValue = getValue;
        this.setValue = setValue;
    }

    public String getString()
    {
        return getValue.get();
    }

    public void setString(String value)
    {
        setValue.accept(value);
    }

}


