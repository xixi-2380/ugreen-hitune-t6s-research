package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class I2 extends a4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21678b;
    public final /* synthetic */ com.google.common.base.p c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I2(Iterator it, com.google.common.base.p pVar, int i3) {
        super(it);
        this.f21678b = i3;
        this.c = pVar;
    }

    @Override // com.google.common.collect.a4
    public final Object a(Object obj) {
        switch (this.f21678b) {
            case 0:
                return new ImmutableEntry(obj, this.c.apply(obj));
            default:
                return this.c.apply(obj);
        }
    }
}
