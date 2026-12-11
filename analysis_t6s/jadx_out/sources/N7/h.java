package N7;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import android.view.View;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.facebook.react.modules.core.ReactChoreographer;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3768b;

    public /* synthetic */ h(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.f3767a = 1;
        this.f3768b = context;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.f3767a) {
            case 0:
                m mVar = (m) this.f3768b;
                mVar.j = false;
                mVar.measure(View.MeasureSpec.makeMeasureSpec(mVar.getWidth(), Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(mVar.getHeight(), Pow2.MAX_POW2));
                mVar.layout(mVar.getLeft(), mVar.getTop(), mVar.getRight(), mVar.getBottom());
                break;
            case 1:
                (Build.VERSION.SDK_INT >= 28 ? androidx.profileinstaller.f.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new androidx.profileinstaller.e((Context) this.f3768b, 0), new Random().nextInt(Math.max(1000, 1)) + 5000);
                break;
            default:
                ReactChoreographer.frameCallback$lambda$1((ReactChoreographer) this.f3768b, j);
                break;
        }
    }

    public /* synthetic */ h(Object obj, int i3) {
        this.f3767a = i3;
        this.f3768b = obj;
    }
}
