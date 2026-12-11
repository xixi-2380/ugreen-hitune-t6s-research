package com.ugreen.rnmodule.ear.ai.isolate;

import com.ugreen.aiaudio.contract.InterfaceC1475w;
import com.ugreen.rnmodule.ear.ai.r;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f29457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f29458b;
    public final /* synthetic */ Function1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f29459d;

    public b(Function2 function2, AtomicBoolean atomicBoolean, Function1 function1, InterfaceC2084j interfaceC2084j) {
        this.f29457a = function2;
        this.f29458b = atomicBoolean;
        this.c = function1;
        this.f29459d = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object emit(InterfaceC1475w interfaceC1475w, Continuation continuation) {
        FacadeBackedIsolateAiProvider$operationFlow$2$1$emit$1 facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1;
        InterfaceC2084j interfaceC2084j;
        InterfaceC1475w interfaceC1475w2;
        Iterator it;
        if (continuation instanceof FacadeBackedIsolateAiProvider$operationFlow$2$1$emit$1) {
            facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1 = (FacadeBackedIsolateAiProvider$operationFlow$2$1$emit$1) continuation;
            int i3 = facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1 = new FacadeBackedIsolateAiProvider$operationFlow$2$1$emit$1(this, continuation);
            }
        } else {
            facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1 = new FacadeBackedIsolateAiProvider$operationFlow$2$1$emit$1(this, continuation);
        }
        Object obj = facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            Iterator it2 = ((Iterable) this.f29457a.invoke(interfaceC1475w, this.f29458b)).iterator();
            interfaceC2084j = this.f29459d;
            interfaceC1475w2 = interfaceC1475w;
            it = it2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1.L$2;
            interfaceC2084j = (InterfaceC2084j) facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1.L$1;
            InterfaceC1475w interfaceC1475w3 = (InterfaceC1475w) facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1.L$0;
            kotlin.f.b(obj);
            interfaceC1475w2 = interfaceC1475w3;
        }
        while (it.hasNext()) {
            r rVar = (r) it.next();
            facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1.L$0 = interfaceC1475w2;
            facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1.L$1 = interfaceC2084j;
            facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1.L$2 = it;
            facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1.label = 1;
            if (interfaceC2084j.emit(rVar, facadeBackedIsolateAiProvider$operationFlow$2$1$emit$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        this.c.invoke(interfaceC1475w2);
        return kotlin.m.f33901a;
    }
}
