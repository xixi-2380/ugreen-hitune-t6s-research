package kotlinx.coroutines.internal;

import com.iflytek.sparkchain.utils.DataUtil;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class r extends d implements v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35305d = AtomicIntegerFieldUpdater.newUpdater(r.class, "cleanedAndPointers$volatile");
    public final long c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public r(long j, r rVar, int i3) {
        super(rVar);
        this.c = j;
        this.cleanedAndPointers$volatile = i3 << 16;
    }

    @Override // kotlinx.coroutines.internal.d
    public final boolean d() {
        return f35305d.get(this) == g() && c() != null;
    }

    public final boolean f() {
        return f35305d.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i3, kotlin.coroutines.h hVar);

    public final void i() {
        if (f35305d.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f35305d;
            i3 = atomicIntegerFieldUpdater.get(this);
            if (i3 == g() && c() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, DataUtil.SIZE_64K + i3));
        return true;
    }
}
