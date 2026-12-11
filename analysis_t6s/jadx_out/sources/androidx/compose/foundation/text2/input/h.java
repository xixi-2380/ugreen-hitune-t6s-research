package androidx.compose.foundation.text2.input;

import androidx.compose.ui.text.A;
import androidx.compose.ui.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.internal.l f9548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public X1.b f9549b;
    public long c;

    public h(i iVar, X1.b bVar) {
        this.f9548a = new androidx.compose.foundation.text2.input.internal.l(iVar);
        this.f9549b = bVar != null ? new X1.b(bVar) : null;
        this.c = ((j) iVar).f9709b;
    }

    public final g a() {
        X1.b bVar = this.f9549b;
        return bVar != null ? bVar : b.f9541b;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        androidx.compose.foundation.text2.input.internal.l lVar = this.f9548a;
        b(lVar.length(), lVar.length(), 1);
        int length = lVar.length();
        int length2 = lVar.length();
        String strValueOf = String.valueOf(c);
        lVar.a(length, length2, strValueOf, 0, strValueOf.length());
        return this;
    }

    public final void b(int i3, int i10, int i11) {
        int i12;
        X1.b bVar = this.f9549b;
        if (bVar == null) {
            bVar = new X1.b((X1.b) null);
            this.f9549b = bVar;
        }
        bVar.L(i3, i10, i11);
        int iMin = Math.min(i3, i10);
        int iMax = Math.max(i3, i10);
        int iF = A.f(this.c);
        int iE = A.e(this.c);
        if (iE < iMin) {
            return;
        }
        if (iF <= iMin && iMax <= iE) {
            i12 = i11 - (iMax - iMin);
            if (iF == iE) {
            }
            iMin = iE + i12;
            this.c = x.b(iF, iMin);
        }
        if (iF > iMin && iE < iMax) {
            iMin += i11;
            iF = iMin;
        } else if (iF >= iMax) {
            i12 = i11 - (iMax - iMin);
        } else if (iMin < iF) {
            iF = iMin + i11;
            iMin = (i11 - (iMax - iMin)) + iE;
        }
        this.c = x.b(iF, iMin);
        iF += i12;
        iMin = iE + i12;
        this.c = x.b(iF, iMin);
    }

    public final String toString() {
        return this.f9548a.toString();
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence != null) {
            androidx.compose.foundation.text2.input.internal.l lVar = this.f9548a;
            b(lVar.length(), lVar.length(), charSequence.length());
            lVar.a(lVar.length(), lVar.length(), charSequence, 0, charSequence.length());
        }
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i3, int i10) {
        if (charSequence != null) {
            androidx.compose.foundation.text2.input.internal.l lVar = this.f9548a;
            b(lVar.length(), lVar.length(), i10 - i3);
            int length = lVar.length();
            int length2 = lVar.length();
            CharSequence charSequenceSubSequence = charSequence.subSequence(i3, i10);
            lVar.a(length, length2, charSequenceSubSequence, 0, charSequenceSubSequence.length());
        }
        return this;
    }
}
