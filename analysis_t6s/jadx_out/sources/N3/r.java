package N3;

import C4.AbstractC0166a;
import C4.G;
import android.media.AudioAttributes;
import android.media.AudioTrack;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.audio.AudioSink$InitializationException;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.tencent.bugly.BuglyStrategy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1155y f3644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3645b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f[] f3651i;

    public r(C1155y c1155y, int i3, int i10, int i11, int i12, int i13, int i14, boolean z10, f[] fVarArr) {
        int iG;
        this.f3644a = c1155y;
        this.f3645b = i3;
        this.c = i10;
        this.f3646d = i11;
        this.f3647e = i12;
        this.f3648f = i13;
        this.f3649g = i14;
        this.f3651i = fVarArr;
        if (i10 == 0) {
            float f10 = z10 ? 8.0f : 1.0f;
            int minBufferSize = AudioTrack.getMinBufferSize(i12, i13, i14);
            AbstractC0166a.i(minBufferSize != -2);
            iG = G.g(minBufferSize * 4, ((int) ((250000 * ((long) i12)) / 1000000)) * i11, Math.max(minBufferSize, ((int) ((750000 * ((long) i12)) / 1000000)) * i11));
            if (f10 != 1.0f) {
                iG = Math.round(iG * f10);
            }
        } else if (i10 == 1) {
            iG = c(50000000L);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException();
            }
            iG = c(250000L);
        }
        this.f3650h = iG;
    }

    public final AudioTrack a(boolean z10, C0237b c0237b, int i3) {
        int i10 = this.c;
        try {
            AudioTrack audioTrackB = b(z10, c0237b, i3);
            int state = audioTrackB.getState();
            if (state == 1) {
                return audioTrackB;
            }
            try {
                audioTrackB.release();
            } catch (Exception unused) {
            }
            throw new AudioSink$InitializationException(state, this.f3647e, this.f3648f, this.f3650h, this.f3644a, i10 == 1, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e10) {
            throw new AudioSink$InitializationException(0, this.f3647e, this.f3648f, this.f3650h, this.f3644a, i10 == 1, e10);
        }
    }

    public final AudioTrack b(boolean z10, C0237b c0237b, int i3) {
        int i10 = G.f575a;
        int i11 = this.f3649g;
        int i12 = this.f3648f;
        int i13 = this.f3647e;
        if (i10 >= 29) {
            return new AudioTrack.Builder().setAudioAttributes(z10 ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : c0237b.a()).setAudioFormat(w.e(i13, i12, i11)).setTransferMode(1).setBufferSizeInBytes(this.f3650h).setSessionId(i3).setOffloadedPlayback(this.c == 1).build();
        }
        if (i10 >= 21) {
            return new AudioTrack(z10 ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : c0237b.a(), w.e(i13, i12, i11), this.f3650h, 1, i3);
        }
        c0237b.getClass();
        if (i3 == 0) {
            return new AudioTrack(3, this.f3647e, this.f3648f, this.f3649g, this.f3650h, 1);
        }
        return new AudioTrack(3, this.f3647e, this.f3648f, this.f3649g, this.f3650h, 1, i3);
    }

    public final int c(long j) {
        int i3;
        int i10 = this.f3649g;
        switch (i10) {
            case 5:
                i3 = 80000;
                break;
            case 6:
            case 18:
                i3 = 768000;
                break;
            case 7:
                i3 = 192000;
                break;
            case 8:
                i3 = 2250000;
                break;
            case 9:
                i3 = BluetoothConstant.CONNECT_TIMEOUT;
                break;
            case 10:
                i3 = BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH;
                break;
            case 11:
                i3 = 16000;
                break;
            case 12:
                i3 = 7000;
                break;
            case 13:
            default:
                throw new IllegalArgumentException();
            case 14:
                i3 = 3062500;
                break;
            case 15:
                i3 = 8000;
                break;
            case 16:
                i3 = 256000;
                break;
            case 17:
                i3 = 336000;
                break;
        }
        if (i10 == 5) {
            i3 *= 2;
        }
        return (int) ((j * ((long) i3)) / 1000000);
    }
}
