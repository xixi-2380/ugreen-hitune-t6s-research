package V6;

import H6.b;
import Z6.c;
import Z6.g;
import Z6.h;
import Z6.i;
import Z6.k;
import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import com.baidu.platform.comapi.UIMsg;
import com.swmansion.rnscreens.Y;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends Thread {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f5304A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f5305B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public b f5306C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public volatile int f5307D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public String f5308E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public String f5309F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public String f5310G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f5311H;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public k f5316M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public h f5317N;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final i f5325W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public W6.a f5326X;
    public final Context c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f5331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Y f5332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5335i;
    public boolean j;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile boolean f5339o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f5342r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile int f5343s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile boolean f5344t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile boolean f5345u;
    public P6.a x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public P6.a f5347y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f5348z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5328a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5329b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5330d = 0;
    public volatile boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f5336l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5337m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f5338n = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile byte[] f5340p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Object f5341q = new Object();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile int f5346v = 257;
    public ArrayList w = new ArrayList();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f5312I = 0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f5313J = false;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f5314K = 20;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Object f5315L = new Object();

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f5318O = 0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f5319P = 0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f5320Q = 0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f5321R = 256;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f5322S = 16;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f5323T = false;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final Object f5324U = new Object();
    public final Object V = new Object();

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f5327Y = false;

    public a(Context context, g gVar, Y y6) {
        this.c = context;
        this.f5331e = gVar;
        if (gVar != null) {
            this.f5325W = gVar.f6699S;
            F6.b.i("DfuTask:" + this.f5331e.toString());
        } else {
            this.f5325W = null;
        }
        this.f5332f = y6;
    }

    public abstract int A();

    public final void B() {
        this.f5304A += u().f6723b;
        P6.a aVar = this.x;
        if (aVar == null || aVar.f4072B == 0) {
            return;
        }
        this.f5305B += u().f6723b;
    }

    public void C() {
        b(5000L);
    }

    public final void D() {
        try {
            synchronized (this.f5336l) {
                try {
                    this.k = true;
                    if (this.f5329b) {
                        F6.b.i("isConnectedCallbackCome=" + this.k);
                    }
                    this.f5336l.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e10) {
            F6.b.k(e10.toString());
        }
    }

    public final void E(int i3) {
        F(i3, this.f5327Y);
    }

    public abstract void F(int i3, boolean z10);

    public final void G() {
        this.f5345u = u().j();
        Y y6 = this.f5332f;
        if (y6 == null) {
            F6.b.j("no callback registered ", this.f5329b);
            return;
        }
        h hVarU = u();
        Ba.b bVar = ((p127j7.b) y6.f26121b).f33490o;
        bVar.sendMessage(bVar.obtainMessage(3, hVarU));
    }

    public final void H() {
        synchronized (this.f5338n) {
            this.f5339o = true;
            this.f5338n.notifyAll();
        }
    }

    public final void I(int i3) {
        F6.b.e(String.format("DFU: 0x%04X >> 0x%04X(%s)", Integer.valueOf(this.f5346v), Integer.valueOf(i3), R5.a.N(i3)), this.f5328a);
        this.f5346v = i3;
        Y y6 = this.f5332f;
        if (y6 == null) {
            F6.b.j("no callback registered", this.f5329b);
            return;
        }
        int i10 = this.f5346v;
        p127j7.b bVar = (p127j7.b) y6.f26121b;
        bVar.k = i10;
        bVar.j = (i10 & 512) == 512;
        Integer numValueOf = Integer.valueOf(i10);
        Ba.b bVar2 = bVar.f33490o;
        bVar2.sendMessage(bVar2.obtainMessage(1, numValueOf));
    }

    public final void K(int i3) {
        String strB;
        int i10 = this.f5337m;
        if (i10 != i3) {
            Integer numValueOf = Integer.valueOf(i10);
            Integer numValueOf2 = Integer.valueOf(i3);
            if (i3 == 0) {
                strB = "STATE_DISCONNECTED";
            } else if (i3 == 256) {
                strB = "STATE_CONNECTING";
            } else if (i3 == 1024) {
                strB = "STATE_DISCONNECTING";
            } else if (i3 != 1280) {
                switch (i3) {
                    case 512:
                        strB = "STATE_CONNECTED";
                        break;
                    case 513:
                        strB = "STATE_DISCOVER_SERVICE";
                        break;
                    case 514:
                        strB = "SET_PREFERRED_PHY";
                        break;
                    case 515:
                        strB = "STATE_CONNECTED_AND_READY";
                        break;
                    default:
                        strB = B.b(i3, "Unknown: ");
                        break;
                }
            } else {
                strB = "STATE_CLOSED";
            }
            F6.b.d(String.format("Conn: 0x%04X >> 0x%04X(%s)", numValueOf, numValueOf2, strB));
        }
        this.f5337m = i3;
    }

    public final void L() {
        if (this.f5326X == null) {
            o();
        }
        W6.a aVar = this.f5326X;
        if (aVar.c) {
            aVar.f5569a = System.nanoTime();
        }
    }

    public final void M(int i3) {
        synchronized (this.f5324U) {
            F6.b.j(String.format("updateRemoteState to %d", Integer.valueOf(i3)), this.f5329b);
            boolean z10 = true;
            if (i3 != 1) {
                z10 = false;
            }
            this.f5323T = z10;
            this.f5324U.notifyAll();
        }
    }

    public final void N() {
        try {
            synchronized (this.f5336l) {
                try {
                    int i3 = this.f5337m;
                    if (i3 == 0 || i3 == 1280) {
                        if (this.f5328a) {
                            F6.b.d("connection already disconnected");
                        }
                        return;
                    }
                    if (this.f5328a) {
                        F6.b.i("wait for disconnect, wait for " + t().f6720y + "ms");
                    }
                    this.f5336l.wait(t().f6720y);
                    int i10 = this.f5337m;
                    if (i10 != 0 && i10 != 1280) {
                        F6.b.d("waitUntilDisconnected timeout");
                    } else if (this.f5328a) {
                        F6.b.d("connection disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e10) {
            F6.b.l("waitUntilDisconnected interrupted: " + e10.toString(), this.f5328a);
        }
    }

    public final void a(int i3) {
        int iMax = Math.max(16, i3);
        this.f5321R = iMax;
        boolean z10 = this.f5328a;
        Locale locale = Locale.US;
        F6.b.j("mCurrentMaxBufferSize= " + iMax, z10);
    }

    public final void b(long j) {
        try {
            F6.b.i("wait device auto reconnect for " + j);
            synchronized (this.V) {
                this.V.wait(j);
            }
        } catch (InterruptedException e10) {
            F6.b.l(e10.toString(), this.f5328a);
        }
    }

    public final void c(P6.a aVar) {
        if (u().f6722a <= 102400 || u().f6723b != 104000) {
            return;
        }
        try {
            u().m(143348);
            aVar.skip(39348);
            F6.b.e("big image reach the special size, skip some packet", this.f5328a);
        } catch (IOException e10) {
            F6.b.k(e10.toString());
        }
    }

    public final void d(byte[] bArr, int i3) {
        int i10 = 0;
        while (i10 < i3) {
            int iMin = Math.min(i3 - i10, 16);
            if (iMin != 16) {
                Locale locale = Locale.US;
                F6.b.j("encryptSize(" + iMin + ") < 16, no need to encrypt", false);
                return;
            }
            System.arraycopy(f(bArr, i10, 16), 0, bArr, i10, 16);
            i10 += 16;
            if (v().f6781m == 0) {
                return;
            }
        }
    }

    public final boolean e() {
        if (!v().f6780l) {
            return true;
        }
        byte[] bArr = this.f5306C.f2462a;
        if (bArr != null && bArr.length == 32) {
            return true;
        }
        E(4113);
        return false;
    }

    public final byte[] f(byte[] bArr, int i3, int i10) {
        b bVar = this.f5306C;
        bVar.getClass();
        byte[] bArr2 = new byte[i10];
        try {
            System.arraycopy(bArr, i3, bArr2, 0, i10);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bVar.f2462a, "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
            cipher.init(1, secretKeySpec);
            return cipher.doFinal(bArr2);
        } catch (Exception e10) {
            F6.b.k(e10.toString());
            return new byte[i10];
        }
    }

    public void g() {
        if ((this.f5346v & 256) == 256) {
            F6.b.d("already in idle state");
        } else {
            this.f5334h = true;
            I(UIMsg.MsgDefine.MSG_MSG_CENTER);
        }
        s();
        synchronized (this.f5338n) {
            this.f5338n.notifyAll();
        }
        synchronized (this.f5336l) {
            this.f5336l.notifyAll();
        }
        w();
    }

    public final void h() {
        synchronized (this.f5324U) {
            if (this.f5323T) {
                F6.b.j("Remote busy now, just wait!", this.f5329b);
                try {
                    this.f5324U.wait(60000L);
                } catch (InterruptedException unused) {
                }
                if (this.f5329b) {
                    F6.b.i("Remote idle now, just go!");
                }
            }
        }
    }

    public void i(int i3, boolean z10) {
        j(i3, z10);
    }

    public final void j(int i3, boolean z10) {
        if (i3 != 0) {
            try {
                int iMax = Math.max(i3 - 12, 0);
                byte[] bArr = new byte[u().f6722a];
                if (z10) {
                    this.x.C(bArr, iMax);
                } else {
                    this.x.read(bArr, 0, iMax);
                }
            } catch (IOException e10) {
                F6.b.k(e10.toString());
                return;
            }
        }
        u().m(i3);
        if (this.f5329b) {
            F6.b.i(String.format("alignmentSendBytes,updateOffset=%d, %s", Integer.valueOf(i3), u().toString()));
        }
    }

    public final void k(byte[] bArr, int i3) {
        for (int i10 = i3; i10 > 0; i10 -= 16) {
            if (i10 >= 16) {
                int i11 = i3 - i10;
                System.arraycopy(f(bArr, i11, 16), 0, bArr, i11, 16);
                if (v().f6781m == 0) {
                    return;
                }
            }
        }
    }

    public final void l() {
        W6.a aVar = this.f5326X;
        if (aVar == null || !aVar.c || aVar.f5569a == -1 || aVar.f5570b == -1) {
            return;
        }
        while (System.nanoTime() - aVar.f5569a < aVar.f5570b) {
        }
    }

    public final void m() {
        this.f5304A = 0;
        this.f5305B = 0;
    }

    public final void n(InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        try {
            if (this.f5329b) {
                F6.b.i("closeInputStream...");
            }
            inputStream.close();
        } catch (IOException e10) {
            F6.b.l("closeInputStream fail: " + e10.toString(), this.f5329b);
        }
    }

    public final void o() {
        boolean z10 = t().f6715r;
        long j = ((long) t().f6716s) * ((long) t().f6717t) * 1000000;
        W6.a aVar = new W6.a();
        aVar.f5569a = -1L;
        aVar.c = z10;
        aVar.f5570b = j;
        this.f5326X = aVar;
    }

    public final boolean p() {
        return (this.f5337m & 512) == 512;
    }

    public abstract void q();

    public boolean r() {
        return true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        super.run();
        String str = String.format("DFU(%04X-%02X)", Integer.valueOf(this.f5330d), Integer.valueOf(this.f5312I));
        setName(str);
        F6.b.a(1, "%s running...", str, this.f5329b);
        q();
        if (this.f5346v != 523) {
            J();
        }
    }

    public final void s() {
        synchronized (this.f5315L) {
            this.f5315L.notifyAll();
        }
    }

    public final g t() {
        if (this.f5331e == null) {
            this.f5331e = new g();
        }
        return this.f5331e;
    }

    public final h u() {
        if (this.f5317N == null) {
            this.f5317N = new h();
        }
        return this.f5317N;
    }

    public final k v() {
        if (this.f5316M == null) {
            this.f5316M = new k(this.f5330d);
        }
        return this.f5316M;
    }

    public final void w() {
        try {
            synchronized (this.V) {
                this.V.notifyAll();
            }
        } catch (Exception e10) {
            F6.b.f(e10.toString());
        }
    }

    public final void x() {
        synchronized (this.f5341q) {
            this.f5342r = true;
            this.f5341q.notifyAll();
        }
    }

    public void y() {
        byte[] byteArray;
        I(513);
        this.f5333g = false;
        this.f5334h = false;
        this.f5323T = false;
        this.f5335i = false;
        this.w = new ArrayList();
        m();
        this.f5317N = new h();
        this.f5307D = 0;
        if (t().f6691K != 0) {
            this.f5328a = true;
        } else {
            this.f5328a = p000a.a.f6897a;
        }
        boolean z10 = p000a.a.f6898b;
        this.f5329b = z10;
        if (z10) {
            F6.b.d(t().toString());
        }
        this.f5330d = t().f6702b;
        this.f5310G = t().f6704e;
        this.f5312I = t().c;
        this.f5311H = t().f6688H.f6669b;
        this.f5313J = t().f6707h;
        this.f5314K = t().f6713p;
        byte[] bArr = t().f6712o;
        b bVar = new b();
        bVar.f2462a = bArr;
        if (bArr == null) {
            try {
                byte[] bArr2 = b.f2459b;
                byte[] bArr3 = b.c;
                byte[] bArr4 = b.f2460d;
                byte[] bArr5 = b.f2461e;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(bArr2);
                byteArrayOutputStream.write(bArr3);
                byteArrayOutputStream.write(bArr4);
                byteArrayOutputStream.write(bArr5);
                byteArray = byteArrayOutputStream.toByteArray();
            } catch (Exception unused) {
                byteArray = new byte[32];
            }
            bVar.f2462a = byteArray;
        }
        this.f5306C = bVar;
    }

    public int z() {
        boolean zExists;
        if (!this.f5333g) {
            F6.b.k("DfuThread not initialized");
            return 4114;
        }
        if (TextUtils.isEmpty(this.f5311H)) {
            F6.b.k("the file path string is empty");
            return 4098;
        }
        c cVar = t().f6688H;
        String strQ = p058e3.a.q(this.f5311H);
        if (strQ == null || !strQ.equalsIgnoreCase(cVar.c)) {
            F6.b.k("the file suffix is not right, suffix=" + strQ);
            return 4099;
        }
        if (cVar.f6668a != 1) {
            try {
                zExists = new File(this.f5311H).exists();
            } catch (Exception e10) {
                F6.b.f(e10.getMessage());
                zExists = false;
            }
            if (zExists) {
                return 0;
            }
            F6.b.k("the bin file not exist, path: " + this.f5311H);
            return 4100;
        }
        String strSubstring = this.f5311H;
        AssetManager assets = this.c.getResources().getAssets();
        if (assets != null && !TextUtils.isEmpty(strSubstring)) {
            int iLastIndexOf = strSubstring.lastIndexOf("/");
            String strSubstring2 = "";
            if (iLastIndexOf != -1) {
                strSubstring2 = iLastIndexOf != 0 ? strSubstring.substring(0, iLastIndexOf) : "";
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
            try {
                String[] list = assets.list(strSubstring2);
                if (list == null || list.length <= 0) {
                    F6.b.d("no asset file found: <" + strSubstring2 + ">/<" + strSubstring + ">");
                } else {
                    for (String str : list) {
                        if (strSubstring.equals(str)) {
                            F6.b.i("\t =" + str);
                            return 0;
                        }
                        F6.b.i("\t =" + str);
                    }
                    F6.b.i("not find asset file: <" + strSubstring2 + ">/<" + strSubstring + ">");
                }
            } catch (IOException e11) {
                F6.b.k(e11.toString());
            }
        }
        F6.b.k("the bin file not exist, path: " + this.f5311H);
        return 4100;
    }

    public void J() {
    }
}
