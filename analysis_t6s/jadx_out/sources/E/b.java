package E;

import C4.j;
import androidx.appcompat.widget.d1;
import com.jieli.jl_filebrowse.interfaces.FileObserver;
import com.jieli.jl_filebrowse.interfaces.lrc.LrcReadObserver;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements BaseCallbackManager.CallbackImpl, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1161a;

    public /* synthetic */ b(int i3) {
        this.f1161a = i3;
    }

    @Override // C4.j
    public void invoke(Object obj) {
        int i3 = this.f1161a;
        throw d1.h(obj);
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public void onPost(Object obj) {
        switch (this.f1161a) {
            case 1:
                ((FileObserver) obj).onFileReadStart();
                break;
            default:
                ((LrcReadObserver) obj).onLrcReadStart();
                break;
        }
    }
}
