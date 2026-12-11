package com.google.android.exoplayer2;

import C4.C0171f;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MenuItem;
import android.view.Window;
import androidx.appcompat.widget.H0;
import androidx.core.view.RunnableC0892p0;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.jieli.lib.gif.GifError;
import com.swmansion.rnscreens.C1395n;
import com.topstep.fitcloud.sdk.exception.FcDfuException;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature;
import com.topstep.fitcloud.sdk.v2.ota.FcACKTypeInfo;
import com.topstep.wearkit.base.connector.ConnectorState;
import com.yalantis.ucrop.view.CropImageView;
import io.mimi.sdk.core.api.group.GroupApiClient;
import io.mimi.sdk.core.api.personalization.PersonalizationApiClient;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeoutException;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p045d6.C1745a;
import p167n.C2151c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class P implements com.ugreen.care.domain.repo.i, p257ua.a, bleshadow.dagger.internal.b, Ob.i, Nb.s, p167n.u, Nb.q, Vc.b, kotlin.reflect.jvm.internal.impl.serialization.deserialization.h, H0, Ob.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f20693b;

    public P(androidx.compose.runtime.changelist.D d10, byte[][] bArr) {
        this.f20692a = 24;
        if (d10 == null) {
            throw new NullPointerException("params == null");
        }
        for (byte[] bArr2 : bArr) {
            if (bArr2 == null) {
                throw new NullPointerException("publicKey byte array == null");
            }
        }
        if (bArr.length != d10.c) {
            throw new IllegalArgumentException("wrong publicKey size");
        }
        for (byte[] bArr3 : bArr) {
            if (bArr3.length != d10.f10688a) {
                throw new IllegalArgumentException("wrong publicKey format");
            }
        }
        this.f20693b = com.bumptech.glide.d.o(bArr);
    }

    @Override // Vc.b
    public Iterable a(Object obj) {
        kotlin.reflect.jvm.internal.impl.builtins.jvm.p pVar = (kotlin.reflect.jvm.internal.impl.builtins.jvm.p) this.f20693b;
        Collection collectionR = ((InterfaceC1964e) obj).x().r();
        kotlin.jvm.internal.h.f(collectionR, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionR.iterator();
        while (it.hasNext()) {
            InterfaceC1966g interfaceC1966gA = ((AbstractC2037w) it.next()).s().a();
            InterfaceC1964e interfaceC1964eF = null;
            InterfaceC1966g interfaceC1966gA2 = interfaceC1966gA != null ? interfaceC1966gA.a() : null;
            InterfaceC1964e interfaceC1964e = interfaceC1966gA2 instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gA2 : null;
            if (interfaceC1964e != null && (interfaceC1964eF = pVar.f(interfaceC1964e)) == null) {
                interfaceC1964eF = interfaceC1964e;
            }
            if (interfaceC1964eF != null) {
                arrayList.add(interfaceC1964eF);
            }
        }
        return arrayList;
    }

    @Override // Ob.g
    public void accept(Object obj) {
        switch (this.f20692a) {
            case 25:
                kotlin.jvm.internal.h.g((io.reactivex.rxjava3.disposables.b) obj, "it");
                ((p210q8.i) this.f20693b).c.f14163f.f(new L8.f(false, 1));
                break;
            case 26:
            default:
                Throwable it = (Throwable) obj;
                kotlin.jvm.internal.h.g(it, "it");
                Ne.b bVar = Ne.d.f3853a;
                bVar.o("SpeechAigcFeature");
                bVar.n(it, "dfu progress error", new Object[0]);
                if (it instanceof FcDfuException) {
                    int i3 = ((FcDfuException) it).getCom.aliyun.alink.linksdk.tools.ut.AUserTrack.UTKEY_ERROR_CODE java.lang.String();
                    FcACKTypeInfo.Companion.getClass();
                    F8.a.a(i3);
                } else {
                    F8.a aVar = FcACKTypeInfo.Companion;
                }
                SpeechAigcFeature.access$getAiCallback$p((SpeechAigcFeature) this.f20693b);
                break;
            case 27:
                Throwable error = (Throwable) obj;
                p235s8.g gVar = (p235s8.g) this.f20693b;
                kotlin.jvm.internal.h.g(error, "error");
                Ne.b bVar2 = Ne.d.f3853a;
                bVar2.o("Fc#OpusFeature");
                bVar2.m(error);
                if (!(error instanceof TimeoutException)) {
                    gVar.f37659d.onNext(new p235s8.h(-1));
                } else {
                    bVar2.o("Fc#OpusFeature");
                    bVar2.l("KEY_REPLY_END", new Object[0]);
                    UUID uuid = p235s8.g.f37654f;
                    gVar.a((byte) 2);
                    gVar.f37659d.onNext(new p235s8.h(2));
                }
                break;
            case 28:
                ConnectorState it2 = (ConnectorState) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                if (it2 == ConnectorState.CONNECTED) {
                    ((p235s8.q) this.f20693b).getClass();
                }
                break;
        }
    }

    @Override // p167n.u
    public void b(p167n.j jVar, boolean z10) {
        p107i.x xVar;
        p107i.y yVar = (p107i.y) this.f20693b;
        p167n.j jVarK = jVar.k();
        int i3 = 0;
        boolean z11 = jVarK != jVar;
        if (z11) {
            jVar = jVarK;
        }
        p107i.x[] xVarArr = yVar.f31013L;
        int length = xVarArr != null ? xVarArr.length : 0;
        while (true) {
            if (i3 < length) {
                xVar = xVarArr[i3];
                if (xVar != null && xVar.f30992h == jVar) {
                    break;
                } else {
                    i3++;
                }
            } else {
                xVar = null;
                break;
            }
        }
        if (xVar != null) {
            if (!z11) {
                yVar.z(xVar, z10);
            } else {
                yVar.x(xVar.f30986a, xVar, jVarK);
                yVar.z(xVar, true);
            }
        }
    }

    public void c(int i3, boolean z10) {
        C0171f c0171f = (C0171f) this.f20693b;
        if (z10) {
            c0171f.c(i3);
        } else {
            c0171f.getClass();
        }
    }

    public void d(float f10, boolean z10, boolean z11) {
        int i3;
        C1395n c1395n = (C1395n) this.f20693b;
        float fO = p000a.a.o(f10, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        if (fO == CropImageView.DEFAULT_ASPECT_RATIO) {
            i3 = 1;
        } else {
            i3 = fO == 1.0f ? 2 : 3;
        }
        short s10 = (short) i3;
        EventDispatcher reactEventDispatcher = c1395n.getReactEventDispatcher();
        if (reactEventDispatcher != null) {
            reactEventDispatcher.dispatchEvent(new com.swmansion.rnscreens.events.d(UIManagerHelper.getSurfaceId(c1395n), c1395n.getId(), fO, z10, z11, s10));
        }
    }

    public void e(String requestId, Throwable error) {
        kotlin.jvm.internal.h.g(requestId, "requestId");
        kotlin.jvm.internal.h.g(error, "error");
        com.ugreen.rnmodule.ear.controller.z zVar = (com.ugreen.rnmodule.ear.controller.z) this.f20693b;
        String str = "onDownloadFailed: " + requestId + ", error=" + error.getMessage();
        zVar.getClass();
        com.ugreen.rnmodule.ear.controller.z.f(str);
        zVar.c.remove(requestId);
        zVar.f29587d.remove(requestId);
        zVar.f29588e.remove(requestId);
        com.ugreen.rnmodule.ear.controller.z.b((com.ugreen.rnmodule.ear.controller.z) this.f20693b, requestId, 0L, 0L, p281x9.k.f38442d, "onDownloadFailed");
    }

    public com.ugreen.unisdk.h6magic.utlis.g f() {
        p095h3.c cVar = (p095h3.c) this.f20693b;
        io.mimi.sdk.core.internal.graph.b bVar = (io.mimi.sdk.core.internal.graph.b) cVar.f30783b;
        io.mimi.sdk.core.internal.processing.datasource.usecase.b bVar2 = new io.mimi.sdk.core.internal.processing.datasource.usecase.b(new com.ugreen.unisdk.h6magic.custom.ota.e((PersonalizationApiClient) bVar.f31391e.getValue()));
        io.mimi.sdk.core.internal.graph.k kVar = (io.mimi.sdk.core.internal.graph.k) cVar.c;
        io.mimi.sdk.core.internal.group.b groupRepository = kVar.a();
        kotlin.jvm.internal.h.g(groupRepository, "groupRepository");
        return new com.ugreen.unisdk.h6magic.utlis.g(bVar2, new io.mimi.sdk.core.internal.processing.datasource.usecase.a(new p031c5.e(), new io.mimi.sdk.core.internal.usecase.u((GroupApiClient) bVar.f31392f.getValue(), new p103hb.b()), new com.ugreen.unisdk.h6magic.custom.ota.e((PersonalizationApiClient) bVar.f31391e.getValue())), new p095h3.c((PersonalizationApiClient) bVar.f31391e.getValue(), kVar.f31426e));
    }

    public void g(int i3) {
        ((WebSettingsBoundaryInterface) this.f20693b).setForceDark(i3);
    }

    @Override // p123j1.a
    public Object get() {
        switch (this.f20692a) {
            case 6:
                BluetoothGatt bluetoothGatt = (BluetoothGatt) ((C1745a) ((p123j1.a) this.f20693b).get()).f30039a.get();
                p289y3.a.n(bluetoothGatt);
                return bluetoothGatt;
            case 7:
                Integer num = 3;
                return new p045d6.o((p045d6.x) ((Z5.h) this.f20693b).get(), num.intValue());
            default:
                ((Z5.d) this.f20693b).get();
                return new p113i6.b();
        }
    }

    public void h() {
        ((WebSettingsBoundaryInterface) this.f20693b).setForceDarkBehavior(2);
    }

    public void i(boolean z10) {
        ((WebSettingsBoundaryInterface) this.f20693b).setPaymentRequestEnabled(z10);
    }

    public void j(int i3) {
        ((com.swmansion.rnscreens.Y) this.f20693b).i(i3);
    }

    @Override // androidx.appcompat.widget.H0
    public void k(p167n.j jVar, MenuItem menuItem) {
        ((p167n.d) this.f20693b).f35998f.removeCallbacksAndMessages(jVar);
    }

    @Override // Nb.s
    public Nb.r l(Nb.o oVar) {
        p045d6.h hVar = new p045d6.h(6);
        int i3 = Nb.g.f3826a;
        io.reactivex.rxjava3.internal.functions.c.a(i3, "bufferSize");
        return new io.reactivex.rxjava3.internal.operators.observable.h0(oVar, hVar, i3, 2).g(new F8.m(this, 11), Integer.MAX_VALUE);
    }

    @Override // androidx.appcompat.widget.H0
    public void n(p167n.j jVar, p167n.l lVar) {
        p167n.d dVar = (p167n.d) this.f20693b;
        Handler handler = dVar.f35998f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = dVar.f36000h;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (jVar == ((C2151c) arrayList.get(i3)).f35994b) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 == -1) {
            return;
        }
        int i10 = i3 + 1;
        handler.postAtTime(new RunnableC0892p0(this, i10 < arrayList.size() ? (C2151c) arrayList.get(i10) : null, lVar, jVar, 5, false), jVar, SystemClock.uptimeMillis() + 200);
    }

    @Override // Nb.q
    public void o(Nb.p pVar) {
        p095h3.c cVar = (p095h3.c) this.f20693b;
        boolean zA = ((p113i6.l) cVar.c).a();
        Q8.k kVar = new Q8.k(this, pVar, 1);
        pVar.onNext(Boolean.valueOf(zA));
        ((Context) cVar.f30783b).registerReceiver(kVar, new IntentFilter("android.location.MODE_CHANGED"));
        pVar.setCancellable(new Z5.k(3, this, kVar));
    }

    @Override // p257ua.a
    public void onError(int i3) {
        Handler handler = com.ugreen.unisdk.h6magic.jl.operate.g.f29931a;
        com.ugreen.unisdk.h6magic.jl.operate.g.c("postWallpaper onError: " + i3);
        ((p257ua.a) this.f20693b).onError(i3);
    }

    @Override // p257ua.a
    public void onProgress(float f10) {
        ((p257ua.a) this.f20693b).onProgress(f10);
        Handler handler = com.ugreen.unisdk.h6magic.jl.operate.g.f29931a;
        com.ugreen.unisdk.h6magic.jl.operate.g.c("postWallpaper onProgress: " + f10);
    }

    @Override // p257ua.a
    public void onStart(String str) {
        com.ugreen.unisdk.h6magic.jl.operate.g.c("postWallpaper onStart");
        ((p257ua.a) this.f20693b).onStart(str);
    }

    @Override // p257ua.a
    public void onSuccess() {
        com.ugreen.unisdk.h6magic.jl.operate.g.c("postWallpaper onSuccess");
        ((p257ua.a) this.f20693b).onSuccess();
    }

    @Override // p167n.u
    public boolean p(p167n.j jVar) {
        Window.Callback callback;
        p107i.y yVar = (p107i.y) this.f20693b;
        if (jVar != jVar.k() || !yVar.f31007F || (callback = yVar.f31034l.getCallback()) == null || yVar.f31018Q) {
            return true;
        }
        callback.onMenuOpened(GifError.ERR_D_DATA_TOO_BIG, jVar);
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.h
    public kotlin.reflect.jvm.internal.impl.serialization.deserialization.g s(kotlin.reflect.jvm.internal.impl.name.b classId) {
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.g gVarS;
        kotlin.jvm.internal.h.g(classId, "classId");
        for (kotlin.reflect.jvm.internal.impl.descriptors.C c : AbstractC1976q.i((kotlin.reflect.jvm.internal.impl.descriptors.F) this.f20693b, classId.f34441a)) {
            if ((c instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c) && (gVarS = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c) c).j.s(classId)) != null) {
                return gVarS;
            }
        }
        return null;
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        return ((UUID) ((p113i6.c) obj).f31080a).equals(((BluetoothGattCharacteristic) this.f20693b).getUuid());
    }

    public /* synthetic */ P(Object obj, int i3) {
        this.f20692a = i3;
        this.f20693b = obj;
    }

    public P(ab.b personalizationRepository) {
        this.f20692a = 16;
        kotlin.jvm.internal.h.g(personalizationRepository, "personalizationRepository");
        this.f20693b = personalizationRepository;
    }

    public P(int i3) {
        this.f20692a = i3;
        switch (i3) {
            case 17:
                break;
            default:
                this.f20693b = new C0171f(0);
                break;
        }
    }
}
