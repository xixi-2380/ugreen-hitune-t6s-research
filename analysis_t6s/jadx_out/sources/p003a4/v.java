package p003a4;

import C4.E;
import C4.G;
import C4.w;
import R3.k;
import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f7322b;
    public final w c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7326g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7327h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f7328i;

    public v(int i3) {
        this.f7321a = i3;
        switch (i3) {
            case 1:
                this.f7322b = new E(0L);
                this.f7326g = -9223372036854775807L;
                this.f7327h = -9223372036854775807L;
                this.f7328i = -9223372036854775807L;
                this.c = new w(0, (byte) 0);
                break;
            default:
                this.f7322b = new E(0L);
                this.f7326g = -9223372036854775807L;
                this.f7327h = -9223372036854775807L;
                this.f7328i = -9223372036854775807L;
                this.c = new w(0, (byte) 0);
                break;
        }
    }

    public static int b(int i3, byte[] bArr) {
        return (bArr[i3 + 3] & 255) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }

    public static long c(w wVar) {
        int i3 = wVar.c;
        if (wVar.b() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        wVar.e(0, 9, bArr);
        wVar.A(i3);
        byte b10 = bArr[0];
        if ((b10 & Mmi.AU_MMI_SD_PLAYBACK_FWD_PLAYLIST) == 68) {
            byte b11 = bArr[2];
            if ((b11 & 4) == 4) {
                byte b12 = bArr[4];
                if ((b12 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j = b10;
                    long j2 = b11;
                    return ((j2 & 3) << 13) | ((j & 3) << 28) | (((56 & j) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20) | (((j2 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b12) & 248) >> 3);
                }
            }
        }
        return -9223372036854775807L;
    }

    public final void a(k kVar) {
        switch (this.f7321a) {
            case 0:
                byte[] bArr = G.f579f;
                w wVar = this.c;
                wVar.getClass();
                wVar.y(bArr.length, bArr);
                this.f7323d = true;
                kVar.f();
                break;
            default:
                byte[] bArr2 = G.f579f;
                w wVar2 = this.c;
                wVar2.getClass();
                wVar2.y(bArr2.length, bArr2);
                this.f7323d = true;
                kVar.f();
                break;
        }
    }
}
