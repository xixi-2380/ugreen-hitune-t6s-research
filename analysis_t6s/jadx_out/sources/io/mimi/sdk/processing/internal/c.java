package io.mimi.sdk.processing.internal;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.D;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f31674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function2 f31675b;
    public final long c;

    public c(a aVar, Function2 apply, long j) {
        h.g(apply, "apply");
        this.f31674a = aVar;
        this.f31675b = apply;
        this.c = j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(c cVar, Object obj, ContinuationImpl continuationImpl) {
        ProcessingParameterApplicatorImpl$runApply$1 processingParameterApplicatorImpl$runApply$1;
        cVar.getClass();
        if (continuationImpl instanceof ProcessingParameterApplicatorImpl$runApply$1) {
            processingParameterApplicatorImpl$runApply$1 = (ProcessingParameterApplicatorImpl$runApply$1) continuationImpl;
            int i3 = processingParameterApplicatorImpl$runApply$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                processingParameterApplicatorImpl$runApply$1.label = i3 - Integer.MIN_VALUE;
            } else {
                processingParameterApplicatorImpl$runApply$1 = new ProcessingParameterApplicatorImpl$runApply$1(cVar, continuationImpl);
            }
        } else {
            processingParameterApplicatorImpl$runApply$1 = new ProcessingParameterApplicatorImpl$runApply$1(cVar, continuationImpl);
        }
        Object objInvoke = processingParameterApplicatorImpl$runApply$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = processingParameterApplicatorImpl$runApply$1.label;
        try {
            if (i10 == 0) {
                f.b(objInvoke);
                Function2 function2 = cVar.f31675b;
                processingParameterApplicatorImpl$runApply$1.L$0 = obj;
                processingParameterApplicatorImpl$runApply$1.label = 1;
                objInvoke = function2.invoke(obj, processingParameterApplicatorImpl$runApply$1);
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = processingParameterApplicatorImpl$runApply$1.L$0;
                f.b(objInvoke);
            }
            return (io.mimi.sdk.processing.c) objInvoke;
        } catch (Exception e10) {
            return new io.mimi.sdk.processing.a("Applicator threw exception: " + e10 + ", while applying value: " + obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Object obj, ContinuationImpl continuationImpl) throws Throwable {
        ProcessingParameterApplicatorImpl$applyValue$1 processingParameterApplicatorImpl$applyValue$1;
        c cVar;
        if (continuationImpl instanceof ProcessingParameterApplicatorImpl$applyValue$1) {
            processingParameterApplicatorImpl$applyValue$1 = (ProcessingParameterApplicatorImpl$applyValue$1) continuationImpl;
            int i3 = processingParameterApplicatorImpl$applyValue$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                processingParameterApplicatorImpl$applyValue$1.label = i3 - Integer.MIN_VALUE;
            } else {
                processingParameterApplicatorImpl$applyValue$1 = new ProcessingParameterApplicatorImpl$applyValue$1(this, continuationImpl);
            }
        } else {
            processingParameterApplicatorImpl$applyValue$1 = new ProcessingParameterApplicatorImpl$applyValue$1(this, continuationImpl);
        }
        Object objO = processingParameterApplicatorImpl$applyValue$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = processingParameterApplicatorImpl$applyValue$1.label;
        if (i10 == 0) {
            f.b(objO);
            try {
                long j = this.c;
                ProcessingParameterApplicatorImpl$applyValue$result$1 processingParameterApplicatorImpl$applyValue$result$1 = new ProcessingParameterApplicatorImpl$applyValue$result$1(this, obj, null);
                processingParameterApplicatorImpl$applyValue$1.L$0 = this;
                processingParameterApplicatorImpl$applyValue$1.L$1 = obj;
                processingParameterApplicatorImpl$applyValue$1.label = 1;
                objO = D.O(D.K(j), processingParameterApplicatorImpl$applyValue$result$1, processingParameterApplicatorImpl$applyValue$1);
                if (objO == coroutineSingletons) {
                    return coroutineSingletons;
                }
                cVar = this;
            } catch (TimeoutCancellationException unused) {
                cVar = this;
                return new io.mimi.sdk.processing.a("Applicator exceeded timeout: (" + ((Object) kotlin.time.a.h(cVar.c)) + "), while applying value: " + obj);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = processingParameterApplicatorImpl$applyValue$1.L$1;
            cVar = (c) processingParameterApplicatorImpl$applyValue$1.L$0;
            try {
                f.b(objO);
            } catch (TimeoutCancellationException unused2) {
                return new io.mimi.sdk.processing.a("Applicator exceeded timeout: (" + ((Object) kotlin.time.a.h(cVar.c)) + "), while applying value: " + obj);
            }
        }
        io.mimi.sdk.processing.c cVar2 = (io.mimi.sdk.processing.c) objO;
        if (h.b(cVar2, io.mimi.sdk.processing.b.f31664a)) {
            a aVar = new a(obj);
            cVar.getClass();
            cVar.f31674a = aVar;
        }
        return cVar2;
    }
}
