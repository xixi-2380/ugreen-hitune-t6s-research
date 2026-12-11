package androidx.compose.ui.input.pointer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11389b;
    public final long c;

    public d(long j, long j2, long j3) {
        this.f11388a = j;
        this.f11389b = j2;
        int i3 = F.c.f1552e;
        this.c = j3;
    }

    public final String toString() {
        return "HistoricalChange(uptimeMillis=" + this.f11388a + ", position=" + ((Object) F.c.i(this.f11389b)) + ')';
    }
}
