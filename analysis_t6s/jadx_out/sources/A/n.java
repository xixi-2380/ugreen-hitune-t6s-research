package A;

import C4.w;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.view.View;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.bumptech.glide.load.engine.A;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.facebook.soloader.u;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.startburst.sdk.api.IFileAsrCallback;
import com.tencent.mars.xlog.Log;
import com.ugreen.aiaudio.contract.C;
import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.platform.android.t;
import com.ugreen.aiaudio.platform.android.x;
import com.ugreen.aiaudio.platform.android.z;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.collections.s;
import kotlin.jvm.functions.Function2;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.bouncycastle.crypto.prng.SP800SecureRandom;
import org.bouncycastle.crypto.prng.X931SecureRandom;
import org.json.JSONException;
import org.json.JSONObject;
import p130jd.C1922q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements A3.d, Ob.i, Jd.c, o0.q, Y1.a, Callback, p030c4.h, p212qa.d, p191p1.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32b;
    public Object c;

    public /* synthetic */ n(int i3, Serializable serializable) {
        this.f31a = i3;
        this.c = serializable;
        this.f32b = 0;
    }

    public static n p(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        if (bArr == null || bArr.length < 3) {
            return new n(i3, arrayList, 18);
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferWrap.remaining() / 3;
        while (i3 < iRemaining) {
            int i10 = i3 * 3;
            arrayList.add(new p099h7.a((((short) (byteBufferWrap.get(i10 + 1) & 255)) << 8) | ((short) (byteBufferWrap.get(i10) & 255)), byteBufferWrap.get(i10 + 2)));
            i3++;
        }
        return new n(iRemaining, arrayList, 18);
    }

    @Override // p191p1.j
    public synchronized void a(int i3) {
        if (i3 >= 10 && i3 != 20) {
            q();
        }
    }

    @Override // p191p1.j
    public synchronized void b() {
        this.f32b = 0;
        ((LinkedHashMap) this.c).clear();
    }

    @Override // p030c4.h
    public MediaCodecInfo c(int i3) {
        if (((MediaCodecInfo[]) this.c) == null) {
            this.c = new MediaCodecList(this.f32b).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.c)[i3];
    }

    @Override // p191p1.j
    public synchronized p191p1.c d(p191p1.b bVar) {
        try {
            ArrayList arrayList = (ArrayList) ((LinkedHashMap) this.c).get(bVar);
            p191p1.c cVar = null;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                p191p1.h hVar = (p191p1.h) arrayList.get(i3);
                Bitmap bitmap = (Bitmap) hVar.f36966b.get();
                p191p1.c cVar2 = bitmap != null ? new p191p1.c(bitmap, hVar.c) : null;
                if (cVar2 != null) {
                    cVar = cVar2;
                    break;
                }
            }
            int i10 = this.f32b;
            this.f32b = i10 + 1;
            if (i10 >= 10) {
                q();
            }
            return cVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p030c4.h
    public boolean e(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // Jd.c
    public byte[] f() {
        int i3 = this.f32b;
        SecureRandom secureRandom = ((Jd.a) this.c).f2998a;
        if (!(secureRandom instanceof SP800SecureRandom) && !(secureRandom instanceof X931SecureRandom)) {
            return secureRandom.generateSeed((i3 + 7) / 8);
        }
        byte[] bArr = new byte[(i3 + 7) / 8];
        secureRandom.nextBytes(bArr);
        return bArr;
    }

    @Override // p030c4.h
    public boolean g(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // p030c4.h
    public int h() {
        if (((MediaCodecInfo[]) this.c) == null) {
            this.c = new MediaCodecList(this.f32b).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.c).length;
    }

    @Override // Y1.a
    public A i(A a2, N1.g gVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) a2.get()).compress((Bitmap.CompressFormat) this.c, this.f32b, byteArrayOutputStream);
        a2.recycle();
        return new U1.b(byteArrayOutputStream.toByteArray());
    }

    @Override // Jd.c
    public int j() {
        return this.f32b;
    }

    @Override // p212qa.d
    public void k(BluetoothDevice bluetoothDevice, byte[] bArr) {
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.e("FatFileHelper", "获取遥控翻页类型：成功");
        p212qa.c cVarY = bArr != null ? p195p6.a.y(bArr) : null;
        int i3 = this.f32b;
        Byte b10 = cVarY != null ? cVarY.f37477f : null;
        kotlin.jvm.internal.h.d(b10);
        Byte b11 = cVarY.f37478g;
        kotlin.jvm.internal.h.d(b11);
        String log = "获取遥控翻页类型 type：" + i3 + ", remotePageMode: " + b10 + " remotePagePreset: " + b11;
        kotlin.jvm.internal.h.g(log, "log");
        Log.e("FatFileHelper", log);
        ((Function2) this.c).invoke(Integer.valueOf(cVarY.f37477f.byteValue()), Integer.valueOf(cVarY.f37478g.byteValue()));
    }

    @Override // p030c4.h
    public boolean l() {
        return true;
    }

    @Override // p191p1.j
    public synchronized void m(p191p1.b bVar, Bitmap bitmap, Map map, int i3) {
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
            Object arrayList = linkedHashMap.get(bVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(bVar, arrayList);
            }
            ArrayList arrayList2 = (ArrayList) arrayList;
            int iIdentityHashCode = System.identityHashCode(bitmap);
            p191p1.h hVar = new p191p1.h(iIdentityHashCode, new WeakReference(bitmap), map, i3);
            int size = arrayList2.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    arrayList2.add(hVar);
                    break;
                }
                p191p1.h hVar2 = (p191p1.h) arrayList2.get(i10);
                if (i3 >= hVar2.f36967d) {
                    if (hVar2.f36965a != iIdentityHashCode || hVar2.f36966b.get() != bitmap) {
                        arrayList2.add(i10, hVar);
                        break;
                    } else {
                        arrayList2.set(i10, hVar);
                        break;
                    }
                }
                i10++;
            }
            int i11 = this.f32b;
            this.f32b = i11 + 1;
            if (i11 >= 10) {
                q();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public byte[] n(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.f32b) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == 32) {
            return s(3, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong address length");
    }

    @Override // A3.d
    public boolean o(UnsatisfiedLinkError unsatisfiedLinkError, u[] uVarArr) {
        int i3;
        A3.d[] dVarArr;
        do {
            i3 = this.f32b;
            dVarArr = (A3.d[]) this.c;
            if (i3 >= 8) {
                return false;
            }
            this.f32b = i3 + 1;
        } while (!dVarArr[i3].o(unsatisfiedLinkError, uVarArr));
        return true;
    }

    @Override // p212qa.d
    public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        String log = "获取遥控翻页类型：失败：" + (baseError != null ? baseError.getMessage() : null);
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.e("FatFileHelper", log);
        if (baseError != null) {
            new BaseError(baseError.getCode(), baseError.getSubCode(), baseError.getMessage());
        }
        ((Function2) this.c).invoke(-1, -1);
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        p169n2.a.b("FileAsrManager", "onResponse---onFailure--" + iOException.getMessage());
        ((p013b.o) this.c).b(iOException.getMessage());
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) throws IOException {
        p013b.o oVar = (p013b.o) this.c;
        String strString = response.body().string();
        p169n2.a.b("FileAsrManager", "onResponse---" + response.toString() + "--result--" + strString);
        if (!response.getIsSuccessful()) {
            oVar.b("request fail");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strString);
            int i3 = this.f32b;
            if (i3 != 0) {
                if (i3 == 1) {
                    if (jSONObject.getInt(TmpConstant.PAYLOAD_CODE) == 200) {
                        String string = jSONObject.getString("text");
                        IFileAsrCallback iFileAsrCallback = oVar.f13785h;
                        if (iFileAsrCallback != null) {
                            iFileAsrCallback.onAsrResult(string);
                        }
                        String string2 = jSONObject.getString("summary");
                        IFileAsrCallback iFileAsrCallback2 = oVar.f13785h;
                        if (iFileAsrCallback2 != null) {
                            iFileAsrCallback2.onSummaryResult(string2);
                        }
                        String string3 = jSONObject.getString("transText");
                        IFileAsrCallback iFileAsrCallback3 = oVar.f13785h;
                        if (iFileAsrCallback3 != null) {
                            iFileAsrCallback3.onTranslate(string3);
                        }
                    } else {
                        oVar.b(jSONObject.getString("msg"));
                    }
                } else if (i3 == 2) {
                    if (jSONObject.getInt(TmpConstant.PAYLOAD_CODE) == 200) {
                        String string4 = jSONObject.getString("text");
                        IFileAsrCallback iFileAsrCallback4 = oVar.f13785h;
                        if (iFileAsrCallback4 != null) {
                            iFileAsrCallback4.onAsrResult(string4);
                        }
                        String string5 = jSONObject.getString("summary");
                        IFileAsrCallback iFileAsrCallback5 = oVar.f13785h;
                        if (iFileAsrCallback5 != null) {
                            iFileAsrCallback5.onSummaryResult(string5);
                        }
                        String string6 = jSONObject.getString("transText");
                        IFileAsrCallback iFileAsrCallback6 = oVar.f13785h;
                        if (iFileAsrCallback6 != null) {
                            iFileAsrCallback6.onTranslate(string6);
                        }
                    } else if (oVar.c > 20) {
                        IFileAsrCallback iFileAsrCallback7 = oVar.f13785h;
                        if (iFileAsrCallback7 != null) {
                            iFileAsrCallback7.onError("TASK TIME OUT");
                        }
                        oVar.f13784g = null;
                    } else {
                        oVar.f13780b.sendEmptyMessageDelayed(101, 5000L);
                    }
                }
                oVar.f13781d = false;
            } else if (jSONObject.getInt(TmpConstant.PAYLOAD_CODE) == 200) {
                oVar.f13784g = jSONObject.getString("taskId");
                oVar.f13780b.sendEmptyMessageDelayed(101, 5000L);
            } else {
                oVar.b(jSONObject.getString("msg"));
            }
        } catch (JSONException e10) {
            p169n2.a.b("FileAsrManager", "JSONException---" + e10.getMessage());
            oVar.b(e10.getMessage());
        }
        oVar.f13786i = false;
    }

    @Override // o0.q
    public boolean perform(View view, o0.i iVar) {
        ((BottomSheetBehavior) this.c).N(this.f32b);
        return true;
    }

    public void q() {
        WeakReference weakReference;
        this.f32b = 0;
        Iterator it = ((LinkedHashMap) this.c).values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (arrayList.size() <= 1) {
                p191p1.h hVar = (p191p1.h) s.E0(arrayList);
                if (((hVar == null || (weakReference = hVar.f36966b) == null) ? null : (Bitmap) weakReference.get()) == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size();
                int i3 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    int i11 = i10 - i3;
                    if (((p191p1.h) arrayList.get(i11)).f36966b.get() == null) {
                        arrayList.remove(i11);
                        i3++;
                    }
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    public void r(InputStream inputStream, OutputStream outputStream) {
        b3.n nVar = (b3.n) this.c;
        int i3 = this.f32b;
        byte[] bArr = (byte[]) nVar.mo510get(i3);
        while (true) {
            try {
                int i10 = inputStream.read(bArr, 0, i3);
                if (i10 == -1) {
                    nVar.release(bArr);
                    return;
                }
                outputStream.write(bArr, 0, i10);
            } catch (Throwable th) {
                nVar.release(bArr);
                throw th;
            }
        }
    }

    public byte[] s(int i3, byte[] bArr, byte[] bArr2) {
        long j = i3;
        int i10 = this.f32b;
        byte[] bArrX = com.bumptech.glide.d.X(i10, j);
        org.bouncycastle.crypto.d dVar = (org.bouncycastle.crypto.d) this.c;
        dVar.update(bArrX, 0, bArrX.length);
        dVar.update(bArr, 0, bArr.length);
        dVar.update(bArr2, 0, bArr2.length);
        byte[] bArr3 = new byte[i10];
        if (dVar instanceof Dd.l) {
            ((Dd.l) dVar).k(0, i10, bArr3);
            return bArr3;
        }
        dVar.d(0, bArr3);
        return bArr3;
    }

    public boolean t() {
        return ((I1.b) this.c) != null;
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        ((Number) obj).longValue();
        return ((AtomicInteger) this.c).get() >= this.f32b;
    }

    public String toString() {
        switch (this.f31a) {
            case 18:
                StringBuilder sb2 = new StringBuilder("CheckSha256Rsp {");
                Locale locale = Locale.US;
                sb2.append("\tnumber=" + this.f32b);
                ArrayList<p099h7.a> arrayList = (ArrayList) this.c;
                if (!arrayList.isEmpty()) {
                    for (p099h7.a aVar : arrayList) {
                        sb2.append("\n\t");
                        sb2.append(aVar.toString());
                    }
                }
                sb2.append("\n}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public long u(R3.g gVar) {
        w wVar = (w) this.c;
        int i3 = 0;
        gVar.d(wVar.f646b, 0, 1, false);
        int i10 = wVar.f646b[0] & 255;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int i11 = 128;
        int i12 = 0;
        while ((i10 & i11) == 0) {
            i11 >>= 1;
            i12++;
        }
        int i13 = i10 & (~i11);
        gVar.d(wVar.f646b, 1, i12, false);
        while (i3 < i12) {
            i3++;
            i13 = (wVar.f646b[i3] & 255) + (i13 << 8);
        }
        this.f32b = i12 + 1 + this.f32b;
        return i13;
    }

    public synchronized boolean v(String str) {
        for (String str2 : (String[]) this.c) {
            if (str.equals(str2)) {
                return false;
            }
        }
        StringBuilder sb2 = new StringBuilder("Recording new base apk path: ");
        sb2.append(str);
        sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        x(sb2);
        android.util.Log.w("SoLoader", sb2.toString());
        String[] strArr = (String[]) this.c;
        int i3 = this.f32b;
        strArr[i3 % strArr.length] = str;
        this.f32b = i3 + 1;
        return true;
    }

    public void w(W.b bVar) {
        int i3 = this.f32b;
        Object[] objArr = (Object[]) this.c;
        if (i3 < objArr.length) {
            objArr[i3] = bVar;
            this.f32b = i3 + 1;
        }
    }

    public synchronized void x(StringBuilder sb2) {
        try {
            sb2.append("Previously recorded ");
            sb2.append(this.f32b);
            sb2.append(" base apk paths.");
            if (this.f32b > 0) {
                sb2.append(" Most recent ones:");
            }
            int i3 = 0;
            while (true) {
                String[] strArr = (String[]) this.c;
                if (i3 < strArr.length) {
                    int i10 = (this.f32b - i3) - 1;
                    if (i10 >= 0) {
                        String str = strArr[i10 % strArr.length];
                        sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                        sb2.append(str);
                        sb2.append(" (");
                        sb2.append(new File(str).exists() ? "exists" : "does not exist");
                        sb2.append(")");
                    }
                    i3++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public G y(C c) {
        Object objM708constructorimpl;
        G e10;
        G e11;
        boolean z10 = this.f32b >= 26;
        com.ugreen.aiaudio.platform.android.u uVar = new com.ugreen.aiaudio.platform.android.u(z10, z10, z10, !z10);
        N.a aVar = (N.a) this.c;
        com.ugreen.aiaudio.core.f fVar = c.f26972e;
        aVar.getClass();
        try {
            com.ugreen.aiaudio.platform.android.e eVar = new com.ugreen.aiaudio.platform.android.e(fVar, 1);
            if (z10) {
                e11 = aVar.c(uVar, eVar);
            } else {
                if (z10) {
                    throw new IllegalStateException("Check failed.");
                }
                e11 = ((AudioManager) aVar.f3506a).requestAudioFocus(eVar, 0, 4) != 1 ? new E(new C1456m("Recording audio focus request was denied")) : new F(new x(aVar, eVar));
            }
            objM708constructorimpl = Result.m708constructorimpl(e11);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            e10 = (G) objM708constructorimpl;
        } else {
            String message = thM711exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "Unable to request recording audio focus";
            }
            e10 = new E(new C1456m(message));
        }
        if (e10 instanceof F) {
            return new F(new t(c.f26969a, (z) ((F) e10).f26982a));
        }
        if (e10 instanceof E) {
            return e10;
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ n(int i3, Object obj, int i10) {
        this.f31a = i10;
        this.f32b = i3;
        this.c = obj;
    }

    public n(int i3, C1922q c1922q) {
        this.f31a = 19;
        if (c1922q == null) {
            throw new NullPointerException("digest == null");
        }
        this.c = org.bouncycastle.pqc.crypto.xmss.c.a(c1922q);
        this.f32b = i3;
    }

    public /* synthetic */ n(Object obj, int i3, int i10) {
        this.f31a = i10;
        this.c = obj;
        this.f32b = i3;
    }

    public n(int i3) {
        this.f31a = i3;
        switch (i3) {
            case 4:
                this.f32b = 255;
                this.c = null;
                break;
            case 7:
                this.c = new Object[256];
                break;
            case 8:
                this.c = new w(8);
                break;
            case 9:
                this.c = Bitmap.CompressFormat.JPEG;
                this.f32b = 100;
                break;
            case 20:
                this.c = new LinkedHashMap();
                break;
            default:
                this.c = new String[5];
                this.f32b = 0;
                break;
        }
    }

    public n(b3.n nVar) {
        this.f31a = 21;
        p242t2.g.a(true);
        this.f32b = 16384;
        this.c = nVar;
    }

    public n(Context context) {
        this.f31a = 14;
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
        Object systemService = applicationContext.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager != null) {
            N.a aVar = new N.a();
            aVar.f3506a = audioManager;
            int i3 = Build.VERSION.SDK_INT;
            this.c = aVar;
            this.f32b = i3;
            return;
        }
        throw new IllegalArgumentException("AudioManager is unavailable");
    }

    public n(byte[] bArr) {
        this.f31a = 16;
        Objects.requireNonNull(bArr);
        this.c = null;
        this.f32b = 1;
    }

    public n(int i3, C4.p pVar) {
        this.f31a = 12;
        this.f32b = i3;
        this.c = new C4.p[]{pVar};
    }

    public n(C4.p pVar, C4.p pVar2) {
        this.f31a = 12;
        this.f32b = 62;
        this.c = new C4.p[]{pVar, pVar2};
    }

    public n(boolean z10, boolean z11) {
        this.f31a = 11;
        this.f32b = (z10 || z11) ? 1 : 0;
    }
}
