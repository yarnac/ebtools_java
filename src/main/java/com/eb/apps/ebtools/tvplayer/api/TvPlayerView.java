package com.eb.apps.ebtools.tvplayer.api;

import com.eb.model.vlctv.domain.TvItem;
import com.eb.swingbase.gui.EbSplitPanel;
import lombok.Getter;

import javax.swing.*;
import java.awt.*;
import java.util.List;

@Getter
public class TvPlayerView {

    private JList<String> lstKategorien;
    private DefaultListModel<String> lstKategorienModel;
    private JList<TvItem> lstTvItems;
    private DefaultListModel<TvItem> lstTvItemsModel;
    private EbSplitPanel ebSplitPanel;


    public void initView(JPanel tvPanel)
    {

        tvPanel.setLayout(new BorderLayout());

        lstKategorien = new JList<>();
        lstKategorienModel = new DefaultListModel<>();
        lstKategorien.setModel(lstKategorienModel);
        JScrollPane scrollPaneLeft = new JScrollPane(lstKategorien);

        lstTvItems = new JList<>();
        lstTvItemsModel = new DefaultListModel<TvItem>();
        lstTvItems.setModel(lstTvItemsModel);
        JScrollPane scrollPaneRight = new JScrollPane(lstTvItems);

        EbSplitPanel.BORDER_SIZE = 2;
        ebSplitPanel = new EbSplitPanel("mainPanel", scrollPaneLeft, scrollPaneRight, 1);
        tvPanel.add(ebSplitPanel, BorderLayout.CENTER);
        ebSplitPanel.setDividerLocation(250);
    }

    public JToolBar getToolBarLeft(){return ebSplitPanel.getToolBar1();}
    public JToolBar getToolBarRight(){return ebSplitPanel.getToolBar2();}

    public TvItem getSelectedTvItem() {
        return getLstTvItems().getSelectedValue();
    }

    public void setVisibleTvItems(List<TvItem> collect) {getLstTvItemsModel().clear();
        getLstTvItemsModel().clear();
        getLstTvItemsModel().addAll(collect);
    }

    public void setVisibleKategorien(List<String> collect) {
        lstKategorienModel.clear();
        lstKategorienModel.addAll(collect);
    }
}
