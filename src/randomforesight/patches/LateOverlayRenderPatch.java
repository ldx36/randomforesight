package randomforesight.patches;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch2;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.AbstractEvent;
import com.megacrit.cardcrawl.events.AbstractImageEvent;
import com.megacrit.cardcrawl.events.RoomEventDialog;
import com.megacrit.cardcrawl.neow.NeowRoom;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import com.megacrit.cardcrawl.rooms.EventRoom;
import randomforesight.EventPreview;
import randomforesight.EventPreviewMore;
import randomforesight.NeowState;
import randomforesight.TransformPredictor;

/**
 * 所有「叠在界面上」的预览统一挂在这一个钩子里：{@code AbstractDungeon.render} 的后缀，也就是整帧最后。
 *
 * <p>原版的绘制顺序是：房间画面 → {@code room.renderEventTexts}（事件对话框）→ 非后置特效
 * （涅奥的对话气泡就在这里）→ 覆盖层／各种界面（选牌网格也在这一步）→ 顶栏 → 顶层特效 → 渐隐色块。
 * 所以只要挂在任何一个更早的位置，预览就会被后面的气泡、覆盖层、顶栏压住——事件预览和变牌预览都栽过这个坑。
 * 挂在最后一步之后，除了提示框（{@code TipHelper.render} 在更后面，本来就该在最上层）再没有东西压它。</p>
 *
 * <p>两段互不干扰，各自内部还有更细的判断（是否在悬停、是否还有待处理的结果等）：</p>
 * <ul>
 *   <li>事件／涅奥房间：选项的结果预览（{@link NeowState}、{@link EventPreview}）。</li>
 *   <li>选牌网格界面：变形结果与尖端设计师「全套服务」的结果卡面
 *       （{@link TransformPredictor}、{@link EventPreviewMore}）。</li>
 * </ul>
 */
@SpirePatch2(clz = AbstractDungeon.class, method = "render", paramtypez = {SpriteBatch.class})
public class LateOverlayRenderPatch {

    @SpirePostfixPatch
    public static void Postfix(Object[] __args) {
        try {
            if (__args.length == 0 || !(__args[0] instanceof SpriteBatch)) {
                return;
            }
            SpriteBatch sb = (SpriteBatch) __args[0];
            AbstractRoom room = AbstractDungeon.getCurrRoom();
            if (room instanceof EventRoom || room instanceof NeowRoom) {
                NeowState.renderPreviews(sb);
                // 事件有两套对话框，选项落在哪一套取决于事件类型，两个钩子分工，各画一次，不能重复：
                // 图片事件（AbstractImageEvent）的选项写在自己实例上的 imageEventText.optionList，
                //   由 GenericDialogRenderPatch 在对话框渲染时处理；
                // 文本事件（死亡冒险家、蒙面强盗、蘑菇、神秘球体）写进 RoomEventDialog 的静态列表，
                //   那个对话框不走 GenericEventDialog.render，只能在整帧最后补画，否则会被后续图层压住。
                AbstractEvent event = room.event;
                if (event != null && !(event instanceof AbstractImageEvent)) {
                    EventPreview.render(sb, RoomEventDialog.optionList);
                }
            }
            if (AbstractDungeon.screen == AbstractDungeon.CurrentScreen.GRID) {
                TransformPredictor.renderBeside(sb);
                EventPreviewMore.renderGridCard(sb);
            }
        } catch (Throwable ignored) {
        }
    }
}
