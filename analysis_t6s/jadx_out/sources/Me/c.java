package Me;

import Ee.n;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.audiofx.NoiseSuppressor;
import com.iflytek.sparkchain.utils.DataUtil;
import com.konovalov.vad.webrtc.Vad;
import com.konovalov.vad.webrtc.VadWebRTC;
import com.konovalov.vad.webrtc.config.FrameSize;
import com.konovalov.vad.webrtc.config.Mode;
import com.konovalov.vad.webrtc.config.SampleRate;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.swmansion.rnscreens.Y;
import com.yalantis.ucrop.view.CropImageView;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static c f3496m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioRecord f3497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3498b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public VadWebRTC f3500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Thread f3501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Y f3502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f3503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AudioManager f3504i;
    public boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f3499d = new byte[0];
    public float j = -15.0f;
    public float k = -60.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final B6.a f3505l = new B6.a(this, 8);

    public static c a() {
        if (f3496m == null) {
            synchronized (c.class) {
                try {
                    if (f3496m == null) {
                        f3496m = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f3496m;
    }

    public final void b(Context context) {
        NoiseSuppressor noiseSuppressorCreate;
        this.f3503h = context;
        if (this.f3504i == null) {
            this.f3504i = (AudioManager) context.getSystemService("audio");
        }
        this.f3504i.startBluetoothSco();
        this.f3504i.setBluetoothScoOn(true);
        this.f3504i.setMode(3);
        this.f3500e = Vad.builder().setSampleRate(SampleRate.SAMPLE_RATE_16K).setFrameSize(FrameSize.FRAME_SIZE_320).setMode(Mode.VERY_AGGRESSIVE).setSilenceDurationMs(850).setSpeechDurationMs(350).build();
        this.f3498b = AudioRecord.getMinBufferSize(16000, 16, 2);
        p169n2.a.b("AudioRecorder", "bufferSize--" + this.f3498b);
        if (T4.c.a(context, "android.permission.RECORD_AUDIO") != 0) {
            p169n2.a.b("AudioRecorder", "startRecording--no Permission");
            return;
        }
        this.f3497a = new AudioRecord(7, 16000, 16, 2, this.f3498b);
        if (NoiseSuppressor.isAvailable() && (noiseSuppressorCreate = NoiseSuppressor.create(this.f3497a.getAudioSessionId())) != null && !noiseSuppressorCreate.getEnabled()) {
            noiseSuppressorCreate.setEnabled(true);
        }
        this.f3503h.registerReceiver(this.f3505l, new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED"));
    }

    public final void c() {
        int i3;
        int i10;
        int i11;
        short s10;
        double d10;
        boolean z10;
        Y y6;
        int i12;
        short s11;
        double d11;
        boolean z11;
        this.f3497a.startRecording();
        byte[] bArr = new byte[this.f3498b];
        this.c = true;
        while (this.c && (i3 = this.f3497a.read(bArr, 0, this.f3498b)) >= 0) {
            ShortBuffer shortBufferAsShortBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
            int iRemaining = shortBufferAsShortBuffer.remaining();
            short[] sArr = new short[iRemaining];
            shortBufferAsShortBuffer.get(sArr);
            int i13 = 0;
            double d12 = 0.0d;
            while (true) {
                i10 = DataUtil.SIZE_64K;
                i11 = 32768;
                s10 = 65535;
                d10 = 32768.0d;
                if (i13 >= iRemaining) {
                    break;
                }
                int i14 = sArr[i13] & 65535;
                if (i14 >= 32768) {
                    i14 -= DataUtil.SIZE_64K;
                }
                double d13 = ((double) i14) / 32768.0d;
                d12 += d13 * d13;
                i13++;
            }
            float f10 = 20.0f;
            float fLog10 = (((float) Math.log10(Math.max((float) Math.sqrt(d12 / ((double) iRemaining)), 1.0E-6f))) * 20.0f * 0.05f) + (this.k * 0.95f);
            this.k = fLog10;
            this.j = Math.max(-15.0f, Math.min(fLog10 + 6.0f, CropImageView.DEFAULT_ASPECT_RATIO));
            int i15 = i3 / 640;
            int i16 = 0;
            while (true) {
                if (i16 >= i15) {
                    z10 = false;
                    break;
                }
                int i17 = i16 * 640;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i17, i17 + 640);
                float f11 = f10;
                ShortBuffer shortBufferAsShortBuffer2 = ByteBuffer.wrap(bArrCopyOfRange).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
                int iRemaining2 = shortBufferAsShortBuffer2.remaining();
                short[] sArr2 = new short[iRemaining2];
                shortBufferAsShortBuffer2.get(sArr2);
                int i18 = 0;
                while (true) {
                    if (i18 >= iRemaining2) {
                        i12 = i10;
                        s11 = s10;
                        d11 = d10;
                        z11 = false;
                        break;
                    }
                    i12 = i10;
                    int iMin = Math.min(iRemaining2 - i18, 320);
                    s11 = s10;
                    int i19 = i18 + iMin;
                    short[] sArrCopyOfRange = Arrays.copyOfRange(sArr2, i18, i19);
                    if (iMin < 320) {
                        sArrCopyOfRange = Arrays.copyOf(sArrCopyOfRange, 320);
                        Arrays.fill(sArrCopyOfRange, iMin, 320, (short) 0);
                    }
                    int length = sArrCopyOfRange.length;
                    int i20 = 0;
                    double d14 = 0.0d;
                    while (i20 < length) {
                        double d15 = d10;
                        int i21 = sArrCopyOfRange[i20] & s11;
                        if (i21 >= i11) {
                            i21 -= i12;
                        }
                        double d16 = ((double) i21) / d15;
                        d14 = (d16 * d16) + d14;
                        i20++;
                        i19 = i19;
                        d10 = d15;
                        i11 = 32768;
                    }
                    int i22 = i19;
                    d11 = d10;
                    if (((float) Math.log10(Math.max((float) Math.sqrt(d14 / ((double) sArrCopyOfRange.length)), 1.0E-6f))) * f11 >= this.j) {
                        z11 = true;
                        break;
                    }
                    i10 = i12;
                    s10 = s11;
                    i18 = i22;
                    d10 = d11;
                    i11 = 32768;
                }
                boolean zIsSpeech = this.f3500e.isSpeech(bArrCopyOfRange);
                if (z11 && zIsSpeech) {
                    z10 = true;
                    break;
                }
                i16++;
                f10 = f11;
                i10 = i12;
                s10 = s11;
                d10 = d11;
                i11 = 32768;
            }
            byte[] bArrI = p078fc.b.i(this.f3499d, bArr);
            this.f3499d = bArrI;
            if (bArrI.length > 2048 && (y6 = this.f3502g) != null) {
                p082g1.b bVar = (p082g1.b) y6.f26121b;
                if (z10) {
                    if (!bVar.f30458d) {
                        bVar.f30458d = true;
                        bVar.f30459e++;
                        n.a().c(bVar.f30459e, "raw", "raw", 0, 0);
                    }
                    bVar.f30461g.removeMessages(103);
                    bVar.f30461g.sendEmptyMessageDelayed(103, 1000L);
                    bVar.f30461g.removeMessages(104);
                    bVar.f30461g.sendEmptyMessageDelayed(104, OkHttpUtils.DEFAULT_MILLISECONDS);
                }
                if (bVar.f30458d) {
                    n.a().g(bArrI);
                }
                this.f3499d = new byte[0];
            }
        }
    }

    public final void d() {
        AudioRecord audioRecord;
        p169n2.a.b("AudioRecorder", "stopRecording--");
        Thread thread = this.f3501f;
        if (thread != null) {
            thread.interrupt();
            this.f3501f = null;
        }
        if (this.c && (audioRecord = this.f3497a) != null) {
            this.c = false;
            audioRecord.stop();
            this.f3497a.release();
            this.f3497a = null;
        }
        AudioManager audioManager = this.f3504i;
        if (audioManager != null) {
            audioManager.stopBluetoothSco();
            this.f3504i.setBluetoothScoOn(false);
            this.f3504i.setMode(0);
        }
        try {
            this.f3503h.unregisterReceiver(this.f3505l);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
