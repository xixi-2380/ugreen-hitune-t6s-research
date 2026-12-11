package io.mimi.sdk.processing;

import kotlin.collections.t;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o {
    public static final /* synthetic */ y[] c = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(o.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p095h3.c f31688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.processing.internal.suspension.a f31689b;

    public o(p095h3.c cVar) {
        this.f31688a = cVar;
        p031c5.e eVar = Qa.b.f4319b;
        p118ib.a aVar = (p118ib.a) cVar.f30783b;
        this.f31689b = new io.mimi.sdk.processing.internal.suspension.a(t.c0(aVar != null ? aVar.f31139a : null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        ProcessingSession$resume$1 processingSession$resume$1;
        o oVar;
        if (continuationImpl instanceof ProcessingSession$resume$1) {
            processingSession$resume$1 = (ProcessingSession$resume$1) continuationImpl;
            int i3 = processingSession$resume$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                processingSession$resume$1.label = i3 - Integer.MIN_VALUE;
            } else {
                processingSession$resume$1 = new ProcessingSession$resume$1(this, continuationImpl);
            }
        } else {
            processingSession$resume$1 = new ProcessingSession$resume$1(this, continuationImpl);
        }
        Object objB = processingSession$resume$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = processingSession$resume$1.label;
        if (i10 == 0) {
            kotlin.f.b(objB);
            processingSession$resume$1.L$0 = this;
            processingSession$resume$1.label = 1;
            objB = this.f31689b.b(processingSession$resume$1);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
            oVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oVar = (o) processingSession$resume$1.L$0;
            kotlin.f.b(objB);
        }
        oVar.getClass();
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(oVar, c[0]).f4320a, 3, "Resume: result: " + ((p164mb.c) objB), null);
        return objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) {
        ProcessingSession$suspend$1 processingSession$suspend$1;
        o oVar;
        if (continuationImpl instanceof ProcessingSession$suspend$1) {
            processingSession$suspend$1 = (ProcessingSession$suspend$1) continuationImpl;
            int i3 = processingSession$suspend$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                processingSession$suspend$1.label = i3 - Integer.MIN_VALUE;
            } else {
                processingSession$suspend$1 = new ProcessingSession$suspend$1(this, continuationImpl);
            }
        } else {
            processingSession$suspend$1 = new ProcessingSession$suspend$1(this, continuationImpl);
        }
        Object objC = processingSession$suspend$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = processingSession$suspend$1.label;
        if (i10 == 0) {
            kotlin.f.b(objC);
            processingSession$suspend$1.L$0 = this;
            processingSession$suspend$1.label = 1;
            objC = this.f31689b.c(processingSession$suspend$1);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            oVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oVar = (o) processingSession$suspend$1.L$0;
            kotlin.f.b(objC);
        }
        oVar.getClass();
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(oVar, c[0]).f4320a, 3, "Suspend: result: " + ((p164mb.c) objC), null);
        return objC;
    }
}
