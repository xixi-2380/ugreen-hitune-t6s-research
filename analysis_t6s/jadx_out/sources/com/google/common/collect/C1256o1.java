package com.google.common.collect;

import java.util.function.ToIntFunction;

/* JADX INFO: renamed from: com.google.common.collect.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1256o1 implements ToIntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21934a;

    public /* synthetic */ C1256o1(int i3) {
        this.f21934a = i3;
    }

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        switch (this.f21934a) {
            case 0:
                return ImmutableMultiset.lambda$toImmutableMultiset$0(obj);
            default:
                return ImmutableSortedMultiset.lambda$toImmutableSortedMultiset$0(obj);
        }
    }
}
