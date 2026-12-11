package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import com.ugreen.iot.R;

/* JADX INFO: renamed from: androidx.appcompat.widget.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0326g extends p167n.t {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f7859l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0338m f7860m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0326g(C0338m c0338m, Context context, p167n.j jVar, View view) {
        super(context, jVar, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.f7860m = c0338m;
        this.f36087f = 8388613;
        Ac.e eVar = c0338m.x;
        this.f36089h = eVar;
        p167n.r rVar = this.f36090i;
        if (rVar != null) {
            rVar.j(eVar);
        }
    }

    @Override // p167n.t
    public final void c() {
        switch (this.f7859l) {
            case 0:
                C0338m c0338m = this.f7860m;
                c0338m.f7906u = null;
                c0338m.f7908y = 0;
                super.c();
                break;
            default:
                C0338m c0338m2 = this.f7860m;
                p167n.j jVar = c0338m2.c;
                if (jVar != null) {
                    jVar.c(true);
                }
                c0338m2.f7905t = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0326g(C0338m c0338m, Context context, p167n.C c, View view) {
        super(context, c, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.f7860m = c0338m;
        if ((c.f35978A.x & 32) != 32) {
            View view2 = c0338m.j;
            this.f36086e = view2 == null ? (View) c0338m.f7895h : view2;
        }
        Ac.e eVar = c0338m.x;
        this.f36089h = eVar;
        p167n.r rVar = this.f36090i;
        if (rVar != null) {
            rVar.j(eVar);
        }
    }
}
