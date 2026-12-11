package com.ugreen.aiisolate;

import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.vendor.joygem.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class DomesticIsolateAiProvider$Companion$createDelegate$1 extends FunctionReferenceImpl implements Function1 {
    public DomesticIsolateAiProvider$Companion$createDelegate$1(Object obj) {
        super(1, obj, i.class, "invalidateDeviceAuthentication", "invalidateDeviceAuthentication(Ljava/lang/String;)Lcom/ugreen/aiaudio/contract/AiResult;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final G invoke(String p3) {
        h.g(p3, "p0");
        return ((i) this.receiver).h(p3);
    }
}
