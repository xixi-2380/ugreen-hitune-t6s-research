package androidx.compose.runtime.snapshots;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends A {
    public androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10948e;

    public o(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b bVar) {
        this.c = bVar;
    }

    @Override // androidx.compose.runtime.snapshots.A
    public final void a(A a2) {
        synchronized (q.f10950a) {
            kotlin.jvm.internal.h.e(a2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
            this.c = ((o) a2).c;
            this.f10947d = ((o) a2).f10947d;
            this.f10948e = ((o) a2).f10948e;
        }
    }

    @Override // androidx.compose.runtime.snapshots.A
    public final A b() {
        return new o(this.c);
    }
}
