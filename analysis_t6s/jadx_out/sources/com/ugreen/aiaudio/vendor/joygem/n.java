package com.ugreen.aiaudio.vendor.joygem;

import com.ugreen.aiaudio.contract.AiAudioRoute;
import com.ugreen.aiaudio.contract.C1466r0;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.W;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D1.e f27314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AiAudioRoute f27315b;
    public final Function1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f27317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f27318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.ugreen.aiaudio.platform.android.k f27319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27320h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f27321i;

    public n(D1.e audioRuntime, AiAudioRoute route, Function1 function1, boolean z10, boolean z11) {
        kotlin.jvm.internal.h.g(audioRuntime, "audioRuntime");
        kotlin.jvm.internal.h.g(route, "route");
        this.f27314a = audioRuntime;
        this.f27315b = route;
        this.c = function1;
        this.f27316d = z10;
        this.f27317e = z11;
        this.f27318f = new Object();
    }

    public final void a() {
        synchronized (this.f27318f) {
            try {
                if (!this.f27321i) {
                    this.f27321i = true;
                    com.ugreen.aiaudio.platform.android.k kVar = this.f27319g;
                    if (kVar != null) {
                        kVar.g();
                    }
                    com.ugreen.aiaudio.platform.android.k kVar2 = this.f27319g;
                    if (kVar2 != null) {
                        kVar2.a();
                    }
                    this.f27319g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0077 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:4:0x0003, B:6:0x0007, B:9:0x000c, B:11:0x0012, B:32:0x0073, B:34:0x0077, B:36:0x007f, B:38:0x0083, B:39:0x0086, B:41:0x008a, B:42:0x008d, B:17:0x001c, B:18:0x001f, B:20:0x0023, B:21:0x0026, B:25:0x0034, B:27:0x0045, B:28:0x004f, B:30:0x005f, B:31:0x006f), top: B:47:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007f A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:4:0x0003, B:6:0x0007, B:9:0x000c, B:11:0x0012, B:32:0x0073, B:34:0x0077, B:36:0x007f, B:38:0x0083, B:39:0x0086, B:41:0x008a, B:42:0x008d, B:17:0x001c, B:18:0x001f, B:20:0x0023, B:21:0x0026, B:25:0x0034, B:27:0x0045, B:28:0x004f, B:30:0x005f, B:31:0x006f), top: B:47:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0083 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:4:0x0003, B:6:0x0007, B:9:0x000c, B:11:0x0012, B:32:0x0073, B:34:0x0077, B:36:0x007f, B:38:0x0083, B:39:0x0086, B:41:0x008a, B:42:0x008d, B:17:0x001c, B:18:0x001f, B:20:0x0023, B:21:0x0026, B:25:0x0034, B:27:0x0045, B:28:0x004f, B:30:0x005f, B:31:0x006f), top: B:47:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x008a A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:4:0x0003, B:6:0x0007, B:9:0x000c, B:11:0x0012, B:32:0x0073, B:34:0x0077, B:36:0x007f, B:38:0x0083, B:39:0x0086, B:41:0x008a, B:42:0x008d, B:17:0x001c, B:18:0x001f, B:20:0x0023, B:21:0x0026, B:25:0x0034, B:27:0x0045, B:28:0x004f, B:30:0x005f, B:31:0x006f), top: B:47:0x0003 }] */
    public final void b(int i3, byte[] bArr) {
        com.ugreen.aiaudio.platform.android.k kVar;
        G gH;
        com.ugreen.aiaudio.platform.android.k kVar2;
        com.ugreen.aiaudio.platform.android.k kVar3;
        synchronized (this.f27318f) {
            try {
                if (!this.f27321i && bArr.length != 0) {
                    com.ugreen.aiaudio.platform.android.k kVar4 = this.f27319g;
                    if (kVar4 == null || this.f27320h != i3) {
                        if (kVar4 != null) {
                            kVar4.g();
                        }
                        com.ugreen.aiaudio.platform.android.k kVar5 = this.f27319g;
                        if (kVar5 != null) {
                            kVar5.a();
                        }
                        this.f27319g = null;
                        this.f27320h = 0;
                        D1.e eVar = this.f27314a;
                        int i10 = 8000;
                        if (i3 >= 8000) {
                            i10 = i3;
                        }
                        G gJ = eVar.J(new C1466r0(i10, this.f27315b, this.f27316d, this.f27317e));
                        if (gJ instanceof E) {
                            this.c.invoke(((E) gJ).f26980a);
                        } else {
                            com.ugreen.aiaudio.platform.android.k kVar6 = (com.ugreen.aiaudio.platform.android.k) ((W) ((F) gJ).f26982a);
                            G gF = kVar6.f();
                            if (gF instanceof E) {
                                kVar6.g();
                                kVar6.a();
                                this.c.invoke(((E) gF).f26980a);
                            } else {
                                this.f27319g = kVar6;
                                this.f27320h = i3;
                                kVar = this.f27319g;
                                if (kVar != null) {
                                    gH = kVar.h(bArr);
                                    if (gH instanceof E) {
                                        kVar2 = this.f27319g;
                                        if (kVar2 != null) {
                                            kVar2.g();
                                        }
                                        kVar3 = this.f27319g;
                                        if (kVar3 != null) {
                                            kVar3.a();
                                        }
                                        this.f27319g = null;
                                        this.f27320h = 0;
                                        this.c.invoke(((E) gH).f26980a);
                                    }
                                }
                            }
                        }
                    } else {
                        kVar = this.f27319g;
                        if (kVar != null) {
                            gH = kVar.h(bArr);
                            if (gH instanceof E) {
                                kVar2 = this.f27319g;
                                if (kVar2 != null) {
                                    kVar2.g();
                                }
                                kVar3 = this.f27319g;
                                if (kVar3 != null) {
                                    kVar3.a();
                                }
                                this.f27319g = null;
                                this.f27320h = 0;
                                this.c.invoke(((E) gH).f26980a);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
