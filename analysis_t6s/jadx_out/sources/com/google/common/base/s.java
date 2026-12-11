package com.google.common.base;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class s extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f21526b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, t tVar2) {
        super(tVar2);
        this.f21526b = tVar;
    }

    @Override // com.google.common.base.t
    public final CharSequence b(Object obj) {
        return obj == null ? TmpConstant.GROUP_ROLE_UNKNOWN : this.f21526b.b(obj);
    }
}
