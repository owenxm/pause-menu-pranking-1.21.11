package com.owenxm.pausemenupranking.mixin;

import com.owenxm.pausemenupranking.config.Config;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Random;

@Mixin(GameMenuScreen.class)
public  class GameMenuScreenMixin extends Screen {
    protected GameMenuScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "addFeedbackAndBugsButtons", at = @At("HEAD"))
    private static void addRandom(CallbackInfo ci) {
        Random randomTextRandom = new Random();
        Random randomPercentage = new Random();
        Random randomNolinkNumber1 = new Random();
        Random randomNolinkNumber2 = new Random();

        int randomText = !Config.nolink ? 2 * (randomTextRandom.nextInt(Config.variations) + 1) - 1 : randomTextRandom.nextInt(Config.variations);
        if (Config.nolink && randomText == 0) {
            ++randomText;
        }
        int chance1 = Config.chance;
        float chance2 = randomPercentage.nextFloat() * 100;
        boolean activated = (chance2 <= chance1 ?  true : false);
        if (Config.nolink) {
            boolean nolinkBoolean1 = randomNolinkNumber1.nextBoolean();
            boolean nolinkBoolean2 = randomNolinkNumber2.nextBoolean();
            nolinkText1 = !nolinkBoolean1 ? chosenTextFeedback2 : chosenTextBugs2;
            nolinkText2 = !nolinkBoolean2 ? chosenTextFeedback2 : chosenTextBugs2;
        }
        chosenTextFeedback1 = ("title.pause-menu-pranking.pranktext" + randomText);
        chosenTextFeedback2 = activated ? Text.translatable(chosenTextFeedback1) : UNMODIFIED_SEND_FEEDBACK_TEXT;
        chosenTextBugs1 = ("title.pause-menu-pranking.pranktext" + (randomText + 1));
        chosenTextBugs2 = activated ? Text.translatable(chosenTextBugs1) : UNMODIFIED_REPORT_BUGS_TEXT;
    }
    @ModifyArg(method = "addFeedbackAndBugsButtons", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/GameMenuScreen;createUrlButton(Lnet/minecraft/client/gui/screen/Screen;Lnet/minecraft/text/Text;Ljava/net/URI;)Lnet/minecraft/client/gui/widget/ButtonWidget;"), index = 1)
    private static Text changeFeedback(Text text) {
        return Config.nolink ? nolinkText1 : chosenTextFeedback2;
    }
    @ModifyArg(method = "addFeedbackAndBugsButtons", at = @At(ordinal = 1 ,value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/GameMenuScreen;createUrlButton(Lnet/minecraft/client/gui/screen/Screen;Lnet/minecraft/text/Text;Ljava/net/URI;)Lnet/minecraft/client/gui/widget/ButtonWidget;"), index = 1)
    private static Text changeBugs(Text text) {
        return Config.nolink ? nolinkText2 : chosenTextBugs2;
    }


    private static String chosenTextFeedback1 = null;
    private static String chosenTextBugs1 = null;
    private static Text chosenTextFeedback2 = null;
    private static Text chosenTextBugs2 = null;
    private static Text nolinkText1 = chosenTextFeedback2;
    private static Text nolinkText2 = chosenTextBugs2;
    private static Text UNMODIFIED_SEND_FEEDBACK_TEXT = Text.translatable("menu.sendFeedback");
    private static Text UNMODIFIED_REPORT_BUGS_TEXT = Text.translatable("menu.reportBugs");
}
