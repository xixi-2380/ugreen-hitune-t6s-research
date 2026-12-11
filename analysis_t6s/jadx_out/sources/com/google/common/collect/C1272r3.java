package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1272r3 extends I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Comparable f21953b;
    public final /* synthetic */ RegularContiguousSet c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1272r3(RegularContiguousSet regularContiguousSet, Comparable comparable) {
        super(comparable);
        this.c = regularContiguousSet;
        this.f21953b = regularContiguousSet.last();
    }

    @Override // com.google.common.collect.I
    public final Object a(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (RegularContiguousSet.equalsOrThrow(comparable, this.f21953b)) {
            return null;
        }
        return this.c.domain.next(comparable);
    }
}
