package p206q2;

import G7.g;
import N1.e;
import N1.i;
import Z1.m;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.customview.widget.d;
import androidx.fragment.app.AbstractC0924k0;
import bleshadow.dagger.internal.b;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.A;
import com.doubaosdk.doubaoagentsdk.callback.IFgsStateCheckCallback;
import com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback;
import com.polidea.rxandroidble3.RxBleConnection$RxBleConnectionState;
import com.yalantis.ucrop.view.CropImageView;
import g6.f;
import java.io.File;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Modality;
import kotlin.reflect.jvm.internal.impl.protobuf.q;
import kotlin.reflect.jvm.internal.impl.protobuf.r;
import p045d6.C1745a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements r, e, ISend2BtCallback, i, m, b, d, com.bumptech.glide.load.engine.bitmap_recycle.a, p242t2.d, Ob.i, IFgsStateCheckCallback, org.bouncycastle.jcajce.provider.asymmetric.x509.b, p289y3.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f37356b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37357a;

    public /* synthetic */ a(int i3) {
        this.f37357a = i3;
    }

    public static final boolean g(int i3) {
        PointF pointF = g.f2191l;
        return i3 == 3 || i3 == 1 || i3 == 5;
    }

    public static final boolean h(G7.e eVar, G7.e eVar2) {
        PointF pointF = g.f2191l;
        if (!eVar.q(eVar2) || eVar == eVar2 || eVar.F(eVar2) || eVar2.F(eVar)) {
            return false;
        }
        if (eVar == eVar2) {
            return true;
        }
        if (eVar.f2167H || eVar.f2173f == 4) {
            return eVar.E(eVar2);
        }
        return true;
    }

    public static final boolean i(G7.e eVar, G7.e handler) {
        H7.g gVar;
        int[] iArr;
        PointF pointF = g.f2191l;
        if (eVar != handler) {
            eVar.getClass();
            h.g(handler, "handler");
            if (handler != eVar && (gVar = eVar.f2162C) != null && (iArr = (int[]) gVar.f2489a.get(eVar.f2171d)) != null) {
                for (int i3 : iArr) {
                    if (i3 == handler.f2171d) {
                        return true;
                    }
                }
            }
            if (handler.G(eVar)) {
                return true;
            }
        }
        return false;
    }

    public static final String j(int i3) {
        Lazy lazy = T2.a.c;
        return i3 == Integer.MAX_VALUE ? "" : String.valueOf(i3);
    }

    public static T2.a l(String str) {
        if (str == null) {
            return null;
        }
        try {
            Object value = T2.a.c.getValue();
            h.f(value, "getValue(...)");
            String[] strArrSplit = ((Pattern) value).split(str);
            if (!(strArrSplit.length == 4)) {
                throw new IllegalArgumentException();
            }
            if (!h.b(strArrSplit[0], "bytes")) {
                throw new IllegalArgumentException();
            }
            String str2 = strArrSplit[1];
            h.f(str2, "get(...)");
            int i3 = Integer.parseInt(str2);
            String str3 = strArrSplit[2];
            h.f(str3, "get(...)");
            int i10 = Integer.parseInt(str3);
            String str4 = strArrSplit[3];
            h.f(str4, "get(...)");
            int i11 = Integer.parseInt(str4);
            if (!(i10 > i3)) {
                throw new IllegalArgumentException();
            }
            if (i11 > i10) {
                return i10 < i11 - 1 ? new T2.a(i3, i10) : new T2.a(i3, Integer.MAX_VALUE);
            }
            throw new IllegalArgumentException();
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException(String.format(null, "Invalid Content-Range header value: \"%s\"", Arrays.copyOf(new Object[]{str}, 1)), e10);
        }
    }

    public static boolean o(float f10, float f11, View view) {
        return CropImageView.DEFAULT_ASPECT_RATIO <= f10 && f10 <= ((float) view.getWidth()) && CropImageView.DEFAULT_ASPECT_RATIO <= f11 && f11 <= ((float) view.getHeight());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.a
    public Bitmap c(int i3, int i10, Bitmap.Config config) {
        return Bitmap.createBitmap(i3, i10, config);
    }

    public void e(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.a
    public Bitmap f(int i3, int i10, Bitmap.Config config) {
        return Bitmap.createBitmap(i3, i10, config);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.r
    public q findValueByNumber(int i3) {
        return ProtoBuf$Modality.valueOf(i3);
    }

    @Override // p123j1.a
    public Object get() {
        switch (this.f37357a) {
            case 8:
                return Integer.valueOf(Build.VERSION.SDK_INT).intValue() < 26 ? new f() : new g6.g();
            default:
                return new C1745a();
        }
    }

    @Override // N1.a
    public boolean k(Object obj, File file, N1.g gVar) throws Throwable {
        try {
            p071f2.a.d(((X1.h) ((X1.d) ((A) obj).get()).f5603a.f5602b).f5618a.f3300d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e10) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e10);
            return false;
        }
    }

    @Override // p289y3.b
    public boolean loadLibrary(String str) {
        System.loadLibrary(str);
        return true;
    }

    @Override // N1.i
    public EncodeStrategy m(N1.g gVar) {
        return EncodeStrategy.SOURCE;
    }

    public boolean n(CharSequence charSequence) {
        return false;
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IFgsStateCheckCallback
    public void onFgsCheckError(String str, int i3) {
        p094h1.a.a().h(83, new byte[]{1});
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IFgsStateCheckCallback
    public void onFgsCheckSuccess() {
        p094h1.a.a().h(83, new byte[]{0});
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendFailed(String str, int i3) {
        p169n2.a.b("StbAgentImpl", "发送获取token.  msg ==> " + str + " errorCode ==> " + i3);
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendSuccess() {
        p169n2.a.b("StbAgentImpl", "发送获取token.");
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        switch (this.f37357a) {
            case 19:
                return ((RxBleConnection$RxBleConnectionState) obj) == RxBleConnection$RxBleConnectionState.DISCONNECTED;
            default:
                return true;
        }
    }

    public a(X1.b bVar, AbstractC0924k0 abstractC0924k0) {
        this.f37357a = 7;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.a
    public void b() {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.a
    public void a(int i3) {
    }

    @Override // N1.e
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }
}
