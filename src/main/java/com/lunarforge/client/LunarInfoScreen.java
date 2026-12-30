package com.lunarforge.client;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
public class LunarInfoScreen extends GuiScreen {
    private final GuiScreen parent; private final String heading,message;
    public LunarInfoScreen(GuiScreen parent,String heading,String message){this.parent=parent;this.heading=heading;this.message=message;}
    @Override public void initGui(){buttonList.clear();buttonList.add(new GuiButton(0,width/2-70,height-42,140,20,"Back"));}
    @Override protected void actionPerformed(GuiButton b){if(b.id==0)mc.displayGuiScreen(parent);}
    @Override public void drawScreen(int mx,int my,float pt){drawDefaultBackground();drawCenteredString(fontRendererObj,heading,width/2,height/2-35,0xFFFFFF);drawCenteredString(fontRendererObj,message,width/2,height/2-10,0xCCCCCC);super.drawScreen(mx,my,pt);}
}
