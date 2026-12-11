package com.ugreen.iot.adapter;

import com.ugreen.iot.ui.dev.ScanDeviceActivity;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends com.ugreen.common.base.b {
    public final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScanDeviceActivity f28263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.m f28264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f28265f;

    public P(ScanDeviceActivity scanDeviceActivity, com.ugreen.iot.ui.dev.x xVar, byte b10) {
        this.f28263d = scanDeviceActivity;
        this.f28265f = xVar;
        this.f27553b.add(new C1554s(ScanDeviceBigAdapter$itemBinder$1.INSTANCE, new com.ugreen.common.dbmigr.e(9), new C1541e(this, 6), 6));
        this.f28264e = new com.facebook.imagepipeline.cache.m(17);
    }

    @Override // com.ugreen.common.base.b
    public final void a(List newItems, com.ugreen.common.base.f fVar) {
        switch (this.c) {
            case 0:
                kotlin.jvm.internal.h.g(newItems, "newItems");
                super.a(newItems, this.f28264e);
                break;
            default:
                kotlin.jvm.internal.h.g(newItems, "newItems");
                super.a(newItems, this.f28264e);
                break;
        }
    }

    public P(ScanDeviceActivity scanDeviceActivity, com.ugreen.iot.ui.dev.x xVar) {
        this.f28263d = scanDeviceActivity;
        this.f28265f = xVar;
        this.f27553b.add(new C1554s(ScanDeviceAdapter$itemBinder$1.INSTANCE, new com.ugreen.common.dbmigr.e(8), new C1541e(this, 5), 5));
        this.f28264e = new com.facebook.imagepipeline.cache.m(17);
    }
}
