package com.doubaosdk.doubaoagentsdk;

import Ba.b;
import Ba.e;
import Oe.a;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import com.doubaosdk.doubaoagentsdk.api.IAliAgent;
import com.doubaosdk.doubaoagentsdk.callback.BtMsgCallback;
import com.doubaosdk.doubaoagentsdk.callback.IBtDataUploadCallback;
import com.doubaosdk.doubaoagentsdk.callback.IBtReceiverCallback;
import com.doubaosdk.doubaoagentsdk.callback.IFileSendProgressCallback;
import com.doubaosdk.doubaoagentsdk.callback.OnBtInitStateListener;
import com.doubaosdk.doubaoagentsdk.domain.Sid;
import com.jieli.lib.gif.GifError;
import com.quick.qt.analytics.pro.az;
import com.ugreen.unisdk.h6magic.utlis.g;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p094h1.c;
import p094h1.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AiAgentSdk implements IBtReceiverCallback {
    private static AiAgentSdk sInstance;
    private String TAG = "StbAgentSdk";
    private boolean deviceConnected = false;
    private a mAliAgent;
    private IBtDataUploadCallback mBtDataUpload;
    private BtMsgCallback mBtMsgCallback;
    private Context mContext;
    private String sdkPath;

    private AiAgentSdk() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void btVtransfersendData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            p169n2.a.b(this.TAG, "btVtransfersendData ignored empty data");
            return;
        }
        String str = new String(bArr);
        p169n2.a.b(this.TAG, "btVtransfersendData--".concat(str));
        try {
            JSONObject jSONObject = new JSONObject(str);
            p169n2.a.b(this.TAG, "stringer--" + jSONObject.getString(az.bq));
            String string = jSONObject.getString(az.bq);
            int iHashCode = string.hashCode();
            if (iHashCode != 69554) {
                if (iHashCode != 69756) {
                    if (iHashCode != 70903) {
                        if (iHashCode != 83127 || !string.equals(Sid.TKN)) {
                            return;
                        }
                    } else if (!string.equals(Sid.GTD)) {
                        return;
                    }
                } else if (!string.equals(Sid.FND)) {
                    return;
                }
            } else if (!string.equals(Sid.FGS)) {
                return;
            }
            p169n2.a.b(this.TAG, "stringer--发送FND-FGS-GTD -> " + jSONObject.getString(az.bq));
            p094h1.a.a().h(65, bArr);
        } catch (JSONException e10) {
            p169n2.a.b(this.TAG, "btVtransfersendData--JSONException--" + e10.getMessage());
            throw new RuntimeException(e10);
        }
    }

    private String getFileRoot() {
        File externalFilesDir;
        if (this.mContext == null) {
            return "";
        }
        return (!Environment.getExternalStorageState().equals("mounted") || (externalFilesDir = this.mContext.getExternalFilesDir(null)) == null) ? this.mContext.getFilesDir().getAbsolutePath() : externalFilesDir.getAbsolutePath();
    }

    public static AiAgentSdk getInstance() {
        if (sInstance == null) {
            synchronized (AiAgentSdk.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new AiAgentSdk();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    public void closeBtMsg() {
        p169n2.a.b(this.TAG, "closeBtMsg ");
        getAgent().customBtImpl(null);
        getInstance().setDeviceConnected(false);
        p094h1.a aVarA = p094h1.a.a();
        aVarA.f30748p = false;
        aVarA.c = 0;
        aVarA.k = 0;
        f.a().f(-4);
        aVarA.f30736a.clear();
        aVarA.f30742h.clear();
        aVarA.f30738d.clear();
        aVarA.f30743i = false;
        b bVar = aVarA.f30744l;
        if (bVar != null) {
            bVar.removeMessages(101);
            aVarA.f30744l.removeMessages(GifError.ERR_NO_IMAG_DSCR);
            aVarA.f30744l.removeMessages(102);
            aVarA.f30744l.removeCallbacksAndMessages(null);
        }
        getInstance().getAgent().disconnectLp();
        c cVarA = c.a();
        cVarA.getClass();
        if (e.k == null) {
            e.k = new e();
        }
        e eVar = e.k;
        ((HashMap) eVar.c).clear();
        ((HashMap) eVar.f383d).clear();
        cVarA.f30758h.clear();
        f.a().f30767d = null;
        cVarA.c = null;
        cVarA.f30754d = false;
        p094h1.b bVar2 = cVarA.f30759i;
        if (bVar2 != null && cVarA.f30753b != null) {
            bVar2.removeCallbacksAndMessages(null);
            cVarA.f30753b.removeCallbacksAndMessages(null);
        }
        Ba.a.g().f();
        if (B9.b.f359h == null) {
            B9.b.f359h = new B9.b();
        }
        B9.b bVar3 = B9.b.f359h;
        synchronized (bVar3.f363e) {
            try {
                p169n2.a.b("AckQueue", "clear--");
                ((HashMap) bVar3.c).clear();
                ((ArrayList) bVar3.f362d).clear();
                bVar3.f360a = 0;
                bVar3.f361b = false;
                b bVar4 = (b) bVar3.f364f;
                if (bVar4 != null) {
                    bVar4.removeMessages(101);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public IAliAgent getAgent() {
        if (this.mAliAgent == null) {
            this.mAliAgent = new a(this.mContext);
        }
        return this.mAliAgent;
    }

    public String getSdkPath() {
        if (TextUtils.isEmpty(this.sdkPath)) {
            this.sdkPath = d1.p(getFileRoot(), "/startburstsdk/", new StringBuilder());
        }
        return this.sdkPath;
    }

    public void init(Context context, boolean z10, boolean z11) {
        p169n2.a.b(this.TAG, "init---context--" + context);
        this.mContext = context;
        if (context == null) {
            return;
        }
        p169n2.a.f36107a = !z10;
        p169n2.a.f36108b = z11;
        this.sdkPath = d1.p(getFileRoot(), "/startburstsdk_log/", new StringBuilder());
        File file = new File(this.sdkPath);
        if (!file.exists()) {
            boolean zMkdirs = file.mkdirs();
            StringBuilder sb2 = new StringBuilder("文件创建");
            sb2.append(zMkdirs ? "成功" : "失败");
            sb2.append("-");
            sb2.append(this.sdkPath);
            p169n2.a.e("HttpUtil", sb2.toString());
        }
        e eVarA = e.a();
        eVarA.c = this.mContext;
        if (((Ba.c) eVarA.f383d) == null) {
            Ba.c cVar = new Ba.c(eVarA, 0);
            eVarA.f383d = cVar;
            cVar.start();
        }
        c cVarA = c.a();
        cVarA.getClass();
        HashMap map = cVarA.f30756f;
        p169n2.a.b("BtMsgReceiverHandler", "init ==> ");
        map.put("PCAM10-PCAM10-OPPO-OPPO", "0200");
        map.put("begonia-Redmi Note 8 Pro-Redmi-Xiaomi", "0300");
        map.put("CET-AL00-CET-AL00-HUAWEI-HUAWEI", "0400");
        if (cVarA.f30757g == null) {
            Ba.c cVar2 = new Ba.c(cVarA, 15);
            cVarA.f30757g = cVar2;
            cVar2.start();
        } else {
            if (e.k == null) {
                e.k = new e();
            }
            e eVar = e.k;
            eVar.f385f = cVarA.f30753b;
            p169n2.a.b("MsgPackageManage", "mDistributeHandler---" + ((Handler) eVar.f385f));
            if (((p094h1.e) eVar.f388i) == null) {
                p094h1.e eVar2 = new p094h1.e(eVar);
                eVar.f388i = eVar2;
                eVar2.start();
            }
        }
        F0.a.c(Build.VERSION.SDK_INT, "api_version---", this.TAG);
        String str = Build.MODEL;
        String str2 = Build.BRAND;
        p169n2.a.b(this.TAG, "model---" + str + "--brand---" + str2);
        String str3 = Build.PRODUCT;
        String str4 = Build.MANUFACTURER;
        p169n2.a.b(this.TAG, "product---" + str3 + "--manufacturer---" + str4);
    }

    public void initBtMsg(OnBtInitStateListener onBtInitStateListener) {
        p169n2.a.b(this.TAG, "initBtMsg ");
        getInstance().setDeviceConnected(true);
        getAgent().customBtImpl(new g(this, 14));
        p094h1.a.a().f30737b = onBtInitStateListener;
        c cVarA = c.a();
        IBtDataUploadCallback iBtDataUploadCallback = this.mBtDataUpload;
        cVarA.getClass();
        p169n2.a.b("BtMsgReceiverHandler", "init ==> " + iBtDataUploadCallback);
        cVarA.f30752a = iBtDataUploadCallback;
        if (B9.b.f359h == null) {
            B9.b.f359h = new B9.b();
        }
        B9.b bVar = B9.b.f359h;
        if (((Ba.c) bVar.f365g) == null) {
            Ba.c cVar = new Ba.c(bVar, 13);
            bVar.f365g = cVar;
            cVar.start();
        }
        new Handler().postDelayed(new M5.b(7), 2000L);
    }

    public boolean isDeviceConnected() {
        return this.deviceConnected;
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IBtReceiverCallback
    public void onReceicerData(byte[] bArr) {
        String str;
        if (bArr == null || bArr.length == 0) {
            p169n2.a.b(this.TAG, "onReceicerData ignored empty data");
            return;
        }
        c cVarA = c.a();
        synchronized (cVarA) {
            try {
                if (bArr.length == 0) {
                    str = "onReceiverData ignored empty data";
                } else if (cVarA.f30759i == null) {
                    str = "mDataHandler is null";
                } else {
                    StringBuilder sb2 = new StringBuilder("onReceiverData--");
                    sb2.append(bArr.length > 300 ? Integer.valueOf(bArr.length) : p078fc.b.f(bArr));
                    p169n2.a.b("BtMsgReceiverHandler", sb2.toString());
                    Message message = new Message();
                    message.what = 101;
                    message.obj = bArr;
                    cVarA.f30759i.sendMessage(message);
                }
                p169n2.a.b("BtMsgReceiverHandler", str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void sendFileToDevice(String str) {
        new File(str);
        f.a().c(str);
    }

    public void setBtMsgCallback(BtMsgCallback btMsgCallback) {
        this.mBtMsgCallback = btMsgCallback;
        if (btMsgCallback != null) {
            btMsgCallback.setReceivedCallBack(this);
            p094h1.a aVarA = p094h1.a.a();
            BtMsgCallback btMsgCallback2 = this.mBtMsgCallback;
            p169n2.a.b("BleMsgManager", "-----BleMsgManager---init--" + aVarA.f30745m);
            if (aVarA.f30745m == null) {
                Ba.c cVar = new Ba.c(aVarA, 14);
                aVarA.f30745m = cVar;
                cVar.start();
            }
            aVarA.f30746n = btMsgCallback2;
            f fVarA = f.a();
            fVarA.f30775n = btMsgCallback2;
            fVarA.j = p094h1.a.a().k();
            if (fVarA.f30774m == null) {
                Ba.c cVar2 = new Ba.c(fVarA, 16);
                fVarA.f30774m = cVar2;
                cVar2.start();
            }
        }
    }

    public void setBtSendFileProgressListener(IFileSendProgressCallback iFileSendProgressCallback) {
        f.a().f30768e = iFileSendProgressCallback;
    }

    public void setDeviceConnected(boolean z10) {
        this.deviceConnected = z10;
    }
}
