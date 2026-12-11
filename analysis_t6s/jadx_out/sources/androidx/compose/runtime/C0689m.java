package androidx.compose.runtime;

/* JADX INFO: renamed from: androidx.compose.runtime.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0689m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10781b;

    public /* synthetic */ C0689m(Object obj, int i3) {
        this.f10780a = i3;
        this.f10781b = obj;
    }

    public final void a() {
        switch (this.f10780a) {
            case 0:
                ((C0691n) this.f10781b).f10819z--;
                break;
            default:
                ((androidx.compose.runtime.snapshots.t) this.f10781b).j--;
                break;
        }
    }

    public final void b() {
        switch (this.f10780a) {
            case 0:
                ((C0691n) this.f10781b).f10819z++;
                break;
            default:
                ((androidx.compose.runtime.snapshots.t) this.f10781b).j++;
                break;
        }
    }
}
