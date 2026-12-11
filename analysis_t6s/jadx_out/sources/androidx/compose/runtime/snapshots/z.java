package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.AtomicInt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInt f10984a = new AtomicInt(0);

    public final boolean i(int i3) {
        return (i3 & this.f10984a.get()) != 0;
    }

    public final void j(int i3) {
        AtomicInt atomicInt;
        int i10;
        do {
            atomicInt = this.f10984a;
            i10 = atomicInt.get();
            if ((i10 & i3) != 0) {
                return;
            }
        } while (!atomicInt.compareAndSet(i10, i10 | i3));
    }
}
