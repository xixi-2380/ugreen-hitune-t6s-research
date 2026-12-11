package org.bouncycastle.pqc.crypto.lms;

import com.swmansion.rnscreens.Y;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.pqc.crypto.ExhaustedPrivateKeyException;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36580b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f36581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f36582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f36583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f36584g;

    public b(int i3, ArrayList arrayList, ArrayList arrayList2, long j, long j2, boolean z10) {
        super(true);
        this.f36584g = 0L;
        this.f36580b = i3;
        this.f36581d = Collections.unmodifiableList(arrayList);
        this.f36582e = Collections.unmodifiableList(arrayList2);
        this.f36584g = j;
        this.f36583f = j2;
        this.c = z10;
    }

    public static b a(Object obj) {
        Throwable th;
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            if (dataInputStream.readInt() != 0) {
                throw new IllegalStateException("unknown version for hss private key");
            }
            int i3 = dataInputStream.readInt();
            long j = dataInputStream.readLong();
            long j2 = dataInputStream.readLong();
            boolean z10 = dataInputStream.readBoolean();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i10 = 0; i10 < i3; i10++) {
                arrayList.add(h.e(obj));
            }
            for (int i11 = 0; i11 < i3 - 1; i11++) {
                arrayList2.add(j.a(obj));
            }
            return new b(i3, arrayList, arrayList2, j, j2, z10);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return a(kotlin.reflect.full.a.P((InputStream) obj));
            }
            throw new IllegalArgumentException(androidx.media3.common.d.f(obj, "cannot parse "));
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                b bVarA = a(dataInputStream3);
                dataInputStream3.close();
                return bVarA;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 == null) {
                    throw th;
                }
                dataInputStream2.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x022e A[EDGE_INSN: B:116:0x022e->B:53:0x022e BREAK  A[LOOP:3: B:50:0x0205->B:52:0x020f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0180 A[LOOP:2: B:47:0x017e->B:48:0x0180, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x020f A[LOOP:3: B:50:0x0205->B:52:0x020f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0266 A[LOOP:4: B:56:0x025e->B:58:0x0266, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0276  */
    /* JADX WARN: Code duplicated, block: B:63:0x0289  */
    /* JADX WARN: Code duplicated, block: B:64:0x028b  */
    /* JADX WARN: Code duplicated, block: B:67:0x02a7 A[LOOP:6: B:66:0x02a5->B:67:0x02a7, LOOP_END] */
    public final void b() {
        List list;
        long j;
        boolean z10;
        int i3;
        int i10;
        int i11;
        byte[][] bArr;
        int i12;
        byte[] bArr2;
        int i13;
        int i14;
        byte[] bArr3;
        org.bouncycastle.crypto.d dVarA;
        androidx.compose.runtime.snapshots.j jVar;
        int i15;
        int i16;
        int i17;
        int i18;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] byteArray;
        int i19;
        boolean z11;
        int i20;
        boolean z12;
        int i21;
        int i22;
        synchronized (this) {
            list = this.f36581d;
        }
        int size = list.size();
        long[] jArr = new long[size];
        synchronized (this) {
            j = this.f36584g;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            int i23 = ((h) list.get(size2)).c.f36619b;
            jArr[size2] = ((long) ((1 << i23) - 1)) & j;
            j >>>= i23;
        }
        h[] hVarArr = (h[]) list.toArray(new h[list.size()]);
        List list2 = this.f36582e;
        j[] jVarArr = (j[]) list2.toArray(new j[list2.size()]);
        h hVar = (h) this.f36581d.get(0);
        long jD = hVarArr[0].d() - 1;
        long j2 = jArr[0];
        if (jD != j2) {
            hVarArr[0] = p000a.a.H(hVar.c, hVar.f36600d, (int) j2, org.bouncycastle.util.d.b(hVar.f36599b), org.bouncycastle.util.d.b(hVar.f36602f));
            z10 = true;
        } else {
            z10 = false;
        }
        int i24 = 1;
        while (i24 < size) {
            int i25 = i24 - 1;
            h hVar2 = hVarArr[i25];
            byte[] bArr4 = new byte[16];
            byte[] bArr5 = new byte[32];
            androidx.compose.runtime.snapshots.j jVar2 = new androidx.compose.runtime.snapshots.j(org.bouncycastle.util.d.b(hVar2.f36599b), org.bouncycastle.util.d.b(hVar2.f36602f), a.a(hVar2.f36600d.f36593e));
            int i26 = i24;
            jVar2.f10928a = (int) jArr[i25];
            jVar2.f10929b = -2;
            jVar2.b(0, bArr5, true);
            byte[] bArr6 = new byte[32];
            jVar2.b(0, bArr6, false);
            System.arraycopy(bArr6, 0, bArr4, 0, 16);
            boolean z13 = i26 >= size + (-1) ? jArr[i26] == ((long) hVarArr[i26].d()) : jArr[i26] == ((long) (hVarArr[i26].d() - 1));
            if (Arrays.equals(bArr4, org.bouncycastle.util.d.b(hVarArr[i26].f36599b)) && Arrays.equals(bArr5, org.bouncycastle.util.d.b(hVarArr[i26].f36602f))) {
                if (!z13) {
                    hVarArr[i26] = p000a.a.H(((h) list.get(i26)).c, ((h) list.get(i26)).f36600d, (int) jArr[i26], bArr4, bArr5);
                    z10 = true;
                }
                z11 = true;
            } else {
                h hVarH = p000a.a.H(((h) list.get(i26)).c, ((h) list.get(i26)).f36600d, (int) jArr[i26], bArr4, bArr5);
                hVarArr[i26] = hVarH;
                h hVar3 = hVarArr[i25];
                byte[] bArrB = hVarH.f().b();
                int i27 = hVar3.c.f36619b;
                int iD = hVar3.d();
                try {
                    synchronized (hVar3) {
                        i3 = hVar3.j;
                        if (i3 >= hVar3.f36601e) {
                            throw new ExhaustedPrivateKeyException("ots private key exhausted");
                        }
                        d dVar = hVar3.f36600d;
                        byte[] bArr7 = hVar3.f36599b;
                        byte[] bArr8 = hVar3.f36602f;
                        synchronized (hVar3) {
                            list = list;
                            i10 = 1;
                            hVar3.j++;
                        }
                        i11 = (1 << i27) + iD;
                        bArr = new byte[i27][];
                        i12 = 0;
                        while (i12 < i27) {
                            int i28 = i12;
                            bArr[i28] = hVar3.b((i11 / (i10 << i12)) ^ 1);
                            i12 = i28 + 1;
                            i10 = 1;
                        }
                        k kVar = hVar3.c;
                        byte[] bArr9 = new byte[32];
                        size = size;
                        androidx.compose.runtime.snapshots.j jVar3 = new androidx.compose.runtime.snapshots.j(bArr7, bArr8, a.a(dVar.f36593e));
                        jVar3.f10928a = i3;
                        jVar3.f10929b = -3;
                        jVar3.b(0, bArr9, false);
                        org.bouncycastle.crypto.d dVarA2 = a.a(dVar.f36593e);
                        jArr = jArr;
                        dVarA2.update(bArr7, 0, bArr7.length);
                        p000a.b.T(i3, dVarA2);
                        dVarA2.a((byte) 16777089);
                        dVarA2.a((byte) (-32383));
                        dVarA2.update(bArr9, 0, 32);
                        dVarA2.update(bArrB, 0, bArrB.length);
                        bArr2 = new byte[34];
                        dVarA2.d(0, bArr2);
                        i13 = dVar.c;
                        i14 = dVar.f36591b;
                        bArr3 = new byte[i13 * 32];
                        dVarA = a.a(dVar.f36593e);
                        hVarArr = hVarArr;
                        jVarArr = jVarArr;
                        jVar = new androidx.compose.runtime.snapshots.j(bArr7, bArr8, a.a(dVar.f36593e));
                        jVar.f10928a = i3;
                        i15 = (1 << i14) - 1;
                        i16 = 0;
                        i17 = 0;
                        while (true) {
                            i18 = i15;
                            if (i16 < 256 / i14) {
                                break;
                            }
                            i17 = (i17 + i18) - ((bArr2[(i16 * i14) / 8] >>> (((~i16) & ((8 / i14) - 1)) * i14)) & i18);
                            i16++;
                            i15 = i18;
                        }
                        int i29 = i17 << dVar.f36592d;
                        bArr2[32] = (byte) ((i29 >>> 8) & 255);
                        bArr2[33] = (byte) i29;
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        byteArrayOutputStream.write(bArr7);
                        byteArrayOutputStream.write((byte) (i3 >>> 24));
                        byteArrayOutputStream.write((byte) (i3 >>> 16));
                        byteArrayOutputStream.write((byte) (i3 >>> 8));
                        byteArrayOutputStream.write((byte) i3);
                        while (byteArrayOutputStream.size() < 55) {
                            byteArrayOutputStream.write(0);
                        }
                        byteArray = byteArrayOutputStream.toByteArray();
                        jVar.f10929b = 0;
                        i19 = 0;
                        while (i19 < i13) {
                            short s10 = (short) i19;
                            i20 = i13;
                            byteArray[20] = (byte) (s10 >>> 8);
                            byteArray[21] = (byte) s10;
                            if (i19 < i20 - 1) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            jVar.b(23, byteArray, z12);
                            i22 = 0;
                            for (i21 = (bArr2[(i19 * i14) / 8] >>> (((~i19) & ((8 / i14) - 1)) * i14)) & i18; i22 < i21; i21 = i21) {
                                byteArray[22] = (byte) i22;
                                dVarA.update(byteArray, 0, 55);
                                dVarA.d(23, byteArray);
                                i22++;
                                jVar = jVar;
                            }
                            System.arraycopy(byteArray, 23, bArr3, 32 * i19, 32);
                            i19++;
                            jVar = jVar;
                            i13 = i20;
                        }
                        z11 = true;
                        jVarArr[i25] = new j(i3, new e(dVar, bArr9, bArr3), kVar, bArr);
                        z10 = true;
                    }
                    byteArrayOutputStream.write(bArr7);
                    byteArrayOutputStream.write((byte) (i3 >>> 24));
                    byteArrayOutputStream.write((byte) (i3 >>> 16));
                    byteArrayOutputStream.write((byte) (i3 >>> 8));
                    byteArrayOutputStream.write((byte) i3);
                    while (byteArrayOutputStream.size() < 55) {
                        byteArrayOutputStream.write(0);
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                    jVar.f10929b = 0;
                    i19 = 0;
                    while (i19 < i13) {
                        short s11 = (short) i19;
                        i20 = i13;
                        byteArray[20] = (byte) (s11 >>> 8);
                        byteArray[21] = (byte) s11;
                        if (i19 < i20 - 1) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        jVar.b(23, byteArray, z12);
                        i22 = 0;
                        while (i22 < i21) {
                            byteArray[22] = (byte) i22;
                            dVarA.update(byteArray, 0, 55);
                            dVarA.d(23, byteArray);
                            i22++;
                            jVar = jVar;
                        }
                        System.arraycopy(byteArray, 23, bArr3, 32 * i19, 32);
                        i19++;
                        jVar = jVar;
                        i13 = i20;
                    }
                    z11 = true;
                    jVarArr[i25] = new j(i3, new e(dVar, bArr9, bArr3), kVar, bArr);
                    z10 = true;
                } catch (Exception e10) {
                    throw new RuntimeException(e10.getMessage(), e10);
                }
                i11 = (1 << i27) + iD;
                bArr = new byte[i27][];
                i12 = 0;
                while (i12 < i27) {
                    int i210 = i12;
                    bArr[i210] = hVar3.b((i11 / (i10 << i12)) ^ 1);
                    i12 = i210 + 1;
                    i10 = 1;
                }
                k kVar2 = hVar3.c;
                byte[] bArr10 = new byte[32];
                size = size;
                androidx.compose.runtime.snapshots.j jVar4 = new androidx.compose.runtime.snapshots.j(bArr7, bArr8, a.a(dVar.f36593e));
                jVar4.f10928a = i3;
                jVar4.f10929b = -3;
                jVar4.b(0, bArr10, false);
                org.bouncycastle.crypto.d dVarA3 = a.a(dVar.f36593e);
                jArr = jArr;
                dVarA3.update(bArr7, 0, bArr7.length);
                p000a.b.T(i3, dVarA3);
                dVarA3.a((byte) 16777089);
                dVarA3.a((byte) (-32383));
                dVarA3.update(bArr10, 0, 32);
                dVarA3.update(bArrB, 0, bArrB.length);
                bArr2 = new byte[34];
                dVarA3.d(0, bArr2);
                i13 = dVar.c;
                i14 = dVar.f36591b;
                bArr3 = new byte[i13 * 32];
                dVarA = a.a(dVar.f36593e);
                hVarArr = hVarArr;
                jVarArr = jVarArr;
                jVar = new androidx.compose.runtime.snapshots.j(bArr7, bArr8, a.a(dVar.f36593e));
                jVar.f10928a = i3;
                i15 = (1 << i14) - 1;
                i16 = 0;
                i17 = 0;
                while (true) {
                    i18 = i15;
                    if (i16 < 256 / i14) {
                        break;
                        break;
                    }
                    i17 = (i17 + i18) - ((bArr2[(i16 * i14) / 8] >>> (((~i16) & ((8 / i14) - 1)) * i14)) & i18);
                    i16++;
                    i15 = i18;
                }
                int i211 = i17 << dVar.f36592d;
                bArr2[32] = (byte) ((i211 >>> 8) & 255);
                bArr2[33] = (byte) i211;
                byteArrayOutputStream = new ByteArrayOutputStream();
            }
            i24 = i26 + 1;
            jArr = jArr;
            list = list;
            size = size;
            hVarArr = hVarArr;
            jVarArr = jVarArr;
        }
        h[] hVarArr2 = hVarArr;
        j[] jVarArr2 = jVarArr;
        if (z10) {
            synchronized (this) {
                this.f36581d = Collections.unmodifiableList(Arrays.asList(hVarArr2));
                this.f36582e = Collections.unmodifiableList(Arrays.asList(jVarArr2));
            }
        }
    }

    public final Object clone() {
        try {
            return a(getEncoded());
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f36580b == bVar.f36580b && this.c == bVar.c && this.f36583f == bVar.f36583f && this.f36584g == bVar.f36584g && this.f36581d.equals(bVar.f36581d)) {
            return this.f36582e.equals(bVar.f36582e);
        }
        return false;
    }

    @Override // org.bouncycastle.util.c
    public final synchronized byte[] getEncoded() {
        Y y6;
        try {
            y6 = new Y(22);
            y6.j(0);
            y6.j(this.f36580b);
            long j = this.f36584g;
            y6.j((int) (j >>> 32));
            y6.j((int) j);
            long j2 = this.f36583f;
            y6.j((int) (j2 >>> 32));
            y6.j((int) j2);
            ((ByteArrayOutputStream) y6.f26121b).write(this.c ? 1 : 0);
            Iterator it = this.f36581d.iterator();
            while (it.hasNext()) {
                y6.a((h) it.next());
            }
            Iterator it2 = this.f36582e.iterator();
            while (it2.hasNext()) {
                y6.a((j) it2.next());
            }
        } catch (Throwable th) {
            throw th;
        }
        return ((ByteArrayOutputStream) y6.f26121b).toByteArray();
    }

    public final int hashCode() {
        int iHashCode = (this.f36582e.hashCode() + ((this.f36581d.hashCode() + (((this.f36580b * 31) + (this.c ? 1 : 0)) * 31)) * 31)) * 31;
        long j = this.f36583f;
        int i3 = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f36584g;
        return i3 + ((int) (j2 ^ (j2 >>> 32)));
    }
}
