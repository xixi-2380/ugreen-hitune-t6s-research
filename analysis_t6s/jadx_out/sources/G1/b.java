package G1;

import B4.C0165e;
import C4.w;
import M8.j;
import Ob.g;
import R1.C0245b;
import R1.InterfaceC0244a;
import R1.r;
import R1.s;
import R1.x;
import Z5.i;
import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.ColorSpace;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.C0338m;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.foundation.gestures.Q;
import androidx.compose.ui.text.font.A;
import androidx.compose.ui.text.font.C;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.font.y;
import androidx.core.view.InterfaceC0897u;
import androidx.core.view.K;
import androidx.fragment.app.Z;
import com.airbnb.lottie.network.FileExtension;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import com.bumptech.glide.load.resource.bitmap.k;
import com.doubaosdk.doubaoagentsdk.callback.IFgsStateCheckCallback;
import com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback;
import com.facebook.imagepipeline.cache.e;
import com.facebook.imagepipeline.cache.o;
import com.facebook.imagepipeline.decoder.DecodeException;
import com.facebook.react.bridge.Promise;
import com.google.zxing.f;
import com.joygem.ai.ReceivedSdkDataCallBack;
import com.startburst.sdk.api.IFileAsrCallback;
import com.startburst.sdk.api.ITextSummaryCallback;
import com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import p167n.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements IFileAsrCallback, g, ISend2BtCallback, s, InterfaceC0244a, com.bumptech.glide.load.data.g, X2.a, p123j1.a, h, androidx.compose.foundation.gestures.snapping.b, k, o, ReceivedSdkDataCallBack {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2102b;

    public /* synthetic */ b(Object obj, int i3) {
        this.f2101a = i3;
        this.f2102b = obj;
    }

    public static String d(String str, FileExtension fileExtension, boolean z10) {
        String strTempExtension = z10 ? fileExtension.tempExtension() : fileExtension.extension;
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - strTempExtension.length();
        if (strReplaceAll.length() > length) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(strReplaceAll.getBytes());
                StringBuilder sb2 = new StringBuilder();
                for (byte b10 : bArrDigest) {
                    sb2.append(String.format("%02x", Byte.valueOf(b10)));
                }
                strReplaceAll = sb2.toString();
            } catch (NoSuchAlgorithmException unused) {
                strReplaceAll = strReplaceAll.substring(0, length);
            }
        }
        return androidx.compose.foundation.text.o.C("lottie_cache_", strReplaceAll, strTempExtension);
    }

    public static b k(w wVar) {
        String str;
        wVar.B(2);
        int iQ = wVar.q();
        int i3 = iQ >> 1;
        int iQ2 = ((wVar.q() >> 3) & 31) | ((iQ & 1) << 5);
        if (i3 == 4 || i3 == 5 || i3 == 7) {
            str = "dvhe";
        } else if (i3 == 8) {
            str = "hev1";
        } else {
            if (i3 != 9) {
                return null;
            }
            str = "avc3";
        }
        String str2 = iQ2 < 10 ? ".0" : ".";
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length() + 24);
        sb2.append(str);
        sb2.append(".0");
        sb2.append(i3);
        sb2.append(str2);
        sb2.append(iQ2);
        return new b(sb2.toString(), 2);
    }

    @Override // R1.s
    public r C(x xVar) {
        switch (this.f2101a) {
            case 9:
                return new C0245b(0, (AssetManager) this.f2102b, this);
            default:
                return new S1.a((d) this.f2102b);
        }
    }

    @Override // Ob.g
    public void accept(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            j jVar = (j) this.f2102b;
            synchronized (jVar) {
                try {
                    p019b6.d dVar = jVar.f3452t;
                    if (dVar != null) {
                        Ne.b bVar = Ne.d.f3853a;
                        bVar.o(jVar.f3443i);
                        bVar.e("_disconnectedCause:%s", jVar.f3451s);
                        if (jVar.f3451s.y()) {
                            bVar.o(jVar.f3443i);
                            bVar.e("adapterEnabled rxBleDevice{%s}", dVar.f13884a.getAddress());
                            jVar.x = true;
                            jVar.e(dVar);
                        } else {
                            bVar.o(jVar.f3443i);
                            bVar.e("adapterEnabled skip", new Object[0]);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.facebook.imagepipeline.cache.o
    public int b(Object obj) {
        return ((o) this.f2102b).b(((e) obj).f20043b.n());
    }

    @Override // com.bumptech.glide.load.data.g
    public Object c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f2102b;
        byteBuffer.position(0);
        return byteBuffer;
    }

    @Override // androidx.compose.foundation.gestures.snapping.b
    public Object e(Q q3, Float f10, Float f11, Function1 function1, Continuation continuation) {
        Object objA = androidx.compose.foundation.gestures.snapping.d.a(q3, f10.floatValue(), AbstractC0374b.b(28, CropImageView.DEFAULT_ASPECT_RATIO, f11.floatValue()), (androidx.compose.animation.core.r) this.f2102b, function1, (ContinuationImpl) continuation);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : (androidx.compose.foundation.gestures.snapping.a) objA;
    }

    public File f(String str) {
        File file = new File(g(), d(str, FileExtension.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(g(), d(str, FileExtension.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(g(), d(str, FileExtension.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    public File g() {
        File file = new File(((Context) ((D4.k) this.f2102b).f880b).getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // p123j1.a
    public Object get() {
        return new d(((i) this.f2102b).f6588b, 20);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.k
    public int getUInt16() {
        return (getUInt8() << 8) | getUInt8();
    }

    @Override // com.bumptech.glide.load.resource.bitmap.k
    public short getUInt8() throws IOException {
        int i3 = ((InputStream) this.f2102b).read();
        if (i3 != -1) {
            return (short) i3;
        }
        throw new DefaultImageHeaderParser$Reader$EndOfFileException();
    }

    @Override // X2.a
    public Z2.b h(Z2.g gVar, int i3, Z2.k kVar, T2.b bVar) {
        ColorSpace colorSpace;
        gVar.C();
        Q2.c cVar = gVar.f6488b;
        com.google.common.reflect.x xVar = (com.google.common.reflect.x) this.f2102b;
        Boolean bool = Boolean.FALSE;
        if (bool.booleanValue()) {
            bVar.getClass();
            gVar.C();
            colorSpace = gVar.j;
        } else {
            bVar.getClass();
            colorSpace = null;
        }
        if (cVar == Q2.b.f4175a) {
            p276x2.b bVarA = ((p029c3.d) xVar.c).a(gVar, bVar.f4812a, i3, colorSpace);
            try {
                bVarA.getClass();
                gVar.C();
                int i10 = gVar.c;
                gVar.C();
                int i11 = gVar.f6489d;
                int i12 = Z2.e.f6479i;
                Z2.e eVar = new Z2.e(bVarA, kVar, i10, i11);
                if (Z2.a.c.contains("is_rounded")) {
                    eVar.f6477a.put("is_rounded", bool);
                }
                bVarA.close();
                return eVar;
            } catch (Throwable th) {
                p276x2.b.m(bVarA);
                throw th;
            }
        }
        if (cVar == Q2.b.c) {
            gVar.C();
            if (gVar.f6490e != -1) {
                gVar.C();
                if (gVar.f6491f != -1) {
                    bVar.getClass();
                    return xVar.o(gVar, bVar);
                }
            }
            throw new DecodeException("image width or height is incorrect", gVar);
        }
        if (cVar == Q2.b.j) {
            bVar.getClass();
            return xVar.o(gVar, bVar);
        }
        if (cVar != Q2.b.f4184m) {
            if (cVar != Q2.c.c) {
                return xVar.o(gVar, bVar);
            }
            throw new DecodeException("unknown image format", gVar);
        }
        X2.a aVar = (X2.a) xVar.f22065b;
        if (aVar != null) {
            return aVar.h(gVar, i3, kVar, bVar);
        }
        return null;
    }

    @Override // p167n.h
    public boolean i(p167n.j jVar, MenuItem menuItem) {
        return false;
    }

    @Override // R1.InterfaceC0244a
    public com.bumptech.glide.load.data.e j(AssetManager assetManager, String str) {
        return new com.bumptech.glide.load.data.j(str, 0, assetManager);
    }

    public void l(String fatFilePath, p257ua.a aVar) {
        kotlin.jvm.internal.h.g(fatFilePath, "fatFilePath");
        if (((p185oa.b) this.f2102b).f36302b != null) {
            C0165e c0165e = new C0165e(aVar, 29);
            p265va.c cVarE = p265va.c.e();
            kotlin.jvm.internal.h.f(cVarE, "getInstance(...)");
            cVarE.createWatchFile(fatFilePath, true, new z(14, c0165e, fatFilePath));
        }
    }

    public C m(A a2) {
        Typeface typefaceB;
        androidx.compose.ui.text.font.x xVar = (androidx.compose.ui.text.font.x) this.f2102b;
        androidx.compose.ui.text.font.k kVar = a2.f12240a;
        int i3 = a2.c;
        androidx.compose.ui.text.font.s sVar = a2.f12241b;
        if (kVar == null ? true : kVar instanceof androidx.compose.ui.text.font.g) {
            typefaceB = xVar.k(sVar, i3);
        } else {
            if (!(kVar instanceof t)) {
                return null;
            }
            typefaceB = xVar.b((t) kVar, sVar, i3);
        }
        return new C(typefaceB);
    }

    public File n(String str, InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(g(), d(str, fileExtension, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i3 = inputStream.read(bArr);
                    if (i3 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i3);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }

    @Override // com.startburst.sdk.api.IFileAsrCallback
    public void onError(String errorMessage) {
        switch (this.f2101a) {
            case 3:
                ITextSummaryCallback iTextSummaryCallback = (ITextSummaryCallback) this.f2102b;
                if (iTextSummaryCallback != null) {
                    iTextSummaryCallback.onError(1003, errorMessage);
                }
                break;
            default:
                kotlin.jvm.internal.h.g(errorMessage, "errorMessage");
                ((Promise) this.f2102b).reject(com.quick.qt.analytics.pro.j.ai, errorMessage);
                break;
        }
    }

    @Override // com.joygem.ai.ReceivedSdkDataCallBack
    public void onReceivedData(byte[] bArr, UUID uuid, UUID uuid2) {
        if (bArr == null || uuid == null || uuid2 == null || bArr.length == 0) {
            return;
        }
        com.ugreen.aiaudio.vendor.joygem.t tVar = (com.ugreen.aiaudio.vendor.joygem.t) this.f2102b;
        String string = uuid.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        String string2 = uuid2.toString();
        kotlin.jvm.internal.h.f(string2, "toString(...)");
        tVar.invoke(string, string2, bArr);
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendFailed(String str, int i3) {
        p169n2.a.b("StbAgentImpl", "check FGS state send failed..." + str + " code ==> " + i3);
        IFgsStateCheckCallback iFgsStateCheckCallback = ((Oe.a) this.f2102b).f3944d;
        if (iFgsStateCheckCallback != null) {
            iFgsStateCheckCallback.onFgsCheckError("send FGS_MSG_TYPE_START_FGS_REQ failed", 0);
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendSuccess() {
        p169n2.a.b("StbAgentImpl", "send FGS state success.");
    }

    @Override // com.startburst.sdk.api.IFileAsrCallback
    public void onSummaryResult(String str) {
        ITextSummaryCallback iTextSummaryCallback = (ITextSummaryCallback) this.f2102b;
        if (iTextSummaryCallback != null) {
            iTextSummaryCallback.onSummaryResult(str);
        }
    }

    @Override // com.startburst.sdk.api.IFileAsrCallback
    public void onTranslate(String str) {
        ITextSummaryCallback iTextSummaryCallback = (ITextSummaryCallback) this.f2102b;
        if (iTextSummaryCallback != null) {
            iTextSummaryCallback.onTranslateResult(str);
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.k
    public int read(byte[] bArr, int i3) throws DefaultImageHeaderParser$Reader$EndOfFileException {
        int i10 = 0;
        int i11 = 0;
        while (i10 < i3 && (i11 = ((InputStream) this.f2102b).read(bArr, i10, i3 - i10)) != -1) {
            i10 += i11;
        }
        if (i10 == 0 && i11 == -1) {
            throw new DefaultImageHeaderParser$Reader$EndOfFileException();
        }
        return i10;
    }

    @Override // p167n.h
    public void s(p167n.j jVar) {
        Toolbar toolbar = (Toolbar) this.f2102b;
        C0338m c0338m = toolbar.f7748a.f7597t;
        if (c0338m == null || !c0338m.m()) {
            Iterator it = toolbar.f7734G.f12784b.iterator();
            while (it.hasNext()) {
                ((Z) ((InterfaceC0897u) it.next())).f12957a.t(jVar);
            }
        }
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = toolbar.f7742O;
        if (eVar != null) {
            eVar.s(jVar);
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.k
    public long skip(long j) throws IOException {
        InputStream inputStream = (InputStream) this.f2102b;
        if (j < 0) {
            return 0L;
        }
        long j2 = j;
        while (j2 > 0) {
            long jSkip = inputStream.skip(j2);
            if (jSkip <= 0) {
                if (inputStream.read() == -1) {
                    break;
                }
                jSkip = 1;
            }
            j2 -= jSkip;
        }
        return j - j2;
    }

    public b(WhiteNoiseDao whiteNoiseDao) {
        this.f2101a = 27;
        kotlin.jvm.internal.h.g(whiteNoiseDao, "whiteNoiseDao");
        this.f2102b = whiteNoiseDao;
    }

    public b(p185oa.b bVar) {
        this.f2101a = 29;
        this.f2102b = bVar;
        new ArrayList();
    }

    public b(int i3) {
        Object eVar;
        this.f2101a = i3;
        switch (i3) {
            case 11:
                this.f2102b = new d(14);
                break;
            case 15:
                this.f2102b = new Handler(Looper.getMainLooper());
                break;
            case 19:
                if (Build.VERSION.SDK_INT >= 28) {
                    eVar = new y();
                } else {
                    eVar = new p031c5.e();
                }
                this.f2102b = eVar;
                break;
            case 22:
                this.f2102b = new HashMap();
                break;
            default:
                this.f2102b = new w(10);
                break;
        }
    }

    public b(View view) {
        this.f2101a = 20;
        if (Build.VERSION.SDK_INT >= 30) {
            K k = new K(view, 22);
            k.c = view;
            this.f2102b = k;
            return;
        }
        this.f2102b = new C0165e(view, 22);
    }

    @Override // com.bumptech.glide.load.data.g
    public void a() {
    }

    @Override // com.startburst.sdk.api.IFileAsrCallback
    public void onAsrResult(String str) {
    }

    public b(Activity activity, Ac.c cVar, f fVar) {
        this.f2101a = 8;
        this.f2102b = cVar;
        String string = PreferenceManager.getDefaultSharedPreferences(activity).getString("preferences_custom_product_search", null);
        if (string != null) {
            string.trim().isEmpty();
        }
    }

    public b(com.facebook.imagepipeline.cache.i iVar, o oVar) {
        this.f2101a = 24;
        this.f2102b = oVar;
    }
}
