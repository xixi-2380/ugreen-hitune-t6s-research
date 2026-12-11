package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import C4.AbstractC0166a;
import D1.e;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Typeface;
import android.media.AudioManager;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.collection.D;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.d0;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.lib.gif.GifError;
import com.tencent.mars.xlog.Log;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.CRC32;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.E;
import kotlin.reflect.jvm.internal.impl.descriptors.P;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i;
import p146l4.L;
import p167n.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements p154m.a, W8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f34681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f34682b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f34683d;

    public /* synthetic */ i(Object obj) {
        this.f34682b = null;
        this.c = null;
        this.f34683d = null;
        this.f34681a = obj;
    }

    public static Exception j(Exception exc) {
        if (exc.getCause() == null) {
            return exc;
        }
        Throwable cause = exc.getCause();
        kotlin.jvm.internal.h.e(cause, "null cannot be cast to non-null type java.lang.Exception{ kotlin.TypeAliasesKt.Exception }");
        return j((Exception) cause);
    }

    @Override // p154m.a
    public void a(p154m.b bVar) {
        ((ActionMode.Callback) this.f34681a).onDestroyActionMode(i(bVar));
    }

    @Override // p154m.a
    public boolean b(p154m.b bVar, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f34681a;
        p154m.f fVarI = i(bVar);
        D d10 = (D) this.f34683d;
        Menu yVar = (Menu) d10.get(menu);
        if (yVar == null) {
            yVar = new y((Context) this.f34682b, (p167n.j) menu);
            d10.put(menu, yVar);
        }
        return callback.onPrepareActionMode(fVarI, yVar);
    }

    @Override // W8.a
    public void c() {
        ((p163ma.b) ((Lazy) this.c).getValue()).c();
    }

    @Override // p154m.a
    public boolean d(p154m.b bVar, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f34681a;
        p154m.f fVarI = i(bVar);
        D d10 = (D) this.f34683d;
        Menu yVar = (Menu) d10.get(menu);
        if (yVar == null) {
            yVar = new y((Context) this.f34682b, (p167n.j) menu);
            d10.put(menu, yVar);
        }
        return callback.onCreateActionMode(fVarI, yVar);
    }

    @Override // W8.a
    public void e(byte[] bArr) {
        int iH = F0.a.H(0, bArr);
        if (iH == 141 || iH == 143 || iH == 135 || iH == 139 || iH == 131 || iH == 132 || iH == 147 || iH == 145 || iH == 129) {
            p163ma.b bVar = (p163ma.b) ((Lazy) this.c).getValue();
            w2.c cVar = com.ugreen.common.h.f27662b;
            byte[] bArr2 = bVar.f35928b;
            D1.e eVar = bVar.f35927a;
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i("MaxLiteOtaImpl", "parseOtaResponse " + J.c.e0(bArr, true));
            int iH2 = F0.a.H(0, bArr);
            int iH3 = bArr.length > 1 ? F0.a.H(1, bArr) : 0;
            Log.i("MaxLiteOtaImpl", "parseOtaResponse commandId: " + iH2 + " status: " + iH3);
            if (iH2 == 143) {
                bVar.b().removeMessages(GifError.ERR_D_NOT_ENOUGH_MEM);
                bVar.f();
                return;
            }
            if (iH2 == 152) {
                bVar.b().removeMessages(GifError.ERR_WRONG_RECORD);
                if (iH3 == 1) {
                    bVar.f();
                    return;
                } else {
                    bVar.i();
                    return;
                }
            }
            if (iH2 == 145) {
                bVar.b().removeMessages(GifError.ERR_D_DATA_TOO_BIG);
                if (iH3 != 1) {
                    bVar.i();
                    return;
                }
                byte[] bArr3 = new byte[45];
                bArr3[0] = (byte) OptionNumberRegistry.RESERVED_4;
                F0.a.q(1, bArr2, bArr3);
                String strI = com.ugreen.common.h.b(cVar.q(), "uniSDK").i("lastRandomCode");
                if (strI == null) {
                    strI = "";
                }
                byte[] bArrD = (strI.length() != 0 && strI.length() == 64) ? Q3.l.D(strI) : new byte[32];
                F0.a.q(5, bArrD, bArr3);
                F0.a.b0(37, bVar.f35933h, bArr3);
                byte[] bArr4 = new byte[36];
                F0.a.q(0, bArrD, bArr4);
                F0.a.b0(32, bVar.f35933h, bArr4);
                CRC32 crc32 = new CRC32();
                crc32.update(bArr4);
                F0.a.b0(41, crc32.getValue(), bArr3);
                bVar.b().sendEmptyMessageDelayed(100, 3000L);
                V8.b bVar2 = (V8.b) eVar.c;
                if (bVar2 != null) {
                    bVar2.g(bArr3);
                    return;
                }
                return;
            }
            if (iH2 == 141) {
                bVar.b().removeMessages(100);
                long jG = F0.a.G(bArr);
                bVar.f35930e = jG;
                Log.i("MaxLiteOtaImpl", "startOffset: " + jG);
                int iF = com.ugreen.common.h.b(cVar.q(), "uniSDK").f();
                bVar.f35929d = iF;
                if (bVar.f35930e > 0 && iF > 0) {
                    bVar.d(iF);
                    return;
                }
                String code = J.c.e0(kotlin.collections.p.m0(5, 36, bArr), false);
                kotlin.jvm.internal.h.g(code, "code");
                com.ugreen.common.h.b(cVar.q(), "uniSDK").m("lastRandomCode", code);
                byte[] bArr5 = new byte[13];
                bArr5[0] = (byte) 128;
                F0.a.q(1, bArr2, bArr5);
                F0.a.b0(5, bVar.f35933h, bArr5);
                F0.a.b0(9, bVar.f35931f, bArr5);
                bVar.b().sendEmptyMessageDelayed(GifError.ERR_D_NO_COLOR_MAP, 3000L);
                V8.b bVar3 = (V8.b) eVar.c;
                if (bVar3 != null) {
                    bVar3.g(bArr5);
                    return;
                }
                return;
            }
            if (iH2 == 129) {
                bVar.b().removeMessages(GifError.ERR_D_NO_COLOR_MAP);
                int i3 = F0.a.F(9, bArr) <= 512 ? 256 : 512;
                bVar.f35929d = i3;
                Log.i("MaxLiteOtaImpl", "parseConfigStatus size: " + i3);
                com.ugreen.common.h.b(cVar.q(), "uniSDK").o(bVar.f35929d, "lastMaxLiteTransferSize");
                byte[] bArr6 = new byte[93];
                bArr6[0] = (byte) 134;
                byte[] bArr7 = new byte[88];
                F0.a.b0(1, 88L, bArr6);
                F0.a.b0(5, 98304L, bArr6);
                F0.a.b0(0, 88L, bArr7);
                F0.a.b0(4, 98304L, bArr7);
                CRC32 crc33 = new CRC32();
                crc33.update(bArr7);
                F0.a.b0(89, crc33.getValue(), bArr6);
                bVar.b().sendEmptyMessageDelayed(101, 3000L);
                V8.b bVar4 = (V8.b) eVar.c;
                if (bVar4 != null) {
                    bVar4.g(bArr6);
                    return;
                }
                return;
            }
            if (iH2 == 135) {
                bVar.b().removeMessages(101);
                if (iH3 == 1) {
                    bVar.d(bVar.f35929d);
                    return;
                } else {
                    bVar.i();
                    return;
                }
            }
            if (iH2 == 139) {
                bVar.b().removeMessages(102);
                if (bVar.j) {
                    bVar.i();
                    return;
                }
                long j = bVar.f35933h;
                if (j > 0) {
                    bVar.h((int) ((bVar.c * ((long) 100)) / j));
                }
                if (bVar.c % ((long) DataUtil.SIZE_64K) != 0) {
                    if (bVar.j) {
                        bVar.f35935l = 0;
                        return;
                    }
                    p139ka.b bVar5 = bVar.f35932g;
                    if (bVar5 != null) {
                        synchronized (bVar5.f33791f) {
                            bVar5.f33791f.notify();
                        }
                        return;
                    }
                    return;
                }
                byte[] bArr8 = new byte[9];
                bArr8[0] = (byte) 130;
                F0.a.q(1, bArr2, bArr8);
                CRC32 crc34 = bVar.k;
                kotlin.jvm.internal.h.d(crc34);
                F0.a.b0(5, crc34.getValue(), bArr8);
                bVar.b().sendEmptyMessageDelayed(103, 3000L);
                V8.b bVar6 = (V8.b) eVar.c;
                if (bVar6 != null) {
                    bVar6.g(bArr8);
                }
                CRC32 crc35 = bVar.k;
                kotlin.jvm.internal.h.d(crc35);
                crc35.reset();
                return;
            }
            if (iH2 == 131) {
                bVar.b().removeMessages(103);
                if (iH3 != 1) {
                    bVar.i();
                    return;
                }
                if (bVar.j) {
                    bVar.f35935l = 0;
                    return;
                }
                p139ka.b bVar7 = bVar.f35932g;
                if (bVar7 != null) {
                    synchronized (bVar7.f33791f) {
                        bVar7.f33791f.notify();
                    }
                    return;
                }
                return;
            }
            if (iH2 == 132) {
                bVar.b().removeMessages(104);
                if (iH3 != 1) {
                    bVar.i();
                    return;
                }
                byte[] bArr9 = new byte[5];
                bArr9[0] = (byte) 146;
                if (5 >= bArr2.length + 1) {
                    System.arraycopy(bArr2, 0, bArr9, 1, bArr2.length);
                }
                bVar.b().sendEmptyMessageDelayed(GifError.ERR_NO_IMAG_DSCR, 3000L);
                V8.b bVar8 = (V8.b) eVar.c;
                if (bVar8 != null) {
                    bVar8.g(bArr9);
                    return;
                }
                return;
            }
            if (iH2 != 147) {
                D0.c.B("UNKNOWN Response: ", J.c.e0(bArr, true), "MaxLiteOtaImpl");
                return;
            }
            bVar.b().removeMessages(GifError.ERR_NO_IMAG_DSCR);
            if (iH3 != 1) {
                bVar.i();
                return;
            }
            Log.i("MaxLiteOtaImpl", "ota upgradeSuccess");
            p163ma.e eVar2 = bVar.f35936m;
            if (eVar2 != null) {
                i iVar = eVar2.f35942a;
                ((p095h3.c) iVar.f34682b).k(new p163ma.d(iVar, 3));
            }
            bVar.f35935l = 0;
        }
    }

    @Override // p154m.a
    public boolean f(p154m.b bVar, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f34681a).onActionItemClicked(i(bVar), new p167n.q((Context) this.f34682b, (p122j0.a) menuItem));
    }

    @Override // W8.a
    public void g(W8.b bVar) {
        ((D1.e) this.f34681a).getClass();
        ((p163ma.b) ((Lazy) this.c).getValue()).g(bVar);
    }

    public void h() {
        AudioManager audioManager = (AudioManager) this.f34683d;
        if (p078fc.b.J(((p235s8.k) this.f34682b).f37667d, 572)) {
            return;
        }
        new io.reactivex.rxjava3.internal.operators.completable.a(R5.a.b((p034c8.e) this.f34681a, new p149l8.a((byte) 8, (byte) 77, new byte[]{(byte) audioManager.getStreamMaxVolume(3), (byte) audioManager.getStreamVolume(3)})), io.reactivex.rxjava3.internal.functions.c.f32735f, 3).f();
    }

    public p154m.f i(p154m.b bVar) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            p154m.f fVar = (p154m.f) arrayList.get(i3);
            if (fVar != null && fVar.f35787b == bVar) {
                return fVar;
            }
        }
        p154m.f fVar2 = new p154m.f((Context) this.f34682b, bVar);
        arrayList.add(fVar2);
        return fVar2;
    }

    public boolean k(P p3) {
        if (((P) this.f34682b).equals(p3)) {
            return true;
        }
        i iVar = (i) this.f34681a;
        return iVar != null ? iVar.k(p3) : false;
    }

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f34681a = obj;
        this.f34682b = obj2;
        this.c = obj3;
        this.f34683d = obj4;
    }

    public i(re.b bVar, re.e eVar) {
        int i3;
        int i10;
        int iD;
        int[] iArr;
        this.f34681a = bVar;
        this.f34682b = eVar;
        int iE = eVar.e();
        this.c = new re.e[iE];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i3 = iE >> 1;
            i10 = 1;
            if (i12 >= i3) {
                break;
            }
            int i13 = i12 << 1;
            int[] iArr2 = new int[i13 + 1];
            iArr2[i13] = 1;
            ((re.e[]) this.c)[i12] = new re.e(bVar, iArr2);
            i12++;
        }
        while (i3 < iE) {
            int i14 = i3 << 1;
            int[] iArr3 = new int[i14 + 1];
            iArr3[i14] = i10;
            re.e eVar2 = new re.e(bVar, iArr3);
            re.e[] eVarArr = (re.e[]) this.c;
            int[] iArr4 = eVar2.c;
            int[] iArr5 = eVar.c;
            int iB = re.e.b(iArr5);
            int i15 = -1;
            if (iB != -1) {
                int length = iArr4.length;
                int[] iArrA = new int[length];
                int iB2 = re.e.b(iArr5);
                int iA = bVar.a(iB2 == -1 ? i11 : iArr5[iB2]);
                System.arraycopy(iArr4, i11, iArrA, i11, length);
                while (iB <= re.e.b(iArrA)) {
                    int iB3 = re.e.b(iArrA);
                    int iE2 = com.bumptech.glide.c.E(iB3 == i15 ? i11 : iArrA[iB3], iA, bVar.f37545b);
                    int iB4 = re.e.b(iArrA) - iB;
                    int iB5 = re.e.b(iArr5);
                    if (iB5 == i15) {
                        iArr = new int[i10];
                    } else {
                        int[] iArr6 = new int[iB5 + iB4 + 1];
                        System.arraycopy(iArr5, 0, iArr6, iB4, iB5 + 1);
                        iArr = iArr6;
                    }
                    iArrA = eVar2.a(eVar2.g(iE2, iArr), iArrA);
                    i10 = i10;
                    i11 = 0;
                    i15 = -1;
                }
                eVarArr[i3] = new re.e(bVar, iArrA);
                i3++;
                i11 = 0;
            } else {
                throw new ArithmeticException("Division by zero");
            }
        }
        int i16 = i10;
        re.b bVar2 = (re.b) this.f34681a;
        int iE3 = ((re.e) this.f34682b).e();
        re.e[] eVarArr2 = new re.e[iE3];
        int i17 = iE3 - 1;
        for (int i18 = i17; i18 >= 0; i18--) {
            re.e eVar3 = ((re.e[]) this.c)[i18];
            re.e eVar4 = new re.e();
            eVar4.f37548a = eVar3.f37548a;
            eVar4.f37549b = eVar3.f37549b;
            int[] iArr7 = eVar3.c;
            int[] iArr8 = new int[iArr7.length];
            System.arraycopy(iArr7, 0, iArr8, 0, iArr7.length);
            eVar4.c = iArr8;
            eVarArr2[i18] = eVar4;
        }
        this.f34683d = new re.e[iE3];
        while (i17 >= 0) {
            re.e[] eVarArr3 = (re.e[]) this.f34683d;
            re.e eVar5 = new re.e();
            eVar5.f37548a = bVar2;
            eVar5.f37549b = i17;
            int[] iArr9 = new int[i17 + 1];
            eVar5.c = iArr9;
            iArr9[i17] = i16;
            eVarArr3[i17] = eVar5;
            i17--;
        }
        for (int i19 = 0; i19 < iE3; i19++) {
            if (eVarArr2[i19].d(i19) == 0) {
                int i20 = i19 + 1;
                int i21 = 0;
                while (i20 < iE3) {
                    if (eVarArr2[i20].d(i19) != 0) {
                        re.e eVar6 = eVarArr2[i19];
                        eVarArr2[i19] = eVarArr2[i20];
                        eVarArr2[i20] = eVar6;
                        re.e[] eVarArr4 = (re.e[]) this.f34683d;
                        re.e eVar7 = eVarArr4[i19];
                        eVarArr4[i19] = eVarArr4[i20];
                        eVarArr4[i20] = eVar7;
                        i20 = iE3;
                        i21 = i16;
                    }
                    i20++;
                }
                if (i21 == 0) {
                    throw new ArithmeticException("Squaring matrix is not invertible.");
                }
            }
            int iA2 = bVar2.a(eVarArr2[i19].d(i19));
            re.e eVar8 = eVarArr2[i19];
            if (!eVar8.f37548a.b(iA2)) {
                throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
            }
            eVar8.c = eVar8.g(iA2, eVar8.c);
            eVar8.c();
            re.e eVar9 = ((re.e[]) this.f34683d)[i19];
            if (!eVar9.f37548a.b(iA2)) {
                throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
            }
            eVar9.c = eVar9.g(iA2, eVar9.c);
            eVar9.c();
            for (int i22 = 0; i22 < iE3; i22++) {
                if (i22 != i19 && (iD = eVarArr2[i22].d(i19)) != 0) {
                    re.e eVar10 = eVarArr2[i19];
                    re.b bVar3 = eVar10.f37548a;
                    if (!bVar3.b(iD)) {
                        throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
                    }
                    re.e eVar11 = new re.e(bVar3, eVar10.g(iD, eVar10.c));
                    re.e eVar12 = ((re.e[]) this.f34683d)[i19];
                    re.b bVar4 = eVar12.f37548a;
                    if (bVar4.b(iD)) {
                        re.e eVar13 = new re.e(bVar4, eVar12.g(iD, eVar12.c));
                        re.e eVar14 = eVarArr2[i22];
                        eVar14.c = eVar14.a(eVar14.c, eVar11.c);
                        eVar14.c();
                        re.e eVar15 = ((re.e[]) this.f34683d)[i22];
                        eVar15.c = eVar15.a(eVar15.c, eVar13.c);
                        eVar15.c();
                    } else {
                        throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
                    }
                }
            }
        }
    }

    public i(p034c8.e eVar, p235s8.k kVar) {
        this.f34681a = eVar;
        this.f34682b = kVar;
        this.c = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: com.topstep.fitcloud.sdk.v2.features.k$b
            public final GregorianCalendar a() {
                return new GregorianCalendar();
            }

            @Override // p051dc.a
            public Object invoke() {
                return new GregorianCalendar();
            }
        });
        Application application = eVar.f14159a;
        Object systemService = application.getSystemService("audio");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.f34683d = (AudioManager) systemService;
        application.registerReceiver(new B6.a(this, 20), new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
    }

    public i(Context context) {
        this.f34681a = new A3.a(context);
        a0 a0Var = new a0(context);
        AbstractC0166a.i(!a0Var.f20735p);
        a0Var.f20735p = true;
        d0 d0Var = new d0(a0Var);
        this.f34682b = d0Var;
        p223rb.a aVar = new p223rb.a(this);
        d0Var.f20760g.add(aVar);
        d0Var.f20759f.add(aVar);
        d0Var.f20761h.add(aVar);
        d0Var.f20762i.add(aVar);
        d0Var.j.add(aVar);
        d0Var.f20758e.E1(aVar);
    }

    public i(D1.e listener, p095h3.c taskManager) {
        kotlin.jvm.internal.h.g(listener, "listener");
        kotlin.jvm.internal.h.g(taskManager, "taskManager");
        this.f34681a = listener;
        this.f34682b = taskManager;
        final int i3 = 0;
        this.c = kotlin.d.b(new p051dc.a(this) { // from class: ma.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f35939b;

            {
                this.f35939b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        i iVar = this.f35939b;
                        b bVar = new b((e) iVar.f34681a);
                        bVar.f35936m = (e) ((Lazy) iVar.f34683d).getValue();
                        return bVar;
                    default:
                        return new e(this.f35939b);
                }
            }
        });
        final int i10 = 1;
        this.f34683d = kotlin.d.b(new p051dc.a(this) { // from class: ma.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f35939b;

            {
                this.f35939b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        i iVar = this.f35939b;
                        b bVar = new b((e) iVar.f34681a);
                        bVar.f35936m = (e) ((Lazy) iVar.f34683d).getValue();
                        return bVar;
                    default:
                        return new e(this.f35939b);
                }
            }
        });
    }

    public i(Typeface typeface, androidx.emoji2.text.flatbuffer.b bVar) {
        int i3;
        int i10;
        int i11;
        int i12;
        this.f34683d = typeface;
        this.f34681a = bVar;
        this.c = new p268w0.q(1024);
        int iA = bVar.a(6);
        if (iA != 0) {
            int i13 = iA + bVar.f12729a;
            i3 = ((ByteBuffer) bVar.f12731d).getInt(((ByteBuffer) bVar.f12731d).getInt(i13) + i13);
        } else {
            i3 = 0;
        }
        this.f34682b = new char[i3 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i14 = iA2 + bVar.f12729a;
            i10 = ((ByteBuffer) bVar.f12731d).getInt(((ByteBuffer) bVar.f12731d).getInt(i14) + i14);
        } else {
            i10 = 0;
        }
        for (int i15 = 0; i15 < i10; i15++) {
            p268w0.t tVar = new p268w0.t(this, i15);
            androidx.emoji2.text.flatbuffer.a aVarB = tVar.b();
            int iA3 = aVarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) aVarB.f12731d).getInt(iA3 + aVarB.f12729a) : 0, (char[]) this.f34682b, i15 * 2);
            androidx.emoji2.text.flatbuffer.a aVarB2 = tVar.b();
            int iA4 = aVarB2.a(16);
            if (iA4 != 0) {
                int i16 = iA4 + aVarB2.f12729a;
                i11 = ((ByteBuffer) aVarB2.f12731d).getInt(((ByteBuffer) aVarB2.f12731d).getInt(i16) + i16);
            } else {
                i11 = 0;
            }
            com.bumptech.glide.e.e(i11 > 0, "invalid metadata codepoint length");
            p268w0.q qVar = (p268w0.q) this.c;
            androidx.emoji2.text.flatbuffer.a aVarB3 = tVar.b();
            int iA5 = aVarB3.a(16);
            if (iA5 != 0) {
                int i17 = iA5 + aVarB3.f12729a;
                i12 = ((ByteBuffer) aVarB3.f12731d).getInt(((ByteBuffer) aVarB3.f12731d).getInt(i17) + i17);
            } else {
                i12 = 0;
            }
            qVar.a(tVar, 0, i12 - 1);
        }
    }

    public i(Context context, ActionMode.Callback callback) {
        this.f34682b = context;
        this.f34681a = callback;
        this.c = new ArrayList();
        this.f34683d = new D(0);
    }

    public i(j jVar) {
        this.f34683d = jVar;
        List<ProtoBuf$EnumEntry> enumEntryList = jVar.f34684e.getEnumEntryList();
        kotlin.jvm.internal.h.f(enumEntryList, "getEnumEntryList(...)");
        int iM = E.M(kotlin.collections.u.h0(enumEntryList));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM < 16 ? 16 : iM);
        for (Object obj : enumEntryList) {
            linkedHashMap.put(p095h3.d.y((Dc.f) jVar.f34689l.f28655b, ((ProtoBuf$EnumEntry) obj).getName()), obj);
        }
        this.f34681a = linkedHashMap;
        j jVar2 = (j) this.f34683d;
        this.f34682b = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) jVar2.f34689l.f28654a).f34749a.d(new Gc.k(5, this, jVar2));
        kotlin.reflect.jvm.internal.impl.storage.k kVar = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) ((j) this.f34683d).f34689l.f28654a).f34749a;
        e eVar = new e(this, 1);
        kVar.getClass();
        this.c = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, eVar);
    }

    public i(L l3, boolean[] zArr) {
        this.f34681a = l3;
        this.f34682b = zArr;
        int i3 = l3.f35557a;
        this.c = new boolean[i3];
        this.f34683d = new boolean[i3];
    }
}
