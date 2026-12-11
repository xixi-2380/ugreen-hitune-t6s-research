package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class J1 extends AbstractC1204e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final J1 f21684d = new J1(new Object[0]);
    public final Object[] c;

    public J1(Object[] objArr) {
        super(objArr.length, 0);
        this.c = objArr;
    }

    @Override // com.google.common.collect.AbstractC1204e
    public final Object a(int i3) {
        return this.c[i3];
    }
}
