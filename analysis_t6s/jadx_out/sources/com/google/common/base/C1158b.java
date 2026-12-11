package com.google.common.base;

/* JADX INFO: renamed from: com.google.common.base.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1158b extends f {
    public static final C1158b c = new C1158b("CharMatcher.ascii()", 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1158b f21512d = new C1158b("CharMatcher.none()", 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21513b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1158b(String str, int i3) {
        super(str);
        this.f21513b = i3;
    }

    @Override // com.google.common.base.g
    public int b(CharSequence charSequence, int i3) {
        switch (this.f21513b) {
            case 1:
                y.m(i3, charSequence.length());
                return -1;
            default:
                return super.b(charSequence, i3);
        }
    }

    @Override // com.google.common.base.g
    public final boolean c(char c10) {
        switch (this.f21513b) {
            case 0:
                return c10 <= 127;
            default:
                return false;
        }
    }
}
