package E5;

import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_rcsp.watch.rcsp.RcspWatch;
import io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterContentSection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f1313b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f(Object obj, float f10, int i3) {
        this.f1312a = i3;
        this.c = obj;
        this.f1313b = f10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1312a) {
            case 0:
                ((FatFileSystem) this.c).b(this.f1313b);
                break;
            case 1:
                ((RcspWatch) this.c).b(this.f1313b);
                break;
            case 2:
                LinearProgressIndicator this_with = (LinearProgressIndicator) this.c;
                kotlin.jvm.internal.h.g(this_with, "$this_with");
                this_with.setProgress((int) (this.f1313b * 100));
                break;
            default:
                SetUpEnvironmentMeterContentSection this$0 = (SetUpEnvironmentMeterContentSection) this.c;
                kotlin.jvm.internal.h.g(this$0, "this$0");
                ((LinearProgressIndicator) this$0.f32358h.getValue()).setProgress((int) (this.f1313b * 100));
                break;
        }
    }
}
