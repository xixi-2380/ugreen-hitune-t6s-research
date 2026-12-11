package com.ugreen.rnmodule.ear;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1693h implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UGRNAIAssistantModule f29592a;

    public C1693h(UGRNAIAssistantModule uGRNAIAssistantModule) {
        this.f29592a = uGRNAIAssistantModule;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        com.ugreen.rnmodule.ear.ai.r rVar = (com.ugreen.rnmodule.ear.ai.r) obj;
        boolean z10 = rVar instanceof com.ugreen.rnmodule.ear.ai.d;
        UGRNAIAssistantModule uGRNAIAssistantModule = this.f29592a;
        if (z10) {
            com.ugreen.rnmodule.ear.controller.r rVar2 = uGRNAIAssistantModule.controller;
            if (rVar2 != null) {
                rVar2.f(rVar, uGRNAIAssistantModule.getEventEmitter());
            }
        } else if (rVar instanceof com.ugreen.rnmodule.ear.ai.c) {
            com.ugreen.rnmodule.ear.controller.r rVar3 = uGRNAIAssistantModule.controller;
            if (rVar3 != null) {
                rVar3.f(rVar, uGRNAIAssistantModule.getEventEmitter());
            }
        } else if (rVar instanceof com.ugreen.rnmodule.ear.ai.e) {
            com.ugreen.rnmodule.ear.controller.r rVar4 = uGRNAIAssistantModule.controller;
            if (rVar4 != null) {
                rVar4.f(rVar, uGRNAIAssistantModule.getEventEmitter());
            }
        } else if (rVar instanceof com.ugreen.rnmodule.ear.ai.b) {
            com.ugreen.rnmodule.ear.controller.r rVar5 = uGRNAIAssistantModule.controller;
            if (rVar5 != null) {
                rVar5.f(rVar, uGRNAIAssistantModule.getEventEmitter());
            }
        } else if (rVar instanceof com.ugreen.rnmodule.ear.ai.h) {
            com.ugreen.rnmodule.ear.controller.r rVar6 = uGRNAIAssistantModule.controller;
            if (rVar6 != null) {
                com.ugreen.rnmodule.ear.ai.h hVar = (com.ugreen.rnmodule.ear.ai.h) rVar;
                rVar6.h(hVar.f29450a, hVar.f29451b, -1, uGRNAIAssistantModule.getEventEmitter());
            }
        } else {
            kotlin.jvm.internal.h.b(rVar, com.ugreen.rnmodule.ear.ai.g.f29449a);
        }
        return kotlin.m.f33901a;
    }
}
