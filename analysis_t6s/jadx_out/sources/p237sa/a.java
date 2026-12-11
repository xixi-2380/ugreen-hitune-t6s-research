package p237sa;

import android.content.Context;
import android.util.Log;
import androidx.p011lifecycle.N;
import androidx.p011lifecycle.V;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.util.DeviceChoseUtil;
import io.mimi.sdk.ux.flow.c;
import java.util.ArrayList;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    static {
        new N();
    }

    public a(Context context) {
        h.f(context.getApplicationContext(), "getApplicationContext(...)");
        FileBrowseManager fileBrowseManager = FileBrowseManager.getInstance();
        N n6 = new N();
        Log.e("JingJia_log", "fileConfigBean = null");
        if (DeviceChoseUtil.getTargetDev() == null) {
            new SDCardBean();
        }
        fileBrowseManager.setPageSize(30);
        n6.i(fileBrowseManager.getOnlineDev());
        c cVar = new c();
        cVar.f37693a = c.class.getName();
        cVar.f37694b = new SDCardBean();
        c.f37691f.h(new ArrayList());
        FileBrowseManager fileBrowseManager2 = c.c;
        fileBrowseManager2.addFileObserver(cVar);
        c.f37689d.i(fileBrowseManager2.getOnlineDev());
        c.f37692g.e(V.f13169i, new c(cVar, 1));
    }
}
