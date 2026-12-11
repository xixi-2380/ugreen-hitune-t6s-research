package com.ugreen.rnmodule.ear;

import com.realsil.sdk.dfu.DfuException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1694i implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UGRNAIAssistantModule f29593a;

    public C1694i(UGRNAIAssistantModule uGRNAIAssistantModule) {
        this.f29593a = uGRNAIAssistantModule;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        com.ugreen.rnmodule.ear.controller.r rVar;
        com.ugreen.rnmodule.ear.controller.r rVar2;
        com.ugreen.rnmodule.ear.ai.r rVar3 = (com.ugreen.rnmodule.ear.ai.r) obj;
        boolean z10 = rVar3 instanceof com.ugreen.rnmodule.ear.ai.j;
        UGRNAIAssistantModule uGRNAIAssistantModule = this.f29593a;
        if (z10) {
            com.ugreen.rnmodule.ear.ai.j jVar = (com.ugreen.rnmodule.ear.ai.j) rVar3;
            if (jVar.f29496b.length() > 0 && (rVar2 = uGRNAIAssistantModule.controller) != null) {
                com.ugreen.rnmodule.ear.controller.r.g(rVar2, rVar3, jVar.f29495a, jVar.f29496b, jVar.f29497d, null, 0L, 0L, jVar.c, uGRNAIAssistantModule.getEventEmitter(), 240);
            }
        } else if (rVar3 instanceof com.ugreen.rnmodule.ear.ai.q) {
            com.ugreen.rnmodule.ear.ai.q qVar = (com.ugreen.rnmodule.ear.ai.q) rVar3;
            if (qVar.f29508b.length() > 0 && (rVar = uGRNAIAssistantModule.controller) != null) {
                com.ugreen.rnmodule.ear.controller.r.g(rVar, rVar3, qVar.f29507a, qVar.f29508b, false, null, 0L, 0L, qVar.c, uGRNAIAssistantModule.getEventEmitter(), 240);
            }
        } else if (rVar3 instanceof com.ugreen.rnmodule.ear.ai.k) {
            com.ugreen.rnmodule.ear.controller.r rVar4 = uGRNAIAssistantModule.controller;
            if (rVar4 != null) {
                com.ugreen.rnmodule.ear.ai.k kVar = (com.ugreen.rnmodule.ear.ai.k) rVar3;
                com.ugreen.rnmodule.ear.controller.r.g(rVar4, rVar3, 0, null, false, kVar.f29498a, kVar.f29499b, kVar.c, null, uGRNAIAssistantModule.getEventEmitter(), DfuException.ERROR_READ_DEVICE_INFO_ERROR);
            }
        } else if (rVar3 instanceof com.ugreen.rnmodule.ear.ai.m) {
            com.ugreen.rnmodule.ear.controller.r rVar5 = uGRNAIAssistantModule.controller;
            if (rVar5 != null) {
                com.ugreen.rnmodule.ear.controller.r.g(rVar5, rVar3, 0, null, false, null, 0L, 0L, null, uGRNAIAssistantModule.getEventEmitter(), 510);
            }
        } else if (rVar3 instanceof com.ugreen.rnmodule.ear.ai.f) {
            com.ugreen.rnmodule.ear.controller.r rVar6 = uGRNAIAssistantModule.controller;
            if (rVar6 != null) {
                rVar6.f(rVar3, uGRNAIAssistantModule.getEventEmitter());
            }
        } else if (!(rVar3 instanceof com.ugreen.rnmodule.ear.ai.i)) {
            if (rVar3 instanceof com.ugreen.rnmodule.ear.ai.h) {
                com.ugreen.rnmodule.ear.controller.r rVar7 = uGRNAIAssistantModule.controller;
                if (rVar7 != null) {
                    com.ugreen.rnmodule.ear.ai.h hVar = (com.ugreen.rnmodule.ear.ai.h) rVar3;
                    rVar7.h(hVar.f29450a, hVar.f29451b, 1, uGRNAIAssistantModule.getEventEmitter());
                }
            } else {
                kotlin.jvm.internal.h.b(rVar3, com.ugreen.rnmodule.ear.ai.g.f29449a);
            }
        }
        return kotlin.m.f33901a;
    }
}
