package Z0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p093h0.e[] f6417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6418b;
    public int c;

    public l() {
        this.f6417a = null;
        this.c = 0;
    }

    public p093h0.e[] getPathData() {
        return this.f6417a;
    }

    public String getPathName() {
        return this.f6418b;
    }

    public void setPathData(p093h0.e[] eVarArr) {
        p093h0.e[] eVarArr2 = this.f6417a;
        boolean z10 = false;
        if (eVarArr2 != null && eVarArr != null && eVarArr2.length == eVarArr.length) {
            int i3 = 0;
            while (true) {
                if (i3 >= eVarArr2.length) {
                    z10 = true;
                    break;
                }
                p093h0.e eVar = eVarArr2[i3];
                char c = eVar.f30719a;
                p093h0.e eVar2 = eVarArr[i3];
                if (c != eVar2.f30719a || eVar.f30720b.length != eVar2.f30720b.length) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        if (!z10) {
            this.f6417a = com.bumptech.glide.e.o(eVarArr);
            return;
        }
        p093h0.e[] eVarArr3 = this.f6417a;
        for (int i10 = 0; i10 < eVarArr.length; i10++) {
            eVarArr3[i10].f30719a = eVarArr[i10].f30719a;
            int i11 = 0;
            while (true) {
                float[] fArr = eVarArr[i10].f30720b;
                if (i11 < fArr.length) {
                    eVarArr3[i10].f30720b[i11] = fArr[i11];
                    i11++;
                }
            }
        }
    }

    public l(l lVar) {
        this.f6417a = null;
        this.c = 0;
        this.f6418b = lVar.f6418b;
        this.f6417a = com.bumptech.glide.e.o(lVar.f6417a);
    }
}
