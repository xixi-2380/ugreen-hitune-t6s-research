package com.ugreen.aiaudio.platform.android;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.ugreen.aiaudio.contract.AiAudioRoute;
import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.C1466r0;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.W;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements W, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1466r0 f27246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f27247b;
    public final AudioManager c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AudioAttributes f27248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f27249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile AudioTrack f27251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f27252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f27253i;
    public final AtomicBoolean j;
    public final AtomicLong k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicLong f27254l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile Integer f27255m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f27256n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final o f27257o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final f f27258p;

    public k(Context context, C1466r0 c1466r0, w wVar) {
        int i3;
        kotlin.jvm.internal.h.g(context, "context");
        this.f27246a = c1466r0;
        this.f27247b = wVar;
        Context applicationContext = context.getApplicationContext();
        Object systemService = applicationContext.getSystemService("audio");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        this.c = audioManager;
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        AiAudioRoute route = c1466r0.f27092b;
        kotlin.jvm.internal.h.g(route, "route");
        int i10 = l.f27259a[route.ordinal()];
        if (i10 == 1) {
            i3 = 2;
        } else {
            if (i10 != 2 && i10 != 3 && i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i3 = 11;
        }
        AudioAttributes attributes = builder.setUsage(i3).setContentType(1).build();
        this.f27248d = attributes;
        this.f27249e = 4;
        int minBufferSize = AudioTrack.getMinBufferSize(c1466r0.f27091a, 4, 2);
        if (minBufferSize <= 0) {
            throw new IllegalArgumentException(p167n.B.b(minBufferSize, "Unsupported AudioTrack configuration: ").toString());
        }
        this.f27250f = minBufferSize;
        this.f27252h = new AtomicBoolean(false);
        this.f27253i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.k = new AtomicLong(0L);
        this.f27254l = new AtomicLong(0L);
        this.f27257o = new o(applicationContext);
        kotlin.jvm.internal.h.f(attributes, "attributes");
        this.f27258p = new f(audioManager, attributes, new j(this, 0), new j(this, 1));
    }

    public static void e(String str) {
        Log.i("AiAudioPlayback", "code=AI_AUDIO_PLAYBACK,detail=" + str);
    }

    @Override // com.ugreen.aiaudio.platform.android.B
    public final G a() {
        kotlin.m mVar = kotlin.m.f33901a;
        if (!this.f27252h.compareAndSet(false, true)) {
            return new F(mVar);
        }
        G g3 = g();
        AudioTrack audioTrack = this.f27251g;
        this.f27251g = null;
        if (audioTrack != null) {
            try {
                audioTrack.release();
            } catch (Throwable th) {
                Result.m708constructorimpl(kotlin.f.a(th));
            }
        } else {
            mVar = null;
        }
        Result.m708constructorimpl(mVar);
        this.f27247b.invoke(this);
        return g3;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    public final G b(AudioTrack audioTrack) {
        Object next;
        G e10;
        Object second;
        Object objM708constructorimpl;
        kotlin.m mVar = kotlin.m.f33901a;
        AiAudioRoute route = this.f27246a.f27092b;
        AudioDeviceInfo[] devices = this.c.getDevices(2);
        kotlin.jvm.internal.h.f(devices, "getDevices(...)");
        Iterable outputDevices = kotlin.collections.p.Z(devices);
        kotlin.jvm.internal.h.g(route, "route");
        kotlin.jvm.internal.h.g(outputDevices, "outputDevices");
        if (route == AiAudioRoute.PHONE || route == AiAudioRoute.BLUETOOTH_OUTPUT_ONLY) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : outputDevices) {
                int type = ((AudioDeviceInfo) obj).getType();
                Integer num = 0;
                int i3 = l.f27259a[route.ordinal()];
                if (i3 == 1 || i3 == 2) {
                    num = null;
                } else if (i3 != 3) {
                    if (i3 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (type == 8) {
                        num = 2;
                    } else if (type != 26) {
                        if (type != 27) {
                            num = null;
                        } else {
                            num = 1;
                        }
                    }
                } else if (type != 2) {
                    num = null;
                }
                Pair pair = num != null ? new Pair(Integer.valueOf(num.intValue()), obj) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iIntValue = ((Number) ((Pair) next).getFirst()).intValue();
                    do {
                        Object next2 = it.next();
                        int iIntValue2 = ((Number) ((Pair) next2).getFirst()).intValue();
                        if (iIntValue > iIntValue2) {
                            next = next2;
                            iIntValue = iIntValue2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            Pair pair2 = (Pair) next;
            if (pair2 == null || (second = pair2.getSecond()) == null) {
                e10 = new E(new C1456m("No preferred output device is available for route " + route));
            } else {
                int type2 = ((AudioDeviceInfo) second).getType();
                try {
                    objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(audioTrack.setPreferredDevice((AudioDeviceInfo) second)));
                } catch (Throwable th) {
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                }
                Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                if (thM711exceptionOrNullimpl != null) {
                    String message = thM711exceptionOrNullimpl.getMessage();
                    if (message == null) {
                        message = "Unable to set preferred output device for route " + route;
                    }
                    e10 = new E(new C1456m(message));
                } else if (((Boolean) objM708constructorimpl).booleanValue()) {
                    e10 = new F(Integer.valueOf(type2));
                } else {
                    e10 = new E(new C1456m("Unable to set preferred output device for route " + route));
                }
            }
        } else {
            e10 = new F(null);
        }
        if (e10 instanceof F) {
            F f10 = (F) e10;
            this.f27255m = (Integer) f10.f26982a;
            this.f27256n = false;
            AiAudioRoute aiAudioRoute = this.f27246a.f27092b;
            Integer num2 = (Integer) f10.f26982a;
            e("preferred_device_applied,route=" + aiAudioRoute + ",outputDeviceType=" + (num2 != null ? num2.intValue() : -1) + ",preferredDeviceSet=" + (f10.f26982a != null));
            return new F(mVar);
        }
        if (!(e10 instanceof E)) {
            throw new NoWhenBranchMatchedException();
        }
        this.f27255m = null;
        C1466r0 c1466r0 = this.f27246a;
        AiAudioRoute route2 = c1466r0.f27092b;
        AiAudioRoute aiAudioRoute2 = AiAudioRoute.BLUETOOTH_OUTPUT_ONLY;
        if (route2 == aiAudioRoute2 && c1466r0.f27093d) {
            boolean zB = this.f27257o.b();
            kotlin.jvm.internal.h.g(route2, "route");
            if (route2 == aiAudioRoute2 && zB) {
                this.f27256n = true;
                e("preferred_device_fallback,route=" + this.f27246a.f27092b + ",outputDeviceType=-1,preferredDeviceSet=false,connectedBluetoothFallback=true");
                return new F(mVar);
            }
        }
        this.f27256n = false;
        e("preferred_device_failed,route=" + this.f27246a.f27092b + ",outputDeviceType=-1,preferredDeviceSet=false,errorType=" + ((E) e10).f26980a.getClass().getSimpleName());
        return e10;
    }

    public final G c(long j) {
        Object objM708constructorimpl;
        kotlin.m mVar;
        k kVar = this;
        kotlin.m mVar2 = kotlin.m.f33901a;
        try {
            if (j <= 0) {
                throw new IllegalArgumentException("timeoutMs must be positive");
            }
            try {
                if (kVar.f27252h.get()) {
                    throw new IllegalStateException("AudioPlayback is released");
                }
                long j2 = kVar.k.get();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j3 = jElapsedRealtime + j;
                while (true) {
                    AudioTrack audioTrack = kVar.f27251g;
                    if (audioTrack == null) {
                        throw new IllegalStateException("AudioPlayback is not started");
                    }
                    long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
                    int playState = audioTrack.getPlayState();
                    AudioTimestamp audioTimestamp = new AudioTimestamp();
                    if (audioTrack.getTimestamp(audioTimestamp)) {
                        kVar.f27254l.set(audioTimestamp.framePosition);
                    }
                    long j9 = jElapsedRealtime;
                    long j10 = j3;
                    if (playbackHeadPosition >= j2) {
                        k kVar2 = kVar;
                        mVar = mVar2;
                        AiAudioRoute aiAudioRoute = kVar2.f27246a.f27092b;
                        Integer num = kVar2.f27255m;
                        int iIntValue = num != null ? num.intValue() : -1;
                        e("drain_completed,route=" + aiAudioRoute + ",outputDeviceType=" + iIntValue + ",targetFrames=" + j2 + ",playedFrames=" + playbackHeadPosition + ",timestampFrames=" + kVar2.f27254l.get() + ",playState=" + playState + ",elapsedMs=" + (SystemClock.elapsedRealtime() - j9) + ",timeoutMs=" + j);
                        objM708constructorimpl = Result.m708constructorimpl(mVar);
                        break;
                    }
                    kotlin.m mVar3 = mVar2;
                    if (!kVar.f27253i.get()) {
                        throw new IllegalStateException("AudioPlayback stopped before PCM was drained");
                    }
                    if (SystemClock.elapsedRealtime() >= j10) {
                        AiAudioRoute aiAudioRoute2 = kVar.f27246a.f27092b;
                        Integer num2 = kVar.f27255m;
                        int iIntValue2 = num2 != null ? num2.intValue() : -1;
                        e("drain_timeout,route=" + aiAudioRoute2 + ",outputDeviceType=" + iIntValue2 + ",targetFrames=" + j2 + ",playedFrames=" + playbackHeadPosition + ",timestampFrames=" + kVar.f27254l.get() + ",playState=" + playState + ",elapsedMs=" + (SystemClock.elapsedRealtime() - j9) + ",timeoutMs=" + j);
                        throw new IllegalStateException("AudioTrack drain timed out");
                    }
                    SystemClock.sleep(10L);
                    kVar = this;
                    mVar2 = mVar3;
                    jElapsedRealtime = j9;
                    j3 = j10;
                }
            } catch (Throwable th) {
                th = th;
                mVar = mVar2;
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl == null) {
                return new F(mVar);
            }
            String message = thM711exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "Unable to drain AudioTrack";
            }
            return new E(new C1456m(message));
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final AudioTrack d() {
        Object objM708constructorimpl;
        AudioTrack.Builder audioAttributes = new AudioTrack.Builder().setAudioAttributes(this.f27248d);
        AudioFormat.Builder encoding = new AudioFormat.Builder().setEncoding(2);
        C1466r0 c1466r0 = this.f27246a;
        AiAudioRoute aiAudioRoute = c1466r0.f27092b;
        AudioTrack audioTrackBuild = audioAttributes.setAudioFormat(encoding.setSampleRate(c1466r0.f27091a).setChannelMask(this.f27249e).build()).setTransferMode(1).setBufferSizeInBytes(this.f27250f * 2).build();
        kotlin.jvm.internal.h.f(audioTrackBuild, "build(...)");
        if (audioTrackBuild.getState() != 1) {
            throw new IllegalArgumentException("AudioTrack initialization failed");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                objM708constructorimpl = Result.m708constructorimpl(Integer.valueOf(audioTrackBuild.setStartThresholdInFrames(1)));
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl == null) {
                e("start_threshold_applied,route=" + aiAudioRoute + ",requestedFrames=1,appliedFrames=" + ((Number) objM708constructorimpl).intValue());
            } else {
                e("start_threshold_failed,route=" + aiAudioRoute + ",requestedFrames=1,errorType=" + thM711exceptionOrNullimpl.getClass().getSimpleName());
            }
        }
        return audioTrackBuild;
    }

    public final G f() {
        Object objM708constructorimpl;
        Object objM708constructorimpl2;
        int iIntValue;
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            if (this.f27252h.get()) {
                throw new IllegalStateException("AudioPlayback is released");
            }
            boolean z10 = true;
            if (!this.f27253i.compareAndSet(false, true)) {
                AiAudioRoute aiAudioRoute = this.f27246a.f27092b;
                Integer num = this.f27255m;
                iIntValue = num != null ? num.intValue() : -1;
                if (this.f27255m == null) {
                    z10 = false;
                }
                e("start_reused,route=" + aiAudioRoute + ",outputDeviceType=" + iIntValue + ",preferredDeviceSet=" + z10 + ",connectedBluetoothFallback=" + this.f27256n + ",reusedTrack=true,coldStart=false");
                return new F(mVar);
            }
            G gA = this.f27257o.a(this.f27246a.f27092b);
            if (!(gA instanceof F)) {
                throw new IllegalStateException(((E) gA).f26980a.getMessage().toString());
            }
            G gB = this.f27258p.b();
            if (gB instanceof E) {
                C1466r0 c1466r0 = this.f27246a;
                e("focus_denied,route=" + c1466r0.f27092b + ",required=" + c1466r0.c + ",errorType=" + ((E) gB).f26980a.getClass().getSimpleName());
                if (this.f27246a.c) {
                    throw new IllegalStateException(((E) gB).f26980a.getMessage().toString());
                }
            }
            AudioTrack audioTrackD = this.f27251g;
            if (audioTrackD == null) {
                audioTrackD = d();
                this.f27251g = audioTrackD;
            }
            G gB2 = b(audioTrackD);
            if (!(gB2 instanceof F)) {
                throw new IllegalStateException(((E) gB2).f26980a.getMessage().toString());
            }
            if (audioTrackD.getPlayState() != 3) {
                audioTrackD.play();
            }
            AiAudioRoute aiAudioRoute2 = this.f27246a.f27092b;
            Integer num2 = this.f27255m;
            iIntValue = num2 != null ? num2.intValue() : -1;
            AiAudioRoute route = this.f27246a.f27092b;
            kotlin.jvm.internal.h.g(route, "route");
            if ((route == AiAudioRoute.PHONE || route == AiAudioRoute.BLUETOOTH_OUTPUT_ONLY) && this.f27255m == null) {
                z10 = false;
            }
            e("start_created,route=" + aiAudioRoute2 + ",outputDeviceType=" + iIntValue + ",preferredDeviceSet=" + z10 + ",connectedBluetoothFallback=" + this.f27256n + ",reusedTrack=false,coldStart=true");
            objM708constructorimpl = Result.m708constructorimpl(mVar);
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl == null) {
                return new F(mVar);
            }
            this.f27253i.set(false);
            AudioTrack audioTrack = this.f27251g;
            if (audioTrack != null) {
                try {
                    audioTrack.release();
                    objM708constructorimpl2 = Result.m708constructorimpl(mVar);
                } catch (Throwable th) {
                    objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(th));
                }
                Result.m707boximpl(objM708constructorimpl2);
            }
            this.f27251g = null;
            this.f27258p.a();
            this.f27257o.c();
            String message = thM711exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "Unable to start AudioTrack";
            }
            return new E(new C1456m(message));
        } catch (Throwable th2) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th2));
        }
    }

    public final G g() {
        Object objM708constructorimpl;
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            if (!this.f27253i.compareAndSet(true, false)) {
                return new F(mVar);
            }
            this.j.set(false);
            AudioTrack audioTrack = this.f27251g;
            if ((audioTrack != null && audioTrack.getPlayState() == 3) || (audioTrack != null && audioTrack.getPlayState() == 2)) {
                audioTrack.stop();
                audioTrack.flush();
            }
            this.k.set(0L);
            G gA = this.f27258p.a();
            if (gA instanceof E) {
                throw new IllegalStateException(((E) gA).f26980a.getMessage().toString());
            }
            G gC = this.f27257o.c();
            if (gC instanceof E) {
                throw new IllegalStateException(((E) gC).f26980a.getMessage().toString());
            }
            objM708constructorimpl = Result.m708constructorimpl(mVar);
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl == null) {
                return new F(mVar);
            }
            String message = thM711exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "Unable to stop AudioTrack";
            }
            return new E(new C1456m(message));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
    }

    public final G h(byte[] bArr) {
        Object objM708constructorimpl;
        try {
            if (this.f27252h.get()) {
                throw new IllegalStateException("AudioPlayback is released");
            }
            if (bArr.length % 2 != 0) {
                throw new IllegalArgumentException("PCM byte count must align to complete frames");
            }
            AudioTrack audioTrack = this.f27251g;
            if (audioTrack == null) {
                throw new IllegalStateException("AudioPlayback is not started");
            }
            int i3 = 0;
            while (i3 < bArr.length) {
                int iWrite = audioTrack.write(bArr, i3, bArr.length - i3, 0);
                if (iWrite <= 0) {
                    throw new IllegalStateException(("AudioTrack write failed: " + iWrite).toString());
                }
                i3 += iWrite;
            }
            this.k.addAndGet(((long) i3) / ((long) 2));
            objM708constructorimpl = Result.m708constructorimpl(Integer.valueOf(i3));
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl == null) {
                return new F(Integer.valueOf(((Number) objM708constructorimpl).intValue()));
            }
            String message = thM711exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "Unable to write AudioTrack";
            }
            return new E(new C1456m(message));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
    }
}
