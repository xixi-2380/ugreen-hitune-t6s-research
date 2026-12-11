package Z3;

import C4.AbstractC0166a;
import C4.w;
import com.baidu.mapapi.UIMsg;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f6517a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f6518b = new w(new byte[UIMsg.m_AppUI.V_WM_WIFISTATECHANGE], 0);
    public int c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6520e;

    public final int a(int i3) {
        int i10;
        int i11 = 0;
        this.f6519d = 0;
        do {
            int i12 = this.f6519d;
            int i13 = i3 + i12;
            g gVar = this.f6517a;
            if (i13 >= gVar.c) {
                break;
            }
            int[] iArr = gVar.f6525f;
            this.f6519d = i12 + 1;
            i10 = iArr[i13];
            i11 += i10;
        } while (i10 == 255);
        return i11;
    }

    public final boolean b(R3.k kVar) {
        int i3;
        AbstractC0166a.i(kVar != null);
        boolean z10 = this.f6520e;
        w wVar = this.f6518b;
        if (z10) {
            this.f6520e = false;
            wVar.x(0);
        }
        while (!this.f6520e) {
            int i10 = this.c;
            g gVar = this.f6517a;
            if (i10 < 0) {
                if (gVar.b(kVar, -1L) && gVar.a(kVar, true)) {
                    int iA = gVar.f6523d;
                    if ((gVar.f6521a & 1) == 1 && wVar.f647d == 0) {
                        iA += a(0);
                        i3 = this.f6519d;
                    } else {
                        i3 = 0;
                    }
                    try {
                        kVar.m(iA);
                        this.c = i3;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(this.c);
            int i11 = this.c + this.f6519d;
            if (iA2 > 0) {
                wVar.c(wVar.f647d + iA2);
                try {
                    kVar.readFully(wVar.f646b, wVar.f647d, iA2);
                    wVar.z(wVar.f647d + iA2);
                    this.f6520e = gVar.f6525f[i11 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i11 == gVar.c) {
                i11 = -1;
            }
            this.c = i11;
        }
        return true;
    }
}
