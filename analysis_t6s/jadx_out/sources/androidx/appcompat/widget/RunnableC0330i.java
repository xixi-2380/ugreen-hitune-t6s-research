package androidx.appcompat.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.appcompat.widget.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0330i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0326g f7873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0338m f7874b;

    public RunnableC0330i(C0338m c0338m, C0326g c0326g) {
        this.f7874b = c0338m;
        this.f7873a = c0326g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p167n.h hVar;
        C0338m c0338m = this.f7874b;
        p167n.j jVar = c0338m.c;
        if (jVar != null && (hVar = jVar.f36031e) != null) {
            hVar.s(jVar);
        }
        View view = (View) c0338m.f7895h;
        if (view != null && view.getWindowToken() != null) {
            C0326g c0326g = this.f7873a;
            if (c0326g.b()) {
                c0338m.f7905t = c0326g;
            } else if (c0326g.f36086e != null) {
                c0326g.d(0, 0, false, false);
                c0338m.f7905t = c0326g;
            }
        }
        c0338m.f7907v = null;
    }
}
