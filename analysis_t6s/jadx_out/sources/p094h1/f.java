package p094h1;

import Ba.c;
import M5.e;
import android.util.Log;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import com.doubaosdk.doubaoagentsdk.callback.BtMsgCallback;
import com.doubaosdk.doubaoagentsdk.callback.IFileSendProgressCallback;
import com.jieli.lib.gif.GifError;
import java.util.ArrayList;
import java.util.HashMap;
import p144l1.b;
import p144l1.d;
import p169n2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f30763s = AiAgentSdk.getInstance().getSdkPath() + "alibtsdk/device";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static f f30764t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30765a;
    public b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f30767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IFileSendProgressCallback f30768e;
    public Ba.b k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f30774m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public BtMsgCallback f30775n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public byte[] f30779r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30766b = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f30769f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f30770g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30771h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f30772i = 0;
    public int j = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f30773l = 4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final HashMap f30776o = new HashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f30777p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f30778q = 0;

    public static f a() {
        if (f30764t == null) {
            f30764t = new f();
        }
        return f30764t;
    }

    public final synchronized void b(int i3) {
        a.b("FileManage", "continueSendFile----" + this.f30766b + "--fileTransfering--" + this.f30771h);
        this.k.removeMessages(GifError.ERR_D_DATA_TOO_BIG);
        while (this.f30771h) {
            try {
                Thread.sleep(100L);
                a.b("FileManage", "有数据正在发送--等待--");
            } catch (InterruptedException e10) {
                a.b("FileManage", "InterruptedException----" + e10.getMessage());
            }
        }
        IFileSendProgressCallback iFileSendProgressCallback = this.f30768e;
        if (iFileSendProgressCallback != null) {
            iFileSendProgressCallback.onProgressChange((int) ((i3 / this.f30767d.f35461a) * 100.0f));
        }
        this.f30772i++;
        this.k.removeMessages(104);
        this.k.sendEmptyMessage(104);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x007b  */
    public final void c(String str) {
        String strF;
        p058e3.a.c(new StringBuilder("sendFileToDevice--fileTransmissionState--"), this.f30766b, "FileManage");
        if (this.f30766b != 0) {
            return;
        }
        this.f30765a = str;
        IFileSendProgressCallback iFileSendProgressCallback = this.f30768e;
        if (iFileSendProgressCallback != null) {
            iFileSendProgressCallback.onProgressChange(0);
            this.f30768e.onFileSendStateChange(1);
        }
        this.f30766b = 1;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(p078fc.b.f(p078fc.b.q(240, 1)));
        if (this.f30765a.contains("&&&")) {
            stringBuffer.append("02");
            String str2 = this.f30765a.split("&&&")[1];
            int iLastIndexOf = str2.lastIndexOf("/");
            if (iLastIndexOf >= 0) {
                String strK = D0.c.k("/", str2.substring(0, iLastIndexOf));
                a.b("FileManage", "sendP---" + strK);
                strF = p078fc.b.f(strK.getBytes());
            } else {
                strF = "00";
            }
        } else {
            strF = "00";
        }
        stringBuffer.append(strF);
        a.a().h(66, p078fc.b.r(stringBuffer.toString()));
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0393  */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x055f, code lost:
    
        if (r4.equals(r12) != false) goto L216;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(p144l1.b r20, p144l1.a r21) {
        /*
            Method dump skipped, instruction units count: 1865
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p094h1.f.d(l1.b, l1.a):void");
    }

    public final void e(byte[] bArr) {
        a.b("FileManage", "sendFileNoSplit--无需分包--");
        if (this.f30766b != 4) {
            return;
        }
        a aVarA = a.a();
        int i3 = aVarA.k + 1;
        aVarA.k = i3;
        if (i3 > 65535) {
            aVarA.k = 0;
        }
        StringBuffer stringBufferH = p000a.b.h(aVarA.k, false);
        stringBufferH.append(p078fc.b.f(p078fc.b.q(66, 1)));
        stringBufferH.append(p078fc.b.f(bArr));
        a.b("FileManage", "sendFileNoSplit--无需分包--send--" + stringBufferH.toString());
        this.f30770g.add(p078fc.b.r(stringBufferH.toString()));
        this.k.removeMessages(103);
        this.k.sendEmptyMessage(103);
    }

    public final void f(int i3) {
        IFileSendProgressCallback iFileSendProgressCallback;
        p058e3.a.c(new StringBuilder("---fileFinish----"), this.f30766b, "FileManage");
        int i10 = this.f30766b;
        if (i10 != 6 && i10 != 0 && (iFileSendProgressCallback = this.f30768e) != null) {
            iFileSendProgressCallback.onProgressChange(i3);
            this.f30768e.onFileSendStateChange(4);
        }
        Ba.b bVar = this.k;
        if (bVar != null) {
            bVar.removeMessages(104);
            this.k.removeMessages(103);
        }
        this.f30766b = 0;
        this.f30771h = false;
        this.f30772i = 0;
        this.f30777p = 0;
        this.f30770g.clear();
        this.f30769f.clear();
        this.f30776o.clear();
    }

    public final boolean g() {
        p058e3.a.c(new StringBuilder("mFileTransmissionState="), this.f30766b, "FileManage");
        int i3 = this.f30766b;
        return i3 == 4 || i3 == 5;
    }

    public final void h() {
        byte[] bArr;
        d dVar = this.f30767d;
        if (dVar == null || (bArr = dVar.f35465f) == null) {
            a.b("FileManage", "mBleFileInfo is null");
            return;
        }
        Log.d("FileManage", "sendFileData----content--" + bArr.length);
        int iMin = Math.min((a.a().k() + (-3)) * 88, c.a().c.f35456m) - 2;
        byte[] bArr2 = new byte[iMin];
        int i3 = this.f30777p;
        if (iMin + i3 > bArr.length) {
            bArr2 = new byte[bArr.length - i3];
        }
        int length = bArr2.length + i3;
        System.arraycopy(bArr, i3, bArr2, 0, bArr2.length);
        new Thread(new e(this, length, 4)).start();
        byte[] bArrI = p078fc.b.i(new byte[]{66, 2}, bArr2);
        StringBuilder sb2 = new StringBuilder("sendFileData---");
        sb2.append(bArrI.length);
        sb2.append("--receiverLen--");
        p058e3.a.c(sb2, this.f30777p, "FileManage");
        int i10 = this.j - 8;
        ArrayList arrayList = new ArrayList();
        int length2 = bArrI.length / i10;
        if (bArrI.length % i10 != 0) {
            length2++;
        }
        Log.d("FileManage", "--frameTotal--" + length2);
        a aVarA = a.a();
        int i11 = aVarA.k + 1;
        aVarA.k = i11;
        if (i11 > 65535) {
            aVarA.k = 0;
        }
        int i12 = aVarA.k;
        this.f30778q = i12;
        StringBuffer stringBufferH = p000a.b.h(i12, true);
        int length3 = 0;
        for (int i13 = 0; i13 < length2; i13++) {
            int i14 = length2 - 1;
            byte[] bArrI2 = p078fc.b.i(p078fc.b.i(p078fc.b.r(stringBufferH.toString()), p078fc.b.h(i14, 1)), p078fc.b.h(i13, 1));
            byte[] bArr3 = new byte[i10];
            if (bArrI.length % i10 != 0 && i13 == i14) {
                int length4 = bArrI.length % i10;
                bArr3 = new byte[length4];
                StringBuilder sbP = D0.c.p(length4, "dataBytes--", "--pageAll.length % (mtu)==");
                sbP.append(bArrI.length % i10);
                Log.d("FileManage", sbP.toString());
            }
            System.arraycopy(bArrI, length3, bArr3, 0, bArr3.length);
            length3 += bArr3.length;
            arrayList.add(p078fc.b.i(bArrI2, bArr3));
        }
        this.f30769f.put(0, arrayList);
        Log.d("FileManage", "end--frame-bytes--");
    }

    public final void i(int i3) {
        this.k.removeMessages(GifError.ERR_D_DATA_TOO_BIG);
        p058e3.a.c(new StringBuilder("sendFileOver----"), this.f30766b, "FileManage");
        if (this.f30766b != 4) {
            return;
        }
        this.f30766b = 6;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(p078fc.b.f(p078fc.b.q(4, 1)));
        stringBuffer.append(p078fc.b.f(p078fc.b.q(i3, 1)));
        a.a().h(66, p078fc.b.r(stringBuffer.toString()));
    }
}
