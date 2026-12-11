package W4;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import androidx.activity.C0299b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f5560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f5561b;

    public e(f fVar, b bVar) {
        this.f5561b = fVar;
        this.f5560a = bVar;
    }

    public final void onBackCancelled() {
        if (this.f5561b.f5559a != null) {
            this.f5560a.a();
        }
    }

    public final void onBackInvoked() {
        this.f5560a.d();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        if (this.f5561b.f5559a != null) {
            this.f5560a.c(new C0299b(backEvent));
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        if (this.f5561b.f5559a != null) {
            this.f5560a.b(new C0299b(backEvent));
        }
    }
}
