package com.ugreen.aiisolate.bridge;

import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2122k f27479b;

    public /* synthetic */ c(C2122k c2122k, int i3) {
        this.f27478a = i3;
        this.f27479b = c2122k;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f27478a) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                C2122k c2122k = this.f27479b;
                if (c2122k.w()) {
                    c2122k.resumeWith(Result.m708constructorimpl(bool));
                }
                break;
            default:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                C2122k c2122k2 = this.f27479b;
                if (c2122k2.w()) {
                    c2122k2.resumeWith(Result.m708constructorimpl(bool2));
                }
                break;
        }
        return m.f33901a;
    }
}
