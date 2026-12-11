package S6;

import R6.d;
import android.content.Context;
import com.th3rdwave.safeareacontext.g;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.BufferUnderflowException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends BufferedInputStream {
    public static final boolean j = p000a.a.f6898b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4681b;
    public final b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f4682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f4686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f4687i;

    public c(long j2, B5.b bVar, InputStream inputStream) throws IOException {
        int i3;
        long jL0;
        long jL1;
        char c;
        P6.a aVarC;
        super(inputStream);
        this.f4683e = 4;
        this.f4684f = 16;
        if (available() < 44) {
            throw new IOException("The input file size is less to 44, please check!");
        }
        this.f4686h = new ArrayList();
        this.f4687i = j2;
        b bVar2 = new b();
        byte b10 = 1;
        bVar2.f4675a = 1;
        int i10 = 0;
        bVar2.f4676b = false;
        bVar2.c = false;
        bVar2.f4677d = true;
        this.c = bVar2;
        int i11 = 40;
        byte[] bArr = new byte[40];
        read(bArr, 0, 40);
        if (j) {
            Locale locale = Locale.US;
            F6.b.i("PackHeader:(40)" + g.d(bArr));
        }
        int i12 = 8;
        int i13 = (((bArr[1] << 8) & 65280) | (bArr[0] & 255)) & 65535;
        this.f4680a = i13;
        if (i13 != 19783) {
            throw new IOException(String.format("not a pack file(0x%04X)", Integer.valueOf(this.f4680a)));
        }
        this.f4681b = com.facebook.imagepipeline.nativecode.b.l0(2, 0, bArr);
        System.arraycopy(bArr, 6, new byte[32], 0, 32);
        int i14 = (bArr[38] & 255) | (65280 & (bArr[39] << 8));
        int i15 = i14 & 65535;
        b bVar3 = new b();
        bVar3.f4676b = false;
        bVar3.c = false;
        bVar3.f4677d = true;
        int i16 = i14 & 15;
        bVar3.f4675a = i16;
        if (i16 == 5) {
            bVar3.f4676b = ((byte) ((i15 >> 4) & 1)) == 1;
        }
        if (i16 == 4) {
            bVar3.c = ((byte) ((i15 >> 5) & 1)) == 1;
        }
        if (i16 > 1 && i16 != 2) {
            bVar3.f4677d = ((byte) ((i15 >> 6) & 1)) == 1;
        } else {
            bVar3.f4677d = true;
        }
        bVar3.f4678e = ((byte) ((i15 >> 7) & 1)) == 1;
        bVar3.f4679f = (i15 >> 8) & 255;
        this.c = bVar3;
        if (i16 <= 1) {
            this.f4683e = 4;
        } else if (i16 <= 4) {
            this.f4683e = 32;
        } else {
            this.f4683e = 32;
            read(new byte[32], 0, 32);
            i11 = 72;
        }
        this.f4684f = this.f4683e * 4;
        B.k(new StringBuilder("bankStageSize="), this.f4684f);
        int i17 = this.f4683e;
        byte[] bArr2 = new byte[i17];
        this.f4682d = bArr2;
        read(bArr2, 0, i17);
        this.f4687i += (long) (i11 + this.f4683e);
        this.f4685g = 0;
        this.f4686h = new ArrayList();
        byte[] bArr3 = this.f4682d;
        int length = bArr3.length;
        for (byte b11 : bArr3) {
            for (int i18 = 0; i18 < 8; i18++) {
                if (((byte) (((byte) (b11 >> i18)) & 1)) == 1) {
                    this.f4685g++;
                }
            }
        }
        int i19 = this.c.f4676b ? 20 : 12;
        long j3 = (((long) this.f4685g) * ((long) i19)) + this.f4687i;
        byte[] bArr4 = this.f4682d;
        int length2 = bArr4.length;
        int i20 = 0;
        int i21 = 0;
        while (i21 < length2) {
            byte b12 = bArr4[i21];
            long j9 = j3;
            int i22 = i20;
            int i23 = i10;
            while (i23 < i12) {
                if (((byte) (((byte) (b12 >> i23)) & b10)) == b10) {
                    byte[] bArr5 = new byte[i19];
                    read(bArr5, i10, i19);
                    boolean z10 = this.c.f4676b;
                    byte b13 = b10;
                    F6.b.i("SubFileHeader: useLongAddrSize=" + z10 + ",value=" + g.d(bArr5));
                    if (z10) {
                        jL0 = com.facebook.imagepipeline.nativecode.b.m0(i10, bArr5);
                        jL1 = com.facebook.imagepipeline.nativecode.b.m0(i12, bArr5);
                        c = 16;
                    } else {
                        jL0 = com.facebook.imagepipeline.nativecode.b.l0(i10, i10, bArr5);
                        jL1 = com.facebook.imagepipeline.nativecode.b.l0(4, i10, bArr5);
                        c = '\b';
                    }
                    F6.b.i(String.format("downloadAddr=0x%x(%d), size=0x%x(%d)", Long.valueOf(jL0), Long.valueOf(jL0), Long.valueOf(jL1), Long.valueOf(jL1)));
                    boolean z11 = (bArr5[c] & 1) == b13;
                    int i24 = this.c.f4679f;
                    int i25 = this.f4684f;
                    int i26 = bVar.f319a;
                    String str = (String) bVar.f320b;
                    Context context = (Context) bVar.c;
                    a aVar = new a();
                    aVar.f4672i = -1;
                    aVar.j = -1;
                    aVar.f4673l = -1;
                    aVar.f4665a = i24;
                    aVar.f4666b = str;
                    aVar.f4667d = i22;
                    aVar.c = i22;
                    aVar.f4668e = i25;
                    long j10 = j9;
                    aVar.f4669f = j10;
                    aVar.f4670g = jL0;
                    aVar.f4671h = jL1;
                    aVar.f4674m = z11;
                    b10 = 1;
                    if (i26 == 1) {
                        i3 = 0;
                        aVarC = aVar.a(context, i24, 0);
                    } else {
                        i3 = 0;
                        aVarC = aVar.c(i24, 0);
                    }
                    if (aVarC != null) {
                        try {
                            aVarC.B();
                            aVar.f4672i = aVarC.f4093o;
                            aVar.j = aVarC.k;
                            aVar.k = aVarC.f4099u;
                            aVar.f4673l = aVarC.f4078H;
                            try {
                                aVarC.close();
                            } catch (Exception unused) {
                            }
                        } catch (BufferUnderflowException e10) {
                            F6.b.k(e10.toString());
                        }
                    }
                    F6.b.i(aVar.toString());
                    this.f4686h.add(aVar);
                    j9 = j10 + aVar.f4671h;
                } else {
                    i3 = i10;
                    length2 = length2;
                }
                i22++;
                i23++;
                bVar = bVar;
                i10 = i3;
                length2 = length2;
                bArr4 = bArr4;
                i19 = i19;
                i21 = i21;
                i12 = 8;
            }
            int i27 = i10;
            int i28 = i22;
            j3 = j9;
            i12 = 8;
            i21++;
            i20 = i28;
            i10 = i27;
        }
        close();
    }

    public static c a(long j2, B5.b bVar, InputStream inputStream) {
        c cVar = null;
        if (inputStream == null) {
            F6.b.k("InputStream can not be null");
            return null;
        }
        try {
            cVar = new c(j2, bVar, inputStream);
        } catch (IOException e10) {
            if (j) {
                F6.b.d(e10.toString());
            }
        }
        try {
            inputStream.close();
        } catch (IOException e11) {
            F6.b.k(e11.toString());
        }
        return cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x002d, code lost:
    
        if (((r6 >> r7) & 1) != 0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean n(S6.a r9, R6.d r10) {
        /*
            boolean r0 = r10.j
            r1 = 1
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r9.f()
            byte[] r10 = r10.k
            r2 = 0
            if (r10 == 0) goto L39
            int r3 = r10.length
            if (r3 > 0) goto L13
            goto L39
        L13:
            byte[] r3 = Z6.c.f6666h
            boolean r3 = java.util.Arrays.equals(r3, r10)
            if (r3 == 0) goto L1c
            goto L38
        L1c:
            int r3 = r10.length
            r4 = r2
            r5 = r4
        L1f:
            if (r4 >= r3) goto L38
            r6 = r10[r4]
            r7 = r2
        L24:
            r8 = 8
            if (r7 >= r8) goto L35
            if (r5 != r0) goto L30
            int r10 = r6 >> r7
            r10 = r10 & r1
            if (r10 == 0) goto L39
            goto L38
        L30:
            int r5 = r5 + 1
            int r7 = r7 + 1
            goto L24
        L35:
            int r4 = r4 + 1
            goto L1f
        L38:
            return r1
        L39:
            java.util.Locale r10 = java.util.Locale.US
            int r9 = r9.j
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r0 = "prohibit upgrade imageId=0x%04X"
            java.lang.String r9 = java.lang.String.format(r10, r0, r9)
            F6.b.i(r9)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: S6.c.n(S6.a, R6.d):boolean");
    }

    public static void w(a aVar, d dVar) {
        if (dVar.f4536l) {
            int iF = aVar.f();
            int[] iArr = dVar.f4537m;
            int i3 = 255;
            if (iArr != null && iArr.length > 0 && iF > 0 && iF <= iArr.length - 1) {
                i3 = iArr[iF];
            }
            aVar.c = i3;
        }
    }

    public final boolean B(a aVar) {
        return aVar.f4667d >= this.f4684f;
    }

    public final a C(int i3) {
        ArrayList arrayList = this.f4686h;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = this.f4686h;
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                a aVar = (a) obj;
                if (aVar.f4667d == i3) {
                    return aVar;
                }
            }
        }
        return null;
    }

    public final a F() {
        int i3 = this.c.f4679f;
        if (i3 != 14 && i3 != 15) {
            return C(2);
        }
        ArrayList arrayList = this.f4686h;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            a aVar = (a) obj;
            if (aVar.f4672i == 2048) {
                return aVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    /* JADX WARN: Code duplicated, block: B:14:0x003f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[ADDED_TO_REGION] */
    public final boolean J() {
        boolean z10;
        boolean z11;
        ArrayList arrayListC = c(0);
        ArrayList arrayListC2 = c(1);
        if (arrayListC.size() != 1) {
            if (arrayListC.isEmpty()) {
                z10 = true;
            }
            if (arrayListC2.size() == 1) {
                if (arrayListC2.isEmpty()) {
                    z11 = true;
                }
                return (z10 || !z11 || (z10 && z11)) ? false : true;
            }
            int i3 = ((a) arrayListC2.get(0)).b().f4497d;
            z11 = false;
            if (z10) {
            }
        }
        int i10 = ((a) arrayListC.get(0)).b().f4497d;
        z10 = false;
        if (arrayListC2.size() == 1) {
            if (arrayListC2.isEmpty()) {
                z11 = true;
            }
            if (z10) {
            }
        }
        int i11 = ((a) arrayListC2.get(0)).b().f4497d;
        z11 = false;
        if (z10) {
        }
    }

    public final ArrayList c(int i3) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f4686h;
        if (arrayList2 != null && arrayList2.size() > 0) {
            F6.b.i("getSubFileInfos:bankNumber=" + i3);
            boolean z10 = j;
            int i10 = 0;
            if (i3 == 1) {
                ArrayList arrayList3 = this.f4686h;
                int size = arrayList3.size();
                while (i10 < size) {
                    Object obj = arrayList3.get(i10);
                    i10++;
                    a aVar = (a) obj;
                    if (B(aVar)) {
                        F6.b.j("add:".concat(aVar.toString()), z10);
                        arrayList.add(aVar);
                    }
                }
            } else {
                ArrayList arrayList4 = this.f4686h;
                int size2 = arrayList4.size();
                while (i10 < size2) {
                    Object obj2 = arrayList4.get(i10);
                    i10++;
                    a aVar2 = (a) obj2;
                    if (m(aVar2)) {
                        F6.b.j("add:".concat(aVar2.toString()), z10);
                        arrayList.add(aVar2);
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList d(int i3, d dVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f4686h;
        if (arrayList2 != null && arrayList2.size() > 0) {
            F6.b.i("getSubFileInfos:bankNumber=" + i3);
            int i10 = 0;
            if (i3 == 1) {
                ArrayList arrayList3 = this.f4686h;
                int size = arrayList3.size();
                while (i10 < size) {
                    Object obj = arrayList3.get(i10);
                    i10++;
                    a aVar = (a) obj;
                    if (B(aVar)) {
                        arrayList.add(aVar);
                    } else if (aVar.e(dVar)) {
                        arrayList.add(aVar);
                    }
                }
            } else {
                ArrayList arrayList4 = this.f4686h;
                int size2 = arrayList4.size();
                while (i10 < size2) {
                    Object obj2 = arrayList4.get(i10);
                    i10++;
                    a aVar2 = (a) obj2;
                    if (m(aVar2)) {
                        arrayList.add(aVar2);
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean l(int i3) {
        return C(i3 == 1 ? 2 + this.f4684f : 2) != null;
    }

    public final boolean m(a aVar) {
        return aVar.f4667d < this.f4684f;
    }

    public final void r() {
        try {
            close();
        } catch (IOException e10) {
            F6.b.i(e10.toString());
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (j) {
            sb2.append(String.format("signature==0x%04X", Integer.valueOf(this.f4680a)));
        }
        sb2.append(this.c.toString());
        sb2.append(String.format(Locale.US, "\nsize=0x%08x(%d)", Integer.valueOf(this.f4681b), Integer.valueOf(this.f4681b)).concat(String.format(", subFileNum=%d, subFileIndicator=%s", Integer.valueOf(this.f4685g), g.d(this.f4682d))));
        return sb2.toString();
    }

    public final ArrayList v(d dVar) {
        int i3 = dVar.f4545u;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f4686h;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int i10 = 0;
            if (i3 == 1) {
                ArrayList arrayList3 = this.f4686h;
                int size = arrayList3.size();
                while (i10 < size) {
                    Object obj = arrayList3.get(i10);
                    i10++;
                    a aVar = (a) obj;
                    if (n(aVar, dVar)) {
                        w(aVar, dVar);
                        if (B(aVar)) {
                            arrayList.add(aVar);
                        } else if (aVar.e(dVar)) {
                            arrayList.add(aVar);
                        }
                    }
                }
            } else {
                ArrayList arrayList4 = this.f4686h;
                int size2 = arrayList4.size();
                while (i10 < size2) {
                    Object obj2 = arrayList4.get(i10);
                    i10++;
                    a aVar2 = (a) obj2;
                    if (n(aVar2, dVar)) {
                        w(aVar2, dVar);
                        if (m(aVar2)) {
                            arrayList.add(aVar2);
                        }
                    }
                }
            }
            if (dVar.f4536l) {
                Collections.sort(arrayList, new P0.a(1));
            }
        }
        return arrayList;
    }
}
