package com.eb.swingbase.gui.persist;

import com.eb.base.GlobaleEinstellungen;
import com.eb.base.crypt.algorithmes.deprecated.TwoFishToAesCrypter;
import com.eb.base.extensions.JsonExtensions;
import com.eb.base.extensions.StringExtensions;
import com.eb.swingbase.gui.EbSplitPanel;
import lombok.Getter;
import lombok.Setter;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import static java.lang.Integer.max;

class ComponentPersister implements IComponentPersister {

    private IStringPersister persister;

    private List<ComponentItem> components = new ArrayList<>();

    @Getter
    @Setter
    private boolean cryptStrings;


    public void setStringPersister(IStringPersister persister) {
        this.persister = persister;
    }

    public IStringPersister getStringPersister() {
        return persister;
    }

    @SuppressWarnings("rawtypes")
    @Override
    public void persistComponentItems() {
        for (ComponentItem item : components) {
            String str = item.getString();
            if (item.isCrypted()) {
                String pwd = GlobaleEinstellungen.getSimplePassword();
                str = new TwoFishToAesCrypter().encryptString(str, pwd);
            }
            getStringPersister().setString(item.key, str);
        }
        getStringPersister().commit();
    }

    @Override
    public void loadAndSetComponentItems() {
        for (ComponentItem item : components) {
            String persistedString = getStringPersister().getString(item.getKey());
            if (item.isCrypted() && !persistedString.isEmpty()) {
                String pwd = GlobaleEinstellungen.getSimplePassword();
                try {
                    persistedString = new TwoFishToAesCrypter().decryptString(persistedString, pwd);
                }
                catch (Exception e) {
                    e.toString();
                }
            }
            item.getSetValue().accept(persistedString);
        }
    }

    @Override
    public void addComponentItem(Object newComponent, String key) {
        addComponentItem(newComponent, key, false);
    }

    @Override
    public void addComponentItemCrypted(Object newComponent, String key) {
        addComponentItem(newComponent, key, true);
    }

    public void addComponentItem(Object newComponent, String key, boolean crypted) {

        Object component = (newComponent instanceof EbSplitPanel ebSplitPanel)
                ? ebSplitPanel.getSplitPane()
                : newComponent;

        List<ComponentItem> newComponents = new ArrayList<>();

        if (component instanceof JTextPane jTextPane)
            newComponents.add(new ComponentItem<>(jTextPane, key, ()-> getJsonStringFromString(jTextPane.getText()), x->jTextPane.setText(getStringFromJsonString(x))));

        if (component instanceof JTextField jTextField)
            newComponents.add(new ComponentItem<>(jTextField, key, ()-> getJsonStringFromString(jTextField.getText()), x->jTextField.setText(getStringFromJsonString(x))));

        else if (component instanceof JTextArea jTextArea)
            newComponents.add(new ComponentItem<>(jTextArea, key, ()-> getJsonStringFromString(jTextArea.getText()), x->jTextArea.setText(getStringFromJsonString(x))));

        else if (component instanceof JComboBox jComboBox)
            newComponents.add(new ComponentItem<>(jComboBox, key, () -> "" + jComboBox.getSelectedIndex(), x->jComboBox.setSelectedIndex(getInt(x))));

        else if (component instanceof JList jList)
            newComponents.add(new ComponentItem<>(jList,key, () -> "" + jList.getSelectedIndex(), x->jList.setSelectedIndex(getInt(x))));

        else if (component instanceof JSplitPane jSplitPane)
        {
            newComponents.add(new ComponentItem<>(jSplitPane, key + "_Distance", () -> "" + max(jSplitPane.getDividerLocation(),50), x->jSplitPane.setDividerLocation(getInt(x))));
            newComponents.add(new ComponentItem<>(jSplitPane, key + "_Orientation", () -> "" + jSplitPane.getOrientation(), x->jSplitPane.setOrientation(getInt(x))));
        }

        else if (component instanceof JScrollPane jScrollPane)
        {
            newComponents.add(new ComponentItem<>(jScrollPane,key, () -> "" + getPointString(jScrollPane.getViewport().getViewPosition()), x->jScrollPane.getViewport().setViewPosition(getPoint(x))));
            Point pos = jScrollPane.getViewport().getViewPosition();
            jScrollPane.getViewport().setViewPosition(new Point(pos.x, pos.y));
        }
        for (ComponentItem item : newComponents) {
            item.setCrypted(crypted);
        }

        components.addAll(newComponents);
    }

    private String getJsonStringFromString(String text) {

        return JsonExtensions.jsonFromString(text);
    }

    private String getStringFromJsonString(String text) {

        String res = JsonExtensions.jsonToString(text);
        return res;
    }

    private Point getPoint(String x) {
        String[] parts = x.split(":");
        return new Point(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
    }

    private String getPointString(Point viewPosition) {
        return viewPosition.x + ":" + viewPosition.y;
    }

    private int getInt(String x) {

        if (StringExtensions.ebIsNilOrEmpty(x))
            return 0;
        return Integer.parseInt(x);
    }

    @Override
    public void removeComponentItem(Object component) {

    }

    @Override
    public Component getComponentItem(String key) {
        return null;
    }
}
