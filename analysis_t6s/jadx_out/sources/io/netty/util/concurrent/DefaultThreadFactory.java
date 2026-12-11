package io.netty.util.concurrent;

import androidx.appcompat.widget.d1;
import io.netty.util.internal.StringUtil;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class DefaultThreadFactory implements ThreadFactory {
    private static final AtomicInteger poolId = new AtomicInteger();
    private final boolean daemon;
    private final AtomicInteger nextId;
    private final String prefix;
    private final int priority;
    protected final ThreadGroup threadGroup;

    public DefaultThreadFactory(Class<?> cls) {
        this(cls, false, 5);
    }

    public static String toPoolName(Class<?> cls) {
        if (cls == null) {
            throw new NullPointerException("poolType");
        }
        String strSimpleClassName = StringUtil.simpleClassName(cls);
        int length = strSimpleClassName.length();
        if (length == 0) {
            return "unknown";
        }
        if (length == 1) {
            return strSimpleClassName.toLowerCase(Locale.US);
        }
        if (!Character.isUpperCase(strSimpleClassName.charAt(0)) || !Character.isLowerCase(strSimpleClassName.charAt(1))) {
            return strSimpleClassName;
        }
        return Character.toLowerCase(strSimpleClassName.charAt(0)) + strSimpleClassName.substring(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = newThread(FastThreadLocalRunnable.wrap(runnable), this.prefix + this.nextId.incrementAndGet());
        try {
            boolean zIsDaemon = threadNewThread.isDaemon();
            boolean z10 = this.daemon;
            if (zIsDaemon != z10) {
                threadNewThread.setDaemon(z10);
            }
            int priority = threadNewThread.getPriority();
            int i3 = this.priority;
            if (priority != i3) {
                threadNewThread.setPriority(i3);
            }
        } catch (Exception unused) {
        }
        return threadNewThread;
    }

    public DefaultThreadFactory(String str) {
        this(str, false, 5);
    }

    public DefaultThreadFactory(Class<?> cls, boolean z10) {
        this(cls, z10, 5);
    }

    public DefaultThreadFactory(String str, boolean z10) {
        this(str, z10, 5);
    }

    public DefaultThreadFactory(Class<?> cls, int i3) {
        this(cls, false, i3);
    }

    public DefaultThreadFactory(String str, int i3) {
        this(str, false, i3);
    }

    public Thread newThread(Runnable runnable, String str) {
        return new FastThreadLocalThread(this.threadGroup, runnable, str);
    }

    public DefaultThreadFactory(Class<?> cls, boolean z10, int i3) {
        this(toPoolName(cls), z10, i3);
    }

    public DefaultThreadFactory(String str, boolean z10, int i3, ThreadGroup threadGroup) {
        this.nextId = new AtomicInteger();
        if (str == null) {
            throw new NullPointerException("poolName");
        }
        if (i3 >= 1 && i3 <= 10) {
            this.prefix = str + Soundex.SILENT_MARKER + poolId.incrementAndGet() + Soundex.SILENT_MARKER;
            this.daemon = z10;
            this.priority = i3;
            this.threadGroup = threadGroup;
            return;
        }
        throw new IllegalArgumentException(d1.m(i3, "priority: ", " (expected: Thread.MIN_PRIORITY <= priority <= Thread.MAX_PRIORITY)"));
    }

    public DefaultThreadFactory(String str, boolean z10, int i3) {
        this(str, z10, i3, System.getSecurityManager() == null ? Thread.currentThread().getThreadGroup() : System.getSecurityManager().getThreadGroup());
    }
}
