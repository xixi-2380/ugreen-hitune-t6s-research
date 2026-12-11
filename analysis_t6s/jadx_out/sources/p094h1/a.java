package p094h1;

import Ba.b;
import Ba.c;
import android.text.TextUtils;
import com.doubaosdk.doubaoagentsdk.callback.BtMsgCallback;
import com.doubaosdk.doubaoagentsdk.callback.OnBtInitStateListener;
import com.jieli.lib.gif.GifError;
import com.startburst.sdk.req.StartBurstConfig;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static a f30735r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public OnBtInitStateListener f30737b;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f30744l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f30745m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public BtMsgCallback f30746n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f30736a = new ArrayList();
    public int c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f30738d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30739e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f30740f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f30741g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f30742h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f30743i = false;
    public int j = 498;
    public int k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f30747o = 6;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f30748p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f30749q = 60;

    public a() {
        p169n2.a.b("BleMsgManager", "-----BleMsgManager---creat--" + this.f30745m);
        if (this.f30745m == null) {
            c cVar = new c(this, 14);
            this.f30745m = cVar;
            cVar.start();
        }
    }

    public static a a() {
        if (f30735r == null) {
            synchronized (a.class) {
                try {
                    if (f30735r == null) {
                        f30735r = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f30735r;
    }

    public static byte[] m(int i3) {
        byte[] bArr = {0, (byte) (i3 & 255), 0};
        String[] strArrSplit = new SimpleDateFormat("yy-MM-dd-HH-mm-ss").format(Long.valueOf(System.currentTimeMillis())).split("-");
        return p078fc.b.j(bArr, new byte[]{(byte) (Integer.parseInt(strArrSplit[0]) & 255), (byte) (Integer.parseInt(strArrSplit[1]) & 255), (byte) (Integer.parseInt(strArrSplit[2]) & 255), (byte) (Integer.parseInt(strArrSplit[3]) & 255), (byte) (Integer.parseInt(strArrSplit[4]) & 255), (byte) (Integer.parseInt(strArrSplit[5]) & 255)});
    }

    public final void b(int i3) {
        Integer numValueOf = Integer.valueOf(this.f30739e);
        HashMap map = this.f30740f;
        Collection collection = (Collection) map.get(numValueOf);
        ArrayList arrayList = this.f30738d;
        arrayList.addAll(collection);
        this.f30742h.put(Integer.valueOf(i3), (ArrayList) map.get(Integer.valueOf(this.f30739e)));
        if (arrayList.size() == 0 || f.a().g()) {
            return;
        }
        this.f30743i = true;
        p169n2.a.b("BleMsgManager", "fram-msgSplitList-222-" + arrayList.size());
        this.f30744l.sendEmptyMessage(GifError.ERR_NO_IMAG_DSCR);
    }

    public final synchronized void c(int i3, int i10, int i11, boolean z10, int i12, int i13, String str) {
        p169n2.a.b("BleMsgManager", "enableCang-22-" + com.bumptech.glide.c.f19262d + "--" + str);
        StartBurstConfig startBurstConfig = com.bumptech.glide.c.f19262d;
        if (startBurstConfig != null && startBurstConfig.enableCangMsg) {
            byte[] bArrQ = p078fc.b.q(i10, 2);
            byte[] bytes = str.getBytes();
            h(75, p078fc.b.j(m(2), p078fc.b.j(new byte[]{(byte) (i3 & 255)}, p078fc.b.q(i11, 2)), new byte[]{z10 ? (byte) 1 : (byte) 0}, new byte[]{(byte) (i12 & 255)}, new byte[]{(byte) (i13 & 255)}, bArrQ, p078fc.b.q(bytes.length, 2), bytes));
        }
    }

    public final synchronized void d(int i3, int i10, String str, boolean z10) {
        String strSubstring;
        try {
            p169n2.a.b("BleMsgManager", "enableCang--" + com.bumptech.glide.c.f19260a + "--" + str);
            StartBurstConfig startBurstConfig = com.bumptech.glide.c.f19262d;
            if (startBurstConfig != null && startBurstConfig.enableCangMsg) {
                if (str.length() < 61) {
                    i(str, i3, z10, i10, 0, 1);
                } else {
                    int length = str.length() / this.f30749q;
                    if (str.length() % this.f30749q != 0) {
                        length++;
                    }
                    int i11 = length;
                    for (int i12 = 0; i12 < i11; i12++) {
                        int length2 = str.length();
                        int i13 = this.f30749q;
                        if (length2 % i13 == 0 || i12 != i11 - 1) {
                            strSubstring = str.substring(i12 * i13, (i12 + 1) * i13);
                        } else {
                            int i14 = i13 * i12;
                            strSubstring = str.substring(i14, (str.length() % this.f30749q) + i14);
                        }
                        com.ugreen.unisdk.h6magic.custom.ota.a.c("synchronizedMsgToDevice0--", strSubstring, "BleMsgManager");
                        i(strSubstring, i3, z10, i10, i12, i11);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void e(int i3, int i10, byte[] bArr) {
        ArrayList arrayList;
        b bVar;
        int i11;
        int i12;
        if (i3 == 79 || this.f30748p) {
            StringBuilder sb2 = new StringBuilder("sendAnswerMsgNoEncryption--cmdType-222--");
            int i13 = 1;
            sb2.append(p078fc.b.f(p078fc.b.h(i3, 1)));
            sb2.append("--msg--");
            p058e3.a.c(sb2, bArr.length, "BleMsgManager");
            int length = bArr.length;
            int i14 = this.j;
            if (length < i14 - 6) {
                byte[] bArrR = p078fc.b.r(p000a.b.h(i10, false).toString());
                if (i3 != -1) {
                    bArrR = p078fc.b.i(bArrR, p078fc.b.q(i3, 1));
                }
                byte[] bArrI = p078fc.b.i(bArrR, bArr);
                if (i3 == 255) {
                    p169n2.a.b("BleMsgManager", "ack--send--" + p078fc.b.f(bArrI));
                    BtMsgCallback btMsgCallback = this.f30746n;
                    if (btMsgCallback != null) {
                        btMsgCallback.toSend(bArrI);
                        return;
                    }
                    return;
                }
                StringBuilder sb3 = new StringBuilder("sendAnswerMsgNoEncryption--无需分包--send--");
                sb3.append(bArrI.length > 100 ? Integer.valueOf(bArrI.length) : p078fc.b.f(bArrI));
                p169n2.a.b("BleMsgManager", sb3.toString());
                ArrayList arrayList2 = this.f30736a;
                arrayList2.add(bArrI);
                p169n2.a.b("BleMsgManager", "msgList---" + arrayList2.size() + "--mFileTransmissionState--" + f.a().g());
                if (arrayList2.size() == 0) {
                    return;
                }
                bVar = this.f30744l;
                i11 = 102;
            } else {
                int i15 = i14 - 8;
                int i16 = i14 - 9;
                int length2 = bArr.length - i16;
                int i17 = length2 / i15;
                int i18 = i17 + 1;
                int i19 = length2 % i15;
                if (i19 != 0) {
                    i18 = i17 + 2;
                }
                p169n2.a.b("BleMsgManager", "frameTotal---" + i18);
                byte[] bArrR2 = p078fc.b.r(p000a.b.h(i10, true).toString());
                ArrayList arrayList3 = new ArrayList();
                int i20 = 0;
                int i21 = 0;
                while (true) {
                    arrayList = this.f30738d;
                    if (i20 >= i18) {
                        break;
                    }
                    int i22 = i18 - 1;
                    byte[] bArr2 = bArrR2;
                    byte[] bArrI2 = p078fc.b.i(p078fc.b.i(bArrR2, p078fc.b.h(i22, i13)), p078fc.b.h(i20, i13));
                    byte[] bArr3 = new byte[i15];
                    if (i20 == 0) {
                        bArr3 = new byte[i16];
                        i12 = i16;
                        if (i3 != -1) {
                            bArrI2 = p078fc.b.i(bArrI2, p078fc.b.h(i3, i13));
                        }
                    } else {
                        i12 = i16;
                    }
                    if (i19 != 0 && i20 == i22) {
                        bArr3 = new byte[i19];
                    }
                    int i23 = i21;
                    System.arraycopy(bArr, i23, bArr3, 0, bArr3.length);
                    int length3 = bArr3.length + i23;
                    byte[] bArrI3 = p078fc.b.i(bArrI2, bArr3);
                    p169n2.a.b("BleMsgManager", "splitMsgData----" + bArrI3.length);
                    arrayList3.add(bArrI3);
                    arrayList.add(bArrI3);
                    i20++;
                    i21 = length3;
                    bArrR2 = bArr2;
                    i16 = i12;
                    i13 = 1;
                }
                this.f30742h.put(Integer.valueOf(i10), arrayList3);
                p169n2.a.b("BleMsgManager", "msgSplitList---" + arrayList.size() + "--mFileTransmissionState--" + f.a().g());
                if (arrayList.size() == 0 || f.a().g()) {
                    return;
                }
                this.f30743i = true;
                bVar = this.f30744l;
                i11 = GifError.ERR_NO_IMAG_DSCR;
            }
            bVar.removeMessages(i11);
            this.f30744l.sendEmptyMessage(i11);
        }
    }

    public final synchronized void f(int i3, boolean z10, String str, int i10, int i11) {
        String strSubstring;
        try {
            p169n2.a.b("BleMsgManager", "enableCang-2-" + com.bumptech.glide.c.f19262d + "--" + str);
            StartBurstConfig startBurstConfig = com.bumptech.glide.c.f19262d;
            if (startBurstConfig != null && startBurstConfig.enableCangMsg) {
                if (!TextUtils.isEmpty(str) || z10) {
                    String str2 = str == null ? "" : str;
                    if (str2.length() < 61) {
                        c(i3, i10, i11, z10, 0, 1, str2);
                    } else {
                        String str3 = str2;
                        int length = str3.length() / this.f30749q;
                        if (str3.length() % this.f30749q != 0) {
                            length++;
                        }
                        int i12 = length;
                        for (int i13 = 0; i13 < i12; i13++) {
                            int length2 = str3.length();
                            int i14 = this.f30749q;
                            if (length2 % i14 == 0 || i13 != i12 - 1) {
                                strSubstring = str3.substring(i13 * i14, (i13 + 1) * i14);
                            } else {
                                int i15 = i14 * i13;
                                strSubstring = str3.substring(i15, (str3.length() % this.f30749q) + i15);
                            }
                            String str4 = strSubstring;
                            com.ugreen.unisdk.h6magic.custom.ota.a.c("synchronizedMsgToDevice2--", str4, "BleMsgManager");
                            c(i3, i10, i11, z10, i13, i12, str4);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void g(int i3, boolean z10, boolean z11, String str) {
        String strSubstring;
        try {
            p169n2.a.b("BleMsgManager", "enableCang-1-" + com.bumptech.glide.c.f19262d + "--" + str);
            StartBurstConfig startBurstConfig = com.bumptech.glide.c.f19262d;
            if (startBurstConfig != null && startBurstConfig.enableCangMsg) {
                if (!TextUtils.isEmpty(str) || z11) {
                    String str2 = str == null ? "" : str;
                    if (str2.length() < 61) {
                        j(z10, str2, z11, i3, 0, 1);
                    } else {
                        String str3 = str2;
                        int length = str3.length() / this.f30749q;
                        if (str3.length() % this.f30749q != 0) {
                            length++;
                        }
                        int i10 = length;
                        for (int i11 = 0; i11 < i10; i11++) {
                            int length2 = str3.length();
                            int i12 = this.f30749q;
                            if (length2 % i12 == 0 || i11 != i10 - 1) {
                                strSubstring = str3.substring(i11 * i12, (i11 + 1) * i12);
                            } else {
                                int i13 = i12 * i11;
                                strSubstring = str3.substring(i13, (str3.length() % this.f30749q) + i13);
                            }
                            String str4 = strSubstring;
                            com.ugreen.unisdk.h6magic.custom.ota.a.c("synchronizedMsgToDevice1--", str4, "BleMsgManager");
                            j(z10, str4, z11, i3, i11, i10);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void h(int i3, byte[] bArr) {
        p169n2.a.b("BleMsgManager", "sendRequestMsgNoEncryption--btInitState--" + this.f30748p);
        if (i3 == 79 || this.f30748p) {
            if (bArr.length == 0) {
                F0.a.c(i3, "sendRequestMsgNoEncryption ignored empty msg, cmdType=", "BleMsgManager");
                return;
            }
            int i10 = this.k + 1;
            this.k = i10;
            if (i10 > 65535) {
                this.k = 0;
            }
            StringBuilder sb2 = new StringBuilder("sendRequestMsgNoEncryption--cmdType-222--");
            sb2.append(p078fc.b.f(p078fc.b.h(i3, 1)));
            sb2.append("--msg--");
            p058e3.a.c(sb2, bArr.length, "BleMsgManager");
            if (bArr.length < this.j - 6) {
                byte[] bArrI = p078fc.b.i(p078fc.b.i(p078fc.b.r(p000a.b.h(this.k, false).toString()), p078fc.b.q(i3, 1)), bArr);
                StringBuilder sb3 = new StringBuilder("sendRequestMsgNoEncryption--无需分包--send--");
                sb3.append(bArrI.length > 100 ? Integer.valueOf(bArrI.length) : p078fc.b.f(bArrI));
                p169n2.a.b("BleMsgManager", sb3.toString());
                this.f30736a.add(bArrI);
                p169n2.a.b("BleMsgManager", "msgList---" + this.f30736a.size() + "--mFileTransmissionState--" + f.a().g());
                if (this.f30736a.size() != 0) {
                    this.f30744l.removeMessages(102);
                    this.f30744l.sendEmptyMessage(102);
                }
                if (i3 == 127 && bArr.length >= 2 && bArr[0] == 0) {
                    byte b10 = bArr[1];
                }
            } else {
                p058e3.a.c(new StringBuilder("--split send--"), bArr.length, "BleMsgManager");
                int length = bArr.length;
                int i11 = this.j;
                int i12 = i11 - 8;
                int i13 = i11 - 9;
                int i14 = length - i13;
                int i15 = i14 / i12;
                int i16 = i15 + 1;
                int i17 = i14 % i12;
                if (i17 != 0) {
                    i16 = i15 + 2;
                }
                F0.a.c(i16, "frameTotal---", "BleMsgManager");
                byte[] bArrR = p078fc.b.r(p000a.b.h(this.k, true).toString());
                ArrayList arrayList = new ArrayList();
                int length2 = 0;
                for (int i18 = 0; i18 < i16; i18++) {
                    int i19 = i16 - 1;
                    byte[] bArrI2 = p078fc.b.i(p078fc.b.i(bArrR, p078fc.b.h(i19, 1)), p078fc.b.h(i18, 1));
                    byte[] bArr2 = new byte[i12];
                    if (i18 == 0) {
                        bArr2 = new byte[i13];
                        bArrI2 = p078fc.b.i(bArrI2, p078fc.b.h(i3, 1));
                    }
                    if (i17 != 0 && i18 == i19) {
                        bArr2 = new byte[i17];
                    }
                    System.arraycopy(bArr, length2, bArr2, 0, bArr2.length);
                    length2 += bArr2.length;
                    byte[] bArrI3 = p078fc.b.i(bArrI2, bArr2);
                    p169n2.a.b("BleMsgManager", "splitMsgData----len-" + bArrI3.length);
                    arrayList.add(bArrI3);
                    this.f30738d.add(bArrI3);
                }
                this.f30742h.put(Integer.valueOf(this.k), arrayList);
                p169n2.a.b("BleMsgManager", "msgSplitList---" + this.f30738d.size() + "--mFileTransmissionState--" + f.a().g());
                if (this.f30738d.size() != 0) {
                    if (f.a().g()) {
                        return;
                    }
                    this.f30743i = true;
                    this.f30744l.removeMessages(GifError.ERR_NO_IMAG_DSCR);
                    this.f30744l.sendEmptyMessage(GifError.ERR_NO_IMAG_DSCR);
                }
            }
        }
    }

    public final synchronized void i(String str, int i3, boolean z10, int i10, int i11, int i12) {
        p169n2.a.b("BleMsgManager", "enableCang-02-" + com.bumptech.glide.c.f19260a + "--" + str);
        StartBurstConfig startBurstConfig = com.bumptech.glide.c.f19262d;
        if (startBurstConfig != null && startBurstConfig.enableCangMsg) {
            byte[] bArrQ = p078fc.b.q(i3, 2);
            byte[] bytes = str.getBytes();
            h(75, p078fc.b.j(m(0), new byte[]{0}, p078fc.b.q(i10, 2), new byte[]{z10 ? (byte) 1 : (byte) 0}, new byte[]{(byte) (i11 & 255)}, new byte[]{(byte) (i12 & 255)}, bArrQ, p078fc.b.q(bytes.length, 2), bytes));
        }
    }

    public final synchronized void j(boolean z10, String str, boolean z11, int i3, int i10, int i11) {
        p169n2.a.b("BleMsgManager", "enableCang-12-" + com.bumptech.glide.c.f19262d + "--" + str);
        StartBurstConfig startBurstConfig = com.bumptech.glide.c.f19262d;
        if (startBurstConfig != null && startBurstConfig.enableCangMsg) {
            byte[] bArrQ = p078fc.b.q(0, 2);
            byte[] bytes = str.getBytes();
            h(75, p078fc.b.j(m(1), new byte[]{!z10 ? 1 : 0}, p078fc.b.q(i3, 2), new byte[]{z11 ? (byte) 1 : (byte) 0}, new byte[]{(byte) (i10 & 255)}, new byte[]{(byte) (i11 & 255)}, bArrQ, p078fc.b.q(bytes.length, 2), bytes));
        }
    }

    public final int k() {
        p058e3.a.c(new StringBuilder("BleMsgManager getMsgMtu---"), this.j, "BleMsgManager");
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v3 */
    public final synchronized void l(int i3, byte[] bArr) {
        byte[] bArr2 = bArr;
        synchronized (this) {
            if (i3 != 79) {
                if (!this.f30748p) {
                    return;
                }
            }
            if (bArr2 != null && bArr2.length != 0) {
                int i10 = 1;
                int i11 = this.k + 1;
                this.k = i11;
                int i12 = 65535;
                int i13 = 0;
                if (i11 > 65535) {
                    this.k = 0;
                }
                StringBuilder sb2 = new StringBuilder("sendRequestMsgNoEncryption--cmdType-222--");
                sb2.append(p078fc.b.f(p078fc.b.h(i3, 1)));
                sb2.append("--msg--");
                p058e3.a.c(sb2, bArr2.length, "BleMsgManager");
                if (bArr2.length < this.j - 6) {
                    byte[] bArrI = p078fc.b.i(p078fc.b.i(p078fc.b.r(p000a.b.h(this.k, false).toString()), p078fc.b.q(i3, 1)), bArr2);
                    StringBuilder sb3 = new StringBuilder("sendRequestMsgNoEncryption--无需分包--send--");
                    sb3.append(bArrI.length > 100 ? Integer.valueOf(bArrI.length) : p078fc.b.f(bArrI));
                    p169n2.a.b("BleMsgManager", sb3.toString());
                    this.f30736a.add(bArrI);
                    p169n2.a.b("BleMsgManager", "msgList---" + this.f30736a.size() + "--mFileTransmissionState--" + f.a().g());
                    if (this.f30736a.size() != 0) {
                        this.f30744l.removeMessages(102);
                        this.f30744l.sendEmptyMessage(102);
                    }
                } else {
                    this.f30740f.clear();
                    this.f30741g.clear();
                    this.f30739e = 0;
                    HashMap map = this.f30740f;
                    p169n2.a.b("BleMsgManager", "--split send--" + bArr2.length);
                    p058e3.a.c(new StringBuilder("sendFileData----需要分包发送--"), bArr2.length, "BleMsgManager");
                    int i14 = this.j + (-8);
                    int i15 = c.a().c.f35456m;
                    int length = bArr2.length / i15;
                    if (bArr2.length % i15 != 0) {
                        length++;
                    }
                    new ArrayList();
                    p169n2.a.b("BleMsgManager", "start--frame-bytes--groupPage--" + length + "--maxSize--" + i15);
                    int i16 = 0;
                    while (i16 < length) {
                        int i17 = this.k + i10;
                        this.k = i17;
                        if (i17 > i12) {
                            this.k = i13;
                        }
                        int i18 = this.k;
                        StringBuffer stringBufferH = p000a.b.h(i18, i10);
                        byte[] bArr3 = new byte[i15];
                        if (bArr2.length % i15 != 0 && i16 == length - 1) {
                            bArr3 = new byte[bArr2.length - (i16 * i15)];
                        }
                        System.arraycopy(bArr2, i16 * i15, bArr3, i13, bArr3.length);
                        byte[] bArr4 = new byte[i10];
                        bArr4[i13] = p078fc.b.h(i3, i10)[i13];
                        byte[] bArrI2 = p078fc.b.i(bArr4, bArr3);
                        p169n2.a.b("BleMsgManager", "fram-bytes-pageall-" + bArrI2.length);
                        ArrayList arrayList = new ArrayList();
                        int length2 = bArrI2.length / i14;
                        if (bArrI2.length % i14 != 0 && i16 == length - 1) {
                            length2++;
                        }
                        p169n2.a.b("BleMsgManager", "fram-key--" + i16 + "--frameTotal--" + length2);
                        int i19 = 0;
                        int length3 = 0;
                        while (i19 < length2) {
                            int i20 = length2 - 1;
                            int i21 = i15;
                            int i22 = length;
                            byte[] bArrI3 = p078fc.b.i(p078fc.b.i(p078fc.b.r(stringBufferH.toString()), p078fc.b.h(i20, 1)), p078fc.b.h(i19, 1));
                            byte[] bArr5 = new byte[i14];
                            if (bArrI2.length % i14 != 0 && i19 == i20 && i16 == i22 - 1) {
                                bArr5 = new byte[bArrI2.length % i14];
                            }
                            System.arraycopy(bArrI2, length3, bArr5, 0, bArr5.length);
                            length3 += bArr5.length;
                            arrayList.add(p078fc.b.i(bArrI3, bArr5));
                            i19++;
                            i15 = i21;
                            length = i22;
                        }
                        map.put(Integer.valueOf(i16), arrayList);
                        this.f30741g.put(Integer.valueOf(i16), Integer.valueOf(i18));
                        i16++;
                        bArr2 = bArr;
                        i13 = 0;
                        i15 = i15;
                        length = length;
                        i10 = 1;
                        i12 = 65535;
                    }
                    b(this.f30741g.containsKey(Integer.valueOf(this.f30739e)) ? ((Integer) this.f30741g.get(Integer.valueOf(this.f30739e))).intValue() : this.k);
                }
                return;
            }
            F0.a.c(i3, "sendRequestMsgNoEncryption2 ignored empty msg, cmdType=", "BleMsgManager");
        }
    }
}
