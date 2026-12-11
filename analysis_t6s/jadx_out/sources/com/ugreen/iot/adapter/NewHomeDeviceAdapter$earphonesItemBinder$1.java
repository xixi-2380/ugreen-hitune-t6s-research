package com.ugreen.iot.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class NewHomeDeviceAdapter$earphonesItemBinder$1 extends FunctionReferenceImpl implements p051dc.o {
    public static final NewHomeDeviceAdapter$earphonesItemBinder$1 INSTANCE = new NewHomeDeviceAdapter$earphonesItemBinder$1();

    public NewHomeDeviceAdapter$earphonesItemBinder$1() {
        super(3, F9.N.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/ugreen/iot/databinding/ItemHomeDevBinding;", 0);
    }

    public final F9.N invoke(LayoutInflater p3, ViewGroup viewGroup, boolean z10) {
        kotlin.jvm.internal.h.g(p3, "p0");
        View viewInflate = p3.inflate(R.layout.item_home_dev, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        int i3 = R.id.iv_dev;
        ImageView imageView = (ImageView) p095h3.d.t(R.id.iv_dev, viewInflate);
        if (imageView != null) {
            i3 = R.id.iv_selected;
            ImageView imageView2 = (ImageView) p095h3.d.t(R.id.iv_selected, viewInflate);
            if (imageView2 != null) {
                i3 = R.id.iv_type;
                ImageView imageView3 = (ImageView) p095h3.d.t(R.id.iv_type, viewInflate);
                if (imageView3 != null) {
                    i3 = R.id.ll_state;
                    if (((LinearLayout) p095h3.d.t(R.id.ll_state, viewInflate)) != null) {
                        i3 = R.id.tv_mac;
                        TextView textView = (TextView) p095h3.d.t(R.id.tv_mac, viewInflate);
                        if (textView != null) {
                            i3 = R.id.tv_name;
                            TextView textView2 = (TextView) p095h3.d.t(R.id.tv_name, viewInflate);
                            if (textView2 != null) {
                                i3 = R.id.tv_state;
                                TextView textView3 = (TextView) p095h3.d.t(R.id.tv_state, viewInflate);
                                if (textView3 != null) {
                                    i3 = R.id.v_off;
                                    View viewT = p095h3.d.t(R.id.v_off, viewInflate);
                                    if (viewT != null) {
                                        return new F9.N((RelativeLayout) viewInflate, imageView, imageView2, imageView3, textView, textView2, textView3, viewT);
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

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
    }
}
