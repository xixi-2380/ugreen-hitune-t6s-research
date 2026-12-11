package com.ugreen.rnmodule.ear;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1697l implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UGRNAIAssistantModule f29599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.rnmodule.ear.controller.r f29600b;

    public C1697l(UGRNAIAssistantModule uGRNAIAssistantModule, com.ugreen.rnmodule.ear.controller.r rVar) {
        this.f29599a = uGRNAIAssistantModule;
        this.f29600b = rVar;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        boolean z10;
        com.ugreen.rnmodule.ear.ai.r rVar = (com.ugreen.rnmodule.ear.ai.r) obj;
        boolean z11 = rVar instanceof com.ugreen.rnmodule.ear.ai.p;
        UGRNAIAssistantModule uGRNAIAssistantModule = this.f29599a;
        if (z11) {
            com.ugreen.rnmodule.ear.ai.p pVar = (com.ugreen.rnmodule.ear.ai.p) rVar;
            String str = pVar.f29505a;
            boolean z12 = pVar.f29506b;
            z10 = str.length() > 0;
            int length = str.length();
            StringBuilder sbQ = androidx.media3.common.d.q("startTranslate streamEvent=text_update,index=0,isComplete=", ",textPresent=", ",chars=", z12, z10);
            sbQ.append(length);
            uGRNAIAssistantModule.showLog(UGRNAIAssistantModule.MODULE_NAME, sbQ.toString());
        } else if (rVar instanceof com.ugreen.rnmodule.ear.ai.i) {
            String str2 = ((com.ugreen.rnmodule.ear.ai.i) rVar).f29452a;
            z10 = str2.length() > 0;
            uGRNAIAssistantModule.showLog(UGRNAIAssistantModule.MODULE_NAME, "startTranslate streamEvent=internal_final,textPresent=" + z10 + ",chars=" + str2.length());
        } else if (kotlin.jvm.internal.h.b(rVar, com.ugreen.rnmodule.ear.ai.g.f29449a)) {
            uGRNAIAssistantModule.showLog(UGRNAIAssistantModule.MODULE_NAME, "startTranslate streamEvent=internal_complete");
        } else if (rVar instanceof com.ugreen.rnmodule.ear.ai.h) {
            com.ugreen.rnmodule.ear.ai.h hVar = (com.ugreen.rnmodule.ear.ai.h) rVar;
            uGRNAIAssistantModule.showLog(UGRNAIAssistantModule.MODULE_NAME, "startTranslate streamEvent=error,code=" + hVar.f29450a + ",messagePresent=" + (!kotlin.text.q.N0(hVar.f29451b)));
        }
        if (z11) {
            com.ugreen.rnmodule.ear.ai.p pVar2 = (com.ugreen.rnmodule.ear.ai.p) rVar;
            com.ugreen.rnmodule.ear.controller.r.g(this.f29600b, rVar, 0, pVar2.f29505a, pVar2.f29506b, null, 0L, 0L, null, uGRNAIAssistantModule.getEventEmitter(), 496);
        } else if (rVar instanceof com.ugreen.rnmodule.ear.ai.h) {
            com.ugreen.rnmodule.ear.ai.h hVar2 = (com.ugreen.rnmodule.ear.ai.h) rVar;
            this.f29600b.h(hVar2.f29450a, hVar2.f29451b, 2, uGRNAIAssistantModule.getEventEmitter());
        }
        return kotlin.m.f33901a;
    }
}
