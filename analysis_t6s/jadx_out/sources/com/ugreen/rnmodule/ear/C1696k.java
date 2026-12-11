package com.ugreen.rnmodule.ear;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1696k implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UGRNAIAssistantModule f29597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.rnmodule.ear.controller.r f29598b;

    public C1696k(UGRNAIAssistantModule uGRNAIAssistantModule, com.ugreen.rnmodule.ear.controller.r rVar) {
        this.f29597a = uGRNAIAssistantModule;
        this.f29598b = rVar;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        boolean z10;
        com.ugreen.rnmodule.ear.ai.r rVar = (com.ugreen.rnmodule.ear.ai.r) obj;
        boolean z11 = rVar instanceof com.ugreen.rnmodule.ear.ai.n;
        UGRNAIAssistantModule uGRNAIAssistantModule = this.f29597a;
        if (z11) {
            com.ugreen.rnmodule.ear.ai.n nVar = (com.ugreen.rnmodule.ear.ai.n) rVar;
            String str = nVar.f29502a;
            boolean z12 = nVar.f29503b;
            boolean z13 = str.length() > 0;
            int length = str.length();
            boolean z14 = nVar.c.length() > 0;
            String str2 = nVar.f29504d;
            z10 = str2 == null || str2.length() == 0;
            StringBuilder sbQ = androidx.media3.common.d.q("startSummary streamEvent=summary_update,index=0,isComplete=", ",textPresent=", ",chars=", z12, z13);
            sbQ.append(length);
            sbQ.append(",sessionIdPresent=");
            sbQ.append(z14);
            sbQ.append(",titlePresent=");
            sbQ.append(!z10);
            uGRNAIAssistantModule.showLog(UGRNAIAssistantModule.MODULE_NAME, sbQ.toString());
        } else if (rVar instanceof com.ugreen.rnmodule.ear.ai.i) {
            String str3 = ((com.ugreen.rnmodule.ear.ai.i) rVar).f29452a;
            z10 = str3.length() > 0;
            uGRNAIAssistantModule.showLog(UGRNAIAssistantModule.MODULE_NAME, "startSummary streamEvent=internal_final,textPresent=" + z10 + ",chars=" + str3.length());
        } else if (kotlin.jvm.internal.h.b(rVar, com.ugreen.rnmodule.ear.ai.g.f29449a)) {
            uGRNAIAssistantModule.showLog(UGRNAIAssistantModule.MODULE_NAME, "startSummary streamEvent=internal_complete");
        } else if (rVar instanceof com.ugreen.rnmodule.ear.ai.h) {
            com.ugreen.rnmodule.ear.ai.h hVar = (com.ugreen.rnmodule.ear.ai.h) rVar;
            uGRNAIAssistantModule.showLog(UGRNAIAssistantModule.MODULE_NAME, "startSummary streamEvent=error,code=" + hVar.f29450a + ",messagePresent=" + (!kotlin.text.q.N0(hVar.f29451b)));
        }
        if (z11) {
            com.ugreen.rnmodule.ear.ai.n nVar2 = (com.ugreen.rnmodule.ear.ai.n) rVar;
            com.ugreen.rnmodule.ear.controller.r.g(this.f29598b, rVar, 0, nVar2.f29502a, nVar2.f29503b, null, 0L, 0L, null, uGRNAIAssistantModule.getEventEmitter(), 496);
        } else if (rVar instanceof com.ugreen.rnmodule.ear.ai.h) {
            com.ugreen.rnmodule.ear.ai.h hVar2 = (com.ugreen.rnmodule.ear.ai.h) rVar;
            this.f29598b.h(hVar2.f29450a, hVar2.f29451b, 3, uGRNAIAssistantModule.getEventEmitter());
        }
        return kotlin.m.f33901a;
    }
}
