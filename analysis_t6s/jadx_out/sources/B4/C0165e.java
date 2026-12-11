package B4;

import R1.C0245b;
import R1.InterfaceC0249f;
import android.R;
import android.bluetooth.BluetoothDevice;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Parcel;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.InterfaceC0344p;
import androidx.compose.animation.core.InterfaceC0379g;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.C0430k;
import androidx.compose.foundation.gestures.InterfaceC0431l;
import androidx.compose.foundation.lazy.layout.InterfaceC0484g;
import androidx.compose.runtime.C0674e0;
import androidx.compose.runtime.C0676f0;
import androidx.compose.ui.layout.X;
import androidx.core.view.I;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import com.facebook.react.bridge.Promise;
import com.startburst.sdk.api.IConnectionCallback;
import com.startburst.sdk.api.IFileAsrCallback;
import com.startburst.sdk.api.ITextSummaryCallback;
import com.ugreen.aiaudio.vendor.joygem.JoyGemConnectionState;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: B4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C0165e implements IFileAsrCallback, N4.a, kotlin.reflect.jvm.internal.impl.descriptors.r, Ob.g, R1.s, InterfaceC0249f, R1.D, bleshadow.dagger.internal.b, InterfaceC0344p, InterfaceC0431l, InterfaceC0484g, com.bumptech.glide.load.resource.bitmap.k, com.facebook.imagepipeline.cache.l, IConnectionCallback, Callback, p257ua.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f234b;

    public /* synthetic */ C0165e(int i3, boolean z10) {
        this.f233a = i3;
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC0431l
    public InterfaceC0379g A() {
        return (InterfaceC0379g) this.f234b;
    }

    @Override // com.facebook.imagepipeline.cache.l
    public void B(Object obj) {
        ((com.facebook.imagepipeline.cache.m) this.f234b).getClass();
    }

    @Override // R1.s
    public R1.r C(R1.x xVar) {
        switch (this.f233a) {
            case 10:
                return new C0245b((Context) this.f234b, this);
            case 11:
                return new C0245b((Resources) this.f234b, R1.C.f4380b);
            default:
                return new R1.E(this);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r D(InterfaceC1969j owner) {
        kotlin.jvm.internal.h.g(owner, "owner");
        return this;
    }

    @Override // R1.InterfaceC0249f
    public Object F(int i3, Resources.Theme theme, Resources resources) {
        return resources.openRawResource(i3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r G(CallableMemberDescriptor$Kind kind) {
        kotlin.jvm.internal.h.g(kind, "kind");
        return this;
    }

    public void I(Object obj, Object obj2) {
        androidx.collection.t tVar = (androidx.collection.t) this.f234b;
        int iE = tVar.e(obj);
        boolean z10 = iE < 0;
        Object obj3 = z10 ? null : tVar.c[iE];
        if (obj3 != null) {
            if (obj3 instanceof androidx.collection.w) {
                ((androidx.collection.w) obj3).d(obj2);
            } else if (obj3 != obj2) {
                androidx.collection.w wVar = new androidx.collection.w();
                wVar.d(obj3);
                wVar.d(obj2);
                obj2 = wVar;
            }
            obj2 = obj3;
        }
        if (!z10) {
            tVar.c[iE] = obj2;
            return;
        }
        int i3 = ~iE;
        tVar.f8094b[i3] = obj;
        tVar.c[i3] = obj2;
    }

    public void J(byte b10) {
        ((Parcel) this.f234b).writeByte(b10);
    }

    public void K(float f10) {
        ((Parcel) this.f234b).writeFloat(f10);
    }

    public void L(long j) {
        long jB = T.m.b(j);
        byte b10 = 0;
        if (!T.n.a(jB, 0L)) {
            if (T.n.a(jB, 4294967296L)) {
                b10 = 1;
            } else if (T.n.a(jB, 8589934592L)) {
                b10 = 2;
            }
        }
        J(b10);
        if (T.n.a(T.m.b(j), 0L)) {
            return;
        }
        K(T.m.c(j));
    }

    public void M() {
        View view = (View) this.f234b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public FutureTask N(Context context, String str, p056e1.h hVar) {
        FutureTask futureTask = new FutureTask(new T5.r(context, str, hVar));
        ((ExecutorService) this.f234b).execute(futureTask);
        return futureTask;
    }

    public synchronized void O(M1.c cVar) {
        cVar.f3296b = null;
        cVar.c = null;
        ((ArrayDeque) this.f234b).offer(cVar);
    }

    public boolean P(Object obj, Object obj2) {
        androidx.collection.t tVar = (androidx.collection.t) this.f234b;
        Object objB = tVar.b(obj);
        if (objB == null) {
            return false;
        }
        if (!(objB instanceof androidx.collection.w)) {
            if (!objB.equals(obj2)) {
                return false;
            }
            tVar.g(obj);
            return true;
        }
        androidx.collection.w wVar = (androidx.collection.w) objB;
        boolean zJ = wVar.j(obj2);
        if (zJ && wVar.b()) {
            tVar.g(obj);
        }
        return zJ;
    }

    public void Q(Object obj) {
        boolean zB;
        androidx.collection.t tVar = (androidx.collection.t) this.f234b;
        long[] jArr = tVar.f8093a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i3 - length)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((255 & j) < 128) {
                        int i12 = (i3 << 3) + i11;
                        Object obj2 = tVar.f8094b[i12];
                        Object obj3 = tVar.c[i12];
                        if (obj3 instanceof androidx.collection.w) {
                            androidx.collection.w wVar = (androidx.collection.w) obj3;
                            wVar.j(obj);
                            zB = wVar.b();
                        } else {
                            zB = obj3 == obj;
                        }
                        if (zB) {
                            tVar.h(i12);
                        }
                    }
                    j >>= 8;
                }
                if (i10 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    public void R() {
        View viewFindViewById;
        View view = (View) this.f234b;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new I(0, viewFindViewById));
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public int a() {
        return ((androidx.compose.foundation.pager.o) this.f234b).j();
    }

    @Override // Ob.g
    public void accept(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("BondProfileHelper");
        bVar.b("polling profileState(%s): %d", ((BluetoothDevice) this.f234b).getAddress(), Integer.valueOf(iIntValue));
    }

    @Override // R1.InterfaceC0249f
    public Class b() {
        return InputStream.class;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public InterfaceC1977s build() {
        return (Oc.b) this.f234b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r c(EmptyList parameters) {
        kotlin.jvm.internal.h.g(parameters, "parameters");
        return this;
    }

    @Override // R1.InterfaceC0249f
    public void close(Object obj) throws IOException {
        ((InputStream) obj).close();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public int d() {
        return ((androidx.compose.foundation.pager.o) this.f234b).f9131g;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public int e() {
        return ((androidx.compose.foundation.pager.o) this.f234b).f9130f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r f(List parameters) {
        kotlin.jvm.internal.h.g(parameters, "parameters");
        return this;
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC0431l
    public float g(float f10, float f11, float f12) {
        float f13 = f11 + f10;
        if (f10 >= CropImageView.DEFAULT_ASPECT_RATIO && f13 <= f12) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO && f13 > f12) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        float f14 = f13 - f12;
        return Math.abs(f10) < Math.abs(f14) ? f10 : f14;
    }

    @Override // p123j1.a
    public Object get() {
        ContentResolver contentResolver = ((Context) ((bleshadow.dagger.internal.c) this.f234b).f13949a).getContentResolver();
        p289y3.a.n(contentResolver);
        return contentResolver;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.k
    public int getUInt16() {
        return (getUInt8() << 8) | getUInt8();
    }

    @Override // com.bumptech.glide.load.resource.bitmap.k
    public short getUInt8() throws DefaultImageHeaderParser$Reader$EndOfFileException {
        ByteBuffer byteBuffer = (ByteBuffer) this.f234b;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new DefaultImageHeaderParser$Reader$EndOfFileException();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public int h() {
        androidx.compose.foundation.pager.o oVar = (androidx.compose.foundation.pager.o) this.f234b;
        return oVar.m() + oVar.k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r i(p177nc.g additionalAnnotations) {
        kotlin.jvm.internal.h.g(additionalAnnotations, "additionalAnnotations");
        return this;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public int j() {
        return ((androidx.compose.foundation.pager.d) kotlin.collections.s.K0(((androidx.compose.foundation.pager.o) this.f234b).i().f9110a)).f9086a;
    }

    @Override // com.facebook.imagepipeline.cache.l
    public void k(Object obj) {
        ((com.facebook.imagepipeline.cache.m) this.f234b).getClass();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public int l(int i3) {
        Object obj;
        List list = ((androidx.compose.foundation.pager.o) this.f234b).i().f9110a;
        int size = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i10);
            if (((androidx.compose.foundation.pager.d) obj).f9086a == i3) {
                break;
            }
            i10++;
        }
        androidx.compose.foundation.pager.d dVar = (androidx.compose.foundation.pager.d) obj;
        if (dVar != null) {
            return dVar.f9095m;
        }
        return 0;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public void n(int i3, int i10) {
        androidx.compose.foundation.pager.o oVar = (androidx.compose.foundation.pager.o) this.f234b;
        float fL = i10 / oVar.l();
        Oe.b bVar = oVar.f9129e;
        ((C0676f0) bVar.c).l(i3);
        ((androidx.compose.foundation.lazy.layout.z) bVar.f3958f).b(i3);
        if (Math.abs(fL) == CropImageView.DEFAULT_ASPECT_RATIO) {
            fL = 0.0f;
        }
        ((C0674e0) bVar.f3956d).l(fL);
        bVar.f3957e = null;
        X x = (X) oVar.x.getValue();
        if (x != null) {
            ((androidx.compose.ui.node.B) x).i();
        }
    }

    @Override // com.startburst.sdk.api.IConnectionCallback
    public void onAuthentication() {
        ((Function2) this.f234b).invoke(JoyGemConnectionState.AUTHENTICATED, null);
    }

    @Override // com.startburst.sdk.api.IFileAsrCallback
    public void onError(String str) {
        ITextSummaryCallback iTextSummaryCallback = (ITextSummaryCallback) this.f234b;
        if (iTextSummaryCallback != null) {
            iTextSummaryCallback.onError(1003, str);
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException e10) {
        kotlin.jvm.internal.h.g(call, "call");
        kotlin.jvm.internal.h.g(e10, "e");
        Log.e("PlainHttpClient", "Plain HTTP request failed: ".concat(e10.getClass().getSimpleName()));
        G1.b bVar = (G1.b) this.f234b;
        String message = e10.getMessage();
        if (message == null) {
            message = "HTTP request failed";
        }
        bVar.onError(message);
    }

    @Override // com.startburst.sdk.api.IConnectionCallback
    public void onIotConnectFailure(String str, int i3) {
        ((Function2) this.f234b).invoke(JoyGemConnectionState.FAILED, String.valueOf(i3));
    }

    @Override // com.startburst.sdk.api.IConnectionCallback
    public void onIotConnected() {
        ((Function2) this.f234b).invoke(JoyGemConnectionState.CONNECTED, null);
    }

    @Override // com.startburst.sdk.api.IConnectionCallback
    public void onIotDisconnected() {
        ((Function2) this.f234b).invoke(JoyGemConnectionState.DISCONNECTED, null);
    }

    @Override // p257ua.a
    public void onProgress(float f10) {
        p257ua.a aVar = (p257ua.a) this.f234b;
        if (aVar != null) {
            aVar.onProgress(f10);
        }
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        G1.b bVar = (G1.b) this.f234b;
        kotlin.jvm.internal.h.g(call, "call");
        kotlin.jvm.internal.h.g(response, "response");
        try {
            ResponseBody responseBodyBody = response.body();
            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
            if (strString == null) {
                strString = "";
            }
            bVar.getClass();
            ((Promise) bVar.f2102b).resolve(strString);
        } catch (Exception e10) {
            Log.e("PlainHttpClient", "Plain HTTP response error: ".concat(e10.getClass().getSimpleName()));
            String message = e10.getMessage();
            if (message == null) {
                message = "Failed to read response";
            }
            bVar.onError(message);
        } finally {
            response.close();
        }
    }

    @Override // p257ua.a
    public void onStart(String str) {
        p257ua.a aVar = (p257ua.a) this.f234b;
        if (aVar != null) {
            aVar.onStart(str);
        }
    }

    @Override // p257ua.a
    public void onSuccess() {
        p257ua.a aVar = (p257ua.a) this.f234b;
        if (aVar != null) {
            aVar.onSuccess();
        }
    }

    @Override // com.startburst.sdk.api.IFileAsrCallback
    public void onSummaryResult(String str) {
        ITextSummaryCallback iTextSummaryCallback = (ITextSummaryCallback) this.f234b;
        if (iTextSummaryCallback != null) {
            iTextSummaryCallback.onSummaryResult(str);
        }
    }

    @Override // com.startburst.sdk.api.IFileAsrCallback
    public void onTranslate(String str) {
        ITextSummaryCallback iTextSummaryCallback = (ITextSummaryCallback) this.f234b;
        if (iTextSummaryCallback != null) {
            iTextSummaryCallback.onTranslateResult(str);
        }
    }

    @Override // R1.D
    public com.bumptech.glide.load.data.e p(Uri uri) {
        return new com.bumptech.glide.load.data.m(1, uri, (ContentResolver) this.f234b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r q(C1972m visibility) {
        kotlin.jvm.internal.h.g(visibility, "visibility");
        return this;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.k
    public int read(byte[] bArr, int i3) {
        ByteBuffer byteBuffer = (ByteBuffer) this.f234b;
        int iMin = Math.min(i3, byteBuffer.remaining());
        if (iMin == 0) {
            return -1;
        }
        byteBuffer.get(bArr, 0, iMin);
        return iMin;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r s(kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
        return this;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.k
    public long skip(long j) {
        ByteBuffer byteBuffer = (ByteBuffer) this.f234b;
        int iMin = (int) Math.min(byteBuffer.remaining(), j);
        byteBuffer.position(byteBuffer.position() + iMin);
        return iMin;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public Object t(Function2 function2, Continuation continuation) {
        Object objD = ((androidx.compose.foundation.pager.o) this.f234b).d(MutatePriority.Default, function2, continuation);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.m.f33901a;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public float w(int i3, int i10) {
        return ((i3 - ((C0676f0) ((androidx.compose.foundation.pager.o) this.f234b).f9129e.c).k()) * h()) + i10;
    }

    @Override // com.facebook.imagepipeline.cache.l
    public void x(Object obj) {
        ((com.facebook.imagepipeline.cache.m) this.f234b).getClass();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r y(AbstractC2037w type) {
        kotlin.jvm.internal.h.g(type, "type");
        return this;
    }

    public /* synthetic */ C0165e(Object obj, int i3) {
        this.f233a = i3;
        this.f234b = obj;
    }

    @Override // p257ua.a
    public void onError(int i3) {
        p257ua.a aVar = (p257ua.a) this.f234b;
        if (aVar != null) {
            aVar.onError(i3);
        }
    }

    public C0165e(p192p2.d dVar) {
        this.f233a = 3;
        this.f234b = new com.facebook.datasource.e(1);
    }

    public C0165e(int i3) {
        this.f233a = i3;
        switch (i3) {
            case 14:
                this.f234b = Executors.newSingleThreadExecutor();
                break;
            case 15:
                char[] cArr = p071f2.n.f30308a;
                this.f234b = new ArrayDeque(0);
                break;
            case 18:
                C0430k c0430k = C0430k.f8532a;
                this.f234b = C0430k.f8533b;
                break;
            case 20:
                long[] jArr = androidx.collection.A.f8026a;
                this.f234b = new androidx.collection.t();
                break;
            case 23:
                this.f234b = new HashSet();
                break;
            default:
                this.f234b = new CopyOnWriteArrayList();
                break;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r H() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r m() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r o() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r r() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r v() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r z() {
        return this;
    }

    public C0165e(ByteBuffer byteBuffer) {
        this.f233a = 24;
        this.f234b = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r E(p201pc.u uVar) {
        return this;
    }

    @Override // com.startburst.sdk.api.IFileAsrCallback
    public void onAsrResult(String str) {
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public kotlin.reflect.jvm.internal.impl.descriptors.r u(Modality modality) {
        return this;
    }
}
