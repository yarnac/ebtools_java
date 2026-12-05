package com.eb.swingbase.gui.persist;

import com.eb.base.inifile.api.IniFile;

public class ComponentPersisterFactory {

    public static IComponentPersister createIniFilePersister(IniFile iniFile)
    {
        ComponentPersister persister = new ComponentPersister();
        persister.setStringPersister(new IniFilePersister(iniFile));
        return persister;
    }


    public static IComponentPersister createCryptedIniFilePersister(IniFile iniFile)
    {
        ComponentPersister persister = new ComponentPersister();
        persister.setCryptStrings(true);
        persister.setStringPersister(new IniFilePersister(iniFile));
        return persister;
    }
}
