package com.atguigu.auth.util;

import com.atguigu.model.system.SysMenu;

import java.util.ArrayList;
import java.util.List;

public class MenuHelper {
    public static List<SysMenu> buildTree(List<SysMenu> sysMenuList) {

        List<SysMenu> trees = new ArrayList<>();
        for (SysMenu sysMenu : sysMenuList) {
            if (sysMenu.getParentId().longValue() == 0) {
                trees.add(getChildren(sysMenuList, sysMenu));
            }
        }
        return trees;
    }

    private static SysMenu getChildren(List<SysMenu> sysMenuList, SysMenu sysMenu) {

        sysMenu.setChildren(new ArrayList<SysMenu>());
        for (SysMenu nextMenu : sysMenuList) {
            if (sysMenu.getId().longValue() == nextMenu.getParentId().longValue()) {
                if (sysMenu.getChildren() == null) {
                    sysMenu.setChildren(new ArrayList<>());
                }
                sysMenu.getChildren().add(getChildren(sysMenuList, nextMenu));
            }
        }

        return sysMenu;
    }
}
