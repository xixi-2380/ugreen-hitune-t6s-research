package p013b;

import Ba.c;
import Oe.b;
import com.startburst.sdk.api.BaseOpusDecoder;
import com.startburst.sdk.api.IAsrCallback;
import com.startburst.sdk.api.OnDeviceRecordStateListener;
import com.startburst.sdk.req.LanguageType;
import com.startburst.sdk.req.TTsFormat;
import com.startburst.sdk.req.TTsType;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import p169n2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static f f13730J;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f13731A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public IAsrCallback f13732B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f13740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f13741b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FileOutputStream f13746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FileOutputStream f13747i;
    public FileOutputStream j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f13748l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f13749m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public OnDeviceRecordStateListener f13752p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public BaseOpusDecoder f13754r;
    public String c = LanguageType.ZH_CN.getLanguage();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13742d = LanguageType.EN_US.getLanguage();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13743e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f13744f = new byte[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f13745g = new byte[0];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte[] f13750n = new byte[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte[] f13751o = new byte[0];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13753q = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f13755s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f13756t = 40;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f13757u = 320;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f13758v = 240;
    public boolean w = false;
    public boolean x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TTsFormat f13759y = TTsFormat.MP3;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public TTsType f13760z = TTsType.STREAM;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final ArrayList f13733C = new ArrayList();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ArrayList f13734D = new ArrayList();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f13735E = 0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public String f13736F = "";

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final a f13737G = new a(this);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final b f13738H = new b(this);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final c f13739I = new c(this);

    public static f a() {
        if (f13730J == null) {
            f13730J = new f();
        }
        return f13730J;
    }

    public final void b(int i3, String str) {
        a.b("AsrBtDataManager", "startDeviceRecord--");
        if (!b.f3948h) {
            IAsrCallback iAsrCallback = this.f13732B;
            if (iAsrCallback != null) {
                iAsrCallback.onRecordError(1002, "Not Authentication");
                return;
            }
            return;
        }
        if (!p094h1.a.a().f30748p) {
            IAsrCallback iAsrCallback2 = this.f13732B;
            if (iAsrCallback2 != null) {
                iAsrCallback2.onRecordError(1003, "Device Not Init");
                return;
            }
            return;
        }
        this.f13745g = new byte[0];
        this.x = false;
        this.w = false;
        this.f13731A = str;
        byte[] bArr = new byte[2];
        if (i3 == 1) {
            bArr[0] = 0;
        } else if (i3 == 2) {
            bArr[0] = 12;
        }
        bArr[1] = 1;
        byte[] bArr2 = new byte[5];
        bArr2[4] = (byte) (com.bumptech.glide.c.f19262d.callRecordChannel & 255);
        p094h1.a.a().h(72, p078fc.b.j(bArr, bArr2));
    }

    public final void d() {
        if (this.f13743e) {
            this.f13743e = false;
            try {
                if (this.f13755s == 1) {
                    FileOutputStream fileOutputStream = this.f13746h;
                    if (fileOutputStream != null) {
                        fileOutputStream.flush();
                        this.f13746h.close();
                        this.f13746h = null;
                    }
                } else {
                    FileOutputStream fileOutputStream2 = this.f13747i;
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.flush();
                        this.f13747i.close();
                        this.f13747i = null;
                    }
                    FileOutputStream fileOutputStream3 = this.j;
                    if (fileOutputStream3 != null) {
                        fileOutputStream3.flush();
                        this.j.close();
                        this.j = null;
                    }
                }
            } catch (Exception e10) {
                a.b("AsrBtDataManager", "close record file error" + e10.getMessage());
            }
            File file = new File(this.k);
            if (!file.exists() || file.length() <= 0) {
                IAsrCallback iAsrCallback = this.f13732B;
                if (iAsrCallback != null) {
                    iAsrCallback.onStop(null);
                    this.f13732B.onFileSaved(null);
                }
            } else {
                IAsrCallback iAsrCallback2 = this.f13732B;
                if (iAsrCallback2 != null) {
                    iAsrCallback2.onStop(this.k);
                    this.f13732B.onFileSaved(this.k);
                }
            }
            Ee.a.a().e();
        }
        this.f13751o = new byte[0];
        OnDeviceRecordStateListener onDeviceRecordStateListener = this.f13752p;
        if (onDeviceRecordStateListener != null) {
            onDeviceRecordStateListener.onStateChange(this.f13753q, 2);
        }
    }
}
