package com.ugreen.aiaudio.core;

import com.jieli.jl_rcsp.constant.Command;
import com.ugreen.aiaudio.contract.InterfaceC1475w;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.aiaudio.core.DefaultAiAdapterManager", f = "DefaultAiAdapterManager.kt", l = {874, Command.CMD_RECEIVE_SPEECH_CANCEL, Command.CMD_GET_EXTERNAL_FLASH_MSG, Command.CMD_SET_DEVICE_STORAGE, Command.CMD_GET_DEVICE_CONFIG_INFO}, m = "startOperation")
final class DefaultAiAdapterManager$startOperation$1<E extends InterfaceC1475w> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultAiAdapterManager$startOperation$1(h hVar, Continuation<? super DefaultAiAdapterManager$startOperation$1> continuation) {
        super(continuation);
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return h.a(this.this$0, null, null, null, this);
    }
}
