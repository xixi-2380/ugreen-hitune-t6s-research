package p294ya;

import android.media.MediaPlayer;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements MediaPlayer.OnPreparedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f39390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Callback f39391b;

    public c(Callback callback) {
        this.f39391b = callback;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final synchronized void onPrepared(MediaPlayer mp) {
        h.g(mp, "mp");
        if (this.f39390a) {
            return;
        }
        this.f39390a = true;
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("duration", ((double) mp.getDuration()) * 0.001d);
        try {
            this.f39391b.invoke(null, writableMapCreateMap);
        } catch (RuntimeException unused) {
        }
    }
}
