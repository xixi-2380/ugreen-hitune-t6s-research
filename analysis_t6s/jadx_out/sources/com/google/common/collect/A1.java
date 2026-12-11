package com.google.common.collect;

import java.util.Comparator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class A1 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21641b;

    public /* synthetic */ A1(Object obj, int i3) {
        this.f21640a = i3;
        this.f21641b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f21640a) {
            case 0:
                return ImmutableSortedMultiset.lambda$toImmutableSortedMultiset$4((Comparator) this.f21641b, (InterfaceC1208e3) obj);
            case 1:
                return (kotlinx.coroutines.sync.a) ((F7.c) this.f21641b).invoke(obj);
            default:
                return (AtomicLong) ((com.ugreen.common.dbmigr.e) this.f21641b).invoke(obj);
        }
    }
}
