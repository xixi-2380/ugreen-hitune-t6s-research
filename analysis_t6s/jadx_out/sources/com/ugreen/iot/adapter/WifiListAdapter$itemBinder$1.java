package com.ugreen.iot.adapter;

import F9.b0;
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
final /* synthetic */ class WifiListAdapter$itemBinder$1 extends FunctionReferenceImpl implements p051dc.o {
    public static final WifiListAdapter$itemBinder$1 INSTANCE = new WifiListAdapter$itemBinder$1();

    public WifiListAdapter$itemBinder$1() {
        super(3, b0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/ugreen/iot/databinding/ItemWifiInfoBinding;", 0);
    }

    public final b0 invoke(LayoutInflater p3, ViewGroup viewGroup, boolean z10) {
        kotlin.jvm.internal.h.g(p3, "p0");
        View viewInflate = p3.inflate(R.layout.item_wifi_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        int i3 = R.id.ivLock;
        AppCompatImageView appCompatImageView = (AppCompatImageView) p095h3.d.t(R.id.ivLock, viewInflate);
        if (appCompatImageView != null) {
            i3 = R.id.ivWifiSignalLevel;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) p095h3.d.t(R.id.ivWifiSignalLevel, viewInflate);
            if (appCompatImageView2 != null) {
                i3 = R.id.tvSSID;
                AppCompatTextView appCompatTextView = (AppCompatTextView) p095h3.d.t(R.id.tvSSID, viewInflate);
                if (appCompatTextView != null) {
                    return new b0((LinearLayout) viewInflate, appCompatImageView, appCompatImageView2, appCompatTextView);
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
