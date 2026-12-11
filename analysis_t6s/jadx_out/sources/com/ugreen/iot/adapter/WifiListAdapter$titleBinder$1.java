package com.ugreen.iot.adapter;

import F9.c0;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class WifiListAdapter$titleBinder$1 extends FunctionReferenceImpl implements p051dc.o {
    public static final WifiListAdapter$titleBinder$1 INSTANCE = new WifiListAdapter$titleBinder$1();

    public WifiListAdapter$titleBinder$1() {
        super(3, c0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/ugreen/iot/databinding/ItemWifiListTitleBinding;", 0);
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
    }

    public final c0 invoke(LayoutInflater p3, ViewGroup viewGroup, boolean z10) {
        kotlin.jvm.internal.h.g(p3, "p0");
        View viewInflate = p3.inflate(R.layout.item_wifi_list_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        int i3 = R.id.divider;
        View viewT = p095h3.d.t(R.id.divider, viewInflate);
        if (viewT != null) {
            i3 = R.id.ivRefresh;
            AppCompatImageView appCompatImageView = (AppCompatImageView) p095h3.d.t(R.id.ivRefresh, viewInflate);
            if (appCompatImageView != null) {
                i3 = R.id.tvTitle;
                AppCompatTextView appCompatTextView = (AppCompatTextView) p095h3.d.t(R.id.tvTitle, viewInflate);
                if (appCompatTextView != null) {
                    return new c0((LinearLayout) viewInflate, viewT, appCompatImageView, appCompatTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
