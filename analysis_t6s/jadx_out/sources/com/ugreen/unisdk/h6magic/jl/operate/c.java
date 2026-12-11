package com.ugreen.unisdk.h6magic.jl.operate;

import A.n;
import N3.B;
import N3.C0240e;
import N3.D;
import Nb.A;
import Z1.o;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.widget.Toast;
import androidx.appcompat.widget.C0353u;
import androidx.appcompat.widget.V;
import androidx.compose.runtime.AbstractC0659a;
import androidx.compose.runtime.Q0;
import androidx.compose.ui.text.font.C;
import coil.i;
import coil.util.p;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.engine.r;
import com.bumptech.glide.load.resource.bitmap.C1042d;
import com.bumptech.glide.load.resource.bitmap.v;
import com.bumptech.glide.load.resource.bitmap.w;
import com.bumptech.glide.load.resource.bitmap.y;
import com.doubaosdk.doubaoagentsdk.api.IAliBt;
import com.doubaosdk.doubaoagentsdk.domain.FGSInfoConfig;
import com.doubaosdk.doubaoagentsdk.domain.SendData;
import com.doubaosdk.doubaoagentsdk.domain.Sid;
import com.facebook.imagepipeline.producers.Q;
import com.facebook.imagepipeline.producers.S;
import com.facebook.react.modules.core.PermissionListener;
import com.google.gson.Gson;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.lib.gif.GifConverter;
import com.polidea.rxandroidble3.RxBleConnection$RxBleConnectionState;
import com.quick.qt.analytics.pro.u;
import com.reactnativecommunity.webview.q;
import com.realsil.sdk.bbpro.params.StatusIndex;
import com.swmansion.rnscreens.Y;
import com.ugreen.aiaudio.vendor.joygem.s;
import com.ugreen.iot.ui.dialog.E;
import com.ugreen.iot.ui.dialog.F;
import com.ugreen.iot.ui.user.ConnectUsActivity;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Hashtable;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.io.j;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.m;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class c implements Jd.b, Callback, Y1.a, bleshadow.dagger.internal.b, coil.network.e, v, PermissionListener, E, p212qa.d, A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f29910b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f29911d;

    public c(int i3) {
        this.f29909a = i3;
        switch (i3) {
            case 13:
                this.f29910b = new AtomicReference(androidx.compose.runtime.internal.b.f10760b);
                this.c = new Object();
                break;
            case 14:
            default:
                this.f29910b = new int[16];
                this.c = new int[16];
                this.f29911d = new int[16];
                break;
            case 15:
                this.f29910b = new SparseArray();
                break;
        }
    }

    public static void b(SendData sendData, Oe.b bVar) {
        try {
            String strSubstring = sendData.getData().substring(4);
            p169n2.a.a("sourceDat ==> " + strSubstring);
            String str = new String(A6.a.b(strSubstring));
            Log.d("DefaultDataHandler", "decodeData string ".concat(str));
            p169n2.a.b("DefaultDataHandler", "resData2 ==> ".concat(str));
            String strSubstring2 = str.substring(0, 11);
            String strSubstring3 = str.substring(11);
            String strSubstring4 = strSubstring3.substring(strSubstring3.length() - 40);
            String strSubstring5 = strSubstring3.substring(0, strSubstring3.length() - 40);
            p169n2.a.b("DefaultDataHandler", "passWd ==>   " + strSubstring4);
            p169n2.a.b("DefaultDataHandler", "productKey ==>   " + strSubstring2);
            p169n2.a.b("DefaultDataHandler", "deviceName ==>   " + strSubstring5);
            if (bVar != null) {
                bVar.doConnect(strSubstring2, strSubstring5, strSubstring4);
            }
        } catch (Exception e10) {
            Log.e("DefaultDataHandler", "处理接收飞鸟盾数据异常");
            e10.printStackTrace();
        }
    }

    public static final void h(c cVar, Network network, boolean z10) {
        m mVar;
        boolean z11;
        boolean z12 = false;
        for (Network network2 : ((ConnectivityManager) cVar.f29910b).getAllNetworks()) {
            if (h.b(network2, network)) {
                z11 = z10;
            } else {
                NetworkCapabilities networkCapabilities = ((ConnectivityManager) cVar.f29910b).getNetworkCapabilities(network2);
                z11 = networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            if (z11) {
                z12 = true;
                break;
            }
        }
        p pVar = (p) cVar.c;
        synchronized (pVar) {
            try {
                if (((i) pVar.f14476a.get()) != null) {
                    pVar.f14479e = z12;
                    mVar = m.f33901a;
                } else {
                    mVar = null;
                }
                if (mVar == null) {
                    pVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void m(SendData sendData, Oe.b bVar) {
        try {
            String strSubstring = sendData.getData().substring(4);
            p169n2.a.a("sourceDat ==> " + strSubstring);
            String str = new String(A6.a.b(strSubstring));
            Log.d("DefaultDataHandler", "decodeData string ".concat(str));
            p169n2.a.b("DefaultDataHandler", "resData2 ==> ".concat(str));
            String strSubstring2 = str.substring(0, 11);
            String strSubstring3 = str.substring(11);
            String strSubstring4 = strSubstring3.substring(strSubstring3.length() - 64);
            String strSubstring5 = strSubstring3.substring(0, strSubstring3.length() - 40);
            p169n2.a.b("DefaultDataHandler", "passWd ==>   " + strSubstring4);
            p169n2.a.b("DefaultDataHandler", "productKey ==>   " + strSubstring2);
            p169n2.a.b("DefaultDataHandler", "deviceName ==>   " + strSubstring5);
            if (bVar != null) {
                bVar.onSignUpdated(strSubstring4);
            }
        } catch (Exception e10) {
            Log.e("DefaultDataHandler", "处理接收TKN数据异常");
            e10.printStackTrace();
        }
    }

    public static c t(Context context, AttributeSet attributeSet, int[] iArr, int i3) {
        return new c(context, context.obtainStyledAttributes(attributeSet, iArr, i3, 0));
    }

    public static void x(String str) {
        l lVar = k.f33897a;
        String strValueOf = String.valueOf(lVar.b(c.class).w());
        h.d(str);
        Log.e(strValueOf, str);
        boolean z10 = com.ugreen.common.l.f27667a;
        com.tencent.mars.xlog.Log.e(String.valueOf(lVar.b(c.class).w()), str);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.v
    public Bitmap a(BitmapFactory.Options options) {
        w wVar = (w) ((com.bumptech.glide.load.data.h) this.f29910b).f19322b;
        wVar.reset();
        return BitmapFactory.decodeStream(wVar, null, options);
    }

    public void c(SendData sendData, Oe.b bVar, IAliBt iAliBt, Oe.a aVar) {
        IAliBt iAliBt2;
        String str;
        String str2;
        String str3;
        String str4;
        try {
            JSONObject jSONObject = new JSONObject(sendData.getData());
            String string = jSONObject.getString("msg_type");
            p169n2.a.b("DefaultDataHandler", "FGS msg_type:" + string);
            if (string.equals("FGS_MSG_TYPE_START_FGS_RESP")) {
                str2 = "timestamp ";
                String string2 = jSONObject.getString("tripplestatus");
                str4 = "deviceName ";
                String string3 = jSONObject.getString("sdk_ver");
                str = string;
                str3 = "productKey ";
                ((Context) this.c).getSharedPreferences("deviceAuthInfo", 0).edit().putString("deviceVersion", string3).apply();
                p169n2.a.b("DefaultDataHandler", "DeviceVersion ==> " + string3);
                Log.d("DefaultDataHandler", "trippleStatus:" + string2);
                Log.d("DefaultDataHandler", "sidver:" + jSONObject.getString("sidver"));
                if (string2.equals("needfetch")) {
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    try {
                        iAliBt2 = iAliBt;
                        try {
                            iAliBt2.sendData(Tb.a.a(Sid.FGS, new JSONStringer().object().key("msg_type").value("FGS_MSG_TYPE_START_LP_AUTH_REQ").key("timeStamp").value(strValueOf).key("sidver").value(1L).key("message").value("success").endObject().toString()), new G1.d(aVar, 12));
                        } catch (JSONException e10) {
                            e = e10;
                            e.printStackTrace();
                        }
                    } catch (JSONException e11) {
                        e = e11;
                        iAliBt2 = iAliBt;
                    }
                    FGSInfoConfig.sTimeStamp = strValueOf;
                } else {
                    iAliBt2 = iAliBt;
                    aVar.onFgsCheckSuccess();
                }
            } else {
                iAliBt2 = iAliBt;
                str = string;
                str2 = "timestamp ";
                str3 = "productKey ";
                str4 = "deviceName ";
            }
            String str5 = str;
            if (str5.equals("FGS_MSG_TYPE_START_LP_AUTH_RESP")) {
                String string4 = jSONObject.getString("productKey");
                String string5 = jSONObject.getString("deviceName");
                String string6 = jSONObject.getString("timeStamp");
                String string7 = jSONObject.getString(TmpConstant.KEY_SIGN_VALUE);
                jSONObject.getString("signmethod");
                String string8 = jSONObject.getString("sonce");
                jSONObject.getString("ver");
                Log.d("DefaultDataHandler", str3 + string4);
                Log.d("DefaultDataHandler", str4 + string5);
                Log.d("DefaultDataHandler", str2 + string6);
                Log.d("DefaultDataHandler", "sign " + string7);
                Log.d("DefaultDataHandler", "sonce " + string8);
                p169n2.a.b("DefaultDataHandler", "FGSInfoConfig.sDeviceName ==> " + FGSInfoConfig.sDeviceName);
                p169n2.a.b("DefaultDataHandler", "FGSInfoConfig.sDeviceSecret ==> " + FGSInfoConfig.sDeviceSecret);
                p169n2.a.b("DefaultDataHandler", "FGSInfoConfig.sProductKey ==> " + FGSInfoConfig.sProductKey);
                if (TextUtils.isEmpty(FGSInfoConfig.sDeviceName) || !FGSInfoConfig.sDeviceName.equals(string5) || TextUtils.isEmpty(FGSInfoConfig.sDeviceSecret) || TextUtils.isEmpty(FGSInfoConfig.sProductKey) || !FGSInfoConfig.sProductKey.equals(string4)) {
                    FGSInfoConfig.sDeviceName = "";
                    FGSInfoConfig.sDeviceSecret = "";
                    FGSInfoConfig.sProductKey = "";
                    p169n2.a.b("DefaultDataHandler", "注册设备...");
                    bVar.doRegister(string4, string5, string7, string6, string8, new A3.a(23, iAliBt2, aVar));
                } else {
                    p169n2.a.b("DefaultDataHandler", "有三元组缓存信息，说明已经注册过了，不进行注册，直接返回注册给蓝牙设备");
                    try {
                        String str6 = FGSInfoConfig.sDeviceName;
                        String str7 = FGSInfoConfig.sDeviceSecret;
                        String str8 = FGSInfoConfig.sProductKey;
                        String str9 = FGSInfoConfig.sTimeStamp;
                        if (TextUtils.isEmpty(string8)) {
                            string8 = FGSInfoConfig.sonce;
                        }
                        iAliBt2.sendData(FGSInfoConfig.fgs2Byte(str6, str7, str8, str9, string8), new Ac.e(aVar, 11));
                    } catch (JSONException e12) {
                        e12.printStackTrace();
                    }
                }
            }
            if (str5.equals("FGS_MSG_TYPE_DS_DOWNLOAD_RESP")) {
                String string9 = jSONObject.getString("message");
                String string10 = jSONObject.getString("sidver");
                Log.d("DefaultDataHandler", "message " + string9);
                Log.d("DefaultDataHandler", "sidver " + string10);
                if (string9.equals("success")) {
                    aVar.onFgsCheckSuccess();
                    Log.d("DefaultDataHandler", "device is received deviceSecret, it is ".concat(string9));
                } else {
                    Log.d("DefaultDataHandler", "device receive deviceSecret is failed, it is ".concat(string9));
                    aVar.onFgsCheckFailed("device receive deviceSecret is failed", 0);
                }
            }
        } catch (JSONException e13) {
            e13.printStackTrace();
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, org.bouncycastle.crypto.d] */
    @Override // Jd.b
    public Kd.c d(Jd.c cVar) {
        Hd.a aVar = (Hd.a) this.f29910b;
        byte[] bArr = (byte[]) this.f29911d;
        byte[] bArr2 = (byte[]) this.c;
        Kd.a aVar2 = new Kd.a();
        Hashtable hashtable = Kd.d.f3138a;
        String str = aVar.f2539a.b() + "/HMAC";
        if (256 > ((Integer) Kd.d.f3138a.get(str.substring(0, str.indexOf("/")))).intValue()) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        }
        if (cVar.j() < 256) {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
        aVar2.f3129f = 256;
        aVar2.f3127d = cVar;
        aVar2.f3128e = aVar;
        byte[] bArrF = cVar.f();
        if (bArrF.length < (256 + 7) / 8) {
            throw new IllegalStateException("Insufficient entropy provided by entropy source");
        }
        byte[] bArrE = org.bouncycastle.util.d.e(bArrF, bArr2, bArr);
        int i3 = aVar.f2540b;
        aVar2.f3125a = new byte[i3];
        byte[] bArr3 = new byte[i3];
        aVar2.f3126b = bArr3;
        Arrays.fill(bArr3, (byte) 1);
        aVar2.c((byte) 0, bArrE);
        if (bArrE != null) {
            aVar2.c((byte) 1, bArrE);
        }
        aVar2.c = 1L;
        return aVar2;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.v
    public void e() {
        w wVar = (w) ((com.bumptech.glide.load.data.h) this.f29910b).f19322b;
        synchronized (wVar) {
            wVar.c = wVar.f19561a.length;
        }
    }

    @Override // com.ugreen.iot.ui.dialog.E
    public void f() {
        ((F) this.f29910b).dismiss();
        ((ConnectUsActivity) this.f29911d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) this.c)));
    }

    @Override // com.bumptech.glide.load.resource.bitmap.v
    public int g() {
        List list = (List) this.f29911d;
        w wVar = (w) ((com.bumptech.glide.load.data.h) this.f29910b).f19322b;
        wVar.reset();
        return G2.a.u(list, wVar, (com.bumptech.glide.load.engine.bitmap_recycle.f) this.c);
    }

    @Override // p123j1.a
    public Object get() {
        switch (this.f29909a) {
            case 10:
                int iIntValue = Integer.valueOf(Build.VERSION.SDK_INT).intValue();
                p082g1.c cVar = (p082g1.c) this.f29910b;
                g6.p pVar = (g6.p) this.c;
                g6.p pVar2 = (g6.p) this.f29911d;
                if (iIntValue < 21) {
                    return (g6.m) cVar.get();
                }
                return iIntValue < 23 ? (g6.m) pVar.get() : (g6.m) pVar2.get();
            case 13:
                long id2 = Thread.currentThread().getId();
                if (id2 == AbstractC0659a.f10674b) {
                    return this.f29911d;
                }
                androidx.compose.runtime.internal.g gVar = (androidx.compose.runtime.internal.g) ((AtomicReference) this.f29910b).get();
                int iA = gVar.a(id2);
                if (iA >= 0) {
                    return gVar.c[iA];
                }
                return null;
            default:
                return ((Boolean) ((bleshadow.dagger.internal.c) this.f29910b).f13949a).booleanValue() ? (Ac.c) ((Y) this.c).get() : (Ac.c) ((com.ugreen.unisdk.h6magic.utlis.f) this.f29911d).get();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, org.bouncycastle.crypto.d] */
    @Override // Jd.b
    public String getAlgorithm() {
        return "HMAC-DRBG-" + G2.a.b(((Hd.a) this.f29910b).f2539a);
    }

    @Override // Y1.a
    public com.bumptech.glide.load.engine.A i(com.bumptech.glide.load.engine.A a2, N1.g gVar) {
        Drawable drawable = (Drawable) a2.get();
        if (drawable instanceof BitmapDrawable) {
            return ((n) this.c).i(C1042d.b(((BitmapDrawable) drawable).getBitmap(), (com.bumptech.glide.load.engine.bitmap_recycle.a) this.f29910b), gVar);
        }
        if (drawable instanceof X1.d) {
            return ((Y1.d) this.f29911d).i(a2, gVar);
        }
        return null;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.v
    public ImageHeaderParser$ImageType j() {
        List list = (List) this.f29911d;
        w wVar = (w) ((com.bumptech.glide.load.data.h) this.f29910b).f19322b;
        wVar.reset();
        return G2.a.x(list, wVar, (com.bumptech.glide.load.engine.bitmap_recycle.f) this.c);
    }

    @Override // p212qa.d
    public void k(BluetoothDevice bluetoothDevice, byte[] bArr) {
        com.ugreen.unisdk.h6magic.custom.ota.g gVar = (com.ugreen.unisdk.h6magic.custom.ota.g) this.f29910b;
        gVar.getClass();
        com.ugreen.unisdk.h6magic.custom.ota.g.c("发送文件数据 success......");
        String filePath = (String) this.c;
        h.g(filePath, "filePath");
        int i3 = 0;
        for (byte b10 : j.I0(new File(filePath))) {
            i3 ^= b10 << 8;
            for (int i10 = 0; i10 < 8; i10++) {
                i3 = ((32768 & i3) != 0 ? (i3 << 1) ^ u.a.f24532o : i3 << 1) & 65535;
            }
        }
        byte[] bArrArray = ByteBuffer.allocate(5).order(ByteOrder.BIG_ENDIAN).put(StatusIndex.STATUS_INDEX_LIGHT_SENSOR).put((byte) 2).putShort((short) i3).array();
        h.f(bArrArray, "array(...)");
        gVar.b(new com.ugreen.unisdk.h6magic.custom.ota.d(gVar, (y) this.f29911d, 0), false, bArrArray);
    }

    @Override // coil.network.e
    public boolean l() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f29910b;
        for (Network network : connectivityManager.getAllNetworks()) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    public void n(boolean z10) {
        Handler handler = g.f29931a;
        g.c("convertGIFCallBack ： " + z10);
        G1.b bVar = ((p185oa.b) this.f29910b).c;
        if (bVar != null) {
            bVar.l((String) this.c, new Y((com.ugreen.unisdk.h6magic.utlis.h) this.f29911d, 4));
        }
    }

    public ColorStateList o(int i3) {
        int resourceId;
        ColorStateList colorStateListD;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0 || (colorStateListD = T4.c.d(resourceId, (Context) this.f29910b)) == null) ? typedArray.getColorStateList(i3) : colorStateListD;
    }

    @Override // Nb.A
    public void onError(Throwable th) {
        p019b6.g.e(5, th, "Disconnect operation has been executed but finished with an error - considering disconnected.", new Object[0]);
        p074f6.h hVar = (p074f6.h) this.f29911d;
        Nb.p pVar = (Nb.p) this.f29910b;
        s sVar = (s) this.c;
        p019b6.a aVar = hVar.f30369g;
        aVar.f13882a.accept(RxBleConnection$RxBleConnectionState.DISCONNECTED);
        sVar.b();
        pVar.onComplete();
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException e10) {
        h.g(call, "call");
        h.g(e10, "e");
        R2.d.access$handleException((R2.d) this.c, call, e10, (S) this.f29911d);
    }

    @Override // com.facebook.react.modules.core.PermissionListener
    public boolean onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        q qVar = (q) this.f29911d;
        if (i3 != 1) {
            return false;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            Toast.makeText(qVar.f25199a, (String) this.c, 1).show();
        } else if (qVar.f25200b != null) {
            qVar.b((String) this.f29910b);
        }
        return true;
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) throws IOException {
        S s10 = (S) this.f29911d;
        R2.d dVar = (R2.d) this.c;
        h.g(call, "call");
        h.g(response, "response");
        R2.b bVar = (R2.b) this.f29910b;
        bVar.f4435g = SystemClock.elapsedRealtime();
        ResponseBody responseBodyBody = response.body();
        try {
            if (responseBodyBody == null) {
                R2.d.access$handleException(dVar, call, R2.d.access$makeExceptionFromResponse(dVar, "Response body null: " + response, response), s10);
                return;
            }
            try {
                if (response.getIsSuccessful()) {
                    Lazy lazy = T2.a.c;
                    T2.a aVarL = p206q2.a.l(response.header(HttpHeaders.Names.CONTENT_RANGE));
                    if (aVarL != null && (aVarL.f4810a != 0 || aVarL.f4811b != Integer.MAX_VALUE)) {
                        bVar.f20213e = aVarL;
                        bVar.f20212d = 8;
                    }
                    ((Q) s10).b(responseBodyBody.byteStream(), responseBodyBody.getContentLength() < 0 ? 0 : (int) responseBodyBody.getContentLength());
                } else {
                    R2.d.access$handleException(dVar, call, R2.d.access$makeExceptionFromResponse(dVar, "Unexpected HTTP code " + response, response), s10);
                }
            } catch (Exception e10) {
                R2.d.access$handleException(dVar, call, e10, s10);
            }
            responseBodyBody.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(responseBodyBody, th);
                throw th2;
            }
        }
    }

    @Override // Nb.A
    public void onSuccess(Object obj) {
        ((BluetoothGatt) obj).close();
        p074f6.h hVar = (p074f6.h) this.f29911d;
        Nb.p pVar = (Nb.p) this.f29910b;
        s sVar = (s) this.c;
        p019b6.a aVar = hVar.f30369g;
        aVar.f13882a.accept(RxBleConnection$RxBleConnectionState.DISCONNECTED);
        sVar.b();
        pVar.onComplete();
    }

    public Drawable p(int i3) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0) ? typedArray.getDrawable(i3) : kotlin.reflect.full.a.v(resourceId, (Context) this.f29910b);
    }

    public Drawable q(int i3) {
        int resourceId;
        Drawable drawableD;
        if (!((TypedArray) this.c).hasValue(i3) || (resourceId = ((TypedArray) this.c).getResourceId(i3, 0)) == 0) {
            return null;
        }
        C0353u c0353uA = C0353u.a();
        Context context = (Context) this.f29910b;
        synchronized (c0353uA) {
            drawableD = c0353uA.f7957a.d(context, resourceId, true);
        }
        return drawableD;
    }

    public Typeface r(int i3, int i10, V v3) {
        int resourceId = ((TypedArray) this.c).getResourceId(i3, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f29911d) == null) {
            this.f29911d = new TypedValue();
        }
        Context context = (Context) this.f29910b;
        TypedValue typedValue = (TypedValue) this.f29911d;
        ThreadLocal threadLocal = p081g0.k.f30444a;
        if (context.isRestricted()) {
            return null;
        }
        return p081g0.k.b(context, resourceId, typedValue, i10, v3, true, false);
    }

    public boolean s() {
        if (((Q0) this.f29910b).getValue() != this.f29911d) {
            return true;
        }
        c cVar = (c) this.c;
        return cVar != null && cVar.s();
    }

    @Override // coil.network.e
    public void shutdown() {
        ((ConnectivityManager) this.f29910b).unregisterNetworkCallback((o) this.f29911d);
    }

    public synchronized void u(b3.g gVar) {
        try {
            b3.g gVar2 = gVar.f13817a;
            b3.g gVar3 = gVar.f13819d;
            if (gVar2 != null) {
                gVar2.f13819d = gVar3;
            }
            if (gVar3 != null) {
                gVar3.f13817a = gVar2;
            }
            gVar.f13817a = null;
            gVar.f13819d = null;
            if (gVar == ((b3.g) this.c)) {
                this.c = gVar3;
            }
            if (gVar == ((b3.g) this.f29911d)) {
                this.f29911d = gVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void v() {
        ((TypedArray) this.c).recycle();
    }

    public void w(Object obj) {
        long id2 = Thread.currentThread().getId();
        if (id2 == AbstractC0659a.f10674b) {
            this.f29911d = obj;
            return;
        }
        synchronized (this.c) {
            androidx.compose.runtime.internal.g gVar = (androidx.compose.runtime.internal.g) ((AtomicReference) this.f29910b).get();
            int iA = gVar.a(id2);
            if (iA < 0) {
                ((AtomicReference) this.f29910b).set(gVar.b(id2, obj));
            } else {
                gVar.c[iA] = obj;
            }
        }
    }

    @Override // p212qa.d
    public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        y yVar = (y) this.f29911d;
        if (baseError == null) {
            yVar.y(1007, "OTA 文件数据发送失败。");
            return;
        }
        int code = baseError.getCode();
        String message = baseError.getMessage();
        h.f(message, "getMessage(...)");
        yVar.y(code, message);
    }

    public /* synthetic */ c(int i3, Object obj, Object obj2, Object obj3) {
        this.f29909a = i3;
        this.f29910b = obj;
        this.c = obj2;
        this.f29911d = obj3;
    }

    public /* synthetic */ c(int i3, boolean z10) {
        this.f29909a = i3;
    }

    public c(Context context) {
        this.f29909a = 3;
        this.f29910b = new Gson();
        this.c = context;
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, int i3, boolean z10) {
        this.f29909a = i3;
        this.f29911d = obj;
        this.f29910b = obj2;
        this.c = obj3;
    }

    public c(p185oa.b jlSdkPlugin) {
        this.f29909a = 0;
        h.g(jlSdkPlugin, "jlSdkPlugin");
        this.f29910b = jlSdkPlugin;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        h.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.c = executorServiceNewSingleThreadExecutor;
        this.f29911d = GifConverter.getInstance();
    }

    public c(Context context, TypedArray typedArray) {
        this.f29909a = 12;
        this.f29910b = context;
        this.c = typedArray;
    }

    public c(ConnectivityManager connectivityManager, p pVar) {
        this.f29909a = 16;
        this.f29910b = connectivityManager;
        this.c = pVar;
        o oVar = new o(this, 1);
        this.f29911d = oVar;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), oVar);
    }

    @Override // Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
    }

    public c(int i3, String str, ArrayList arrayList, byte[] bArr) {
        List listUnmodifiableList;
        this.f29909a = 11;
        this.f29910b = str;
        if (arrayList == null) {
            listUnmodifiableList = Collections.EMPTY_LIST;
        } else {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.c = listUnmodifiableList;
        this.f29911d = bArr;
    }

    public c(N3.f[] fVarArr) {
        this.f29909a = 2;
        B b10 = new B();
        D d10 = new D();
        d10.c = 1.0f;
        d10.f3547d = 1.0f;
        C0240e c0240e = C0240e.f3585e;
        d10.f3548e = c0240e;
        d10.f3549f = c0240e;
        d10.f3550g = c0240e;
        d10.f3551h = c0240e;
        ByteBuffer byteBuffer = N3.f.f3589a;
        d10.k = byteBuffer;
        d10.f3553l = byteBuffer.asShortBuffer();
        d10.f3554m = byteBuffer;
        d10.f3546b = -1;
        N3.f[] fVarArr2 = new N3.f[fVarArr.length + 2];
        this.f29910b = fVarArr2;
        System.arraycopy(fVarArr, 0, fVarArr2, 0, fVarArr.length);
        this.c = b10;
        this.f29911d = d10;
        fVarArr2[fVarArr.length] = b10;
        fVarArr2[fVarArr.length + 1] = d10;
    }

    public c(p071f2.k kVar, ArrayList arrayList, com.bumptech.glide.load.engine.bitmap_recycle.f fVar) {
        this.f29909a = 19;
        p071f2.f.c(fVar, "Argument must not be null");
        this.c = fVar;
        p071f2.f.c(arrayList, "Argument must not be null");
        this.f29911d = arrayList;
        this.f29910b = new com.bumptech.glide.load.data.h(kVar, fVar);
    }

    public c(androidx.compose.ui.text.font.D d10, c cVar) {
        this.f29909a = 14;
        this.f29910b = d10;
        this.c = cVar;
        this.f29911d = ((C) d10).f12246a;
    }

    public c(com.bumptech.glide.load.engine.n nVar, com.bumptech.glide.request.g gVar, r rVar) {
        this.f29909a = 18;
        this.f29911d = nVar;
        this.c = gVar;
        this.f29910b = rVar;
    }
}
