package androidx.core.view;

import C4.C0171f;
import Nb.InterfaceC0243c;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.reactnativecommunity.webview.RNCWebViewMessagingModule;
import com.ugreen.iot.R;
import com.ugreen.uikit.dialog.C1703b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import p167n.C2151c;

/* JADX INFO: renamed from: androidx.core.view.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0892p0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12776b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f12777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f12778e;

    public /* synthetic */ RunnableC0892p0(Object obj, Object obj2, Object obj3, Object obj4, int i3) {
        this.f12775a = i3;
        this.f12776b = obj;
        this.c = obj2;
        this.f12777d = obj3;
        this.f12778e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12775a) {
            case 0:
                r0.h((View) this.f12776b, (w0) this.c, (C0886m0) this.f12777d);
                ((ValueAnimator) this.f12778e).start();
                return;
            case 1:
                String str = (String) this.f12776b;
                String str2 = (String) this.c;
                String str3 = (String) this.f12777d;
                Promise promise = (Promise) this.f12778e;
                try {
                    String strB = com.ReactNativeBlobUtil.v.b(str);
                    File file = new File(strB);
                    boolean zCreateNewFile = file.createNewFile();
                    if (str3.equals("uri")) {
                        File file2 = new File(str2.replace("ReactNativeBlobUtil-file://", ""));
                        if (!file2.exists()) {
                            promise.reject("ENOENT", "Source file : " + str2 + " does not exist");
                            return;
                        }
                        FileInputStream fileInputStream = new FileInputStream(file2);
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        byte[] bArr = new byte[10240];
                        for (int i3 = fileInputStream.read(bArr); i3 > 0; i3 = fileInputStream.read(bArr)) {
                            fileOutputStream.write(bArr, 0, i3);
                        }
                        fileInputStream.close();
                        fileOutputStream.close();
                    } else {
                        if (!zCreateNewFile) {
                            promise.reject("EEXIST", "File `" + strB + "` already exists");
                            return;
                        }
                        new FileOutputStream(file).write(com.ReactNativeBlobUtil.v.c(str2, str3));
                    }
                    promise.resolve(strB);
                    return;
                } catch (Exception e10) {
                    promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
                    return;
                }
            case 2:
                com.reactnativecommunity.webview.g gVar = (com.reactnativecommunity.webview.g) this.f12776b;
                com.reactnativecommunity.webview.g gVar2 = (com.reactnativecommunity.webview.g) this.f12778e;
                RNCWebViewMessagingModule rNCWebViewMessagingModule = gVar2.f25172g;
                com.reactnativecommunity.webview.h hVar = gVar2.f25173h;
                if (hVar == null) {
                    return;
                }
                WritableMap writableMapA = hVar.a(gVar, (String) this.c);
                writableMapA.putString("data", (String) this.f12777d);
                if (rNCWebViewMessagingModule == null) {
                    gVar2.a(gVar, new De.a(com.reactnativecommunity.webview.r.a(gVar), writableMapA, 13, false));
                    return;
                }
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putMap("nativeEvent", writableMapA);
                writableNativeMap.putString("messagingModuleName", gVar2.f25171f);
                rNCWebViewMessagingModule.onMessage(writableNativeMap);
                return;
            case 3:
                View view = (View) this.f12778e;
                if (!((Boolean) ((C1703b) this.c).invoke()).booleanValue() || ((C0171f) this.f12777d).f600b) {
                    return;
                }
                Context context = view.getContext();
                kotlin.jvm.internal.h.f(context, "getContext(...)");
                Animation animationJ = C0171f.j(R.anim.uikit_anim_bottom_enter, context);
                if (animationJ == null) {
                    return;
                }
                view.clearAnimation();
                view.startAnimation(animationJ);
                return;
            case 4:
                if (((AtomicBoolean) this.f12776b).compareAndSet(false, true)) {
                    io.reactivex.rxjava3.disposables.a aVar = (io.reactivex.rxjava3.disposables.a) this.c;
                    if (!aVar.f32726b) {
                        synchronized (aVar) {
                            try {
                                if (!aVar.f32726b) {
                                    androidx.compose.runtime.changelist.D d10 = aVar.f32725a;
                                    aVar.f32725a = null;
                                    io.reactivex.rxjava3.disposables.a.f(d10);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        break;
                    }
                    InterfaceC0243c interfaceC0243c = (InterfaceC0243c) this.f12777d;
                    io.reactivex.rxjava3.internal.operators.completable.i iVar = (io.reactivex.rxjava3.internal.operators.completable.i) this.f12778e;
                    interfaceC0243c.onError(new TimeoutException(io.reactivex.rxjava3.internal.util.d.e(iVar.f32771b, iVar.c)));
                    return;
                }
                return;
            default:
                p167n.d dVar = (p167n.d) ((com.google.android.exoplayer2.P) this.f12778e).f20693b;
                p167n.l lVar = (p167n.l) this.c;
                C2151c c2151c = (C2151c) this.f12776b;
                if (c2151c != null) {
                    dVar.f36014z = true;
                    c2151c.f35994b.c(false);
                    dVar.f36014z = false;
                }
                if (lVar.isEnabled() && lVar.hasSubMenu()) {
                    ((p167n.j) this.f12777d).q(lVar, null, 4);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ RunnableC0892p0(Object obj, Object obj2, Object obj3, Object obj4, int i3, boolean z10) {
        this.f12775a = i3;
        this.f12778e = obj;
        this.f12776b = obj2;
        this.c = obj3;
        this.f12777d = obj4;
    }
}
