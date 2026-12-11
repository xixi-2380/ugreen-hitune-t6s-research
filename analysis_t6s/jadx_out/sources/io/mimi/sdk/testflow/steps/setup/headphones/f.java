package io.mimi.sdk.testflow.steps.setup.headphones;

import androidx.p011lifecycle.O;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements O, kotlin.jvm.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Lambda f32411a;

    /* JADX WARN: Multi-variable type inference failed */
    public f(Function1 function1) {
        this.f32411a = (Lambda) function1;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // androidx.p011lifecycle.O
    public final /* synthetic */ void a(Object obj) {
        this.f32411a.invoke(obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof O) || !(obj instanceof kotlin.jvm.internal.e)) {
            return false;
        }
        return this.f32411a.equals(((kotlin.jvm.internal.e) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.e
    public final kotlin.a getFunctionDelegate() {
        return this.f32411a;
    }

    public final int hashCode() {
        return this.f32411a.hashCode();
    }
}
