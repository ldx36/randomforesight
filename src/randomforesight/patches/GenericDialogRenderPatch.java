package randomforesight.patches;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch2;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.events.GenericEventDialog;
import randomforesight.EventPreview;

/**
 * 图片事件的对话框画完后，叠加该事件选项的随机结果预测（抢先排队提示框，保证盖过原版提示）。
 *
 * <p>只负责图片事件（{@code AbstractImageEvent}）：它们的选项写在自己实例上的
 * {@code imageEventText.optionList}。文本事件（死亡冒险家、蒙面强盗、蘑菇、神秘圆球）的选项
 * 写的是另一套房间文本对话框，由 {@code LateOverlayRenderPatch} 在整帧最后补画，
 * 两边各画一次，不要在这里一并处理，否则会重复。</p>
 *
 * <p>排提示框与画卡面的具体规则全在 {@code EventPreview} 里，本类只转发。</p>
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
