package io.mimi.sdk.core.internal.update;

import io.mimi.sdk.common.observable.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SuspendLambda f31553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function2 f31554b;
    public final Function1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31555d;

    /* JADX WARN: Multi-variable type inference failed */
    public a(String str, Function1 function1, Function2 update) {
        AsyncUpdate$1 error = new Function1() { // from class: io.mimi.sdk.core.internal.update.AsyncUpdate$1
            @Override // kotlin.jvm.functions.Function1
            public final Exception invoke(Exception it) {
                h.g(it, "it");
                return it;
            }
        };
        h.g(update, "update");
        h.g(error, "error");
        this.f31553a = (SuspendLambda) function1;
        this.f31554b = update;
        this.c = error;
        this.f31555d = str;
    }

    public final Object a(c cVar, ContinuationImpl continuationImpl) {
        return cVar.d(this.f31555d, new AsyncUpdate$applyTo$2(this, null), continuationImpl);
    }
}
