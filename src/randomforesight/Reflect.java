package randomforesight;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 极简反射工具：读写原版私有成员（{@code NeowEvent.screenNum}、{@code rewards}、
 * {@code LargeDialogOptionButton} 的预览字段、{@code NeowReward.activated}、
 * {@code TipHelper.card} 等）。
 *
 * <p>所有方法都吞掉异常并返回「没拿到」：反射失败最多是这一处预测不显示，绝不能影响游戏本身。</p>
 *
 * <p>字段/方法句柄只缓存「找到过」的：类结构在会话内固定（类加载后 ModTheSpire 补丁即已生效），
 * 缓存不会过期；原版更新改名时新键未命中，仍按原逻辑逐层查找并返回「没拿到」。</p>
 */
public final class Reflect {

    private static final ConcurrentHashMap<String, Field> FIELD_CACHE = new ConcurrentHashMap<String, Field>();
    private static final ConcurrentHashMap<String, Method> METHOD_CACHE = new ConcurrentHashMap<String, Method>();

    private Reflect() {
    }

    /** 读实例字段（含父类）。 */
    public static Object get(Object target, String name) {
        if (target == null) {
            return null;
        }
        try {
            Field f = find(target.getClass(), name);
            if (f != null) {
                f.setAccessible(true);
                return f.get(target);
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    /** 写实例字段（含父类），成功返回 true。 */
    public static boolean set(Object target, String name, Object value) {
        if (target == null) {
            return false;
        }
        try {
            Field f = find(target.getClass(), name);
            if (f != null) {
                f.setAccessible(true);
                f.set(target, value);
                return true;
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    /**
     * 读静态字段（含父类），例如 {@code Reflect.getStatic(TipHelper.class, "card")}
     * 拿到当前正在绘制提示框的那张牌。
     */
    public static Object getStatic(Class<?> type, String name) {
        if (type == null) {
            return null;
        }
        try {
            Field f = find(type, name);
            if (f != null) {
                f.setAccessible(true);
                return f.get(null);
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    /** 调用无参私有方法（例如 {@code NeowEvent.blessing()}），成功返回 true。 */
    public static boolean call(Object target, String name) {
        if (target == null) {
            return false;
        }
        Method m = findMethod(target.getClass(), name);
        if (m == null) {
            return false;
        }
        try {
            m.invoke(target);
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    /** 沿继承链找字段。 */
    private static Field find(Class<?> type, String name) {
        String key = type.getName() + '#' + name;
        Field cached = FIELD_CACHE.get(key);
        if (cached != null) {
            return cached;
        }
        Class<?> c = type;
        while (c != null) {
            try {
                Field f = c.getDeclaredField(name);
                FIELD_CACHE.put(key, f);
                return f;
            } catch (NoSuchFieldException e) {
                c = c.getSuperclass();
            }
        }
        return null;
    }

    /** 沿继承链找无参方法（只缓存「找到过」的）。 */
    private static Method findMethod(Class<?> type, String name) {
        String key = type.getName() + '#' + name;
        Method cached = METHOD_CACHE.get(key);
        if (cached != null) {
            return cached;
        }
        Class<?> c = type;
        while (c != null) {
            try {
                Method m = c.getDeclaredMethod(name);
                m.setAccessible(true);
                METHOD_CACHE.put(key, m);
                return m;
            } catch (NoSuchMethodException e) {
                c = c.getSuperclass();
            }
        }
        return null;
    }
}
