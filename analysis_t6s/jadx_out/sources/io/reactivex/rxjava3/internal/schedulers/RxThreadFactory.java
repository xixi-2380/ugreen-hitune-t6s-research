package io.reactivex.rxjava3.internal.schedulers;

import androidx.appcompat.widget.d1;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class RxThreadFactory extends AtomicLong implements ThreadFactory {
    private static final long serialVersionUID = -7789753024099756196L;
    final boolean nonBlocking;
    final String prefix;
    final int priority;

    public RxThreadFactory(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.prefix + Soundex.SILENT_MARKER + incrementAndGet();
        Thread aVar = this.nonBlocking ? new Q1.a(runnable, str, 2) : new Thread(runnable, str);
        aVar.setPriority(this.priority);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return d1.p(this.prefix, "]", new StringBuilder("RxThreadFactory["));
    }

    public RxThreadFactory(String str, int i3) {
        this(str, i3, false);
    }

    public RxThreadFactory(String str, int i3, boolean z10) {
        this.prefix = str;
        this.priority = i3;
        this.nonBlocking = z10;
    }
}
