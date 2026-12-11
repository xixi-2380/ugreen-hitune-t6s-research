package com.facebook.imagepipeline.producers;

import android.bluetooth.BluetoothDevice;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.imagepipeline.core.DownsampleMode;
import com.facebook.imagepipeline.decoder.DecodeException;
import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtSppListener;
import com.jieli.bluetooth_connect.tool.BaseCbManager;
import java.util.List;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1092p implements E, C4.j, BaseCbManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f20180b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f20181d;

    public /* synthetic */ C1092p(int i3, com.google.android.exoplayer2.U u3, com.google.android.exoplayer2.U u5) {
        this.f20179a = 1;
        this.f20180b = i3;
        this.c = u3;
        this.f20181d = u5;
    }

    @Override // com.facebook.imagepipeline.producers.E
    public void a(Z2.g gVar, int i3) {
        W w;
        long j;
        W w3;
        long j2;
        Z2.j jVar;
        r rVar;
        long j3;
        Z2.b bVar;
        Z2.j jVar2;
        int i10;
        r rVar2 = (r) this.c;
        C1094s c1094s = (C1094s) this.f20181d;
        int i11 = this.f20180b;
        V v3 = rVar2.c;
        if (gVar == null) {
            return;
        }
        C1081e c1081e = (C1081e) v3;
        com.facebook.imagepipeline.request.b bVar2 = c1081e.f20151a;
        gVar.C();
        c1081e.h(gVar.f6488b.f4187a, "image_format");
        Uri sourceUri = bVar2.getSourceUri();
        gVar.k = sourceUri != null ? sourceUri.toString() : null;
        DownsampleMode downsampleOverride = bVar2.getDownsampleOverride();
        if (downsampleOverride == null) {
            downsampleOverride = c1094s.f20193e;
        }
        boolean zL = AbstractC1079c.l(i3, 16);
        if ((downsampleOverride == DownsampleMode.ALWAYS || (downsampleOverride == DownsampleMode.AUTO && !zL)) && (c1094s.f20194f || !B2.b.c(bVar2.getSourceUri()))) {
            T2.e rotationOptions = bVar2.getRotationOptions();
            kotlin.jvm.internal.h.f(rotationOptions, "getRotationOptions(...)");
            gVar.f6492g = F0.a.u(rotationOptions, bVar2.getResizeOptions(), gVar, i11);
        }
        c1081e.f20159l.f5128u.getClass();
        int i12 = rVar2.f20189i;
        String str = "unknown";
        T2.b bVar3 = rVar2.f20186f;
        W w10 = rVar2.f20185e;
        gVar.C();
        if ((gVar.f6488b != Q2.b.f4175a && AbstractC1079c.b(i3)) || rVar2.f20187g || !Z2.g.B(gVar)) {
            return;
        }
        gVar.C();
        if (kotlin.jvm.internal.h.b(gVar.f6488b, Q2.b.c)) {
            gVar.C();
            long j9 = gVar.f6490e;
            gVar.C();
            if (j9 * ((long) gVar.f6491f) * ((long) p095h3.b.b(bVar3.f4812a)) > 104857600) {
                gVar.C();
                int i13 = gVar.f6490e;
                gVar.C();
                int i14 = gVar.f6491f;
                Bitmap.Config config = bVar3.f4812a;
                StringBuilder sbL = androidx.media3.common.d.l(i13, i14, "Image is too big to attempt decoding: w = ", ", h = ", ", pixel config = ");
                sbL.append(config);
                sbL.append(", max bitmap size = 104857600");
                IllegalStateException illegalStateException = new IllegalStateException(sbL.toString());
                w10.k(v3, "DecodeProducer", illegalStateException, null);
                rVar2.p(illegalStateException);
                return;
            }
            w = w10;
        } else {
            w = w10;
        }
        gVar.C();
        Q2.c cVar = gVar.f6488b;
        kotlin.jvm.internal.h.f(cVar, "getImageFormat(...)");
        String str2 = cVar.f4187a;
        gVar.C();
        int i15 = gVar.f6490e;
        gVar.C();
        String str3 = i15 + "x" + gVar.f6491f;
        String strValueOf = String.valueOf(gVar.f6492g);
        boolean zA = AbstractC1079c.a(i3);
        boolean z10 = zA && !AbstractC1079c.l(i3, 8);
        boolean zL2 = AbstractC1079c.l(i3, 4);
        T2.d resizeOptions = c1081e.f20151a.getResizeOptions();
        if (resizeOptions != null) {
            str = resizeOptions.f4814a + "x" + resizeOptions.f4815b;
        }
        try {
            F f10 = rVar2.f20188h;
            synchronized (f10) {
                j = f10.f20090i - f10.f20089h;
            }
            String string = ((C1081e) v3).f20151a.getSourceUri().toString();
            kotlin.jvm.internal.h.f(string, "toString(...)");
            int iN = (z10 || zL2) ? gVar.n() : rVar2.n(gVar);
            Z2.j jVarO = (z10 || zL2) ? Z2.j.f6497d : rVar2.o();
            w.c(v3, "DecodeProducer");
            try {
                try {
                    kotlin.jvm.internal.h.d(jVarO);
                    try {
                        try {
                            try {
                                Z2.b bVarH = rVar2.j.c.h(gVar, iN, jVarO, rVar2.f20186f);
                                try {
                                    if (gVar.f6492g != 1) {
                                        i10 = i3 | 16;
                                        jVar2 = jVarO;
                                    } else {
                                        jVar2 = jVarO;
                                        i10 = i3;
                                    }
                                    w.i(v3, "DecodeProducer", rVar2.m(bVarH, j, jVar2, zA, str2, str3, str, strValueOf));
                                    rVar2.s(gVar, bVarH, i12);
                                    rVar2.q(bVarH, i10);
                                    gVar.close();
                                } catch (Exception e10) {
                                    e = e10;
                                    Z2.j jVar3 = jVarO;
                                    bVar = bVarH;
                                    W w11 = w;
                                    jVar = jVar3;
                                    str = str;
                                    w3 = w11;
                                    rVar = rVar2;
                                    j3 = j;
                                    kotlin.jvm.internal.h.d(jVar);
                                    r rVar3 = rVar;
                                    w3.k(v3, "DecodeProducer", e, rVar3.m(bVar, j3, jVar, zA, str2, str3, str, strValueOf));
                                    rVar3.p(e);
                                    gVar.close();
                                }
                            } catch (Exception e11) {
                                e = e11;
                                w3 = w;
                                j2 = j;
                                jVar = jVarO;
                                rVar = rVar2;
                                j3 = j2;
                                bVar = null;
                                kotlin.jvm.internal.h.d(jVar);
                                r rVar4 = rVar;
                                w3.k(v3, "DecodeProducer", e, rVar4.m(bVar, j3, jVar, zA, str2, str3, str, strValueOf));
                                rVar4.p(e);
                                gVar.close();
                            }
                        } catch (Exception e12) {
                            e = e12;
                            w3 = w;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        w3 = w;
                    }
                } catch (DecodeException e14) {
                    str = str;
                    w3 = w;
                    j2 = j;
                    jVar = jVarO;
                    try {
                        Z2.g encodedImage = e14.getEncodedImage();
                        rVar = rVar2;
                        try {
                            j3 = j2;
                            try {
                                p252u2.a.v(rVar2.f20184d, "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", e14.getMessage(), string, encodedImage.l(), Integer.valueOf(encodedImage.n()));
                                throw e14;
                            } catch (Exception e15) {
                                e = e15;
                                bVar = null;
                                kotlin.jvm.internal.h.d(jVar);
                                r rVar5 = rVar;
                                w3.k(v3, "DecodeProducer", e, rVar5.m(bVar, j3, jVar, zA, str2, str3, str, strValueOf));
                                rVar5.p(e);
                                gVar.close();
                            }
                        } catch (Exception e16) {
                            e = e16;
                            j3 = j2;
                            bVar = null;
                            kotlin.jvm.internal.h.d(jVar);
                            r rVar6 = rVar;
                            w3.k(v3, "DecodeProducer", e, rVar6.m(bVar, j3, jVar, zA, str2, str3, str, strValueOf));
                            rVar6.p(e);
                            gVar.close();
                        }
                    } catch (Exception e17) {
                        e = e17;
                        rVar = rVar2;
                        j3 = j2;
                        bVar = null;
                        kotlin.jvm.internal.h.d(jVar);
                        r rVar7 = rVar;
                        w3.k(v3, "DecodeProducer", e, rVar7.m(bVar, j3, jVar, zA, str2, str3, str, strValueOf));
                        rVar7.p(e);
                        gVar.close();
                    }
                }
            } catch (Exception e18) {
                e = e18;
                w3 = w;
            }
        } catch (Throwable th) {
            gVar.close();
            throw th;
        }
    }

    @Override // C4.j
    public void invoke(Object obj) {
        com.google.android.exoplayer2.U u3 = (com.google.android.exoplayer2.U) this.c;
        com.google.android.exoplayer2.U u5 = (com.google.android.exoplayer2.U) this.f20181d;
        com.google.android.exoplayer2.S s10 = (com.google.android.exoplayer2.S) obj;
        s10.getClass();
        s10.e(this.f20180b, u3, u5);
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public void onCallback(Object obj) {
        switch (this.f20179a) {
            case 2:
                ((IBluetoothEventCallback) obj).onBleServiceDiscovery((BluetoothDevice) this.c, this.f20180b, (List) this.f20181d);
                break;
            default:
                ((OnBtSppListener) obj).onSppConnection((BluetoothDevice) this.c, (UUID) this.f20181d, this.f20180b);
                break;
        }
    }

    public /* synthetic */ C1092p(BluetoothDevice bluetoothDevice, int i3, List list) {
        this.f20179a = 2;
        this.c = bluetoothDevice;
        this.f20180b = i3;
        this.f20181d = list;
    }

    public /* synthetic */ C1092p(Object obj, Object obj2, int i3, int i10) {
        this.f20179a = i10;
        this.c = obj;
        this.f20181d = obj2;
        this.f20180b = i3;
    }
}
