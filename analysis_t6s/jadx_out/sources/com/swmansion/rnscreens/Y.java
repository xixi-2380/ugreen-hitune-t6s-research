package com.swmansion.rnscreens;

import android.app.Application;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import android.widget.EditText;
import androidx.appcompat.widget.Y0;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.hermes.intl.Constants;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.lib.gif.GifError;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import com.startburst.sdk.api.ISplitRequestCallback;
import com.startburst.sdk.req.AsrSse;
import com.topstep.fitcloud.sdk.exception.FcDfuException;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuState;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature;
import com.topstep.fitcloud.sdk.v2.ota.FcACKTypeInfo;
import com.ugreen.data.DeviceBean;
import com.ugreen.iot.R;
import com.ugreen.iot.device.FirstDeviceAddCoordinator;
import com.ugreen.iot.ui.dev.C1570i;
import com.ugreen.iot.ui.dev.ManualScanDeviceActivity;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.C1950a0;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererModifier;
import kotlin.reflect.jvm.internal.impl.renderer.PropertyAccessorRenderingPolicy;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import org.json.JSONObject;
import p201pc.C2176i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class Y implements Y0, ISplitRequestCallback, com.ugreen.iot.base.g, p257ua.a, p212qa.d, bleshadow.dagger.internal.b, p167n.u, Ob.i, Ob.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f26121b;

    public /* synthetic */ Y(int i3, boolean z10) {
        this.f26120a = i3;
    }

    public void a(org.bouncycastle.util.c cVar) {
        try {
            ((ByteArrayOutputStream) this.f26121b).write(cVar.getEncoded());
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    @Override // Ob.g
    public void accept(Object obj) throws InterruptedException {
        int i3;
        int i10;
        int i11;
        int i12 = 0;
        switch (this.f26120a) {
            case 21:
                byte[] it = (byte[]) obj;
                kotlin.jvm.internal.h.g(it, "it");
                p161m8.d dVar = (p161m8.d) this.f26121b;
                dVar.getClass();
                dVar.f35909n.add(it);
                break;
            case 24:
                byte[] data = (byte[]) obj;
                p235s8.g gVar = (p235s8.g) this.f26121b;
                kotlin.jvm.internal.h.g(data, "data");
                Ne.b bVar = Ne.d.f3853a;
                StringBuilder sbM = androidx.media3.common.d.m(bVar, "Fc#OpusFeature", "isSend: false, data: ");
                sbM.append(Q8.l.c(data));
                bVar.b(sbM.toString(), new Object[0]);
                UUID uuid = p235s8.g.f37654f;
                gVar.getClass();
                if (data.length >= 5) {
                    while (i12 < data.length - 5 && data[i12] == 85 && data[i12 + 1] == -86 && data[i12 + 2] == 1 && (i11 = (i10 = i12 + 5) + (i3 = ((data[i12 + 3] & 255) << 8) | (data[i12 + 4] & 255))) <= data.length) {
                        gVar.f37660e.put(kotlin.collections.p.m0(i10, i11, data));
                        i12 += i3 + 5;
                    }
                }
                break;
            default:
                Throwable error = (Throwable) obj;
                kotlin.jvm.internal.h.g(error, "error");
                Ne.b bVar2 = Ne.d.f3853a;
                bVar2.o("SpeechAigcFeature");
                bVar2.n(error, "startOta error", new Object[0]);
                if (error instanceof FcDfuException) {
                    int errorCode = ((FcDfuException) error).getCom.aliyun.alink.linksdk.tools.ut.AUserTrack.UTKEY_ERROR_CODE java.lang.String();
                    FcACKTypeInfo.Companion.getClass();
                    F8.a.a(errorCode);
                } else {
                    F8.a aVar = FcACKTypeInfo.Companion;
                }
                SpeechAigcFeature.access$getAiCallback$p((SpeechAigcFeature) this.f26121b);
                break;
        }
    }

    @Override // p167n.u
    public void b(p167n.j jVar, boolean z10) {
        ((p107i.y) this.f26121b).y(jVar);
    }

    public void c(byte[] bArr) {
        try {
            ((ByteArrayOutputStream) this.f26121b).write(bArr);
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public int d() {
        return ((AudioManager) this.f26121b).getStreamVolume(3);
    }

    public int e() {
        return ((AudioManager) this.f26121b).getStreamMaxVolume(3);
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, kotlin.Lazy] */
    public void f(String errorMsg) {
        kotlin.jvm.internal.h.g(errorMsg, "errorMsg");
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("gomore");
        bVar.l("onError errorMsg=".concat(errorMsg), new Object[0]);
        new io.reactivex.rxjava3.internal.operators.completable.a(((p235s8.r) ((p034c8.e) ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i) this.f26121b).f34681a).f14169n.getValue()).a(2, ""), io.reactivex.rxjava3.internal.functions.c.f32735f, 3).f();
    }

    public void g(String str, boolean z10) {
        com.ugreen.rnmodule.ear.controller.m mVar = (com.ugreen.rnmodule.ear.controller.m) this.f26121b;
        mVar.getClass();
        com.ugreen.rnmodule.ear.controller.m.m("salver notify result: " + z10);
        mVar.f(str);
        mVar.n(str, z10 ? "0" : "7", z10);
    }

    @Override // p123j1.a
    public Object get() {
        switch (this.f26120a) {
            case 6:
                return new p045d6.l((com.ugreen.unisdk.h6magic.utlis.g) ((p183o6.a) this.f26121b).get(), 0);
            default:
                g6.j jVar = (g6.j) ((Z5.g) this.f26121b).get();
                io.reactivex.rxjava3.internal.schedulers.d dVar = io.reactivex.rxjava3.schedulers.e.f33111b;
                p289y3.a.n(dVar);
                return new g6.k(jVar, dVar);
        }
    }

    /* JADX WARN: Type inference failed for: r10v12, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r10v20, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r10v28, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object, kotlin.Lazy] */
    public void h(String str) {
        p206q2.a aVar = io.reactivex.rxjava3.internal.functions.c.f32735f;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i) this.f26121b;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i3 = jSONObject.getInt("status");
            String strOptString = jSONObject.optString("key");
            if (i3 != 0) {
                Ne.b bVar = Ne.d.f3853a;
                bVar.o("gomore");
                bVar.l("queryGomoreKey fail status=" + i3, new Object[0]);
                new io.reactivex.rxjava3.internal.operators.completable.a(((p235s8.r) ((p034c8.e) iVar.f34681a).f14169n.getValue()).a(2, ""), aVar, 3).f();
                return;
            }
            if (strOptString != null && !kotlin.text.q.N0(strOptString)) {
                Ne.b bVar2 = Ne.d.f3853a;
                bVar2.o("gomore");
                bVar2.e("key=".concat(strOptString), new Object[0]);
                new io.reactivex.rxjava3.internal.operators.completable.a(((p235s8.r) ((p034c8.e) iVar.f34681a).f14169n.getValue()).a(0, strOptString).d(p235s8.d.f37644i), aVar, 3).f();
                return;
            }
            new io.reactivex.rxjava3.internal.operators.completable.a(((p235s8.r) ((p034c8.e) iVar.f34681a).f14169n.getValue()).a(2, ""), aVar, 3).f();
        } catch (Exception e10) {
            Ne.b bVar3 = Ne.d.f3853a;
            bVar3.o("gomore");
            bVar3.m(e10);
            new io.reactivex.rxjava3.internal.operators.completable.a(((p235s8.r) ((p034c8.e) iVar.f34681a).f14169n.getValue()).a(2, ""), aVar, 3).f();
        }
    }

    public void i(int i3) {
        ((AudioManager) this.f26121b).setStreamVolume(3, i3, 0);
    }

    public void j(int i3) {
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.f26121b;
        byteArrayOutputStream.write((byte) (i3 >>> 24));
        byteArrayOutputStream.write((byte) (i3 >>> 16));
        byteArrayOutputStream.write((byte) (i3 >>> 8));
        byteArrayOutputStream.write((byte) i3);
    }

    @Override // p212qa.d
    public void k(BluetoothDevice bluetoothDevice, byte[] bArr) {
        kotlin.jvm.internal.h.d(bArr);
        Byte b10 = p195p6.a.y(bArr).f37479h;
        if (b10 != null) {
            ((com.ugreen.common.dbmigr.e) this.f26121b).invoke(Integer.valueOf(b10.byteValue()));
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
    @Override // com.ugreen.iot.base.g
    public void l(Object obj) {
        DeviceBean e10 = (DeviceBean) obj;
        ManualScanDeviceActivity manualScanDeviceActivity = (ManualScanDeviceActivity) this.f26121b;
        kotlin.jvm.internal.h.g(e10, "e");
        String typeName = e10.getTypeName();
        ?? r3 = com.ugreen.common.a.f27543d;
        if (!r3.containsKey(typeName)) {
            String string = manualScanDeviceActivity.getString(R.string.tip);
            kotlin.jvm.internal.h.f(string, "getString(...)");
            String string2 = manualScanDeviceActivity.getString(R.string.toast_nouuid);
            kotlin.jvm.internal.h.f(string2, "getString(...)");
            String string3 = manualScanDeviceActivity.getString(R.string.go_upgrade);
            kotlin.jvm.internal.h.f(string3, "getString(...)");
            String string4 = manualScanDeviceActivity.getString(R.string.cancel);
            kotlin.jvm.internal.h.f(string4, "getString(...)");
            com.ugreen.iot.ui.dialog.g gVar = new com.ugreen.iot.ui.dialog.g(manualScanDeviceActivity, string, string2, string3, string4);
            gVar.f28611h = new Y5.f(5, manualScanDeviceActivity, gVar);
            gVar.show();
            return;
        }
        if (!r3.containsKey(typeName)) {
            String string5 = manualScanDeviceActivity.getString(R.string.tip);
            String string6 = manualScanDeviceActivity.getString(R.string.toast_nouuid);
            String string7 = manualScanDeviceActivity.getString(R.string.go_upgrade);
            com.ugreen.iot.ui.dialog.F f10 = new com.ugreen.iot.ui.dialog.F();
            Bundle bundle = new Bundle();
            bundle.putString("title", string5);
            bundle.putString("tip", string6);
            bundle.putString(Constants.SENSITIVITY_ACCENT, string7);
            bundle.putString("hint", null);
            f10.setArguments(bundle);
            f10.j = new com.bumptech.glide.load.resource.bitmap.y(18, manualScanDeviceActivity, f10);
            f10.show(manualScanDeviceActivity.getSupportFragmentManager(), "TipTitleDialog");
            return;
        }
        int i3 = ManualScanDeviceActivity.f28486q;
        manualScanDeviceActivity.x();
        FirstDeviceAddCoordinator.a(e10, true);
        String strJ = AbstractC1141j.i(manualScanDeviceActivity.f28352b.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q()).j(com.ugreen.common.g.f27661z, "");
        Type type = new C1570i().getType();
        kotlin.jvm.internal.h.f(type, "getType(...)");
        ArrayList arrayList = (ArrayList) new Gson().fromJson(strJ, type);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        String name = e10.getName();
        Iterator it = arrayList.iterator();
        kotlin.jvm.internal.h.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.h.f(next, "next(...)");
            DeviceBean deviceBean = (DeviceBean) next;
            if (kotlin.jvm.internal.h.b(deviceBean.getMac(), e10.getMac())) {
                name = deviceBean.getName();
                break;
            }
        }
        Intent intentN = manualScanDeviceActivity.n();
        intentN.putExtra("type", e10.getTypeName());
        intentN.putExtra("name", name);
        intentN.putExtra("address", e10.getMac());
        intentN.putExtra("classicState", e10.getState());
        intentN.putExtra("productType", e10.getType());
        manualScanDeviceActivity.startActivity(intentN);
        manualScanDeviceActivity.finish();
    }

    public Object m(p201pc.y yVar, Object obj) throws IOException {
        C2176i c2176iK;
        String str;
        switch (this.f26120a) {
            case 19:
                return null;
            default:
                StringBuilder sb2 = (StringBuilder) obj;
                kotlin.reflect.jvm.internal.impl.renderer.i iVar = (kotlin.reflect.jvm.internal.impl.renderer.i) this.f26121b;
                kotlin.reflect.jvm.internal.impl.renderer.l lVar = iVar.f34575a;
                boolean z10 = yVar.getKind() == ClassKind.ENUM_ENTRY;
                if (!iVar.q()) {
                    List listD0 = yVar.d0();
                    kotlin.jvm.internal.h.f(listD0, "getContextReceivers(...)");
                    iVar.B(listD0, sb2);
                    iVar.x(sb2, yVar, null);
                    if (!z10) {
                        C1972m visibility = yVar.getVisibility();
                        kotlin.jvm.internal.h.f(visibility, "getVisibility(...)");
                        iVar.g0(visibility, sb2);
                    }
                    if ((yVar.getKind() != ClassKind.INTERFACE || yVar.o() != Modality.ABSTRACT) && (!yVar.getKind().isSingleton() || yVar.o() != Modality.FINAL)) {
                        Modality modalityO = yVar.o();
                        kotlin.jvm.internal.h.f(modalityO, "getModality(...)");
                        iVar.K(modalityO, sb2, kotlin.reflect.jvm.internal.impl.renderer.i.u(yVar));
                    }
                    iVar.J(yVar, sb2);
                    iVar.M(sb2, iVar.p().contains(DescriptorRendererModifier.INNER) && yVar.e(), az.au);
                    iVar.M(sb2, iVar.p().contains(DescriptorRendererModifier.DATA) && yVar.Q0(), "data");
                    iVar.M(sb2, iVar.p().contains(DescriptorRendererModifier.INLINE) && yVar.isInline(), "inline");
                    iVar.M(sb2, iVar.p().contains(DescriptorRendererModifier.VALUE) && yVar.q(), TmpConstant.PROPERTY_VALUE);
                    iVar.M(sb2, iVar.p().contains(DescriptorRendererModifier.FUN) && yVar.m0(), "fun");
                    if (yVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.P) {
                        str = "typealias";
                    } else if (yVar.g0()) {
                        str = "companion object";
                    } else {
                        switch (kotlin.reflect.jvm.internal.impl.renderer.d.f34566a[yVar.getKind().ordinal()]) {
                            case 1:
                                str = "class";
                                break;
                            case 2:
                                str = "interface";
                                break;
                            case 3:
                                str = "enum class";
                                break;
                            case 4:
                                str = "object";
                                break;
                            case 5:
                                str = "annotation class";
                                break;
                            case 6:
                                str = "enum entry";
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    }
                    sb2.append(iVar.H(str));
                }
                if (Gc.e.l(yVar)) {
                    if (((Boolean) lVar.f34584G.getValue(lVar, kotlin.reflect.jvm.internal.impl.renderer.l.f34577Y[31])).booleanValue()) {
                        if (iVar.q()) {
                            sb2.append("companion object");
                        }
                        kotlin.reflect.jvm.internal.impl.renderer.i.W(sb2);
                        InterfaceC1969j interfaceC1969jG = yVar.g();
                        if (interfaceC1969jG != null) {
                            sb2.append("of ");
                            kotlin.reflect.jvm.internal.impl.name.h name = interfaceC1969jG.getName();
                            kotlin.jvm.internal.h.f(name, "getName(...)");
                            sb2.append(iVar.N(name, false));
                        }
                    }
                    if (iVar.t() || !kotlin.jvm.internal.h.b(yVar.getName(), kotlin.reflect.jvm.internal.impl.name.j.f34457b)) {
                        if (!iVar.q()) {
                            kotlin.reflect.jvm.internal.impl.renderer.i.W(sb2);
                        }
                        kotlin.reflect.jvm.internal.impl.name.h name2 = yVar.getName();
                        kotlin.jvm.internal.h.f(name2, "getName(...)");
                        sb2.append(iVar.N(name2, true));
                    }
                } else {
                    if (!iVar.q()) {
                        kotlin.reflect.jvm.internal.impl.renderer.i.W(sb2);
                    }
                    iVar.O(yVar, sb2, true);
                }
                if (!z10) {
                    List listN = yVar.n();
                    kotlin.jvm.internal.h.f(listN, "getDeclaredTypeParameters(...)");
                    iVar.c0(sb2, listN, false);
                    iVar.z(yVar, sb2);
                    if (!yVar.getKind().isSingleton() && ((Boolean) lVar.f34608i.getValue(lVar, kotlin.reflect.jvm.internal.impl.renderer.l.f34577Y[7])).booleanValue() && (c2176iK = yVar.K()) != null) {
                        sb2.append(" ");
                        iVar.x(sb2, c2176iK, null);
                        C2176i c2176i = c2176iK;
                        C1972m visibility2 = c2176i.getVisibility();
                        kotlin.jvm.internal.h.f(visibility2, "getVisibility(...)");
                        iVar.g0(visibility2, sb2);
                        sb2.append(iVar.H("constructor"));
                        List listN2 = c2176i.N();
                        kotlin.jvm.internal.h.f(listN2, "getValueParameters(...)");
                        iVar.f0(sb2, listN2, c2176iK.o0());
                    }
                    if (!((Boolean) lVar.x.getValue(lVar, kotlin.reflect.jvm.internal.impl.renderer.l.f34577Y[22])).booleanValue() && !p152lc.i.D(yVar.l())) {
                        Collection collectionR = yVar.x().r();
                        kotlin.jvm.internal.h.f(collectionR, "getSupertypes(...)");
                        if (!collectionR.isEmpty() && (collectionR.size() != 1 || !p152lc.i.w((AbstractC2037w) collectionR.iterator().next()))) {
                            kotlin.reflect.jvm.internal.impl.renderer.i.W(sb2);
                            sb2.append(": ");
                            kotlin.collections.s.H0(collectionR, sb2, ", ", null, null, new kotlin.reflect.jvm.internal.impl.renderer.f(iVar, 1), 60);
                        }
                    }
                    iVar.h0(listN, sb2);
                }
                return kotlin.m.f33901a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004f  */
    public Object n(C2176i c2176i, Object obj) {
        boolean z10;
        C2176i c2176iK;
        switch (this.f26120a) {
            case 19:
                return o(c2176i, obj);
            default:
                boolean z11 = c2176i.f37239E;
                StringBuilder sb2 = (StringBuilder) obj;
                kotlin.reflect.jvm.internal.impl.renderer.i iVar = (kotlin.reflect.jvm.internal.impl.renderer.i) this.f26121b;
                iVar.getClass();
                iVar.x(sb2, c2176i, null);
                kotlin.reflect.jvm.internal.impl.renderer.l lVar = iVar.f34575a;
                N7.a aVar = lVar.f34612o;
                kotlin.reflect.y[] yVarArr = kotlin.reflect.jvm.internal.impl.renderer.l.f34577Y;
                if (((Boolean) aVar.getValue(lVar, yVarArr[13])).booleanValue() || c2176i.k0().o() != Modality.SEALED) {
                    C1972m visibility = c2176i.getVisibility();
                    kotlin.jvm.internal.h.f(visibility, "getVisibility(...)");
                    if (iVar.g0(visibility, sb2)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                iVar.I(sb2, c2176i);
                boolean z12 = ((Boolean) lVar.f34593P.getValue(lVar, yVarArr[40])).booleanValue() || !z11 || z10;
                if (z12) {
                    sb2.append(iVar.H("constructor"));
                }
                InterfaceC1964e interfaceC1964eS1 = c2176i.g();
                kotlin.jvm.internal.h.f(interfaceC1964eS1, "getContainingDeclaration(...)");
                if (((Boolean) lVar.f34578A.getValue(lVar, yVarArr[25])).booleanValue()) {
                    if (z12) {
                        sb2.append(" ");
                    }
                    iVar.O(interfaceC1964eS1, sb2, true);
                    iVar.c0(sb2, c2176i.getTypeParameters(), false);
                }
                List listN = c2176i.N();
                kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
                iVar.f0(sb2, listN, c2176i.o0());
                if (((Boolean) lVar.f34614q.getValue(lVar, yVarArr[15])).booleanValue() && !z11 && (c2176iK = interfaceC1964eS1.K()) != null) {
                    List listN2 = c2176iK.N();
                    kotlin.jvm.internal.h.f(listN2, "getValueParameters(...)");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listN2) {
                        p201pc.P p3 = (p201pc.P) ((kotlin.reflect.jvm.internal.impl.descriptors.U) obj2);
                        if (!p3.G1() && p3.k == null) {
                            arrayList.add(obj2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        sb2.append(" : ");
                        sb2.append(iVar.H("this"));
                        sb2.append(kotlin.collections.s.I0(arrayList, ", ", "(", ")", kotlin.reflect.jvm.internal.impl.renderer.c.f34562n, 24));
                    }
                }
                if (((Boolean) lVar.f34578A.getValue(lVar, kotlin.reflect.jvm.internal.impl.renderer.l.f34577Y[25])).booleanValue()) {
                    iVar.h0(c2176i.getTypeParameters(), sb2);
                }
                return kotlin.m.f33901a;
        }
    }

    public Object o(InterfaceC1977s interfaceC1977s, Object obj) {
        switch (this.f26120a) {
            case 19:
                return new kotlin.reflect.jvm.internal.F((kotlin.reflect.jvm.internal.D) this.f26121b, interfaceC1977s);
            default:
                q(interfaceC1977s, (StringBuilder) obj);
                return kotlin.m.f33901a;
        }
    }

    @Override // p257ua.a
    public void onError(int i3) {
        switch (this.f26120a) {
            case 4:
                Handler handler = com.ugreen.unisdk.h6magic.jl.operate.g.f29931a;
                com.ugreen.unisdk.h6magic.jl.operate.g.c("postWallpaper onError: " + i3);
                ((com.ugreen.unisdk.h6magic.utlis.h) this.f26121b).onError(i3);
                break;
            default:
                p127j7.b bVar = (p127j7.b) this.f26121b;
                bVar.j = false;
                F6.b.i(String.format("onError: 0x%04X", Integer.valueOf(i3)));
                p127j7.a aVar = new p127j7.a();
                aVar.f33466a = DataUtil.SIZE_64K;
                aVar.f33467b = i3;
                Ba.b bVar2 = bVar.f33490o;
                bVar2.sendMessage(bVar2.obtainMessage(2, aVar));
                break;
        }
    }

    @Override // p257ua.a
    public void onProgress(float f10) {
        Handler handler = com.ugreen.unisdk.h6magic.jl.operate.g.f29931a;
        com.ugreen.unisdk.h6magic.jl.operate.g.c("postWallpaper onProgress: " + f10);
        ((com.ugreen.unisdk.h6magic.utlis.h) this.f26121b).onProgress(f10);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ugreen.aiaudio.vendor.joygem.f, com.ugreen.aiaudio.vendor.joygem.x] */
    @Override // com.startburst.sdk.api.ISplitRequestCallback
    public void onResult(AsrSse result) {
        ?? r3 = (com.ugreen.aiaudio.vendor.joygem.f) this.f26121b;
        kotlin.jvm.internal.h.g(result, "result");
        if (result.getCode() == -1) {
            int code = result.getCode();
            String failReason = result.getFailReason();
            r3.onError(code, failReason != null ? failReason : "");
        } else {
            boolean zIsComplete = result.isComplete();
            String llmResponse = result.getLlmResponse();
            r3.d(llmResponse != null ? llmResponse : "", zIsComplete);
        }
    }

    @Override // p257ua.a
    public void onStart(String str) {
        com.ugreen.unisdk.h6magic.jl.operate.g.c("postWallpaper onStart");
        ((com.ugreen.unisdk.h6magic.utlis.h) this.f26121b).onStart(str);
    }

    @Override // p257ua.a
    public void onSuccess() {
        com.ugreen.unisdk.h6magic.jl.operate.g.c("postWallpaper onSuccess");
        ((com.ugreen.unisdk.h6magic.utlis.h) this.f26121b).onSuccess();
    }

    @Override // p167n.u
    public boolean p(p167n.j jVar) {
        Window.Callback callback = ((p107i.y) this.f26121b).f31034l.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(GifError.ERR_D_DATA_TOO_BIG, jVar);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b3  */
    public void q(InterfaceC1977s interfaceC1977s, StringBuilder sb2) {
        String strX;
        boolean z10;
        kotlin.reflect.jvm.internal.impl.renderer.i iVar = (kotlin.reflect.jvm.internal.impl.renderer.i) this.f26121b;
        kotlin.reflect.jvm.internal.impl.renderer.l lVar = iVar.f34575a;
        kotlin.reflect.jvm.internal.impl.renderer.l lVar2 = iVar.f34575a;
        if (!iVar.q()) {
            N7.a aVar = lVar2.f34606g;
            kotlin.reflect.y[] yVarArr = kotlin.reflect.jvm.internal.impl.renderer.l.f34577Y;
            if (!((Boolean) aVar.getValue(lVar2, yVarArr[5])).booleanValue()) {
                List listD0 = interfaceC1977s.D0();
                kotlin.jvm.internal.h.f(listD0, "getContextReceiverParameters(...)");
                iVar.B(listD0, sb2);
                iVar.x(sb2, interfaceC1977s, null);
                C1972m visibility = interfaceC1977s.getVisibility();
                kotlin.jvm.internal.h.f(visibility, "getVisibility(...)");
                iVar.g0(visibility, sb2);
                iVar.L(sb2, interfaceC1977s);
                if (((Boolean) lVar2.f34597T.getValue(lVar2, yVarArr[44])).booleanValue()) {
                    iVar.J(interfaceC1977s, sb2);
                }
                iVar.R(sb2, interfaceC1977s);
                if (((Boolean) lVar2.f34597T.getValue(lVar2, yVarArr[44])).booleanValue()) {
                    boolean z11 = false;
                    if (interfaceC1977s.isOperator()) {
                        Collection collectionH = interfaceC1977s.h();
                        kotlin.jvm.internal.h.f(collectionH, "getOverriddenDescriptors(...)");
                        Collection collection = collectionH;
                        if (!collection.isEmpty()) {
                            Iterator it = collection.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((InterfaceC1977s) it.next()).isOperator()) {
                                        if (!((Boolean) lVar2.f34592O.getValue(lVar2, kotlin.reflect.jvm.internal.impl.renderer.l.f34577Y[39])).booleanValue()) {
                                            z10 = false;
                                        }
                                    }
                                }
                            }
                        }
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (interfaceC1977s.isInfix()) {
                        Collection collectionH2 = interfaceC1977s.h();
                        kotlin.jvm.internal.h.f(collectionH2, "getOverriddenDescriptors(...)");
                        Collection collection2 = collectionH2;
                        if (!collection2.isEmpty()) {
                            Iterator it2 = collection2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((InterfaceC1977s) it2.next()).isInfix()) {
                                        if (!((Boolean) lVar2.f34592O.getValue(lVar2, kotlin.reflect.jvm.internal.impl.renderer.l.f34577Y[39])).booleanValue()) {
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                z11 = true;
                                break;
                            }
                        }
                        z11 = true;
                        break;
                    }
                    iVar.M(sb2, interfaceC1977s.I(), "tailrec");
                    iVar.M(sb2, interfaceC1977s.isSuspend(), "suspend");
                    iVar.M(sb2, interfaceC1977s.isInline(), "inline");
                    iVar.M(sb2, z11, "infix");
                    iVar.M(sb2, z10, "operator");
                } else {
                    iVar.M(sb2, interfaceC1977s.isSuspend(), "suspend");
                }
                iVar.I(sb2, interfaceC1977s);
                if (iVar.t()) {
                    if (interfaceC1977s.H0()) {
                        sb2.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (interfaceC1977s.K0()) {
                        sb2.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            sb2.append(iVar.H("fun"));
            sb2.append(" ");
            List typeParameters = interfaceC1977s.getTypeParameters();
            kotlin.jvm.internal.h.f(typeParameters, "getTypeParameters(...)");
            iVar.c0(sb2, typeParameters, true);
            iVar.U(sb2, interfaceC1977s);
        }
        iVar.O(interfaceC1977s, sb2, true);
        List listN = interfaceC1977s.N();
        kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
        iVar.f0(sb2, listN, interfaceC1977s.o0());
        iVar.V(sb2, interfaceC1977s);
        AbstractC2037w returnType = interfaceC1977s.getReturnType();
        N7.a aVar2 = lVar.f34609l;
        kotlin.reflect.y[] yVarArr2 = kotlin.reflect.jvm.internal.impl.renderer.l.f34577Y;
        if (!((Boolean) aVar2.getValue(lVar, yVarArr2[10])).booleanValue()) {
            if (((Boolean) lVar.k.getValue(lVar, yVarArr2[9])).booleanValue() || returnType == null) {
                sb2.append(": ");
                if (returnType == null) {
                    strX = "[NULL]";
                } else {
                    strX = iVar.X(returnType);
                }
                sb2.append(strX);
            } else {
                kotlin.reflect.jvm.internal.impl.name.h hVar = p152lc.i.f35689e;
                if (!p152lc.i.C(returnType, p152lc.n.f35729d)) {
                    sb2.append(": ");
                    if (returnType == null) {
                        strX = "[NULL]";
                    } else {
                        strX = iVar.X(returnType);
                    }
                    sb2.append(strX);
                }
            }
        }
        List typeParameters2 = interfaceC1977s.getTypeParameters();
        kotlin.jvm.internal.h.f(typeParameters2, "getTypeParameters(...)");
        iVar.h0(typeParameters2, sb2);
    }

    public void r(p201pc.F f10, StringBuilder sb2, String str) {
        kotlin.reflect.jvm.internal.impl.renderer.i iVar = (kotlin.reflect.jvm.internal.impl.renderer.i) this.f26121b;
        kotlin.reflect.jvm.internal.impl.renderer.l lVar = iVar.f34575a;
        int i3 = kotlin.reflect.jvm.internal.impl.renderer.g.f34570a[((PropertyAccessorRenderingPolicy) lVar.f34585H.getValue(lVar, kotlin.reflect.jvm.internal.impl.renderer.l.f34577Y[32])).ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                q(f10, sb2);
                return;
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
        }
        iVar.J(f10, sb2);
        sb2.append(str.concat(" for "));
        kotlin.reflect.jvm.internal.impl.descriptors.J jG1 = f10.G1();
        kotlin.jvm.internal.h.f(jG1, "getCorrespondingProperty(...)");
        kotlin.reflect.jvm.internal.impl.renderer.i.n(iVar, jG1, sb2);
    }

    public Object s(p201pc.G descriptor, Object obj) {
        switch (this.f26120a) {
            case 19:
                kotlin.reflect.jvm.internal.D d10 = (kotlin.reflect.jvm.internal.D) this.f26121b;
                kotlin.jvm.internal.h.g(descriptor, "descriptor");
                int i3 = (descriptor.f37203u != null ? 1 : 0) + (descriptor.f37204v != null ? 1 : 0);
                if (descriptor.f37191g) {
                    if (i3 == 0) {
                        return new kotlin.reflect.jvm.internal.H(d10, descriptor);
                    }
                    if (i3 == 1) {
                        return new kotlin.reflect.jvm.internal.J(d10, descriptor);
                    }
                    if (i3 == 2) {
                        return new kotlin.reflect.jvm.internal.L(d10, descriptor);
                    }
                } else {
                    if (i3 == 0) {
                        return new kotlin.reflect.jvm.internal.X(d10, descriptor);
                    }
                    if (i3 == 1) {
                        return new C1950a0(d10, descriptor);
                    }
                    if (i3 == 2) {
                        return new d0(d10, descriptor);
                    }
                }
                throw new KotlinReflectionInternalError("Unsupported property: " + descriptor);
            default:
                kotlin.jvm.internal.h.g(descriptor, "descriptor");
                kotlin.reflect.jvm.internal.impl.renderer.i.n((kotlin.reflect.jvm.internal.impl.renderer.i) this.f26121b, descriptor, (StringBuilder) obj);
                return kotlin.m.f33901a;
        }
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        switch (this.f26120a) {
            case 13:
                return !((p113i6.l) this.f26121b).b();
            default:
                com.topstep.wearkit.base.download.e it = (com.topstep.wearkit.base.download.e) obj;
                kotlin.jvm.internal.h.g(it, "it");
                int i3 = it.f26959a;
                p210q8.i iVar = (p210q8.i) this.f26121b;
                Object obj2 = iVar.f37451f.f33124a.get();
                p210q8.b bVar = (p210q8.b) ((NotificationLite.isComplete(obj2) || NotificationLite.isError(obj2)) ? null : NotificationLite.getValue(obj2));
                FcDfuManager$DfuState fcDfuManager$DfuState = bVar != null ? bVar.f37430a : null;
                FcDfuManager$DfuState fcDfuManager$DfuState2 = FcDfuManager$DfuState.DOWNLOAD_FILE;
                if (fcDfuManager$DfuState == fcDfuManager$DfuState2) {
                    iVar.f37451f.onNext(new p210q8.b(fcDfuManager$DfuState2, i3));
                }
                return i3 == 100;
        }
    }

    public /* synthetic */ Y(Object obj, int i3) {
        this.f26120a = i3;
        this.f26121b = obj;
    }

    public Y(p235s8.g gVar, p115i8.b bVar) {
        this.f26120a = 24;
        this.f26121b = gVar;
    }

    public Y(Application context, p034c8.e eVar, p235s8.m messageFeature) {
        this.f26120a = 26;
        kotlin.jvm.internal.h.g(context, "application");
        kotlin.jvm.internal.h.g(messageFeature, "messageFeature");
        kotlin.jvm.internal.h.g(context, "context");
        Qd.m mVar = new Qd.m();
        Object systemService = context.getSystemService("audio");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        mVar.c = (AudioManager) systemService;
        this.f26121b = mVar;
        eVar.c.n(new com.ugreen.unisdk.h6magic.utlis.g(this, 17), io.reactivex.rxjava3.internal.functions.c.f32734e, io.reactivex.rxjava3.internal.functions.c.c);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ugreen.aiaudio.vendor.joygem.f, com.ugreen.aiaudio.vendor.joygem.x] */
    @Override // com.startburst.sdk.api.ISplitRequestCallback
    public void onError(int i3, String str) {
        ?? r3 = (com.ugreen.aiaudio.vendor.joygem.f) this.f26121b;
        if (str == null) {
            str = "";
        }
        r3.onError(i3, str);
    }

    @Override // p212qa.d
    public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        if (baseError != null) {
            new BaseError(baseError.getCode(), baseError.getSubCode(), baseError.getMessage());
        }
        ((com.ugreen.common.dbmigr.e) this.f26121b).invoke(-1);
    }

    public Y(int i3) {
        this.f26120a = i3;
        switch (i3) {
            case 14:
                this.f26121b = new Na.c(2);
                break;
            case 16:
                io.mimi.sdk.core.c configuration = io.mimi.sdk.core.d.f31337b.b();
                kotlin.jvm.internal.h.g(configuration, "configuration");
                this.f26121b = configuration;
                break;
            case 22:
                this.f26121b = new ByteArrayOutputStream();
                break;
            default:
                this.f26121b = new PriorityBlockingQueue();
                break;
        }
    }

    @Override // com.startburst.sdk.api.ISplitRequestCallback
    public void onClose() {
    }

    public Y(fb.b testsRepository) {
        this.f26120a = 15;
        kotlin.jvm.internal.h.g(testsRepository, "testsRepository");
        this.f26121b = testsRepository;
    }

    public Y(Context context) {
        this.f26120a = 17;
        kotlin.jvm.internal.h.g(context, "context");
        Object systemService = context.getSystemService("audio");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.f26121b = (AudioManager) systemService;
    }

    public Y(EditText editText) {
        this.f26120a = 29;
        this.f26121b = new kotlin.reflect.jvm.internal.impl.load.java.z(editText);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Y(com.ugreen.aiaudio.vendor.joygem.x xVar) {
        this.f26120a = 1;
        this.f26121b = (com.ugreen.aiaudio.vendor.joygem.f) xVar;
    }
}
