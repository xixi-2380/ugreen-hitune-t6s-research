package p134k4;

import C4.E;
import C4.v;
import C4.w;
import com.th3rdwave.safeareacontext.g;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p044d4.b;
import p044d4.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends g {
    public final w k = new w(0, (byte) 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final v f33734l = new v();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public E f33735m;

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    @Override // com.th3rdwave.safeareacontext.g
    public final p044d4.c v(e eVar, ByteBuffer byteBuffer) {
        int i3;
        b gVar;
        long j;
        long j2;
        long j3;
        boolean z10;
        boolean z11;
        boolean z12;
        int iV;
        int iQ;
        int iQ2;
        long jR;
        boolean z13;
        long j9;
        long j10;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        int i10;
        int i11;
        int iQ3;
        long j11;
        boolean z18;
        long j12;
        w wVar = this.k;
        v vVar = this.f33734l;
        E e10 = this.f33735m;
        if (e10 != null) {
            long j13 = eVar.f30003i;
            synchronized (e10) {
                j12 = e10.f571b;
            }
            if (j13 != j12) {
                E e11 = new E(eVar.f3877f);
                this.f33735m = e11;
                e11.a(eVar.f3877f - eVar.f30003i);
            }
        } else {
            E e12 = new E(eVar.f3877f);
            this.f33735m = e12;
            e12.a(eVar.f3877f - eVar.f30003i);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        wVar.y(iLimit, bArrArray);
        vVar.m(iLimit, bArrArray);
        vVar.q(39);
        boolean z19 = true;
        long jH = (((long) vVar.h(1)) << 32) | ((long) vVar.h(32));
        vVar.q(20);
        int iH = vVar.h(12);
        int iH2 = vVar.h(8);
        wVar.B(14);
        if (iH2 == 0) {
            i3 = 0;
            gVar = new g();
        } else if (iH2 != 255) {
            long j14 = 1;
            long jR2 = -9223372036854775807L;
            if (iH2 == 4) {
                int iQ4 = wVar.q();
                ArrayList arrayList = new ArrayList(iQ4);
                int i12 = 0;
                while (i12 < iQ4) {
                    long jR3 = wVar.r();
                    boolean z20 = (wVar.q() & 128) != 0 ? z19 : false;
                    ArrayList arrayList2 = new ArrayList();
                    if (z20) {
                        j = j14;
                        j2 = -9223372036854775807L;
                        j3 = -9223372036854775807L;
                        z10 = false;
                        z11 = false;
                        z12 = false;
                        iV = 0;
                        iQ = 0;
                        iQ2 = 0;
                    } else {
                        int iQ5 = wVar.q();
                        boolean z21 = (iQ5 & 128) != 0 ? z19 : false;
                        boolean z22 = (iQ5 & 64) != 0 ? z19 : false;
                        boolean z23 = (iQ5 & 32) != 0 ? z19 : false;
                        long jR4 = z22 ? wVar.r() : -9223372036854775807L;
                        if (!z22) {
                            int iQ6 = wVar.q();
                            ArrayList arrayList3 = new ArrayList(iQ6);
                            int i13 = 0;
                            while (i13 < iQ6) {
                                arrayList3.add(new h(wVar.q(), wVar.r()));
                                i13++;
                                j14 = j14;
                            }
                            arrayList2 = arrayList3;
                        }
                        j = j14;
                        if (z23) {
                            long jQ = wVar.q();
                            z13 = (jQ & 128) != 0;
                            jR = ((((jQ & j) << 32) | wVar.r()) * 1000) / 90;
                        } else {
                            jR = -9223372036854775807L;
                            z13 = false;
                        }
                        j3 = jR;
                        z12 = z13;
                        iV = wVar.v();
                        z10 = z21;
                        z11 = z22;
                        j2 = jR4;
                        iQ = wVar.q();
                        iQ2 = wVar.q();
                    }
                    arrayList.add(new i(jR3, z20, z10, z11, arrayList2, j2, z12, j3, iV, iQ, iQ2));
                    i12++;
                    j14 = j;
                    z19 = true;
                }
                gVar = new j(arrayList);
            } else if (iH2 == 5) {
                E e13 = this.f33735m;
                long jR5 = wVar.r();
                boolean z24 = (wVar.q() & 128) != 0;
                List list = Collections.EMPTY_LIST;
                if (z24) {
                    j9 = -9223372036854775807L;
                    j10 = -9223372036854775807L;
                    z14 = false;
                    z15 = false;
                    z16 = false;
                    z17 = false;
                    i10 = 0;
                    i11 = 0;
                    iQ3 = 0;
                } else {
                    int iQ7 = wVar.q();
                    boolean z25 = (iQ7 & 128) != 0;
                    boolean z26 = (iQ7 & 64) != 0;
                    boolean z27 = (iQ7 & 32) != 0;
                    boolean z28 = (iQ7 & 16) != 0;
                    long jA = (!z26 || z28) ? -9223372036854775807L : k.a(jH, wVar);
                    if (z26) {
                        j11 = 90;
                    } else {
                        int iQ8 = wVar.q();
                        ArrayList arrayList4 = new ArrayList(iQ8);
                        j11 = 90;
                        for (int i14 = 0; i14 < iQ8; i14++) {
                            int iQ9 = wVar.q();
                            long jA2 = !z28 ? k.a(jH, wVar) : -9223372036854775807L;
                            arrayList4.add(new d(iQ9, jA2, e13.b(jA2)));
                        }
                        list = arrayList4;
                    }
                    if (z27) {
                        long jQ2 = wVar.q();
                        z18 = (jQ2 & 128) != 0;
                        jR2 = ((((jQ2 & 1) << 32) | wVar.r()) * 1000) / j11;
                    } else {
                        z18 = false;
                    }
                    int iV2 = wVar.v();
                    int iQ10 = wVar.q();
                    iQ3 = wVar.q();
                    z17 = z18;
                    z14 = z25;
                    i10 = iV2;
                    i11 = iQ10;
                    j10 = jR2;
                    long j15 = jA;
                    z16 = z28;
                    z15 = z26;
                    j9 = j15;
                }
                gVar = new e(jR5, z24, z14, z15, z16, j9, e13.b(j9), list, z17, j10, i10, i11, iQ3);
            } else if (iH2 != 6) {
                gVar = null;
            } else {
                E e14 = this.f33735m;
                long jA3 = k.a(jH, wVar);
                gVar = new k(jA3, e14.b(jA3));
            }
            i3 = 0;
        } else {
            long jR6 = wVar.r();
            int i15 = iH - 4;
            byte[] bArr = new byte[i15];
            i3 = 0;
            wVar.e(0, i15, bArr);
            gVar = new a(jR6, bArr, jH);
        }
        if (gVar == null) {
            return new p044d4.c(new b[i3]);
        }
        b[] bVarArr = new b[1];
        bVarArr[i3] = gVar;
        return new p044d4.c(bVarArr);
    }
}
