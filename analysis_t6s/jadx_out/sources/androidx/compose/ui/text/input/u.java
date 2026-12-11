package androidx.compose.ui.text.input;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.f f12339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12340b;

    public u(String str, int i3) {
        this.f12339a = new androidx.compose.ui.text.f(6, str, null);
        this.f12340b = i3;
    }

    @Override // androidx.compose.ui.text.input.h
    public final void a(Y3.e eVar) {
        int i3 = eVar.f6070d;
        androidx.compose.ui.text.f fVar = this.f12339a;
        if (i3 != -1) {
            int i10 = eVar.f6071e;
            String str = fVar.f12237a;
            String str2 = fVar.f12237a;
            eVar.g(i3, i10, str);
            if (str2.length() > 0) {
                eVar.h(i3, str2.length() + i3);
            }
        } else {
            int i11 = eVar.f6069b;
            int i12 = eVar.c;
            String str3 = fVar.f12237a;
            String str4 = fVar.f12237a;
            eVar.g(i11, i12, str3);
            if (str4.length() > 0) {
                eVar.h(i11, str4.length() + i11);
            }
        }
        int i13 = eVar.f6069b;
        int i14 = eVar.c;
        int i15 = i13 == i14 ? i14 : -1;
        int i16 = this.f12340b;
        int iP = p000a.a.p(i16 > 0 ? (i15 + i16) - 1 : (i15 + i16) - fVar.f12237a.length(), 0, ((C4.D) eVar.f6072f).e());
        eVar.i(iP, iP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.h.b(this.f12339a.f12237a, uVar.f12339a.f12237a) && this.f12340b == uVar.f12340b;
    }

    public final int hashCode() {
        return (this.f12339a.f12237a.hashCode() * 31) + this.f12340b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetComposingTextCommand(text='");
        sb2.append(this.f12339a.f12237a);
        sb2.append("', newCursorPosition=");
        return D0.c.m(sb2, this.f12340b, ')');
    }
}
