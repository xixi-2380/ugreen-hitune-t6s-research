package Ac;

import Ba.j;
import F8.o;
import R1.B;
import R1.C0246c;
import R1.r;
import R1.s;
import R1.x;
import android.content.Context;
import android.graphics.Bitmap;
import android.location.LocationManager;
import android.net.Uri;
import android.util.Log;
import android.view.MenuItem;
import androidx.appcompat.widget.C0338m;
import androidx.appcompat.widget.y1;
import androidx.compose.animation.core.C0397z;
import androidx.compose.animation.core.InterfaceC0386n;
import androidx.compose.animation.core.InterfaceC0395x;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.lazy.layout.InterfaceC0484g;
import androidx.compose.foundation.lazy.layout.v;
import androidx.compose.foundation.lazy.n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.Q0;
import androidx.compose.runtime.T;
import androidx.compose.ui.graphics.vector.k;
import androidx.compose.ui.graphics.vector.l;
import androidx.compose.ui.graphics.vector.m;
import androidx.compose.ui.layout.X;
import com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback;
import com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.iflytek.sparkchain.utils.DataUtil;
import com.startburst.sdk.resp.AuthInfoRes;
import com.topstep.fitcloud.sdk.v2.ota.FcACKTypeInfo;
import com.topstep.fitcloud.sdk.v2.ota.FcOtaAckException;
import io.legere.pdfiumandroid.PdfDocument;
import io.legere.pdfiumandroid.PdfiumCore;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.p;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader$Kind;
import kotlin.reflect.jvm.internal.impl.load.kotlin.q;
import p167n.C;
import p167n.h;
import p167n.u;
import p268w0.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements q, j, IAuthInfoGetCallback, Ob.g, J3.a, ISend2BtCallback, s, N1.a, h, bleshadow.dagger.internal.b, p123j1.a, u, InterfaceC0386n, InterfaceC0484g, p276x2.d, p083g2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f161b;

    public e(int i3) {
        this.f160a = i3;
        switch (i3) {
            case 10:
                this.f161b = new ArrayDeque();
                break;
            case 12:
                this.f161b = new B(7);
                break;
            case 23:
                this.f161b = new ArrayList(32);
                break;
            default:
                this.f161b = new long[128];
                break;
        }
    }

    public static void u(e eVar, e eVar2, e eVar3) {
        long[] jArr = (long[]) eVar.f161b;
        long[] jArr2 = (long[]) eVar2.f161b;
        long[] jArr3 = (long[]) eVar3.f161b;
        for (int i3 = 0; i3 < 128; i3++) {
            jArr[i3] = jArr2[i3] ^ jArr3[i3];
        }
    }

    public void A(byte[] bArr) {
        if (bArr.length < 1024) {
            throw new IllegalArgumentException("input shorter than blocksize");
        }
        long[] jArr = (long[]) this.f161b;
        int i3 = 0;
        for (int i10 = 0; i10 < jArr.length; i10++) {
            jArr[i10] = org.bouncycastle.util.d.r(i3, bArr);
            i3 += 8;
        }
    }

    public Q0 B() {
        i iVarA = i.a();
        if (iVarA.b() == 1) {
            return new androidx.compose.ui.text.platform.i(true);
        }
        C0682i0 c0682i0J = C0663c.J(Boolean.FALSE, T.f10671f);
        iVarA.g(new androidx.compose.ui.text.platform.e(c0682i0J, this));
        return c0682i0J;
    }

    @Override // R1.s
    public r C(x xVar) {
        return new C0246c((B) this.f161b, 1);
    }

    public void D(float f10) {
        ((ArrayList) this.f161b).add(new k(f10));
    }

    public void E(float f10, float f11) {
        ((ArrayList) this.f161b).add(new androidx.compose.ui.graphics.vector.h(f10, f11));
    }

    public void F(float f10, float f11) {
        ((ArrayList) this.f161b).add(new l(f10, f11));
    }

    public void G(float f10, float f11) {
        ((ArrayList) this.f161b).add(new androidx.compose.ui.graphics.vector.i(f10, f11));
    }

    public void H(float f10) {
        ((ArrayList) this.f161b).add(new m(f10));
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public int a() {
        return ((androidx.compose.foundation.lazy.r) this.f161b).h().j;
    }

    @Override // Ob.g
    public void accept(Object obj) {
        int i3;
        switch (this.f160a) {
            case 5:
                byte[] data = (byte[]) obj;
                kotlin.jvm.internal.h.g(data, "data");
                Ne.b bVar = Ne.d.f3853a;
                StringBuilder sbM = androidx.media3.common.d.m(bVar, "Fc#OtaManager===", "receiveData:");
                sbM.append(Q8.l.c(data));
                int i10 = 0;
                bVar.b(sbM.toString(), new Object[0]);
                o oVar = (o) this.f161b;
                io.reactivex.rxjava3.subjects.f fVar = oVar.f1764o;
                ArrayList arrayList = oVar.j;
                if (data.length == 0) {
                    io.reactivex.rxjava3.subjects.c cVar = F8.q.f1771h;
                    FcACKTypeInfo fcACKTypeInfo = FcACKTypeInfo.OTA_ACK_OTHER_ERROR;
                    cVar.onNext(new F8.b(fcACKTypeInfo));
                    throw new FcOtaAckException(fcACKTypeInfo);
                }
                StringBuilder sbM2 = androidx.media3.common.d.m(bVar, "Fc#OtaManager===", "response=");
                sbM2.append(data[0] & 255);
                bVar.e(sbM2.toString(), new Object[0]);
                int i11 = data[0] & 255;
                int i12 = com.topstep.fitcloud.sdk.v2.ota.c.OTA_CMD_START_ACK.f26939a;
                int[] iArr = Q8.l.f4314a;
                if (i11 == i12) {
                    byte[] bArr = new byte[2];
                    System.arraycopy(data, 10, bArr, 0, 2);
                    if (((short) ((bArr[0] & 255) | (bArr[1] << 8))) == 1) {
                        byte b10 = data[12];
                        io.reactivex.rxjava3.subjects.c cVar2 = F8.q.f1771h;
                        FcACKTypeInfo.Companion.getClass();
                        cVar2.onNext(new F8.b(F8.a.a(b10)));
                        throw new FcOtaAckException(F8.a.a(b10));
                    }
                    byte[] bArr2 = new byte[4];
                    System.arraycopy(data, 16, bArr2, 0, 4);
                    int i13 = ((bArr2[3] & 255) << 24) | ((bArr2[2] & 255) << 16) | (bArr2[0] & 255) | ((bArr2[1] & 255) << 8);
                    byte[] bArr3 = new byte[4];
                    System.arraycopy(data, 20, bArr3, 0, 4);
                    short s10 = (short) ((bArr3[0] & 255) | (bArr3[1] << 8));
                    byte[] bArr4 = new byte[4];
                    System.arraycopy(data, 24, bArr4, 0, 4);
                    int i14 = ((bArr4[3] & 255) << 24) | ((bArr4[2] & 255) << 16) | (bArr4[0] & 255) | ((bArr4[1] & 255) << 8);
                    byte[] bArr5 = new byte[2];
                    System.arraycopy(data, 28, bArr5, 0, 2);
                    oVar.f1759h = (short) ((bArr5[0] & 255) | (bArr5[1] << 8));
                    StringBuilder sbM3 = androidx.media3.common.d.m(bVar, "Fc#OtaManager===", "packageMtu=");
                    sbM3.append(oVar.f1759h);
                    bVar.e(sbM3.toString(), new Object[0]);
                    int i15 = oVar.f1759h;
                    oVar.k = i15 - (i15 % 10);
                    byte[] bArr6 = new byte[2];
                    System.arraycopy(data, 30, bArr6, 0, 2);
                    oVar.f1760i = (short) ((bArr6[1] << 8) | (bArr6[0] & 255));
                    if (i13 == 0 || s10 == 0 || i14 == 0 || i13 != (i3 = oVar.f1755d) || s10 != oVar.f1756e) {
                        int i16 = 0;
                        for (byte b11 : oVar.f1757f) {
                            i16 = (i16 >> 8) ^ iArr[(b11 ^ i16) & 255];
                        }
                        byte[] bArr7 = oVar.f1757f;
                        byte[] bArrN = p000a.b.n(p000a.b.n(p000a.b.n(p000a.b.n(p000a.b.K(com.topstep.fitcloud.sdk.v2.ota.c.OTA_CMD_HEAD_SYNC.f26939a), p000a.b.K(0)), p000a.b.R((short) i16)), p000a.b.R((short) bArr7.length)), bArr7);
                        oVar.f1762m = bArrN;
                        arrayList.addAll(p.O0(bArrN));
                        oVar.b(oVar.f1762m);
                        return;
                    }
                    oVar.f1761l = i14;
                    oVar.a((int) ((((double) i14) / ((double) i3)) * ((double) 100)));
                    if (oVar.f1761l + oVar.f1760i >= oVar.f1755d) {
                        byte[] bArrA1 = kotlin.collections.s.a1(p.O0(oVar.f1758g).subList(oVar.f1761l - oVar.f1757f.length, oVar.f1758g.length));
                        int i17 = oVar.f1761l;
                        int length = bArrA1.length;
                        int i18 = 0;
                        while (i10 < length) {
                            i18 = (i18 >> 8) ^ iArr[(bArrA1[i10] ^ i18) & 255];
                            i10++;
                        }
                        byte[] bArrN2 = p000a.b.n(p000a.b.n(p000a.b.n(p000a.b.n(p000a.b.K(com.topstep.fitcloud.sdk.v2.ota.c.OTA_CMD_DATA_SYNC.f26939a), p000a.b.K(i17)), p000a.b.R((short) i18)), p000a.b.R((short) bArrA1.length)), bArrA1);
                        oVar.f1762m = bArrN2;
                        oVar.f1761l += bArrA1.length;
                        arrayList.addAll(p.O0(bArrN2));
                        oVar.b(oVar.f1762m);
                        return;
                    }
                    List listO0 = p.O0(oVar.f1758g);
                    int i19 = oVar.f1761l;
                    byte[] bArr8 = oVar.f1757f;
                    byte[] bArrA2 = kotlin.collections.s.a1(listO0.subList(i19 - bArr8.length, (oVar.f1760i + i19) - bArr8.length));
                    int i20 = oVar.f1761l;
                    int length2 = bArrA2.length;
                    int i21 = 0;
                    while (i10 < length2) {
                        i21 = (i21 >> 8) ^ iArr[(bArrA2[i10] ^ i21) & 255];
                        i10++;
                    }
                    byte[] bArrN3 = p000a.b.n(p000a.b.n(p000a.b.n(p000a.b.n(p000a.b.K(com.topstep.fitcloud.sdk.v2.ota.c.OTA_CMD_DATA_SYNC.f26939a), p000a.b.K(i20)), p000a.b.R((short) i21)), p000a.b.R((short) bArrA2.length)), bArrA2);
                    oVar.f1762m = bArrN3;
                    arrayList.addAll(p.O0(bArrN3));
                    oVar.f1761l += oVar.f1760i;
                    oVar.b(oVar.f1762m);
                    return;
                }
                if (i11 == com.topstep.fitcloud.sdk.v2.ota.c.OTA_CMD_HEAD_SYNC_ACK.f26939a) {
                    byte b12 = data[12];
                    if (b12 != FcACKTypeInfo.OTA_ACK_OK.getValue()) {
                        if (b12 == FcACKTypeInfo.OTA_ACK_PACKAGE_RESEND.getValue()) {
                            oVar.d();
                            return;
                        }
                        io.reactivex.rxjava3.subjects.c cVar3 = F8.q.f1771h;
                        FcACKTypeInfo.Companion.getClass();
                        cVar3.onNext(new F8.b(F8.a.a(b12)));
                        throw new FcOtaAckException(F8.a.a(b12));
                    }
                    byte[] bArr9 = oVar.f1758g;
                    int length3 = bArr9.length;
                    int i22 = oVar.f1760i;
                    if (length3 > i22) {
                        length3 = i22;
                    }
                    byte[] bArrA3 = kotlin.collections.s.a1(p.O0(bArr9).subList(0, length3));
                    int length4 = oVar.f1761l + oVar.f1757f.length;
                    oVar.f1761l = length4;
                    int length5 = bArrA3.length;
                    int i23 = 0;
                    while (i10 < length5) {
                        i23 = (i23 >> 8) ^ iArr[(bArrA3[i10] ^ i23) & 255];
                        i10++;
                    }
                    byte[] bArrN4 = p000a.b.n(p000a.b.n(p000a.b.n(p000a.b.n(p000a.b.K(com.topstep.fitcloud.sdk.v2.ota.c.OTA_CMD_DATA_SYNC.f26939a), p000a.b.K(length4)), p000a.b.R((short) i23)), p000a.b.R((short) bArrA3.length)), bArrA3);
                    arrayList.addAll(p.O0(bArrN4));
                    oVar.f1761l += bArrA3.length;
                    oVar.b(bArrN4);
                    return;
                }
                if (i11 != com.topstep.fitcloud.sdk.v2.ota.c.OTA_CMD_DATA_SYNC_ACK.f26939a) {
                    if (i11 == com.topstep.fitcloud.sdk.v2.ota.c.OTA_CMD_OTHER_ERROR_ACK.f26939a) {
                        byte b13 = data[12];
                        if (b13 == FcACKTypeInfo.OTA_ACK_OK.getValue()) {
                            oVar.d();
                            return;
                        } else {
                            if (b13 == FcACKTypeInfo.OTA_ACK_PACKAGE_RESEND.getValue()) {
                                oVar.d();
                                return;
                            }
                            return;
                        }
                    }
                    int i24 = com.topstep.fitcloud.sdk.v2.ota.c.OTA_CMD_END_ACK.f26939a;
                    kotlin.m mVar = kotlin.m.f33901a;
                    if (i11 == i24) {
                        fVar.onNext(mVar);
                        bVar.o("Fc#OtaManager===");
                        bVar.l("OTA END", new Object[0]);
                        F8.q.f1771h.onNext(new F8.b(FcACKTypeInfo.OTA_UPGRADE_SUCCESS));
                        return;
                    }
                    if (i11 == com.topstep.fitcloud.sdk.v2.ota.c.OTA_CMD_ABORT_ACK.f26939a) {
                        fVar.onNext(mVar);
                        bVar.o("Fc#OtaManager===");
                        bVar.l("OTA CANCEL", new Object[0]);
                        F8.q.f1771h.onNext(new F8.b(FcACKTypeInfo.OTA_UPGRADE_CANCEL));
                        return;
                    }
                    return;
                }
                bVar.o("Fc#OtaManager===");
                bVar.b("otaFileOffset===%s", Integer.valueOf(oVar.f1761l));
                byte b14 = data[12];
                if (b14 != FcACKTypeInfo.OTA_ACK_OK.getValue()) {
                    if (b14 == FcACKTypeInfo.OTA_ACK_PACKAGE_RESEND.getValue()) {
                        oVar.d();
                        return;
                    }
                    io.reactivex.rxjava3.subjects.c cVar4 = F8.q.f1771h;
                    FcACKTypeInfo.Companion.getClass();
                    cVar4.onNext(new F8.b(F8.a.a(b14)));
                    throw new FcOtaAckException(F8.a.a(b14));
                }
                oVar.a((int) ((((double) oVar.f1761l) / ((double) oVar.f1755d)) * ((double) 100)));
                int i25 = oVar.f1761l;
                int i26 = oVar.f1755d;
                if (i25 >= i26) {
                    oVar.f1762m = new byte[0];
                    int i27 = com.topstep.fitcloud.sdk.v2.ota.c.OTA_CMD_END.f26939a;
                    byte[] bArr10 = new byte[12];
                    System.arraycopy(new byte[]{(byte) (i27 & 255), (byte) ((i27 >> 8) & 255), (byte) ((i27 >> 16) & 255), (byte) ((i27 >> 24) & 255)}, 0, bArr10, 0, 4);
                    System.arraycopy(new byte[]{0, 0, 0, 0, 0, 0, 0, 0}, 0, bArr10, 4, 8);
                    oVar.b(bArr10);
                    return;
                }
                if (oVar.f1760i + i25 >= i26) {
                    bVar.o("Fc#OtaManager===");
                    bVar.b("lastOTAOffset===%s", String.valueOf(oVar.f1761l));
                    byte[] bArrA4 = kotlin.collections.s.a1(p.O0(oVar.f1758g).subList(oVar.f1761l - oVar.f1757f.length, oVar.f1758g.length));
                    int i28 = oVar.f1761l;
                    int length6 = bArrA4.length;
                    int i29 = 0;
                    while (i10 < length6) {
                        i29 = (i29 >> 8) ^ iArr[(bArrA4[i10] ^ i29) & 255];
                        i10++;
                    }
                    byte[] bArrN5 = p000a.b.n(p000a.b.n(p000a.b.n(p000a.b.n(p000a.b.K(com.topstep.fitcloud.sdk.v2.ota.c.OTA_CMD_DATA_SYNC.f26939a), p000a.b.K(i28)), p000a.b.R((short) i29)), p000a.b.R((short) bArrA4.length)), bArrA4);
                    oVar.f1762m = bArrN5;
                    oVar.f1761l += bArrA4.length;
                    arrayList.addAll(p.O0(bArrN5));
                    oVar.b(oVar.f1762m);
                    return;
                }
                List listO1 = p.O0(oVar.f1758g);
                int i30 = oVar.f1761l;
                byte[] bArr11 = oVar.f1757f;
                byte[] bArrA5 = kotlin.collections.s.a1(listO1.subList(i30 - bArr11.length, (oVar.f1760i + i30) - bArr11.length));
                int i31 = oVar.f1761l;
                int length7 = bArrA5.length;
                int i32 = 0;
                while (i10 < length7) {
                    i32 = (i32 >> 8) ^ iArr[(bArrA5[i10] ^ i32) & 255];
                    i10++;
                }
                byte[] bArrN6 = p000a.b.n(p000a.b.n(p000a.b.n(p000a.b.n(p000a.b.K(com.topstep.fitcloud.sdk.v2.ota.c.OTA_CMD_DATA_SYNC.f26939a), p000a.b.K(i31)), p000a.b.R((short) i32)), p000a.b.R((short) bArrA5.length)), bArrA5);
                oVar.f1762m = bArrN6;
                arrayList.addAll(p.O0(bArrN6));
                oVar.f1761l += oVar.f1760i;
                oVar.b(oVar.f1762m);
                return;
            default:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                Ne.b bVar2 = Ne.d.f3853a;
                M8.k kVar = (M8.k) this.f161b;
                bVar2.o(kVar.f3456a);
                bVar2.e("adapterEnabled:%b", bool);
                if (zBooleanValue) {
                    return;
                }
                kVar.f3459e.clear();
                return;
        }
    }

    @Override // p167n.u
    public void b(p167n.j jVar, boolean z10) {
        if (jVar instanceof C) {
            ((C) jVar).f35979z.k().c(false);
        }
        u uVar = ((C0338m) this.f161b).f7892e;
        if (uVar != null) {
            uVar.b(jVar, z10);
        }
    }

    @Override // Ba.j
    public void c() {
        Ba.c cVar = (Ba.c) ((Ba.b) this.f161b).f376b;
        ((Ba.b) ((Ba.e) cVar.f378b).f384e).removeMessages(1006);
        ((Ba.b) ((Ba.e) cVar.f378b).f384e).sendEmptyMessageDelayed(1006, 60000L);
    }

    @Override // p083g2.a
    public Object create() {
        B5.b bVar = (B5.b) this.f161b;
        return new com.bumptech.glide.load.engine.j((com.bumptech.glide.load.engine.m) bVar.f320b, (com.google.common.reflect.x) bVar.c);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public int d() {
        return ((androidx.compose.foundation.lazy.r) this.f161b).c.c.k();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public int e() {
        return ((androidx.compose.foundation.lazy.r) this.f161b).g();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public q f(kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.h hVar) {
        return null;
    }

    @Override // p123j1.a
    public Object get() {
        switch (this.f160a) {
            case 17:
                LocationManager locationManager = (LocationManager) ((Context) ((bleshadow.dagger.internal.c) this.f161b).f13949a).getSystemService("location");
                p289y3.a.n(locationManager);
                return locationManager;
            default:
                Z5.j jVar = (Z5.j) this.f161b;
                return new U2.a(jVar.f6609b, jVar.c);
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public int h() {
        androidx.compose.foundation.lazy.m mVarH = ((androidx.compose.foundation.lazy.r) this.f161b).h();
        List list = mVarH.f8975g;
        int size = list.size();
        int i3 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i3 += ((n) list.get(i10)).f8991n;
        }
        return (i3 / list.size()) + mVarH.f8979m;
    }

    @Override // p167n.h
    public boolean i(p167n.j jVar, MenuItem item) {
        String tabKey;
        N7.b bVar;
        X4.i iVar = ((L4.e) this.f161b).f5738e;
        if (iVar == null) {
            return false;
        }
        N7.m mVar = (N7.m) ((D4.k) iVar).f880b;
        kotlin.jvm.internal.h.g(item, "item");
        String message = "Item selected " + item;
        kotlin.jvm.internal.h.g(message, "message");
        N7.e eVar = (N7.e) kotlin.collections.s.F0(item.getItemId(), mVar.f3786h);
        if (eVar == null || (bVar = eVar.f3766b) == null || (tabKey = bVar.getTabKey()) == null) {
            tabKey = "undefined";
        }
        N7.o eventEmitter$react_native_screens_release = mVar.getEventEmitter$react_native_screens_release();
        eventEmitter$react_native_screens_release.getClass();
        ((EventDispatcher) eventEmitter$react_native_screens_release.c).dispatchEvent(new O7.b(UIManagerHelper.getSurfaceId((ReactContext) eventEmitter$react_native_screens_release.f3203b), eventEmitter$react_native_screens_release.f3202a, tabKey));
        return false;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public int j() {
        n nVar = (n) kotlin.collections.s.M0(((androidx.compose.foundation.lazy.r) this.f161b).h().f8975g);
        if (nVar != null) {
            return nVar.f8981a;
        }
        return 0;
    }

    @Override // N1.a
    public boolean k(Object obj, File file, N1.g gVar) throws Throwable {
        InputStream inputStream = (InputStream) obj;
        com.bumptech.glide.load.engine.bitmap_recycle.f fVar = (com.bumptech.glide.load.engine.bitmap_recycle.f) this.f161b;
        byte[] bArr = (byte[]) fVar.c(DataUtil.SIZE_64K, byte[].class);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i3 = inputStream.read(bArr);
                        if (i3 == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i3);
                    } catch (IOException e10) {
                        e = e10;
                        fileOutputStream = fileOutputStream2;
                        if (Log.isLoggable("StreamEncoder", 3)) {
                            Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        fVar.i(bArr);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        fVar.i(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
                fVar.i(bArr);
                return true;
            } catch (IOException e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public int l(int i3) {
        Object obj;
        List list = ((androidx.compose.foundation.lazy.r) this.f161b).h().f8975g;
        int size = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i10);
            if (((n) obj).f8981a == i3) {
                break;
            }
            i10++;
        }
        n nVar = (n) obj;
        if (nVar != null) {
            return nVar.f8990m;
        }
        return 0;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public void n(int i3, int i10) {
        androidx.compose.foundation.lazy.r rVar = (androidx.compose.foundation.lazy.r) this.f161b;
        androidx.compose.foundation.lazy.p pVar = rVar.c;
        pVar.a(i3, i10);
        pVar.f9000e = null;
        y1 y1Var = rVar.f9018q;
        ((LinkedHashMap) y1Var.f8007a).clear();
        y1Var.f8008b = v.f8963a;
        X x = rVar.f9015n;
        if (x != null) {
            ((androidx.compose.ui.node.B) x).i();
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
    public void onAuthInfoLoad(AuthInfoRes authInfoRes) {
        p169n2.a.b("VoiceCloneWs", "AuthInfoManager.getAuthInfo onAuthInfoLoad... ");
        Ee.m mVar = (Ee.m) this.f161b;
        mVar.f1509o = authInfoRes;
        Ba.b bVar = mVar.c;
        if (bVar != null) {
            bVar.removeMessages(102);
        }
        Ee.m.b(mVar);
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendFailed(String str, int i3) {
        ((Oe.a) this.f161b).onFgsCheckFailed("send 2 bt device failed :" + str, i3);
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendSuccess() {
        ((Oe.a) this.f161b).onFgsCheckSuccess();
    }

    @Override // p167n.u
    public boolean p(p167n.j jVar) {
        C0338m c0338m = (C0338m) this.f161b;
        if (jVar == c0338m.c) {
            return false;
        }
        c0338m.f7908y = ((C) jVar).f35978A.f36052a;
        u uVar = c0338m.f7892e;
        if (uVar != null) {
            return uVar.p(jVar);
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void q(kotlin.reflect.jvm.internal.impl.name.h hVar, Object obj) {
        g gVar = (g) this.f161b;
        String strB = hVar.b();
        if ("k".equals(strB)) {
            if (obj instanceof Integer) {
                gVar.f169g = KotlinClassHeader$Kind.getById(((Integer) obj).intValue());
                return;
            }
            return;
        }
        if ("mv".equals(strB)) {
            if (obj instanceof int[]) {
                gVar.f164a = (int[]) obj;
            }
        } else {
            if ("xs".equals(strB)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    gVar.f165b = str;
                    return;
                }
                return;
            }
            if (!"xi".equals(strB)) {
                com.quick.qt.analytics.pro.j.aL.equals(strB);
            } else if (obj instanceof Integer) {
                gVar.c = ((Integer) obj).intValue();
            }
        }
    }

    @Override // J3.a
    public PdfDocument r(Context context, PdfiumCore pdfiumCore, String str) {
        return pdfiumCore.newDocument(context.getContentResolver().openFileDescriptor((Uri) this.f161b, "r"), str);
    }

    @Override // p276x2.d
    public void release(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        try {
            ((b3.c) this.f161b).a(bitmap);
        } finally {
            bitmap.recycle();
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public Object t(Function2 function2, Continuation continuation) {
        Object objD = ((androidx.compose.foundation.lazy.r) this.f161b).d(MutatePriority.Default, function2, continuation);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.m.f33901a;
    }

    public void v() {
        ((ArrayList) this.f161b).add(androidx.compose.ui.graphics.vector.g.f11321a);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC0484g
    public float w(int i3, int i10) {
        int iH = h();
        androidx.compose.foundation.lazy.r rVar = (androidx.compose.foundation.lazy.r) this.f161b;
        int iG = i3 - rVar.g();
        int iMin = Math.min(Math.abs(i10), iH);
        if (i10 < 0) {
            iMin *= -1;
        }
        return ((iH * iG) + iMin) - rVar.c.c.k();
    }

    public coil.disk.h x() {
        coil.disk.d dVarD;
        E4.c cVar = (E4.c) this.f161b;
        coil.disk.f fVar = (coil.disk.f) cVar.f1247d;
        synchronized (fVar) {
            cVar.c(true);
            dVarD = fVar.d(((coil.disk.c) cVar.f1246b).f14253a);
        }
        if (dVarD != null) {
            return new coil.disk.h(dVarD);
        }
        return null;
    }

    public void y(float f10, float f11, float f12, float f13, float f14, float f15) {
        ((ArrayList) this.f161b).add(new androidx.compose.ui.graphics.vector.j(f10, f11, f12, f13, f14, f15));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public kotlin.reflect.jvm.internal.impl.load.kotlin.r z(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        String strB = hVar.b();
        if ("d1".equals(strB)) {
            return new d(this, 0);
        }
        if ("d2".equals(strB)) {
            return new d(this, 1);
        }
        return null;
    }

    public /* synthetic */ e(int i3, boolean z10) {
        this.f160a = i3;
    }

    @Override // androidx.compose.animation.core.InterfaceC0386n
    public InterfaceC0395x get(int i3) {
        return (C0397z) this.f161b;
    }

    public /* synthetic */ e(Object obj, int i3) {
        this.f160a = i3;
        this.f161b = obj;
    }

    public e(p192p2.c cVar) {
        this.f160a = 15;
        this.f161b = new G1.d(cVar, 16);
    }

    public e(float f10, float f11) {
        this.f160a = 20;
        this.f161b = new C0397z(f10, f11, 0.01f);
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
    public void onLoadFailed() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void visitEnd() {
    }

    @Override // p167n.h
    public void s(p167n.j jVar) {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void o(kotlin.reflect.jvm.internal.impl.name.h hVar, kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar) {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void g(kotlin.reflect.jvm.internal.impl.name.h hVar, kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.h hVar2) {
    }
}
