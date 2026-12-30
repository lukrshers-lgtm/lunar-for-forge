package com.lunarforge.client;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import java.util.List;
public class LunarModsScreen extends GuiScreen {
    private final GuiScreen parent; private int scroll=0; private List<ModContainer> mods;
    public LunarModsScreen(GuiScreen parent){this.parent=parent;}
    @Override public void initGui(){mods=Loader.instance().getModList();buttonList.clear();buttonList.add(new GuiButton(0,width/2-80,height-32,160,20,"Back"));}
    @Override protected void actionPerformed(GuiButton b){if(b.id==0)mc.displayGuiScreen(parent);}
    @Override public void handleMouseInput() throws java.io.IOException {super.handleMouseInput();int wheel=org.lwjgl.input.Mouse.getEventDWheel();if(wheel<0)scroll=Math.min(Math.max(0,mods.size()-1),scroll+1);if(wheel>0)scroll=Math.max(0,scroll-1);}
    @Override public void drawScreen(int mx,int my,float pt){drawDefaultBackground();drawCenteredString(fontRendererObj,"MODS",width/2,16,0xFFFFFF);int visible=Math.max(1,(height-100)/24);for(int i=0;i<visible&&i+scroll<mods.size();i++){ModContainer mod=mods.get(i+scroll);int y=45+i*24;drawRect(width/2-150,y-3,width/2+150,y+19,0x88303030);String name=mod.getName()==null?mod.getModId():mod.getName();String version=mod.getVersion()==null?"":mod.getVersion();fontRendererObj.drawString(name,width/2-140,y+3,0xFFFFFF);fontRendererObj.drawString(version,width/2+85,y+3,0xAAAAAA);}super.drawScreen(mx,my,pt);}
}
