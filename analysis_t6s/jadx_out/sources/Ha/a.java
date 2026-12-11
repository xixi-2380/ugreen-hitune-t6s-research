package Ha;

import android.os.Process;
import com.facebook.react.ReactInstanceManager;
import com.facebook.react.runtime.ReactHostImpl;
import com.ugreen.common.utils.s;
import io.legere.pdfiumandroid.PdfiumCore;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2528a;

    public /* synthetic */ a(int i3) {
        this.f2528a = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2528a) {
            case 0:
                PdfiumCore._init_$lambda$32();
                break;
            case 1:
                ReactInstanceManager.lambda$setupReactContext$4();
                break;
            case 2:
                Process.setThreadPriority(0);
                break;
            case 3:
                ReactHostImpl.getOrCreateReactInstanceTask$lambda$42$lambda$38$lambda$37();
                break;
            default:
                s.f27704a = null;
                break;
        }
    }
}
