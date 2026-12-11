package Y3;

import C4.G;
import C4.v;
import C4.w;
import N3.AbstractC0236a;
import android.util.Log;
import android.util.Pair;
import com.alibaba.fastjson.asm.Opcodes;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ParserException;
import com.google.common.collect.ImmutableList;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.dfu.DfuException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f6073a;

    static {
        int i3 = G.f575a;
        f6073a = "OpusHead".getBytes(com.google.common.base.h.c);
    }

    public static Pair a(int i3, w wVar) {
        wVar.A(i3 + 12);
        wVar.B(1);
        b(wVar);
        wVar.B(2);
        int iQ = wVar.q();
        if ((iQ & 128) != 0) {
            wVar.B(2);
        }
        if ((iQ & 64) != 0) {
            wVar.B(wVar.v());
        }
        if ((iQ & 32) != 0) {
            wVar.B(2);
        }
        wVar.B(1);
        b(wVar);
        String strB = C4.q.b(wVar.q());
        if ("audio/mpeg".equals(strB) || "audio/vnd.dts".equals(strB) || "audio/vnd.dts.hd".equals(strB)) {
            return Pair.create(strB, null);
        }
        wVar.B(12);
        wVar.B(1);
        int iB = b(wVar);
        byte[] bArr = new byte[iB];
        wVar.e(0, iB, bArr);
        return Pair.create(strB, bArr);
    }

    public static int b(w wVar) {
        int iQ = wVar.q();
        int i3 = iQ & 127;
        while ((iQ & 128) == 128) {
            iQ = wVar.q();
            i3 = (i3 << 7) | (iQ & 127);
        }
        return i3;
    }

    public static Pair c(w wVar, int i3, int i10) throws ParserException {
        r rVar;
        Pair pairCreate;
        int i11;
        int i12;
        int i13 = wVar.c;
        while (i13 - i3 < i10) {
            wVar.A(i13);
            int iF = wVar.f();
            ve.a.p("childAtomSize must be positive", iF > 0);
            if (wVar.f() == 1936289382) {
                int i14 = i13 + 8;
                int i15 = 0;
                int i16 = -1;
                Integer numValueOf = null;
                String strO = null;
                while (i14 - i13 < iF) {
                    wVar.A(i14);
                    int iF2 = wVar.f();
                    int iF3 = wVar.f();
                    if (iF3 == 1718775137) {
                        numValueOf = Integer.valueOf(wVar.f());
                    } else if (iF3 == 1935894637) {
                        wVar.B(4);
                        strO = wVar.o(4, com.google.common.base.h.c);
                    } else if (iF3 == 1935894633) {
                        i16 = i14;
                        i15 = iF2;
                    }
                    i14 += iF2;
                }
                byte[] bArr = null;
                if ("cenc".equals(strO) || "cbc1".equals(strO) || "cens".equals(strO) || "cbcs".equals(strO)) {
                    ve.a.p("frma atom is mandatory", numValueOf != null);
                    ve.a.p("schi atom is mandatory", i16 != -1);
                    int i17 = i16 + 8;
                    while (true) {
                        if (i17 - i16 >= i15) {
                            rVar = null;
                            break;
                        }
                        wVar.A(i17);
                        int iF4 = wVar.f();
                        if (wVar.f() == 1952804451) {
                            int iJ = O3.a.j(wVar.f());
                            wVar.B(1);
                            if (iJ == 0) {
                                wVar.B(1);
                                i12 = 0;
                                i11 = 0;
                            } else {
                                int iQ = wVar.q();
                                i11 = iQ & 15;
                                i12 = (iQ & 240) >> 4;
                            }
                            boolean z10 = wVar.q() == 1;
                            int iQ2 = wVar.q();
                            byte[] bArr2 = new byte[16];
                            wVar.e(0, 16, bArr2);
                            if (z10 && iQ2 == 0) {
                                int iQ3 = wVar.q();
                                byte[] bArr3 = new byte[iQ3];
                                wVar.e(0, iQ3, bArr3);
                                bArr = bArr3;
                            }
                            rVar = new r(z10, strO, iQ2, bArr2, i12, i11, bArr);
                            break;
                        }
                        i17 += iF4;
                    }
                    ve.a.p("tenc atom is mandatory", rVar != null);
                    int i18 = G.f575a;
                    pairCreate = Pair.create(numValueOf, rVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i13 += iF;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0291  */
    /* JADX WARN: Code duplicated, block: B:103:0x029a A[LOOP:12: B:99:0x028f->B:103:0x029a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:104:0x02a0 A[EDGE_INSN: B:104:0x02a0->B:105:0x02a2 BREAK  A[LOOP:12: B:99:0x028f->B:103:0x029a]] */
    /* JADX WARN: Code duplicated, block: B:106:0x02a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:119:0x0314  */
    /* JADX WARN: Code duplicated, block: B:121:0x0322  */
    /* JADX WARN: Code duplicated, block: B:123:0x0331  */
    /* JADX WARN: Code duplicated, block: B:151:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:152:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:155:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:157:0x0401  */
    /* JADX WARN: Code duplicated, block: B:160:0x040b A[LOOP:4: B:158:0x0408->B:160:0x040b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:163:0x0430  */
    /* JADX WARN: Code duplicated, block: B:165:0x0433  */
    /* JADX WARN: Code duplicated, block: B:166:0x0435  */
    /* JADX WARN: Code duplicated, block: B:170:0x0448  */
    /* JADX WARN: Code duplicated, block: B:172:0x0453  */
    /* JADX WARN: Code duplicated, block: B:180:0x048a  */
    /* JADX WARN: Code duplicated, block: B:181:0x048c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0494  */
    /* JADX WARN: Code duplicated, block: B:187:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:188:0x04af  */
    /* JADX WARN: Code duplicated, block: B:191:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:192:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:194:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:195:0x04be  */
    /* JADX WARN: Code duplicated, block: B:197:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:198:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:200:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:201:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:205:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:207:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:210:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:236:0x01fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x0281 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x01f3 A[EDGE_INSN: B:241:0x01f3->B:69:0x01f3 BREAK  A[LOOP:10: B:65:0x01d6->B:68:0x01de], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x02a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x0297 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x01de A[LOOP:10: B:65:0x01d6->B:68:0x01de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x0219 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x021b  */
    /* JADX WARN: Code duplicated, block: B:75:0x021f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x023a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0242  */
    /* JADX WARN: Code duplicated, block: B:84:0x0245  */
    /* JADX WARN: Code duplicated, block: B:87:0x024b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0251  */
    /* JADX WARN: Code duplicated, block: B:92:0x0261 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x0270  */
    /* JADX WARN: Code duplicated, block: B:99:0x028f A[DONT_INVERT, LOOP:12: B:99:0x028f->B:103:0x029a, LOOP_START, PHI: r17
  0x028f: PHI (r17v4 int) = (r17v3 int), (r17v5 int) binds: [B:98:0x028d, B:103:0x029a] A[DONT_GENERATE, DONT_INLINE]] */
    public static t d(q qVar, a aVar, R3.p pVar) throws ParserException {
        d eVar;
        boolean z10;
        int iT;
        int iT2;
        int i3;
        int iT3;
        int iD;
        int i10;
        d dVar;
        long j;
        w wVar;
        long[] jArr;
        long[] jArr2;
        int i11;
        long j2;
        long[] jArr3;
        int[] iArr;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        w wVar2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        long j3;
        long j9;
        int iT4;
        int iF;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int[] iArrCopyOf2;
        int i23;
        int i24;
        String str;
        long[] jArr4;
        long[] jArr5;
        int[] iArr2;
        int iMax;
        long j10;
        long j11;
        int i25;
        boolean zA;
        int i26;
        int iC;
        int i27;
        int iT5;
        int[] iArr3;
        long jU;
        int i28;
        int i29;
        long j12;
        int[] iArr4;
        long[] jArr6;
        long[] jArr7;
        int i30;
        int i31;
        boolean z11;
        int[] iArr5;
        int[] iArr6;
        int i32;
        boolean z12;
        int i33;
        int i34;
        int i35;
        int[] iArr7;
        int[] iArr8;
        boolean z13;
        boolean z14;
        long[] jArr8;
        int[] iArr9;
        int i36;
        int[] iArr10;
        long[] jArr9;
        int i37;
        int i38;
        int i39;
        long j13;
        long j14;
        int i40;
        int i41;
        int[] iArr11;
        int[] iArr12;
        long j15;
        int i42;
        int i43;
        int i44;
        boolean z15;
        long j16;
        int i45;
        boolean z16;
        C1155y c1155y = qVar.f6150f;
        b bVarL = aVar.l(1937011578);
        if (bVarL != null) {
            eVar = new B4.r(bVarL, c1155y);
        } else {
            b bVarL2 = aVar.l(1937013298);
            if (bVarL2 == null) {
                throw ParserException.createForMalformedContainer("Track has no sample table size information", null);
            }
            eVar = new e(bVarL2);
        }
        int iF2 = eVar.f();
        if (iF2 == 0) {
            return new t(qVar, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        b bVarL3 = aVar.l(1937007471);
        if (bVarL3 == null) {
            bVarL3 = aVar.l(1668232756);
            bVarL3.getClass();
            z10 = true;
        } else {
            z10 = false;
        }
        w wVar3 = bVarL3.c;
        b bVarL4 = aVar.l(1937011555);
        bVarL4.getClass();
        w wVar4 = bVarL4.c;
        b bVarL5 = aVar.l(1937011827);
        bVarL5.getClass();
        w wVar5 = bVarL5.c;
        b bVarL6 = aVar.l(1937011571);
        w wVar6 = bVarL6 != null ? bVarL6.c : null;
        b bVarL7 = aVar.l(1668576371);
        w wVar7 = bVarL7 != null ? bVarL7.c : null;
        c cVar = new c(wVar4, wVar3, z10);
        wVar5.A(12);
        int iT6 = wVar5.t() - 1;
        int iT7 = wVar5.t();
        int iT8 = wVar5.t();
        if (wVar7 != null) {
            wVar7.A(12);
            iT = wVar7.t();
        } else {
            iT = 0;
        }
        if (wVar6 != null) {
            wVar6.A(12);
            iT2 = wVar6.t();
            if (iT2 > 0) {
                iT3 = wVar6.t() - 1;
                i3 = 0;
            } else {
                i3 = 0;
                wVar6 = null;
            }
            iD = eVar.d();
            i10 = qVar.f6147b;
            dVar = eVar;
            j = qVar.c;
            wVar = wVar7;
            jArr = qVar.f6153i;
            jArr2 = qVar.f6152h;
            i11 = iT2;
            String str2 = c1155y.f20969l;
            j2 = 0;
            if (iD == -1 && (("audio/raw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/g711-alaw".equals(str2)) && iT6 == 0 && iT == 0 && i11 == 0)) {
                int i46 = cVar.f6060a;
                long[] jArr10 = new long[i46];
                int[] iArr13 = new int[i46];
                while (cVar.a()) {
                    int i47 = cVar.f6061b;
                    long[] jArr11 = jArr10;
                    int[] iArr14 = iArr13;
                    jArr11[i47] = cVar.f6062d;
                    iArr14[i47] = cVar.c;
                    jArr10 = jArr11;
                    iArr13 = iArr14;
                }
                long[] jArr12 = jArr10;
                int[] iArr15 = iArr13;
                long j17 = iT8;
                int i48 = 8192 / iD;
                int i49 = i3;
                int iE = i49;
                while (i49 < i46) {
                    iE += G.e(iArr15[i49], i48);
                    i49++;
                    iD = iD;
                }
                int i50 = iD;
                long[] jArr13 = new long[iE];
                iArrCopyOf2 = new int[iE];
                long[] jArr14 = new long[iE];
                iArr2 = new int[iE];
                int i51 = i3;
                int i52 = i51;
                iMax = i52;
                int i53 = iMax;
                while (i51 < i46) {
                    int i54 = iArr15[i51];
                    long j18 = jArr12[i51];
                    int i55 = i51;
                    int i56 = i54;
                    while (i56 > 0) {
                        int iMin = Math.min(i48, i56);
                        jArr13[i53] = j18;
                        int i57 = i56;
                        int i58 = i50 * iMin;
                        iArrCopyOf2[i53] = i58;
                        iMax = Math.max(iMax, i58);
                        jArr14[i53] = ((long) i52) * j17;
                        iArr2[i53] = 1;
                        j18 += (long) iArrCopyOf2[i53];
                        i52 += iMin;
                        i56 = i57 - iMin;
                        i53++;
                        i46 = i46;
                    }
                    i51 = i55 + 1;
                }
                j10 = ((long) i52) * j17;
                jArr4 = jArr13;
                jArr5 = jArr14;
            } else {
                jArr3 = new long[iF2];
                iArr = new int[iF2];
                jArrCopyOf = new long[iF2];
                iArrCopyOf = new int[iF2];
                wVar2 = wVar6;
                i12 = iT8;
                i13 = i3;
                i14 = i13;
                i15 = i14;
                i16 = i11;
                i17 = iT7;
                j3 = 0;
                j9 = 0;
                iT4 = iT3;
                iF = i15;
                i18 = iT;
                i19 = iT6;
                i20 = iF;
                while (true) {
                    if (i20 >= iF2) {
                        i21 = i19;
                        i22 = i17;
                        iArrCopyOf2 = iArr;
                        i23 = i14;
                        break;
                    }
                    j11 = j9;
                    i25 = i14;
                    zA = true;
                    while (i25 == 0) {
                        zA = cVar.a();
                        if (!zA) {
                            break;
                        }
                        int i59 = i19;
                        long j19 = cVar.f6062d;
                        i25 = cVar.c;
                        j11 = j19;
                        i19 = i59;
                        i17 = i17;
                        iF2 = iF2;
                    }
                    i26 = iF2;
                    i21 = i19;
                    i22 = i17;
                    if (!zA) {
                        Log.w("AtomParsers", "Unexpected end of chunk data");
                        long[] jArrCopyOf2 = Arrays.copyOf(jArr3, i20);
                        iArrCopyOf2 = Arrays.copyOf(iArr, i20);
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i20);
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i20);
                        iF2 = i20;
                        jArr3 = jArrCopyOf2;
                        i23 = i25;
                        break;
                    }
                    if (wVar != null) {
                        iT5 = i15;
                        while (iT5 == 0 && i18 > 0) {
                            iT5 = wVar.t();
                            iF = wVar.f();
                            i18--;
                        }
                        i15 = iT5 - 1;
                    }
                    jArr3[i20] = j11;
                    iC = dVar.c();
                    iArr[i20] = iC;
                    if (iC > i13) {
                        i13 = iC;
                    }
                    jArrCopyOf[i20] = j3 + ((long) iF);
                    if (wVar2 == null) {
                        i27 = 1;
                    } else {
                        i27 = i3;
                    }
                    iArrCopyOf[i20] = i27;
                    if (i20 == iT4) {
                        iArrCopyOf[i20] = 1;
                        i16--;
                        if (i16 > 0) {
                            wVar2.getClass();
                            iT4 = wVar2.t() - 1;
                        }
                    }
                    j3 += (long) i12;
                    i17 = i22 - 1;
                    if (i17 == 0 || i21 <= 0) {
                        i19 = i21;
                    } else {
                        int iT9 = wVar5.t();
                        int iF3 = wVar5.f();
                        i19 = i21 - 1;
                        i17 = iT9;
                        i12 = iF3;
                    }
                    long j20 = j11 + ((long) iArr[i20]);
                    i14 = i25 - 1;
                    i20++;
                    j9 = j20;
                    iF2 = i26;
                }
                long j21 = j3 + ((long) iF);
                if (wVar == null) {
                    i24 = 1;
                    break;
                }
                while (true) {
                    if (i18 <= 0) {
                        i24 = 1;
                        break;
                    }
                    if (wVar.t() != 0) {
                        i24 = i3;
                        break;
                    }
                    wVar.f();
                    i18--;
                }
                if (i16 == 0 || i22 != 0 || i23 != 0 || i21 != 0 || i15 != 0 || i24 == 0) {
                    int i60 = qVar.f6146a;
                    if (i24 == 0) {
                        str = ", ctts invalid";
                    } else {
                        str = "";
                    }
                    StringBuilder sb2 = new StringBuilder(str.length() + 262);
                    sb2.append("Inconsistent stbl box for track ");
                    sb2.append(i60);
                    sb2.append(": remainingSynchronizationSamples ");
                    sb2.append(i16);
                    sb2.append(", remainingSamplesAtTimestampDelta ");
                    sb2.append(i22);
                    sb2.append(", remainingSamplesInChunk ");
                    sb2.append(i23);
                    sb2.append(", remainingTimestampDeltaChanges ");
                    sb2.append(i21);
                    sb2.append(", remainingSamplesAtTimestampOffset ");
                    sb2.append(i15);
                    sb2.append(str);
                    Log.w("AtomParsers", sb2.toString());
                }
                jArr4 = jArr3;
                jArr5 = jArrCopyOf;
                iArr2 = iArrCopyOf;
                iMax = i13;
                j10 = j21;
            }
            iArr3 = iArrCopyOf2;
            jU = G.u(j10, 1000000L, qVar.c);
            if (jArr2 == 0) {
                G.v(jArr5, j);
                return new t(qVar, jArr4, iArr3, iMax, jArr5, iArr2, jU);
            }
            int i61 = iMax;
            i28 = iF2;
            i29 = i61;
            j12 = j10;
            iArr4 = iArr2;
            jArr6 = jArr5;
            if (jArr7.length == 1) {
                i30 = i10;
                if (i30 == 1 || jArr6.length < 2) {
                    jArr7 = jArr2;
                    jArr7 = jArr2;
                } else {
                    jArr.getClass();
                    long j22 = jArr[i3];
                    long[] jArr15 = jArr4;
                    long jU2 = G.u(jArr7[i3], qVar.c, qVar.f6148d) + j22;
                    int length = jArr6.length - 1;
                    int i62 = i3;
                    int iG = G.g(4, i62, length);
                    int iG2 = G.g(jArr6.length - 4, i62, length);
                    long j23 = jArr6[i62];
                    if (j23 > j22 || j22 >= jArr6[iG] || jArr6[iG2] >= jU2 || jU2 > j12) {
                        jArr7 = jArr2;
                        jArr7 = jArr2;
                        jArr7 = jArr2;
                        jArr7 = jArr2;
                        z16 = false;
                    } else {
                        z16 = true;
                    }
                    if (z16) {
                        long jU3 = G.u(j22 - j23, c1155y.f20981z, qVar.c);
                        long jU4 = G.u(j12 - jU2, c1155y.f20981z, qVar.c);
                        if (jU3 != 0 || jU4 != 0) {
                            jArr7 = jArr2;
                            jArr7 = jArr2;
                            if (jU3 <= 2147483647L && jU4 <= 2147483647L) {
                                pVar.f4481a = (int) jU3;
                                pVar.f4482b = (int) jU4;
                                G.v(jArr6, j);
                                return new t(qVar, jArr15, iArr3, i29, jArr6, iArr4, G.u(jArr7[0], 1000000L, qVar.f6148d));
                            }
                        }
                        jArr7 = jArr2;
                        iArr4 = iArr4;
                        iArr3 = iArr3;
                        i29 = i29;
                        jArr4 = jArr15;
                    } else {
                        jArr7 = jArr2;
                        jArr4 = jArr15;
                        iArr3 = iArr3;
                        i29 = i29;
                    }
                }
            } else {
                jArr7 = jArr2;
                i30 = i10;
            }
            i31 = 1;
            if (jArr7.length == 1) {
                if (jArr7[0] == 0) {
                    jArr.getClass();
                    j16 = jArr[0];
                    for (i45 = 0; i45 < jArr6.length; i45++) {
                        jArr6[i45] = G.u(jArr6[i45] - j16, 1000000L, qVar.c);
                    }
                    return new t(qVar, jArr4, iArr3, i29, jArr6, iArr4, G.u(j12 - j16, 1000000L, qVar.c));
                }
                i31 = 1;
            }
            if (i30 == i31) {
                z11 = true;
            } else {
                z11 = false;
            }
            iArr5 = new int[jArr7.length];
            iArr6 = new int[jArr7.length];
            jArr.getClass();
            i32 = 0;
            z12 = false;
            i33 = 0;
            i34 = 0;
            while (i32 < jArr7.length) {
                iArr11 = iArr5;
                iArr12 = iArr6;
                j15 = jArr[i32];
                if (j15 != -1) {
                    i42 = i32;
                    boolean z17 = z12;
                    long jU5 = G.u(jArr7[i32], qVar.c, qVar.f6148d);
                    iArr11[i42] = G.d(jArr6, j15, true);
                    iArr12[i42] = G.b(jArr6, j15 + jU5, z11);
                    while (true) {
                        i43 = iArr11[i42];
                        i44 = iArr12[i42];
                        if (i43 >= i44 || (iArr4[i43] & 1) != 0) {
                            break;
                        }
                        iArr11[i42] = i43 + 1;
                    }
                    int i63 = (i44 - i43) + i33;
                    if (i34 != i43) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z12 = z17 | z15;
                    i34 = i44;
                    i33 = i63;
                } else {
                    i42 = i32;
                }
                i32 = i42 + 1;
                iArr5 = iArr11;
                iArr6 = iArr12;
                i29 = i29;
            }
            i35 = i29;
            iArr7 = iArr5;
            iArr8 = iArr6;
            boolean z18 = z12;
            if (i33 != i28) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = z18 | z13;
            if (z14) {
                jArr8 = new long[i33];
            } else {
                jArr8 = jArr4;
            }
            if (z14) {
                iArr9 = new int[i33];
            } else {
                iArr9 = iArr3;
            }
            if (z14) {
                i36 = 0;
            } else {
                i36 = i35;
            }
            if (z14) {
                iArr10 = new int[i33];
            } else {
                iArr10 = iArr4;
            }
            jArr9 = new long[i33];
            i37 = i36;
            i38 = 0;
            i39 = 0;
            j13 = 0;
            while (i38 < jArr7.length) {
                j14 = jArr[i38];
                i40 = iArr7[i38];
                long[] jArr16 = jArr7;
                i41 = iArr8[i38];
                int i64 = i37;
                if (z14) {
                    int i65 = i41 - i40;
                    System.arraycopy(jArr4, i40, jArr8, i39, i65);
                    System.arraycopy(iArr3, i40, iArr9, i39, i65);
                    System.arraycopy(iArr4, i40, iArr10, i39, i65);
                }
                i37 = i64;
                while (i40 < i41) {
                    long[] jArr17 = jArr4;
                    int[] iArr16 = iArr3;
                    long jU6 = G.u(j13, 1000000L, qVar.f6148d);
                    long j24 = jArr6[i40] - j14;
                    long[] jArr18 = jArr6;
                    int[] iArr17 = iArr4;
                    long j25 = j2;
                    jArr9[i39] = jU6 + G.u(Math.max(j25, j24), 1000000L, qVar.c);
                    if (!z14 && iArr9[i39] > i37) {
                        i37 = iArr16[i40];
                    }
                    i39++;
                    i40++;
                    j2 = j25;
                    jArr4 = jArr17;
                    iArr3 = iArr16;
                    iArr4 = iArr17;
                    jArr6 = jArr18;
                }
                j13 += jArr16[i38];
                i38++;
                jArr4 = jArr4;
                iArr3 = iArr3;
                iArr4 = iArr4;
                jArr6 = jArr6;
                jArr7 = jArr16;
            }
            return new t(qVar, jArr8, iArr9, i37, jArr9, iArr10, G.u(j13, 1000000L, qVar.f6148d));
        }
        iT2 = 0;
        i3 = 0;
        iT3 = -1;
        iD = eVar.d();
        i10 = qVar.f6147b;
        dVar = eVar;
        j = qVar.c;
        wVar = wVar7;
        jArr = qVar.f6153i;
        jArr2 = qVar.f6152h;
        i11 = iT2;
        String str3 = c1155y.f20969l;
        j2 = 0;
        if (iD == -1) {
            jArr3 = new long[iF2];
            iArr = new int[iF2];
            jArrCopyOf = new long[iF2];
            iArrCopyOf = new int[iF2];
            wVar2 = wVar6;
            i12 = iT8;
            i13 = i3;
            i14 = i13;
            i15 = i14;
            i16 = i11;
            i17 = iT7;
            j3 = 0;
            j9 = 0;
            iT4 = iT3;
            iF = i15;
            i18 = iT;
            i19 = iT6;
            i20 = iF;
            while (true) {
                if (i20 >= iF2) {
                    i21 = i19;
                    i22 = i17;
                    iArrCopyOf2 = iArr;
                    i23 = i14;
                    break;
                }
                j11 = j9;
                i25 = i14;
                zA = true;
                while (i25 == 0) {
                    zA = cVar.a();
                    if (!zA) {
                        break;
                        break;
                    }
                    int i510 = i19;
                    long j110 = cVar.f6062d;
                    i25 = cVar.c;
                    j11 = j110;
                    i19 = i510;
                    i17 = i17;
                    iF2 = iF2;
                }
                i26 = iF2;
                i21 = i19;
                i22 = i17;
                if (!zA) {
                    Log.w("AtomParsers", "Unexpected end of chunk data");
                    long[] jArrCopyOf3 = Arrays.copyOf(jArr3, i20);
                    iArrCopyOf2 = Arrays.copyOf(iArr, i20);
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i20);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i20);
                    iF2 = i20;
                    jArr3 = jArrCopyOf3;
                    i23 = i25;
                    break;
                }
                if (wVar != null) {
                    iT5 = i15;
                    while (iT5 == 0) {
                        iT5 = wVar.t();
                        iF = wVar.f();
                        i18--;
                    }
                    i15 = iT5 - 1;
                }
                jArr3[i20] = j11;
                iC = dVar.c();
                iArr[i20] = iC;
                if (iC > i13) {
                    i13 = iC;
                }
                jArrCopyOf[i20] = j3 + ((long) iF);
                if (wVar2 == null) {
                    i27 = 1;
                } else {
                    i27 = i3;
                }
                iArrCopyOf[i20] = i27;
                if (i20 == iT4) {
                    iArrCopyOf[i20] = 1;
                    i16--;
                    if (i16 > 0) {
                        wVar2.getClass();
                        iT4 = wVar2.t() - 1;
                    }
                }
                j3 += (long) i12;
                i17 = i22 - 1;
                if (i17 == 0) {
                    i19 = i21;
                } else {
                    i19 = i21;
                }
                long j26 = j11 + ((long) iArr[i20]);
                i14 = i25 - 1;
                i20++;
                j9 = j26;
                iF2 = i26;
            }
            long j27 = j3 + ((long) iF);
            if (wVar == null) {
                i24 = 1;
                break;
            }
            while (true) {
                if (i18 <= 0) {
                    i24 = 1;
                    break;
                }
                if (wVar.t() != 0) {
                    i24 = i3;
                    break;
                }
                wVar.f();
                i18--;
            }
            if (i16 == 0) {
                int i66 = qVar.f6146a;
                if (i24 == 0) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                StringBuilder sb3 = new StringBuilder(str.length() + 262);
                sb3.append("Inconsistent stbl box for track ");
                sb3.append(i66);
                sb3.append(": remainingSynchronizationSamples ");
                sb3.append(i16);
                sb3.append(", remainingSamplesAtTimestampDelta ");
                sb3.append(i22);
                sb3.append(", remainingSamplesInChunk ");
                sb3.append(i23);
                sb3.append(", remainingTimestampDeltaChanges ");
                sb3.append(i21);
                sb3.append(", remainingSamplesAtTimestampOffset ");
                sb3.append(i15);
                sb3.append(str);
                Log.w("AtomParsers", sb3.toString());
            } else {
                int i67 = qVar.f6146a;
                if (i24 == 0) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                StringBuilder sb4 = new StringBuilder(str.length() + 262);
                sb4.append("Inconsistent stbl box for track ");
                sb4.append(i67);
                sb4.append(": remainingSynchronizationSamples ");
                sb4.append(i16);
                sb4.append(", remainingSamplesAtTimestampDelta ");
                sb4.append(i22);
                sb4.append(", remainingSamplesInChunk ");
                sb4.append(i23);
                sb4.append(", remainingTimestampDeltaChanges ");
                sb4.append(i21);
                sb4.append(", remainingSamplesAtTimestampOffset ");
                sb4.append(i15);
                sb4.append(str);
                Log.w("AtomParsers", sb4.toString());
            }
            jArr4 = jArr3;
            jArr5 = jArrCopyOf;
            iArr2 = iArrCopyOf;
            iMax = i13;
            j10 = j27;
        } else {
            jArr3 = new long[iF2];
            iArr = new int[iF2];
            jArrCopyOf = new long[iF2];
            iArrCopyOf = new int[iF2];
            wVar2 = wVar6;
            i12 = iT8;
            i13 = i3;
            i14 = i13;
            i15 = i14;
            i16 = i11;
            i17 = iT7;
            j3 = 0;
            j9 = 0;
            iT4 = iT3;
            iF = i15;
            i18 = iT;
            i19 = iT6;
            i20 = iF;
            while (true) {
                if (i20 >= iF2) {
                    i21 = i19;
                    i22 = i17;
                    iArrCopyOf2 = iArr;
                    i23 = i14;
                    break;
                }
                j11 = j9;
                i25 = i14;
                zA = true;
                while (i25 == 0) {
                    zA = cVar.a();
                    if (!zA) {
                        break;
                        break;
                    }
                    int i511 = i19;
                    long j111 = cVar.f6062d;
                    i25 = cVar.c;
                    j11 = j111;
                    i19 = i511;
                    i17 = i17;
                    iF2 = iF2;
                }
                i26 = iF2;
                i21 = i19;
                i22 = i17;
                if (!zA) {
                    Log.w("AtomParsers", "Unexpected end of chunk data");
                    long[] jArrCopyOf4 = Arrays.copyOf(jArr3, i20);
                    iArrCopyOf2 = Arrays.copyOf(iArr, i20);
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i20);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i20);
                    iF2 = i20;
                    jArr3 = jArrCopyOf4;
                    i23 = i25;
                    break;
                }
                if (wVar != null) {
                    iT5 = i15;
                    while (iT5 == 0) {
                        iT5 = wVar.t();
                        iF = wVar.f();
                        i18--;
                    }
                    i15 = iT5 - 1;
                }
                jArr3[i20] = j11;
                iC = dVar.c();
                iArr[i20] = iC;
                if (iC > i13) {
                    i13 = iC;
                }
                jArrCopyOf[i20] = j3 + ((long) iF);
                if (wVar2 == null) {
                    i27 = 1;
                } else {
                    i27 = i3;
                }
                iArrCopyOf[i20] = i27;
                if (i20 == iT4) {
                    iArrCopyOf[i20] = 1;
                    i16--;
                    if (i16 > 0) {
                        wVar2.getClass();
                        iT4 = wVar2.t() - 1;
                    }
                }
                j3 += (long) i12;
                i17 = i22 - 1;
                if (i17 == 0) {
                    i19 = i21;
                } else {
                    i19 = i21;
                }
                long j28 = j11 + ((long) iArr[i20]);
                i14 = i25 - 1;
                i20++;
                j9 = j28;
                iF2 = i26;
            }
            long j29 = j3 + ((long) iF);
            if (wVar == null) {
                i24 = 1;
                break;
            }
            while (true) {
                if (i18 <= 0) {
                    i24 = 1;
                    break;
                }
                if (wVar.t() != 0) {
                    i24 = i3;
                    break;
                }
                wVar.f();
                i18--;
            }
            if (i16 == 0) {
                int i68 = qVar.f6146a;
                if (i24 == 0) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                StringBuilder sb5 = new StringBuilder(str.length() + 262);
                sb5.append("Inconsistent stbl box for track ");
                sb5.append(i68);
                sb5.append(": remainingSynchronizationSamples ");
                sb5.append(i16);
                sb5.append(", remainingSamplesAtTimestampDelta ");
                sb5.append(i22);
                sb5.append(", remainingSamplesInChunk ");
                sb5.append(i23);
                sb5.append(", remainingTimestampDeltaChanges ");
                sb5.append(i21);
                sb5.append(", remainingSamplesAtTimestampOffset ");
                sb5.append(i15);
                sb5.append(str);
                Log.w("AtomParsers", sb5.toString());
            } else {
                int i69 = qVar.f6146a;
                if (i24 == 0) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                StringBuilder sb6 = new StringBuilder(str.length() + 262);
                sb6.append("Inconsistent stbl box for track ");
                sb6.append(i69);
                sb6.append(": remainingSynchronizationSamples ");
                sb6.append(i16);
                sb6.append(", remainingSamplesAtTimestampDelta ");
                sb6.append(i22);
                sb6.append(", remainingSamplesInChunk ");
                sb6.append(i23);
                sb6.append(", remainingTimestampDeltaChanges ");
                sb6.append(i21);
                sb6.append(", remainingSamplesAtTimestampOffset ");
                sb6.append(i15);
                sb6.append(str);
                Log.w("AtomParsers", sb6.toString());
            }
            jArr4 = jArr3;
            jArr5 = jArrCopyOf;
            iArr2 = iArrCopyOf;
            iMax = i13;
            j10 = j29;
        }
        iArr3 = iArrCopyOf2;
        jU = G.u(j10, 1000000L, qVar.c);
        if (jArr2 == 0) {
            G.v(jArr5, j);
            return new t(qVar, jArr4, iArr3, iMax, jArr5, iArr2, jU);
        }
        int i610 = iMax;
        i28 = iF2;
        i29 = i610;
        j12 = j10;
        iArr4 = iArr2;
        jArr6 = jArr5;
        if (jArr7.length == 1) {
            i30 = i10;
            if (i30 == 1) {
                jArr7 = jArr2;
                jArr7 = jArr2;
            } else {
                jArr7 = jArr2;
                jArr7 = jArr2;
            }
        } else {
            jArr7 = jArr2;
            i30 = i10;
        }
        i31 = 1;
        if (jArr7.length == 1) {
            if (jArr7[0] == 0) {
                jArr.getClass();
                j16 = jArr[0];
                while (i45 < jArr6.length) {
                    jArr6[i45] = G.u(jArr6[i45] - j16, 1000000L, qVar.c);
                }
                return new t(qVar, jArr4, iArr3, i29, jArr6, iArr4, G.u(j12 - j16, 1000000L, qVar.c));
            }
            i31 = 1;
        }
        if (i30 == i31) {
            z11 = true;
        } else {
            z11 = false;
        }
        iArr5 = new int[jArr7.length];
        iArr6 = new int[jArr7.length];
        jArr.getClass();
        i32 = 0;
        z12 = false;
        i33 = 0;
        i34 = 0;
        while (i32 < jArr7.length) {
            iArr11 = iArr5;
            iArr12 = iArr6;
            j15 = jArr[i32];
            if (j15 != -1) {
                i42 = i32;
                boolean z19 = z12;
                long jU7 = G.u(jArr7[i32], qVar.c, qVar.f6148d);
                iArr11[i42] = G.d(jArr6, j15, true);
                iArr12[i42] = G.b(jArr6, j15 + jU7, z11);
                while (true) {
                    i43 = iArr11[i42];
                    i44 = iArr12[i42];
                    if (i43 >= i44) {
                        break;
                    }
                    break;
                    break;
                    iArr11[i42] = i43 + 1;
                }
                int i611 = (i44 - i43) + i33;
                if (i34 != i43) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z12 = z19 | z15;
                i34 = i44;
                i33 = i611;
            } else {
                i42 = i32;
            }
            i32 = i42 + 1;
            iArr5 = iArr11;
            iArr6 = iArr12;
            i29 = i29;
        }
        i35 = i29;
        iArr7 = iArr5;
        iArr8 = iArr6;
        boolean z110 = z12;
        if (i33 != i28) {
            z13 = true;
        } else {
            z13 = false;
        }
        z14 = z110 | z13;
        if (z14) {
            jArr8 = new long[i33];
        } else {
            jArr8 = jArr4;
        }
        if (z14) {
            iArr9 = new int[i33];
        } else {
            iArr9 = iArr3;
        }
        if (z14) {
            i36 = 0;
        } else {
            i36 = i35;
        }
        if (z14) {
            iArr10 = new int[i33];
        } else {
            iArr10 = iArr4;
        }
        jArr9 = new long[i33];
        i37 = i36;
        i38 = 0;
        i39 = 0;
        j13 = 0;
        while (i38 < jArr7.length) {
            j14 = jArr[i38];
            i40 = iArr7[i38];
            long[] jArr19 = jArr7;
            i41 = iArr8[i38];
            int i612 = i37;
            if (z14) {
                int i613 = i41 - i40;
                System.arraycopy(jArr4, i40, jArr8, i39, i613);
                System.arraycopy(iArr3, i40, iArr9, i39, i613);
                System.arraycopy(iArr4, i40, iArr10, i39, i613);
            }
            i37 = i612;
            while (i40 < i41) {
                long[] jArr110 = jArr4;
                int[] iArr18 = iArr3;
                long jU8 = G.u(j13, 1000000L, qVar.f6148d);
                long j210 = jArr6[i40] - j14;
                long[] jArr111 = jArr6;
                int[] iArr19 = iArr4;
                long j211 = j2;
                jArr9[i39] = jU8 + G.u(Math.max(j211, j210), 1000000L, qVar.c);
                if (!z14) {
                }
                i39++;
                i40++;
                j2 = j211;
                jArr4 = jArr110;
                iArr3 = iArr18;
                iArr4 = iArr19;
                jArr6 = jArr111;
            }
            j13 += jArr19[i38];
            i38++;
            jArr4 = jArr4;
            iArr3 = iArr3;
            iArr4 = iArr4;
            jArr6 = jArr6;
            jArr7 = jArr19;
        }
        return new t(qVar, jArr8, iArr9, i37, jArr9, iArr10, G.u(j13, 1000000L, qVar.f6148d));
    }

    /* JADX WARN: Code duplicated, block: B:131:0x026d  */
    /* JADX WARN: Code duplicated, block: B:322:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:324:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:325:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:328:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:330:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:332:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:338:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:340:0x0621  */
    /* JADX WARN: Code duplicated, block: B:343:0x0647 A[PHI: r26 r42 r43 r52
  0x0647: PHI (r26v13 com.google.android.exoplayer2.y) = (r26v8 com.google.android.exoplayer2.y), (r26v14 com.google.android.exoplayer2.y) binds: [B:380:0x077b, B:342:0x0643] A[DONT_GENERATE, DONT_INLINE]
  0x0647: PHI (r42v7 java.util.List) = (r42v6 java.util.List), (r42v8 java.util.List) binds: [B:380:0x077b, B:342:0x0643] A[DONT_GENERATE, DONT_INLINE]
  0x0647: PHI (r43v9 java.lang.String) = (r43v5 java.lang.String), (r43v10 java.lang.String) binds: [B:380:0x077b, B:342:0x0643] A[DONT_GENERATE, DONT_INLINE]
  0x0647: PHI (r52v10 int) = (r52v8 int), (r52v11 int) binds: [B:380:0x077b, B:342:0x0643] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:344:0x064b  */
    /* JADX WARN: Code duplicated, block: B:346:0x0654  */
    /* JADX WARN: Code duplicated, block: B:348:0x067d  */
    /* JADX WARN: Code duplicated, block: B:360:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:363:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:365:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:367:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:368:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:370:0x0704  */
    /* JADX WARN: Code duplicated, block: B:372:0x0709  */
    /* JADX WARN: Code duplicated, block: B:373:0x0727  */
    /* JADX WARN: Code duplicated, block: B:375:0x072c  */
    /* JADX WARN: Code duplicated, block: B:376:0x0745  */
    /* JADX WARN: Code duplicated, block: B:378:0x074a  */
    /* JADX WARN: Code duplicated, block: B:379:0x0777  */
    /* JADX WARN: Code duplicated, block: B:381:0x077d  */
    /* JADX WARN: Code duplicated, block: B:384:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:386:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:388:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:391:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:393:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:394:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:398:0x0800 A[LOOP:4: B:389:0x07e3->B:398:0x0800, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:401:0x080a  */
    /* JADX WARN: Code duplicated, block: B:403:0x0818  */
    /* JADX WARN: Code duplicated, block: B:405:0x0820  */
    /* JADX WARN: Code duplicated, block: B:406:0x0834  */
    /* JADX WARN: Code duplicated, block: B:409:0x083d  */
    /* JADX WARN: Code duplicated, block: B:410:0x083f  */
    /* JADX WARN: Code duplicated, block: B:420:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:422:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:424:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:425:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:427:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:429:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:432:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:433:0x08e7  */
    /* JADX WARN: Code duplicated, block: B:435:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:436:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:440:0x0902  */
    /* JADX WARN: Code duplicated, block: B:442:0x0911  */
    /* JADX WARN: Code duplicated, block: B:446:0x091e  */
    /* JADX WARN: Code duplicated, block: B:447:0x0920  */
    /* JADX WARN: Code duplicated, block: B:450:0x092f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:451:0x0931  */
    /* JADX WARN: Code duplicated, block: B:453:0x0934  */
    /* JADX WARN: Code duplicated, block: B:456:0x0948  */
    /* JADX WARN: Code duplicated, block: B:460:0x095d  */
    /* JADX WARN: Code duplicated, block: B:462:0x0962 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:463:0x0964  */
    /* JADX WARN: Code duplicated, block: B:465:0x0967  */
    /* JADX WARN: Code duplicated, block: B:467:0x0983  */
    /* JADX WARN: Code duplicated, block: B:469:0x0988  */
    /* JADX WARN: Code duplicated, block: B:471:0x098d  */
    /* JADX WARN: Code duplicated, block: B:582:0x0b22  */
    /* JADX WARN: Code duplicated, block: B:586:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:587:0x0b3e  */
    /* JADX WARN: Code duplicated, block: B:591:0x0b9c  */
    /* JADX WARN: Code duplicated, block: B:593:0x0ba7  */
    /* JADX WARN: Code duplicated, block: B:595:0x0bb0  */
    /* JADX WARN: Code duplicated, block: B:596:0x0bb2  */
    /* JADX WARN: Code duplicated, block: B:598:0x0bcc  */
    /* JADX WARN: Code duplicated, block: B:600:0x0bcf  */
    /* JADX WARN: Code duplicated, block: B:601:0x0bd4  */
    /* JADX WARN: Code duplicated, block: B:604:0x0bdc  */
    /* JADX WARN: Code duplicated, block: B:605:0x0be1  */
    /* JADX WARN: Code duplicated, block: B:608:0x0c05 A[LOOP:7: B:597:0x0bca->B:608:0x0c05, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:613:0x0c19  */
    /* JADX WARN: Code duplicated, block: B:614:0x0c26  */
    /* JADX WARN: Code duplicated, block: B:617:0x0c2e  */
    /* JADX WARN: Code duplicated, block: B:618:0x0c32  */
    /* JADX WARN: Code duplicated, block: B:628:0x0c0b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x0806 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x07df A[EDGE_INSN: B:643:0x07df->B:387:0x07df BREAK  A[LOOP:4: B:389:0x07e3->B:398:0x0800], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x0b35 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0130  */
    /* JADX WARN: Code duplicated, block: B:74:0x0135  */
    /* JADX WARN: Code duplicated, block: B:75:0x0138  */
    /* JADX WARN: Code duplicated, block: B:78:0x014b  */
    /* JADX WARN: Code duplicated, block: B:79:0x014e  */
    /* JADX WARN: Code duplicated, block: B:83:0x015f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0193  */
    /* JADX WARN: Code duplicated, block: B:87:0x0196  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:94:0x0202  */
    /* JADX WARN: Code duplicated, block: B:96:0x020c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0210  */
    public static ArrayList e(a aVar, R3.p pVar, long j, Q3.d dVar, boolean z10, boolean z11, com.google.common.base.p pVar2) {
        int i3;
        long jR;
        int i10;
        int i11;
        long j2;
        w wVar;
        int i12;
        long jR2;
        int iJ;
        int i13;
        int i14;
        Pair pairCreate;
        w wVar2;
        String str;
        int iF;
        r[] rVarArr;
        long j3;
        int i15;
        C1155y c1155y;
        int i16;
        int i17;
        ArrayList arrayList;
        ArrayList arrayList2;
        Pair pair;
        int i18;
        a aVar2;
        int i19;
        r[] rVarArr2;
        int i20;
        long[] jArr;
        long[] jArr2;
        q qVar;
        a aVarK;
        b bVarL;
        w wVar3;
        int iJ2;
        int iT;
        long[] jArr3;
        long[] jArr4;
        int i21;
        Pair pairCreate2;
        long jR3;
        long jF;
        byte[] bArr;
        int i22;
        int i23;
        int i24;
        int iF2;
        boolean z12;
        String str2;
        int iF3;
        int i25;
        int i26;
        int i27;
        int iV;
        int iV2;
        int i28;
        int i29;
        int i30;
        Q3.d dVarA;
        String str3;
        float fT;
        int i31;
        boolean z13;
        byte[] bArrCopyOfRange;
        D4.b bVar;
        String str4;
        int i32;
        List listOf;
        D4.b bVar2;
        int i33;
        int i34;
        int iF4;
        boolean z14;
        int iF5;
        G1.b bVarK;
        byte[] bArr2;
        int i35;
        String str5;
        boolean z15;
        int i36;
        String str6;
        boolean z16;
        D4.a aVarA;
        Pair pairC;
        int iV3;
        int iV4;
        int iRound;
        int i37;
        int i38;
        Q3.d dVar2;
        String str7;
        String str8;
        int i39;
        String str9;
        int iIntValue;
        int iIntValue2;
        int i40;
        String str10;
        List listOf2;
        List list;
        int iF6;
        int i41;
        boolean z17;
        int iF7;
        int i42;
        int i43;
        int iF8;
        boolean z18;
        List listOf3;
        String str11;
        byte[] bArr3;
        List list2;
        int i44;
        C1155y c1155y2;
        int iQ;
        int i45;
        String str12;
        int iQ2;
        int i46;
        long j9;
        ImmutableList immutableListOf;
        ArrayList arrayList3;
        a aVar3 = aVar;
        ArrayList arrayList4 = aVar3.f6059e;
        ArrayList arrayList5 = new ArrayList();
        int i47 = 0;
        while (i47 < arrayList4.size()) {
            a aVar4 = (a) arrayList4.get(i47);
            if (aVar4.f3874b != 1953653099) {
                arrayList = arrayList4;
                arrayList3 = arrayList5;
                i18 = i47;
            } else {
                b bVarL2 = aVar3.l(1836476516);
                bVarL2.getClass();
                a aVarK2 = aVar4.k(1835297121);
                aVarK2.getClass();
                b bVarL3 = aVarK2.l(1751411826);
                bVarL3.getClass();
                w wVar4 = bVarL3.c;
                wVar4.A(16);
                int iF9 = wVar4.f();
                if (iF9 == 1936684398) {
                    i3 = 1;
                } else if (iF9 == 1986618469) {
                    i3 = 2;
                } else if (iF9 == 1952807028 || iF9 == 1935832172 || iF9 == 1937072756 || iF9 == 1668047728) {
                    i3 = 3;
                } else {
                    i3 = iF9 == 1835365473 ? 5 : -1;
                }
                if (i3 == -1) {
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    i18 = i47;
                    qVar = null;
                } else {
                    b bVarL4 = aVar4.l(1953196132);
                    bVarL4.getClass();
                    w wVar5 = bVarL4.c;
                    wVar5.A(8);
                    int iJ3 = O3.a.j(wVar5.f());
                    wVar5.B(iJ3 == 0 ? 8 : 16);
                    int iF10 = wVar5.f();
                    wVar5.B(4);
                    int i48 = wVar5.c;
                    int i49 = iJ3 == 0 ? 4 : 8;
                    int i50 = 0;
                    while (true) {
                        if (i50 >= i49) {
                            wVar5.B(i49);
                        } else {
                            if (wVar5.f646b[i48 + i50] != -1) {
                                jR = iJ3 == 0 ? wVar5.r() : wVar5.u();
                                if (jR != 0) {
                                    break;
                                }
                                break;
                            }
                            i50++;
                        }
                        jR = -9223372036854775807L;
                        break;
                    }
                    wVar5.B(16);
                    int iF11 = wVar5.f();
                    int iF12 = wVar5.f();
                    wVar5.B(4);
                    int iF13 = wVar5.f();
                    int iF14 = wVar5.f();
                    if (iF11 == 0 && iF12 == 65536) {
                        i10 = -65536;
                        if (iF13 == -65536 && iF14 == 0) {
                            i11 = 90;
                        }
                        if (j == -9223372036854775807L) {
                            j2 = jR;
                        } else {
                            j2 = j;
                        }
                        wVar = bVarL2.c;
                        wVar.A(8);
                        if (O3.a.j(wVar.f()) == 0) {
                            i12 = 8;
                        } else {
                            i12 = 16;
                        }
                        wVar.B(i12);
                        jR2 = wVar.r();
                        long jU = j2 != -9223372036854775807L ? G.u(j2, 1000000L, jR2) : -9223372036854775807L;
                        a aVarK3 = aVarK2.k(1835626086);
                        aVarK3.getClass();
                        a aVarK4 = aVarK3.k(1937007212);
                        aVarK4.getClass();
                        b bVarL5 = aVarK2.l(1835296868);
                        bVarL5.getClass();
                        w wVar6 = bVarL5.c;
                        wVar6.A(8);
                        iJ = O3.a.j(wVar6.f());
                        if (iJ == 0) {
                            i13 = 8;
                        } else {
                            i13 = 16;
                        }
                        wVar6.B(i13);
                        long jR4 = wVar6.r();
                        if (iJ == 0) {
                            i14 = 4;
                        } else {
                            i14 = 8;
                        }
                        wVar6.B(i14);
                        int iV5 = wVar6.v();
                        StringBuilder sb2 = new StringBuilder(3);
                        sb2.append((char) (((iV5 >> 10) & 31) + 96));
                        sb2.append((char) (((iV5 >> 5) & 31) + 96));
                        sb2.append((char) ((iV5 & 31) + 96));
                        pairCreate = Pair.create(Long.valueOf(jR4), sb2.toString());
                        b bVarL6 = aVarK4.l(1937011556);
                        bVarL6.getClass();
                        wVar2 = bVarL6.c;
                        str = (String) pairCreate.second;
                        wVar2.A(12);
                        iF = wVar2.f();
                        rVarArr = new r[iF];
                        j3 = jU;
                        i15 = 0;
                        c1155y = null;
                        i16 = 0;
                        i17 = 0;
                        while (i15 < iF) {
                            i24 = wVar2.c;
                            iF2 = wVar2.f();
                            ArrayList arrayList6 = arrayList4;
                            if (iF2 > 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            int i51 = i47;
                            str2 = "childAtomSize must be positive";
                            ve.a.p("childAtomSize must be positive", z12);
                            iF3 = wVar2.f();
                            int i52 = iF;
                            if (iF3 != 1635148593 || iF3 == 1635148595 || iF3 == 1701733238 || iF3 == 1831958048 || iF3 == 1836070006 || iF3 == 1752589105 || iF3 == 1751479857 || iF3 == 1932670515 || iF3 == 1211250227 || iF3 == 1987063864 || iF3 == 1987063865 || iF3 == 1635135537 || iF3 == 1685479798 || iF3 == 1685479729 || iF3 == 1685481573 || iF3 == 1685481521) {
                                i25 = i11;
                                arrayList5 = arrayList5;
                                pairCreate = pairCreate;
                                aVar4 = aVar4;
                                i26 = i3;
                                rVarArr = rVarArr;
                                i15 = i15;
                                i27 = iF10;
                                wVar2.A(i24 + 16);
                                wVar2.B(16);
                                iV = wVar2.v();
                                iV2 = wVar2.v();
                                wVar2.B(50);
                                i28 = wVar2.c;
                                if (iF3 == 1701733238) {
                                    i29 = i24;
                                    i30 = iF2;
                                    pairC = c(wVar2, i29, i30);
                                    if (pairC != null) {
                                        iF3 = ((Integer) pairC.first).intValue();
                                        if (dVar == null) {
                                            dVarA = null;
                                        } else {
                                            dVarA = dVar.a(((r) pairC.second).f6155b);
                                        }
                                        rVarArr[i15] = (r) pairC.second;
                                    } else {
                                        dVarA = dVar;
                                    }
                                    wVar2.A(i28);
                                } else {
                                    i29 = i24;
                                    i30 = iF2;
                                    dVarA = dVar;
                                }
                                if (iF3 == 1831958048) {
                                    str3 = "video/mpeg";
                                } else if (iF3 == 1211250227) {
                                    str3 = "video/3gpp";
                                } else {
                                    str3 = null;
                                }
                                fT = 1.0f;
                                i31 = i29;
                                str = str;
                                z13 = false;
                                bArrCopyOfRange = null;
                                bVar = null;
                                str4 = null;
                                i32 = -1;
                                listOf = null;
                                while (true) {
                                    if (i28 - i31 >= i30) {
                                        bVar2 = bVar;
                                        break;
                                    }
                                    wVar2.A(i28);
                                    i34 = wVar2.c;
                                    int i53 = i28;
                                    iF4 = wVar2.f();
                                    bVar2 = bVar;
                                    if (iF4 != 0 && wVar2.c - i31 == i30) {
                                        break;
                                    }
                                    if (iF4 > 0) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    ve.a.p(str2, z14);
                                    iF5 = wVar2.f();
                                    String str13 = str2;
                                    if (iF5 == 1635148611) {
                                        if (str3 == null) {
                                            z16 = true;
                                        } else {
                                            z16 = false;
                                        }
                                        ve.a.p(null, z16);
                                        wVar2.A(i34 + 8);
                                        aVarA = D4.a.a(wVar2);
                                        listOf = aVarA.f814a;
                                        i36 = aVarA.f815b;
                                        if (!z13) {
                                            fT = aVarA.f817e;
                                        }
                                        str4 = aVarA.f818f;
                                        str6 = "video/avc";
                                    } else {
                                        if (iF5 == 1752589123) {
                                            if (str3 == null) {
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            ve.a.p(null, z15);
                                            wVar2.A(i34 + 8);
                                            B5.b bVarV = B5.b.v(wVar2);
                                            listOf = (List) bVarV.f320b;
                                            i36 = bVarV.f319a;
                                            str4 = (String) bVarV.c;
                                            str6 = "video/hevc";
                                        } else {
                                            if (iF5 != 1685480259 || iF5 == 1685485123) {
                                                iF3 = iF3;
                                                iF4 = iF4;
                                                i30 = i30;
                                                bVarK = G1.b.k(wVar2);
                                                if (bVarK != null) {
                                                    str4 = (String) bVarK.f2102b;
                                                    str3 = "video/dolby-vision";
                                                }
                                            } else {
                                                if (iF5 == 1987076931) {
                                                    ve.a.p(null, str3 == null);
                                                    str5 = iF3 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                                    iF3 = iF3;
                                                } else {
                                                    if (iF5 == 1635135811) {
                                                        ve.a.p(null, str3 == null);
                                                        str3 = "video/av01";
                                                    } else if (iF5 == 1681012275) {
                                                        ve.a.p(null, str3 == null);
                                                        str3 = "video/3gpp";
                                                    } else {
                                                        iF3 = iF3;
                                                        if (iF5 == 1702061171) {
                                                            ve.a.p(null, str3 == null);
                                                            Pair pairA = a(i34, wVar2);
                                                            str5 = (String) pairA.first;
                                                            byte[] bArr4 = (byte[]) pairA.second;
                                                            if (bArr4 != null) {
                                                                listOf = ImmutableList.of(bArr4);
                                                            }
                                                        } else if (iF5 == 1885434736) {
                                                            wVar2.A(i34 + 8);
                                                            fT = wVar2.t() / wVar2.t();
                                                            iF4 = iF4;
                                                            i30 = i30;
                                                            bVar = bVar2;
                                                            z13 = true;
                                                        } else {
                                                            if (iF5 == 1937126244) {
                                                                int i54 = i34 + 8;
                                                                while (true) {
                                                                    if (i54 - i34 >= iF4) {
                                                                        bArrCopyOfRange = null;
                                                                        break;
                                                                    }
                                                                    wVar2.A(i54);
                                                                    int iF15 = wVar2.f();
                                                                    if (wVar2.f() == 1886547818) {
                                                                        bArrCopyOfRange = Arrays.copyOfRange(wVar2.f646b, i54, iF15 + i54);
                                                                        break;
                                                                    }
                                                                    i54 += iF15;
                                                                }
                                                            } else if (iF5 == 1936995172) {
                                                                int iQ3 = wVar2.q();
                                                                wVar2.B(3);
                                                                if (iQ3 == 0) {
                                                                    int iQ4 = wVar2.q();
                                                                    if (iQ4 == 0) {
                                                                        i32 = 0;
                                                                    } else if (iQ4 == 1) {
                                                                        i32 = 1;
                                                                    } else if (iQ4 == 2) {
                                                                        i32 = 2;
                                                                    } else if (iQ4 == 3) {
                                                                        i32 = 3;
                                                                    }
                                                                }
                                                            } else {
                                                                if (iF5 == 1668246642) {
                                                                    int iF16 = wVar2.f();
                                                                    boolean z19 = iF16 == 1852009592;
                                                                    if (z19 || iF16 == 1852009571) {
                                                                        int iV6 = wVar2.v();
                                                                        int iV7 = wVar2.v();
                                                                        wVar2.B(2);
                                                                        boolean z20 = z19 && (wVar2.q() & 128) != 0;
                                                                        int iA = D4.b.a(iV6);
                                                                        int i55 = z20 ? 1 : 2;
                                                                        iF4 = iF4;
                                                                        if (iV7 != 1) {
                                                                            if (iV7 != 16) {
                                                                                i30 = i30;
                                                                                if (iV7 == 18) {
                                                                                    i35 = 7;
                                                                                } else if (iV7 != 6 && iV7 != 7) {
                                                                                    bArr2 = null;
                                                                                    i35 = -1;
                                                                                }
                                                                                bVar = new D4.b(iA, i55, i35, bArr2);
                                                                            } else {
                                                                                i30 = i30;
                                                                                i35 = 6;
                                                                            }
                                                                            bArr2 = null;
                                                                            bVar = new D4.b(iA, i55, i35, bArr2);
                                                                        } else {
                                                                            i30 = i30;
                                                                        }
                                                                        bArr2 = null;
                                                                        i35 = 3;
                                                                        bVar = new D4.b(iA, i55, i35, bArr2);
                                                                    } else {
                                                                        String strValueOf = String.valueOf(O3.a.a(iF16));
                                                                        Log.w("AtomParsers", strValueOf.length() != 0 ? "Unsupported color type: ".concat(strValueOf) : new String("Unsupported color type: "));
                                                                    }
                                                                }
                                                                iF4 = iF4;
                                                                i30 = i30;
                                                            }
                                                            bVar = bVar2;
                                                        }
                                                    }
                                                    bVar = bVar2;
                                                }
                                                str3 = str5;
                                                bVar = bVar2;
                                            }
                                            bVar = bVar2;
                                        }
                                        i28 = i53 + iF4;
                                        iF3 = iF3;
                                        str2 = str13;
                                        i30 = i30;
                                    }
                                    iF3 = iF3;
                                    str3 = str6;
                                    i17 = i36;
                                    bVar = bVar2;
                                    i28 = i53 + iF4;
                                    iF3 = iF3;
                                    str2 = str13;
                                    i30 = i30;
                                }
                                i33 = i30;
                                if (str3 == null) {
                                    i11 = i25;
                                } else {
                                    C1154x c1154x = new C1154x();
                                    c1154x.f20934a = Integer.toString(i27);
                                    c1154x.k = str3;
                                    c1154x.f20940h = str4;
                                    c1154x.f20946p = iV;
                                    c1154x.f20947q = iV2;
                                    c1154x.f20950t = fT;
                                    i11 = i25;
                                    c1154x.f20949s = i11;
                                    c1154x.f20951u = bArrCopyOfRange;
                                    c1154x.f20952v = i32;
                                    c1154x.f20943m = listOf;
                                    c1154x.f20944n = dVarA;
                                    c1154x.w = bVar2;
                                    c1155y = new C1155y(c1154x);
                                }
                            } else {
                                i26 = i3;
                                if (iF3 == 1836069985 || iF3 == 1701733217 || iF3 == 1633889587 || iF3 == 1700998451 || iF3 == 1633889588 || iF3 == 1685353315 || iF3 == 1685353317 || iF3 == 1685353320 || iF3 == 1685353324 || iF3 == 1685353336 || iF3 == 1935764850 || iF3 == 1935767394 || iF3 == 1819304813 || iF3 == 1936684916 || iF3 == 1953984371 || iF3 == 778924082 || iF3 == 778924083 || iF3 == 1835557169 || iF3 == 1835560241 || iF3 == 1634492771 || iF3 == 1634492791 || iF3 == 1970037111 || iF3 == 1332770163 || iF3 == 1716281667) {
                                    rVarArr = rVarArr;
                                    i15 = i15;
                                    int[] iArr = AbstractC0236a.f3567f;
                                    int[] iArr2 = AbstractC0236a.f3565d;
                                    wVar2.A(i24 + 16);
                                    if (z11) {
                                        iV3 = wVar2.v();
                                        wVar2.B(6);
                                    } else {
                                        wVar2.B(8);
                                        iV3 = 0;
                                    }
                                    if (iV3 == 0 || iV3 == 1) {
                                        iV4 = wVar2.v();
                                        wVar2.B(6);
                                        byte[] bArr5 = wVar2.f646b;
                                        int i56 = wVar2.c;
                                        int i57 = i56 + 1;
                                        wVar2.c = i57;
                                        int i58 = (bArr5[i56] & 255) << 8;
                                        wVar2.c = i56 + 2;
                                        int i59 = i58 | (bArr5[i57] & 255);
                                        wVar2.c = i56 + 4;
                                        if (iV3 == 1) {
                                            wVar2.B(16);
                                        }
                                        iRound = i59;
                                    } else {
                                        if (iV3 == 2) {
                                            wVar2.B(16);
                                            iRound = (int) Math.round(Double.longBitsToDouble(wVar2.l()));
                                            iV4 = wVar2.t();
                                            wVar2.B(20);
                                        } else {
                                            i38 = i11;
                                            arrayList5 = arrayList5;
                                            pairCreate = pairCreate;
                                            aVar4 = aVar4;
                                            i31 = i24;
                                            i27 = iF10;
                                            i37 = iF2;
                                        }
                                        str = str;
                                        i11 = i38;
                                        i33 = i37;
                                    }
                                    int i60 = wVar2.c;
                                    int i61 = iRound;
                                    if (iF3 == 1701733217) {
                                        Pair pairC2 = c(wVar2, i24, iF2);
                                        if (pairC2 != null) {
                                            int iIntValue3 = ((Integer) pairC2.first).intValue();
                                            Q3.d dVarA2 = dVar == null ? null : dVar.a(((r) pairC2.second).f6155b);
                                            rVarArr[i15] = (r) pairC2.second;
                                            dVar2 = dVarA2;
                                            iF3 = iIntValue3;
                                        } else {
                                            dVar2 = dVar;
                                        }
                                        wVar2.A(i60);
                                    } else {
                                        dVar2 = dVar;
                                    }
                                    int i62 = iV4;
                                    String str14 = "audio/ac3";
                                    if (iF3 == 1633889587) {
                                        str8 = "audio/ac3";
                                    } else if (iF3 == 1700998451) {
                                        str8 = "audio/eac3";
                                    } else if (iF3 == 1633889588) {
                                        str8 = "audio/ac4";
                                    } else {
                                        if (iF3 == 1685353315) {
                                            str7 = "audio/vnd.dts";
                                        } else if (iF3 == 1685353320 || iF3 == 1685353324) {
                                            str7 = "audio/vnd.dts.hd";
                                        } else if (iF3 == 1685353317) {
                                            str7 = "audio/vnd.dts.hd;profile=lbr";
                                        } else if (iF3 == 1685353336) {
                                            str7 = "audio/vnd.dts.uhd";
                                        } else if (iF3 == 1935764850) {
                                            str7 = "audio/3gpp";
                                        } else if (iF3 == 1935767394) {
                                            str7 = "audio/amr-wb";
                                        } else {
                                            str8 = "audio/raw";
                                            if (iF3 == 1819304813 || iF3 == 1936684916) {
                                                i39 = 2;
                                            } else if (iF3 == 1953984371) {
                                                i39 = ClientDefaults.MAX_MSG_SIZE;
                                            } else if (iF3 == 778924082 || iF3 == 778924083) {
                                                str7 = "audio/mpeg";
                                            } else if (iF3 == 1835557169) {
                                                str7 = "audio/mha1";
                                            } else if (iF3 == 1835560241) {
                                                str7 = "audio/mhm1";
                                            } else if (iF3 == 1634492771) {
                                                str7 = "audio/alac";
                                            } else if (iF3 == 1634492791) {
                                                str7 = "audio/g711-alaw";
                                            } else if (iF3 == 1970037111) {
                                                str7 = "audio/g711-mlaw";
                                            } else if (iF3 == 1332770163) {
                                                str7 = "audio/opus";
                                            } else if (iF3 == 1716281667) {
                                                str7 = "audio/flac";
                                            } else {
                                                i39 = -1;
                                                str8 = null;
                                            }
                                            i38 = i11;
                                            arrayList5 = arrayList5;
                                            pairCreate = pairCreate;
                                            aVar4 = aVar4;
                                            i27 = iF10;
                                            str9 = str8;
                                            iIntValue = i62;
                                            iIntValue2 = i61;
                                            i40 = i60;
                                            str10 = null;
                                            listOf2 = null;
                                            while (i40 - i24 < iF2) {
                                                wVar2.A(i40);
                                                iF6 = wVar2.f();
                                                i41 = i40;
                                                if (iF6 > 0) {
                                                    z17 = true;
                                                } else {
                                                    z17 = false;
                                                }
                                                ve.a.p("childAtomSize must be positive", z17);
                                                iF7 = wVar2.f();
                                                int i63 = i24;
                                                if (iF7 == 1835557187) {
                                                    int i64 = iF6 - 13;
                                                    byte[] bArr6 = new byte[i64];
                                                    wVar2.A(i41 + 13);
                                                    wVar2.e(0, i64, bArr6);
                                                    listOf3 = ImmutableList.of(bArr6);
                                                    str14 = str14;
                                                    iF2 = iF2;
                                                } else {
                                                    if (iF7 != 1702061171) {
                                                        if (z11 || iF7 != 2002876005) {
                                                            if (iF7 == 1684103987) {
                                                                wVar2.A(i41 + 8);
                                                                String string = Integer.toString(i27);
                                                                int i65 = iArr2[(wVar2.q() & 192) >> 6];
                                                                iQ2 = wVar2.q();
                                                                i46 = iArr[(iQ2 & 56) >> 3];
                                                                if ((iQ2 & 4) != 0) {
                                                                    i46++;
                                                                }
                                                                iF2 = iF2;
                                                                int i66 = i46;
                                                                list2 = listOf2;
                                                                C1154x c1154x2 = new C1154x();
                                                                c1154x2.f20934a = string;
                                                                c1154x2.k = str14;
                                                                c1154x2.x = i66;
                                                                c1154x2.f20953y = i65;
                                                                c1154x2.f20944n = dVar2;
                                                                c1154x2.c = str;
                                                                c1155y = new C1155y(c1154x2);
                                                                str14 = str14;
                                                            } else {
                                                                list2 = listOf2;
                                                                iF2 = iF2;
                                                                if (iF7 == 1684366131) {
                                                                    wVar2.A(i41 + 8);
                                                                    String string2 = Integer.toString(i27);
                                                                    wVar2.B(2);
                                                                    int i67 = iArr2[(wVar2.q() & 192) >> 6];
                                                                    iQ = wVar2.q();
                                                                    i45 = iArr[(iQ & 14) >> 1];
                                                                    if ((iQ & 1) != 0) {
                                                                        i45++;
                                                                    }
                                                                    if (((wVar2.q() & 30) >> 1) > 0 && (wVar2.q() & 2) != 0) {
                                                                        i45 += 2;
                                                                    }
                                                                    if (wVar2.b() > 0 || (wVar2.q() & 1) == 0) {
                                                                        str12 = "audio/eac3";
                                                                    } else {
                                                                        str12 = "audio/eac3-joc";
                                                                    }
                                                                    str14 = str14;
                                                                    C1154x c1154x3 = new C1154x();
                                                                    c1154x3.f20934a = string2;
                                                                    c1154x3.k = str12;
                                                                    c1154x3.x = i45;
                                                                    c1154x3.f20953y = i67;
                                                                    c1154x3.f20944n = dVar2;
                                                                    c1154x3.c = str;
                                                                    c1155y2 = new C1155y(c1154x3);
                                                                } else {
                                                                    str14 = str14;
                                                                    if (iF7 == 1684103988) {
                                                                        wVar2.A(i41 + 8);
                                                                        String string3 = Integer.toString(i27);
                                                                        wVar2.B(1);
                                                                        if (((wVar2.q() & 32) >> 5) == 1) {
                                                                            i44 = com.realsil.sdk.bbpro.equalizer.e.FS_48K;
                                                                        } else {
                                                                            i44 = com.realsil.sdk.bbpro.equalizer.e.FS_441K;
                                                                        }
                                                                        C1154x c1154x4 = new C1154x();
                                                                        c1154x4.f20934a = string3;
                                                                        c1154x4.k = "audio/ac4";
                                                                        c1154x4.x = 2;
                                                                        c1154x4.f20953y = i44;
                                                                        c1154x4.f20944n = dVar2;
                                                                        c1154x4.c = str;
                                                                        c1155y2 = new C1155y(c1154x4);
                                                                    } else if (iF7 == 1684305011) {
                                                                        C1154x c1154x5 = new C1154x();
                                                                        c1154x5.f20934a = Integer.toString(i27);
                                                                        c1154x5.k = str9;
                                                                        c1154x5.x = iIntValue;
                                                                        c1154x5.f20953y = iIntValue2;
                                                                        c1154x5.f20944n = dVar2;
                                                                        c1154x5.c = str;
                                                                        c1155y = new C1155y(c1154x5);
                                                                    } else if (iF7 == 1682927731) {
                                                                        int i68 = iF6 - 8;
                                                                        byte[] bArr7 = f6073a;
                                                                        byte[] bArrCopyOf = Arrays.copyOf(bArr7, bArr7.length + i68);
                                                                        wVar2.A(i41 + 8);
                                                                        wVar2.e(bArr7.length, i68, bArrCopyOf);
                                                                        listOf3 = AbstractC0236a.a(bArrCopyOf);
                                                                    } else if (iF7 == 1684425825) {
                                                                        byte[] bArr8 = new byte[iF6 - 8];
                                                                        bArr8[0] = Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE;
                                                                        bArr8[1] = 76;
                                                                        bArr8[2] = Mmi.AU_MMI_AUDIO_EQ_PREVIOUS;
                                                                        bArr8[3] = 67;
                                                                        wVar2.A(i41 + 12);
                                                                        wVar2.e(4, iF6 - 12, bArr8);
                                                                        listOf3 = ImmutableList.of(bArr8);
                                                                    } else if (iF7 == 1634492771) {
                                                                        int i69 = iF6 - 12;
                                                                        byte[] bArr9 = new byte[i69];
                                                                        wVar2.A(i41 + 12);
                                                                        wVar2.e(0, i69, bArr9);
                                                                        w wVar7 = new w(bArr9, 0, (byte) 0);
                                                                        wVar7.A(9);
                                                                        int iQ5 = wVar7.q();
                                                                        wVar7.A(20);
                                                                        Pair pairCreate3 = Pair.create(Integer.valueOf(wVar7.t()), Integer.valueOf(iQ5));
                                                                        iIntValue2 = ((Integer) pairCreate3.first).intValue();
                                                                        iIntValue = ((Integer) pairCreate3.second).intValue();
                                                                        listOf3 = ImmutableList.of(bArr9);
                                                                    } else {
                                                                        listOf3 = list2;
                                                                    }
                                                                }
                                                                c1155y = c1155y2;
                                                            }
                                                            listOf3 = list2;
                                                        } else {
                                                            i42 = 1702061171;
                                                        }
                                                        listOf2 = listOf3;
                                                        str14 = str14;
                                                        i24 = i63;
                                                        iF2 = iF2;
                                                        i40 = i41 + iF6;
                                                    } else {
                                                        i42 = 1702061171;
                                                    }
                                                    if (iF7 == i42) {
                                                        i43 = wVar2.c;
                                                        while (true) {
                                                            if (i43 - i41 < iF6) {
                                                                i43 = -1;
                                                                break;
                                                            }
                                                            wVar2.A(i43);
                                                            iF8 = wVar2.f();
                                                            if (iF8 > 0) {
                                                                z18 = true;
                                                            } else {
                                                                z18 = false;
                                                            }
                                                            ve.a.p("childAtomSize must be positive", z18);
                                                            if (wVar2.f() == 1702061171) {
                                                                break;
                                                            }
                                                            i43 += iF8;
                                                        }
                                                    } else {
                                                        i43 = i41;
                                                    }
                                                    if (i43 != -1) {
                                                        Pair pairA2 = a(i43, wVar2);
                                                        str11 = (String) pairA2.first;
                                                        bArr3 = (byte[]) pairA2.second;
                                                        if (bArr3 == null) {
                                                            if ("audio/mp4a-latm".equals(str11)) {
                                                                B4.r rVarG = AbstractC0236a.g(new v(bArr3, bArr3.length), false);
                                                                iIntValue2 = rVarG.f286a;
                                                                iIntValue = rVarG.f287b;
                                                                str10 = (String) rVarG.c;
                                                            }
                                                            listOf2 = ImmutableList.of(bArr3);
                                                        }
                                                        str9 = str11;
                                                    }
                                                    listOf3 = listOf2;
                                                    listOf2 = listOf3;
                                                    str14 = str14;
                                                    i24 = i63;
                                                    iF2 = iF2;
                                                    i40 = i41 + iF6;
                                                }
                                                listOf2 = listOf3;
                                                str14 = str14;
                                                i24 = i63;
                                                iF2 = iF2;
                                                i40 = i41 + iF6;
                                            }
                                            list = listOf2;
                                            i31 = i24;
                                            i37 = iF2;
                                            if (c1155y == null && str9 != null) {
                                                C1154x c1154x6 = new C1154x();
                                                c1154x6.f20934a = Integer.toString(i27);
                                                c1154x6.k = str9;
                                                c1154x6.f20940h = str10;
                                                c1154x6.x = iIntValue;
                                                c1154x6.f20953y = iIntValue2;
                                                c1154x6.f20954z = i39;
                                                c1154x6.f20943m = list;
                                                c1154x6.f20944n = dVar2;
                                                c1154x6.c = str;
                                                c1155y = new C1155y(c1154x6);
                                            }
                                            str = str;
                                            i11 = i38;
                                            i33 = i37;
                                        }
                                        str8 = str7;
                                    }
                                    i39 = -1;
                                    i38 = i11;
                                    arrayList5 = arrayList5;
                                    pairCreate = pairCreate;
                                    aVar4 = aVar4;
                                    i27 = iF10;
                                    str9 = str8;
                                    iIntValue = i62;
                                    iIntValue2 = i61;
                                    i40 = i60;
                                    str10 = null;
                                    listOf2 = null;
                                    while (i40 - i24 < iF2) {
                                        wVar2.A(i40);
                                        iF6 = wVar2.f();
                                        i41 = i40;
                                        if (iF6 > 0) {
                                            z17 = true;
                                        } else {
                                            z17 = false;
                                        }
                                        ve.a.p("childAtomSize must be positive", z17);
                                        iF7 = wVar2.f();
                                        int i610 = i24;
                                        if (iF7 == 1835557187) {
                                            int i611 = iF6 - 13;
                                            byte[] bArr10 = new byte[i611];
                                            wVar2.A(i41 + 13);
                                            wVar2.e(0, i611, bArr10);
                                            listOf3 = ImmutableList.of(bArr10);
                                            str14 = str14;
                                            iF2 = iF2;
                                        } else {
                                            if (iF7 != 1702061171) {
                                                if (z11) {
                                                }
                                                if (iF7 == 1684103987) {
                                                    wVar2.A(i41 + 8);
                                                    String string4 = Integer.toString(i27);
                                                    int i612 = iArr2[(wVar2.q() & 192) >> 6];
                                                    iQ2 = wVar2.q();
                                                    i46 = iArr[(iQ2 & 56) >> 3];
                                                    if ((iQ2 & 4) != 0) {
                                                        i46++;
                                                    }
                                                    iF2 = iF2;
                                                    int i613 = i46;
                                                    list2 = listOf2;
                                                    C1154x c1154x7 = new C1154x();
                                                    c1154x7.f20934a = string4;
                                                    c1154x7.k = str14;
                                                    c1154x7.x = i613;
                                                    c1154x7.f20953y = i612;
                                                    c1154x7.f20944n = dVar2;
                                                    c1154x7.c = str;
                                                    c1155y = new C1155y(c1154x7);
                                                    str14 = str14;
                                                } else {
                                                    list2 = listOf2;
                                                    iF2 = iF2;
                                                    if (iF7 == 1684366131) {
                                                        wVar2.A(i41 + 8);
                                                        String string5 = Integer.toString(i27);
                                                        wVar2.B(2);
                                                        int i614 = iArr2[(wVar2.q() & 192) >> 6];
                                                        iQ = wVar2.q();
                                                        i45 = iArr[(iQ & 14) >> 1];
                                                        if ((iQ & 1) != 0) {
                                                            i45++;
                                                        }
                                                        if (((wVar2.q() & 30) >> 1) > 0) {
                                                            i45 += 2;
                                                        }
                                                        if (wVar2.b() > 0) {
                                                            str12 = "audio/eac3";
                                                        } else {
                                                            str12 = "audio/eac3";
                                                        }
                                                        str14 = str14;
                                                        C1154x c1154x8 = new C1154x();
                                                        c1154x8.f20934a = string5;
                                                        c1154x8.k = str12;
                                                        c1154x8.x = i45;
                                                        c1154x8.f20953y = i614;
                                                        c1154x8.f20944n = dVar2;
                                                        c1154x8.c = str;
                                                        c1155y2 = new C1155y(c1154x8);
                                                    } else {
                                                        str14 = str14;
                                                        if (iF7 == 1684103988) {
                                                            wVar2.A(i41 + 8);
                                                            String string6 = Integer.toString(i27);
                                                            wVar2.B(1);
                                                            if (((wVar2.q() & 32) >> 5) == 1) {
                                                                i44 = com.realsil.sdk.bbpro.equalizer.e.FS_48K;
                                                            } else {
                                                                i44 = com.realsil.sdk.bbpro.equalizer.e.FS_441K;
                                                            }
                                                            C1154x c1154x9 = new C1154x();
                                                            c1154x9.f20934a = string6;
                                                            c1154x9.k = "audio/ac4";
                                                            c1154x9.x = 2;
                                                            c1154x9.f20953y = i44;
                                                            c1154x9.f20944n = dVar2;
                                                            c1154x9.c = str;
                                                            c1155y2 = new C1155y(c1154x9);
                                                        } else if (iF7 == 1684305011) {
                                                            C1154x c1154x10 = new C1154x();
                                                            c1154x10.f20934a = Integer.toString(i27);
                                                            c1154x10.k = str9;
                                                            c1154x10.x = iIntValue;
                                                            c1154x10.f20953y = iIntValue2;
                                                            c1154x10.f20944n = dVar2;
                                                            c1154x10.c = str;
                                                            c1155y = new C1155y(c1154x10);
                                                        } else if (iF7 == 1682927731) {
                                                            int i615 = iF6 - 8;
                                                            byte[] bArr11 = f6073a;
                                                            byte[] bArrCopyOf2 = Arrays.copyOf(bArr11, bArr11.length + i615);
                                                            wVar2.A(i41 + 8);
                                                            wVar2.e(bArr11.length, i615, bArrCopyOf2);
                                                            listOf3 = AbstractC0236a.a(bArrCopyOf2);
                                                        } else if (iF7 == 1684425825) {
                                                            byte[] bArr12 = new byte[iF6 - 8];
                                                            bArr12[0] = Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE;
                                                            bArr12[1] = 76;
                                                            bArr12[2] = Mmi.AU_MMI_AUDIO_EQ_PREVIOUS;
                                                            bArr12[3] = 67;
                                                            wVar2.A(i41 + 12);
                                                            wVar2.e(4, iF6 - 12, bArr12);
                                                            listOf3 = ImmutableList.of(bArr12);
                                                        } else if (iF7 == 1634492771) {
                                                            int i616 = iF6 - 12;
                                                            byte[] bArr13 = new byte[i616];
                                                            wVar2.A(i41 + 12);
                                                            wVar2.e(0, i616, bArr13);
                                                            w wVar8 = new w(bArr13, 0, (byte) 0);
                                                            wVar8.A(9);
                                                            int iQ6 = wVar8.q();
                                                            wVar8.A(20);
                                                            Pair pairCreate4 = Pair.create(Integer.valueOf(wVar8.t()), Integer.valueOf(iQ6));
                                                            iIntValue2 = ((Integer) pairCreate4.first).intValue();
                                                            iIntValue = ((Integer) pairCreate4.second).intValue();
                                                            listOf3 = ImmutableList.of(bArr13);
                                                        } else {
                                                            listOf3 = list2;
                                                        }
                                                        listOf2 = listOf3;
                                                        str14 = str14;
                                                        i24 = i610;
                                                        iF2 = iF2;
                                                        i40 = i41 + iF6;
                                                    }
                                                    c1155y = c1155y2;
                                                }
                                                listOf3 = list2;
                                                listOf2 = listOf3;
                                                str14 = str14;
                                                i24 = i610;
                                                iF2 = iF2;
                                                i40 = i41 + iF6;
                                            } else {
                                                i42 = 1702061171;
                                            }
                                            if (iF7 == i42) {
                                                i43 = wVar2.c;
                                                while (true) {
                                                    if (i43 - i41 < iF6) {
                                                        i43 = -1;
                                                        break;
                                                    }
                                                    wVar2.A(i43);
                                                    iF8 = wVar2.f();
                                                    if (iF8 > 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    ve.a.p("childAtomSize must be positive", z18);
                                                    if (wVar2.f() == 1702061171) {
                                                        break;
                                                        break;
                                                    }
                                                    i43 += iF8;
                                                }
                                            } else {
                                                i43 = i41;
                                            }
                                            if (i43 != -1) {
                                                Pair pairA3 = a(i43, wVar2);
                                                str11 = (String) pairA3.first;
                                                bArr3 = (byte[]) pairA3.second;
                                                if (bArr3 == null) {
                                                    if ("audio/mp4a-latm".equals(str11)) {
                                                        B4.r rVarG2 = AbstractC0236a.g(new v(bArr3, bArr3.length), false);
                                                        iIntValue2 = rVarG2.f286a;
                                                        iIntValue = rVarG2.f287b;
                                                        str10 = (String) rVarG2.c;
                                                    }
                                                    listOf2 = ImmutableList.of(bArr3);
                                                }
                                                str9 = str11;
                                            }
                                            listOf3 = listOf2;
                                            listOf2 = listOf3;
                                            str14 = str14;
                                            i24 = i610;
                                            iF2 = iF2;
                                            i40 = i41 + iF6;
                                        }
                                        listOf2 = listOf3;
                                        str14 = str14;
                                        i24 = i610;
                                        iF2 = iF2;
                                        i40 = i41 + iF6;
                                    }
                                    list = listOf2;
                                    i31 = i24;
                                    i37 = iF2;
                                    if (c1155y == null) {
                                        C1154x c1154x11 = new C1154x();
                                        c1154x11.f20934a = Integer.toString(i27);
                                        c1154x11.k = str9;
                                        c1154x11.f20940h = str10;
                                        c1154x11.x = iIntValue;
                                        c1154x11.f20953y = iIntValue2;
                                        c1154x11.f20954z = i39;
                                        c1154x11.f20943m = list;
                                        c1154x11.f20944n = dVar2;
                                        c1154x11.c = str;
                                        c1155y = new C1155y(c1154x11);
                                    }
                                    str = str;
                                    i11 = i38;
                                    i33 = i37;
                                } else {
                                    if (iF3 == 1414810956 || iF3 == 1954034535 || iF3 == 2004251764 || iF3 == 1937010800 || iF3 == 1664495672) {
                                        wVar2.A(i24 + 16);
                                        String str15 = "application/ttml+xml";
                                        if (iF3 == 1414810956) {
                                            j9 = Long.MAX_VALUE;
                                            immutableListOf = null;
                                        } else if (iF3 == 1954034535) {
                                            int i70 = iF2 - 16;
                                            byte[] bArr14 = new byte[i70];
                                            wVar2.e(0, i70, bArr14);
                                            immutableListOf = ImmutableList.of(bArr14);
                                            str15 = "application/x-quicktime-tx3g";
                                            rVarArr = rVarArr;
                                            i15 = i15;
                                            j9 = Long.MAX_VALUE;
                                        } else if (iF3 == 2004251764) {
                                            str15 = "application/x-mp4-vtt";
                                            j9 = Long.MAX_VALUE;
                                            immutableListOf = null;
                                        } else if (iF3 == 1937010800) {
                                            j9 = 0;
                                            immutableListOf = null;
                                        } else {
                                            if (iF3 != 1664495672) {
                                                throw new IllegalStateException();
                                            }
                                            str15 = "application/x-mp4-cea-608";
                                            rVarArr = rVarArr;
                                            i15 = i15;
                                            j9 = Long.MAX_VALUE;
                                            immutableListOf = null;
                                            i16 = 1;
                                        }
                                        C1154x c1154x12 = new C1154x();
                                        c1154x12.f20934a = Integer.toString(iF10);
                                        c1154x12.k = str15;
                                        c1154x12.c = str;
                                        c1154x12.f20945o = j9;
                                        c1154x12.f20943m = immutableListOf;
                                        c1155y = new C1155y(c1154x12);
                                        arrayList5 = arrayList5;
                                        pairCreate = pairCreate;
                                    } else {
                                        if (iF3 == 1835365492) {
                                            wVar2.A(i24 + 16);
                                            if (iF3 == 1835365492) {
                                                wVar2.m();
                                                String strM = wVar2.m();
                                                if (strM != null) {
                                                    C1154x c1154x13 = new C1154x();
                                                    c1154x13.f20934a = Integer.toString(iF10);
                                                    c1154x13.k = strM;
                                                    c1155y = new C1155y(c1154x13);
                                                }
                                            }
                                        } else {
                                            if (iF3 == 1667329389) {
                                                C1154x c1154x14 = new C1154x();
                                                c1154x14.f20934a = Integer.toString(iF10);
                                                c1154x14.k = "application/x-camera-motion";
                                                c1155y = new C1155y(c1154x14);
                                            }
                                            rVarArr = rVarArr;
                                            i15 = i15;
                                        }
                                        rVarArr = rVarArr;
                                        i15 = i15;
                                    }
                                    i31 = i24;
                                    i27 = iF10;
                                    i33 = iF2;
                                }
                            }
                            wVar2.A(i31 + i33);
                            i15++;
                            dVar = dVar;
                            arrayList4 = arrayList6;
                            i47 = i51;
                            iF = i52;
                            rVarArr = rVarArr;
                            str = str;
                            iF10 = i27;
                            arrayList5 = arrayList5;
                            pairCreate = pairCreate;
                            aVar4 = aVar4;
                            i3 = i26;
                        }
                        arrayList = arrayList4;
                        arrayList2 = arrayList5;
                        pair = pairCreate;
                        i18 = i47;
                        aVar2 = aVar4;
                        i19 = i3;
                        rVarArr2 = rVarArr;
                        i20 = iF10;
                        if (z10) {
                            aVar4 = aVar2;
                        } else {
                            aVar4 = aVar2;
                            aVarK = aVar4.k(1701082227);
                            if (aVarK == null) {
                                bVarL = aVarK.l(1701606260);
                                if (bVarL == null) {
                                    pairCreate2 = null;
                                } else {
                                    wVar3 = bVarL.c;
                                    wVar3.A(8);
                                    iJ2 = O3.a.j(wVar3.f());
                                    iT = wVar3.t();
                                    jArr3 = new long[iT];
                                    jArr4 = new long[iT];
                                    for (i21 = 0; i21 < iT; i21++) {
                                        if (iJ2 == 1) {
                                            jR3 = wVar3.u();
                                        } else {
                                            jR3 = wVar3.r();
                                        }
                                        jArr3[i21] = jR3;
                                        if (iJ2 == 1) {
                                            jF = wVar3.l();
                                        } else {
                                            jF = wVar3.f();
                                        }
                                        jArr4[i21] = jF;
                                        bArr = wVar3.f646b;
                                        int i71 = wVar3.c;
                                        i22 = i71 + 1;
                                        wVar3.c = i22;
                                        i23 = (bArr[i71] & 255) << 8;
                                        wVar3.c = i71 + 2;
                                        if (((short) ((bArr[i22] & 255) | i23)) == 1) {
                                            throw new IllegalArgumentException("Unsupported media rate.");
                                        }
                                        wVar3.B(2);
                                    }
                                    pairCreate2 = Pair.create(jArr3, jArr4);
                                }
                                if (pairCreate2 != null) {
                                    long[] jArr5 = (long[]) pairCreate2.first;
                                    jArr2 = (long[]) pairCreate2.second;
                                    jArr = jArr5;
                                }
                            }
                            if (c1155y == null) {
                                qVar = null;
                            } else {
                                qVar = new q(i20, i19, ((Long) pair.first).longValue(), jR2, j3, c1155y, i16, rVarArr2, i17, jArr, jArr2);
                            }
                        }
                        jArr = null;
                        jArr2 = null;
                        if (c1155y == null) {
                            qVar = null;
                        } else {
                            qVar = new q(i20, i19, ((Long) pair.first).longValue(), jR2, j3, c1155y, i16, rVarArr2, i17, jArr, jArr2);
                        }
                    } else {
                        i10 = -65536;
                    }
                    if (iF11 == 0 && iF12 == i10) {
                        if (iF13 == 65536 && iF14 == 0) {
                            i11 = DfuException.ERROR_READ_DEVICE_INFO_ERROR;
                        } else {
                            i10 = -65536;
                            if (iF11 != i10) {
                                i11 = 0;
                            } else {
                                i11 = 0;
                            }
                        }
                    } else if (iF11 != i10 && iF12 == 0 && iF13 == 0 && iF14 == i10) {
                        i11 = Opcodes.GETFIELD;
                    } else {
                        i11 = 0;
                    }
                    if (j == -9223372036854775807L) {
                        j2 = jR;
                    } else {
                        j2 = j;
                    }
                    wVar = bVarL2.c;
                    wVar.A(8);
                    if (O3.a.j(wVar.f()) == 0) {
                        i12 = 8;
                    } else {
                        i12 = 16;
                    }
                    wVar.B(i12);
                    jR2 = wVar.r();
                    if (j2 != -9223372036854775807L) {
                    }
                    a aVarK5 = aVarK2.k(1835626086);
                    aVarK5.getClass();
                    a aVarK6 = aVarK5.k(1937007212);
                    aVarK6.getClass();
                    b bVarL7 = aVarK2.l(1835296868);
                    bVarL7.getClass();
                    w wVar9 = bVarL7.c;
                    wVar9.A(8);
                    iJ = O3.a.j(wVar9.f());
                    if (iJ == 0) {
                        i13 = 8;
                    } else {
                        i13 = 16;
                    }
                    wVar9.B(i13);
                    long jR5 = wVar9.r();
                    if (iJ == 0) {
                        i14 = 4;
                    } else {
                        i14 = 8;
                    }
                    wVar9.B(i14);
                    int iV8 = wVar9.v();
                    StringBuilder sb3 = new StringBuilder(3);
                    sb3.append((char) (((iV8 >> 10) & 31) + 96));
                    sb3.append((char) (((iV8 >> 5) & 31) + 96));
                    sb3.append((char) ((iV8 & 31) + 96));
                    pairCreate = Pair.create(Long.valueOf(jR5), sb3.toString());
                    b bVarL8 = aVarK6.l(1937011556);
                    bVarL8.getClass();
                    wVar2 = bVarL8.c;
                    str = (String) pairCreate.second;
                    wVar2.A(12);
                    iF = wVar2.f();
                    rVarArr = new r[iF];
                    j3 = jU;
                    i15 = 0;
                    c1155y = null;
                    i16 = 0;
                    i17 = 0;
                    while (i15 < iF) {
                        i24 = wVar2.c;
                        iF2 = wVar2.f();
                        ArrayList arrayList7 = arrayList4;
                        if (iF2 > 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        int i510 = i47;
                        str2 = "childAtomSize must be positive";
                        ve.a.p("childAtomSize must be positive", z12);
                        iF3 = wVar2.f();
                        int i511 = iF;
                        if (iF3 != 1635148593) {
                            i25 = i11;
                            arrayList5 = arrayList5;
                            pairCreate = pairCreate;
                            aVar4 = aVar4;
                            i26 = i3;
                            rVarArr = rVarArr;
                            i15 = i15;
                            i27 = iF10;
                            wVar2.A(i24 + 16);
                            wVar2.B(16);
                            iV = wVar2.v();
                            iV2 = wVar2.v();
                            wVar2.B(50);
                            i28 = wVar2.c;
                            if (iF3 == 1701733238) {
                                i29 = i24;
                                i30 = iF2;
                                pairC = c(wVar2, i29, i30);
                                if (pairC != null) {
                                    iF3 = ((Integer) pairC.first).intValue();
                                    if (dVar == null) {
                                        dVarA = null;
                                    } else {
                                        dVarA = dVar.a(((r) pairC.second).f6155b);
                                    }
                                    rVarArr[i15] = (r) pairC.second;
                                } else {
                                    dVarA = dVar;
                                }
                                wVar2.A(i28);
                            } else {
                                i29 = i24;
                                i30 = iF2;
                                dVarA = dVar;
                            }
                            if (iF3 == 1831958048) {
                                str3 = "video/mpeg";
                            } else if (iF3 == 1211250227) {
                                str3 = "video/3gpp";
                            } else {
                                str3 = null;
                            }
                            fT = 1.0f;
                            i31 = i29;
                            str = str;
                            z13 = false;
                            bArrCopyOfRange = null;
                            bVar = null;
                            str4 = null;
                            i32 = -1;
                            listOf = null;
                            while (true) {
                                if (i28 - i31 >= i30) {
                                    bVar2 = bVar;
                                    break;
                                }
                                wVar2.A(i28);
                                i34 = wVar2.c;
                                int i512 = i28;
                                iF4 = wVar2.f();
                                bVar2 = bVar;
                                if (iF4 != 0) {
                                }
                                if (iF4 > 0) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                ve.a.p(str2, z14);
                                iF5 = wVar2.f();
                                String str16 = str2;
                                if (iF5 == 1635148611) {
                                    if (str3 == null) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    ve.a.p(null, z16);
                                    wVar2.A(i34 + 8);
                                    aVarA = D4.a.a(wVar2);
                                    listOf = aVarA.f814a;
                                    i36 = aVarA.f815b;
                                    if (!z13) {
                                        fT = aVarA.f817e;
                                    }
                                    str4 = aVarA.f818f;
                                    str6 = "video/avc";
                                } else {
                                    if (iF5 == 1752589123) {
                                        if (str3 == null) {
                                            z15 = true;
                                        } else {
                                            z15 = false;
                                        }
                                        ve.a.p(null, z15);
                                        wVar2.A(i34 + 8);
                                        B5.b bVarV2 = B5.b.v(wVar2);
                                        listOf = (List) bVarV2.f320b;
                                        i36 = bVarV2.f319a;
                                        str4 = (String) bVarV2.c;
                                        str6 = "video/hevc";
                                    } else if (iF5 != 1685480259) {
                                        iF3 = iF3;
                                        iF4 = iF4;
                                        i30 = i30;
                                        bVarK = G1.b.k(wVar2);
                                        if (bVarK != null) {
                                            str4 = (String) bVarK.f2102b;
                                            str3 = "video/dolby-vision";
                                        }
                                        bVar = bVar2;
                                    } else {
                                        iF3 = iF3;
                                        iF4 = iF4;
                                        i30 = i30;
                                        bVarK = G1.b.k(wVar2);
                                        if (bVarK != null) {
                                            str4 = (String) bVarK.f2102b;
                                            str3 = "video/dolby-vision";
                                        }
                                        bVar = bVar2;
                                    }
                                    i28 = i512 + iF4;
                                    iF3 = iF3;
                                    str2 = str16;
                                    i30 = i30;
                                }
                                iF3 = iF3;
                                str3 = str6;
                                i17 = i36;
                                bVar = bVar2;
                                i28 = i512 + iF4;
                                iF3 = iF3;
                                str2 = str16;
                                i30 = i30;
                            }
                            i33 = i30;
                            if (str3 == null) {
                                i11 = i25;
                            } else {
                                C1154x c1154x15 = new C1154x();
                                c1154x15.f20934a = Integer.toString(i27);
                                c1154x15.k = str3;
                                c1154x15.f20940h = str4;
                                c1154x15.f20946p = iV;
                                c1154x15.f20947q = iV2;
                                c1154x15.f20950t = fT;
                                i11 = i25;
                                c1154x15.f20949s = i11;
                                c1154x15.f20951u = bArrCopyOfRange;
                                c1154x15.f20952v = i32;
                                c1154x15.f20943m = listOf;
                                c1154x15.f20944n = dVarA;
                                c1154x15.w = bVar2;
                                c1155y = new C1155y(c1154x15);
                            }
                        } else {
                            i25 = i11;
                            arrayList5 = arrayList5;
                            pairCreate = pairCreate;
                            aVar4 = aVar4;
                            i26 = i3;
                            rVarArr = rVarArr;
                            i15 = i15;
                            i27 = iF10;
                            wVar2.A(i24 + 16);
                            wVar2.B(16);
                            iV = wVar2.v();
                            iV2 = wVar2.v();
                            wVar2.B(50);
                            i28 = wVar2.c;
                            if (iF3 == 1701733238) {
                                i29 = i24;
                                i30 = iF2;
                                pairC = c(wVar2, i29, i30);
                                if (pairC != null) {
                                    iF3 = ((Integer) pairC.first).intValue();
                                    if (dVar == null) {
                                        dVarA = null;
                                    } else {
                                        dVarA = dVar.a(((r) pairC.second).f6155b);
                                    }
                                    rVarArr[i15] = (r) pairC.second;
                                } else {
                                    dVarA = dVar;
                                }
                                wVar2.A(i28);
                            } else {
                                i29 = i24;
                                i30 = iF2;
                                dVarA = dVar;
                            }
                            if (iF3 == 1831958048) {
                                str3 = "video/mpeg";
                            } else if (iF3 == 1211250227) {
                                str3 = "video/3gpp";
                            } else {
                                str3 = null;
                            }
                            fT = 1.0f;
                            i31 = i29;
                            str = str;
                            z13 = false;
                            bArrCopyOfRange = null;
                            bVar = null;
                            str4 = null;
                            i32 = -1;
                            listOf = null;
                            while (true) {
                                if (i28 - i31 >= i30) {
                                    bVar2 = bVar;
                                    break;
                                }
                                wVar2.A(i28);
                                i34 = wVar2.c;
                                int i513 = i28;
                                iF4 = wVar2.f();
                                bVar2 = bVar;
                                if (iF4 != 0) {
                                }
                                if (iF4 > 0) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                ve.a.p(str2, z14);
                                iF5 = wVar2.f();
                                String str17 = str2;
                                if (iF5 == 1635148611) {
                                    if (str3 == null) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    ve.a.p(null, z16);
                                    wVar2.A(i34 + 8);
                                    aVarA = D4.a.a(wVar2);
                                    listOf = aVarA.f814a;
                                    i36 = aVarA.f815b;
                                    if (!z13) {
                                        fT = aVarA.f817e;
                                    }
                                    str4 = aVarA.f818f;
                                    str6 = "video/avc";
                                } else {
                                    if (iF5 == 1752589123) {
                                        if (str3 == null) {
                                            z15 = true;
                                        } else {
                                            z15 = false;
                                        }
                                        ve.a.p(null, z15);
                                        wVar2.A(i34 + 8);
                                        B5.b bVarV3 = B5.b.v(wVar2);
                                        listOf = (List) bVarV3.f320b;
                                        i36 = bVarV3.f319a;
                                        str4 = (String) bVarV3.c;
                                        str6 = "video/hevc";
                                    } else if (iF5 != 1685480259) {
                                        iF3 = iF3;
                                        iF4 = iF4;
                                        i30 = i30;
                                        bVarK = G1.b.k(wVar2);
                                        if (bVarK != null) {
                                            str4 = (String) bVarK.f2102b;
                                            str3 = "video/dolby-vision";
                                        }
                                        bVar = bVar2;
                                    } else {
                                        iF3 = iF3;
                                        iF4 = iF4;
                                        i30 = i30;
                                        bVarK = G1.b.k(wVar2);
                                        if (bVarK != null) {
                                            str4 = (String) bVarK.f2102b;
                                            str3 = "video/dolby-vision";
                                        }
                                        bVar = bVar2;
                                    }
                                    i28 = i513 + iF4;
                                    iF3 = iF3;
                                    str2 = str17;
                                    i30 = i30;
                                }
                                iF3 = iF3;
                                str3 = str6;
                                i17 = i36;
                                bVar = bVar2;
                                i28 = i513 + iF4;
                                iF3 = iF3;
                                str2 = str17;
                                i30 = i30;
                            }
                            i33 = i30;
                            if (str3 == null) {
                                i11 = i25;
                            } else {
                                C1154x c1154x16 = new C1154x();
                                c1154x16.f20934a = Integer.toString(i27);
                                c1154x16.k = str3;
                                c1154x16.f20940h = str4;
                                c1154x16.f20946p = iV;
                                c1154x16.f20947q = iV2;
                                c1154x16.f20950t = fT;
                                i11 = i25;
                                c1154x16.f20949s = i11;
                                c1154x16.f20951u = bArrCopyOfRange;
                                c1154x16.f20952v = i32;
                                c1154x16.f20943m = listOf;
                                c1154x16.f20944n = dVarA;
                                c1154x16.w = bVar2;
                                c1155y = new C1155y(c1154x16);
                            }
                        }
                        wVar2.A(i31 + i33);
                        i15++;
                        dVar = dVar;
                        arrayList4 = arrayList7;
                        i47 = i510;
                        iF = i511;
                        rVarArr = rVarArr;
                        str = str;
                        iF10 = i27;
                        arrayList5 = arrayList5;
                        pairCreate = pairCreate;
                        aVar4 = aVar4;
                        i3 = i26;
                    }
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    pair = pairCreate;
                    i18 = i47;
                    aVar2 = aVar4;
                    i19 = i3;
                    rVarArr2 = rVarArr;
                    i20 = iF10;
                    if (z10) {
                        aVar4 = aVar2;
                        aVarK = aVar4.k(1701082227);
                        if (aVarK == null) {
                            bVarL = aVarK.l(1701606260);
                            if (bVarL == null) {
                                pairCreate2 = null;
                            } else {
                                wVar3 = bVarL.c;
                                wVar3.A(8);
                                iJ2 = O3.a.j(wVar3.f());
                                iT = wVar3.t();
                                jArr3 = new long[iT];
                                jArr4 = new long[iT];
                                while (i21 < iT) {
                                    if (iJ2 == 1) {
                                        jR3 = wVar3.u();
                                    } else {
                                        jR3 = wVar3.r();
                                    }
                                    jArr3[i21] = jR3;
                                    if (iJ2 == 1) {
                                        jF = wVar3.l();
                                    } else {
                                        jF = wVar3.f();
                                    }
                                    jArr4[i21] = jF;
                                    bArr = wVar3.f646b;
                                    int i72 = wVar3.c;
                                    i22 = i72 + 1;
                                    wVar3.c = i22;
                                    i23 = (bArr[i72] & 255) << 8;
                                    wVar3.c = i72 + 2;
                                    if (((short) ((bArr[i22] & 255) | i23)) == 1) {
                                        throw new IllegalArgumentException("Unsupported media rate.");
                                    }
                                    wVar3.B(2);
                                }
                                pairCreate2 = Pair.create(jArr3, jArr4);
                            }
                            if (pairCreate2 != null) {
                                long[] jArr6 = (long[]) pairCreate2.first;
                                jArr2 = (long[]) pairCreate2.second;
                                jArr = jArr6;
                            }
                        }
                        if (c1155y == null) {
                            qVar = null;
                        } else {
                            qVar = new q(i20, i19, ((Long) pair.first).longValue(), jR2, j3, c1155y, i16, rVarArr2, i17, jArr, jArr2);
                        }
                    } else {
                        aVar4 = aVar2;
                    }
                    jArr = null;
                    jArr2 = null;
                    if (c1155y == null) {
                        qVar = null;
                    } else {
                        qVar = new q(i20, i19, ((Long) pair.first).longValue(), jR2, j3, c1155y, i16, rVarArr2, i17, jArr, jArr2);
                    }
                }
                q qVar2 = (q) pVar2.apply(qVar);
                if (qVar2 == null) {
                    arrayList3 = arrayList2;
                } else {
                    a aVarK7 = aVar4.k(1835297121);
                    aVarK7.getClass();
                    a aVarK8 = aVarK7.k(1835626086);
                    aVarK8.getClass();
                    a aVarK9 = aVarK8.k(1937007212);
                    aVarK9.getClass();
                    t tVarD = d(qVar2, aVarK9, pVar);
                    arrayList3 = arrayList2;
                    arrayList3.add(tVarD);
                }
            }
            i47 = i18 + 1;
            aVar3 = aVar;
            arrayList5 = arrayList3;
            arrayList4 = arrayList;
        }
        return arrayList5;
    }
}
