package p237sa;

import android.util.Log;
import androidx.p011lifecycle.N;
import com.google.gson.Gson;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.jieli.jl_filebrowse.bean.FileStruct;
import com.jieli.jl_filebrowse.bean.Folder;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.interfaces.FileObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements FileObserver {
    public static final FileBrowseManager c = FileBrowseManager.getInstance();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final N f37689d = new N();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final N f37690e = new N();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final N f37691f = new N(new ArrayList());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final N f37692g = new N();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f37693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SDCardBean f37694b;

    public final void a(SDCardBean sDCardBean) {
        FileStruct fileStruct;
        FileBrowseManager fileBrowseManager = c;
        Folder currentReadFile = fileBrowseManager.getCurrentReadFile(sDCardBean);
        if (currentReadFile == null) {
            return;
        }
        while (currentReadFile.getParent() != null) {
            fileBrowseManager.backBrowse(sDCardBean, false);
            currentReadFile = fileBrowseManager.getCurrentReadFile(sDCardBean);
        }
        Iterator<FileStruct> it = currentReadFile.getChildFileStructs().iterator();
        while (true) {
            fileStruct = null;
            if (!it.hasNext()) {
                break;
            }
            FileStruct next = it.next();
            String name = next.getName();
            if (!next.isFile() && name.equalsIgnoreCase(null)) {
                fileStruct = next;
                break;
            }
        }
        if (fileStruct != null) {
            int iAppenBrowse = fileBrowseManager.appenBrowse(fileStruct, sDCardBean);
            if (iAppenBrowse == 16385 || iAppenBrowse == 16384 || iAppenBrowse == 16388 || iAppenBrowse != 0) {
                return;
            }
            f37691f.h(new ArrayList());
            f37690e.h(fileBrowseManager.getCurrentReadFile(sDCardBean));
            return;
        }
        if (currentReadFile.isLoadFinished(false)) {
            f37692g.i(3);
            return;
        }
        b bVar = new b(this, sDCardBean);
        fileBrowseManager.addFileObserver(bVar);
        if (fileBrowseManager.loadMore(sDCardBean) == 0) {
            fileBrowseManager.removeFileObserver(this);
        } else {
            fileBrowseManager.removeFileObserver(bVar);
        }
    }

    public final void b(String str) {
        String str2 = this.f37693a;
        if (str2 != null) {
            str2.length();
        }
        h.d(str);
        Log.e(str2, str);
    }

    @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
    public final void onFileReadFailed(int i3) {
        f37692g.i(2);
    }

    @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
    public final void onFileReadStart() {
        f37692g.i(0);
    }

    @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
    public final void onFileReadStop(boolean z10) {
        N n6 = f37692g;
        if (z10) {
            n6.i(3);
        } else {
            n6.i(1);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
    public final void onFileReceiver(List list) {
        N n6 = f37691f;
        List arrayList = n6.d() == null ? new ArrayList() : (List) n6.d();
        arrayList.addAll(list);
        b("onFileReceiver" + new Gson().toJson(list));
        b("list" + new Gson().toJson(arrayList));
        n6.i(arrayList);
    }

    @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
    public final void OnFlayCallback(boolean z10) {
    }

    @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
    public final void onSdCardStatusChange(List list) {
    }
}
