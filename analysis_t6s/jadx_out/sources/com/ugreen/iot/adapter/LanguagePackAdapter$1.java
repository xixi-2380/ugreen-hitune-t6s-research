package com.ugreen.iot.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aitsuki.swipe.SwipeLayout;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UCheckBox;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class LanguagePackAdapter$1 extends FunctionReferenceImpl implements p051dc.o {
    public static final LanguagePackAdapter$1 INSTANCE = new LanguagePackAdapter$1();

    public LanguagePackAdapter$1() {
        super(3, F9.O.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/ugreen/iot/databinding/ItemLanguagePackBinding;", 0);
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
    }

    public final F9.O invoke(LayoutInflater p3, ViewGroup viewGroup, boolean z10) {
        kotlin.jvm.internal.h.g(p3, "p0");
        View viewInflate = p3.inflate(R.layout.item_language_pack, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        int i3 = R.id.llMenu;
        if (((ConstraintLayout) p095h3.d.t(R.id.llMenu, viewInflate)) != null) {
            i3 = R.id.rbCheckItem;
            UCheckBox uCheckBox = (UCheckBox) p095h3.d.t(R.id.rbCheckItem, viewInflate);
            if (uCheckBox != null) {
                i3 = R.id.rlContent;
                if (((ConstraintLayout) p095h3.d.t(R.id.rlContent, viewInflate)) != null) {
                    i3 = R.id.rlDelete;
                    RelativeLayout relativeLayout = (RelativeLayout) p095h3.d.t(R.id.rlDelete, viewInflate);
                    if (relativeLayout != null) {
                        i3 = R.id.selectClickView;
                        View viewT = p095h3.d.t(R.id.selectClickView, viewInflate);
                        if (viewT != null) {
                            i3 = R.id.tvName;
                            TextView textView = (TextView) p095h3.d.t(R.id.tvName, viewInflate);
                            if (textView != null) {
                                i3 = R.id.tvSize;
                                TextView textView2 = (TextView) p095h3.d.t(R.id.tvSize, viewInflate);
                                if (textView2 != null) {
                                    return new F9.O((SwipeLayout) viewInflate, uCheckBox, relativeLayout, viewT, textView, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
