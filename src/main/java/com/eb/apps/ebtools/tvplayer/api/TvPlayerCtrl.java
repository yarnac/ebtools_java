package com.eb.apps.ebtools.tvplayer.api;

import com.eb.swingbase.gui.decorator.GuiDecorator;
import com.eb.swingbase.gui.IC;
import com.eb.base.inifile.api.IniFile;
import com.eb.base.io.FileUtil;
import com.eb.base.GlobaleEinstellungen;
import com.eb.model.vlctv.domain.TvItem;
import com.eb.model.vlctv.domain.TvKategorisierung;
import com.eb.model.vlctv.infrastructure.TvItemReader;
import com.eb.model.vlctv.infrastructure.TvKategorizer;
import lombok.Getter;

import javax.swing.*;
import java.util.*;
import java.util.stream.Collectors;

@Getter
public class TvPlayerCtrl {

    public static final Set<String> SCHROTT_KATEGORIEN_SET = Set.of("Schrott", "x", "Musik", "Shops", "Religion");
    public static final String HTTPS_WWW_HOERZU_DE_TV_PROGRAMM_JETZT = "https://www.hoerzu.de/tv-programm/jetzt";
    private static String getTvKategorisierungFilePfad() {return GlobaleEinstellungen.getDataPfadJUser("Tv/TvListeAll.txt");}
    private static String getTvM3uFilePfad() {return GlobaleEinstellungen.getDataPfadJUser("Tv/tv.m3u");}

    private final IniFile myIniFile;
    private List<TvItem> tvM3UItems;
    private TvKategorisierung kategorisierung;
    private final TvPlayerView view;
    private boolean shouldShowAll;
    private boolean ignoreChangeKategorien;

    public TvPlayerCtrl(IniFile iniFile, JPanel tvPanel)
    {
        myIniFile = iniFile;
        view = new TvPlayerView();
        view.initView(tvPanel);

        GuiDecorator decorator = new GuiDecorator(tvPanel);
        decorate(decorator);

        view.getLstKategorien().addListSelectionListener(e -> kategorieChanged());

        reload();
    }

    private void decorate(GuiDecorator decorator) {

        decorator.toolBars().addContainer("main", getView().getToolBarLeft());

        decorator.toolBars().setCurrentContainer("main");
        decorator.toolBars().addToolbarButton("Hörzu", IC.VIDEO_LIBRARY_SEARCH, x->openHoerzu());
        decorator.toolBars().addToolbarButton("Open Tv File", IC.EDITDOC, x->tvFileBearbeiten());
        decorator.toolBars().addToolbarButton("Reload", IC.REFRESHPAGE, x->reload());
        decorator.toolBars().addToolbarButton("Export", IC.SAVE_ADD, x->copyScript());
        decorator.toolBars().addToolbarButton("Toggle Show All", IC.FILTER, x->toggleShowAll());
        decorator.toolBars().addToolbarButton("Clean Kategorien", IC.DELETE_RED, x->cleanKategorien());

        decorator.addMouseDoubleClickAction(view.getLstTvItems(), this::showSelectedItem);

        decorator.toolBars().addContainer("SenderListe", getView().getToolBarRight());
        decorator.toolBars().setCurrentContainer("SenderListe");

        decorator.toolBars().addToolbarButton("Play", IC.PLAY, x->showSelectedItem());
    }

    private void cleanKategorien(){
        List<String> tvItems = getTvM3UItems().stream().map(TvItem::getName).toList();

        ArrayList<String> items = getKategorisierung()
                .getItems()
                .stream()
                .filter(x->!tvItems.contains(x))
                .collect(Collectors.toCollection(ArrayList::new));

        System.out.println( items.size() + " Items, die nicht mehr benutzt werden.");
        for(String k:items){
            System.out.println( k );
        }
    }

    private void showSelectedItem() {onShowFile(view.getSelectedTvItem()); }
    private void openHoerzu(){FileUtil.showWebseite(HTTPS_WWW_HOERZU_DE_TV_PROGRAMM_JETZT);}
    private void tvFileBearbeiten() {FileUtil.open(getTvKategorisierungFilePfad());}
    private void copyScript() {}

    private void kategorieChanged() {
        if (ignoreChangeKategorien) {return;}

        String cat = view.getLstKategorien().getSelectedValue();
        if (cat!=null)
        {
            myIniFile.setSectionValue("Einstellungen", "LastCategory", cat);
            myIniFile.Write();
        }
        transfer();
    }

    private void onShowFile(TvItem item) {
        if (item==null)
            return;

        showFile(item);
    }

    private void transferKategorien()
    {
        String oldValue = view.getLstKategorien().getSelectedValue();
        ignoreChangeKategorien = true;
        view.setVisibleKategorien(kategorisierung.getKategorien().stream().filter(this::isAllowedKategorie).toList());
        ignoreChangeKategorien = false;
        view.getLstKategorien().setSelectedValue(oldValue,true);
    }

    private void transfer() {
        String cat = myIniFile.getSectionValue("Einstellungen", "LastCategory", null);
        view.getLstKategorien().setSelectedValue(cat, true);
        view.setVisibleTvItems(getTvM3UItems().stream().filter(this::isAllowedItem).collect(Collectors.toList()));
    }

    private boolean isAllowedKategorie(String x) {
        if (shouldShowAll || x.endsWith("*")) return true;
        if (SCHROTT_KATEGORIEN_SET.contains(x)) return false;
        return !kategorisierung.getKategorien().contains(x + "*");
    }

    private boolean isAllowedItem(TvItem x) {
        String kategorie = view.getLstKategorien().getSelectedValue();
        if (kategorie == null) return true;

        if (kategorie.equals("o. Kategorie"))
                {
                    return !getKategorisierung().getItemToKategorien().containsKey(x.getName());
                }

        List<String> kategorien = Optional.ofNullable(getKategorisierung())
                .map(TvKategorisierung::getItemToKategorien)
                .map(map -> map.get(x.getName()))
                .orElse(Collections.emptyList());

        for (String k : kategorien) {
            if (k.startsWith(kategorie)) return true;
        }
        return false;
    }

    private void loadKategorisierung(String ebToolsFileName) {
        kategorisierung = TvKategorizer.read(ebToolsFileName);
    }

    private void loadTvList(String fileName) {
        tvM3UItems = TvItemReader.readTvM3UItems(fileName);
        view.getLstTvItemsModel().removeAllElements();
        view.getLstTvItemsModel().addAll(tvM3UItems);
    }

    public void showFile(TvItem v) {
        List<String> lines = new ArrayList<>();
        lines.add("#EXTM3U");
        lines.add(v.getExtInf());
        lines.add(v.getExtVlcOpt());
        lines.add(v.getRstp());
        String tempFile =  GlobaleEinstellungen.getTempFileName("Doit.m3u");
        FileUtil.WriteLines("UTF-8", tempFile, lines);
        FileUtil.open(tempFile);
    }

    public void reload() {

        loadTvList(getTvM3uFilePfad());
        loadKategorisierung(getTvKategorisierungFilePfad());
        transferKategorien();
        transfer();
    }

    public void toggleShowAll() {
        shouldShowAll = !shouldShowAll;
        transferKategorien();
    }
}
