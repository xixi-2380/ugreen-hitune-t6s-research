package p235s8;

import Nb.s;
import Q8.l;
import android.content.SharedPreferences;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.dfu.DfuException;
import com.th3rdwave.safeareacontext.g;
import com.topstep.fitcloud.sdk.v2.model.config.FcIsolateMonitorConfig$Type;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.reactivex.rxjava3.internal.functions.c;
import io.reactivex.rxjava3.internal.observers.LambdaObserver;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import io.reactivex.rxjava3.subjects.f;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import p000a.b;
import p034c8.e;
import p085g5.j;
import p100h8.a;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends a implements c {
    public static final Object k = E.O(new Pair((byte) 20, 1), new Pair(Byte.valueOf(BinaryMemcacheOpcodes.QUITQ), 2), new Pair(Byte.valueOf(BinaryMemcacheOpcodes.PREPENDQ), 4), new Pair(Byte.valueOf(BinaryMemcacheOpcodes.GATKQ), 8), new Pair((byte) 39, 16), new Pair((byte) 42, 32), new Pair((byte) 48, 64), new Pair((byte) 45, 128), new Pair((byte) 72, 256), new Pair((byte) 75, 512), new Pair((byte) 78, 1024), new Pair(Byte.valueOf(Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK), 2048), new Pair(Byte.valueOf(Mmi.AU_MMI_ENTER_DUT_FROM_SPP), 4096), new Pair(Byte.valueOf(Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS), 8192), new Pair(Byte.valueOf(Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS), 16384), new Pair((byte) -3, 32768));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f37665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f37666b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p292y8.a f37667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f37668e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final E8.k f37669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final J f37670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f37671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LambdaObserver f37672i;
    public final j j;

    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object, java.util.Map] */
    public k(e eVar, SharedPreferences sharedPreferences, int i3) {
        this.f37665a = eVar;
        this.f37666b = sharedPreferences;
        this.c = i3;
        this.f37667d = new p292y8.a(b.F(sharedPreferences, g.a((byte) 17)));
        p292y8.a deviceInfo = this.f37667d;
        h.g(deviceInfo, "deviceInfo");
        E8.k kVar = new E8.k();
        kVar.f1343b = deviceInfo;
        kVar.c = new D4.k(kVar, 1);
        this.f37669f = kVar;
        this.f37670g = new J(9, (byte) 0);
        if (i3 != 0) {
            for (Map.Entry entry : k.entrySet()) {
                if ((this.c & ((Number) entry.getValue()).intValue()) > 0) {
                    this.f37668e.put(entry.getKey(), b.F(this.f37666b, g.a(((Number) entry.getKey()).byteValue())));
                }
            }
        }
        this.f37671h = new f();
        f fVar = this.f37665a.c;
        d dVar = d.f37642g;
        fVar.getClass();
        new C1891z(fVar, dVar, 0).n(new com.ugreen.unisdk.h6magic.utlis.g(this, 16), c.f32734e, c.c);
        this.j = new j(this, 11);
    }

    @Override // p100h8.a
    public final p149l8.a d() {
        return new p149l8.a((byte) 2, (byte) 33, null);
    }

    @Override // p100h8.a
    public final s e() {
        return this.j;
    }

    @Override // p100h8.a
    public final p149l8.a f() {
        return new p149l8.a((byte) 2, (byte) 32, null);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, java.util.Map] */
    public final boolean g(byte b10, byte[] bArr, SharedPreferences.Editor editor) {
        FcIsolateMonitorConfig$Type fcIsolateMonitorConfig$Type;
        if (b10 == -51) {
            HashMap map = new HashMap();
            int length = bArr != null ? bArr.length : 0;
            int i3 = 0;
            while (true) {
                int i10 = i3 + 2;
                if (i10 >= length) {
                    break;
                }
                h.d(bArr);
                int i11 = i3 + 1;
                int i12 = bArr[i3] & 255;
                if (i12 == 1) {
                    fcIsolateMonitorConfig$Type = FcIsolateMonitorConfig$Type.HEART_RATE;
                } else if (i12 == 2) {
                    fcIsolateMonitorConfig$Type = FcIsolateMonitorConfig$Type.BLOOD_OXYGEN;
                } else if (i12 == 3) {
                    fcIsolateMonitorConfig$Type = FcIsolateMonitorConfig$Type.BLOOD_PRESSURE;
                } else if (i12 != 4) {
                    fcIsolateMonitorConfig$Type = i12 != 5 ? null : FcIsolateMonitorConfig$Type.PRESSURE;
                } else {
                    fcIsolateMonitorConfig$Type = FcIsolateMonitorConfig$Type.TEMPERATURE;
                }
                int i13 = bArr[i11] & 255;
                int i14 = i10 + i13;
                if (i14 > length) {
                    break;
                }
                if (fcIsolateMonitorConfig$Type != null) {
                    byte[] bArr2 = new byte[i13];
                    System.arraycopy(bArr, i10, bArr2, 0, i13);
                    map.put(fcIsolateMonitorConfig$Type, bArr2);
                }
                i3 = i14;
            }
            for (FcIsolateMonitorConfig$Type fcIsolateMonitorConfig$Type2 : FcIsolateMonitorConfig$Type.values()) {
                g(fcIsolateMonitorConfig$Type2.getValue(), (byte[]) map.get(fcIsolateMonitorConfig$Type2), editor);
            }
        } else {
            Byte bValueOf = Byte.valueOf(b10);
            HashMap map2 = this.f37668e;
            if (!Arrays.equals((byte[]) map2.get(bValueOf), bArr)) {
                map2.put(Byte.valueOf(b10), bArr);
                this.f37671h.onNext(Byte.valueOf(b10));
                Integer num = (Integer) k.get(Byte.valueOf(b10));
                if (num != null) {
                    if ((num.intValue() & this.c) > 0) {
                        String key = g.a(b10);
                        h.g(key, "key");
                        if (bArr == null) {
                            editor.remove(key);
                        } else {
                            editor.putString(key, l.g(bArr));
                        }
                        editor.apply();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean h(com.google.zxing.datamatrix.decoder.a aVar, byte b10, SharedPreferences.Editor editor) {
        com.ugreen.unisdk.h6magic.utlis.c cVarB = aVar.b();
        if (cVarB == null || cVarB.f29940a != b10) {
            cVarB = null;
        }
        if (cVarB == null) {
            throw new IllegalStateException();
        }
        byte[] bArr = (byte[]) cVarB.f29941b;
        byte b11 = cVarB.f29940a;
        if (b10 != 26) {
            return g(b11, bArr, editor);
        }
        if (!this.f37667d.c(DfuException.ERROR_SEND_COMMAND_FAIL)) {
            if (bArr.length != 2) {
                bArr = new byte[2];
            }
            l.j(bArr, 1, 5, this.f37666b.getBoolean("weather_switch2", false));
            bArr = bArr.length == 2 ? bArr : null;
        }
        return g(b11, bArr, editor);
    }
}
