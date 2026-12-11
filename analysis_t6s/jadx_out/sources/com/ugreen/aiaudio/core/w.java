package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.AiOperationResourceOwner;
import com.ugreen.aiaudio.contract.C1462p;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.G;
import java.util.Set;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f27193a = kotlin.collections.p.U0(new AiOperationResourceOwner[]{AiOperationResourceOwner.OPERATION, AiOperationResourceOwner.SESSION});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f27194b = kotlin.collections.p.U0(new AiOperationResourceOwner[]{AiOperationResourceOwner.RUNTIME, AiOperationResourceOwner.RUNTIME_SHARED_READ_ONLY, AiOperationResourceOwner.VENDOR_GLOBAL});

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(String str, Function1 function1, ContinuationImpl continuationImpl) {
        OperationResourceScopesKt$safeCleanup$1 operationResourceScopesKt$safeCleanup$1;
        if (continuationImpl instanceof OperationResourceScopesKt$safeCleanup$1) {
            operationResourceScopesKt$safeCleanup$1 = (OperationResourceScopesKt$safeCleanup$1) continuationImpl;
            int i3 = operationResourceScopesKt$safeCleanup$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                operationResourceScopesKt$safeCleanup$1.label = i3 - Integer.MIN_VALUE;
            } else {
                operationResourceScopesKt$safeCleanup$1 = new OperationResourceScopesKt$safeCleanup$1(continuationImpl);
            }
        } else {
            operationResourceScopesKt$safeCleanup$1 = new OperationResourceScopesKt$safeCleanup$1(continuationImpl);
        }
        Object objInvoke = operationResourceScopesKt$safeCleanup$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = operationResourceScopesKt$safeCleanup$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objInvoke);
                operationResourceScopesKt$safeCleanup$1.L$0 = str;
                operationResourceScopesKt$safeCleanup$1.label = 1;
                objInvoke = function1.invoke(operationResourceScopesKt$safeCleanup$1);
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) operationResourceScopesKt$safeCleanup$1.L$0;
                kotlin.f.b(objInvoke);
            }
            return (G) objInvoke;
        } catch (Throwable th) {
            return new E(new C1462p(androidx.media3.common.d.h("AI resource ", str, " failed: ", th.getClass().getSimpleName())));
        }
    }
}
