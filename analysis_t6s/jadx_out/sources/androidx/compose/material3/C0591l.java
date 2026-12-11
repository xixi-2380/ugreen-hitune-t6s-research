package androidx.compose.material3;

/* JADX INFO: renamed from: androidx.compose.material3.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0591l implements androidx.compose.foundation.gestures.C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10318b;

    public /* synthetic */ C0591l(Object obj, int i3) {
        this.f10317a = i3;
        this.f10318b = obj;
    }

    @Override // androidx.compose.foundation.gestures.C
    public final void a(float f10) {
        switch (this.f10317a) {
            case 0:
                C0601n c0601n = (C0601n) this.f10318b;
                InterfaceC0566g.a(c0601n.f10362n, c0601n.e(f10));
                break;
            default:
                ((U2) this.f10318b).a(f10);
                break;
        }
    }
}
