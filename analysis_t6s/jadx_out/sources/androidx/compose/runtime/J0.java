package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class J0 extends androidx.compose.runtime.snapshots.A {
    public Object c;

    public J0(Object obj) {
        this.c = obj;
    }

    @Override // androidx.compose.runtime.snapshots.A
    public final void a(androidx.compose.runtime.snapshots.A a2) {
        kotlin.jvm.internal.h.e(a2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
        this.c = ((J0) a2).c;
    }

    @Override // androidx.compose.runtime.snapshots.A
    public final androidx.compose.runtime.snapshots.A b() {
        return new J0(this.c);
    }
}
