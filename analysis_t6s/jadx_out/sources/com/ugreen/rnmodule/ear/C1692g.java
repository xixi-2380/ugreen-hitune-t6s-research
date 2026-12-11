package com.ugreen.rnmodule.ear;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1692g implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UGRNAIAssistantModule f29591a;

    public C1692g(UGRNAIAssistantModule uGRNAIAssistantModule) {
        this.f29591a = uGRNAIAssistantModule;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        com.ugreen.rnmodule.ear.controller.r rVar;
        com.ugreen.rnmodule.ear.ai.r rVar2 = (com.ugreen.rnmodule.ear.ai.r) obj;
        boolean z10 = rVar2 instanceof com.ugreen.rnmodule.ear.ai.o;
        UGRNAIAssistantModule uGRNAIAssistantModule = this.f29591a;
        if (z10) {
            com.ugreen.rnmodule.ear.controller.r rVar3 = uGRNAIAssistantModule.controller;
            if (rVar3 != null) {
                rVar3.f(rVar2, uGRNAIAssistantModule.getEventEmitter());
            }
        } else if ((rVar2 instanceof com.ugreen.rnmodule.ear.ai.h) && (rVar = uGRNAIAssistantModule.controller) != null) {
            com.ugreen.rnmodule.ear.ai.h hVar = (com.ugreen.rnmodule.ear.ai.h) rVar2;
            rVar.h(hVar.f29450a, hVar.f29451b, -1, uGRNAIAssistantModule.getEventEmitter());
        }
        return kotlin.m.f33901a;
    }
}
