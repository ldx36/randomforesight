package randomforesight.patches;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch2;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.events.GenericEventDialog;
import randomforesight.EventPreview;

/**
 * 事件对话框画完后，叠加该事件选项的随机结果预测（抢先排队提示框，保证盖过原版提示）。
 *
 * <p>这个版本里所有事件的选项都写在 {@code GenericEventDialog.optionList}（public 实例字段），
 * 直接读取即可；排提示框与画卡面的具体规则全在 {@code EventPreview} 里，本类只转发。</p>
 */
@SpirePatch2(clz = GenericEventDialog.class, method = "render", paramtypez = {SpriteBatch.class})
public class GenericDialogRenderPatch {

    @SpirePostfixPatch
    public static void Postfix(GenericEventDialog __instance, Object[] __args) {
        try {
            if (__args.length > 0 && __args[0] instanceof SpriteBatch) {
                EventPreview.render((SpriteBatch) __args[0], __instance.optionList);
            }
        } catch (Throwable ignored) {
        }
    }
}
