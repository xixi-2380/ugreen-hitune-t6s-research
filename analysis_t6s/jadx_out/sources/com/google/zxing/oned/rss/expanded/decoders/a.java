package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends e {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(p208q5.a aVar, int i3) {
        super(aVar);
        this.c = i3;
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.e
    public final int A(int i3) {
        switch (this.c) {
            case 0:
                return i3;
            default:
                return i3 < 10000 ? i3 : i3 - 10000;
        }
    }

    @Override // S1.c
    public final String q() throws NotFoundException {
        if (((p208q5.a) this.f4633a).f37400b != 60) {
            throw NotFoundException.getNotFoundInstance();
        }
        StringBuilder sb2 = new StringBuilder();
        x(sb2, 5);
        B(sb2, 45, 15);
        return sb2.toString();
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.e
    public final void z(StringBuilder sb2, int i3) {
        switch (this.c) {
            case 0:
                sb2.append("(3103)");
                break;
            default:
                if (i3 >= 10000) {
                    sb2.append("(3203)");
                } else {
                    sb2.append("(3202)");
                }
                break;
        }
    }
}
