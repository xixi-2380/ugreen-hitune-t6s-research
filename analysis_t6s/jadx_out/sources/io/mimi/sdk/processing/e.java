package io.mimi.sdk.processing;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface e {
    Object a(Continuation continuation);

    Object e(Object obj, ContinuationImpl continuationImpl);

    Object f(Function1 function1, Continuation continuation);

    Object getValue();
}
