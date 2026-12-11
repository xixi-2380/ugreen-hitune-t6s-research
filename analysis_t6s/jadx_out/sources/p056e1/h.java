package p056e1;

import B4.C0165e;
import C4.C0171f;
import Nb.InterfaceC0243c;
import R1.D;
import R1.E;
import R1.r;
import R1.s;
import R1.x;
import Z5.t;
import android.bluetooth.BluetoothDevice;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.InterfaceC0344p;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.q1;
import androidx.appcompat.widget.y1;
import androidx.compose.animation.core.InterfaceC0386n;
import androidx.compose.animation.core.InterfaceC0395x;
import androidx.compose.foundation.text.o;
import androidx.core.view.AbstractC0872f0;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.profileinstaller.c;
import b3.e;
import bleshadow.dagger.internal.b;
import coil.request.i;
import coil.request.j;
import coil.request.p;
import com.bumptech.glide.load.engine.n;
import com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback;
import com.doubaosdk.doubaoagentsdk.callback.IAuthInfoUpdateCallback;
import com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.exoplayer2.P;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.journeyapps.barcodescanner.k;
import com.startburst.sdk.resp.AuthInfoRes;
import com.swmansion.rnscreens.Y;
import com.ugreen.aiaudio.contract.B;
import com.ugreen.aiaudio.core.u;
import com.ugreen.aiaudio.vendor.joygem.JoyGemTerminalOwner;
import com.ugreen.common.l;
import com.ugreen.unisdk.h6magic.custom.ota.g;
import com.ugreen.unisdk.h6magic.utlis.f;
import com.yalantis.ucrop.view.CropImageView;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import io.reactivex.rxjava3.internal.operators.observable.C1875i;
import io.reactivex.rxjava3.internal.operators.observable.O;
import io.reactivex.rxjava3.internal.schedulers.y;
import java.lang.reflect.InvocationHandler;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.load.kotlin.q;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p083g2.a;
import p107i.H;
import p212qa.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements WebMessageListenerBoundaryInterface, q, IAuthInfoUpdateCallback, o0.q, InterfaceC0243c, ISend2BtCallback, s, D, i, b, p167n.h, InterfaceC0386n, c, e, a, Z4.a, com.journeyapps.barcodescanner.a, d, p, Ob.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f30184b;

    public /* synthetic */ h(int i3, Object obj, Object obj2) {
        this.f30183a = i3;
        this.f30184b = obj2;
    }

    @Override // R1.s
    public r C(x xVar) {
        return new E(this);
    }

    @Override // coil.request.i
    public void a(j jVar) {
        R8.e eVar = (R8.e) this.f30184b;
        Context context = eVar.getContext();
        kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        EventDispatcher eventDispatcher = UIManagerHelper.getEventDispatcher(reactContext, eVar.getId());
        if (eventDispatcher != null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("state", "running");
            eventDispatcher.dispatchEvent(new De.a(UIManagerHelper.getSurfaceId(reactContext), eVar.getId(), writableMapCreateMap, 4));
        }
    }

    @Override // coil.request.i
    public void b(j request, coil.request.e eVar) {
        kotlin.jvm.internal.h.g(request, "request");
        R8.e eVar2 = (R8.e) this.f30184b;
        Context context = eVar2.getContext();
        kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        EventDispatcher eventDispatcher = UIManagerHelper.getEventDispatcher(reactContext, eVar2.getId());
        if (eventDispatcher != null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString(com.quick.qt.analytics.pro.j.ai, eVar.c.getMessage());
            eventDispatcher.dispatchEvent(new De.a(UIManagerHelper.getSurfaceId(reactContext), eVar2.getId(), writableMapCreateMap, 2));
        }
        EventDispatcher eventDispatcher2 = UIManagerHelper.getEventDispatcher(reactContext, eVar2.getId());
        if (eventDispatcher2 != null) {
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putString("state", "completed");
            eventDispatcher2.dispatchEvent(new De.a(UIManagerHelper.getSurfaceId(reactContext), eVar2.getId(), writableMapCreateMap2, 1));
        }
    }

    @Override // coil.request.i
    public void c(j request, p pVar) {
        kotlin.jvm.internal.h.g(request, "request");
        Drawable drawable = pVar.f14428a;
        R8.e eVar = (R8.e) this.f30184b;
        Context context = eVar.getContext();
        kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        EventDispatcher eventDispatcher = UIManagerHelper.getEventDispatcher(reactContext, eVar.getId());
        if (eventDispatcher != null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("width", drawable.getIntrinsicWidth());
            writableMapCreateMap.putInt("height", drawable.getIntrinsicHeight());
            writableMapCreateMap.putString("source", request.f14392b.toString());
            eventDispatcher.dispatchEvent(new De.a(UIManagerHelper.getSurfaceId(reactContext), eVar.getId(), writableMapCreateMap, 5));
        }
        EventDispatcher eventDispatcher2 = UIManagerHelper.getEventDispatcher(reactContext, eVar.getId());
        if (eventDispatcher2 != null) {
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putString("state", "completed");
            eventDispatcher2.dispatchEvent(new De.a(UIManagerHelper.getSurfaceId(reactContext), eVar.getId(), writableMapCreateMap2, 1));
        }
    }

    @Override // p083g2.a
    public Object create() {
        y1 y1Var = (y1) this.f30184b;
        return new com.bumptech.glide.load.engine.r((Q1.e) y1Var.f8007a, (Q1.e) y1Var.f8008b, (Q1.e) y1Var.c, (Q1.e) y1Var.f8009d, (n) y1Var.f8010e, (n) y1Var.f8011f, (com.google.common.reflect.x) y1Var.f8012g);
    }

    @Override // androidx.profileinstaller.c
    public void d() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public q f(kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.h hVar) {
        return null;
    }

    @Override // w2.d
    /* JADX INFO: renamed from: get, reason: collision with other method in class */
    public Object mo510get(int i3) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, (int) Math.ceil(((double) i3) / 2.0d), Bitmap.Config.RGB_565);
        kotlin.jvm.internal.h.f(bitmapCreateBitmap, "createBitmap(...)");
        ((Set) this.f30184b).add(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    @Override // p056e1.p
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) ve.a.o(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f30184b).getStatics());
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // p056e1.p
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) ve.a.o(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f30184b).getWebkitToCompatConverter());
    }

    @Override // androidx.profileinstaller.c
    public void h(int i3, Object obj) {
        String str;
        switch (i3) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i3 == 6 || i3 == 7 || i3 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f30184b).setResultCode(i3);
    }

    @Override // p167n.h
    public boolean i(p167n.j jVar, MenuItem menuItem) {
        boolean zOnMenuItemSelected;
        InterfaceC0344p interfaceC0344p = ((ActionMenuView) this.f30184b).f7592A;
        if (interfaceC0344p != null) {
            Toolbar toolbar = (Toolbar) ((C0165e) interfaceC0344p).f234b;
            if (toolbar.f7734G.a(menuItem)) {
                zOnMenuItemSelected = true;
            } else {
                q1 q1Var = toolbar.f7736I;
                zOnMenuItemSelected = q1Var != null ? ((H) ((p082g1.a) q1Var).f30455b).f30869b.onMenuItemSelected(0, menuItem) : false;
            }
            if (zOnMenuItemSelected) {
                return true;
            }
        }
        return false;
    }

    @Override // com.journeyapps.barcodescanner.a
    public void j(com.journeyapps.barcodescanner.b bVar) {
        ((k) this.f30184b).f23658b.f23611a.g();
        C0171f c0171f = ((k) this.f30184b).f23664i;
        synchronized (c0171f) {
            if (c0171f.f600b) {
                c0171f.l();
            }
        }
        ((k) this.f30184b).j.post(new com.jieli.jl_bt_ota.impl.e(4, this, bVar));
    }

    @Override // p212qa.d
    public void k(BluetoothDevice bluetoothDevice, byte[] bArr) {
        int i3 = this.f30183a;
        Object obj = this.f30184b;
        switch (i3) {
            case 25:
                g.c("发送命令成功：" + (bArr != null ? J.c.e0(bArr, true) : null));
                d dVar = (d) obj;
                if (dVar != null) {
                    dVar.k(bluetoothDevice, bArr);
                    return;
                }
                return;
            default:
                com.ugreen.webview.refactor.k kVar = (com.ugreen.webview.refactor.k) obj;
                if (bArr == null) {
                    boolean z10 = l.f27667a;
                    com.tencent.mars.xlog.Log.e("FatFileHelper", "OTA获取版本失败");
                    kVar.invoke("");
                    return;
                }
                if (bArr.length < 5) {
                    throw new IllegalArgumentException("无效的版本响应长度");
                }
                byte b10 = bArr[0];
                if (b10 != -86) {
                    throw new IllegalArgumentException(String.format("非版本响应命令，实际命令码：0x%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1)).toString());
                }
                ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
                byteBufferOrder.get();
                byte b11 = byteBufferOrder.get();
                if (b11 != 3) {
                    throw new IllegalArgumentException(d1.m(b11, "版本号长度异常，期望3字节，实际", " 字节").toString());
                }
                Triple triple = new Triple(Integer.valueOf(byteBufferOrder.get() & 255), Integer.valueOf(byteBufferOrder.get() & 255), Integer.valueOf(byteBufferOrder.get() & 255));
                String log = "OTA版本：V" + triple.getFirst() + "." + triple.getSecond() + "." + triple.getThird();
                kotlin.jvm.internal.h.g(log, "log");
                boolean z11 = l.f27667a;
                com.tencent.mars.xlog.Log.e("FatFileHelper", log);
                kVar.invoke(triple.getFirst() + "." + triple.getSecond() + "." + triple.getThird());
                return;
        }
    }

    @Override // p056e1.p
    public WebViewProviderBoundaryInterface l(com.reactnativecommunity.webview.g gVar) {
        return (WebViewProviderBoundaryInterface) ve.a.o(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f30184b).createWebView(gVar));
    }

    @Override // p056e1.p
    public String[] m() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f30184b).getSupportedFeatures();
    }

    public boolean n(String str) {
        u uVar = (u) this.f30184b;
        if (!uVar.k.get()) {
            com.ugreen.unisdk.h6magic.jl.operate.c cVar = uVar.f27165b.j;
            boolean z10 = str.equals((String) cVar.f29910b) && ((Boolean) ((p051dc.a) cVar.c).invoke()).booleanValue();
            if (!z10) {
                ((Function1) cVar.f29911d).invoke(new B(str));
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    @Override // Nb.InterfaceC0243c
    public void onComplete() {
        ((InterfaceC0243c) this.f30184b).onComplete();
    }

    @Override // Nb.InterfaceC0243c
    public void onError(Throwable it) {
        InterfaceC0243c interfaceC0243c = (InterfaceC0243c) this.f30184b;
        try {
            kotlin.jvm.internal.h.g(it, "it");
            interfaceC0243c.onError(it instanceof IllegalStateException ? new com.topstep.fitcloud.sdk.internal.i(null, it, 1, null) : it);
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            interfaceC0243c.onError(new CompositeException(it, th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:19:0x008f  */
    /* JADX WARN: Code duplicated, block: B:21:0x009b  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bb A[RETURN] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z10, InvocationHandler invocationHandler2) {
        A.n nVar;
        A.n nVar2;
        com.reactnativecommunity.webview.g gVar;
        int i3;
        String str;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) ve.a.o(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        Y[] yArr = new Y[ports.length];
        for (int i10 = 0; i10 < ports.length; i10++) {
            InvocationHandler invocationHandler3 = ports[i10];
            Y y6 = new Y(7, false);
            y6.f26121b = (WebMessagePortBoundaryInterface) ve.a.o(WebMessagePortBoundaryInterface.class, invocationHandler3);
            yArr[i10] = y6;
        }
        if (l.f30187a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) ve.a.o(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type != 0) {
                if (type != 1) {
                    nVar2 = null;
                } else {
                    nVar = new A.n(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
                }
                if (nVar2 != null) {
                    JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) ve.a.o(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                    gVar = (com.reactnativecommunity.webview.g) ((C0165e) this.f30184b).f234b;
                    i3 = nVar2.f32b;
                    if (i3 == 0) {
                        gVar.c((String) nVar2.c, uri.toString());
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder("Wrong data accessor type detected. ");
                    if (i3 != 0) {
                        str = "String";
                    } else if (i3 != 1) {
                        str = "Unknown";
                    } else {
                        str = "ArrayBuffer";
                    }
                    throw new IllegalStateException(o.u(sb2, str, " expected, but got ", "String"));
                }
            }
            nVar = new A.n(16, webMessagePayloadBoundaryInterface.getAsString());
        } else {
            nVar = new A.n(16, webMessageBoundaryInterface.getData());
        }
        nVar2 = nVar;
        if (nVar2 != null) {
            JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface2 = (JsReplyProxyBoundaryInterface) ve.a.o(JsReplyProxyBoundaryInterface.class, invocationHandler2);
            gVar = (com.reactnativecommunity.webview.g) ((C0165e) this.f30184b).f234b;
            i3 = nVar2.f32b;
            if (i3 == 0) {
                gVar.c((String) nVar2.c, uri.toString());
                return;
            }
            StringBuilder sb3 = new StringBuilder("Wrong data accessor type detected. ");
            if (i3 != 0) {
                str = "String";
            } else if (i3 != 1) {
                str = "Unknown";
            } else {
                str = "ArrayBuffer";
            }
            throw new IllegalStateException(o.u(sb3, str, " expected, but got ", "String"));
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendFailed(String str, int i3) {
        ((Oe.a) ((A3.a) this.f30184b).c).onFgsCheckFailed("send FGS_MSG_TYPE_DS_DOWNLOAD_REQ failed", 0);
    }

    @Override // Nb.InterfaceC0243c
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        ((InterfaceC0243c) this.f30184b).onSubscribe(bVar);
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoUpdateCallback
    public void onUpdateSuccess(AuthInfoRes authInfoRes) {
        p169n2.a.b("AuthInfoManager", "authInfoRes ==> " + authInfoRes);
        IAuthInfoGetCallback iAuthInfoGetCallback = (IAuthInfoGetCallback) this.f30184b;
        if (iAuthInfoGetCallback != null) {
            iAuthInfoGetCallback.onAuthInfoLoad(authInfoRes);
        }
    }

    @Override // R1.D
    public com.bumptech.glide.load.data.e p(Uri uri) {
        return new com.bumptech.glide.load.data.a((ContentResolver) this.f30184b, uri, 0);
    }

    @Override // o0.q
    public boolean perform(View view, o0.i iVar) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f30184b;
        if (!swipeDismissBehavior.w(view)) {
            return false;
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        boolean z10 = view.getLayoutDirection() == 1;
        int i3 = swipeDismissBehavior.f21056e;
        view.offsetLeftAndRight((!(i3 == 0 && z10) && (i3 != 1 || z10)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
        f fVar = swipeDismissBehavior.f21054b;
        if (fVar != null) {
            fVar.o(view);
        }
        return true;
    }

    public boolean r() {
        AtomicReference atomicReference = (AtomicReference) this.f30184b;
        return atomicReference.get() == JoyGemTerminalOwner.STOP || atomicReference.get() == JoyGemTerminalOwner.SDK_END;
    }

    @Override // p276x2.d
    public void release(Object obj) {
        Bitmap value = (Bitmap) obj;
        kotlin.jvm.internal.h.g(value, "value");
        ((Set) this.f30184b).remove(value);
        value.recycle();
    }

    @Override // p167n.h
    public void s(p167n.j jVar) {
        p167n.h hVar = ((ActionMenuView) this.f30184b).f7599v;
        if (hVar != null) {
            hVar.s(jVar);
        }
    }

    @Override // Z4.a
    public void t(Typeface typeface) {
        com.google.android.material.internal.b bVar = (com.google.android.material.internal.b) this.f30184b;
        if (bVar.m(typeface)) {
            bVar.i(false);
        }
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        boolean z10;
        p113i6.r rVar = (p113i6.r) this.f30184b;
        synchronized (rVar) {
            z10 = rVar.f31109a.get();
        }
        return !z10;
    }

    public boolean u(JoyGemTerminalOwner candidate) {
        kotlin.jvm.internal.h.g(candidate, "candidate");
        AtomicReference atomicReference = (AtomicReference) this.f30184b;
        while (!atomicReference.compareAndSet(null, candidate)) {
            if (atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }

    public boolean v() {
        u uVar = (u) this.f30184b;
        return !uVar.k.get() && ((Boolean) ((p051dc.a) uVar.f27165b.j.c).invoke()).booleanValue();
    }

    public InterfaceC1964e w(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j javaClass) {
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.r rVar;
        kotlin.jvm.internal.h.g(javaClass, "javaClass");
        kotlin.reflect.jvm.internal.impl.name.c cVarD = javaClass.d();
        if (cVarD == null || LightClassOriginKind.SOURCE != null) {
            Class<?> declaringClass = javaClass.f34110a.getDeclaringClass();
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j jVar = declaringClass != null ? new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j(declaringClass) : null;
            if (jVar != null) {
                InterfaceC1964e interfaceC1964eW = w(jVar);
                Lc.n nVarZ = interfaceC1964eW != null ? interfaceC1964eW.Z() : null;
                InterfaceC1966g interfaceC1966gD = nVarZ != null ? nVarZ.d(javaClass.f(), NoLookupLocation.FROM_JAVA_LOADER) : null;
                if (interfaceC1966gD instanceof InterfaceC1964e) {
                    return (InterfaceC1964e) interfaceC1966gD;
                }
            } else if (cVarD != null && (rVar = (kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.r) kotlin.collections.s.E0(kotlin.reflect.full.a.H(((p266vc.d) this.f30184b).c(cVarD.e())))) != null) {
                w wVar = rVar.f34260l.f34205d;
                wVar.getClass();
                return wVar.v(javaClass.f(), javaClass);
            }
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public kotlin.reflect.jvm.internal.impl.load.kotlin.r z(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        if ("b".equals(hVar.b())) {
            return new Ac.d(this, 2);
        }
        return null;
    }

    public /* synthetic */ h(Object obj, int i3) {
        this.f30183a = i3;
        this.f30184b = obj;
    }

    public h(int i3) {
        this.f30183a = i3;
        switch (i3) {
            case 16:
                this.f30184b = new WeakHashMap();
                break;
            case 18:
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
                kotlin.jvm.internal.h.f(setNewSetFromMap, "newIdentityHashSet(...)");
                this.f30184b = setNewSetFromMap;
                break;
            case 23:
                this.f30184b = new AtomicReference(null);
                break;
            default:
                this.f30184b = new HashSet();
                break;
        }
    }

    @Override // p123j1.a
    public Object get() {
        int i3 = this.f30183a;
        Object obj = this.f30184b;
        switch (i3) {
            case 13:
                int iIntValue = Integer.valueOf(Build.VERSION.SDK_INT).intValue();
                p095h3.c cVar = (p095h3.c) ((p095h3.c) obj).get();
                int i10 = 1;
                if (iIntValue < 23) {
                    return Nb.o.b(Nb.o.j(Boolean.TRUE), O.f32875a);
                }
                C1875i c1875i = new C1875i(new C1869c(new P(cVar, 14), i10), i10);
                y yVar = io.reactivex.rxjava3.schedulers.e.f33112d;
                return c1875i.p(yVar).t(yVar);
            default:
                io.reactivex.rxjava3.internal.schedulers.d dVar = io.reactivex.rxjava3.schedulers.e.f33111b;
                p289y3.a.n(dVar);
                ((t) ((bleshadow.dagger.internal.c) obj).f13949a).getClass();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                return new p074f6.o(30L, dVar);
        }
    }

    @Override // p212qa.d
    public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        int i3 = this.f30183a;
        Object obj = this.f30184b;
        switch (i3) {
            case 25:
                g.c("发送命令失败：" + (baseError != null ? baseError.getMessage() : null));
                d dVar = (d) obj;
                if (dVar != null) {
                    dVar.onError(bluetoothDevice, baseError);
                }
                break;
            default:
                String log = "OTA获取版本失败：" + (baseError != null ? Integer.valueOf(baseError.getCode()) : null) + " : " + (baseError != null ? baseError.getMessage() : null);
                kotlin.jvm.internal.h.g(log, "log");
                boolean z10 = l.f27667a;
                com.tencent.mars.xlog.Log.e("FatFileHelper", log);
                ((com.ugreen.webview.refactor.k) obj).invoke("");
                break;
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoUpdateCallback
    public void onRequestSuccess() {
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendSuccess() {
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoUpdateCallback
    public void onUpdateFailed() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void visitEnd() {
    }

    @Override // androidx.compose.animation.core.InterfaceC0386n
    public InterfaceC0395x get(int i3) {
        return (InterfaceC0395x) this.f30184b;
    }

    @Override // com.journeyapps.barcodescanner.a
    public void e(List list) {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void o(kotlin.reflect.jvm.internal.impl.name.h hVar, kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar) {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void q(kotlin.reflect.jvm.internal.impl.name.h hVar, Object obj) {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void g(kotlin.reflect.jvm.internal.impl.name.h hVar, kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.h hVar2) {
    }
}
