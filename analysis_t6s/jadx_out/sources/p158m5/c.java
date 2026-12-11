package p158m5;

import android.media.MediaPlayer;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements MediaPlayer.OnErrorListener {
    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i3, int i10) {
        Log.w("f", "Failed to beep " + i3 + ", " + i10);
        mediaPlayer.stop();
        mediaPlayer.release();
        return true;
    }
}
