package com.ugreen.iot.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aitsuki.swipe.SwipeLayout;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class DataManagerAdapter$1 extends FunctionReferenceImpl implements p051dc.o {
    public static final DataManagerAdapter$1 INSTANCE = new DataManagerAdapter$1();

    public DataManagerAdapter$1() {
        super(3, F9.K.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/ugreen/iot/databinding/ItemDataManagerBinding;", 0);
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
    }

    public final F9.K invoke(LayoutInflater p3, ViewGroup viewGroup, boolean z10) {
        kotlin.jvm.internal.h.g(p3, "p0");
        View viewInflate = p3.inflate(R.layout.item_data_manager, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        int i3 = R.id.iv_type;
        ImageView imageView = (ImageView) p095h3.d.t(R.id.iv_type, viewInflate);
        if (imageView != null) {
            SwipeLayout swipeLayout = (SwipeLayout) viewInflate;
            i3 = R.id.ll_menu;
            if (((ConstraintLayout) p095h3.d.t(R.id.ll_menu, viewInflate)) != null) {
                i3 = R.id.rb_check_item;
                ImageView imageView2 = (ImageView) p095h3.d.t(R.id.rb_check_item, viewInflate);
                if (imageView2 != null) {
                    i3 = R.id.rl_content;
                    if (((ConstraintLayout) p095h3.d.t(R.id.rl_content, viewInflate)) != null) {
                        i3 = R.id.rl_delete;
                        RelativeLayout relativeLayout = (RelativeLayout) p095h3.d.t(R.id.rl_delete, viewInflate);
                        if (relativeLayout != null) {
                            i3 = R.id.rl_edit;
                            RelativeLayout relativeLayout2 = (RelativeLayout) p095h3.d.t(R.id.rl_edit, viewInflate);
                            if (relativeLayout2 != null) {
                                i3 = R.id.select_click_view;
                                View viewT = p095h3.d.t(R.id.select_click_view, viewInflate);
                                if (viewT != null) {
                                    i3 = R.id.tv_device_name;
                                    TextView textView = (TextView) p095h3.d.t(R.id.tv_device_name, viewInflate);
                                    if (textView != null) {
                                        i3 = R.id.tv_duration;
                                        TextView textView2 = (TextView) p095h3.d.t(R.id.tv_duration, viewInflate);
                                        if (textView2 != null) {
                                            i3 = R.id.tv_name;
                                            TextView textView3 = (TextView) p095h3.d.t(R.id.tv_name, viewInflate);
                                            if (textView3 != null) {
                                                i3 = R.id.tv_time;
                                                TextView textView4 = (TextView) p095h3.d.t(R.id.tv_time, viewInflate);
                                                if (textView4 != null) {
                                                    return new F9.K(swipeLayout, imageView, swipeLayout, imageView2, relativeLayout, relativeLayout2, viewT, textView, textView2, textView3, textView4);
                                                }
                                            }
                                        }
                                    }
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
