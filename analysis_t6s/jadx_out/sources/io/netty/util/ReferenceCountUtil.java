package io.netty.util;

import com.facebook.react.uimanager.events.PointerEventHelper;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ReferenceCountUtil {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) ReferenceCountUtil.class);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class ReleasingTask implements Runnable {
        private final int decrement;
        private final ReferenceCounted obj;

        public ReleasingTask(ReferenceCounted referenceCounted, int i3) {
            this.obj = referenceCounted;
            this.decrement = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.obj.release(this.decrement)) {
                    ReferenceCountUtil.logger.debug("Released: {}", this);
                } else {
                    ReferenceCountUtil.logger.warn("Non-zero refCnt: {}", this);
                }
            } catch (Exception e10) {
                ReferenceCountUtil.logger.warn("Failed to release an object: {}", this.obj, e10);
            }
        }

        public String toString() {
            return StringUtil.simpleClassName(this.obj) + ".release(" + this.decrement + ") refCnt: " + this.obj.refCnt();
        }
    }

    static {
        ResourceLeakDetector.addExclusions(ReferenceCountUtil.class, PointerEventHelper.POINTER_TYPE_TOUCH);
    }

    private ReferenceCountUtil() {
    }

    public static int refCnt(Object obj) {
        if (obj instanceof ReferenceCounted) {
            return ((ReferenceCounted) obj).refCnt();
        }
        return -1;
    }

    public static boolean release(Object obj) {
        if (obj instanceof ReferenceCounted) {
            return ((ReferenceCounted) obj).release();
        }
        return false;
    }

    @Deprecated
    public static <T> T releaseLater(T t3) {
        return (T) releaseLater(t3, 1);
    }

    public static <T> T retain(T t3) {
        return t3 instanceof ReferenceCounted ? (T) ((ReferenceCounted) t3).retain() : t3;
    }

    public static void safeRelease(Object obj) {
        try {
            release(obj);
        } catch (Throwable th) {
            logger.warn("Failed to release a message: {}", obj, th);
        }
    }

    public static <T> T touch(T t3) {
        return t3 instanceof ReferenceCounted ? (T) ((ReferenceCounted) t3).touch() : t3;
    }

    @Deprecated
    public static <T> T releaseLater(T t3, int i3) {
        if (t3 instanceof ReferenceCounted) {
            ThreadDeathWatcher.watch(Thread.currentThread(), new ReleasingTask((ReferenceCounted) t3, i3));
        }
        return t3;
    }

    public static boolean release(Object obj, int i3) {
        if (obj instanceof ReferenceCounted) {
            return ((ReferenceCounted) obj).release(i3);
        }
        return false;
    }

    public static <T> T retain(T t3, int i3) {
        return t3 instanceof ReferenceCounted ? (T) ((ReferenceCounted) t3).retain(i3) : t3;
    }

    public static void safeRelease(Object obj, int i3) {
        try {
            release(obj, i3);
        } catch (Throwable th) {
            if (logger.isWarnEnabled()) {
                logger.warn("Failed to release a message: {} (decrement: {})", obj, Integer.valueOf(i3), th);
            }
        }
    }

    public static <T> T touch(T t3, Object obj) {
        return t3 instanceof ReferenceCounted ? (T) ((ReferenceCounted) t3).touch(obj) : t3;
    }
}
