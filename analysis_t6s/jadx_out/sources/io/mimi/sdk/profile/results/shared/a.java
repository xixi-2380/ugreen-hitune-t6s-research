package io.mimi.sdk.profile.results.shared;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.util.e;
import io.mimi.sdk.ux.widget.c;
import java.util.regex.Pattern;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32008a;

    public a(Context context) {
        this.f32008a = context;
    }

    public final void a(String str, String str2) {
        c cVar = new c(this.f32008a, R.style.MimiBottomSheetDialogTheme);
        cVar.f32626r = true;
        View viewInflate = cVar.getLayoutInflater().inflate(R.layout.mimi_dialog_info, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.titleTv)).setText(str);
        ((TextView) viewInflate.findViewById(R.id.bodyTv)).setText(str2);
        Pattern pattern = e.f32615a;
        View viewFindViewById = viewInflate.findViewById(R.id.actionBtn);
        h.f(viewFindViewById, "findViewById<TextView>(R.id.actionBtn)");
        e.c(viewFindViewById, new InfoDialogManager$show$1$1$1(cVar));
        cVar.setContentView(viewInflate);
        cVar.show();
    }
}
