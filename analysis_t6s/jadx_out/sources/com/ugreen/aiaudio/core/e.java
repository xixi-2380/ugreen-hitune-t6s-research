package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.AiOperationCommand;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface e {
    Object a(ContinuationImpl continuationImpl);

    Object b(Continuation continuation);

    Object c(Continuation continuation);

    Object e(AiOperationCommand aiOperationCommand, Continuation continuation);

    String f();
}
