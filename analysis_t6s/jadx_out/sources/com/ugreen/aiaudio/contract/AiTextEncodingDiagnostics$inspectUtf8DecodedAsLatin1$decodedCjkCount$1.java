package com.ugreen.aiaudio.contract;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class AiTextEncodingDiagnostics$inspectUtf8DecodedAsLatin1$decodedCjkCount$1 extends FunctionReferenceImpl implements Function1 {
    public AiTextEncodingDiagnostics$inspectUtf8DecodedAsLatin1$decodedCjkCount$1(Object obj) {
        super(1, obj, M.class, "isCjkCodePoint", "isCjkCodePoint(I)Z", 0);
    }

    public final Boolean invoke(int i3) {
        return Boolean.valueOf(M.a((M) this.receiver, i3));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }
}
