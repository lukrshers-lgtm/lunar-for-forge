package com.lunarforge.client;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
public class LunarSettingsScreen extends GuiScreen {
    private final GuiScreen parent;
    private static final String[] THEMES={"classic","christmas","japan","bedrock"};
    private static int themeIndex=0;
    public LunarSettingsScreen(GuiScreen parent){this.parent=parent;}
    @Override public void initGui(){buttonList.clear();buttonList.add(new GuiButton(1,width/2-100,height/2-12,200,20,"Background: "+THEMES[themeIndex]));buttonList.add(new GuiButton(0,width/2-100,height/2+22,200,20,"Back"));}
    @Override protected void actionPerformed(GuiButton b){if(b.id==0)mc.displayGuiScreen(parent);else if(b.id==1){themeIndex=(themeIndex+1)%THEMES.length;initGui();}}
    public static String getTheme(){return THEMES[themeIndex];}
    @Override public void drawScreen(int mx,int my,float pt){drawDefaultBackground();drawCenteredString(fontRendererObj,"LUNAR SETTINGS",width/2,height/2-55,0xFFFFFF);drawCenteredString(fontRendererObj,"Choose an included original background.",width/2,height/2+55,0xBBBBBB);super.drawScreen(mx,my,pt);}
}
