package p294ya;

import android.media.MediaPlayer;
import com.facebook.react.bridge.Callback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements MediaPlayer.OnErrorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f39387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Double f39388b;
    public final /* synthetic */ e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Callback f39389d;

    public b(Double d10, e eVar, Callback callback) {
        this.f39388b = d10;
        this.c = eVar;
        this.f39389d = callback;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final synchronized boolean onError(MediaPlayer mediaPlayer, int i3, int i10) {
        try {
            Double d10 = this.f39388b;
            if (d10 != null) {
                this.c.g(false, d10.doubleValue());
            }
            if (this.f39387a) {
                return true;
            }
            this.f39387a = true;
            try {
                Callback callback = this.f39389d;
                if (callback != null) {
                    callback.invoke(Boolean.TRUE);
                }
            } catch (Exception unused) {
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
