package com.facebook.react.runtime;

import com.facebook.react.runtime.internal.bolts.Continuation;
import com.facebook.react.runtime.internal.bolts.Task;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ReactHostImpl$sam$com_facebook_react_runtime_internal_bolts_Continuation$0 implements Continuation, kotlin.jvm.internal.e {
    private final /* synthetic */ Function1 function;

    public ReactHostImpl$sam$com_facebook_react_runtime_internal_bolts_Continuation$0(Function1 function) {
        kotlin.jvm.internal.h.g(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Continuation) && (obj instanceof kotlin.jvm.internal.e)) {
            return kotlin.jvm.internal.h.b(getFunctionDelegate(), ((kotlin.jvm.internal.e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.e
    public final kotlin.a getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // com.facebook.react.runtime.internal.bolts.Continuation
    public final /* synthetic */ Object then(Task task) {
        return this.function.invoke(task);
    }
}
