package com.margelo.nitro.core;

import kotlin.Result;
import kotlin.coroutines.i;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f23707b;

    public /* synthetic */ g(i iVar, int i3) {
        this.f23706a = i3;
        this.f23707b = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f23706a) {
            case 0:
                this.f23707b.resumeWith(Result.m708constructorimpl(obj));
                break;
            default:
                Throwable error = (Throwable) obj;
                kotlin.jvm.internal.h.g(error, "error");
                this.f23707b.resumeWith(Result.m708constructorimpl(kotlin.f.a(error)));
                break;
        }
        return m.f33901a;
    }
}
