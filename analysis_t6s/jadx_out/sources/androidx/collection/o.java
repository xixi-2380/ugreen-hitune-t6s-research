package androidx.collection;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f8070a = new int[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8071b;

    public final void a(int i3) {
        int i10 = this.f8071b + 1;
        int[] iArr = this.f8070a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i10, (iArr.length * 3) / 2));
            kotlin.jvm.internal.h.f(iArrCopyOf, "copyOf(this, newSize)");
            this.f8070a = iArrCopyOf;
        }
        int[] iArr2 = this.f8070a;
        int i11 = this.f8071b;
        iArr2[i11] = i3;
        this.f8071b = i11 + 1;
    }

    public final int b(int i3) {
        if (i3 >= 0 && i3 < this.f8071b) {
            return this.f8070a[i3];
        }
        StringBuilder sbP = D0.c.p(i3, "Index ", " must be in 0..");
        sbP.append(this.f8071b - 1);
        throw new IndexOutOfBoundsException(sbP.toString());
    }

    public final int c(int i3) {
        int i10;
        if (i3 < 0 || i3 >= (i10 = this.f8071b)) {
            StringBuilder sbP = D0.c.p(i3, "Index ", " must be in 0..");
            sbP.append(this.f8071b - 1);
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        int[] iArr = this.f8070a;
        int i11 = iArr[i3];
        if (i3 != i10 - 1) {
            kotlin.collections.p.f0(i3, i3 + 1, iArr, iArr, i10);
        }
        this.f8071b--;
        return i11;
    }

    public final void d(int i3, int i10) {
        if (i3 < 0 || i3 >= this.f8071b) {
            StringBuilder sbP = D0.c.p(i3, "set index ", " must be between 0 .. ");
            sbP.append(this.f8071b - 1);
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        int[] iArr = this.f8070a;
        int i11 = iArr[i3];
        iArr[i3] = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            int i3 = oVar.f8071b;
            int i10 = this.f8071b;
            if (i3 == i10) {
                int[] iArr = this.f8070a;
                int[] iArr2 = oVar.f8070a;
                p119ic.i iVarD0 = p000a.a.D0(0, i10);
                int i11 = iVarD0.f31153a;
                int i12 = iVarD0.f31154b;
                if (i11 > i12) {
                    return true;
                }
                while (iArr[i11] == iArr2[i11]) {
                    if (i11 == i12) {
                        return true;
                    }
                    i11++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f8070a;
        int i3 = this.f8071b;
        int iHashCode = 0;
        for (int i10 = 0; i10 < i3; i10++) {
            iHashCode += Integer.hashCode(iArr[i10]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        int[] iArr = this.f8070a;
        int i3 = this.f8071b;
        for (int i10 = 0; i10 < i3; i10++) {
            int i11 = iArr[i10];
            if (i10 == -1) {
                sb2.append((CharSequence) "...");
                String string = sb2.toString();
                kotlin.jvm.internal.h.f(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i10 != 0) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append(i11);
        }
        sb2.append((CharSequence) "]");
        String string2 = sb2.toString();
        kotlin.jvm.internal.h.f(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }
}
