package com.ugreen.iot.ui.dialog;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.ugreen.commonui.view.ShapeTextView;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class CommonEditNewDialog$bindingBind$1 extends FunctionReferenceImpl implements Function1 {
    public static final CommonEditNewDialog$bindingBind$1 INSTANCE = new CommonEditNewDialog$bindingBind$1();

    public CommonEditNewDialog$bindingBind$1() {
        super(1, F9.C.class, "bind", "bind(Landroid/view/View;)Lcom/ugreen/iot/databinding/DialogEditCommonNewBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final F9.C invoke(View p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        int i3 = R.id.btn_negative;
        if (((ShapeTextView) p095h3.d.t(R.id.btn_negative, p3)) != null) {
            i3 = R.id.btn_positive;
            if (((ShapeTextView) p095h3.d.t(R.id.btn_positive, p3)) != null) {
                i3 = R.id.clear_text_etUser;
                if (((ImageView) p095h3.d.t(R.id.clear_text_etUser, p3)) != null) {
                    i3 = R.id.iv_close;
                    if (((ImageView) p095h3.d.t(R.id.iv_close, p3)) != null) {
                        i3 = R.id.ll_input;
                        if (((LinearLayout) p095h3.d.t(R.id.ll_input, p3)) != null) {
                            i3 = R.id.tvContent;
                            AppCompatEditText appCompatEditText = (AppCompatEditText) p095h3.d.t(R.id.tvContent, p3);
                            if (appCompatEditText != null) {
                                i3 = R.id.tv_tip;
                                TextView textView = (TextView) p095h3.d.t(R.id.tv_tip, p3);
                                if (textView != null) {
                                    i3 = R.id.tvTitle;
                                    TextView textView2 = (TextView) p095h3.d.t(R.id.tvTitle, p3);
                                    if (textView2 != null) {
                                        return new F9.C((LinearLayout) p3, appCompatEditText, textView, textView2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(i3)));
    }
}
