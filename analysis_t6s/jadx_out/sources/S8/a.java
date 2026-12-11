package S8;

import U8.c;
import Y5.l;
import android.app.Application;
import android.content.Context;
import android.location.LocationManager;
import android.os.Looper;
import android.util.Log;
import androidx.fragment.app.AbstractC0924k0;
import androidx.p011lifecycle.V;
import androidx.p011lifecycle.g0;
import coil.decode.f;
import coil.decode.v;
import com.facebook.imagepipeline.cache.g;
import com.facebook.react.bridge.Promise;
import com.linecorp.apng.decoder.Apng;
import com.linecorp.apng.decoder.ApngException;
import com.polidea.rxandroidble3.exceptions.BleException;
import com.topstep.fitcloud.sdk.exception.FcException;
import com.ugreen.aiaudio.contract.AiRecordingKeepAliveType;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.platform.android.AiAudioForegroundService;
import com.ugreen.care.repo.languagepack.e;
import com.ugreen.common.dialog.BaseDialogFragment;
import com.ugreen.fitcloudsdk.d;
import com.ugreen.fitcloudsdk.k;
import com.ugreen.iot.adapter.T;
import com.ugreen.iot.ui.dialog.A;
import com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity;
import com.ugreen.iot.utils.o;
import com.ugreen.mimi.presentation.MimiProfileActivity;
import com.ugreen.rnmodule.communication.UgreenNativeModule;
import com.ugreen.rnmodule.ear.UGRNAIAssistantModule;
import com.ugreen.rnmodule.ear.model.HomeBarRectType;
import com.ugreen.uikit.dialog.C1718q;
import io.reactivex.rxjava3.exceptions.UndeliverableException;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.TimeoutException;
import kotlin.collections.p;
import kotlin.jvm.internal.h;
import kotlin.m;
import okio.Okio;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4690b;

    public /* synthetic */ a(Context context) {
        this.f4689a = 5;
        o oVar = o.f29090a;
        this.f4690b = context;
    }

    @Override // p051dc.a
    public final Object invoke() throws IOException {
        boolean zIsApng;
        e eVar;
        f fVar = null;
        switch (this.f4689a) {
            case 0:
                b bVar = (b) this.f4690b;
                int i3 = Q5.b.f4270o;
                v vVar = bVar.f4691a;
                String filePath = vVar.a().toString();
                h.g(filePath, "filePath");
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(new File(filePath)), 8192);
                    try {
                        zIsApng = Apng.INSTANCE.isApng(bufferedInputStream);
                        break;
                    } catch (ApngException unused) {
                        zIsApng = false;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            R5.a.k(bufferedInputStream, th);
                            throw th2;
                        }
                    }
                    bufferedInputStream.close();
                } catch (Exception unused2) {
                    zIsApng = false;
                }
                if (zIsApng) {
                    int i10 = Q5.b.f4270o;
                    String filePath2 = vVar.a().toString();
                    h.g(filePath2, "filePath");
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(new File(filePath2)), 8192);
                    try {
                        Apng apngDecode = Apng.INSTANCE.decode(bufferedInputStream2);
                        Q5.b bVar2 = new Q5.b(new Q5.a(apngDecode, apngDecode.getWidth(), apngDecode.getHeight(), 160, new E9.a(3)));
                        bufferedInputStream2.close();
                        fVar = new f(bVar2, false);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            R5.a.k(bufferedInputStream2, th3);
                            throw th4;
                        }
                    }
                }
                return fVar;
            case 1:
                c cVar = (c) this.f4690b;
                return Okio.buffer(new U8.b(cVar.f5243a.getSource(), cVar));
            case 2:
                return new X8.b((X8.c) this.f4690b, Looper.getMainLooper());
            case 3:
                return B.b(((l) this.f4690b).hashCode(), "InvisibleFragment-");
            case 4:
                com.ugreen.aiaudio.platform.android.h hVar = (com.ugreen.aiaudio.platform.android.h) this.f4690b;
                synchronized (hVar.f27237d) {
                    if (hVar.f27241h) {
                        AiRecordingKeepAliveType aiRecordingKeepAliveType = (AiRecordingKeepAliveType) hVar.c.get();
                        if (aiRecordingKeepAliveType != null) {
                            Object obj = AiAudioForegroundService.f27205a;
                            if (p058e3.a.t()) {
                                G gA = hVar.a(aiRecordingKeepAliveType);
                                if (gA instanceof E) {
                                    Log.e("AiAudioForegroundKeeper", "restart foreground service failed: " + ((E) gA).f26980a.getMessage());
                                }
                            }
                        }
                    } else {
                        Object obj2 = AiAudioForegroundService.f27205a;
                        a listener = hVar.f27242i;
                        h.g(listener, "listener");
                        AiAudioForegroundService.f27206b.remove(listener);
                    }
                }
                return m.f33901a;
            case 5:
                Context context = (Context) this.f4690b;
                o oVar = o.f29090a;
                return new com.ugreen.aiaudio.vendor.sparkchain.E(context, new D1.e(context, 16), new p206q2.a(16), new com.ugreen.aiisolate.e(context, 1), new com.ugreen.aiisolate.e(context, 0));
            case 6:
                com.ugreen.care.repo.languagepack.f fVar2 = (com.ugreen.care.repo.languagepack.f) this.f4690b;
                e eVar2 = com.ugreen.care.repo.languagepack.f.f27535d;
                if (eVar2 != null) {
                    return eVar2;
                }
                synchronized (com.ugreen.care.repo.languagepack.f.c) {
                    eVar = com.ugreen.care.repo.languagepack.f.f27535d;
                    if (eVar == null) {
                        eVar = new e(fVar2.f().languageSoftwarePackDao(), fVar2.f().languageSoftwareDao(), fVar2.f().languageResourceRefDao());
                        com.ugreen.care.repo.languagepack.f.f27535d = eVar;
                    }
                    break;
                }
                return eVar;
            case 7:
                BaseDialogFragment baseDialogFragment = (BaseDialogFragment) this.f4690b;
                return new g0(baseDialogFragment.requireActivity().getApplication(), baseDialogFragment, null);
            case 8:
                Application application = (Application) this.f4690b;
                g gVar = k.f28223a;
                d dVar = new d();
                V.f13169i.f13174f.a(dVar);
                Ne.b bVar3 = Ne.d.f3853a;
                Ne.a aVar = new Ne.a();
                bVar3.getClass();
                if (aVar == bVar3) {
                    throw new IllegalArgumentException("Cannot plant Timber into itself.");
                }
                ArrayList arrayList = Ne.d.f3854b;
                synchronized (arrayList) {
                    arrayList.add(aVar);
                    Object[] array = arrayList.toArray(new Ne.c[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    Ne.d.c = (Ne.c[]) array;
                }
                w2.c cVar2 = new w2.c(8);
                e6.a aVar2 = p019b6.g.c;
                aVar2.getClass();
                e6.a aVar3 = new e6.a(3, 2, 2, true, false, aVar2.f30247f);
                p019b6.g.a("Received new options (%s) and merged with old setup: %s. New setup: %s", cVar2, aVar2, aVar3);
                p019b6.g.c = aVar3;
                if (k.f28224b == null) {
                    synchronized (gVar) {
                        if (k.f28224b == null) {
                            p197p8.a aVar4 = new p197p8.a(application, dVar);
                            aVar4.c = true;
                            aVar4.f37141d = new p235s8.b();
                            k.f28224b = new p034c8.f(aVar4);
                        }
                        break;
                    }
                }
                p034c8.f fVar3 = k.f28224b;
                h.d(fVar3);
                k.f28224b = fVar3;
                HashSet hashSet = new HashSet();
                hashSet.addAll(p.U0(new Class[]{BleException.class, FcException.class, TimeoutException.class, InterruptedException.class, UndeliverableException.class}));
                com.ugreen.unisdk.h6magic.custom.ota.a.f29876a = new com.ugreen.fitcloudsdk.l(hashSet);
                p034c8.f fVar4 = k.f28224b;
                if (fVar4 != null) {
                    fVar4.b();
                }
                Log.i("FitCloudSDK", "==>fitCloudSDKInit");
                com.ugreen.common.utils.g.f27686a = true;
                boolean z10 = com.ugreen.common.l.f27667a;
                com.tencent.mars.xlog.Log.i("FitCloudInitializer", "FitCloudSDK initialized");
                return m.f33901a;
            case 9:
                Object systemService = ((com.ugreen.common.utils.m) this.f4690b).f27694a.getSystemService("location");
                h.e(systemService, "null cannot be cast to non-null type android.location.LocationManager");
                return (LocationManager) systemService;
            case 10:
                com.ugreen.iot.ui.dialog.k kVar = (com.ugreen.iot.ui.dialog.k) this.f4690b;
                return new T(kVar.f28623f, new K5.d(kVar, 17));
            case 11:
                A a2 = (A) this.f4690b;
                return new T(a2.f28564f, new K5.d(a2, 21));
            case 12:
                DialogPriorityDemoActivity dialogPriorityDemoActivity = (DialogPriorityDemoActivity) this.f4690b;
                int i11 = DialogPriorityDemoActivity.f28585o;
                WeakHashMap weakHashMap = C1718q.f29777i;
                AbstractC0924k0 supportFragmentManager = dialogPriorityDemoActivity.getSupportFragmentManager();
                h.f(supportFragmentManager, "getSupportFragmentManager(...)");
                return com.bumptech.glide.c.H(supportFragmentManager);
            case 13:
                return (HomeBarRectType) ((com.ugreen.iot.ui.fragment.home.e) this.f4690b).invoke();
            case 14:
                ((com.ugreen.iot.ui.fragment.home.e) this.f4690b).invoke();
                return m.f33901a;
            case 15:
                ((com.ugreen.iot.ui.fragment.home.e) this.f4690b).invoke();
                return m.f33901a;
            case 16:
                MimiProfileActivity mimiProfileActivity = (MimiProfileActivity) this.f4690b;
                int i12 = MimiProfileActivity.j;
                Application application2 = mimiProfileActivity.getApplication();
                h.f(application2, "getApplication(...)");
                return new com.ugreen.mimi.presentation.e(application2);
            case 17:
                return UgreenNativeModule.eventEmitter_delegate$lambda$0((UgreenNativeModule) this.f4690b);
            case 18:
                return UGRNAIAssistantModule.init$lambda$1((Promise) this.f4690b);
            case 19:
                return new p139ka.d((p139ka.e) this.f4690b, Looper.getMainLooper());
            case 20:
                return h.k((Object[]) this.f4690b);
            case 21:
                return ((Iterable) this.f4690b).iterator();
            case 22:
                return this.f4690b;
            case 23:
                return new p150la.c((p150la.d) this.f4690b);
            default:
                return new p163ma.a((p163ma.b) this.f4690b, Looper.getMainLooper());
        }
    }

    public /* synthetic */ a(Object obj, int i3) {
        this.f4689a = i3;
        this.f4690b = obj;
    }
}
