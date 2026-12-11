package com.ugreen.uikit.dialog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.recyclerview.widget.M0;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class V extends androidx.recyclerview.widget.X {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p192p2.d f29705b;
    public final boolean c;

    public V(p192p2.d dVar, boolean z10) {
        super(F.f29670f);
        this.f29705b = dVar;
        this.c = z10;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onBindViewHolder(M0 m2, int i3) {
        W holder = (W) m2;
        kotlin.jvm.internal.h.g(holder, "holder");
        Object obj = this.f13434a.f13468f.get(i3);
        kotlin.jvm.internal.h.f(obj, "getItem(...)");
        a0 a0Var = (a0) obj;
        Eb.a aVar = holder.f29706a;
        String str = a0Var.f29720a;
        CharSequence charSequence = a0Var.f29721b;
        int i10 = a0Var.f29722d;
        holder.a();
        String str2 = a0Var.c;
        if (str2 == null || kotlin.text.q.N0(str2)) {
            str2 = null;
        }
        if (str2 != null && holder.f29707b != null) {
            ImageFilterView imageFilterView = (ImageFilterView) aVar.c;
            ((com.bumptech.glide.i) ((com.bumptech.glide.i) com.bumptech.glide.b.d(imageFilterView).i(str2).j(i10)).f(i10)).x(imageFilterView);
        } else if (i10 != 0) {
            ((ImageFilterView) aVar.c).setImageResource(i10);
        }
        ImageFilterView imageFilterView2 = (ImageFilterView) aVar.c;
        TextView textView = (TextView) aVar.f1355d;
        imageFilterView2.setContentDescription(charSequence);
        ((TextView) aVar.f1356e).setText(charSequence);
        textView.setVisibility((!holder.c || kotlin.text.q.N0(str)) ? 8 : 0);
        if (textView.getVisibility() != 0) {
            str = "";
        }
        textView.setText(str);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final M0 onCreateViewHolder(ViewGroup parent, int i3) {
        kotlin.jvm.internal.h.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.uikit_item_dialog_device_found, parent, false);
        int i10 = R.id.iv_image;
        ImageFilterView imageFilterView = (ImageFilterView) p095h3.d.t(R.id.iv_image, viewInflate);
        if (imageFilterView != null) {
            i10 = R.id.tv_mac;
            TextView textView = (TextView) p095h3.d.t(R.id.tv_mac, viewInflate);
            if (textView != null) {
                i10 = R.id.tv_text;
                TextView textView2 = (TextView) p095h3.d.t(R.id.tv_text, viewInflate);
                if (textView2 != null) {
                    return new W(new Eb.a((LinearLayout) viewInflate, imageFilterView, textView, textView2, 10), this.f29705b, this.c);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.h.g(recyclerView, "recyclerView");
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            M0 childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i3));
            W w = childViewHolder instanceof W ? (W) childViewHolder : null;
            if (w != null) {
                w.a();
            }
        }
        super.onDetachedFromRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onViewRecycled(M0 m2) {
        W holder = (W) m2;
        kotlin.jvm.internal.h.g(holder, "holder");
        holder.a();
        super.onViewRecycled(holder);
    }
}
