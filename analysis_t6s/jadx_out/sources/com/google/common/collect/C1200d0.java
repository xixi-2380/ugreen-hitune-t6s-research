package com.google.common.collect;

import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: renamed from: com.google.common.collect.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1200d0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function f21821b;

    public /* synthetic */ C1200d0(Function function, int i3) {
        this.f21820a = i3;
        this.f21821b = function;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f21820a) {
            case 0:
                Object objApply = this.f21821b.apply(obj);
                objApply.getClass();
                return objApply;
            case 1:
                return ((Stream) this.f21821b.apply(obj)).peek(new C1220h0());
            case 2:
                Object objApply2 = this.f21821b.apply(obj);
                objApply2.getClass();
                return objApply2;
            default:
                return ((Stream) this.f21821b.apply(obj)).peek(new C1220h0());
        }
    }
}
