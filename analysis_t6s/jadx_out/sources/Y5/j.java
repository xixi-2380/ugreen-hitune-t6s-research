package Y5;

import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.EditText;
import androidx.recyclerview.widget.M0;
import com.facebook.react.devsupport.ChangeBundleLocationDialog;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6265a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6266b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6267d;

    public /* synthetic */ j(ChangeBundleLocationDialog.ChangeBundleLocationDialogListener changeBundleLocationDialogListener, EditText editText, AlertDialog alertDialog) {
        this.f6266b = changeBundleLocationDialogListener;
        this.c = editText;
        this.f6267d = alertDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f6265a) {
            case 0:
                com.ugreen.commonui.dialog.permission.f fVar = (com.ugreen.commonui.dialog.permission.f) this.f6266b;
                List list = (List) this.c;
                l lVar = (l) this.f6267d;
                fVar.dismiss();
                LinkedHashSet linkedHashSet = lVar.f6280n;
                linkedHashSet.clear();
                linkedHashSet.addAll(list);
                i iVarC = lVar.c();
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", iVarC.requireActivity().getPackageName(), null));
                iVarC.f6264m.a(intent);
                break;
            case 1:
                ChangeBundleLocationDialog.show$lambda$2((ChangeBundleLocationDialog.ChangeBundleLocationDialogListener) this.f6266b, (EditText) this.c, (AlertDialog) this.f6267d, view);
                break;
            default:
                com.ugreen.iot.base.h hVar = (com.ugreen.iot.base.h) this.f6266b;
                M0 m2 = (M0) this.c;
                View view2 = hVar.f28361f;
                Object obj = this.f6267d;
                if (view2 != null && view2.equals(m2.itemView)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - hVar.f28360e > 500) {
                        com.ugreen.iot.base.g gVar = hVar.c;
                        kotlin.jvm.internal.h.d(gVar);
                        gVar.l(obj);
                        hVar.f28361f = m2.itemView;
                        hVar.f28360e = jCurrentTimeMillis;
                    }
                } else {
                    hVar.f28360e = System.currentTimeMillis();
                    hVar.f28361f = m2.itemView;
                    com.ugreen.iot.base.g gVar2 = hVar.c;
                    kotlin.jvm.internal.h.d(gVar2);
                    gVar2.l(obj);
                }
                break;
        }
    }

    public /* synthetic */ j(com.ugreen.commonui.dialog.permission.f fVar, a aVar, List list, l lVar) {
        this.f6266b = fVar;
        this.c = list;
        this.f6267d = lVar;
    }

    public /* synthetic */ j(com.ugreen.iot.base.h hVar, M0 m2, Object obj, int i3) {
        this.f6266b = hVar;
        this.c = m2;
        this.f6267d = obj;
    }
}
