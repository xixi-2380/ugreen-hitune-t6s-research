package io.mimi.sdk.ux.flow;

import androidx.p011lifecycle.C;
import androidx.p011lifecycle.N;
import androidx.p011lifecycle.O;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.jieli.jl_filebrowse.bean.FileStruct;
import com.jieli.jl_filebrowse.bean.Folder;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32567b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f32566a = i3;
        this.f32567b = obj;
    }

    @Override // androidx.p011lifecycle.O
    public final void a(Object obj) {
        Object obj2;
        switch (this.f32566a) {
            case 0:
                Function1 function1 = (Function1) this.f32567b;
                a event = (a) obj;
                kotlin.jvm.internal.h.g(event, "event");
                if (event.f32563b) {
                    obj2 = null;
                } else {
                    event.f32563b = true;
                    obj2 = event.f32562a;
                }
                if (obj2 != null) {
                    function1.invoke(obj2);
                    return;
                }
                return;
            case 1:
                p237sa.c cVar = (p237sa.c) this.f32567b;
                cVar.getClass();
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue == 1) {
                    SDCardBean sDCardBean = cVar.f37694b;
                    N n6 = p237sa.c.f37692g;
                    FileBrowseManager fileBrowseManager = p237sa.c.c;
                    Folder currentReadFile = fileBrowseManager.getCurrentReadFile(sDCardBean);
                    if (currentReadFile == null || !currentReadFile.getName().equalsIgnoreCase(null)) {
                        cVar.a(sDCardBean);
                        return;
                    }
                    int iLoadMore = fileBrowseManager.loadMore(sDCardBean);
                    if (iLoadMore == 16386) {
                        p237sa.c.f37691f.h(currentReadFile.getChildFileStructs());
                        n6.i(3);
                        return;
                    } else if (iLoadMore == 16385) {
                        n6.i(1);
                        return;
                    } else {
                        if (iLoadMore != 0) {
                            n6.i(2);
                            return;
                        }
                        return;
                    }
                }
                if (iIntValue != 3) {
                    return;
                }
                synchronized (cVar) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        HashMap map = new HashMap();
                        for (FileStruct fileStruct : new ArrayList((Collection) p237sa.c.f37691f.d())) {
                            String name = fileStruct.getName();
                            if (!map.containsKey(name)) {
                                map.put(name, name);
                                arrayList.add(fileStruct);
                            }
                        }
                        N n8 = p237sa.c.f37691f;
                        n8.h(arrayList);
                        cVar.b("readFileListFinished() 111 list = " + n8.d());
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                J j = (J) this.f32567b;
                C c = (C) obj;
                if (c == null) {
                    return;
                }
                c.getLifecycle().a(new p282xa.a(j));
                return;
        }
    }
}
