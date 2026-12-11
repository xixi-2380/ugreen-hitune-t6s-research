package androidx.profileinstaller;

import com.facebook.react.bridge.ReactInstanceManagerInspectorTarget;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13243a;

    public /* synthetic */ b(int i3) {
        this.f13243a = i3;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f13243a) {
            case 0:
                runnable.run();
                break;
            case 1:
                ReactInstanceManagerInspectorTarget.mHybridData$lambda$0(runnable);
                break;
            default:
                p179o.a.h0().f36201d.f36204e.execute(runnable);
                break;
        }
    }
}
