package p017b4;

import C4.AbstractC0166a;
import C4.G;
import C4.w;
import R3.g;
import R3.j;
import R3.k;
import R3.l;
import R3.m;
import R3.v;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;
import p195p6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f13859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v f13860b;
    public b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f13862e;

    @Override // R3.j
    public final void a(l lVar) {
        this.f13859a = lVar;
        this.f13860b = lVar.n(0, 1);
        lVar.k();
    }

    @Override // R3.j
    public final void b(long j, long j2) {
        b bVar = this.c;
        if (bVar != null) {
            bVar.c(j2);
        }
    }

    @Override // R3.j
    public final boolean g(k kVar) {
        return a.z(kVar) != null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // R3.j
    public final int h(k kVar, m mVar) throws ParserException, EOFException, InterruptedIOException {
        int iL;
        int i3;
        AbstractC0166a.j(this.f13860b);
        int i10 = G.f575a;
        if (this.c == null) {
            e eVarZ = a.z(kVar);
            if (eVarZ == null) {
                throw ParserException.createForMalformedContainer("Unsupported or unrecognized wav header.", null);
            }
            int i11 = eVarZ.f13864b;
            if (i11 == 17) {
                this.c = new a(this.f13859a, this.f13860b, eVarZ);
            } else if (i11 == 6) {
                this.c = new c(this.f13859a, this.f13860b, eVarZ, "audio/g711-alaw", -1);
            } else if (i11 == 7) {
                this.c = new c(this.f13859a, this.f13860b, eVarZ, "audio/g711-mlaw", -1);
            } else {
                int i12 = eVarZ.f13867f;
                if (i11 == 1) {
                    iL = G.l(i12);
                    i3 = iL;
                } else {
                    if (i11 != 3) {
                        if (i11 == 65534) {
                            iL = G.l(i12);
                            i3 = iL;
                        }
                    } else if (i12 == 32) {
                        iL = 4;
                        i3 = iL;
                    }
                    i3 = 0;
                }
                if (i3 == 0) {
                    StringBuilder sb2 = new StringBuilder(40);
                    sb2.append("Unsupported WAV format type: ");
                    sb2.append(i11);
                    throw ParserException.createForUnsupportedContainerFeature(sb2.toString());
                }
                this.c = new c(this.f13859a, this.f13860b, eVarZ, "audio/raw", i3);
            }
        }
        int i13 = this.f13861d;
        if (i13 == -1) {
            kVar.getClass();
            g gVar = (g) kVar;
            gVar.f4463f = 0;
            w wVar = new w(8);
            B4.w wVarB = B4.w.b(kVar, wVar);
            while (true) {
                long j = wVarB.f304b;
                int i14 = wVarB.f303a;
                if (i14 == 1684108385) {
                    gVar.m(8);
                    long j2 = gVar.f4461d;
                    long j3 = j + j2;
                    long j9 = gVar.c;
                    if (j9 != -1 && j3 > j9) {
                        StringBuilder sb3 = new StringBuilder(69);
                        sb3.append("Data exceeds input length: ");
                        sb3.append(j3);
                        sb3.append(", ");
                        sb3.append(j9);
                        Log.w("WavHeaderReader", sb3.toString());
                        j3 = j9;
                    }
                    Pair pairCreate = Pair.create(Long.valueOf(j2), Long.valueOf(j3));
                    this.f13861d = ((Long) pairCreate.first).intValue();
                    long jLongValue = ((Long) pairCreate.second).longValue();
                    this.f13862e = jLongValue;
                    this.c.a(this.f13861d, jLongValue);
                    break;
                }
                if (i14 != 1380533830 && i14 != 1718449184) {
                    androidx.media3.common.d.t(39, i14, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
                }
                long j10 = j + 8;
                if (i14 == 1380533830) {
                    j10 = 12;
                }
                if (j10 > 2147483647L) {
                    StringBuilder sb4 = new StringBuilder(51);
                    sb4.append("Chunk is too large (~2GB+) to skip; id: ");
                    sb4.append(i14);
                    throw ParserException.createForUnsupportedContainerFeature(sb4.toString());
                }
                gVar.m((int) j10);
                wVarB = B4.w.b(kVar, wVar);
            }
        } else if (((g) kVar).f4461d == 0) {
            ((g) kVar).m(i13);
        }
        AbstractC0166a.i(this.f13862e != -1);
        return this.c.b(kVar, this.f13862e - ((g) kVar).f4461d) ? -1 : 0;
    }

    @Override // R3.j
    public final void release() {
    }
}
