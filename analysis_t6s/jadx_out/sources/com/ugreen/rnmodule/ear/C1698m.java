package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.Promise;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.RecordingStopData;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1698m implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f29601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Promise f29602b;
    public final /* synthetic */ UGRNAIAssistantModule c;

    public C1698m(Ref$BooleanRef ref$BooleanRef, Promise promise, UGRNAIAssistantModule uGRNAIAssistantModule) {
        this.f29601a = ref$BooleanRef;
        this.f29602b = promise;
        this.c = uGRNAIAssistantModule;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        UGRNAIAssistantModule uGRNAIAssistantModule;
        com.ugreen.rnmodule.ear.controller.r rVar;
        com.ugreen.rnmodule.ear.ai.r rVar2 = (com.ugreen.rnmodule.ear.ai.r) obj;
        Ref$BooleanRef ref$BooleanRef = this.f29601a;
        if (!ref$BooleanRef.element && (rVar2 instanceof com.ugreen.rnmodule.ear.ai.g)) {
            ref$BooleanRef.element = true;
            this.f29602b.resolve(EarMappersKt.toWritableMap(new StandardResponse(new RecordingStopData("", 0, 0), 0, "stopRecording ok"), new C1689d(5)));
        } else if ((rVar2 instanceof com.ugreen.rnmodule.ear.ai.h) && (rVar = (uGRNAIAssistantModule = this.c).controller) != null) {
            com.ugreen.rnmodule.ear.ai.h hVar = (com.ugreen.rnmodule.ear.ai.h) rVar2;
            rVar.h(hVar.f29450a, hVar.f29451b, -1, uGRNAIAssistantModule.getEventEmitter());
        }
        return kotlin.m.f33901a;
    }
}
