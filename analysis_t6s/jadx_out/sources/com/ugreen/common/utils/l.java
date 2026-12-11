package com.ugreen.common.utils;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.ui.permission.a f27692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f27693b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(com.ugreen.iot.ui.permission.a aVar, m mVar, Handler handler) {
        super(handler);
        this.f27692a = aVar;
        this.f27693b = mVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        this.f27692a.invoke(Boolean.valueOf(this.f27693b.a()));
    }
}
