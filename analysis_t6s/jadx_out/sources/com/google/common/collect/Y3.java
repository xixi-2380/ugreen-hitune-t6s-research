package com.google.common.collect;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Y3 extends Z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f21786b;
    public Object c;

    public Y3(Object obj, Object obj2, Object obj3) {
        com.google.common.base.y.l(obj, "row");
        this.f21785a = obj;
        com.google.common.base.y.l(obj2, "column");
        this.f21786b = obj2;
        com.google.common.base.y.l(obj3, TmpConstant.PROPERTY_VALUE);
        this.c = obj3;
    }

    @Override // com.google.common.collect.S3
    public final Object getColumnKey() {
        return this.f21786b;
    }

    @Override // com.google.common.collect.S3
    public final Object getRowKey() {
        return this.f21785a;
    }

    @Override // com.google.common.collect.S3
    public final Object getValue() {
        return this.c;
    }
}
