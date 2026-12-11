package D4;

import C4.G;
import android.bluetooth.BluetoothDevice;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C0;
import androidx.fragment.app.C0911e;
import androidx.fragment.app.C0931o;
import androidx.fragment.app.H;
import androidx.fragment.app.J0;
import androidx.fragment.app.M;
import androidx.fragment.app.x0;
import com.facebook.react.HeadlessJsTaskService;
import com.facebook.react.ReactInstanceEventListener;
import com.facebook.react.ReactInstanceManager;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.devsupport.PausedInDebuggerOverlayDialogManager;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.jstasks.HeadlessJsTaskConfig;
import com.facebook.react.jstasks.HeadlessJsTaskContext;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.g0;
import com.google.common.collect.C1196c1;
import com.google.common.collect.ImmutableList;
import com.google.common.reflect.x;
import com.jieli.bmp_convert.BmpConvert;
import com.jieli.bmp_convert.OnConvertListener;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.jieli.jl_filebrowse.bean.PathData;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.DataInfo;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.tool.datahandles.DataHandlerModify;
import com.jieli.jl_rcsp.tool.datahandles.DataHandlerOld;
import com.realsil.sdk.bbpro.core.peripheral.BluetoothSppPeripheral;
import com.realsil.sdk.bbpro.core.spp.SppTransportConnParams;
import com.ugreen.common.map.CoordType;
import com.ugreen.iot.ui.fragment.home.DevicesFragment;
import com.ugreen.iot.ui.map.MapLocationActivity;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import java.util.Collection;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.reflect.jvm.internal.impl.load.java.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f912b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f913d;

    public /* synthetic */ t(int i3, Object obj, Object obj2, Object obj3) {
        this.f911a = i3;
        this.f913d = obj;
        this.f912b = obj2;
        this.c = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objM708constructorimpl;
        CoordType coordTypeValueOf;
        int i3 = 1;
        switch (this.f911a) {
            case 0:
                b0 b0Var = ((u) this.f913d).f915b;
                int i10 = G.f575a;
                M3.b bVar = b0Var.f20738a.k;
                bVar.F(bVar.E(), 1022, new E.b(25));
                return;
            case 1:
                b0 b0Var2 = ((u) this.f913d).f915b;
                int i11 = G.f575a;
                M3.b bVar2 = b0Var2.f20738a.k;
                bVar2.F(bVar2.E(), 1010, new E.b(13));
                return;
            case 2:
                V8.b bVar3 = (V8.b) this.f913d;
                try {
                    bVar3.c((Function1) this.f912b, (Function1) this.c);
                    return;
                } catch (Throwable th) {
                    V8.b.f("connectInternal crashed: " + th.getMessage());
                    bVar3.e(3);
                    return;
                }
            case 3:
                ViewGroup container = (ViewGroup) this.f913d;
                View view = (View) this.f912b;
                C0911e this$0 = (C0911e) this.c;
                kotlin.jvm.internal.h.g(container, "$container");
                kotlin.jvm.internal.h.g(this$0, "this$0");
                container.endViewTransition(view);
                this$0.c.f13001a.c(this$0);
                return;
            case 4:
                J0 j2 = (J0) this.f913d;
                J0 j3 = (J0) this.f912b;
                C0931o c0931o = (C0931o) this.c;
                H inFragment = j2.c;
                H outFragment = j3.c;
                boolean z10 = c0931o.f13068o;
                C0 c10 = x0.f13132a;
                kotlin.jvm.internal.h.g(inFragment, "inFragment");
                kotlin.jvm.internal.h.g(outFragment, "outFragment");
                if (z10) {
                    outFragment.getEnterTransitionCallback();
                    return;
                } else {
                    inFragment.getEnterTransitionCallback();
                    return;
                }
            case 5:
                com.facebook.imagepipeline.cache.d dVar = (com.facebook.imagepipeline.cache.d) this.f913d;
                p192p2.a key = (p192p2.a) this.f912b;
                Z2.g gVar = (Z2.g) this.c;
                com.facebook.imagepipeline.cache.n nVar = dVar.f20041g;
                kotlin.jvm.internal.h.g(key, "$key");
                try {
                    dVar.e(key, gVar);
                    kotlin.jvm.internal.h.d(gVar);
                    nVar.e(key, gVar);
                    gVar.close();
                    return;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        kotlin.jvm.internal.h.d(gVar);
                        nVar.e(key, gVar);
                        gVar.close();
                        throw th3;
                    }
                }
            case 6:
                HeadlessJsTaskService.invokeStartTask$lambda$0((HeadlessJsTaskContext) this.f913d, (HeadlessJsTaskConfig) this.f912b, (HeadlessJsTaskService) this.c);
                return;
            case 7:
                ((ReactInstanceManager) this.f913d).lambda$setupReactContext$3((ReactInstanceEventListener[]) this.f912b, (ReactApplicationContext) this.c);
                return;
            case 8:
                PausedInDebuggerOverlayDialogManager.showPausedInDebuggerOverlay$lambda$3((PausedInDebuggerOverlayDialogManager) this.f913d, (String) this.f912b, (DevSupportManager.PausedInDebuggerOverlayCommandListener) this.c);
                return;
            case 9:
                com.google.android.exoplayer2.H h10 = (com.google.android.exoplayer2.H) this.f913d;
                C1196c1 c1196c1 = (C1196c1) this.f912b;
                p146l4.q qVar = (p146l4.q) this.c;
                M3.b bVar4 = h10.c;
                ImmutableList immutableListB = c1196c1.b();
                He.d dVar2 = bVar4.c;
                Ac.c cVar = bVar4.f3350f;
                cVar.getClass();
                dVar2.getClass();
                dVar2.f2553b = ImmutableList.copyOf((Collection) immutableListB);
                if (!immutableListB.isEmpty()) {
                    dVar2.f2555e = (p146l4.q) immutableListB.get(0);
                    qVar.getClass();
                    dVar2.f2556f = qVar;
                }
                if (((p146l4.q) dVar2.f2554d) == null) {
                    dVar2.f2554d = He.d.q(cVar, (ImmutableList) dVar2.f2553b, (p146l4.q) dVar2.f2555e, (g0) dVar2.f2552a);
                }
                dVar2.v(cVar.h1());
                return;
            case 10:
                ((BmpConvert) this.f913d).a((OnConvertListener) this.f912b, (String) this.c);
                return;
            case 11:
                ((FileBrowseManager) this.f913d).a((PathData) this.f912b, (SDCardBean) this.c);
                return;
            case 12:
                DataHandlerModify.a((RcspCommandCallback) this.f913d, (DataInfo) this.f912b, (CommandBase) this.c);
                return;
            case 13:
                ((DataHandlerModify) this.f913d).b((DataInfo) this.f912b, (BaseError) this.c);
                return;
            case 14:
                ((DataHandlerOld) this.f913d).b((DataInfo) this.f912b, (BaseError) this.c);
                return;
            case 15:
                ((BluetoothSppPeripheral) this.f913d).a((BluetoothDevice) this.f912b, (SppTransportConnParams) this.c);
                return;
            case 16:
                ReentrantLock reentrantLock = (ReentrantLock) this.f913d;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.f912b;
                Condition condition = (Condition) this.c;
                reentrantLock.lock();
                try {
                    if (!ref$BooleanRef.element) {
                        ref$BooleanRef.element = true;
                        condition.signal();
                        break;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 17:
                Ref$BooleanRef ref$BooleanRef2 = (Ref$BooleanRef) this.f913d;
                S8.a aVar = (S8.a) this.f912b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    aVar.invoke();
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
                    break;
                } catch (Throwable th4) {
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th4));
                }
                Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                if (thM711exceptionOrNullimpl != null) {
                    boolean z11 = com.ugreen.common.l.f27667a;
                    AbstractC1141j.z("FitCloudSDK init failed: ", thM711exceptionOrNullimpl.getMessage(), "FitCloudInitializer");
                }
                ref$BooleanRef2.element = Result.m715isSuccessimpl(objM708constructorimpl);
                countDownLatch.countDown();
                return;
            case 18:
                DevicesFragment devicesFragment = (DevicesFragment) this.f913d;
                String deviceName = (String) this.f912b;
                String mac = (String) this.c;
                try {
                    M mA = com.ugreen.iot.base.d.c.a();
                    if (mA == null) {
                        devicesFragment.J("Location callback aborted: no foreground activity");
                        return;
                    }
                    Lazy lazy = com.ugreen.iot.ui.map.d.f28811a;
                    kotlin.jvm.internal.h.g(deviceName, "deviceName");
                    kotlin.jvm.internal.h.g(mac, "mac");
                    com.ugreen.iot.ui.map.a aVarC = com.ugreen.iot.ui.map.d.c(deviceName, mac);
                    if (aVarC == null) {
                        int i12 = MapLocationActivity.f28792s;
                        com.th3rdwave.safeareacontext.g.U(mA, null, null, null, deviceName, mac);
                        return;
                    }
                    try {
                        coordTypeValueOf = CoordType.valueOf(aVarC.f28801e);
                        break;
                    } catch (Exception unused) {
                        coordTypeValueOf = CoordType.BD09;
                    }
                    CoordType coordType = coordTypeValueOf;
                    int i13 = MapLocationActivity.f28792s;
                    com.th3rdwave.safeareacontext.g.U(mA, Double.valueOf(aVarC.c), Double.valueOf(aVarC.f28800d), coordType, deviceName, mac);
                    return;
                } catch (Exception e10) {
                    devicesFragment.J("getLocationInfo exception: " + e10.getMessage());
                    return;
                }
            case 19:
                com.ugreen.unisdk.h6magic.jl.operate.c cVar2 = (com.ugreen.unisdk.h6magic.jl.operate.c) this.f913d;
                String str = (String) this.f912b;
                x xVar = (x) this.c;
                cVar2.getClass();
                com.ugreen.unisdk.h6magic.jl.operate.c.x("convertBGPW() onSuccess " + str);
                xVar.n(true);
                return;
            case 20:
                p137k8.a aVar2 = (p137k8.a) this.f913d;
                z zVar = (z) this.f912b;
                Nb.x subscribeScheduler = (Nb.x) this.c;
                kotlin.jvm.internal.h.g(subscribeScheduler, "$subscribeScheduler");
                j8.a aVar3 = aVar2.f33773a;
                aVar3.getClass();
                new C1869c(new com.jieli.jl_rcsp.watch.fatfs.a(2, aVar3, zVar), 1).t(subscribeScheduler).subscribe(new p098h6.f(aVar2, i3));
                return;
            case 21:
                Q3.f fVar = (Q3.f) this.f913d;
                ((p146l4.u) this.f912b).v(fVar.f4200a, fVar.f4201b, (p146l4.m) this.c);
                return;
            default:
                S1.b bVar5 = (S1.b) this.f913d;
                p078fc.b bVar6 = (p078fc.b) this.f912b;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.c;
                try {
                    p268w0.p pVarG = p058e3.a.g(bVar5.f4632a);
                    if (pVarG == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    p268w0.o oVar = (p268w0.o) ((p268w0.h) pVarG.f3203b);
                    synchronized (oVar.f38025d) {
                        oVar.f38027f = threadPoolExecutor;
                        break;
                    }
                    ((p268w0.h) pVarG.f3203b).a(new p268w0.k(bVar6, threadPoolExecutor));
                    return;
                } catch (Throwable th5) {
                    bVar6.O(th5);
                    threadPoolExecutor.shutdown();
                    return;
                }
        }
    }
}
