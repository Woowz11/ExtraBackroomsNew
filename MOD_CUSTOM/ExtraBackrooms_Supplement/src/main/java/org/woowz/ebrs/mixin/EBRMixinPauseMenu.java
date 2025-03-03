package org.woowz.ebrs.mixin;

import com.mojang.realmsclient.RealmsMainScreen;
import net.minecraft.SharedConstants;
import net.minecraft.Util;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.FrameLayout;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.screens.*;
import net.minecraft.client.gui.screens.achievement.StatsScreen;
import net.minecraft.client.gui.screens.advancements.AdvancementsScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.social.SocialInteractionsScreen;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.gui.ModListScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.woowz.ebrs.EBRInfo;

import javax.annotation.Nullable;
import java.util.function.Supplier;

@Mixin(PauseScreen.class)
public class EBRMixinPauseMenu extends Screen {
    protected EBRMixinPauseMenu(Component p_96550_) {
        super(p_96550_);
    }

    private static final Component RETURN_TO_GAME = Component.translatable("menu.returnToGame");
    private static final Component OPTIONS = Component.translatable("menu.options");
    private static final Component SHARE_TO_LAN = Component.translatable("menu.shareToLan");
    private static final Component RETURN_TO_MENU = Component.translatable("menu.returnToMenu");
    private static final Component DISCONNECT = Component.translatable("menu.disconnect");

    @Shadow @Nullable private Button disconnectButton;

    @Shadow
    private Button openScreenButton(Component p_262567_, Supplier<Screen> p_262581_) { return null; }

    @Shadow private void onDisconnect() {}

    @Inject(at = @At("HEAD"), method = "Lnet/minecraft/client/gui/screens/PauseScreen;createPauseMenu()V", cancellable = true)
    private void createPauseMenu(CallbackInfo info) {
        info.cancel();

        PauseScreen ts = (PauseScreen) ((Object) this);

        GridLayout gridlayout = new GridLayout();
        gridlayout.defaultCellSetting().padding(4, 4, 4, 0);
        GridLayout.RowHelper gridlayout$rowhelper = gridlayout.createRowHelper(2);
        gridlayout$rowhelper.addChild(Button.builder(RETURN_TO_GAME, (p_96337_) -> {
            this.minecraft.setScreen((Screen)null);
            this.minecraft.mouseHandler.grabMouse();
        }).width(204).build(), 2, gridlayout.newCellSettings().paddingTop(50));
        gridlayout$rowhelper.addChild(this.openScreenButton(OPTIONS, () -> {
            return new OptionsScreen(this, this.minecraft.options);
        }));

        if (this.minecraft.hasSingleplayerServer() && !this.minecraft.getSingleplayerServer().isPublished() && !EBRInfo.Release) {
            gridlayout$rowhelper.addChild(this.openScreenButton(SHARE_TO_LAN, () -> {
                return new ShareToLanScreen(this);
            }));
        }

        Component component = this.minecraft.isLocalServer() ? RETURN_TO_MENU : DISCONNECT;
        this.disconnectButton = (Button)gridlayout$rowhelper.addChild(Button.builder(component, (p_275864_) -> {
            p_275864_.active = false;
            this.minecraft.getReportingContext().draftReportHandled(this.minecraft, this, this::onDisconnect, true);
        }).width(204).build(), 2);
        gridlayout.arrangeElements();
        FrameLayout.alignInRectangle(gridlayout, 0, 0, this.width, this.height, 0.5F, 0.25F);
        gridlayout.visitWidgets(this::addRenderableWidget);
    }
}