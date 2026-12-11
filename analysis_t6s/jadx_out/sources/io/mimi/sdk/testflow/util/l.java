package io.mimi.sdk.testflow.util;

import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.mimi.sdk.testflow.steps.hearingtest.practice.b f32558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x0 f32559b;

    public l(io.mimi.sdk.testflow.steps.hearingtest.practice.b bVar) {
        this.f32558a = bVar;
    }

    public final x0 a(Function1 function1) {
        x0 x0VarA = D.A(this.f32558a, null, null, new Throttler$runThrottled$1(this, function1, null), 3);
        x0 x0Var = this.f32559b;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f32559b = x0VarA;
        return x0VarA;
    }
}
