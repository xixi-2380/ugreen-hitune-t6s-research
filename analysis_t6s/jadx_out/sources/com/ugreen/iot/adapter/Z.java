package com.ugreen.iot.adapter;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Z extends com.ugreen.common.base.b {
    public final Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.ugreen.iot.ui.fragment.deviceSetup.a f28273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.ugreen.iot.ui.fragment.deviceSetup.b f28274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p192p2.c f28275f;

    public Z(Context context, com.ugreen.iot.ui.fragment.deviceSetup.a aVar, com.ugreen.iot.ui.fragment.deviceSetup.b bVar) {
        this.c = context;
        this.f28273d = aVar;
        this.f28274e = bVar;
        C1554s c1554s = new C1554s(WifiListAdapter$titleBinder$1.INSTANCE, new com.ugreen.common.dbmigr.e(10), new Y(this, 0), 8);
        C1538b c1538b = new C1538b(WifiListAdapter$itemBinder$1.INSTANCE, new Y(this, 1), 13);
        this.f27553b.add(c1554s);
        this.f27553b.add(c1538b);
        this.f28275f = new p192p2.c();
    }

    @Override // com.ugreen.common.base.b
    public final void a(List newItems, com.ugreen.common.base.f fVar) {
        kotlin.jvm.internal.h.g(newItems, "newItems");
        super.a(newItems, this.f28275f);
    }
}
