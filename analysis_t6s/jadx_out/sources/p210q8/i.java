package p210q8;

import K8.a;
import M8.k;
import Nb.AbstractC0241a;
import Nb.y;
import Ne.b;
import Ne.d;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.swmansion.rnscreens.Y;
import com.topstep.fitcloud.sdk.exception.FcDfuException;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuMode;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuState;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuType;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$SilentMode;
import com.topstep.wearkit.base.download.c;
import com.topstep.wearkit.base.download.f;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import io.reactivex.rxjava3.internal.operators.single.g;
import io.reactivex.rxjava3.internal.schedulers.n;
import java.io.File;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.h;
import okhttp3.OkHttpClient;
import p034c8.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f37447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f37448b;
    public final e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f37449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f37450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.rxjava3.subjects.c f37451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r f37452g;

    public i(Application context, a bluetoothHelper, e connector, File file) {
        h.g(context, "context");
        h.g(bluetoothHelper, "bluetoothHelper");
        h.g(connector, "connector");
        this.f37447a = context;
        this.f37448b = bluetoothHelper;
        this.c = connector;
        this.f37449d = file;
        this.f37450e = null;
        this.f37451f = new io.reactivex.rxjava3.subjects.c(new b(FcDfuManager$DfuState.NONE, -1));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0119  */
    /* JADX WARN: Code duplicated, block: B:48:0x0140  */
    /* JADX WARN: Code duplicated, block: B:50:0x0151  */
    public static AbstractC0241a b(i iVar, FcDfuManager$DfuType dfuType, Uri uri, byte b10) {
        boolean zC;
        boolean z10;
        FcDfuManager$DfuMode fcDfuManager$DfuMode;
        c cVar;
        y yVarD;
        File file;
        c fVar;
        FcDfuManager$SilentMode silentMode = FcDfuManager$SilentMode.DEFAULT;
        iVar.getClass();
        h.g(dfuType, "dfuType");
        h.g(uri, "uri");
        h.g(silentMode, "silentMode");
        b bVar = d.f3853a;
        bVar.o("Fc#DfuManager");
        StringBuilder sb2 = new StringBuilder("start dfuType:");
        sb2.append(dfuType);
        sb2.append(" uri:");
        sb2.append(uri);
        sb2.append(" binFlag:");
        sb2.append((int) b10);
        sb2.append(" downloadEveryTime:");
        int i3 = 1;
        sb2.append(true);
        int i10 = 0;
        bVar.e(sb2.toString(), new Object[0]);
        k kVar = (k) iVar.f37448b;
        int i11 = 2;
        if (kVar.f3457b == null) {
            return new io.reactivex.rxjava3.internal.operators.completable.c(p021b8.c.a(FcDfuException.Companion, 1), i11);
        }
        if (!kVar.a()) {
            return new io.reactivex.rxjava3.internal.operators.completable.c(p021b8.c.a(FcDfuException.Companion, 2), i11);
        }
        p292y8.a aVar = iVar.c.f14165h.f37667d;
        boolean zC2 = aVar.c(534);
        boolean zC3 = aVar.c(542);
        bVar.o("Fc#DfuManager");
        bVar.e("isSupportFeature PLATFORM_OTA = " + zC2 + ", otaNoDisconnect = " + zC3, new Object[0]);
        if (!zC2) {
            int i12 = c.f37432a[aVar.b().ordinal()];
            if (i12 != 1 && i12 != 2) {
                if (i12 != 3) {
                    return new io.reactivex.rxjava3.internal.operators.completable.c(p021b8.c.c(FcDfuException.Companion, 4, null, 6), i11);
                }
                try {
                    Class.forName("no.nordicsemi.android.dfu.DfuBaseService");
                    if (dfuType != FcDfuManager$DfuType.GAME && dfuType != FcDfuManager$DfuType.SPORT) {
                        fcDfuManager$DfuMode = FcDfuManager$DfuMode.MODE_6621;
                    }
                } catch (Exception e10) {
                    d.f3853a.m(e10);
                }
                return new io.reactivex.rxjava3.internal.operators.completable.c(p021b8.c.c(FcDfuException.Companion, 4, null, 6), i11);
            }
            Context context = iVar.f37447a;
            h.g(context, "context");
            try {
                J.c.b(context);
                p195p6.a.c = true;
                p195p6.a.f37125d = true;
                F6.b.f1716a = "OTA";
                F6.b.f1717b = true;
                F6.b.c = 1;
                p000a.a.P(context, true);
                FcDfuManager$DfuMode fcDfuManager$DfuMode2 = FcDfuManager$DfuMode.MODE_8762C;
                if (silentMode == FcDfuManager$SilentMode.TRUE) {
                    zC = true;
                } else if (silentMode == FcDfuManager$SilentMode.FALSE) {
                    zC = false;
                } else if (dfuType == FcDfuManager$DfuType.FIRMWARE) {
                    zC = aVar.c(16);
                } else {
                    zC = true;
                }
                z10 = zC;
                fcDfuManager$DfuMode = fcDfuManager$DfuMode2;
            } catch (Exception e11) {
                d.f3853a.m(e11);
                return new io.reactivex.rxjava3.internal.operators.completable.c(p021b8.c.c(FcDfuException.Companion, 4, null, 6), i11);
            }
            iVar.a(fcDfuManager$DfuMode);
            if (!h.b(uri.getScheme(), "http") || h.b(uri.getScheme(), "https")) {
                iVar.f37451f.onNext(new b(FcDfuManager$DfuState.DOWNLOAD_FILE, -1));
                cVar = iVar.f37450e;
                if (cVar == null) {
                    file = iVar.f37449d;
                    try {
                        OkHttpClient.Companion companion = OkHttpClient.INSTANCE;
                        fVar = new com.topstep.wearkit.base.download.d(file);
                    } catch (Exception unused) {
                        fVar = new f(file);
                        d.f3853a.e("Init URLConnectionDownloader", new Object[0]);
                    }
                    cVar = fVar;
                    iVar.f37450e = cVar;
                }
                String string = uri.toString();
                h.f(string, "uri.toString()");
                yVarD = new O8.e(new C1891z(new O8.d(new C1869c(new com.bumptech.glide.load.resource.bitmap.y(12, string, cVar), 1), i10), new Y(iVar, 23), 0), i11).d(e.c);
            } else {
                yVarD = y.c(uri);
            }
            io.reactivex.rxjava3.internal.operators.single.d dVar = new io.reactivex.rxjava3.internal.operators.single.d(new io.reactivex.rxjava3.internal.operators.single.d(yVarD, new f(iVar, fcDfuManager$DfuMode, dfuType, b10), i10), new E8.e(iVar, fcDfuManager$DfuMode, dfuType), i10);
            n nVar = io.reactivex.rxjava3.schedulers.e.c;
            Objects.requireNonNull(nVar, "scheduler is null");
            io.reactivex.rxjava3.internal.operators.single.e eVar = new io.reactivex.rxjava3.internal.operators.single.e(new g(new g(dVar, nVar, 1), Mb.b.a(), 0), new h(iVar, fcDfuManager$DfuMode, z10, zC2, zC3));
            a aVar2 = new a(iVar, i10);
            p183o6.a aVar3 = io.reactivex.rxjava3.internal.functions.c.f32733d;
            return new io.reactivex.rxjava3.internal.operators.completable.h(eVar, aVar3, aVar3, io.reactivex.rxjava3.internal.functions.c.c, aVar2).d(new com.ugreen.unisdk.h6magic.custom.ota.e(iVar, 20)).c(new a(iVar, i3));
        }
        fcDfuManager$DfuMode = FcDfuManager$DfuMode.MODE_TP_OTA;
        z10 = false;
        iVar.a(fcDfuManager$DfuMode);
        if (h.b(uri.getScheme(), "http")) {
            iVar.f37451f.onNext(new b(FcDfuManager$DfuState.DOWNLOAD_FILE, -1));
            cVar = iVar.f37450e;
            if (cVar == null) {
                file = iVar.f37449d;
                OkHttpClient.Companion companion2 = OkHttpClient.INSTANCE;
                fVar = new com.topstep.wearkit.base.download.d(file);
                cVar = fVar;
                iVar.f37450e = cVar;
            }
            String string2 = uri.toString();
            h.f(string2, "uri.toString()");
            yVarD = new O8.e(new C1891z(new O8.d(new C1869c(new com.bumptech.glide.load.resource.bitmap.y(12, string2, cVar), 1), i10), new Y(iVar, 23), 0), i11).d(e.c);
        } else {
            iVar.f37451f.onNext(new b(FcDfuManager$DfuState.DOWNLOAD_FILE, -1));
            cVar = iVar.f37450e;
            if (cVar == null) {
                file = iVar.f37449d;
                OkHttpClient.Companion companion3 = OkHttpClient.INSTANCE;
                fVar = new com.topstep.wearkit.base.download.d(file);
                cVar = fVar;
                iVar.f37450e = cVar;
            }
            String string3 = uri.toString();
            h.f(string3, "uri.toString()");
            yVarD = new O8.e(new C1891z(new O8.d(new C1869c(new com.bumptech.glide.load.resource.bitmap.y(12, string3, cVar), 1), i10), new Y(iVar, 23), 0), i11).d(e.c);
        }
        io.reactivex.rxjava3.internal.operators.single.d dVar2 = new io.reactivex.rxjava3.internal.operators.single.d(new io.reactivex.rxjava3.internal.operators.single.d(yVarD, new f(iVar, fcDfuManager$DfuMode, dfuType, b10), i10), new E8.e(iVar, fcDfuManager$DfuMode, dfuType), i10);
        n nVar2 = io.reactivex.rxjava3.schedulers.e.c;
        Objects.requireNonNull(nVar2, "scheduler is null");
        io.reactivex.rxjava3.internal.operators.single.e eVar2 = new io.reactivex.rxjava3.internal.operators.single.e(new g(new g(dVar2, nVar2, 1), Mb.b.a(), 0), new h(iVar, fcDfuManager$DfuMode, z10, zC2, zC3));
        a aVar4 = new a(iVar, i10);
        p183o6.a aVar5 = io.reactivex.rxjava3.internal.functions.c.f32733d;
        return new io.reactivex.rxjava3.internal.operators.completable.h(eVar2, aVar5, aVar5, io.reactivex.rxjava3.internal.functions.c.c, aVar4).d(new com.ugreen.unisdk.h6magic.custom.ota.e(iVar, 20)).c(new a(iVar, i3));
    }

    public final r a(FcDfuManager$DfuMode fcDfuManager$DfuMode) {
        r rVar = this.f37452g;
        int i3 = c.f37433b[fcDfuManager$DfuMode.ordinal()];
        Context context = this.f37447a;
        if (i3 == 1) {
            if (rVar instanceof q) {
                return (q) rVar;
            }
            if (rVar != null) {
                rVar.release();
            }
            q qVar = new q(context);
            this.f37452g = qVar;
            return qVar;
        }
        if (i3 == 2) {
            if (rVar instanceof p) {
                return (p) rVar;
            }
            if (rVar != null) {
                rVar.release();
            }
            p pVar = new p(context);
            this.f37452g = pVar;
            return pVar;
        }
        if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (rVar instanceof F8.h) {
            return (F8.h) rVar;
        }
        if (rVar != null) {
            rVar.release();
        }
        F8.h hVar = new F8.h(context, this.c);
        this.f37452g = hVar;
        return hVar;
    }

    public final void finalize() {
        b bVar = d.f3853a;
        bVar.o("Fc#DfuManager");
        bVar.e("finalize %d", Integer.valueOf(hashCode()));
    }
}
