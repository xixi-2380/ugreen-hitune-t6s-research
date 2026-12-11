package p294ya;

import android.media.MediaPlayer;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements MediaPlayer.OnErrorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f39392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Callback f39393b;

    public d(Callback callback) {
        this.f39393b = callback;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final synchronized boolean onError(MediaPlayer mediaPlayer, int i3, int i10) {
        if (this.f39392a) {
            return true;
        }
        this.f39392a = true;
        try {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("what", i3);
            writableMapCreateMap.putInt("extra", i10);
            this.f39393b.invoke(writableMapCreateMap, null);
        } catch (RuntimeException unused) {
        }
        return true;
    }
}
