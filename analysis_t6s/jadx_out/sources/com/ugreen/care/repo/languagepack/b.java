package com.ugreen.care.repo.languagepack;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f27521b = new b(0);
    public static final b c = new b(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f27522d = new b(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27523a;

    public /* synthetic */ b(int i3) {
        this.f27523a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f27523a) {
            case 0:
                Throwable it = (Throwable) obj;
                h.g(it, "it");
                break;
            case 1:
                Throwable it2 = (Throwable) obj;
                h.g(it2, "it");
                break;
            default:
                Throwable it3 = (Throwable) obj;
                h.g(it3, "it");
                break;
        }
        return m.f33901a;
    }
}
