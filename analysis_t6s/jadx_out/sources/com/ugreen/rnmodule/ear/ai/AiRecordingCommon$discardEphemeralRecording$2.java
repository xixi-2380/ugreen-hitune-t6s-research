package com.ugreen.rnmodule.ear.ai;

import com.tencent.mars.xlog.Log;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class AiRecordingCommon$discardEphemeralRecording$2 extends FunctionReferenceImpl implements Function2 {
    public AiRecordingCommon$discardEphemeralRecording$2(Object obj) {
        super(2, obj, s.class, "log", "log(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (String) obj2);
        return kotlin.m.f33901a;
    }

    public final void invoke(String p3, String p10) {
        kotlin.jvm.internal.h.g(p3, "p0");
        kotlin.jvm.internal.h.g(p10, "p1");
        ((s) this.receiver).getClass();
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i(p3, p10);
    }
}
