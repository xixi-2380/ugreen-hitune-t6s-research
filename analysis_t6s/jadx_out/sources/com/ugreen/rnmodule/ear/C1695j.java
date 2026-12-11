package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.Promise;
import com.ugreen.rnmodule.ear.model.AiStartRecordingParams;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1695j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Integer f29594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Promise f29595b;
    public final /* synthetic */ UGRNAIAssistantModule c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AiStartRecordingParams f29596d;

    public /* synthetic */ C1695j(Integer num, Promise promise, UGRNAIAssistantModule uGRNAIAssistantModule, AiStartRecordingParams aiStartRecordingParams) {
        this.f29594a = num;
        this.f29595b = promise;
        this.c = uGRNAIAssistantModule;
        this.f29596d = aiStartRecordingParams;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return UGRNAIAssistantModule.C16572.invokeSuspend$lambda$2(this.f29594a, this.f29595b, this.c, this.f29596d, ((Boolean) obj).booleanValue());
    }
}
