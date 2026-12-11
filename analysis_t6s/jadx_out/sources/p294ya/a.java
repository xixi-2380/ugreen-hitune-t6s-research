package p294ya;

import android.media.MediaPlayer;
import com.facebook.react.bridge.Callback;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f39384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Double f39385b;
    public final /* synthetic */ e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Callback f39386d;

    public a(Double d10, e eVar, Callback callback) {
        this.f39385b = d10;
        this.c = eVar;
        this.f39386d = callback;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final synchronized void onCompletion(MediaPlayer mp) {
        try {
            h.g(mp, "mp");
            if (!mp.isLooping()) {
                Double d10 = this.f39385b;
                if (d10 != null) {
                    this.c.g(false, d10.doubleValue());
                }
                if (this.f39384a) {
                    return;
                }
                this.f39384a = true;
                try {
                    Callback callback = this.f39386d;
                    if (callback != null) {
                        callback.invoke(Boolean.TRUE);
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
