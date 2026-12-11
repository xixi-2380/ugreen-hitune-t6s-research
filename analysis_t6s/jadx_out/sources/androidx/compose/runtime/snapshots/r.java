package androidx.compose.runtime.snapshots;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends A {
    public p296z.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10952d;

    public r(p296z.d dVar) {
        this.c = dVar;
    }

    @Override // androidx.compose.runtime.snapshots.A
    public final void a(A a2) {
        kotlin.jvm.internal.h.e(a2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
        r rVar = (r) a2;
        synchronized (q.f10951b) {
            this.c = rVar.c;
            this.f10952d = rVar.f10952d;
        }
    }

    @Override // androidx.compose.runtime.snapshots.A
    public final A b() {
        return new r(this.c);
    }
}
