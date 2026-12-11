package Oe;

import D0.c;
import D1.e;
import Ee.n;
import Nb.p;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.text.TextUtils;
import androidx.compose.foundation.lazy.layout.z;
import androidx.compose.foundation.pager.o;
import androidx.compose.runtime.C0663c;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.MqttConfigure;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import com.doubaosdk.doubaoagentsdk.api.IAliLp;
import com.doubaosdk.doubaoagentsdk.callback.IAuthInfoUpdateCallback;
import com.doubaosdk.doubaoagentsdk.callback.IConnectCallback;
import com.doubaosdk.doubaoagentsdk.callback.IID2DispatchCallback;
import com.doubaosdk.doubaoagentsdk.callback.IRegisterCallback;
import com.doubaosdk.doubaoagentsdk.callback.ITransCodeDispatchCallback;
import com.startburst.sdk.common.utils.SignUtils;
import com.startburst.sdk.core.auth.StartBurstAuthImpl;
import com.startburst.sdk.resp.AuthInfoRes;
import java.io.File;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Ref$IntRef;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import p036cc.a56;
import p210q8.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements IAliLp {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static b f3947g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f3948h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f3949i;
    public static String j;
    public static String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f3950l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static long f3951m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static String f3952n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static String f3953o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3955b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f3958f;

    public b(Context context) {
        this.c = new ArrayList();
        this.f3956d = new ArrayList();
        this.f3957e = new ArrayList();
        this.f3954a = false;
        this.f3955b = context;
    }

    public static b a(Context context) {
        if (f3947g == null) {
            synchronized (b.class) {
                try {
                    if (f3947g == null) {
                        f3947g = new b(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f3947g;
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliLp
    public void addId2DispatchCallback(IID2DispatchCallback iID2DispatchCallback) {
        ArrayList arrayList = (ArrayList) this.f3956d;
        if (arrayList.contains(iID2DispatchCallback)) {
            return;
        }
        arrayList.add(iID2DispatchCallback);
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliLp
    public void addLpConnectStateCallback(IConnectCallback iConnectCallback) {
        p169n2.a.b("AliLpImpl", "addLpConnectStateCallback");
        ArrayList arrayList = (ArrayList) this.c;
        if (arrayList.contains(iConnectCallback)) {
            return;
        }
        arrayList.add(iConnectCallback);
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliLp
    public void addTransDispatchCallback(ITransCodeDispatchCallback iTransCodeDispatchCallback) {
        ArrayList arrayList = (ArrayList) this.f3957e;
        if (arrayList.contains(iTransCodeDispatchCallback)) {
            return;
        }
        arrayList.add(iTransCodeDispatchCallback);
    }

    public void b(String str, String str2, String str3, long j2, String str4, String str5, String str6) {
        ArrayList<IConnectCallback> arrayList = (ArrayList) this.c;
        j = str;
        f3949i = str2;
        f3950l = str3;
        f3951m = j2;
        f3953o = str4;
        k = str5;
        this.f3954a = true;
        a.f3941h = str6;
        p169n2.a.b("AliLpImpl", "hasAuth");
        if (f3948h) {
            for (IConnectCallback iConnectCallback : arrayList) {
                if (iConnectCallback.getClass().getSimpleName().equals(a.class.getSimpleName())) {
                    p169n2.a.b("AliLpImpl", "IConnectCallback ==> AliAgentImpl--".concat(iConnectCallback.getClass().getSimpleName()));
                    iConnectCallback.onIotConnected();
                }
            }
        } else {
            f3948h = true;
            for (IConnectCallback iConnectCallback2 : arrayList) {
                iConnectCallback2.onIotConnected();
                iConnectCallback2.onAuthentication();
            }
        }
        n.a().e((Context) this.f3955b);
    }

    public boolean c(Method method, Class cls) {
        StringBuilder sb2 = (StringBuilder) this.f3957e;
        sb2.setLength(0);
        sb2.append(method.getName());
        sb2.append('>');
        sb2.append(cls.getName());
        String string = sb2.toString();
        Class<?> declaringClass = method.getDeclaringClass();
        HashMap map = (HashMap) this.f3956d;
        Class cls2 = (Class) map.put(string, declaringClass);
        if (cls2 == null || cls2.isAssignableFrom(declaringClass)) {
            return true;
        }
        map.put(string, cls2);
        return false;
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliLp
    public void disconnect() {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((IConnectCallback) it.next()).onIotDisconnected();
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliLp
    public void doConnect(String str, String str2, String str3) {
        StringBuilder sbS = c.s("doConnect==", str2, "==");
        sbS.append(f3949i);
        p169n2.a.b("AliLpImpl", sbS.toString());
        String strV0 = A3.a.u0().v0(str + "###" + str2);
        StringBuilder sb2 = new StringBuilder("value==");
        sb2.append(strV0);
        p169n2.a.b("AliLpImpl", sb2.toString());
        if (!TextUtils.isEmpty(strV0)) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                messageDigest.update(str.getBytes());
                byte[] bArrDigest = messageDigest.digest();
                byte[] bArrR = p078fc.b.r(strV0);
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDigest, "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(2, secretKeySpec, new IvParameterSpec(bArrDigest));
                String strS = p078fc.b.s(cipher.doFinal(bArrR));
                a56 a56Var = (a56) Tb.b.b(a56.class, strS);
                p169n2.a.b("AliLpImpl", "cacheData--".concat(strS));
                long j2 = a56Var.f14195ee - 18000000;
                p169n2.a.b("AliLpImpl", "outtime--" + j2);
                p169n2.a.b("AliLpImpl", "Systime--" + System.currentTimeMillis());
                if (!TextUtils.isEmpty(a56Var.b89) && j2 > System.currentTimeMillis()) {
                    b(str, str2, a56Var.f14193cc, a56Var.f14195ee, a56Var.a56, a56Var.b89, a56Var.f14194dd);
                    return;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                p169n2.a.b("AliLpImpl", "doConnect--" + e10.getMessage());
            }
        }
        f3948h = false;
        k = null;
        f3951m = 0L;
        f3950l = null;
        f3949i = str2;
        j = str;
        StringBuilder sbO = d.o("doConnect ==> productKey ", str, " deviceName ==> ", str2, " AliAgentImpl.sAuthTimestamp ==> ");
        sbO.append(a.f3940g);
        sbO.append(" deviceSecret == > ");
        sbO.append(str3);
        p169n2.a.b("AliLpImpl", sbO.toString());
        StartBurstAuthImpl.getInstance().getTokenInfo(str, str2, str3, MqttConfigure.SIGN_METHOD, Long.parseLong(a.f3940g), new G1.d(this, 11));
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliLp
    public void doRegister(String str, String str2, String str3, String str4, String str5, IRegisterCallback iRegisterCallback) {
        StartBurstAuthImpl.getInstance().registDevice(str, str2, str4, str3, MqttConfigure.SIGN_METHOD, new e(str4, str5, iRegisterCallback, str, 3));
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliLp
    public String getBusinessSign() {
        return f3953o;
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliLp
    public boolean isIotConnected() {
        return this.f3954a;
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliLp
    public void onSignUpdated(String str) {
        ArrayList<IConnectCallback> arrayList = (ArrayList) this.c;
        com.ugreen.unisdk.h6magic.custom.ota.a.c("(onSignUpdated) sign ==> ", str, "AliLpImpl");
        f3953o = str;
        StringBuilder sb2 = new StringBuilder("expireTime = ");
        sb2.append(f3951m);
        sb2.append(", token = ");
        sb2.append(k);
        sb2.append(", appId = ");
        sb2.append(f3952n);
        sb2.append(", productKey = ");
        sb2.append(j);
        sb2.append(", deviceName = ");
        sb2.append(f3949i);
        sb2.append(", businessSign = ");
        p078fc.b.g(f3953o, "AliLpImpl", sb2);
        if (((IAuthInfoUpdateCallback) this.f3958f) != null) {
            AuthInfoRes authInfoRes = new AuthInfoRes();
            authInfoRes.setExpireTime(Long.valueOf(f3951m));
            authInfoRes.setToken(k);
            authInfoRes.setAppId(f3952n);
            authInfoRes.setProductKey(j);
            authInfoRes.setDeviceName(f3949i);
            authInfoRes.setBusinessSign(f3953o);
            ((IAuthInfoUpdateCallback) this.f3958f).onUpdateSuccess(authInfoRes);
            this.f3958f = null;
        }
        n.a().b(1001, (Context) this.f3955b);
        a56 a56Var = new a56();
        a56Var.f14193cc = f3950l;
        a56Var.f14195ee = f3951m;
        a56Var.b89 = k;
        a56Var.a56 = f3953o;
        a56Var.f14194dd = a.f3941h;
        String json = Tb.b.f4926a.toJson(a56Var);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.update(j.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            byte[] bytes = json.getBytes();
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDigest, "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArrDigest));
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            A3.a.u0().w0(j + "###" + f3949i, p078fc.b.f(bArrDoFinal));
        } catch (Exception e10) {
            e10.printStackTrace();
            p169n2.a.b("AliLpImpl", "onSignUpdated--" + e10.getMessage());
        }
        if (f3948h) {
            return;
        }
        f3948h = true;
        for (IConnectCallback iConnectCallback : arrayList) {
            if (iConnectCallback.getClass().getSimpleName().equals(a.class.getSimpleName())) {
                p169n2.a.b("AliLpImpl", "IConnectCallback ==> AliAgentImpl--".concat(iConnectCallback.getClass().getSimpleName()));
                iConnectCallback.onIotConnected();
                iConnectCallback.onAuthentication();
            }
        }
        for (IConnectCallback iConnectCallback2 : arrayList) {
            p169n2.a.b("AliLpImpl", "IConnectCallback ==> ".concat(iConnectCallback2.getClass().getSimpleName()));
            if (!iConnectCallback2.getClass().getSimpleName().equals(a.class.getSimpleName())) {
                iConnectCallback2.onIotConnected();
                iConnectCallback2.onAuthentication();
            }
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliLp
    public void removeLpConnectStateCallback(IConnectCallback iConnectCallback) {
        ArrayList arrayList = (ArrayList) this.c;
        if (iConnectCallback == null) {
            arrayList.clear();
        } else {
            arrayList.remove(iConnectCallback);
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliLp
    public void updateToken(IAuthInfoUpdateCallback iAuthInfoUpdateCallback) {
        if (f3951m > System.currentTimeMillis()) {
            p169n2.a.b("AliLpImpl", "updateToken ==> token is not expired");
            return;
        }
        p169n2.a.b("AliLpImpl", "updateToken ==> token is expired");
        if (TextUtils.isEmpty(f3950l)) {
            this.f3958f = iAuthInfoUpdateCallback;
            AiAgentSdk.getInstance().getAgent().connectLp();
            return;
        }
        p169n2.a.b("AliLpImpl", "updateToken!");
        f3953o = SignUtils.hmacSHA256(f3950l, String.format("appId=%s&token=%s&productKey=%s&deviceName=%s&timestamp=%d", f3952n, k, j, f3949i, Long.valueOf(System.currentTimeMillis())));
        AuthInfoRes authInfoRes = new AuthInfoRes();
        authInfoRes.setExpireTime(Long.valueOf(f3951m));
        authInfoRes.setToken(k);
        authInfoRes.setAppId(f3952n);
        authInfoRes.setProductKey(j);
        authInfoRes.setDeviceName(f3949i);
        authInfoRes.setBusinessSign(f3953o);
        iAuthInfoUpdateCallback.onUpdateSuccess(authInfoRes);
        a56 a56Var = new a56();
        a56Var.f14193cc = f3950l;
        a56Var.f14195ee = f3951m;
        a56Var.b89 = k;
        a56Var.a56 = f3953o;
        a56Var.f14194dd = a.f3941h;
        String json = Tb.b.f4926a.toJson(a56Var);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.update(j.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            byte[] bytes = json.getBytes();
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDigest, "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArrDigest));
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            A3.a.u0().w0(j + "###" + f3949i, p078fc.b.f(bArrDoFinal));
        } catch (Exception e10) {
            e10.printStackTrace();
            p169n2.a.b("AliLpImpl", "onSignUpdated--" + e10.getMessage());
        }
    }

    public b(q qVar, File file, BluetoothDevice bluetoothDevice, boolean z10, p pVar, Ref$IntRef ref$IntRef) {
        this.f3955b = qVar;
        this.c = file;
        this.f3956d = bluetoothDevice;
        this.f3954a = z10;
        this.f3957e = pVar;
        this.f3958f = ref$IntRef;
    }

    public b(int i3, float f10, o oVar) {
        this.f3955b = oVar;
        this.c = C0663c.I(i3);
        this.f3956d = C0663c.H(f10);
        this.f3958f = new z(i3, 30, 100);
    }

    public b() {
        this.c = new ArrayList();
        this.f3955b = new HashMap();
        this.f3956d = new HashMap();
        this.f3957e = new StringBuilder(128);
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliLp
    public void uploadFile(File file) {
    }
}
