package p139ka;

import Q3.l;
import V8.b;
import W8.a;
import android.util.Log;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.lib.gif.GifError;
import com.realsil.sdk.bbpro.params.Mmi;
import java.io.File;
import java.security.InvalidParameterException;
import java.util.zip.CRC32;
import kotlin.Lazy;
import kotlin.collections.p;
import kotlin.d;
import kotlin.jvm.internal.h;
import p095h3.c;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D1.e f33800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f33801b;
    public final byte[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f33802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f33804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f33805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f33806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f33807i;
    public String j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CRC32 f33808l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f33809m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Lazy f33810n;

    public e(D1.e listener, c taskManager) {
        h.g(listener, "listener");
        h.g(taskManager, "taskManager");
        this.f33800a = listener;
        this.f33801b = taskManager;
        this.c = new byte[]{66, 69, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS};
        this.f33810n = d.b(new S8.a(this, 19));
    }

    public static final void a(e eVar) {
        Log.d("OtaManager", "ota upgradeTimeout");
        eVar.f33809m = 3;
        eVar.f33801b.k(new c(eVar, 0));
    }

    public final d b() {
        return (d) this.f33810n.getValue();
    }

    @Override // W8.a
    public final void c() {
        this.k = true;
    }

    public final void d(int i3) {
        B.i(i3, "ota updateProgress ", "OtaManager");
        this.f33801b.k(new E5.h(this, i3, 10));
    }

    @Override // W8.a
    public final void e(byte[] bArr) {
        int i3;
        byte[] bArr2 = this.c;
        D1.e eVar = this.f33800a;
        Log.d("OtaManager", "parseOtaResponse");
        int iH = F0.a.H(0, bArr);
        int iH2 = bArr.length > 1 ? F0.a.H(1, bArr) : 1;
        if (iH == 141) {
            b().removeMessages(100);
            this.f33804f = F0.a.G(bArr);
            String code = J.c.e0(p.m0(5, 37, bArr), false);
            h.g(code, "code");
            com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "uniSDK").m("lastRandomCode", code);
            int i10 = (int) this.f33807i;
            byte[] bArr3 = {(byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 24) & 255)};
            byte[] bArr4 = new byte[9];
            bArr4[0] = (byte) 134;
            F0.a.q(1, bArr3, bArr4);
            F0.a.b0(5, this.f33805g, bArr4);
            b().sendEmptyMessageDelayed(101, 3000L);
            b bVar = (b) eVar.c;
            if (bVar != null) {
                bVar.g(bArr4);
                return;
            }
            return;
        }
        if (iH == 135) {
            int iH3 = F0.a.H(3, bArr);
            b().removeMessages(101);
            if (iH3 != 1) {
                f();
                return;
            }
            int i11 = F0.a.F(1, bArr) <= 512 ? 256 : 512;
            this.f33803e = i11;
            B.i(i11, "parseConfigStatus size: ", "OtaManager");
            int i12 = this.f33803e;
            String str = this.j;
            h.d(str);
            b bVar2 = new b(str, i12);
            bVar2.f33795l = new c(bVar2, 25, this, false);
            long j = this.f33804f;
            if (j < 0) {
                throw new InvalidParameterException("offset must >= 0");
            }
            bVar2.k = j;
            bVar2.start();
            this.f33806h = bVar2;
            return;
        }
        if (iH == 139) {
            b().removeMessages(102);
            if (iH2 != 1) {
                f();
                return;
            }
            long j2 = this.f33807i;
            if (j2 > 0) {
                i3 = 0;
                d((int) ((this.f33802d * ((long) 100)) / j2));
            } else {
                i3 = 0;
            }
            if (this.f33802d % ((long) DataUtil.SIZE_64K) != 0) {
                if (this.k) {
                    this.f33809m = i3;
                    return;
                }
                b bVar3 = this.f33806h;
                if (bVar3 != null) {
                    synchronized (bVar3.f33791f) {
                        bVar3.f33791f.notify();
                    }
                    return;
                }
                return;
            }
            byte[] bArr5 = new byte[9];
            bArr5[i3] = (byte) 130;
            F0.a.q(1, bArr2, bArr5);
            CRC32 crc32 = this.f33808l;
            h.d(crc32);
            F0.a.b0(5, crc32.getValue(), bArr5);
            b().sendEmptyMessageDelayed(103, 3000L);
            b bVar4 = (b) eVar.c;
            if (bVar4 != null) {
                bVar4.g(bArr5);
            }
            CRC32 crc33 = this.f33808l;
            h.d(crc33);
            crc33.reset();
            return;
        }
        if (iH == 131) {
            b().removeMessages(103);
            if (iH2 != 1) {
                f();
                return;
            }
            if (this.k) {
                this.f33809m = 0;
                return;
            }
            b bVar5 = this.f33806h;
            if (bVar5 != null) {
                synchronized (bVar5.f33791f) {
                    bVar5.f33791f.notify();
                }
                return;
            }
            return;
        }
        if (iH == 132) {
            b().removeMessages(104);
            if (iH2 != 1) {
                f();
                return;
            }
            byte[] bArr6 = new byte[5];
            bArr6[0] = (byte) 146;
            if (5 >= bArr2.length + 1) {
                System.arraycopy(bArr2, 0, bArr6, 1, bArr2.length);
            }
            b().sendEmptyMessageDelayed(GifError.ERR_NO_IMAG_DSCR, 3000L);
            b bVar6 = (b) eVar.c;
            if (bVar6 != null) {
                bVar6.g(bArr6);
                return;
            }
            return;
        }
        if (iH != 147) {
            Log.d("OtaManager", "UNKNOWN Response: " + J.c.e0(bArr, true));
            return;
        }
        b().removeMessages(GifError.ERR_NO_IMAG_DSCR);
        if (iH2 != 1) {
            f();
            return;
        }
        Log.d("OtaManager", "ota upgradeSuccess");
        this.f33801b.k(new c(this, 2));
        this.f33809m = 0;
    }

    public final void f() {
        Log.d("OtaManager", "ota upgradeFail");
        this.f33809m = 2;
        this.f33801b.k(new c(this, 3));
    }

    @Override // W8.a
    public final void g(W8.b bVar) {
        String code = bVar.f5572b;
        String str = bVar.f5571a;
        if (this.f33809m == 1) {
            return;
        }
        this.f33802d = 0L;
        this.f33803e = 0;
        this.f33807i = 0L;
        this.f33804f = 0L;
        this.f33808l = null;
        b bVar2 = this.f33806h;
        if (bVar2 != null) {
            bVar2.f33795l = null;
        }
        if (bVar2 != null) {
            bVar2.interrupt();
        }
        this.f33801b.k(new c(this, 1));
        this.f33809m = 1;
        this.k = false;
        File file = new File(str);
        this.f33805g = com.ugreen.unisdk.h6magic.custom.ota.a.C(file);
        this.j = str;
        this.f33807i = file.length();
        String strI = p058e3.a.p().i("lastFileMd5");
        if (strI == null) {
            strI = "";
        }
        if (!h.b(code, strI)) {
            h.g(code, "code");
            p058e3.a.p().m("lastFileMd5", code);
            p058e3.a.p().m("lastRandomCode", "");
        }
        byte[] bArr = new byte[41];
        bArr[0] = (byte) OptionNumberRegistry.RESERVED_4;
        F0.a.q(1, this.c, bArr);
        String strI2 = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "uniSDK").i("lastRandomCode");
        String str2 = strI2 != null ? strI2 : "";
        byte[] bArrD = (str2.length() != 0 && str2.length() == 64) ? l.D(str2) : new byte[32];
        F0.a.q(5, bArrD, bArr);
        CRC32 crc32 = new CRC32();
        crc32.update(bArrD);
        F0.a.b0(37, crc32.getValue(), bArr);
        b().sendEmptyMessageDelayed(100, 3000L);
        b bVar3 = (b) this.f33800a.c;
        if (bVar3 != null) {
            bVar3.g(bArr);
        }
    }
}
