package com.ugreen.aiisolate;

import android.content.Context;
import com.ugreen.aiaudio.vendor.joygem.w;
import com.ugreen.iot.utils.o;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f27470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27471b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ a(Context context, String str, boolean z10) {
        o oVar = o.f29090a;
        this.f27470a = context;
        this.f27471b = str;
        this.c = z10;
    }

    @Override // p051dc.a
    public final Object invoke() {
        o oVar = o.f29090a;
        String str = this.f27471b;
        h.d(str);
        Context context = this.f27470a;
        return new w(new com.ugreen.aiaudio.vendor.joygem.d(context, str, this.c), new com.ugreen.aiisolate.bridge.e(), new D1.e(context, 16));
    }
}
