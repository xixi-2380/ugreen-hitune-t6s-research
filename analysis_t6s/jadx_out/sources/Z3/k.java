package Z3;

import C4.AbstractC0166a;
import C4.C0168c;
import C4.u;
import C4.v;
import C4.w;
import N3.z;
import android.util.Log;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends j {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u f6539n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6540o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f6541p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public z f6542q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public G1.d f6543r;

    @Override // Z3.j
    public final void a(long j) {
        this.f6534g = j;
        this.f6541p = j != 0;
        z zVar = this.f6542q;
        this.f6540o = zVar != null ? zVar.f3719e : 0;
    }

    @Override // Z3.j
    public final long b(w wVar) {
        byte b10 = wVar.f646b[0];
        if ((b10 & 1) == 1) {
            return -1L;
        }
        u uVar = this.f6539n;
        AbstractC0166a.j(uVar);
        int i3 = uVar.c;
        z zVar = (z) uVar.f638b;
        int i10 = !((C0168c[]) uVar.f639d)[(b10 >> 1) & (255 >>> (8 - i3))].f591a ? zVar.f3719e : zVar.f3720f;
        long j = this.f6541p ? (this.f6540o + i10) / 4 : 0;
        byte[] bArr = wVar.f646b;
        int length = bArr.length;
        int i11 = wVar.f647d + 4;
        if (length < i11) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i11);
            wVar.y(bArrCopyOf.length, bArrCopyOf);
        } else {
            wVar.z(i11);
        }
        byte[] bArr2 = wVar.f646b;
        int i12 = wVar.f647d;
        bArr2[i12 - 4] = (byte) (j & 255);
        bArr2[i12 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i12 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i12 - 1] = (byte) ((j >>> 24) & 255);
        this.f6541p = true;
        this.f6540o = i10;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:172:0x03ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:174:0x03f1  */
    @Override // Z3.j
    public final boolean c(w wVar, long j, X1.b bVar) throws ParserException {
        u uVar;
        int i3;
        int iH;
        if (this.f6539n != null) {
            ((C1155y) bVar.f5600b).getClass();
            return false;
        }
        z zVar = this.f6542q;
        int i10 = 4;
        if (zVar != null) {
            if (this.f6543r == null) {
                this.f6543r = G2.a.N(wVar, true, true);
            } else {
                int i11 = wVar.f647d;
                byte[] bArr = new byte[i11];
                System.arraycopy(wVar.f646b, 0, bArr, 0, i11);
                int i12 = zVar.f3716a;
                int i13 = 5;
                G2.a.Y(5, wVar, false);
                int iQ = wVar.q() + 1;
                v vVar = new v(wVar.f646b);
                int i14 = 8;
                vVar.q(wVar.c * 8);
                int i15 = 0;
                while (true) {
                    int i16 = 16;
                    if (i15 < iQ) {
                        int i17 = i14;
                        if (vVar.h(24) != 5653314) {
                            int i18 = (vVar.f643d * 8) + vVar.f644e;
                            StringBuilder sb2 = new StringBuilder(66);
                            sb2.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                            sb2.append(i18);
                            throw ParserException.createForMalformedContainer(sb2.toString(), null);
                        }
                        int iH2 = vVar.h(16);
                        int iH3 = vVar.h(24);
                        long[] jArr = new long[iH3];
                        long jFloor = 0;
                        if (vVar.g()) {
                            int iH4 = vVar.h(i13) + 1;
                            int i19 = 0;
                            while (i19 < iH3) {
                                int i20 = 0;
                                for (int i21 = iH3 - i19; i21 > 0; i21 >>>= 1) {
                                    i20++;
                                }
                                int iH5 = vVar.h(i20);
                                int i22 = 0;
                                while (i22 < iH5 && i19 < iH3) {
                                    jArr[i19] = iH4;
                                    i19++;
                                    i22++;
                                    iQ = iQ;
                                }
                                iH4++;
                                iQ = iQ;
                            }
                            i10 = 4;
                        } else {
                            boolean zG = vVar.g();
                            int i23 = 0;
                            while (i23 < iH3) {
                                if (!zG) {
                                    jArr[i23] = vVar.h(i13) + 1;
                                } else if (vVar.g()) {
                                    jArr[i23] = vVar.h(i13) + 1;
                                } else {
                                    jArr[i23] = 0;
                                }
                                i23++;
                                iH3 = iH3;
                                i10 = 4;
                            }
                        }
                        int i24 = iQ;
                        int iH6 = vVar.h(i10);
                        if (iH6 > 2) {
                            StringBuilder sb3 = new StringBuilder(53);
                            sb3.append("lookup type greater than 2 not decodable: ");
                            sb3.append(iH6);
                            throw ParserException.createForMalformedContainer(sb3.toString(), null);
                        }
                        if (iH6 == 1 || iH6 == 2) {
                            vVar.q(32);
                            vVar.q(32);
                            int iH7 = vVar.h(i10) + 1;
                            vVar.q(1);
                            if (iH6 != 1) {
                                jFloor = ((long) iH3) * ((long) iH2);
                            } else if (iH2 != 0) {
                                jFloor = (long) Math.floor(Math.pow(iH3, 1.0d / ((double) iH2)));
                            }
                            vVar.q((int) (((long) iH7) * jFloor));
                        }
                        i15++;
                        i14 = i17;
                        iQ = i24;
                        i10 = 4;
                        i13 = 5;
                    } else {
                        int i25 = i14;
                        int i26 = 6;
                        int iH8 = vVar.h(6) + 1;
                        for (int i27 = 0; i27 < iH8; i27++) {
                            if (vVar.h(16) != 0) {
                                throw ParserException.createForMalformedContainer("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i28 = 1;
                        int iH9 = vVar.h(6) + 1;
                        int i29 = 0;
                        while (true) {
                            int i30 = 3;
                            if (i29 >= iH9) {
                                int i31 = 1;
                                int iH10 = vVar.h(i26) + 1;
                                int i32 = 0;
                                while (i32 < iH10) {
                                    if (vVar.h(16) > 2) {
                                        throw ParserException.createForMalformedContainer("residueType greater than 2 is not decodable", null);
                                    }
                                    vVar.q(24);
                                    vVar.q(24);
                                    vVar.q(24);
                                    int iH11 = vVar.h(i26) + i31;
                                    int i33 = 8;
                                    vVar.q(8);
                                    int[] iArr = new int[iH11];
                                    for (int i34 = 0; i34 < iH11; i34++) {
                                        iArr[i34] = ((vVar.g() ? vVar.h(5) : 0) * 8) + vVar.h(3);
                                    }
                                    int i35 = 0;
                                    while (i35 < iH11) {
                                        int i36 = 0;
                                        while (i36 < i33) {
                                            if ((iArr[i35] & (1 << i36)) != 0) {
                                                vVar.q(i33);
                                            }
                                            i36++;
                                            i33 = 8;
                                        }
                                        i35++;
                                        i33 = 8;
                                    }
                                    i32++;
                                    i26 = 6;
                                    i31 = 1;
                                }
                                int iH12 = vVar.h(i26) + 1;
                                for (int i37 = 0; i37 < iH12; i37++) {
                                    int iH13 = vVar.h(16);
                                    if (iH13 != 0) {
                                        StringBuilder sb4 = new StringBuilder(52);
                                        sb4.append("mapping type other than 0 not supported: ");
                                        sb4.append(iH13);
                                        Log.e("VorbisUtil", sb4.toString());
                                    } else {
                                        if (vVar.g()) {
                                            i3 = 1;
                                            iH = vVar.h(4) + 1;
                                        } else {
                                            i3 = 1;
                                            iH = 1;
                                        }
                                        if (vVar.g()) {
                                            int iH14 = vVar.h(8) + i3;
                                            for (int i38 = 0; i38 < iH14; i38++) {
                                                int i39 = i12 - 1;
                                                int i40 = 0;
                                                for (int i41 = i39; i41 > 0; i41 >>>= 1) {
                                                    i40++;
                                                }
                                                vVar.q(i40);
                                                int i42 = 0;
                                                while (i39 > 0) {
                                                    i42++;
                                                    i39 >>>= 1;
                                                }
                                                vVar.q(i42);
                                            }
                                        }
                                        if (vVar.h(2) != 0) {
                                            throw ParserException.createForMalformedContainer("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (iH > 1) {
                                            for (int i43 = 0; i43 < i12; i43++) {
                                                vVar.q(4);
                                            }
                                        }
                                        for (int i44 = 0; i44 < iH; i44++) {
                                            vVar.q(8);
                                            vVar.q(8);
                                            vVar.q(8);
                                        }
                                    }
                                }
                                int iH15 = vVar.h(6);
                                int i45 = iH15 + 1;
                                C0168c[] c0168cArr = new C0168c[i45];
                                for (int i46 = 0; i46 < i45; i46++) {
                                    boolean zG2 = vVar.g();
                                    vVar.h(16);
                                    vVar.h(16);
                                    vVar.h(8);
                                    c0168cArr[i46] = new C0168c(zG2);
                                }
                                if (!vVar.g()) {
                                    throw ParserException.createForMalformedContainer("framing bit after modes not set as expected", null);
                                }
                                int i47 = 0;
                                while (iH15 > 0) {
                                    i47++;
                                    iH15 >>>= 1;
                                }
                                uVar = new u(zVar, bArr, c0168cArr, i47);
                                break;
                            }
                            int iH16 = vVar.h(i16);
                            if (iH16 == 0) {
                                int i48 = i25;
                                vVar.q(i48);
                                vVar.q(16);
                                vVar.q(16);
                                vVar.q(6);
                                vVar.q(i48);
                                int iH17 = vVar.h(4) + 1;
                                int i49 = 0;
                                while (i49 < iH17) {
                                    vVar.q(i48);
                                    i49++;
                                    i48 = 8;
                                }
                            } else {
                                if (iH16 != i28) {
                                    StringBuilder sb5 = new StringBuilder(52);
                                    sb5.append("floor type greater than 1 not decodable: ");
                                    sb5.append(iH16);
                                    throw ParserException.createForMalformedContainer(sb5.toString(), null);
                                }
                                int iH18 = vVar.h(5);
                                int[] iArr2 = new int[iH18];
                                int i50 = -1;
                                for (int i51 = 0; i51 < iH18; i51++) {
                                    int iH19 = vVar.h(4);
                                    iArr2[i51] = iH19;
                                    if (iH19 > i50) {
                                        i50 = iH19;
                                    }
                                }
                                int i52 = i50 + 1;
                                int[] iArr3 = new int[i52];
                                int i53 = 0;
                                while (i53 < i52) {
                                    iArr3[i53] = vVar.h(i30) + 1;
                                    int iH20 = vVar.h(2);
                                    int i54 = i25;
                                    if (iH20 > 0) {
                                        vVar.q(i54);
                                    }
                                    int i55 = 0;
                                    for (int i56 = 1; i55 < (i56 << iH20); i56 = 1) {
                                        vVar.q(i54);
                                        i55++;
                                        i54 = 8;
                                    }
                                    i53++;
                                    i25 = 8;
                                    i30 = 3;
                                }
                                vVar.q(2);
                                int iH21 = vVar.h(4);
                                int i57 = 0;
                                int i58 = 0;
                                for (int i59 = 0; i59 < iH18; i59++) {
                                    i57 += iArr3[iArr2[i59]];
                                    while (i58 < i57) {
                                        vVar.q(iH21);
                                        i58++;
                                    }
                                }
                            }
                            i29++;
                            i25 = 8;
                            i26 = 6;
                            i16 = 16;
                            i28 = 1;
                        }
                    }
                }
            }
            this.f6539n = uVar;
            if (uVar == null) {
                return true;
            }
            z zVar2 = (z) uVar.f638b;
            ArrayList arrayList = new ArrayList();
            arrayList.add((byte[]) zVar2.f3721g);
            arrayList.add((byte[]) uVar.f640e);
            C1154x c1154x = new C1154x();
            c1154x.k = "audio/vorbis";
            c1154x.f20938f = zVar2.f3718d;
            c1154x.f20939g = zVar2.c;
            c1154x.x = zVar2.f3716a;
            c1154x.f20953y = zVar2.f3717b;
            c1154x.f20943m = arrayList;
            bVar.f5600b = new C1155y(c1154x);
            return true;
        }
        G2.a.Y(1, wVar, false);
        wVar.j();
        int iQ2 = wVar.q();
        int iJ = wVar.j();
        int iH22 = wVar.h();
        if (iH22 <= 0) {
            iH22 = -1;
        }
        int iH23 = wVar.h();
        int i60 = iH23 <= 0 ? -1 : iH23;
        wVar.h();
        int iQ3 = wVar.q();
        int iPow = (int) Math.pow(2.0d, iQ3 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iQ3 & 240) >> 4);
        wVar.q();
        byte[] bArrCopyOf = Arrays.copyOf(wVar.f646b, wVar.f647d);
        z zVar3 = new z();
        zVar3.f3716a = iQ2;
        zVar3.f3717b = iJ;
        zVar3.c = iH22;
        zVar3.f3718d = i60;
        zVar3.f3719e = iPow;
        zVar3.f3720f = iPow2;
        zVar3.f3721g = bArrCopyOf;
        this.f6542q = zVar3;
        uVar = null;
        this.f6539n = uVar;
        if (uVar == null) {
            return true;
        }
        z zVar4 = (z) uVar.f638b;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((byte[]) zVar4.f3721g);
        arrayList2.add((byte[]) uVar.f640e);
        C1154x c1154x2 = new C1154x();
        c1154x2.k = "audio/vorbis";
        c1154x2.f20938f = zVar4.f3718d;
        c1154x2.f20939g = zVar4.c;
        c1154x2.x = zVar4.f3716a;
        c1154x2.f20953y = zVar4.f3717b;
        c1154x2.f20943m = arrayList2;
        bVar.f5600b = new C1155y(c1154x2);
        return true;
    }

    @Override // Z3.j
    public final void d(boolean z10) {
        super.d(z10);
        if (z10) {
            this.f6539n = null;
            this.f6542q = null;
            this.f6543r = null;
        }
        this.f6540o = 0;
        this.f6541p = false;
    }
}
