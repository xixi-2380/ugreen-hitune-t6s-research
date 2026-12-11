package com.google.common.base;

/* JADX INFO: renamed from: com.google.common.base.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1161e extends AbstractC1159c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f21516a;

    public C1161e(char c) {
        this.f21516a = c;
    }

    @Override // com.google.common.base.g
    public final boolean c(char c) {
        return c == this.f21516a;
    }

    public final String toString() {
        return "CharMatcher.is('" + g.a(this.f21516a) + "')";
    }
}
