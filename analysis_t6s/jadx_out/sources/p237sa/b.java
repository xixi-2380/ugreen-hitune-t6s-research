package p237sa;

import com.jieli.jl_filebrowse.FileBrowseManager;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.interfaces.SimpleFileObserver;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends SimpleFileObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SDCardBean f37687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f37688b;

    public b(c cVar, SDCardBean sDCardBean) {
        this.f37688b = cVar;
        this.f37687a = sDCardBean;
    }

    @Override // com.jieli.jl_filebrowse.interfaces.SimpleFileObserver, com.jieli.jl_filebrowse.interfaces.FileObserver
    public final void onFileReadFailed(int i3) {
        super.onFileReadFailed(i3);
        FileBrowseManager fileBrowseManager = c.c;
        fileBrowseManager.addFileObserver(this.f37688b);
        fileBrowseManager.removeFileObserver(this);
    }

    @Override // com.jieli.jl_filebrowse.interfaces.SimpleFileObserver, com.jieli.jl_filebrowse.interfaces.FileObserver
    public final void onFileReadStop(boolean z10) {
        super.onFileReadStop(z10);
        FileBrowseManager fileBrowseManager = c.c;
        c cVar = this.f37688b;
        fileBrowseManager.addFileObserver(cVar);
        fileBrowseManager.removeFileObserver(this);
        cVar.a(this.f37687a);
    }

    @Override // com.jieli.jl_filebrowse.interfaces.SimpleFileObserver, com.jieli.jl_filebrowse.interfaces.FileObserver
    public final void onSdCardStatusChange(List list) {
        super.onSdCardStatusChange(list);
        c.c.removeFileObserver(this);
    }
}
