package com.ugreen.commonui.dialog.permission;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class PermissionTopDesDialog$bindingBind$1 extends FunctionReferenceImpl implements Function1 {
    public static final PermissionTopDesDialog$bindingBind$1 INSTANCE = new PermissionTopDesDialog$bindingBind$1();

    public PermissionTopDesDialog$bindingBind$1() {
        super(1, p198p9.c.class, "bind", "bind(Landroid/view/View;)Lcom/ugreen/commonui/databinding/DialogTopDesPermissionBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final p198p9.c invoke(View p3) {
        h.g(p3, "p0");
        int i3 = R.id.tv_des;
        TextView textView = (TextView) p095h3.d.t(R.id.tv_des, p3);
        if (textView != null) {
            i3 = R.id.tv_title;
            TextView textView2 = (TextView) p095h3.d.t(R.id.tv_title, p3);
            if (textView2 != null) {
                return new p198p9.c((ConstraintLayout) p3, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(i3)));
    }
}
