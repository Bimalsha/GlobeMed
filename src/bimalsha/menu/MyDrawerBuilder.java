package bimalsha.menu;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;

import java.awt.Color;
import java.awt.Component;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;

import raven.drawer.component.DrawerPanel;
import raven.drawer.component.SimpleDrawerBuilder;
import raven.drawer.component.footer.SimpleFooterData;
import raven.drawer.component.header.SimpleHeaderData;
import raven.drawer.component.header.SimpleHeaderStyle;
import raven.drawer.component.menu.MenuAction;
import raven.drawer.component.menu.MenuEvent;
import raven.drawer.component.menu.MenuValidation;
import raven.drawer.component.menu.SimpleMenuOption;
import raven.drawer.component.menu.SimpleMenuStyle;
import raven.drawer.component.menu.data.Item;
import raven.drawer.component.menu.data.MenuItem;
import bimalsha.forms.DashboardForm;
import bimalsha.forms.Patient;
import bimalsha.forms.Appoinment;
import bimalsha.forms.Billing;
import bimalsha.forms.BillingSummery;
import bimalsha.forms.ReportsBilling;
import bimalsha.forms.ReportsPatient;
import bimalsha.forms.ReportsStaff;
import bimalsha.forms.ScheduleAppoinment;
import bimalsha.forms.Staff;
import bimalsha.model.ModelUser;
import raven.swing.AvatarIcon;

/**
 * @author Raven
 */
public class MyDrawerBuilder extends SimpleDrawerBuilder {

    private ModelUser user;
    private final ThemesChange themesChange;

    public void setUser(ModelUser user) {
        this.user = user;
        SimpleHeaderData headerData = header.getSimpleHeaderData();
        headerData.setTitle(user.getUserName());
        header.setSimpleHeaderData(headerData);
        rebuildMenu();
    }

    public MyDrawerBuilder() {
        themesChange = new ThemesChange();
    }

    @Override
    public Component getFooter() {
        return themesChange;
    }

    @Override
    public SimpleHeaderData getSimpleHeaderData() {
        AvatarIcon icon = new AvatarIcon(getClass().getResource("/raven/resources/image/profile.png"), 60, 60, 999);
        icon.setBorder(2);
        return new SimpleHeaderData()
                .setIcon(icon)
                .setTitle("User")
                .setDescription("Admin")
                .setHeaderStyle(new SimpleHeaderStyle() {

                    @Override
                    public void styleTitle(JLabel label) {
                        label.putClientProperty(FlatClientProperties.STYLE, ""
                                + "[light]foreground:#FAFAFA");
                    }

                    @Override
                    public void styleDescription(JLabel label) {
                        label.putClientProperty(FlatClientProperties.STYLE, ""
                                + "[light]foreground:#E1E1E1");
                    }
                });
    }

    @Override
    public SimpleFooterData getSimpleFooterData() {
        return new SimpleFooterData();
    }

