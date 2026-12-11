package com.ugreen.commonui.dialog.permission;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.commonui.view.ShapeTextView;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class CommonPermissionDialog$bindingBind$1 extends FunctionReferenceImpl implements Function1 {
    public static final CommonPermissionDialog$bindingBind$1 INSTANCE = new CommonPermissionDialog$bindingBind$1();

    public CommonPermissionDialog$bindingBind$1() {
        super(1, p198p9.a.class, "bind", "bind(Landroid/view/View;)Lcom/ugreen/commonui/databinding/DialogCommonPermissionBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final p198p9.a invoke(View p3) {
        h.g(p3, "p0");
        int i3 = R.id.btn_negative;
        ShapeTextView shapeTextView = (ShapeTextView) p095h3.d.t(R.id.btn_negative, p3);
        if (shapeTextView != null) {
            i3 = R.id.btn_positive;
            ShapeTextView shapeTextView2 = (ShapeTextView) p095h3.d.t(R.id.btn_positive, p3);
            if (shapeTextView2 != null) {
                i3 = R.id.iv_close;
                ImageView imageView = (ImageView) p095h3.d.t(R.id.iv_close, p3);
                if (imageView != null) {
                    i3 = R.id.layout_content;
                    if (((ConstraintLayout) p095h3.d.t(R.id.layout_content, p3)) != null) {
                        i3 = R.id.tvContent;
                        TextView textView = (TextView) p095h3.d.t(R.id.tvContent, p3);
                        if (textView != null) {
                            i3 = R.id.tvTitle;
                            TextView textView2 = (TextView) p095h3.d.t(R.id.tvTitle, p3);
                            if (textView2 != null) {
                                return new p198p9.a((LinearLayout) p3, shapeTextView, shapeTextView2, imageView, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(i3)));
    }
}
