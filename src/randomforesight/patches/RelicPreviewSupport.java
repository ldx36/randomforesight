package randomforesight.patches;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import randomforesight.RelicUpgradePreview;

/**
 * Boss／奖励／商店三个遗物预览补丁共用的渲染尾段：
 * 参数校验 + 图标上下边计算 + 交给 {@link RelicUpgradePreview}（宿主类型各不相同，其余部分留在各补丁里）。
 */
final class RelicPreviewSupport {

    private RelicPreviewSupport() {
    }

    /** 悬停遗物时画预测卡面。 */
    static void render(Object[] __args, AbstractRelic relic) {
        if (__args.length == 0 || !(__args[0] instanceof SpriteBatch)) {
            return;
        }
        SpriteBatch sb = (SpriteBatch) __args[0];
        float top = relic.hb.cY + relic.hb.height * 0.5f;
        float bottom = relic.hb.cY - relic.hb.height * 0.5f;
        RelicUpgradePreview.render(sb, relic, relic.hb.cX, top, bottom);
    }
}
