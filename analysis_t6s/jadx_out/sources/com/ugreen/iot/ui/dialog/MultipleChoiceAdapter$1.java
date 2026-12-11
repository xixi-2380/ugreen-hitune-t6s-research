package com.ugreen.iot.ui.dialog;

import F9.P;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class MultipleChoiceAdapter$1 extends FunctionReferenceImpl implements p051dc.o {
    public static final MultipleChoiceAdapter$1 INSTANCE = new MultipleChoiceAdapter$1();

    public MultipleChoiceAdapter$1() {
        super(3, P.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/ugreen/iot/databinding/ItemMultipleChoiceNewBinding;", 0);
    }

    public final P invoke(LayoutInflater p3, ViewGroup viewGroup, boolean z10) {
        kotlin.jvm.internal.h.g(p3, "p0");
        View viewInflate = p3.inflate(R.layout.item_multiple_choice_new, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        int i3 = R.id.rb_check_item;
        if (((ImageView) p095h3.d.t(R.id.rb_check_item, viewInflate)) != null) {
            i3 = R.id.tvText;
            TextView textView = (TextView) p095h3.d.t(R.id.tvText, viewInflate);
            if (textView != null) {
                i3 = R.id.v_divider;
                View viewT = p095h3.d.t(R.id.v_divider, viewInflate);
                if (viewT != null) {
                    return new P((RelativeLayout) viewInflate, textView, viewT);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
    }
}
