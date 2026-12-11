package p235s8;

import Nb.y;
import com.google.android.exoplayer2.P;
import com.realsil.sdk.bbpro.params.Mmi;
import com.topstep.fitcloud.sdk.exception.FcUnSupportFeatureException;
import io.reactivex.rxjava3.internal.functions.c;
import io.reactivex.rxjava3.internal.operators.observable.J;
import io.reactivex.rxjava3.internal.operators.single.d;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p034c8.e;
import p058e3.a;
import p078fc.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f37680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f37681b;
    public final z c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f37684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37685g;

    public q(e eVar, k kVar, z zVar) {
        this.f37680a = eVar;
        this.f37681b = kVar;
        this.c = zVar;
        eVar.f14163f.f3446n.n(new P(this, 28), c.f32734e, c.c);
        this.f37682d = -1;
        this.f37683e = -1;
        this.f37684f = -1;
        this.f37685g = -1;
    }

    public final J a(String str, byte b10, int i3) {
        byte[] bytes = str.getBytes(kotlin.text.c.f35000a);
        h.f(bytes, "this as java.lang.String).getBytes(charset)");
        int length = bytes.length;
        if (length <= i3) {
            i3 = length;
        }
        byte[] bArr = new byte[i3 + 5];
        bArr[0] = b10;
        bArr[1] = (byte) ((i3 >> 8) & 255);
        bArr[2] = (byte) (i3 & 255);
        System.arraycopy(bytes, 0, bArr, 3, i3);
        bArr[i3 + 3] = -52;
        bArr[i3 + 4] = -52;
        return a.b((byte) 2, Mmi.AU_MMI_ANC_CYCLE, bArr, this.f37680a);
    }

    public final y b() {
        p292y8.a aVar = this.f37681b.f37667d;
        if (b.J(aVar, 263)) {
            return y.b(new FcUnSupportFeatureException());
        }
        return new d(R5.a.a(this.f37680a, new p149l8.a((byte) 2, (byte) 82, null), new p149l8.a((byte) 2, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, null)), new E8.e(7, this, aVar), 0);
    }
}
