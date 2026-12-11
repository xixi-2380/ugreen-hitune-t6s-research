package Cd;

import Qd.x;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.C1913h;
import p130jd.C1922q;
import p130jd.P;
import p130jd.Y;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends AbstractC1919n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Qd.h f746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f747b;
    public C1922q c;

    /* JADX WARN: Code duplicated, block: B:13:0x005a  */
    /* JADX WARN: Code duplicated, block: B:15:0x0063  */
    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e9  */
    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        byte[] bArr;
        int iG;
        byte[] byteArray;
        byte[] bArr2;
        Y y6;
        byte[] bArr3;
        byte[] bArr4;
        int iG2;
        byte[] byteArray2;
        byte[] bArr5;
        Qd.h hVar = this.f746a;
        C1913h c1913h = new C1913h(3);
        if (!this.c.o(m.f784w0)) {
            if (this.c.o(m.f785x0)) {
                x xVar = hVar.f4339b;
                int iG3 = (xVar.g() + 7) / 8;
                byte[] byteArray3 = xVar.w().toByteArray();
                if (iG3 < byteArray3.length) {
                    bArr = new byte[iG3];
                    System.arraycopy(byteArray3, byteArray3.length - iG3, bArr, 0, iG3);
                } else {
                    if (iG3 > byteArray3.length) {
                        bArr = new byte[iG3];
                        System.arraycopy(byteArray3, 0, bArr, iG3 - byteArray3.length, byteArray3.length);
                    }
                    c1913h.a(new Y(byteArray3));
                    x xVar2 = hVar.c;
                    iG = (xVar2.g() + 7) / 8;
                    byteArray = xVar2.w().toByteArray();
                    if (iG < byteArray.length) {
                        bArr2 = new byte[iG];
                        System.arraycopy(byteArray, byteArray.length - iG, bArr2, 0, iG);
                    } else {
                        if (iG > byteArray.length) {
                            bArr2 = new byte[iG];
                            System.arraycopy(byteArray, 0, bArr2, iG - byteArray.length, byteArray.length);
                        }
                        y6 = new Y(byteArray);
                    }
                    byteArray = bArr2;
                    y6 = new Y(byteArray);
                }
                byteArray3 = bArr;
                c1913h.a(new Y(byteArray3));
                x xVar3 = hVar.c;
                iG = (xVar3.g() + 7) / 8;
                byteArray = xVar3.w().toByteArray();
                if (iG < byteArray.length) {
                    bArr2 = new byte[iG];
                    System.arraycopy(byteArray, byteArray.length - iG, bArr2, 0, iG);
                } else {
                    if (iG > byteArray.length) {
                        bArr2 = new byte[iG];
                        System.arraycopy(byteArray, 0, bArr2, iG - byteArray.length, byteArray.length);
                    }
                    y6 = new Y(byteArray);
                }
                byteArray = bArr2;
                y6 = new Y(byteArray);
            }
            bArr3 = this.f747b;
            if (bArr3 != null) {
                c1913h.a(new P(bArr3, 0));
            }
            b0 b0Var = new b0(c1913h, 0);
            b0Var.f33656d = -1;
            return b0Var;
        }
        x xVar4 = hVar.f4339b;
        int iG4 = (xVar4.g() + 7) / 8;
        byte[] byteArray4 = xVar4.w().toByteArray();
        if (iG4 < byteArray4.length) {
            bArr4 = new byte[iG4];
            System.arraycopy(byteArray4, byteArray4.length - iG4, bArr4, 0, iG4);
        } else {
            if (iG4 > byteArray4.length) {
                bArr4 = new byte[iG4];
                System.arraycopy(byteArray4, 0, bArr4, iG4 - byteArray4.length, byteArray4.length);
            }
            c1913h.a(new Y(byteArray4));
            x xVar5 = hVar.c;
            iG2 = (xVar5.g() + 7) / 8;
            byteArray2 = xVar5.w().toByteArray();
            if (iG2 < byteArray2.length) {
                bArr5 = new byte[iG2];
                System.arraycopy(byteArray2, byteArray2.length - iG2, bArr5, 0, iG2);
            } else {
                if (iG2 > byteArray2.length) {
                    bArr5 = new byte[iG2];
                    System.arraycopy(byteArray2, 0, bArr5, iG2 - byteArray2.length, byteArray2.length);
                }
                y6 = new Y(byteArray2);
            }
            byteArray2 = bArr5;
            y6 = new Y(byteArray2);
        }
        byteArray4 = bArr4;
        c1913h.a(new Y(byteArray4));
        x xVar6 = hVar.c;
        iG2 = (xVar6.g() + 7) / 8;
        byteArray2 = xVar6.w().toByteArray();
        if (iG2 < byteArray2.length) {
            bArr5 = new byte[iG2];
            System.arraycopy(byteArray2, byteArray2.length - iG2, bArr5, 0, iG2);
        } else {
            if (iG2 > byteArray2.length) {
                bArr5 = new byte[iG2];
                System.arraycopy(byteArray2, 0, bArr5, iG2 - byteArray2.length, byteArray2.length);
            }
            y6 = new Y(byteArray2);
        }
        byteArray2 = bArr5;
        y6 = new Y(byteArray2);
        c1913h.a(y6);
        bArr3 = this.f747b;
        if (bArr3 != null) {
            c1913h.a(new P(bArr3, 0));
        }
        b0 b0Var2 = new b0(c1913h, 0);
        b0Var2.f33656d = -1;
        return b0Var2;
    }
}
