package M5;

import android.os.Trace;
import androidx.core.os.h;
import com.jieli.lib.gif.GifError;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import com.th3rdwave.safeareacontext.g;
import java.lang.reflect.Method;
import java.net.InetAddress;
import p268w0.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3392a;

    public /* synthetic */ b(int i3) {
        this.f3392a = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10 = true;
        switch (this.f3392a) {
            case 0:
                f.f3404a.b();
                return;
            case 1:
                try {
                    InetAddress byName = InetAddress.getByName("api.mixpanel.com");
                    if (!byName.isLoopbackAddress() && !byName.isAnyLocalAddress()) {
                        z10 = false;
                    }
                    com.bumptech.glide.e.f19271b = z10;
                    if (z10) {
                        g.c0("MixpanelAPI.Message", "AdBlocker is enabled. Won't be able to use Mixpanel services.");
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
            case 3:
                return;
            case 4:
                NativeCrashHandler.getInstance().unBlockSigquit(true);
                return;
            case 5:
                NativeCrashHandler.getInstance().unBlockSigquit(false);
                return;
            case 6:
                return;
            case 7:
                if (p094h1.c.a().f30754d) {
                    return;
                }
                p094h1.a aVarA = p094h1.a.a();
                aVarA.getClass();
                p094h1.a.a().l(79, p078fc.b.r("F10000"));
                aVarA.f30744l.removeMessages(GifError.ERR_D_NOT_ENOUGH_MEM);
                aVarA.f30744l.sendEmptyMessageDelayed(GifError.ERR_D_NOT_ENOUGH_MEM, 6000L);
                return;
            default:
                try {
                    Method method = h.f12681b;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (i.c()) {
                        i.a().d();
                        break;
                    }
                    return;
                } finally {
                    Method method2 = h.f12681b;
                    Trace.endSection();
                }
        }
    }

    public String toString() {
        switch (this.f3392a) {
            case 6:
                return "EmptyRunnable";
            default:
                return super.toString();
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
