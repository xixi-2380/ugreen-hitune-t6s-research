package E4;

import C4.G;
import C4.w;
import com.bumptech.glide.load.resource.bitmap.y;
import com.google.android.exoplayer2.AbstractC1135d;
import com.google.android.exoplayer2.C1155y;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends AbstractC1135d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final O3.c f1239l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final w f1240m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f1241n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f1242o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f1243p;

    public b() {
        super(6);
        this.f1239l = new O3.c(1);
        this.f1240m = new w(0, (byte) 0);
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d, com.google.android.exoplayer2.V
    public final void a(int i3, Object obj) {
        if (i3 == 7) {
            this.f1242o = (a) obj;
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final String g() {
        return "CameraMotionRenderer";
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final boolean i() {
        return h();
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final boolean j() {
        return true;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void k() {
        a aVar = this.f1242o;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void m(long j, boolean z10) {
        this.f1243p = Long.MIN_VALUE;
        a aVar = this.f1242o;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void q(C1155y[] c1155yArr, long j, long j2) {
        this.f1241n = j2;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void s(long j, long j2) {
        float[] fArr;
        while (!h() && this.f1243p < 100000 + j) {
            O3.c cVar = this.f1239l;
            cVar.k();
            y yVar = this.f20747b;
            yVar.q();
            if (r(yVar, cVar, 0) != -4 || cVar.b(4)) {
                return;
            }
            this.f1243p = cVar.f3877f;
            if (this.f1242o != null && !cVar.b(Integer.MIN_VALUE)) {
                cVar.o();
                ByteBuffer byteBuffer = cVar.f3875d;
                int i3 = G.f575a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    w wVar = this.f1240m;
                    wVar.y(iLimit, bArrArray);
                    wVar.A(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i10 = 0; i10 < 3; i10++) {
                        fArr2[i10] = Float.intBitsToFloat(wVar.h());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.f1242o.c(this.f1243p - this.f1241n, fArr);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final int w(C1155y c1155y) {
        return "application/x-camera-motion".equals(c1155y.f20969l) ? 4 : 0;
    }
}
