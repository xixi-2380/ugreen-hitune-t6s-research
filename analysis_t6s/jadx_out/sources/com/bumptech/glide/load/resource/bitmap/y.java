package com.bumptech.glide.load.resource.bitmap;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.y1;
import androidx.fragment.app.C0910d0;
import androidx.recyclerview.widget.V0;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.zxing.NotFoundException;
import com.jieli.bmp_convert.ConvertResult;
import com.jieli.bmp_convert.OnConvertListener;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jmesh.blebase.utils.BleLruHashMap;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.journeyapps.barcodescanner.ViewfinderView;
import com.startburst.sdk.api.IRegisterCallback;
import com.startburst.sdk.core.auth.callback.IDeviceRegisterCallback;
import com.startburst.sdk.core.auth.model.DeviceRegisterRespBean;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import com.tencent.bugly.proguard.ah;
import com.tencent.bugly.proguard.al;
import com.tencent.mars.xlog.Log;
import com.topstep.wearkit.base.download.FileDownloadException;
import com.ugreen.iot.ui.dev.ManualScanDeviceActivity;
import com.ugreen.iot.ui.dialog.E;
import com.ugreen.iot.ui.dialog.F;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlinx.coroutines.flow.U0;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class y implements n, p229s2.a, com.facebook.imagepipeline.cache.j, p276x2.d, com.journeyapps.barcodescanner.a, ah, Nb.q, Callback, E, p212qa.d, OnConvertListener, com.ugreen.unisdk.h6magic.custom.ota.b, bleshadow.dagger.internal.b, IDeviceRegisterCallback, X2.a, Nb.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f19568b;
    public Object c;

    public /* synthetic */ y(int i3, Object obj, Object obj2) {
        this.f19567a = i3;
        this.f19568b = obj;
        this.c = obj2;
    }

    public static y A(InputStream inputStream) throws IOException {
        String str;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        byte b10 = dataInputStream.readByte();
        if (b10 == 1) {
            str = "arm64-v8a";
        } else if (b10 == 2) {
            str = "armeabi-v7a";
        } else if (b10 == 3) {
            str = "x86_64";
        } else {
            if (b10 != 4) {
                throw new RuntimeException(p167n.B.b(b10, "Unrecognized arch id: "));
            }
            str = "x86";
        }
        int i3 = dataInputStream.readShort() & 65535;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < i3; i10++) {
            byte[] bArr = new byte[dataInputStream.readShort() & 65535];
            dataInputStream.readFully(bArr);
            arrayList.add(new String(bArr, StandardCharsets.UTF_8));
        }
        return new y(str, arrayList);
    }

    public void B() {
        int connectionState;
        ArrayList arrayListT = t();
        for (int i3 = 0; i3 < arrayListT.size(); i3++) {
            com.jmesh.blebase.bluetooth.c cVar = (com.jmesh.blebase.bluetooth.c) arrayListT.get(i3);
            J5.e eVar = J5.d.f2913a;
            N5.b bVar = cVar.f23599i;
            if (bVar != null) {
                connectionState = ((BluetoothManager) eVar.f2919f).getConnectionState(bVar.f3748a, 7);
            } else {
                eVar.getClass();
                connectionState = 0;
            }
            if (!(connectionState == 2)) {
                C(cVar);
            }
        }
    }

    public synchronized void C(com.jmesh.blebase.bluetooth.c cVar) {
        if (((BleLruHashMap) this.f19568b).containsKey(cVar.f())) {
            ((BleLruHashMap) this.f19568b).remove(cVar.f());
        }
    }

    public synchronized void D(com.jmesh.blebase.bluetooth.c cVar) {
        if (((HashMap) this.c).containsKey(cVar.f())) {
            ((HashMap) this.c).remove(cVar.f());
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0087  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c A[RETURN] */
    public float E(int i3, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = 1;
        boolean z10 = Math.abs(i12 - i10) > Math.abs(i11 - i3);
        if (z10) {
            i14 = i3;
            i13 = i10;
            i16 = i11;
            i15 = i12;
        } else {
            i13 = i3;
            i14 = i10;
            i15 = i11;
            i16 = i12;
        }
        int iAbs = Math.abs(i15 - i13);
        int iAbs2 = Math.abs(i16 - i14);
        int i19 = 2;
        int i20 = (-iAbs) / 2;
        int i21 = i13 < i15 ? 1 : -1;
        int i22 = i14 < i16 ? 1 : -1;
        int i23 = i15 + i21;
        int i24 = i13;
        int i25 = i14;
        int i26 = 0;
        while (i24 != i23) {
            boolean z11 = z10;
            if ((i26 == i18 ? i18 : 0) == ((p208q5.b) this.f19568b).c(z10 ? i25 : i24, z10 ? i24 : i25)) {
                if (i26 == 2) {
                    return ve.a.w(i24, i25, i13, i14);
                }
                i26++;
            }
            i20 += iAbs2;
            if (i20 > 0) {
                if (i25 == i16) {
                    i17 = 2;
                    if (i26 == i17) {
                        return ve.a.w(i23, i16, i13, i14);
                    }
                    return Float.NaN;
                }
                i25 += i22;
                i20 -= iAbs;
            }
            i24 += i21;
            iAbs = iAbs;
            z10 = z11;
            i18 = 1;
            i19 = 2;
        }
        i17 = i19;
        if (i26 == i17) {
            return ve.a.w(i23, i16, i13, i14);
        }
        return Float.NaN;
    }

    public float F(int i3, int i10, int i11, int i12) {
        float f10;
        float f11;
        p208q5.b bVar = (p208q5.b) this.f19568b;
        float fE = E(i3, i10, i11, i12);
        int i13 = i3 - (i11 - i3);
        int i14 = 0;
        if (i13 < 0) {
            f10 = i3 / (i3 - i13);
            i13 = 0;
        } else {
            int i15 = bVar.f37401a;
            if (i13 >= i15) {
                float f12 = ((i15 - 1) - i3) / (i13 - i3);
                int i16 = i15 - 1;
                f10 = f12;
                i13 = i16;
            } else {
                f10 = 1.0f;
            }
        }
        float f13 = i10;
        int i17 = (int) (f13 - ((i12 - i10) * f10));
        if (i17 < 0) {
            f11 = f13 / (i10 - i17);
        } else {
            int i18 = bVar.f37402b;
            if (i17 >= i18) {
                f11 = ((i18 - 1) - i10) / (i17 - i10);
                i14 = i18 - 1;
            } else {
                i14 = i17;
                f11 = 1.0f;
            }
        }
        return (E(i3, i10, (int) (((i13 - i3) * f11) + i3), i14) + fE) - 1.0f;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.n
    public void a(Bitmap bitmap, com.bumptech.glide.load.engine.bitmap_recycle.a aVar) throws IOException {
        IOException iOException = ((p071f2.d) this.c).f30293b;
        if (iOException != null) {
            if (bitmap == null) {
                throw iOException;
            }
            aVar.e(bitmap);
            throw iOException;
        }
    }

    @Override // com.facebook.imagepipeline.cache.j
    public p276x2.b b(Object obj, p276x2.b bVar) {
        ((com.facebook.imagepipeline.cache.l) this.c).B(obj);
        return ((com.facebook.imagepipeline.cache.j) this.f19568b).b(obj, bVar);
    }

    @Override // com.facebook.imagepipeline.cache.j
    public boolean c(D4.k kVar) {
        return ((com.facebook.imagepipeline.cache.j) this.f19568b).c(kVar);
    }

    @Override // com.journeyapps.barcodescanner.a
    public void e(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.zxing.g gVar = (com.google.zxing.g) it.next();
            ViewfinderView viewfinderView = ((DecoratedBarcodeView) this.c).f23612b;
            if (viewfinderView.f23619g.size() < 20) {
                viewfinderView.f23619g.add(gVar);
            }
        }
        ((com.journeyapps.barcodescanner.a) this.f19568b).e(list);
    }

    @Override // com.ugreen.iot.ui.dialog.E
    public void f() {
        ManualScanDeviceActivity manualScanDeviceActivity = (ManualScanDeviceActivity) this.f19568b;
        int i3 = ManualScanDeviceActivity.f28486q;
        String strJ = manualScanDeviceActivity.f28352b.j("AppUpdateFileUrl", "");
        kotlin.jvm.internal.h.d(strJ);
        if (!kotlin.text.q.N0(strJ)) {
            manualScanDeviceActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strJ)));
        }
        ((F) this.c).dismiss();
    }

    @Override // com.facebook.imagepipeline.cache.j
    public int g(p242t2.e eVar) {
        return ((com.facebook.imagepipeline.cache.j) this.f19568b).g(eVar);
    }

    @Override // com.facebook.imagepipeline.cache.j
    public p276x2.b get(Object obj) {
        com.facebook.imagepipeline.cache.l lVar = (com.facebook.imagepipeline.cache.l) this.c;
        p276x2.b bVar = ((com.facebook.imagepipeline.cache.j) this.f19568b).get(obj);
        if (bVar == null) {
            lVar.x(obj);
            return bVar;
        }
        lVar.k(obj);
        return bVar;
    }

    @Override // X2.a
    public Z2.b h(Z2.g encodedImage, int i3, Z2.k kVar, T2.b options) {
        kotlin.jvm.internal.h.g(encodedImage, "encodedImage");
        kotlin.jvm.internal.h.g(options, "options");
        try {
            String str = encodedImage.k;
            if (str == null) {
                throw new IllegalStateException("No source in encoded image");
            }
            int iV = v(str);
            Resources resources = (Resources) this.f19568b;
            ThreadLocal threadLocal = p081g0.k.f30444a;
            Drawable drawable = resources.getDrawable(iV, null);
            if (drawable == null) {
                return null;
            }
            Z2.f fVar = new Z2.f();
            fVar.f6485d = drawable;
            return fVar;
        } catch (Throwable th) {
            p252u2.a.g("XmlFormatDecoder", "Cannot decode xml", th);
            return null;
        }
    }

    @Override // p229s2.a
    public void i(File file) {
        C1.i iVarH = com.facebook.cache.disk.c.h((com.facebook.cache.disk.c) this.c, file);
        if (iVarH == null || iVarH.f553b != ".cnt") {
            return;
        }
        ((ArrayList) this.f19568b).add(new com.facebook.cache.disk.a(iVarH.c, file));
    }

    @Override // com.journeyapps.barcodescanner.a
    public void j(com.journeyapps.barcodescanner.b bVar) {
        ((com.journeyapps.barcodescanner.a) this.f19568b).j(bVar);
    }

    @Override // p212qa.d
    public void k(BluetoothDevice bluetoothDevice, byte[] bArr) {
        ((p056e1.h) this.f19568b).k(bluetoothDevice, bArr);
    }

    @Override // Nb.s
    public Nb.r l(Nb.o oVar) {
        return oVar.a((Nb.s) this.f19568b).a((Nb.s) this.c);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.n
    public void n() {
        w wVar = (w) this.f19568b;
        synchronized (wVar) {
            wVar.c = wVar.f19561a.length;
        }
    }

    @Override // Nb.q
    public void o(Nb.p pVar) {
        String strSubstring;
        Ne.b bVar = Ne.d.f3853a;
        StringBuilder sb2 = new StringBuilder("start download:");
        String str = (String) this.f19568b;
        bVar.e(d1.p(str, " md5:null", sb2), new Object[0]);
        com.topstep.wearkit.base.download.c cVar = (com.topstep.wearkit.base.download.c) this.c;
        File file = cVar.f26957a;
        if (file == null) {
            pVar.tryOnError(new FileDownloadException(0, null, null, 6, null));
            return;
        }
        if (!file.exists() && !file.mkdirs()) {
            pVar.tryOnError(new FileDownloadException(2, null, null, 6, null));
            return;
        }
        if (!p000a.b.I(file)) {
            pVar.tryOnError(new FileDownloadException(1, null, null, 6, null));
            return;
        }
        String strSubstring2 = str.substring(kotlin.text.q.Q0(str, "/", 0, 6) + 1, str.length());
        kotlin.jvm.internal.h.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        int iQ0 = kotlin.text.q.Q0(strSubstring2, ".", 0, 6);
        if (iQ0 != -1) {
            strSubstring = strSubstring2.substring(iQ0, strSubstring2.length());
            kotlin.jvm.internal.h.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        } else {
            strSubstring = "";
        }
        cVar.a(pVar, new File(file, p000a.b.S(str).concat(strSubstring)), str);
    }

    @Override // com.startburst.sdk.core.auth.callback.IDeviceRegisterCallback
    public void onDeviceRegisterFailed(String str) {
        IRegisterCallback iRegisterCallback = (IRegisterCallback) this.f19568b;
        if (iRegisterCallback != null) {
            iRegisterCallback.onFail(str);
        }
    }

    @Override // com.startburst.sdk.core.auth.callback.IDeviceRegisterCallback
    public void onDeviceRegisterSuccess(DeviceRegisterRespBean deviceRegisterRespBean) {
        p169n2.a.a("onRegisteredResult ==> " + deviceRegisterRespBean.toString());
        Oe.b.f3950l = deviceRegisterRespBean.getDeviceSecret();
        IRegisterCallback iRegisterCallback = (IRegisterCallback) this.f19568b;
        if (iRegisterCallback != null) {
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                messageDigest.update(((String) this.c).getBytes());
                byte[] bArrDigest = messageDigest.digest();
                byte[] bytes = deviceRegisterRespBean.getDeviceSecret().getBytes();
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDigest, "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(1, secretKeySpec, new IvParameterSpec(bArr));
                String strF = p078fc.b.f(cipher.doFinal(bytes));
                String strF2 = p078fc.b.f(bArr);
                p169n2.a.b(p082g1.e.j, "encodeStr--" + strF);
                iRegisterCallback.onRegisterSuccess(strF + "&" + strF2);
            } catch (Exception e10) {
                p169n2.a.b(p082g1.e.j, "encodeStr-err-" + e10.getMessage());
                e10.printStackTrace();
            }
        }
    }

    @Override // p212qa.d
    public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        com.ugreen.unisdk.h6magic.custom.ota.g gVar = (com.ugreen.unisdk.h6magic.custom.ota.g) this.c;
        String str = "OTA版本获取失败：" + (baseError != null ? baseError.getMessage() : null);
        gVar.getClass();
        com.ugreen.unisdk.h6magic.custom.ota.g.c(str);
        ((p056e1.h) this.f19568b).onError(bluetoothDevice, baseError);
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException e10) {
        kotlin.jvm.internal.h.g(call, "call");
        kotlin.jvm.internal.h.g(e10, "e");
        ((Nb.p) this.f19568b).tryOnError(new FileDownloadException(0, null, e10, 3, null));
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        Nb.p pVar = (Nb.p) this.f19568b;
        kotlin.jvm.internal.h.g(call, "call");
        kotlin.jvm.internal.h.g(response, "response");
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null) {
            pVar.tryOnError(new FileDownloadException(0, "empty body", null, 5, null));
            return;
        }
        try {
            InputStream inputStreamByteStream = responseBodyBody.byteStream();
            try {
                com.topstep.wearkit.base.download.c.b(pVar, inputStreamByteStream, (File) this.c, responseBodyBody.getContentLength());
                inputStreamByteStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(inputStreamByteStream, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            pVar.tryOnError(new FileDownloadException(0, null, e10, 3, null));
        }
    }

    @Override // com.jieli.bmp_convert.OnConvertListener
    public void onStart(String str) {
        JL_Log.d(((com.ugreen.unisdk.h6magic.customdial.e) this.c).f29907e, "bitmapConvert start path = " + str);
        com.google.common.reflect.x xVar = (com.google.common.reflect.x) this.f19568b;
        if (xVar != null) {
            xVar.getClass();
        }
    }

    @Override // com.jieli.bmp_convert.OnConvertListener
    public void onStop(boolean z10, String str) {
    }

    public float p(com.google.zxing.qrcode.detector.c cVar, com.google.zxing.qrcode.detector.c cVar2) {
        int i3 = (int) cVar.f22156a;
        int i10 = (int) cVar.f22157b;
        int i11 = (int) cVar2.f22156a;
        int i12 = (int) cVar2.f22157b;
        float F5 = F(i3, i10, i11, i12);
        float F10 = F((int) cVar2.f22156a, i12, (int) cVar.f22156a, i10);
        if (Float.isNaN(F5)) {
            return F10 / 7.0f;
        }
        return Float.isNaN(F10) ? F5 / 7.0f : (F5 + F10) / 14.0f;
    }

    public void q() {
        this.f19568b = null;
        this.c = null;
    }

    public com.google.zxing.qrcode.detector.a r(float f10, int i3, float f11, int i10) throws NotFoundException {
        com.google.zxing.qrcode.detector.a aVarB;
        com.google.zxing.qrcode.detector.a aVarB2;
        int i11 = (int) (f11 * f10);
        int iMax = Math.max(0, i3 - i11);
        p208q5.b bVar = (p208q5.b) this.f19568b;
        int iMin = Math.min(bVar.f37401a - 1, i3 + i11) - iMax;
        float f12 = 3.0f * f10;
        if (iMin < f12) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iMax2 = Math.max(0, i10 - i11);
        int iMin2 = Math.min(bVar.f37402b - 1, i10 + i11) - iMax2;
        if (iMin2 < f12) {
            throw NotFoundException.getNotFoundInstance();
        }
        p208q5.b bVar2 = (p208q5.b) this.f19568b;
        com.google.zxing.qrcode.detector.b bVar3 = new com.google.zxing.qrcode.detector.b(bVar2, iMax, iMax2, iMin, iMin2, f10, (com.google.zxing.h) this.c);
        int i12 = bVar3.f22245e;
        int i13 = bVar3.c;
        int i14 = i12 + i13;
        int i15 = bVar3.f22246f;
        int i16 = (i15 / 2) + bVar3.f22244d;
        int[] iArr = new int[3];
        for (int i17 = 0; i17 < i15; i17++) {
            int i18 = ((i17 & 1) == 0 ? (i17 + 1) / 2 : -((i17 + 1) / 2)) + i16;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i19 = i13;
            while (i19 < i14 && !bVar2.c(i19, i18)) {
                i19++;
            }
            int i20 = 0;
            while (i19 < i14) {
                if (!bVar2.c(i19, i18)) {
                    if (i20 == 1) {
                        i20++;
                    }
                    iArr[i20] = iArr[i20] + 1;
                } else if (i20 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i20 != 2) {
                    i20++;
                    iArr[i20] = iArr[i20] + 1;
                } else {
                    if (bVar3.a(iArr) && (aVarB2 = bVar3.b(i18, i19, iArr)) != null) {
                        return aVarB2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i20 = 1;
                }
                i19++;
            }
            if (bVar3.a(iArr) && (aVarB = bVar3.b(i18, i14, iArr)) != null) {
                return aVarB;
            }
        }
        ArrayList arrayList = bVar3.f22243b;
        if (arrayList.isEmpty()) {
            throw NotFoundException.getNotFoundInstance();
        }
        return (com.google.zxing.qrcode.detector.a) arrayList.get(0);
    }

    @Override // p276x2.d
    public void release(Object obj) {
        com.facebook.imagepipeline.cache.i iVar = (com.facebook.imagepipeline.cache.i) this.c;
        com.facebook.imagepipeline.cache.e eVar = (com.facebook.imagepipeline.cache.e) this.f19568b;
        synchronized (iVar) {
            synchronized (iVar) {
                p242t2.g.e(eVar.c > 0);
                eVar.c--;
            }
            p276x2.b.m(iVar.h(eVar));
            iVar.e();
            iVar.d();
        }
        synchronized (iVar) {
            try {
                if (!eVar.f20044d && eVar.c == 0) {
                    iVar.f20052a.w(eVar.f20042a, eVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        p276x2.b.m(iVar.h(eVar));
        iVar.e();
        iVar.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized com.jmesh.blebase.bluetooth.c s(N5.b bVar) {
        if (bVar != null) {
            if (((BleLruHashMap) this.f19568b).containsKey(Integer.valueOf(bVar.f3751e))) {
                return (com.jmesh.blebase.bluetooth.c) ((BleLruHashMap) this.f19568b).get(Integer.valueOf(bVar.f3751e));
            }
        }
        return null;
    }

    public synchronized ArrayList t() {
        ArrayList arrayList;
        arrayList = new ArrayList(((BleLruHashMap) this.f19568b).values());
        Collections.sort(arrayList, new P0.a(12));
        return arrayList;
    }

    public String toString() {
        switch (this.f19567a) {
            case 7:
                Formatter formatter = new Formatter();
                try {
                    int i3 = 0;
                    for (V0 v1 : (V0[]) this.c) {
                        if (v1 == null) {
                            formatter.format("%3d:    |   %n", Integer.valueOf(i3));
                            i3++;
                        } else {
                            formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i3), Integer.valueOf(v1.f13432f), Integer.valueOf(v1.f13431e));
                            i3++;
                        }
                    }
                    String string = formatter.toString();
                    formatter.close();
                    return string;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            formatter.close();
                            break;
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            default:
                return super.toString();
        }
    }

    public V0 u(int i3) {
        V0 v1;
        V0 v3;
        V0[] v0Arr = (V0[]) this.c;
        V0 v8 = v0Arr[x(i3)];
        if (v8 != null) {
            return v8;
        }
        for (int i10 = 1; i10 < 5; i10++) {
            int iX = x(i3) - i10;
            if (iX >= 0 && (v3 = v0Arr[iX]) != null) {
                return v3;
            }
            int iX2 = x(i3) + i10;
            if (iX2 < v0Arr.length && (v1 = v0Arr[iX2]) != null) {
                return v1;
            }
        }
        return null;
    }

    public int v(String str) {
        Integer numW0;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.c;
        Object obj = concurrentHashMap.get(str);
        if (obj == null) {
            Uri uri = Uri.parse(str);
            kotlin.jvm.internal.h.f(uri, "parse(...)");
            if (!TmpConstant.KEY_IOT_PERFORMANCE_EVENT_RES.equals(B2.b.b(uri)) && !"android.resource".equals(B2.b.b(uri))) {
                throw new IllegalStateException(("Unsupported uri " + uri).toString());
            }
            List<String> pathSegments = uri.getPathSegments();
            kotlin.jvm.internal.h.f(pathSegments, "getPathSegments(...)");
            String str2 = (String) kotlin.collections.s.M0(pathSegments);
            if (str2 == null || (numW0 = kotlin.text.x.w0(str2)) == null) {
                throw new IllegalStateException(("Unable to read resource ID from " + uri.getPath()).toString());
            }
            concurrentHashMap.put(str, numW0);
            obj = numW0;
        }
        return ((Number) obj).intValue();
    }

    public boolean w() {
        return ((com.jakewharton.rxrelay3.c) this.f19568b).w() || ((com.jakewharton.rxrelay3.c) this.c).w();
    }

    public int x(int i3) {
        return i3 - ((com.google.zxing.pdf417.decoder.b) this.f19568b).f22217h;
    }

    public void y(int i3, String errorMsg) {
        kotlin.jvm.internal.h.g(errorMsg, "errorMsg");
        String log = "OTA失败：" + i3 + " " + errorMsg;
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.e("FatFileHelper", log);
        com.ugreen.unisdk.h6magic.custom.ota.g gVar = com.bumptech.glide.d.k;
        int i10 = 0;
        if (gVar != null) {
            gVar.a(null);
            byte[] bArrArray = ByteBuffer.allocate(3).order(ByteOrder.BIG_ENDIAN).put((byte) -96).put((byte) 1).put((byte) 1).array();
            kotlin.jvm.internal.h.f(bArrArray, "array(...)");
            gVar.b(new com.ugreen.unisdk.h6magic.custom.ota.e(gVar, i10), false, bArrArray);
        }
        ((com.ugreen.webview.refactor.j) this.c).invoke(0);
    }

    public void z(boolean z10) {
        com.google.common.reflect.x xVar = (com.google.common.reflect.x) this.f19568b;
        U0 u3 = (U0) xVar.f22065b;
        Boolean boolValueOf = Boolean.valueOf(z10);
        u3.getClass();
        u3.l(null, boolValueOf);
        if (z10) {
            ((LinkedHashSet) xVar.c).clear();
        }
    }

    public y(Nb.p pVar, com.topstep.wearkit.base.download.d dVar, File file) {
        this.f19567a = 13;
        this.f19568b = pVar;
        this.c = file;
    }

    @Override // com.jieli.bmp_convert.OnConvertListener
    public void onStop(ConvertResult convertResult, String str) {
        com.google.common.reflect.x xVar = (com.google.common.reflect.x) this.f19568b;
        JL_Log.w(((com.ugreen.unisdk.h6magic.customdial.e) this.c).f29907e, "bitmapConvert onStop result = " + convertResult.isConvertSuccess() + ", output = ");
        if (convertResult.isConvertSuccess()) {
            new Handler().postDelayed(new D4.t(19, (com.ugreen.unisdk.h6magic.jl.operate.c) xVar.f22065b, (String) xVar.c, (com.google.common.reflect.x) xVar.f22066d), 2000L);
        } else {
            new BaseError(3, "Image conversion failed.");
            xVar.w();
        }
    }

    public /* synthetic */ y(Object obj, int i3, Object obj2, boolean z10) {
        this.f19567a = i3;
        this.f19568b = obj2;
        this.c = obj;
    }

    public y(Resources resources) {
        this.f19567a = 27;
        kotlin.jvm.internal.h.g(resources, "resources");
        this.f19568b = resources;
        this.c = new ConcurrentHashMap();
    }

    @Override // p123j1.a
    public Object get() {
        return new p045d6.f((p098h6.a) ((p123j1.a) this.f19568b).get(), (p074f6.h) ((y1) this.c).get());
    }

    @Override // com.tencent.bugly.proguard.ah
    public void a(boolean z10, String str) {
        if (z10) {
            al.c("[UserInfo] Successfully uploaded user info.", new Object[0]);
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (UserInfoBean userInfoBean : (List) this.f19568b) {
                userInfoBean.f26248f = jCurrentTimeMillis;
                ((com.tencent.bugly.proguard.r) this.c).a(userInfoBean, true);
            }
        }
    }

    public y(int i3) {
        this.f19567a = i3;
        switch (i3) {
            case 9:
                J5.d.f2913a.getClass();
                this.f19568b = new BleLruHashMap(7);
                this.c = new HashMap();
                break;
            case 24:
                this.f19568b = new com.jakewharton.rxrelay3.c();
                this.c = new com.jakewharton.rxrelay3.c();
                break;
            case 25:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.f19568b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
        }
    }

    public y(com.google.zxing.pdf417.decoder.b bVar) {
        this.f19567a = 7;
        this.f19568b = new com.google.zxing.pdf417.decoder.b(bVar);
        this.c = new V0[(bVar.f22218i - bVar.f22217h) + 1];
    }

    public y(String str, ArrayList arrayList) {
        this.f19567a = 5;
        this.f19568b = str;
        this.c = Collections.unmodifiableList(arrayList);
    }

    public y(com.ugreen.iot.ui.fragment.c cVar) {
        this.f19567a = 16;
        this.f19568b = cVar.registerForActivityResult(new C0910d0(3), new D4.k(this, 25));
        this.c = new ArrayList();
    }

    @Override // p229s2.a
    public void d(File file) {
    }

    @Override // p229s2.a
    public void m(File file) {
    }

    public y(p208q5.b bVar) {
        this.f19567a = 8;
        this.f19568b = bVar;
    }

    public y(com.ugreen.unisdk.h6magic.customdial.e eVar, com.google.common.reflect.x xVar, String str) {
        this.f19567a = 21;
        this.c = eVar;
        this.f19568b = xVar;
    }

    public y(com.facebook.cache.disk.c cVar) {
        this.f19567a = 1;
        this.c = cVar;
        this.f19568b = new ArrayList();
    }
}
