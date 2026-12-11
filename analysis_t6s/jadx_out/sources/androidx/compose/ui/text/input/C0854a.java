package androidx.compose.ui.text.input;

/* JADX INFO: renamed from: androidx.compose.ui.text.input.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0854a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.f f12296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12297b;

    public C0854a(androidx.compose.ui.text.f fVar, int i3) {
        this.f12296a = fVar;
        this.f12297b = i3;
    }

    @Override // androidx.compose.ui.text.input.h
    public final void a(Y3.e eVar) {
        int i3 = eVar.f6070d;
        androidx.compose.ui.text.f fVar = this.f12296a;
        if (i3 != -1) {
            eVar.g(i3, eVar.f6071e, fVar.f12237a);
        } else {
            eVar.g(eVar.f6069b, eVar.c, fVar.f12237a);
        }
        int i10 = eVar.f6069b;
        int i11 = eVar.c;
        int i12 = i10 == i11 ? i11 : -1;
        int i13 = this.f12297b;
        int iP = p000a.a.p(i13 > 0 ? (i12 + i13) - 1 : (i12 + i13) - fVar.f12237a.length(), 0, ((C4.D) eVar.f6072f).e());
        eVar.i(iP, iP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0854a)) {
            return false;
        }
        C0854a c0854a = (C0854a) obj;
        return kotlin.jvm.internal.h.b(this.f12296a.f12237a, c0854a.f12296a.f12237a) && this.f12297b == c0854a.f12297b;
    }

    public final int hashCode() {
        return (this.f12296a.f12237a.hashCode() * 31) + this.f12297b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CommitTextCommand(text='");
        sb2.append(this.f12296a.f12237a);
        sb2.append("', newCursorPosition=");
        return D0.c.m(sb2, this.f12297b, ')');
    }

    public C0854a(String str, int i3) {
        this(new androidx.compose.ui.text.f(6, str, null), i3);
    }
}
