package com.ugreen.iot.adapter;

import android.content.Context;
import com.ugreen.iot.ui.dev.ScanDeviceOldActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends com.ugreen.common.base.b {
    public final /* synthetic */ int c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f28252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f28253e;

    public J(ScanDeviceOldActivity scanDeviceOldActivity) {
        this.f28252d = scanDeviceOldActivity;
        this.f27553b.add(new C1538b(ScanDeviceOldAdapter$itemBinder$1.INSTANCE, new C1541e(this, 7), 12));
        this.f28253e = new p183o6.a(17);
    }

    @Override // com.ugreen.common.base.b
    public void a(List newItems, com.ugreen.common.base.f fVar) {
        switch (this.c) {
            case 3:
                kotlin.jvm.internal.h.g(newItems, "newItems");
                super.a(newItems, (p183o6.a) this.f28253e);
                break;
            default:
                super.a(newItems, fVar);
                break;
        }
    }

    public J(ScanDeviceOldActivity scanDeviceOldActivity, com.ugreen.iot.ui.dev.K k) {
        this.f28252d = k;
        this.f27553b.add(new C1538b(ProductGroupOldAdapter$itemBinder$1.INSTANCE, new C1541e(this, 4), 7));
    }

    public J(ScanDeviceOldActivity scanDeviceOldActivity, com.ugreen.iot.ui.dev.K k, byte b10) {
        this.f28252d = scanDeviceOldActivity;
        this.f28253e = k;
        C1538b c1538b = new C1538b(ProductItemOldAdapter$titleBinder$1.INSTANCE, new L(this, 0), 9);
        C1538b c1538b2 = new C1538b(ProductItemOldAdapter$itemBinder$1.INSTANCE, new L(this, 1), 10);
        C1538b c1538b3 = new C1538b(ProductItemOldAdapter$itemEndTipBinder$1.INSTANCE, new C1537a(7), 11);
        this.f27553b.add(c1538b);
        this.f27553b.add(c1538b2);
        this.f27553b.add(c1538b3);
    }

    public J(Context mContext, com.ugreen.iot.ui.dev.x onItemClick) {
        kotlin.jvm.internal.h.g(mContext, "mContext");
        kotlin.jvm.internal.h.g(onItemClick, "onItemClick");
        this.f28252d = mContext;
        this.f28253e = onItemClick;
        C1538b c1538b = new C1538b(ProductItemAdapter$subTitleBinder$1.INSTANCE, new K(this, 0), 8);
        C1554s c1554s = new C1554s(ProductItemAdapter$itemBinder$1.INSTANCE, new K5.d(this, 15), new K(this, 1), 4);
        this.f27553b.add(c1538b);
        this.f27553b.add(c1554s);
    }
}
