package com.horcrux.svg;

import android.graphics.Bitmap;
import com.facebook.react.uimanager.UIManagerHelper;
import com.horcrux.svg.events.SvgLoadEvent;

/* JADX INFO: renamed from: com.horcrux.svg.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1367y extends com.facebook.datasource.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1368z f22507a;

    public C1367y(C1368z c1368z) {
        this.f22507a = c1368z;
    }

    public final void a(Bitmap bitmap) {
        C1368z c1368z = this.f22507a;
        UIManagerHelper.getEventDispatcherForReactTag(c1368z.mContext, c1368z.getId()).dispatchEvent(new SvgLoadEvent(UIManagerHelper.getSurfaceId(c1368z), c1368z.getId(), c1368z.mContext, c1368z.f22513e, bitmap.getWidth(), bitmap.getHeight()));
        c1368z.j.set(false);
        SvgView svgView = c1368z.getSvgView();
        if (svgView != null) {
            svgView.invalidate();
        }
    }

    @Override // com.facebook.datasource.c
    public final void onFailureImpl(com.facebook.datasource.d dVar) {
        this.f22507a.j.set(false);
        p252u2.a.w(((com.facebook.datasource.b) dVar).c(), "RNSVG: fetchDecodedImage failed!", new Object[0]);
    }

    @Override // com.facebook.datasource.c
    public final void onNewResultImpl(com.facebook.datasource.d dVar) {
        com.facebook.datasource.b bVar = (com.facebook.datasource.b) dVar;
        if (bVar.f()) {
            p276x2.b bVar2 = (p276x2.b) bVar.getResult();
            try {
                a((bVar2 == null || !(bVar2.n() instanceof Z2.c)) ? null : ((Z2.e) ((Z2.c) bVar2.n())).f6481e);
            } finally {
                p276x2.b.m(bVar2);
            }
        }
    }
}
