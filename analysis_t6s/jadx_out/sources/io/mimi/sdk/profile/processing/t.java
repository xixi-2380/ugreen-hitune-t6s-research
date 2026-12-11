package io.mimi.sdk.profile.processing;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C2074e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class t {
    public static final C2074e a(io.mimi.sdk.processing.e eVar) {
        kotlin.jvm.internal.h.g(eVar, "<this>");
        return new C2074e(new ProcessingParameterStateUtilsKt$asParameterFlow$1(eVar, null), EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }
}
