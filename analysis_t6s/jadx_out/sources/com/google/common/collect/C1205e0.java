package com.google.common.collect;

import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;

/* JADX INFO: renamed from: com.google.common.collect.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1205e0 implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function f21830b;
    public final /* synthetic */ ToIntFunction c;

    public /* synthetic */ C1205e0(Function function, ToIntFunction toIntFunction, int i3) {
        this.f21829a = i3;
        this.f21830b = function;
        this.c = toIntFunction;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f21829a) {
            case 0:
                Object objApply = this.f21830b.apply(obj2);
                objApply.getClass();
                ((InterfaceC1208e3) obj).add(objApply, this.c.applyAsInt(obj2));
                break;
            default:
                ImmutableSortedMultiset.mapAndAdd(obj2, (InterfaceC1208e3) obj, this.f21830b, this.c);
                break;
        }
    }
}
