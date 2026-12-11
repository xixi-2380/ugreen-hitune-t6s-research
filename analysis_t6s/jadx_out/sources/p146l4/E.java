package p146l4;

import A3.a;
import B4.C0161a;
import B4.n;
import C4.G;
import C4.w;
import C4.z;
import He.b;
import O3.c;
import R3.u;
import android.media.MediaCodec;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f35515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35516b;
    public final w c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z f35517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public z f35518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z f35519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f35520g;

    public E(n nVar) {
        this.f35515a = nVar;
        int i3 = nVar.f254b;
        this.f35516b = i3;
        this.c = new w(32);
        z zVar = new z(0L, i3);
        this.f35517d = zVar;
        this.f35518e = zVar;
        this.f35519f = zVar;
    }

    public static z c(z zVar, long j, ByteBuffer byteBuffer, int i3) {
        while (j >= zVar.f659b) {
            zVar = (z) zVar.f661e;
        }
        while (i3 > 0) {
            int iMin = Math.min(i3, (int) (zVar.f659b - j));
            C0161a c0161a = (C0161a) zVar.f660d;
            byteBuffer.put(c0161a.f222a, ((int) (j - zVar.f658a)) + c0161a.f223b, iMin);
            i3 -= iMin;
            j += (long) iMin;
            if (j == zVar.f659b) {
                zVar = (z) zVar.f661e;
            }
        }
        return zVar;
    }

    public static z d(z zVar, long j, byte[] bArr, int i3) {
        while (j >= zVar.f659b) {
            zVar = (z) zVar.f661e;
        }
        int i10 = i3;
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (zVar.f659b - j));
            C0161a c0161a = (C0161a) zVar.f660d;
            System.arraycopy(c0161a.f222a, ((int) (j - zVar.f658a)) + c0161a.f223b, bArr, i3 - i10, iMin);
            i10 -= iMin;
            j += (long) iMin;
            if (j == zVar.f659b) {
                zVar = (z) zVar.f661e;
            }
        }
        return zVar;
    }

    public static z e(z zVar, c cVar, b bVar, w wVar) {
        if (cVar.b(Pow2.MAX_POW2)) {
            long j = bVar.c;
            int iV = 1;
            wVar.x(1);
            z zVarD = d(zVar, j, wVar.f646b, 1);
            long j2 = j + 1;
            byte b10 = wVar.f646b[0];
            boolean z10 = (b10 & 128) != 0;
            int i3 = b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
            I2.b bVar2 = cVar.c;
            byte[] bArr = (byte[]) bVar2.f2613a;
            if (bArr == null) {
                bVar2.f2613a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            zVar = d(zVarD, j2, (byte[]) bVar2.f2613a, i3);
            long j3 = j2 + ((long) i3);
            if (z10) {
                wVar.x(2);
                zVar = d(zVar, j3, wVar.f646b, 2);
                j3 += 2;
                iV = wVar.v();
            }
            int[] iArr = (int[]) bVar2.f2614b;
            if (iArr == null || iArr.length < iV) {
                iArr = new int[iV];
            }
            int[] iArr2 = (int[]) bVar2.c;
            if (iArr2 == null || iArr2.length < iV) {
                iArr2 = new int[iV];
            }
            if (z10) {
                int i10 = iV * 6;
                wVar.x(i10);
                zVar = d(zVar, j3, wVar.f646b, i10);
                j3 += (long) i10;
                wVar.A(0);
                for (int i11 = 0; i11 < iV; i11++) {
                    iArr[i11] = wVar.v();
                    iArr2[i11] = wVar.t();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = bVar.f2548b - ((int) (j3 - bVar.c));
            }
            u uVar = (u) bVar.f2549d;
            int i12 = G.f575a;
            byte[] bArr2 = uVar.f4491b;
            byte[] bArr3 = (byte[]) bVar2.f2613a;
            int i13 = uVar.f4490a;
            int i14 = uVar.c;
            int i15 = uVar.f4492d;
            bVar2.f2614b = iArr;
            bVar2.c = iArr2;
            bVar2.f2613a = bArr3;
            MediaCodec.CryptoInfo cryptoInfo = (MediaCodec.CryptoInfo) bVar2.f2615d;
            cryptoInfo.numSubSamples = iV;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i13;
            if (G.f575a >= 24) {
                a aVar = (a) bVar2.f2616e;
                aVar.getClass();
                MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) aVar.c;
                pattern.set(i14, i15);
                ((MediaCodec.CryptoInfo) aVar.f49b).setPattern(pattern);
            }
            long j9 = bVar.c;
            int i16 = (int) (j3 - j9);
            bVar.c = j9 + ((long) i16);
            bVar.f2548b -= i16;
        }
        if (!cVar.b(ClientDefaults.MAX_MSG_SIZE)) {
            cVar.n(bVar.f2548b);
            return c(zVar, bVar.c, cVar.f3875d, bVar.f2548b);
        }
        wVar.x(4);
        z zVarD2 = d(zVar, bVar.c, wVar.f646b, 4);
        int iT = wVar.t();
        bVar.c += 4;
        bVar.f2548b -= 4;
        cVar.n(iT);
        z zVarC = c(zVarD2, bVar.c, cVar.f3875d, iT);
        bVar.c += (long) iT;
        int i17 = bVar.f2548b - iT;
        bVar.f2548b = i17;
        ByteBuffer byteBuffer = cVar.f3878g;
        if (byteBuffer == null || byteBuffer.capacity() < i17) {
            cVar.f3878g = ByteBuffer.allocate(i17);
        } else {
            cVar.f3878g.clear();
        }
        return c(zVarC, bVar.c, cVar.f3878g, bVar.f2548b);
    }

    public final void a(long j) {
        z zVar;
        if (j == -1) {
            return;
        }
        while (true) {
            zVar = this.f35517d;
            if (j < zVar.f659b) {
                break;
            }
            n nVar = this.f35515a;
            C0161a c0161a = (C0161a) zVar.f660d;
            synchronized (nVar) {
                C0161a[] c0161aArr = nVar.c;
                c0161aArr[0] = c0161a;
                nVar.a(c0161aArr);
            }
            z zVar2 = this.f35517d;
            zVar2.f660d = null;
            z zVar3 = (z) zVar2.f661e;
            zVar2.f661e = null;
            this.f35517d = zVar3;
        }
        if (this.f35518e.f658a < zVar.f658a) {
            this.f35518e = zVar;
        }
    }

    public final int b(int i3) {
        C0161a c0161a;
        z zVar = this.f35519f;
        if (!zVar.c) {
            n nVar = this.f35515a;
            synchronized (nVar) {
                try {
                    nVar.f256e++;
                    int i10 = nVar.f257f;
                    if (i10 > 0) {
                        C0161a[] c0161aArr = nVar.f258g;
                        int i11 = i10 - 1;
                        nVar.f257f = i11;
                        c0161a = c0161aArr[i11];
                        c0161a.getClass();
                        nVar.f258g[nVar.f257f] = null;
                    } else {
                        c0161a = new C0161a(new byte[nVar.f254b], 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            z zVar2 = new z(this.f35519f.f659b, this.f35516b);
            zVar.f660d = c0161a;
            zVar.f661e = zVar2;
            zVar.c = true;
        }
        return Math.min(i3, (int) (this.f35519f.f659b - this.f35520g));
    }
}
