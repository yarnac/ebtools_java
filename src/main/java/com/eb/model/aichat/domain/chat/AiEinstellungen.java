package com.eb.model.aichat.domain.chat;

import com.eb.base.GlobaleEinstellungen;
import com.eb.base.extensions.FileExtensions;
import com.eb.base.io.FileUtil;

import java.util.List;

public class AiEinstellungen {
    public static String AiPfad = GlobaleEinstellungen.getAiPfad();
    public static String getFilePath(String s) {
        return  FileExtensions.ebFullFileNameInDirectory(s, AiPfad);
    }
}
