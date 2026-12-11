package com.ugreen.common.dbmigr;

import android.os.Build;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "params", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.common.dbmigr.H5MigrationManager$configureWebView$4", f = "H5MigrationManager.kt", l = {}, m = "invokeSuspend")
final class H5MigrationManager$configureWebView$4 extends SuspendLambda implements Function2 {
    int label;

    public H5MigrationManager$configureWebView$4(Continuation<? super H5MigrationManager$configureWebView$4> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new H5MigrationManager$configureWebView$4(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        return E.O(new Pair("device", Build.DEVICE), new Pair("model", Build.MODEL), new Pair("manufacturer", Build.MANUFACTURER), new Pair("androidVersion", Build.VERSION.RELEASE), new Pair("sdkInt", new Integer(Build.VERSION.SDK_INT)));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Map<String, ? extends Object> map, Continuation<Object> continuation) {
        return ((H5MigrationManager$configureWebView$4) create(map, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
