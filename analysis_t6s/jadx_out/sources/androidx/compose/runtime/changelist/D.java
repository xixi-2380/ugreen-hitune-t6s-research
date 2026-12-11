package androidx.compose.runtime.changelist;

import java.util.Map;
import p130jd.C1922q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10689b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f10690d;

    public D(C1922q c1922q) {
        if (c1922q == null) {
            throw new NullPointerException("treeDigest == null");
        }
        this.f10690d = c1922q;
        org.bouncycastle.crypto.d dVarA = org.bouncycastle.pqc.crypto.xmss.c.a(c1922q);
        String strB = dVarA.b();
        int iC = strB.equals("SHAKE128") ? 32 : strB.equals("SHAKE256") ? 64 : dVarA.c();
        this.f10688a = iC;
        int i3 = 16;
        this.f10689b = 16;
        double d10 = iC * 8;
        int i10 = 0;
        int i11 = 16;
        int i12 = 0;
        while (true) {
            i11 >>= 1;
            if (i11 == 0) {
                break;
            } else {
                i12++;
            }
        }
        int iCeil = (int) Math.ceil(d10 / ((double) i12));
        int i13 = 15 * iCeil;
        int i14 = 0;
        while (true) {
            i13 >>= 1;
            if (i13 == 0) {
                break;
            } else {
                i14++;
            }
        }
        while (true) {
            i3 >>= 1;
            if (i3 == 0) {
                break;
            } else {
                i10++;
            }
        }
        int iFloor = ((int) Math.floor(i14 / i10)) + 1 + iCeil;
        this.c = iFloor;
        String strB2 = dVarA.b();
        if (strB2 == null) {
            Map map = org.bouncycastle.pqc.crypto.xmss.j.f36642b;
            throw new NullPointerException("algorithmName == null");
        }
        if (((org.bouncycastle.pqc.crypto.xmss.j) org.bouncycastle.pqc.crypto.xmss.j.f36642b.get(org.bouncycastle.pqc.crypto.xmss.j.a(iC, iFloor, strB2))) != null) {
            return;
        }
        throw new IllegalArgumentException("cannot find OID for digest algorithm: " + dVarA.b());
    }

    public void a(com.airbnb.lottie.parser.moshi.g gVar) {
        gVar.c = null;
        gVar.f14651a = null;
        gVar.f14652b = null;
        gVar.f14658i = 1;
        int i3 = this.f10688a;
        if (i3 > 0) {
            int i10 = this.c;
            if ((i10 & 1) == 0) {
                this.c = i10 + 1;
                this.f10688a = i3 - 1;
                this.f10689b++;
            }
        }
        gVar.f14651a = (com.airbnb.lottie.parser.moshi.g) this.f10690d;
        this.f10690d = gVar;
        int i11 = this.c;
        int i12 = i11 + 1;
        this.c = i12;
        int i13 = this.f10688a;
        if (i13 > 0 && (i12 & 1) == 0) {
            this.c = i11 + 2;
            this.f10688a = i13 - 1;
            this.f10689b++;
        }
        int i14 = 4;
        while (true) {
            int i15 = i14 - 1;
            if ((this.c & i15) != i15) {
                return;
            }
            int i16 = this.f10689b;
            if (i16 == 0) {
                com.airbnb.lottie.parser.moshi.g gVar2 = (com.airbnb.lottie.parser.moshi.g) this.f10690d;
                com.airbnb.lottie.parser.moshi.g gVar3 = gVar2.f14651a;
                com.airbnb.lottie.parser.moshi.g gVar4 = gVar3.f14651a;
                gVar3.f14651a = gVar4.f14651a;
                this.f10690d = gVar3;
                gVar3.f14652b = gVar4;
                gVar3.c = gVar2;
                gVar3.f14658i = gVar2.f14658i + 1;
                gVar4.f14651a = gVar3;
                gVar2.f14651a = gVar3;
            } else if (i16 == 1) {
                com.airbnb.lottie.parser.moshi.g gVar5 = (com.airbnb.lottie.parser.moshi.g) this.f10690d;
                com.airbnb.lottie.parser.moshi.g gVar6 = gVar5.f14651a;
                this.f10690d = gVar6;
                gVar6.c = gVar5;
                gVar6.f14658i = gVar5.f14658i + 1;
                gVar5.f14651a = gVar6;
                this.f10689b = 0;
            } else if (i16 == 2) {
                this.f10689b = 0;
            }
            i14 *= 2;
        }
    }

    public void b(com.squareup.moshi.v vVar) {
        vVar.c = null;
        vVar.f26021a = null;
        vVar.f26022b = null;
        vVar.f26028i = 1;
        int i3 = this.f10688a;
        if (i3 > 0) {
            int i10 = this.c;
            if ((i10 & 1) == 0) {
                this.c = i10 + 1;
                this.f10688a = i3 - 1;
                this.f10689b++;
            }
        }
        vVar.f26021a = (com.squareup.moshi.v) this.f10690d;
        this.f10690d = vVar;
        int i11 = this.c;
        int i12 = i11 + 1;
        this.c = i12;
        int i13 = this.f10688a;
        if (i13 > 0 && (i12 & 1) == 0) {
            this.c = i11 + 2;
            this.f10688a = i13 - 1;
            this.f10689b++;
        }
        int i14 = 4;
        while (true) {
            int i15 = i14 - 1;
            if ((this.c & i15) != i15) {
                return;
            }
            int i16 = this.f10689b;
            if (i16 == 0) {
                com.squareup.moshi.v vVar2 = (com.squareup.moshi.v) this.f10690d;
                com.squareup.moshi.v vVar3 = vVar2.f26021a;
                com.squareup.moshi.v vVar4 = vVar3.f26021a;
                vVar3.f26021a = vVar4.f26021a;
                this.f10690d = vVar3;
                vVar3.f26022b = vVar4;
                vVar3.c = vVar2;
                vVar3.f26028i = vVar2.f26028i + 1;
                vVar4.f26021a = vVar3;
                vVar2.f26021a = vVar3;
            } else if (i16 == 1) {
                com.squareup.moshi.v vVar5 = (com.squareup.moshi.v) this.f10690d;
                com.squareup.moshi.v vVar6 = vVar5.f26021a;
                this.f10690d = vVar6;
                vVar6.c = vVar5;
                vVar6.f26028i = vVar5.f26028i + 1;
                vVar5.f26021a = vVar6;
                this.f10689b = 0;
            } else if (i16 == 2) {
                this.f10689b = 0;
            }
            i14 *= 2;
        }
    }

    public void c(io.reactivex.rxjava3.disposables.b bVar) {
        Object obj;
        Object obj2;
        Object[] objArr = (Object[]) this.f10690d;
        int i3 = this.f10688a;
        int iHashCode = bVar.hashCode() * (-1640531527);
        int i10 = (iHashCode ^ (iHashCode >>> 16)) & i3;
        Object obj3 = objArr[i10];
        if (obj3 != null) {
            if (obj3.equals(bVar)) {
                return;
            }
            do {
                i10 = (i10 + 1) & i3;
                obj2 = objArr[i10];
                if (obj2 == null) {
                }
            } while (!obj2.equals(bVar));
            return;
        }
        objArr[i10] = bVar;
        int i11 = this.f10689b + 1;
        this.f10689b = i11;
        if (i11 < this.c) {
            return;
        }
        Object[] objArr2 = (Object[]) this.f10690d;
        int length = objArr2.length;
        int i12 = length << 1;
        int i13 = i12 - 1;
        Object[] objArr3 = new Object[i12];
        while (true) {
            int i14 = i11 - 1;
            if (i11 == 0) {
                this.f10688a = i13;
                this.c = (int) (i12 * 0.75f);
                this.f10690d = objArr3;
                return;
            }
            do {
                length--;
                obj = objArr2[length];
            } while (obj == null);
            int iHashCode2 = obj.hashCode() * (-1640531527);
            int i15 = (iHashCode2 ^ (iHashCode2 >>> 16)) & i13;
            if (objArr3[i15] != null) {
                do {
                    i15 = (i15 + 1) & i13;
                } while (objArr3[i15] != null);
            }
            objArr3[i15] = objArr2[length];
            i11 = i14;
        }
    }

    public int d(int i3) {
        return ((E) this.f10690d).c[this.f10689b + i3];
    }

    public Object e(int i3) {
        return ((E) this.f10690d).f10694e[this.c + i3];
    }

    public void f(Object[] objArr, int i3, int i10) {
        int i11;
        Object obj;
        this.f10689b--;
        while (true) {
            int i12 = i3 + 1;
            while (true) {
                i11 = i12 & i10;
                obj = objArr[i11];
                if (obj != null) {
                    int iHashCode = obj.hashCode() * (-1640531527);
                    int i13 = (iHashCode ^ (iHashCode >>> 16)) & i10;
                    if (i3 > i11) {
                        if (i3 >= i13 && i13 > i11) {
                            break;
                        } else {
                            i12 = i11 + 1;
                        }
                    } else if (i3 >= i13 || i13 > i11) {
                        break;
                    } else {
                        i12 = i11 + 1;
                    }
                } else {
                    objArr[i3] = null;
                    return;
                }
            }
            objArr[i3] = obj;
            i3 = i11;
        }
    }
}
