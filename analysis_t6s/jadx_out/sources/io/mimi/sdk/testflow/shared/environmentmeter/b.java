package io.mimi.sdk.testflow.shared.environmentmeter;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.util.Log;
import androidx.p011lifecycle.N;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.coroutines.h;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.internal.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f32136b;
    public final h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N f32137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N f32138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N f32139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f32140g;

    static {
        k.f33897a.h(new PropertyReference1Impl(b.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0));
    }

    public b(Context context, f fVar) {
        Zc.e eVar = L.f35054a;
        kotlinx.coroutines.android.d Main = m.f35302a;
        Zc.d IO = L.f35055b;
        Zc.e Default = L.f35054a;
        kotlin.jvm.internal.h.g(Main, "Main");
        kotlin.jvm.internal.h.g(IO, "IO");
        kotlin.jvm.internal.h.g(Default, "Default");
        kotlin.jvm.internal.h.g(context, "context");
        this.f32135a = context;
        this.f32136b = fVar;
        this.c = G2.a.H(D.e(), Main);
        this.f32137d = new N();
        this.f32138e = new N();
        this.f32139f = new N();
        p031c5.e eVar2 = Qa.b.f4319b;
    }

    @Override // kotlinx.coroutines.B
    public final h J() {
        return this.c;
    }

    public final void a() {
        Context context = this.f32135a;
        Object systemService = context.getSystemService("audio");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioDeviceInfo[] devices = ((AudioManager) systemService).getDevices(1);
        kotlin.jvm.internal.h.f(devices, "getDevices(GET_DEVICES_INPUTS)");
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            if (audioDeviceInfo.getType() == 15) {
                this.f32140g = this.f32136b.a(context, Integer.valueOf(audioDeviceInfo.getId()));
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0040: MOVE (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:65), block:B:16:0x003f */
    public final void b(boolean z10) throws Throwable {
        Throwable th;
        AudioRecord audioRecord;
        AudioRecord audioRecord2;
        f fVar = this.f32136b;
        if (fVar.f32151a.c()) {
            return;
        }
        Lazy lazy = io.mimi.sdk.testflow.util.b.f32533a;
        AudioRecord audioRecord3 = null;
        boolean z11 = false;
        try {
            try {
                audioRecord = new AudioRecord(1, com.realsil.sdk.bbpro.equalizer.e.FS_441K, 16, 1, com.realsil.sdk.bbpro.equalizer.e.FS_441K);
                try {
                    if (audioRecord.getState() == 1) {
                        boolean z12 = audioRecord.getRecordingState() == 1;
                        audioRecord.startRecording();
                        if (audioRecord.getRecordingState() != 3) {
                            audioRecord.stop();
                            z12 = false;
                        }
                        audioRecord.stop();
                        z11 = z12;
                    } else {
                        Log.d("HTE", "Could not initialize Audio Record to check for mic availability ");
                    }
                } catch (IllegalArgumentException unused) {
                    Log.d("HTE", "Could not initialize Audio Record to check for mic availability");
                    if (audioRecord != null) {
                    }
                    if (z11) {
                        throw new UnsupportedOperationException("Mic is used by another app, could not start the AmbientMonitor");
                    }
                    if (fVar.f32151a.i()) {
                        D.A(this, null, null, new EnvironmentMeterController$startJob$1(new EnvironmentMeterController$instantlyReading$1(this, null), null), 3);
                        D.A(this, null, null, new EnvironmentMeterController$startJob$1(new EnvironmentMeterController$averageReading$1(this, null), null), 3);
                        if (z10) {
                            fVar.j();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                audioRecord3 = audioRecord2;
                if (audioRecord3 != null) {
                    throw th;
                }
                audioRecord3.release();
                throw th;
            }
        } catch (IllegalArgumentException unused2) {
            audioRecord = null;
        } catch (Throwable th3) {
            th = th3;
            if (audioRecord3 != null) {
                throw th;
            }
            audioRecord3.release();
            throw th;
        }
        audioRecord.release();
        if (z11) {
            throw new UnsupportedOperationException("Mic is used by another app, could not start the AmbientMonitor");
        }
        if (fVar.f32151a.i()) {
            D.A(this, null, null, new EnvironmentMeterController$startJob$1(new EnvironmentMeterController$instantlyReading$1(this, null), null), 3);
            D.A(this, null, null, new EnvironmentMeterController$startJob$1(new EnvironmentMeterController$averageReading$1(this, null), null), 3);
            if (z10) {
                fVar.j();
            }
        }
    }

    public final void c() {
        if (this.f32140g) {
            f fVar = this.f32136b;
            fVar.b();
            fVar.e();
        }
        D.k(this.c);
    }
}
