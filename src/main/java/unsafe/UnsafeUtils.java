package unsafe;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

// this is very dangerous
import jdk.internal.vm.annotation.ForceInline;
import jdk.internal.misc.Unsafe;

public class UnsafeUtils {
    private static final Unsafe UNSAFE;
    private static final IUnsafeUtils IMPL;

    static {
        Unsafe unsafe;
        try {
            Class<?> unsafeClass = Unsafe.class;
            Method unsafeMethod = unsafeClass.getDeclaredMethod("getUnsafe");
            unsafe = (Unsafe) unsafeMethod.invoke(null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            unsafe = null;
            System.err.println("failed to fetch unsafe");
            e.printStackTrace();
        }
        UNSAFE = unsafe;

        if (UNSAFE != null) {
            IMPL = new IUnsafeUtils.UnsafeUtilsImpl(UNSAFE);
        } else {
            IMPL = IUnsafeUtils.FALLBACK;
        }
    }

    public static Unsafe getUnsafe() {
        return UNSAFE;
    }

    @ForceInline
    public static <T> T getArrayEl(Object[] array, int index) {
        return IMPL.getArrayEl(array, index);
    }

    @ForceInline
    public static <T> void setArrayEl(Object[] array, int index, T content) {
        IMPL.setArrayEl(array, index, content);
    }
}
