package G5;

import com.jieli.jl_filebrowse.interfaces.FileObserver;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements BaseCallbackManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2138b;

    public /* synthetic */ c(boolean z10, int i3) {
        this.f2137a = i3;
        this.f2138b = z10;
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public final void onPost(Object obj) {
        switch (this.f2137a) {
            case 0:
                ((FileObserver) obj).OnFlayCallback(this.f2138b);
                break;
            default:
                ((FileObserver) obj).onFileReadStop(this.f2138b);
                break;
        }
    }
}
