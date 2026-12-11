package G5;

import C4.j;
import androidx.appcompat.widget.d1;
import com.jieli.jl_filebrowse.interfaces.FileObserver;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements BaseCallbackManager.CallbackImpl, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f2134b;

    public /* synthetic */ a(M3.c cVar, List list) {
        this.f2133a = 2;
        this.f2134b = list;
    }

    @Override // C4.j
    public void invoke(Object obj) {
        throw d1.h(obj);
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public void onPost(Object obj) {
        switch (this.f2133a) {
            case 0:
                ((FileObserver) obj).onSdCardStatusChange(this.f2134b);
                break;
            default:
                ((FileObserver) obj).onFileReceiver(this.f2134b);
                break;
        }
    }

    public /* synthetic */ a(List list, int i3) {
        this.f2133a = i3;
        this.f2134b = list;
    }
}
