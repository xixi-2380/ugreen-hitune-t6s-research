package p163ma;

import D1.e;
import W8.a;
import com.jieli.lib.gif.GifError;
import com.realsil.sdk.bbpro.params.Mmi;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.io.File;
import java.security.InvalidParameterException;
import java.util.zip.CRC32;
import kotlin.Lazy;
import kotlin.d;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i;
import p095h3.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f35927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f35928b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f35930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f35931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p139ka.b f35932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f35933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f35934i;
    public boolean j;
    public CRC32 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f35935l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f35936m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Lazy f35937n;

    public b(e listener) {
        h.g(listener, "listener");
        this.f35927a = listener;
        this.f35928b = new byte[]{66, 69, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS};
        this.f35937n = d.b(new S8.a(this, 24));
    }

    public static final void a(b bVar) {
        boolean z10 = l.f27667a;
        Log.i("MaxLiteOtaImpl", "ota upgradeTimeout");
        bVar.f35935l = 3;
        e eVar = bVar.f35936m;
        if (eVar != null) {
            i iVar = eVar.f35942a;
            ((c) iVar.f34682b).k(new d(iVar, 2));
        }
    }

    public final a b() {
        return (a) this.f35937n.getValue();
    }

    @Override // W8.a
    public final void c() {
        this.j = true;
        i();
    }

    public final void d(int i3) {
        String str = this.f35934i;
        h.d(str);
        p139ka.b bVar = new p139ka.b(str, i3);
        bVar.f33795l = new z(7, bVar, this);
        long j = this.f35930e;
        if (j < 0) {
            throw new InvalidParameterException("offset must >= 0");
        }
        bVar.k = j;
        bVar.start();
        this.f35932g = bVar;
    }

    public final void f() {
        b().sendEmptyMessageDelayed(GifError.ERR_D_DATA_TOO_BIG, 3000L);
        this.f35927a.O(new byte[]{(byte) 144, (byte) 0});
    }

    @Override // W8.a
    public final void g(W8.b bVar) {
        int i3 = 1;
        if (this.f35935l == 1) {
            return;
        }
        String code = bVar.f5572b;
        String str = bVar.f5571a;
        this.c = 0L;
        this.f35929d = 0;
        this.f35933h = 0L;
        this.f35930e = 0L;
        this.k = null;
        p139ka.b bVar2 = this.f35932g;
        if (bVar2 != null) {
            bVar2.f33795l = null;
        }
        if (bVar2 != null) {
            bVar2.interrupt();
        }
        e eVar = this.f35936m;
        if (eVar != null) {
            i iVar = eVar.f35942a;
            ((c) iVar.f34682b).k(new d(iVar, i3));
        }
        this.f35935l = 1;
        this.j = false;
        File file = new File(str);
        this.f35931f = com.ugreen.unisdk.h6magic.custom.ota.a.C(file);
        this.f35934i = str;
        this.f35933h = file.length();
        String strI = p058e3.a.p().i("lastFileMd5");
        if (strI == null) {
            strI = "";
        }
        if (!h.b(code, strI)) {
            h.g(code, "code");
            p058e3.a.p().m("lastFileMd5", code);
            p058e3.a.p().m("lastRandomCode", "");
        }
        boolean z10 = l.f27667a;
        Log.i("MaxLiteOtaImpl", "mFileCrc32Value: " + this.f35931f);
        byte[] bArr = new byte[5];
        bArr[0] = (byte) 142;
        byte[] bArr2 = this.f35928b;
        if (5 >= bArr2.length + 1) {
            System.arraycopy(bArr2, 0, bArr, 1, bArr2.length);
        }
        b().sendEmptyMessageDelayed(GifError.ERR_D_NOT_ENOUGH_MEM, 3000L);
        V8.b bVar3 = (V8.b) this.f35927a.c;
        if (bVar3 != null) {
            bVar3.g(bArr);
        }
    }

    public final void h(int i3) {
        boolean z10 = l.f27667a;
        Log.i("MaxLiteOtaImpl", "ota updateProgress " + i3);
        e eVar = this.f35936m;
        if (eVar != null) {
            i iVar = eVar.f35942a;
            ((c) iVar.f34682b).k(new E5.h(iVar, i3, 12));
        }
    }

    public final void i() {
        boolean z10 = l.f27667a;
        Log.i("MaxLiteOtaImpl", "ota upgradeFail");
        int i3 = this.f35935l;
        if (i3 == 2 || i3 == 0) {
            return;
        }
        this.f35935l = 2;
        e eVar = this.f35936m;
        if (eVar != null) {
            i iVar = eVar.f35942a;
            ((c) iVar.f34682b).k(new d(iVar, 0));
        }
    }

    @Override // W8.a
    public final void e(byte[] bArr) {
    }
}
