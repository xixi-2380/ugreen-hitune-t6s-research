package com.ugreen.aiaudio.platform.android;

import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D1.e f27279b;

    public /* synthetic */ w(D1.e eVar, int i3) {
        this.f27278a = i3;
        this.f27279b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        B resource = (B) obj;
        switch (this.f27278a) {
            case 0:
                kotlin.jvm.internal.h.g(resource, "resource");
                ((Set) this.f27279b.f802d).remove(resource);
                break;
            case 1:
                kotlin.jvm.internal.h.g(resource, "resource");
                ((Set) this.f27279b.f802d).remove(resource);
                break;
            default:
                kotlin.jvm.internal.h.g(resource, "resource");
                ((Set) this.f27279b.f802d).remove(resource);
                break;
        }
        return kotlin.m.f33901a;
    }
}
