package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.AiOperationResourceOwner;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.InterfaceC1461o0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements InterfaceC1461o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AiOperationResourceOwner f27199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FunctionReferenceImpl f27200b;
    public final AtomicBoolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public y(AiOperationResourceOwner owner, String str, Function1 function1) {
        kotlin.jvm.internal.h.g(owner, "owner");
        this.f27199a = owner;
        this.f27200b = (FunctionReferenceImpl) function1;
        this.c = new AtomicBoolean(false);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.FunctionReferenceImpl] */
    public final Object a(Continuation continuation) {
        return this.c.compareAndSet(false, true) ? this.f27200b.invoke(continuation) : new F(kotlin.m.f33901a);
    }
}
