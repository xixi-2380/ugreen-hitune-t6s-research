package com.ugreen.aiaudio.platform.android;

import android.content.Context;
import android.media.AudioRecord;
import android.os.PowerManager;
import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.U;
import com.ugreen.aiaudio.contract.Y;
import com.yalantis.ucrop.view.CropImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.C2072d;
import kotlinx.coroutines.flow.G0;
import kotlinx.coroutines.flow.L0;
import kotlinx.coroutines.flow.U0;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements U, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y f27213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f27214b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AudioRecord f27215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f27216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.channels.c f27217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2072d f27218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final L0 f27219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final L0 f27220i;
    public final U0 j;
    public final G0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f27221l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f27222m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public x0 f27223n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final o f27224o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final PowerManager.WakeLock f27225p;

    public d(Context context, Y y6, w wVar) {
        int i3;
        kotlin.jvm.internal.h.g(context, "context");
        this.f27213a = y6;
        this.f27214b = wVar;
        Context appContext = context.getApplicationContext();
        int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
        if (minBufferSize <= 0) {
            throw new IllegalArgumentException(p167n.B.b(minBufferSize, "Unsupported AudioRecord configuration: ").toString());
        }
        int iMax = Math.max(minBufferSize, 320);
        this.c = iMax;
        int i10 = AbstractC1482c.f27212a[y6.c.ordinal()];
        if (i10 == 1) {
            i3 = 6;
        } else if (i10 == 2) {
            i3 = 7;
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i3 = 1;
        }
        int i11 = iMax * 4;
        AudioRecord audioRecord = new AudioRecord(i3, 16000, 16, 2, i11);
        if (audioRecord.getState() != 1) {
            audioRecord.release();
            if (i3 == 1) {
                throw new IllegalStateException("AudioRecord initialization failed");
            }
            audioRecord = new AudioRecord(1, 16000, 16, 2, i11);
            if (audioRecord.getState() != 1) {
                audioRecord.release();
                throw new IllegalArgumentException("Fallback MIC AudioRecord initialization failed");
            }
        }
        this.f27215d = audioRecord;
        this.f27216e = D.c(G2.a.H(L.f35055b, D.e()));
        kotlinx.coroutines.channels.c cVarA = kotlinx.coroutines.channels.l.a(32, 6, null);
        this.f27217f = cVarA;
        this.f27218g = AbstractC2086k.q(cVarA);
        L0 l0B = AbstractC2086k.b(0, 8, null, 5);
        this.f27219h = l0B;
        this.f27220i = l0B;
        U0 u0C = AbstractC2086k.c(0);
        this.j = u0C;
        this.k = new G0(u0C);
        this.f27221l = new AtomicBoolean(false);
        this.f27222m = new AtomicBoolean(false);
        kotlin.jvm.internal.h.f(appContext, "appContext");
        this.f27224o = new o(appContext);
        Object systemService = appContext.getSystemService("power");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        this.f27225p = ((PowerManager) systemService).newWakeLock(1, "ugreen-audio:ai-capture");
    }

    @Override // com.ugreen.aiaudio.platform.android.B
    public final G a() {
        boolean zCompareAndSet = this.f27222m.compareAndSet(false, true);
        kotlin.m mVar = kotlin.m.f33901a;
        if (!zCompareAndSet) {
            return new F(mVar);
        }
        G gC = c();
        try {
            this.f27215d.release();
            Result.m708constructorimpl(mVar);
        } catch (Throwable th) {
            Result.m708constructorimpl(kotlin.f.a(th));
        }
        D.i(this.f27216e, null);
        this.f27217f.q(null);
        this.f27214b.invoke(this);
        return gC;
    }

    public final G b() {
        Object objM708constructorimpl;
        o oVar = this.f27224o;
        Y y6 = this.f27213a;
        float f10 = y6.f27040b;
        AtomicBoolean atomicBoolean = this.f27221l;
        AudioRecord audioRecord = this.f27215d;
        PowerManager.WakeLock wakeLock = this.f27225p;
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            if (this.f27222m.get()) {
                throw new IllegalStateException("AudioCapture is released");
            }
            if (!atomicBoolean.compareAndSet(false, true)) {
                return new F(mVar);
            }
            if (Math.abs(f10) > Float.MAX_VALUE || f10 <= CropImageView.DEFAULT_ASPECT_RATIO) {
                throw new IllegalArgumentException("digitalGain must be finite and positive");
            }
            G gA = oVar.a(y6.f27039a);
            if (!(gA instanceof F)) {
                throw new IllegalStateException(((E) gA).f26980a.getMessage().toString());
            }
            if (!wakeLock.isHeld()) {
                wakeLock.acquire();
            }
            audioRecord.startRecording();
            if (audioRecord.getRecordingState() != 3) {
                throw new IllegalStateException("AudioRecord did not start");
            }
            this.f27223n = D.A(this.f27216e, null, null, new AndroidAudioCapture$start$1$7(this, null), 3);
            objM708constructorimpl = Result.m708constructorimpl(mVar);
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl == null) {
                return new F(mVar);
            }
            atomicBoolean.set(false);
            try {
                if (audioRecord.getRecordingState() == 3) {
                    audioRecord.stop();
                }
                Result.m708constructorimpl(mVar);
            } catch (Throwable th) {
                Result.m708constructorimpl(kotlin.f.a(th));
            }
            try {
                if (wakeLock.isHeld()) {
                    wakeLock.release();
                }
                Result.m708constructorimpl(mVar);
            } catch (Throwable th2) {
                Result.m708constructorimpl(kotlin.f.a(th2));
            }
            oVar.c();
            String message = thM711exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "Unable to start AudioRecord";
            }
            return new E(new C1456m(message));
        } catch (Throwable th3) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th3));
        }
    }

    public final G c() {
        Object objM708constructorimpl;
        PowerManager.WakeLock wakeLock = this.f27225p;
        AudioRecord audioRecord = this.f27215d;
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            if (!this.f27221l.compareAndSet(true, false)) {
                return new F(mVar);
            }
            if (audioRecord.getRecordingState() == 3) {
                audioRecord.stop();
            }
            x0 x0Var = this.f27223n;
            if (x0Var != null) {
                x0Var.a(null);
            }
            this.f27223n = null;
            if (wakeLock.isHeld()) {
                wakeLock.release();
            }
            objM708constructorimpl = Result.m708constructorimpl(this.f27224o.c());
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl == null) {
                return new F(mVar);
            }
            String message = thM711exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "Unable to stop AudioRecord";
            }
            return new E(new C1456m(message));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
    }
}