    @Override
    public SimpleMenuOption getSimpleMenuOption() {

        MenuItem items[] = new MenuItem[]{
                new Item.Label("MAIN"),
                new Item("Dashboard", "dashboard.svg"),
                new Item.Label("MENU"),
                new Item("Patient Management", "icon.svg"),
                new Item("Appoinment Management", "page.svg").subMenu("Book Now").subMenu("Schedule Appoinment"),
                new Item("Billing", "forms.svg").subMenu("Billing").subMenu("Details"),
                new Item("Staff Management", "calendar.svg"),
                new Item.Label("Reports"),
                new Item("Reports", "chart.svg").subMenu("Patient").subMenu("Staff").subMenu("Billing"),
                new Item("Logout", "logout.svg")


        };

        SimpleMenuOption simpleMenuOption = new SimpleMenuOption() {
            @Override
            public Icon buildMenuIcon(String path, float scale) {
                FlatSVGIcon icon = new FlatSVGIcon(path, scale);
                FlatSVGIcon.ColorFilter colorFilter = new FlatSVGIcon.ColorFilter();
                colorFilter.add(Color.decode("#969696"), Color.decode("#FAFAFA"), Color.decode("#969696"));
                icon.setColorFilter(colorFilter);
                return icon;
            }
        };

        simpleMenuOption.setMenuValidation(new MenuValidation() {

            private boolean checkMenu(int[] index, int[] indexHide) {
                if (index.length == indexHide.length) {
                    for (int i = 0; i < index.length; i++) {
                        if (index[i] != indexHide[i]) {
                            return true;
                        }
                    }
                    return false;
                }
                return true;
            }

            @Override
            public boolean menuValidation(int[] index) {
                if (user == null) {
                    return false;
                }
                if (!user.isAdmin()) {
                    // non user admin going to hide
                    boolean act
                            // `Email`->`Gropu Read`->`Read 3`
                            = checkMenu(index, new int[]{1, 2, 3})
                            // `Email`->`Gropu Read`->`Read 5`
                            && checkMenu(index, new int[]{1, 2, 5})
                            // `Email`->`Group Read`->`Group Item->`Item 4`
                            && checkMenu(index, new int[]{1, 2, 2, 3})
                            // `Advanced UI`->`Owl Carousel`
                            && checkMenu(index, new int[]{4, 1})
                            // `Special Pages`
                            && checkMenu(index, new int[]{8});
                    return act;
                }
                return true;
            }
        });

        simpleMenuOption.setMenuStyle(new SimpleMenuStyle() {
            @Override
            public void styleMenuItem(JButton menu, int[] index) {
                menu.putClientProperty(FlatClientProperties.STYLE, ""
                        + "[light]foreground:#FAFAFA;"
                        + "arc:10");
            }

            @Override
            public void styleMenu(JComponent component) {
                component.putClientProperty(FlatClientProperties.STYLE, ""
                        + "background:$Drawer.background");
            }

            @Override
            public void styleLabel(JLabel label) {
                label.putClientProperty(FlatClientProperties.STYLE, ""
                        + "[light]foreground:darken(#FAFAFA,15%);"
                        + "[dark]foreground:darken($Label.foreground,30%)");
            }
        });
        simpleMenuOption.addMenuEvent(new MenuEvent() {
           @Override
public void selected(MenuAction action, int[] index) {
   
    if (index.length == 1) {
        if (index[0] == 0) {
            // Dashboard
            FormManager.showForm(new DashboardForm());
        } else if (index[0] == 1) {
            // Patient Management
            FormManager.showForm(new Patient());
        } else if (index[0] == 4) {
            // Staff Management
            FormManager.showForm(new Staff());
        } else if (index[0] == 6) {
            // Logout
            FormManager.logout();
        }
    } else if (index.length == 2) {
        if(index[0]==2){
            if(index[1]==0){
                               FormManager.showForm(new Appoinment());
            }else if(index[1]==1){
                                               FormManager.showForm(new ScheduleAppoinment());

            }
        }else if (index[0] == 5) { // "Reports" menu
            if (index[1] == 0) {
                FormManager.showForm(new ReportsPatient());
            } else if (index[1] == 1) {
                FormManager.showForm(new ReportsStaff());
            } else if (index[1] == 2) {
                FormManager.showForm(new ReportsBilling());
            }
        }else if(index[0]==3){
            if(index[1]==0){
                FormManager.showForm(new Billing());
            }else if(index[1]==1){
                FormManager.showForm(new BillingSummery());
            }
        }
    }
}
        });

        simpleMenuOption.setMenus(items)
                .setBaseIconPath("raven/resources/menu")
                .setIconScale(0.45f);
        return simpleMenuOption;
    }

    @Override

    public void build(DrawerPanel drawerPanel) {
        drawerPanel.putClientProperty(FlatClientProperties.STYLE, ""
                + "background:$Drawer.background");
    }

    @Override
    public int getDrawerWidth() {
        return 270;
    }
}
