package com.ugreen.fitcloudsdk;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.util.Log;
import com.realsil.sdk.bbpro.params.Mmi;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuType;
import com.topstep.wearkit.base.connector.ConnectorState;
import com.ugreen.webview.refactor.r;
import io.netty.handler.codec.http2.Http2CodecUtil;
import io.reactivex.rxjava3.internal.observers.ConsumerSingleObserver;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.x0;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p034c8.f f28218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f28219b;
    public final Lazy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.ugreen.webview.refactor.k f28220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function1 f28221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function1 f28222f;

    public j(p034c8.f fcSDK) {
        kotlin.jvm.internal.h.g(fcSDK, "fcSDK");
        this.f28218a = fcSDK;
        kotlinx.coroutines.internal.e eVarC = D.c(L.f35055b);
        this.f28219b = eVarC;
        this.c = kotlin.d.b(new p051dc.a() { // from class: com.ugreen.fitcloudsdk.FitCloudModule$dfuManager$2
            @Override // p051dc.a
            public final p210q8.i invoke() {
                p034c8.e eVarB;
                p034c8.f fVar = k.f28224b;
                if (fVar == null || (eVarB = fVar.b()) == null) {
                    return null;
                }
                return com.th3rdwave.safeareacontext.g.G(eVarB);
            }
        });
        io.reactivex.rxjava3.subjects.h hVar = fcSDK.b().f14163f.f3447o;
        h hVar2 = new h(new Function1() { // from class: com.ugreen.fitcloudsdk.FitCloudModule$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((L8.e) obj);
                return m.f33901a;
            }

            public final void invoke(L8.e eVar) {
                Log.d("FitCloudModule", "observerConnectorError " + eVar.f3216a.getMessage() + " retryNumber:" + eVar.f3217b + ' ' + eVar.c);
            }
        }, 4);
        h hVar3 = new h(new Function1() { // from class: com.ugreen.fitcloudsdk.FitCloudModule$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return m.f33901a;
            }

            public final void invoke(Throwable th) {
                Log.d("FitCloudModule", "observerConnectorError error " + th.getMessage());
            }
        }, 5);
        io.reactivex.rxjava3.internal.functions.a aVar = io.reactivex.rxjava3.internal.functions.c.c;
        hVar.n(hVar2, hVar3, aVar);
        fcSDK.b().f14163f.f3446n.n(new h(new Function1() { // from class: com.ugreen.fitcloudsdk.FitCloudModule$observerConnectorState$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ConnectorState) obj);
                return m.f33901a;
            }

            public final void invoke(ConnectorState connectorState) {
                int i3 = connectorState == null ? -1 : e.f28210a[connectorState.ordinal()];
                if (i3 == 1) {
                    this.this$0.getClass();
                    com.ugreen.webview.refactor.k kVar = this.this$0.f28220d;
                    if (kVar != null) {
                        kVar.invoke(2);
                        return;
                    }
                    return;
                }
                if (i3 == 2 || i3 == 3) {
                    com.ugreen.webview.refactor.k kVar2 = this.this$0.f28220d;
                    if (kVar2 != null) {
                        kVar2.invoke(1);
                        return;
                    }
                    return;
                }
                if (i3 != 4) {
                    Log.d("FitCloudModule", "observerConnectorState=" + connectorState);
                } else {
                    com.ugreen.webview.refactor.k kVar3 = this.this$0.f28220d;
                    if (kVar3 != null) {
                        kVar3.invoke(0);
                    }
                }
            }
        }, 8), new h(new Function1() { // from class: com.ugreen.fitcloudsdk.FitCloudModule$observerConnectorState$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return m.f33901a;
            }

            public final void invoke(Throwable th) {
                Log.d("FitCloudModule", "observerConnectorState error " + th.getMessage());
            }
        }, 9), aVar);
        D.A(eVarC, null, null, new FitCloudModule$observerStateProgress$1(this, null), 3);
        D.A(eVarC, kotlinx.coroutines.internal.m.f35302a, null, new FitCloudModule$observerMessage$1(this, null), 2);
    }

    public final void a(final com.ugreen.webview.refactor.k kVar) {
        this.f28218a.b().k.f37680a.f14166i.e().e(new ConsumerSingleObserver(new h(new Function1() { // from class: com.ugreen.fitcloudsdk.FitCloudModule$getBattery$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((B8.c) obj);
                return m.f33901a;
            }

            public final void invoke(B8.c cVar) {
                kVar.invoke(Integer.valueOf(cVar.c));
            }
        }, 2), new h(new Function1() { // from class: com.ugreen.fitcloudsdk.FitCloudModule$getBattery$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return m.f33901a;
            }

            public final void invoke(Throwable th) {
                Log.d("FitCloudModule", "获取电量错误：" + th);
            }
        }, 3)));
    }

    public final void b(final com.ugreen.webview.refactor.k kVar) {
        R5.a.a(this.f28218a.b().k.f37680a, new p149l8.a((byte) 2, (byte) -17, null), new p149l8.a((byte) 2, Mmi.AU_MMI_START_ROLESWAP, null)).d(p235s8.e.f37650g).e(new ConsumerSingleObserver(new h(new Function1() { // from class: com.ugreen.fitcloudsdk.FitCloudModule$getLyricColor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<Integer>) obj);
                return m.f33901a;
            }

            public final void invoke(List<Integer> list) {
                if (list.size() >= 3) {
                    Function1 function1 = kVar;
                    j jVar = this;
                    int iIntValue = list.get(0).intValue();
                    int iIntValue2 = list.get(1).intValue();
                    int iIntValue3 = list.get(2).intValue();
                    jVar.getClass();
                    function1.invoke(String.format("#%06x", Arrays.copyOf(new Object[]{Integer.valueOf(Color.rgb(iIntValue, iIntValue2, iIntValue3) & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND)}, 1)));
                }
            }
        }, 6), new h(new Function1() { // from class: com.ugreen.fitcloudsdk.FitCloudModule$getLyricColor$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return m.f33901a;
            }

            public final void invoke(Throwable th) {
                Log.d("FitCloudModule", "获取歌词颜色错误：" + th);
            }
        }, 7)));
    }

    public final void c(com.ugreen.webview.refactor.g gVar, r rVar) {
        D.A(this.f28219b, null, null, new FitCloudModule$getPageTurningPresetInfo$1(this, gVar, rVar, null), 3);
    }

    public final void d(com.ugreen.webview.refactor.k kVar, r rVar) {
        D.A(this.f28219b, null, null, new FitCloudModule$getWallpaperId$1(this, kVar, rVar, null), 3);
    }

    public final void e(String str, com.ugreen.webview.refactor.k kVar, com.ugreen.webview.refactor.k kVar2) {
        D.A(this.f28219b, null, null, new FitCloudModule$setLyricColor$1(str, this, kVar, kVar2, null), 3);
    }

    public final void f(int i3, com.ugreen.webview.refactor.k kVar, com.ugreen.webview.refactor.k kVar2) {
        D.A(this.f28219b, null, null, new FitCloudModule$setPageTurningPresetIndex$1(this, i3, kVar2, kVar, null), 3);
    }

    public final void g(final Context context, int i3, String base64, final r rVar) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(base64, "base64");
        kotlinx.coroutines.internal.e eVar = c.f28206a;
        Function1 function1 = new Function1() { // from class: com.ugreen.fitcloudsdk.FitCloudModule$setWallpaper$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((byte[]) obj);
                return m.f33901a;
            }

            public final void invoke(byte[] it) {
                kotlin.jvm.internal.h.g(it, "it");
                kotlinx.coroutines.internal.e eVar2 = c.f28206a;
                c.a((p210q8.i) this.this$0.c.getValue(), context, it);
                rVar.invoke(1);
            }
        };
        D.A(c.f28206a, L.f35055b, null, new FcPlateManager$asyncGeneratePlateBin$1(base64, context, i3, new Function1() { // from class: com.ugreen.fitcloudsdk.FitCloudModule$setWallpaper$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return m.f33901a;
            }

            public final void invoke(int i10) {
                B.i(i10, "生成表盘错误：", "FitCloudModule");
                rVar.invoke(0);
            }
        }, function1, null), 2);
    }

    public final void h(final Context context, String binPath, final r rVar) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(binPath, "binPath");
        kotlinx.coroutines.internal.e eVar = c.f28206a;
        Function1 function1 = new Function1() { // from class: com.ugreen.fitcloudsdk.FitCloudModule$setWallpaperBinPath$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((byte[]) obj);
                return m.f33901a;
            }

            public final void invoke(byte[] it) {
                kotlin.jvm.internal.h.g(it, "it");
                kotlinx.coroutines.internal.e eVar2 = c.f28206a;
                c.a((p210q8.i) this.this$0.c.getValue(), context, it);
                rVar.invoke(1);
            }
        };
        D.A(c.f28206a, L.f35055b, null, new FcPlateManager$getFileAsByteArray$1(binPath, new Function1() { // from class: com.ugreen.fitcloudsdk.FitCloudModule$setWallpaperBinPath$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Exception) obj);
                return m.f33901a;
            }

            public final void invoke(Exception e10) {
                kotlin.jvm.internal.h.g(e10, "e");
                rVar.invoke(0);
            }
        }, function1, null), 2);
    }

    public final void i(String filePath) {
        kotlin.jvm.internal.h.g(filePath, "filePath");
        File file = new File(filePath);
        if (!file.exists()) {
            Log.i("FitCloudModule", "startOtaUpdate: 文件不存在");
            return;
        }
        kotlinx.coroutines.internal.e eVar = b.f28204a;
        p210q8.i iVar = (p210q8.i) this.c.getValue();
        FcDfuManager$DfuType dfuType = FcDfuManager$DfuType.FIRMWARE;
        Uri uriFromFile = Uri.fromFile(file);
        kotlin.jvm.internal.h.f(uriFromFile, "fromFile(file)");
        kotlin.jvm.internal.h.g(dfuType, "dfuType");
        x0 x0Var = b.c;
        if (x0Var != null) {
            x0Var.a(null);
        }
        b.c = D.A(b.f28204a, kotlinx.coroutines.internal.m.f35302a, null, new FcOTAManager$startDfu$1(iVar, dfuType, uriFromFile, (byte) 0, null), 2);
    }
}
