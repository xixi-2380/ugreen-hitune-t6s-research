package io.mimi.sdk.core.internal.processing;

import Sa.c;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f31439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.common.observable.c f31440b;

    public a(b processingRepository) {
        h.g(processingRepository, "processingRepository");
        this.f31439a = processingRepository;
        this.f31440b = processingRepository.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Ta.a aVar, ContinuationImpl continuationImpl) {
        ProcessingControllerImpl$activateSession$1 processingControllerImpl$activateSession$1;
        if (continuationImpl instanceof ProcessingControllerImpl$activateSession$1) {
            processingControllerImpl$activateSession$1 = (ProcessingControllerImpl$activateSession$1) continuationImpl;
            int i3 = processingControllerImpl$activateSession$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                processingControllerImpl$activateSession$1.label = i3 - Integer.MIN_VALUE;
            } else {
                processingControllerImpl$activateSession$1 = new ProcessingControllerImpl$activateSession$1(this, continuationImpl);
            }
        } else {
            processingControllerImpl$activateSession$1 = new ProcessingControllerImpl$activateSession$1(this, continuationImpl);
        }
        Object obj = processingControllerImpl$activateSession$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = processingControllerImpl$activateSession$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return ((Result) obj).getValue();
        }
        f.b(obj);
        processingControllerImpl$activateSession$1.label = 1;
        Object objB = this.f31439a.b(aVar, processingControllerImpl$activateSession$1);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }
}
