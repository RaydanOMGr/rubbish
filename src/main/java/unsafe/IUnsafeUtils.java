package unsafe;

// this is very dangerous

import jdk.internal.vm.annotation.ForceInline;
import jdk.internal.misc.Unsafe;

public interface IUnsafeUtils {
    IUnsafeUtils FALLBACK = new UnsafeUtilsFallback();

    @ForceInline
    <T> T getArrayEl(Object[] array, int index);

    @ForceInline
    <T> void setArrayEl(Object[] array, int index, T content);

    class UnsafeUtilsImpl implements IUnsafeUtils {
        private final Unsafe unsafe;
        private final long baseOffset;
        private final int indexScale;

        public UnsafeUtilsImpl(Unsafe unsafe) {
            this.unsafe = unsafe;
            this.baseOffset = unsafe.arrayBaseOffset(Object[].class);
            this.indexScale = unsafe.arrayIndexScale(Object[].class);
        }

        @Override
        public <T> T getArrayEl(Object[] array, int index) {
            long offset = this.baseOffset + (long) index * this.indexScale;
            return (T) unsafe.getReference(array, offset);
        }

        @Override
        public <T> void setArrayEl(Object[] array, int index, T content) {
            long offset = this.baseOffset + (long) index * this.indexScale;
            unsafe.putReference(array, offset, content);
        }
    }

    record UnsafeUtilsFallback() implements IUnsafeUtils {
        @Override
        public <T> T getArrayEl(Object[] array, int index) {
            return (T) array[index];
        }

        @Override
        public <T> void setArrayEl(Object[] array, int index, T content) {
            array[index] = content;
        }
    }
}
