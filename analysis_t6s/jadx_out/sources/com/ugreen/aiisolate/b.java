package com.ugreen.aiisolate;

import com.ugreen.aiaudio.contract.N;
import com.ugreen.aiaudio.contract.O;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f27472a = new b();

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String aiType = ((N) obj).f27012a;
        int iIntValue = ((Number) obj2).intValue();
        h.g(aiType, "aiType");
        boolean z10 = true;
        if (h.b(aiType, O.f27014a) && iIntValue != 1) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
