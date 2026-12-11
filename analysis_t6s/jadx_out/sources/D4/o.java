package D4;

import C4.AbstractC0166a;
import C4.G;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Surface;
import android.view.WindowManager;
import com.facebook.react.uimanager.ViewProps;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f888b;
    public final n c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f894i;
    public long j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f895l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f896m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f897n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f898o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f899p;

    /* JADX WARN: Code duplicated, block: B:14:0x0050  */
    public o(Context context) {
        l mVar;
        DisplayManager displayManager;
        f fVar = new f();
        fVar.f838a = new e();
        fVar.f839b = new e();
        fVar.f840d = -9223372036854775807L;
        this.f887a = fVar;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            mVar = (G.f575a < 17 || (displayManager = (DisplayManager) applicationContext.getSystemService(ViewProps.DISPLAY)) == null) ? null : new m(displayManager);
            if (mVar == null) {
                WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
                if (windowManager != null) {
                    mVar = new G1.d(windowManager, 3);
                } else {
                    mVar = null;
                }
            }
        } else {
            mVar = null;
        }
        this.f888b = mVar;
        this.c = mVar != null ? n.f883e : null;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
        this.f891f = -1.0f;
        this.f894i = 1.0f;
    }

    public final void a() {
        Surface surface;
        if (G.f575a < 30 || (surface = this.f890e) == null || this.f893h == CropImageView.DEFAULT_ASPECT_RATIO) {
            return;
        }
        this.f893h = CropImageView.DEFAULT_ASPECT_RATIO;
        try {
            surface.setFrameRate(CropImageView.DEFAULT_ASPECT_RATIO, 0);
        } catch (IllegalStateException e10) {
            AbstractC0166a.l("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    public final void b() {
        float f10;
        float f11;
        if (G.f575a < 30 || this.f890e == null) {
            return;
        }
        f fVar = this.f887a;
        if (!fVar.f838a.a()) {
            f10 = this.f891f;
        } else if (fVar.f838a.a()) {
            e eVar = fVar.f838a;
            long j = eVar.f834e;
            f10 = (float) (1.0E9d / (j != 0 ? eVar.f835f / j : 0L));
        } else {
            f10 = -1.0f;
        }
        float f12 = this.f892g;
        if (f10 == f12) {
            return;
        }
        if (f10 != -1.0f && f12 != -1.0f) {
            if (fVar.f838a.a()) {
                if ((fVar.f838a.a() ? fVar.f838a.f835f : -9223372036854775807L) >= 5000000000L) {
                    f11 = 0.02f;
                } else {
                    f11 = 1.0f;
                }
            } else {
                f11 = 1.0f;
            }
            if (Math.abs(f10 - this.f892g) < f11) {
                return;
            }
        } else if (f10 == -1.0f && fVar.f841e < 30) {
            return;
        }
        this.f892g = f10;
        c(false);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    public final void c(boolean z10) {
        Surface surface;
        float f10;
        if (G.f575a < 30 || (surface = this.f890e) == null) {
            return;
        }
        if (this.f889d) {
            float f11 = this.f892g;
            if (f11 != -1.0f) {
                f10 = f11 * this.f894i;
            } else {
                f10 = 0.0f;
            }
        } else {
            f10 = 0.0f;
        }
        if (z10 || this.f893h != f10) {
            this.f893h = f10;
            try {
                surface.setFrameRate(f10, f10 == CropImageView.DEFAULT_ASPECT_RATIO ? 0 : 1);
            } catch (IllegalStateException e10) {
                AbstractC0166a.l("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
            }
        }
    }
}
