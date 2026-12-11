package com.ugreen.aiaudio.vendor.joygem;

import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.C2128q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f27342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2128q f27343b;

    public /* synthetic */ u(w wVar, C2128q c2128q) {
        this.f27342a = wVar;
        this.f27343b = c2128q;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C2128q c2128q = this.f27343b;
        if (zBooleanValue) {
            w.e(this.f27342a, AiDiagnosticLevel.INFO, "JOYGEM_DEVICE_AUTH", "sdk_auth_info_ready", null, 24);
            c2128q.Y(Boolean.TRUE);
        } else {
            c2128q.Y(Boolean.FALSE);
        }
        return kotlin.m.f33901a;
    }
}
