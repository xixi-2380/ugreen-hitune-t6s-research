package p034c8;

import Ne.b;
import Ob.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f14157b = new d(0);
    public static final d c = new d(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14158a;

    public /* synthetic */ d(int i3) {
        this.f14158a = i3;
    }

    @Override // Ob.a
    public final void run() {
        switch (this.f14158a) {
            case 0:
                b bVar = Ne.d.f3853a;
                bVar.o("Fc#Connector");
                bVar.e("applyUserInfo cancel", new Object[0]);
                break;
            default:
                b bVar2 = Ne.d.f3853a;
                bVar2.o("Fc#Connector");
                bVar2.e("applyUserInfo success", new Object[0]);
                break;
        }
    }
}
