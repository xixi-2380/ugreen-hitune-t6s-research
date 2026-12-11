package p111i4;

import C4.G;
import C4.v;
import C4.w;
import Z6.a;
import android.util.Log;
import androidx.media3.common.d;
import com.google.common.base.y;
import com.reactnativecommunity.clipboard.ClipboardModule;
import com.reactnativecommunity.webview.i;
import com.th3rdwave.safeareacontext.g;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.apache.commons.codec.CharEncoding;
import p044d4.c;
import p044d4.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i f31066l = new i(14);
    public final g k;

    public h(i iVar) {
        this.k = iVar;
    }

    public static a f0(w wVar, int i3, int i10) {
        int iW0;
        String strB;
        int iQ = wVar.q();
        String strT0 = t0(iQ);
        int i11 = i3 - 1;
        byte[] bArr = new byte[i11];
        wVar.e(0, i11, bArr);
        if (i10 == 2) {
            String strValueOf = String.valueOf(y.B(new String(bArr, 0, 3, CharEncoding.ISO_8859_1)));
            strB = strValueOf.length() != 0 ? "image/".concat(strValueOf) : new String("image/");
            if (ClipboardModule.MIMETYPE_JPG.equals(strB)) {
                strB = "image/jpeg";
            }
            iW0 = 2;
        } else {
            iW0 = w0(0, bArr);
            strB = y.B(new String(bArr, 0, iW0, CharEncoding.ISO_8859_1));
            if (strB.indexOf(47) == -1) {
                strB = strB.length() != 0 ? "image/".concat(strB) : new String("image/");
            }
        }
        int i12 = bArr[iW0 + 1] & 255;
        int i13 = iW0 + 2;
        int iV0 = v0(i13, iQ, bArr);
        String str = new String(bArr, i13, iV0 - i13, strT0);
        int iS0 = s0(iQ) + iV0;
        return new a(strB, str, i12, i11 <= iS0 ? G.f579f : Arrays.copyOfRange(bArr, iS0, i11));
    }

    public static c g0(w wVar, int i3, int i10, boolean z10, int i11, g gVar) throws Throwable {
        int i12 = wVar.c;
        int iW0 = w0(i12, wVar.f646b);
        String str = new String(wVar.f646b, i12, iW0 - i12, CharEncoding.ISO_8859_1);
        wVar.A(iW0 + 1);
        int iF = wVar.f();
        int iF2 = wVar.f();
        long jR = wVar.r();
        if (jR == 4294967295L) {
            jR = -1;
        }
        long jR2 = wVar.r();
        long j = jR2 == 4294967295L ? -1L : jR2;
        ArrayList arrayList = new ArrayList();
        int i13 = i12 + i3;
        while (wVar.c < i13) {
            i iVarJ0 = j0(i10, wVar, z10, i11, gVar);
            if (iVarJ0 != null) {
                arrayList.add(iVarJ0);
            }
        }
        return new c(str, iF, iF2, jR, j, (i[]) arrayList.toArray(new i[0]));
    }

    public static d h0(w wVar, int i3, int i10, boolean z10, int i11, g gVar) throws Throwable {
        int i12 = wVar.c;
        int iW0 = w0(i12, wVar.f646b);
        String str = new String(wVar.f646b, i12, iW0 - i12, CharEncoding.ISO_8859_1);
        wVar.A(iW0 + 1);
        int iQ = wVar.q();
        boolean z11 = (iQ & 2) != 0;
        boolean z12 = (iQ & 1) != 0;
        int iQ2 = wVar.q();
        String[] strArr = new String[iQ2];
        for (int i13 = 0; i13 < iQ2; i13++) {
            int i14 = wVar.c;
            int iW1 = w0(i14, wVar.f646b);
            strArr[i13] = new String(wVar.f646b, i14, iW1 - i14, CharEncoding.ISO_8859_1);
            wVar.A(iW1 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i15 = i12 + i3;
        while (wVar.c < i15) {
            i iVarJ0 = j0(i10, wVar, z10, i11, gVar);
            if (iVarJ0 != null) {
                arrayList.add(iVarJ0);
            }
        }
        return new d(str, z11, z12, strArr, (i[]) arrayList.toArray(new i[0]));
    }

    public static e i0(int i3, w wVar) {
        if (i3 < 4) {
            return null;
        }
        int iQ = wVar.q();
        String strT0 = t0(iQ);
        byte[] bArr = new byte[3];
        wVar.e(0, 3, bArr);
        String str = new String(bArr, 0, 3);
        int i10 = i3 - 4;
        byte[] bArr2 = new byte[i10];
        wVar.e(0, i10, bArr2);
        int iV0 = v0(0, iQ, bArr2);
        String str2 = new String(bArr2, 0, iV0, strT0);
        int iS0 = s0(iQ) + iV0;
        return new e(str, str2, n0(iS0, bArr2, strT0, v0(iS0, iQ, bArr2)));
    }

    /* JADX WARN: Code duplicated, block: B:137:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:156:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:165:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:167:0x0201  */
    /* JADX WARN: Code duplicated, block: B:172:0x020e A[Catch: all -> 0x01f9, UnsupportedEncodingException -> 0x024a, TryCatch #5 {all -> 0x01f9, blocks: (B:174:0x0220, B:177:0x024a, B:162:0x01f4, B:171:0x0209, B:172:0x020e), top: B:185:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0220 A[Catch: all -> 0x01f9, UnsupportedEncodingException -> 0x024a, TRY_LEAVE, TryCatch #5 {all -> 0x01f9, blocks: (B:174:0x0220, B:177:0x024a, B:162:0x01f4, B:171:0x0209, B:172:0x020e), top: B:185:0x0109 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9, types: [i4.i] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [C4.w] */
    /* JADX WARN: Type inference failed for: r1v12, types: [C4.w] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [C4.w] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [int] */
    public static i j0(int i3, w wVar, boolean z10, int i10, g gVar) throws Throwable {
        int iT;
        ?? r3;
        boolean z11;
        boolean z12;
        boolean z13;
        ?? r16;
        boolean z14;
        ?? r5;
        int i11;
        int i12;
        ?? r10;
        int i13;
        w wVar2;
        i bVar;
        ?? r11;
        int i14 = i3;
        int iQ = wVar.q();
        int iQ2 = wVar.q();
        int iQ3 = wVar.q();
        int iQ4 = i14 >= 3 ? wVar.q() : 0;
        if (i14 == 4) {
            iT = wVar.t();
            if (!z10) {
                iT = (((iT >> 24) & 255) << 21) | (iT & 255) | (((iT >> 8) & 255) << 7) | (((iT >> 16) & 255) << 14);
            }
        } else {
            iT = i14 == 3 ? wVar.t() : wVar.s();
        }
        int iX0 = iT;
        int iV = i14 >= 3 ? wVar.v() : 0;
        if (iQ == 0 && iQ2 == 0 && iQ3 == 0 && iQ4 == 0 && iX0 == 0 && iV == 0) {
            wVar.A(wVar.f647d);
            return null;
        }
        int i15 = wVar.c + iX0;
        if (i15 > wVar.f647d) {
            Log.w("Id3Decoder", "Frame size exceeds remaining tag data");
            wVar.A(wVar.f647d);
            return null;
        }
        if (gVar != null) {
            r3 = iQ2;
            if (!gVar.b(i14, iQ, iQ2, iQ3, iQ4)) {
                i14 = i14;
                wVar.A(i15);
                return null;
            }
        } else {
            r3 = iQ2;
        }
        i14 = i14;
        if (i14 == 3) {
            z11 = (iV & 128) != 0;
            r16 = (iV & 64) != 0;
            z14 = false;
            z13 = (iV & 32) != 0;
            z12 = z11;
        } else if (i14 == 4) {
            boolean z15 = (iV & 64) != 0;
            boolean z16 = (iV & 8) != 0;
            boolean z17 = (iV & 4) != 0;
            z14 = (iV & 2) != 0;
            z12 = (iV & 1) != 0;
            boolean z18 = z16;
            z13 = z15;
            z11 = z18;
            r16 = z17;
        } else {
            z11 = false;
            z12 = false;
            z13 = false;
            r16 = 0;
            z14 = false;
        }
        if (z11 || r16 != 0) {
            Log.w("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            wVar.A(i15);
            return null;
        }
        if (z13) {
            iX0--;
            wVar.B(1);
        }
        if (z12) {
            iX0 -= 4;
            wVar.B(4);
        }
        if (z14) {
            iX0 = x0(iX0, wVar);
        }
        try {
            try {
                try {
                    try {
                        if (iQ == 84 && r3 == 88 && iQ3 == 88 && (i14 == 2 || iQ4 == 88)) {
                            bVar = p0(iX0, wVar);
                        } else if (iQ == 84) {
                            bVar = o0(iX0, wVar, u0(i14, iQ, r3, iQ3, iQ4));
                        } else if (iQ == 87 && r3 == 88 && iQ3 == 88 && (i14 == 2 || iQ4 == 88)) {
                            bVar = r0(iX0, wVar);
                        } else {
                            if (iQ != 87) {
                                if (iQ == 80 && r3 == 82 && iQ3 == 73 && iQ4 == 86) {
                                    bVar = m0(iX0, wVar);
                                } else {
                                    r16 = 0;
                                    try {
                                        if (iQ == 71 && r3 == 69 && iQ3 == 79 && (iQ4 == 66 || i14 == 2)) {
                                            bVar = k0(iX0, wVar);
                                        } else if (i14 == 2) {
                                            if (iQ == 80 && r3 == 73 && iQ3 == 67) {
                                                bVar = f0(wVar, iX0, i14);
                                            } else if (iQ != 67 && r3 == 79 && iQ3 == 77 && (iQ4 == 77 || i14 == 2)) {
                                                bVar = i0(iX0, wVar);
                                            } else if (iQ != 67 && r3 == 72 && iQ3 == 65 && iQ4 == 80) {
                                                int i16 = iX0;
                                                i11 = iQ3;
                                                i12 = i16;
                                                r11 = r3;
                                                i13 = iQ4;
                                                try {
                                                    bVar = g0(wVar, i12, i14, z10, i10, gVar);
                                                    i14 = i3;
                                                    r3 = wVar;
                                                    r16 = r16;
                                                } catch (UnsupportedEncodingException unused) {
                                                    r3 = wVar;
                                                    Log.w("Id3Decoder", "Unsupported character encoding");
                                                    r3.A(i15);
                                                    return r16;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    r5 = wVar;
                                                    r5.A(i15);
                                                    throw th;
                                                }
                                            } else {
                                                int i17 = iX0;
                                                i11 = iQ3;
                                                i12 = i17;
                                                r10 = r3;
                                                i13 = iQ4;
                                                if (iQ != 67 && r10 == 84 && i11 == 79 && i13 == 67) {
                                                    i14 = i3;
                                                    w wVar3 = wVar;
                                                    bVar = h0(wVar3, i12, i14, z10, i10, gVar);
                                                    r3 = wVar3;
                                                    r11 = r10;
                                                    r16 = r16;
                                                } else {
                                                    i14 = i3;
                                                    wVar2 = wVar;
                                                    if (iQ != 77 && r10 == 76 && i11 == 76 && i13 == 84) {
                                                        bVar = l0(i12, wVar2);
                                                    } else {
                                                        String strU0 = u0(i14, iQ, r10 == true ? 1 : 0, i11, i13);
                                                        byte[] bArr = new byte[i12];
                                                        wVar2.e(0, i12, bArr);
                                                        bVar = new b(strU0, bArr);
                                                        r3 = wVar2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    }
                                                }
                                            }
                                        } else if (iQ == 65 && r3 == 80 && iQ3 == 73 && iQ4 == 67) {
                                            bVar = f0(wVar, iX0, i14);
                                        } else {
                                            if (iQ != 67) {
                                            }
                                            if (iQ != 67) {
                                                int i18 = iX0;
                                                i11 = iQ3;
                                                i12 = i18;
                                                r10 = r3;
                                                i13 = iQ4;
                                                if (iQ != 67) {
                                                    i14 = i3;
                                                    wVar2 = wVar;
                                                    if (iQ != 77) {
                                                        String strU1 = u0(i14, iQ, r10 == true ? 1 : 0, i11, i13);
                                                        byte[] bArr2 = new byte[i12];
                                                        wVar2.e(0, i12, bArr2);
                                                        bVar = new b(strU1, bArr2);
                                                        r3 = wVar2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    } else {
                                                        String strU2 = u0(i14, iQ, r10 == true ? 1 : 0, i11, i13);
                                                        byte[] bArr3 = new byte[i12];
                                                        wVar2.e(0, i12, bArr3);
                                                        bVar = new b(strU2, bArr3);
                                                        r3 = wVar2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    }
                                                } else {
                                                    i14 = i3;
                                                    wVar2 = wVar;
                                                    if (iQ != 77) {
                                                        String strU3 = u0(i14, iQ, r10 == true ? 1 : 0, i11, i13);
                                                        byte[] bArr4 = new byte[i12];
                                                        wVar2.e(0, i12, bArr4);
                                                        bVar = new b(strU3, bArr4);
                                                        r3 = wVar2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    } else {
                                                        String strU4 = u0(i14, iQ, r10 == true ? 1 : 0, i11, i13);
                                                        byte[] bArr5 = new byte[i12];
                                                        wVar2.e(0, i12, bArr5);
                                                        bVar = new b(strU4, bArr5);
                                                        r3 = wVar2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    }
                                                }
                                            } else {
                                                int i19 = iX0;
                                                i11 = iQ3;
                                                i12 = i19;
                                                r10 = r3;
                                                i13 = iQ4;
                                                if (iQ != 67) {
                                                    i14 = i3;
                                                    wVar2 = wVar;
                                                    if (iQ != 77) {
                                                        String strU5 = u0(i14, iQ, r10 == true ? 1 : 0, i11, i13);
                                                        byte[] bArr6 = new byte[i12];
                                                        wVar2.e(0, i12, bArr6);
                                                        bVar = new b(strU5, bArr6);
                                                        r3 = wVar2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    } else {
                                                        String strU6 = u0(i14, iQ, r10 == true ? 1 : 0, i11, i13);
                                                        byte[] bArr7 = new byte[i12];
                                                        wVar2.e(0, i12, bArr7);
                                                        bVar = new b(strU6, bArr7);
                                                        r3 = wVar2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    }
                                                } else {
                                                    i14 = i3;
                                                    wVar2 = wVar;
                                                    if (iQ != 77) {
                                                        String strU7 = u0(i14, iQ, r10 == true ? 1 : 0, i11, i13);
                                                        byte[] bArr8 = new byte[i12];
                                                        wVar2.e(0, i12, bArr8);
                                                        bVar = new b(strU7, bArr8);
                                                        r3 = wVar2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    } else {
                                                        String strU8 = u0(i14, iQ, r10 == true ? 1 : 0, i11, i13);
                                                        byte[] bArr9 = new byte[i12];
                                                        wVar2.e(0, i12, bArr9);
                                                        bVar = new b(strU8, bArr9);
                                                        r3 = wVar2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    }
                                                }
                                            }
                                        }
                                        int i20 = iX0;
                                        i11 = iQ3;
                                        i12 = i20;
                                        r11 = r3;
                                        i13 = iQ4;
                                        r3 = wVar;
                                        r16 = r16;
                                    } catch (UnsupportedEncodingException unused2) {
                                        r3 = wVar;
                                    }
                                }
                                if (bVar == null) {
                                    r3 = wVar2;
                                    r11 = r10;
                                    r16 = r16;
                                    String strU9 = u0(i14, iQ, r11, i11, i13);
                                    StringBuilder sb2 = new StringBuilder(strU9.length() + 50);
                                    sb2.append("Failed to decode frame: id=");
                                    sb2.append(strU9);
                                    sb2.append(", frameSize=");
                                    sb2.append(i12);
                                    Log.w("Id3Decoder", sb2.toString());
                                }
                                r3 = wVar2;
                                r11 = r10;
                                r16 = r16;
                                r3.A(i15);
                                return bVar;
                            }
                            bVar = q0(iX0, wVar, u0(i14, iQ, r3, iQ3, iQ4));
                        }
                        int i21 = iX0;
                        i11 = iQ3;
                        i12 = i21;
                        r11 = r3;
                        i13 = iQ4;
                        r3 = wVar;
                        r16 = 0;
                        if (bVar == null) {
                            r3 = wVar2;
                            r11 = r10;
                            r16 = r16;
                            String strU10 = u0(i14, iQ, r11, i11, i13);
                            StringBuilder sb3 = new StringBuilder(strU10.length() + 50);
                            sb3.append("Failed to decode frame: id=");
                            sb3.append(strU10);
                            sb3.append(", frameSize=");
                            sb3.append(i12);
                            Log.w("Id3Decoder", sb3.toString());
                        }
                        r3 = wVar2;
                        r11 = r10;
                        r16 = r16;
                        r3.A(i15);
                        return bVar;
                    } catch (Throwable th2) {
                        th = th2;
                        r5 = wVar;
                    }
                } catch (UnsupportedEncodingException unused3) {
                    r3 = wVar;
                    r16 = 0;
                }
            } catch (Throwable th3) {
                th = th3;
                r5 = r3;
            }
        } catch (UnsupportedEncodingException unused4) {
        }
    }

    public static f k0(int i3, w wVar) {
        int iQ = wVar.q();
        String strT0 = t0(iQ);
        int i10 = i3 - 1;
        byte[] bArr = new byte[i10];
        wVar.e(0, i10, bArr);
        int iW0 = w0(0, bArr);
        String str = new String(bArr, 0, iW0, CharEncoding.ISO_8859_1);
        int i11 = iW0 + 1;
        int iV0 = v0(i11, iQ, bArr);
        String strN0 = n0(i11, bArr, strT0, iV0);
        int iS0 = s0(iQ) + iV0;
        int iV1 = v0(iS0, iQ, bArr);
        String strN1 = n0(iS0, bArr, strT0, iV1);
        int iS1 = s0(iQ) + iV1;
        return new f(str, strN0, strN1, i10 <= iS1 ? G.f579f : Arrays.copyOfRange(bArr, iS1, i10));
    }

    public static k l0(int i3, w wVar) {
        int iV = wVar.v();
        int iS = wVar.s();
        int iS2 = wVar.s();
        int iQ = wVar.q();
        int iQ2 = wVar.q();
        v vVar = new v();
        vVar.m(wVar.f647d, wVar.f646b);
        vVar.n(wVar.c * 8);
        int i10 = ((i3 - 10) * 8) / (iQ + iQ2);
        int[] iArr = new int[i10];
        int[] iArr2 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iH = vVar.h(iQ);
            int iH2 = vVar.h(iQ2);
            iArr[i11] = iH;
            iArr2[i11] = iH2;
        }
        return new k(iV, iS, iArr, iArr2, iS2);
    }

    public static l m0(int i3, w wVar) {
        byte[] bArr = new byte[i3];
        wVar.e(0, i3, bArr);
        int iW0 = w0(0, bArr);
        String str = new String(bArr, 0, iW0, CharEncoding.ISO_8859_1);
        int i10 = iW0 + 1;
        return new l(str, i3 <= i10 ? G.f579f : Arrays.copyOfRange(bArr, i10, i3));
    }

    public static String n0(int i3, byte[] bArr, String str, int i10) {
        return (i10 <= i3 || i10 > bArr.length) ? "" : new String(bArr, i3, i10 - i3, str);
    }

    public static m o0(int i3, w wVar, String str) {
        if (i3 < 1) {
            return null;
        }
        int iQ = wVar.q();
        String strT0 = t0(iQ);
        int i10 = i3 - 1;
        byte[] bArr = new byte[i10];
        wVar.e(0, i10, bArr);
        return new m(str, null, new String(bArr, 0, v0(0, iQ, bArr), strT0));
    }

    public static m p0(int i3, w wVar) {
        if (i3 < 1) {
            return null;
        }
        int iQ = wVar.q();
        String strT0 = t0(iQ);
        int i10 = i3 - 1;
        byte[] bArr = new byte[i10];
        wVar.e(0, i10, bArr);
        int iV0 = v0(0, iQ, bArr);
        String str = new String(bArr, 0, iV0, strT0);
        int iS0 = s0(iQ) + iV0;
        return new m("TXXX", str, n0(iS0, bArr, strT0, v0(iS0, iQ, bArr)));
    }

    public static n q0(int i3, w wVar, String str) {
        byte[] bArr = new byte[i3];
        wVar.e(0, i3, bArr);
        return new n(str, null, new String(bArr, 0, w0(0, bArr), CharEncoding.ISO_8859_1));
    }

    public static n r0(int i3, w wVar) {
        if (i3 < 1) {
            return null;
        }
        int iQ = wVar.q();
        String strT0 = t0(iQ);
        int i10 = i3 - 1;
        byte[] bArr = new byte[i10];
        wVar.e(0, i10, bArr);
        int iV0 = v0(0, iQ, bArr);
        String str = new String(bArr, 0, iV0, strT0);
        int iS0 = s0(iQ) + iV0;
        return new n("WXXX", str, n0(iS0, bArr, CharEncoding.ISO_8859_1, w0(iS0, bArr)));
    }

    public static int s0(int i3) {
        return (i3 == 0 || i3 == 3) ? 1 : 2;
    }

    public static String t0(int i3) {
        if (i3 == 1) {
            return CharEncoding.UTF_16;
        }
        if (i3 != 2) {
            return i3 != 3 ? CharEncoding.ISO_8859_1 : "UTF-8";
        }
        return CharEncoding.UTF_16BE;
    }

    public static String u0(int i3, int i10, int i11, int i12, int i13) {
        return i3 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
    }

    public static int v0(int i3, int i10, byte[] bArr) {
        int iW0 = w0(i3, bArr);
        if (i10 == 0 || i10 == 3) {
            return iW0;
        }
        while (iW0 < bArr.length - 1) {
            if (iW0 % 2 == 0 && bArr[iW0 + 1] == 0) {
                return iW0;
            }
            iW0 = w0(iW0 + 1, bArr);
        }
        return bArr.length;
    }

    public static int w0(int i3, byte[] bArr) {
        while (i3 < bArr.length) {
            if (bArr[i3] == 0) {
                return i3;
            }
            i3++;
        }
        return bArr.length;
    }

    public static int x0(int i3, w wVar) {
        byte[] bArr = wVar.f646b;
        int i10 = wVar.c;
        int i11 = i10;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= i10 + i3) {
                return i3;
            }
            if ((bArr[i11] & 255) == 255 && bArr[i12] == 0) {
                System.arraycopy(bArr, i11 + 2, bArr, i12, (i3 - (i11 - i10)) - 2);
                i3--;
            }
            i11 = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007a A[PHI: r3
  0x007a: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0087, B:33:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean y0(w wVar, int i3, int i10, boolean z10) {
        int iS;
        long jS;
        int iV;
        int i11;
        int i12 = wVar.c;
        while (true) {
            try {
                boolean z11 = true;
                if (wVar.b() < i10) {
                    wVar.A(i12);
                    return true;
                }
                if (i3 >= 3) {
                    iS = wVar.f();
                    jS = wVar.r();
                    iV = wVar.v();
                } else {
                    iS = wVar.s();
                    jS = wVar.s();
                    iV = 0;
                }
                if (iS == 0 && jS == 0 && iV == 0) {
                    wVar.A(i12);
                    return true;
                }
                if (i3 == 4 && !z10) {
                    if ((8421504 & jS) != 0) {
                        wVar.A(i12);
                        return false;
                    }
                    jS = (((jS >> 24) & 255) << 21) | (jS & 255) | (((jS >> 8) & 255) << 7) | (((jS >> 16) & 255) << 14);
                }
                if (i3 == 4) {
                    i11 = (iV & 64) != 0 ? 1 : 0;
                    if ((iV & 1) == 0) {
                        z11 = false;
                    }
                } else if (i3 == 3) {
                    i11 = (iV & 32) != 0 ? 1 : 0;
                    if ((iV & 128) == 0) {
                        z11 = false;
                    }
                } else {
                    i11 = 0;
                    z11 = false;
                }
                if (z11) {
                    i11 += 4;
                }
                if (jS < i11) {
                    wVar.A(i12);
                    return false;
                }
                if (wVar.b() < jS) {
                    wVar.A(i12);
                    return false;
                }
                wVar.B((int) jS);
            } catch (Throwable th) {
                wVar.A(i12);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00de  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8 A[SYNTHETIC] */
    public final c e0(int i3, byte[] bArr) {
        boolean z10;
        a aVar;
        int i10;
        int i11;
        int iX0;
        i iVarJ0;
        ArrayList arrayList = new ArrayList();
        w wVar = new w(bArr, i3);
        boolean z11 = false;
        if (wVar.b() < 10) {
            Log.w("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iS = wVar.s();
            if (iS == 4801587) {
                int iQ = wVar.q();
                wVar.B(1);
                int iQ2 = wVar.q();
                int iP = wVar.p();
                if (iQ != 2) {
                    if (iQ == 3) {
                        if ((iQ2 & 64) != 0) {
                            int iF = wVar.f();
                            wVar.B(iF);
                            iP -= iF + 4;
                        }
                    } else if (iQ == 4) {
                        if ((iQ2 & 64) != 0) {
                            int iP2 = wVar.p();
                            wVar.B(iP2 - 4);
                            iP -= iP2;
                        }
                        if ((iQ2 & 16) != 0) {
                            iP -= 10;
                        }
                    } else {
                        d.t(57, iQ, "Skipped ID3 tag with unsupported majorVersion=", "Id3Decoder");
                    }
                    if (iQ < 4) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    aVar = new a(iQ, z10, iP);
                } else if ((iQ2 & 64) != 0) {
                    Log.w("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iQ < 4 || (iQ2 & 128) == 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    aVar = new a(iQ, z10, iP);
                }
                if (aVar == null) {
                    return null;
                }
                i10 = aVar.c;
                int i12 = wVar.c;
                i11 = i10 == 2 ? 6 : 10;
                iX0 = aVar.f6651d;
                if (aVar.f6650b) {
                    iX0 = x0(iX0, wVar);
                }
                wVar.z(i12 + iX0);
                if (!y0(wVar, i10, i11, false)) {
                    if (i10 == 4 || !y0(wVar, 4, i11, true)) {
                        d.t(56, i10, "Failed to validate ID3 tag with majorVersion=", "Id3Decoder");
                        return null;
                    }
                    z11 = true;
                }
                while (wVar.b() >= i11) {
                    iVarJ0 = j0(i10, wVar, z11, i11, this.k);
                    if (iVarJ0 != null) {
                        arrayList.add(iVarJ0);
                    }
                }
                return new c(arrayList);
            }
            String str = String.format("%06X", Integer.valueOf(iS));
            Log.w("Id3Decoder", str.length() != 0 ? "Unexpected first three bytes of ID3 tag header: 0x".concat(str) : new String("Unexpected first three bytes of ID3 tag header: 0x"));
        }
        aVar = null;
        if (aVar == null) {
            return null;
        }
        i10 = aVar.c;
        int i13 = wVar.c;
        if (i10 == 2) {
        }
        iX0 = aVar.f6651d;
        if (aVar.f6650b) {
            iX0 = x0(iX0, wVar);
        }
        wVar.z(i13 + iX0);
        if (!y0(wVar, i10, i11, false)) {
            if (i10 == 4) {
            }
            d.t(56, i10, "Failed to validate ID3 tag with majorVersion=", "Id3Decoder");
            return null;
        }
        while (wVar.b() >= i11) {
            iVarJ0 = j0(i10, wVar, z11, i11, this.k);
            if (iVarJ0 != null) {
                arrayList.add(iVarJ0);
            }
        }
        return new c(arrayList);
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final c v(e eVar, ByteBuffer byteBuffer) {
        return e0(byteBuffer.limit(), byteBuffer.array());
    }
}
