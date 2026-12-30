package com.lunarforge.client;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import java.io.IOException;

/** Lunar-artwork based Forge 1.8.9 main menu. */
public class LunarMainMenu extends GuiScreen {
    private static final int SINGLE=1, MULTI=2, REALMS=3, MODS=4, OPTIONS=5, QUIT=6, COSMETICS=7, SKINS=8, REPLAY=9, MUSIC=10;
    private static final ResourceLocation LOGO = new ResourceLocation("lunar", "animatedlogo/128/logo_128_no_stars.png");
    private static final ResourceLocation COS = new ResourceLocation("lunar", "icons/mainmenu/cosmetics-20x20.png");
    private static final ResourceLocation SKIN = new ResourceLocation("lunar", "icons/mainmenu/skin-changer-20x20.png");
    private static final ResourceLocation CAMERA = new ResourceLocation("lunar", "icons/mainmenu/camera-20x20.png");
    private static final ResourceLocation SETTINGS = new ResourceLocation("lunar", "icons/mainmenu/cog-20x20.png");
    private static final ResourceLocation EXIT = new ResourceLocation("lunar", "icons/mainmenu/exit-17x17.png");
    private static final ResourceLocation MUSIC_ON = new ResourceLocation("lunar", "icons/mainmenu/music-20x20.png");
    private static final ResourceLocation MUSIC_OFF = new ResourceLocation("lunar", "icons/mainmenu/music-muted-20x20.png");
    private boolean musicMuted = true;

    @Override public void initGui() {
        buttonList.clear();
        int w=Math.min(250,Math.max(190,width/5)), x=width/2-w/2, y=height/2-3, h=25, gap=7;
        buttonList.add(new MainButton(SINGLE,x,y,w,h,"SINGLEPLAYER"));
        buttonList.add(new MainButton(MULTI,x,y+h+gap,w,h,"MULTIPLAYER"));
        buttonList.add(new MainButton(REALMS,x,y+(h+gap)*2,w,h,"REALMS"));
        buttonList.add(new MainButton(MODS,x,y+(h+gap)*3,w,h,"MODS"));
        int ty=height-38, sx=width/2-104;
        buttonList.add(new IconButton(COSMETICS,sx,ty,COS));
        buttonList.add(new IconButton(SKINS,sx+42,ty,SKIN));
        buttonList.add(new IconButton(REPLAY,sx+84,ty,CAMERA));
        buttonList.add(new IconButton(MUSIC,sx+126,ty,musicMuted?MUSIC_OFF:MUSIC_ON));
        buttonList.add(new IconButton(OPTIONS,sx+168,ty,SETTINGS));
        buttonList.add(new IconButton(QUIT,width-42,12,EXIT));
    }

    @Override protected void actionPerformed(GuiButton b) throws IOException {
        switch(b.id) {
            case SINGLE: mc.displayGuiScreen(new GuiSelectWorld(this)); break;
            case MULTI: case REALMS: mc.displayGuiScreen(new GuiMultiplayer(this)); break;
            case MODS: mc.displayGuiScreen(new LunarModsScreen(this)); break;
            case OPTIONS: mc.displayGuiScreen(new GuiOptions(this,mc.gameSettings)); break;
            case QUIT: mc.shutdown(); break;
            case COSMETICS: mc.displayGuiScreen(new LunarInfoScreen(this,"COSMETICS","Lunar online cosmetic services are not included in this Forge mod.")); break;
            case SKINS: mc.displayGuiScreen(new LunarInfoScreen(this,"SKIN CHANGER","Manage your Minecraft skin through your account or launcher.")); break;
            case REPLAY: mc.displayGuiScreen(new LunarInfoScreen(this,"REPLAY / SCREENSHOTS","ReplayMod is not bundled with this menu.")); break;
            case MUSIC: musicMuted=!musicMuted; initGui(); break;
        }
    }

    @Override public void drawScreen(int mx,int my,float pt) {
        String theme=LunarSettingsScreen.getTheme();
        mc.getTextureManager().bindTexture(new ResourceLocation("lunar","backgrounds/"+theme+"/splash.png"));
        GlStateManager.color(1,1,1,1);
        drawModalRectWithCustomSizedTexture(0,0,0,0,width,height,427,240);
        drawRect(0,0,width,height,0x35000000);
        mc.getTextureManager().bindTexture(LOGO);
        drawModalRectWithCustomSizedTexture(width/2-64,Math.max(28,height/2-166),0,0,128,117,128,117);
        drawCenteredString(fontRendererObj,"LUNAR CLIENT",width/2,Math.max(160,height/2-29),0xFFFFFF);
        drawCenteredString(fontRendererObj,"1.8.9",width/2,height-15,0xB8B8B8);
        super.drawScreen(mx,my,pt);
    }

    private static class MainButton extends GuiButton {
        MainButton(int id,int x,int y,int w,int h,String s){super(id,x,y,w,h,s);}
        @Override public void drawButton(net.minecraft.client.Minecraft mc,int mx,int my) {
            if(!visible)return;
            hovered=mx>=xPosition&&my>=yPosition&&mx<xPosition+width&&my<yPosition+height;
            drawRect(xPosition,yPosition,xPosition+width,yPosition+height,hovered?0xDD30343A:0xB91B1E23);
            drawRect(xPosition,yPosition,xPosition+width,yPosition+1,hovered?0xFF8ED7FF:0x665F6872);
            drawCenteredString(mc.fontRendererObj,displayString,xPosition+width/2,yPosition+(height-8)/2,hovered?0xFFFFFFFF:0xFFE6E8EB);
        }
    }
    private static class IconButton extends GuiButton {
        private final ResourceLocation icon;
        IconButton(int id,int x,int y,ResourceLocation icon){super(id,x,y,30,26,"");this.icon=icon;}
        @Override public void drawButton(net.minecraft.client.Minecraft mc,int mx,int my) {
            if(!visible)return;
            hovered=mx>=xPosition&&my>=yPosition&&mx<xPosition+width&&my<yPosition+height;
            drawRect(xPosition,yPosition,xPosition+width,yPosition+height,hovered?0xDD30343A:0x9930353B);
            mc.getTextureManager().bindTexture(icon);
            GlStateManager.color(1,1,1,1);
            drawModalRectWithCustomSizedTexture(xPosition+5,yPosition+3,0,0,20,20,20,20);
        }
    }
}
