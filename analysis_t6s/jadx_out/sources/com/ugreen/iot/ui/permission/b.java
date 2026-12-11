package com.ugreen.iot.ui.permission;

import android.content.Context;
import com.ugreen.common.utils.m;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f28820b;

    public /* synthetic */ b(f fVar, int i3) {
        this.f28819a = i3;
        this.f28820b = fVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f28819a) {
            case 0:
                Context applicationContext = this.f28820b.f28826a.getApplicationContext();
                h.f(applicationContext, "getApplicationContext(...)");
                return new m(applicationContext);
            case 1:
                f fVar = this.f28820b;
                return new com.ugreen.common.utils.a(fVar.f28826a, new a(fVar, 0));
            default:
                this.f28820b.f28837o = null;
                return kotlin.m.f33901a;
        }
    }
}
