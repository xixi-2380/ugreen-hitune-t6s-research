package com.ugreen.commonui.utils;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends j {
    public final List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f27754d;

    public i(List list, List list2) {
        super(list, list2);
        this.c = list;
        this.f27754d = list2;
    }

    @Override // com.ugreen.commonui.utils.j
    public final List a() {
        return this.f27754d;
    }

    @Override // com.ugreen.commonui.utils.j
    public final List b() {
        return this.c;
    }
}
