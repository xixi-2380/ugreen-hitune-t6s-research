package com.ugreen.iot.ui.user;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class EmailSuffixSuggestionController$adapter$1 extends FunctionReferenceImpl implements Function1 {
    public EmailSuffixSuggestionController$adapter$1(Object obj) {
        super(1, obj, C1603x.class, "selectSuggestion", "selectSuggestion(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return kotlin.m.f33901a;
    }

    public final void invoke(String p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        C1603x c1603x = (C1603x) this.receiver;
        c1603x.b();
        c1603x.f29052d.invoke(p3);
    }
}
