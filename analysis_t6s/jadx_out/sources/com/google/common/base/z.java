package com.google.common.base;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class z extends AbstractC1157a {
    public final CharSequence c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f21528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21529e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ G1.b f21531g;

    public z(G1.b bVar, B5.b bVar2, CharSequence charSequence) {
        this.f21531g = bVar;
        this.f21528d = (g) bVar2.f320b;
        this.f21530f = bVar2.f319a;
        this.c = charSequence;
    }

    @Override // com.google.common.base.AbstractC1157a
    public final Object a() {
        g gVar;
        int i3 = this.f21529e;
        while (true) {
            int i10 = this.f21529e;
            if (i10 == -1) {
                this.f21510a = AbstractIterator$State.DONE;
                return null;
            }
            C1161e c1161e = (C1161e) this.f21531g.f2102b;
            CharSequence charSequence = this.c;
            int iB = c1161e.b(charSequence, i10);
            if (iB == -1) {
                iB = charSequence.length();
                this.f21529e = -1;
            } else {
                this.f21529e = iB + 1;
            }
            int i11 = this.f21529e;
            if (i11 != i3) {
                while (true) {
                    gVar = this.f21528d;
                    if (i3 >= iB || !gVar.c(charSequence.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                while (iB > i3 && gVar.c(charSequence.charAt(iB - 1))) {
                    iB--;
                }
                int i12 = this.f21530f;
                if (i12 == 1) {
                    iB = charSequence.length();
                    this.f21529e = -1;
                    while (iB > i3 && gVar.c(charSequence.charAt(iB - 1))) {
                        iB--;
                    }
                } else {
                    this.f21530f = i12 - 1;
                }
                return charSequence.subSequence(i3, iB).toString();
            }
            int i13 = i11 + 1;
            this.f21529e = i13;
            if (i13 > charSequence.length()) {
                this.f21529e = -1;
            }
        }
    }
}
