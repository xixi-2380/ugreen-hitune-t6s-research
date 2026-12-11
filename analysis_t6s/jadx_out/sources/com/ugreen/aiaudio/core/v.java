package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.AiOperationResourceOwner;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.InterfaceC1459n0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements InterfaceC1459n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AiOperationResourceOwner f27186b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SuspendLambda f27187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SuspendLambda f27188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SuspendLambda f27189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f27190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f27191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f27192i;

    /* JADX WARN: Multi-variable type inference failed */
    public v(String str, AiOperationResourceOwner owner, String str2, Function1 function1, Function1 function2, Function1 function3) {
        kotlin.jvm.internal.h.g(owner, "owner");
        this.f27185a = str;
        this.f27186b = owner;
        this.c = str2;
        this.f27187d = (SuspendLambda) function1;
        this.f27188e = (SuspendLambda) function2;
        this.f27189f = (SuspendLambda) function3;
        this.f27190g = new AtomicBoolean(false);
        this.f27191h = new AtomicBoolean(false);
        this.f27192i = new AtomicBoolean(false);
    }

    public static Object a(AtomicBoolean atomicBoolean, Function1 function1, Continuation continuation) {
        return atomicBoolean.compareAndSet(false, true) ? function1.invoke(continuation) : new F(kotlin.m.f33901a);
    }

    public /* synthetic */ v(AiOperationResourceOwner aiOperationResourceOwner, String str, Function1 function1) {
        OperationResourceLease$1 operationResourceLease$1 = new OperationResourceLease$1(null);
        this("joygem_generation", aiOperationResourceOwner, str, operationResourceLease$1, operationResourceLease$1, function1);
    }
}
