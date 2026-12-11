package com.ugreen.care.repo.device.setup;

import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f27505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f27506b;
    public final /* synthetic */ C2122k c;

    public a(Function1 function1, b bVar, C2122k c2122k) {
        this.f27505a = function1;
        this.f27506b = bVar;
        this.c = c2122k;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p008a9.c device = (p008a9.c) obj;
        h.g(device, "device");
        if (((Boolean) this.f27505a.invoke(device)).booleanValue()) {
            this.f27506b.d();
            C2122k c2122k = this.c;
            if (c2122k.w()) {
                c2122k.resumeWith(Result.m708constructorimpl(device));
            }
        }
        return m.f33901a;
    }
}
