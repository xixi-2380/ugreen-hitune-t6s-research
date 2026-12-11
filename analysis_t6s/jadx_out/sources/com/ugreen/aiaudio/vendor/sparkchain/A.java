package com.ugreen.aiaudio.vendor.sparkchain;

import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import java.io.Serializable;
import kotlin.coroutines.CombinedContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class A implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27368b;
    public final /* synthetic */ Serializable c;

    public /* synthetic */ A(int i3, Serializable serializable, Object obj) {
        this.f27367a = i3;
        this.f27368b = obj;
        this.c = serializable;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f27367a) {
            case 0:
                E e10 = (E) this.f27368b;
                String str = (String) this.c;
                String detail = (String) obj;
                InterfaceC1473v interfaceC1473v = (InterfaceC1473v) obj2;
                kotlin.jvm.internal.h.g(detail, "detail");
                e10.e(interfaceC1473v == null ? AiDiagnosticLevel.INFO : AiDiagnosticLevel.WARN, detail, "recording_realtime_tts", str, interfaceC1473v);
                return kotlin.m.f33901a;
            default:
                return CombinedContext.writeReplace$lambda$3((kotlin.coroutines.h[]) this.f27368b, (Ref$IntRef) this.c, (kotlin.m) obj, (kotlin.coroutines.f) obj2);
        }
    }
}
