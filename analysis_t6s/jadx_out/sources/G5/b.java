package G5;

import com.airbnb.lottie.G;
import com.jieli.jl_filebrowse.interfaces.FileObserver;
import com.jieli.jl_filebrowse.interfaces.lrc.LrcReadObserver;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements BaseCallbackManager.CallbackImpl, J1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2136b;

    public /* synthetic */ b(int i3, int i10) {
        this.f2135a = i10;
        this.f2136b = i3;
    }

    @Override // J1.d
    public G getValue() {
        return new G(this.f2136b);
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public void onPost(Object obj) {
        switch (this.f2135a) {
            case 0:
                ((FileObserver) obj).onFileReadFailed(this.f2136b);
                break;
            default:
                ((LrcReadObserver) obj).onLrcReadFailed(this.f2136b);
                break;
        }
    }
}
