package com.ugreen.iot.adapter;

import F9.d0;
import F9.j0;
import F9.k0;
import F9.l0;
import F9.m0;
import F9.n0;
import F9.o0;
import android.content.Context;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.luck.picture.lib.utils.DensityUtil;
import com.ugreen.iot.R;
import com.ugreen.iot.data.FeedbackData;
import com.ugreen.iot.data.ItemData;
import com.ugreen.uikit.widget.UListItemView;

/* JADX INFO: renamed from: com.ugreen.iot.adapter.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1537a implements p051dc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28276a;

    public /* synthetic */ C1537a(int i3) {
        this.f28276a = i3;
    }

    @Override // p051dc.p
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        com.ugreen.common.base.a holder = (com.ugreen.common.base.a) obj;
        switch (this.f28276a) {
            case 0:
                d0 binding = (d0) obj2;
                C1540d item = (C1540d) obj3;
                ((Integer) obj4).getClass();
                kotlin.jvm.internal.h.g(holder, "<unused var>");
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                p051dc.a aVar = item.f28282e;
                ConstraintLayout constraintLayout = binding.f1895a;
                Context context = constraintLayout.getContext();
                UListItemView uListItemView = binding.f1896b;
                String str = item.f28279a;
                uListItemView.setTitle(str);
                uListItemView.setRightText(item.f28280b);
                uListItemView.setRightTextColorRes(kotlin.jvm.internal.h.b(str, context.getString(R.string.official_website)) ? R.color.color_font_success : R.color.color_font_weak);
                uListItemView.setArrowShow(item.f28281d);
                uListItemView.setDividerShow(false);
                uListItemView.setRightRedDotShow(item.c);
                uListItemView.setBackground(com.ugreen.iot.utils.b.a(context));
                constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), (int) ((8.0f * context.getResources().getDisplayMetrics().density) + 0.5f));
                constraintLayout.setClickable(aVar != null);
                constraintLayout.setFocusable(aVar != null);
                constraintLayout.setOnClickListener(new J7.b(item, 6));
                break;
            case 1:
                k0 binding2 = (k0) obj2;
                FeedbackData item2 = (FeedbackData) obj3;
                ((Integer) obj4).intValue();
                kotlin.jvm.internal.h.g(holder, "holder");
                kotlin.jvm.internal.h.g(binding2, "binding");
                kotlin.jvm.internal.h.g(item2, "item");
                binding2.f1941b.setText(item2.getName());
                break;
            case 2:
                j0 binding3 = (j0) obj2;
                String item3 = (String) obj3;
                ((Integer) obj4).intValue();
                kotlin.jvm.internal.h.g(holder, "holder");
                kotlin.jvm.internal.h.g(binding3, "binding");
                kotlin.jvm.internal.h.g(item3, "item");
                binding3.f1937b.setText(item3);
                break;
            case 3:
                l0 binding4 = (l0) obj2;
                C1558w item4 = (C1558w) obj3;
                ((Integer) obj4).getClass();
                kotlin.jvm.internal.h.g(holder, "<unused var>");
                kotlin.jvm.internal.h.g(binding4, "binding");
                kotlin.jvm.internal.h.g(item4, "item");
                UListItemView uListItemView2 = binding4.f1956b;
                uListItemView2.setTitle(item4.f28325a);
                uListItemView2.setRightText("");
                boolean z10 = item4.c;
                uListItemView2.setDividerShow(!z10);
                ConstraintLayout constraintLayout2 = binding4.f1955a;
                Context context2 = constraintLayout2.getContext();
                kotlin.jvm.internal.h.d(context2);
                uListItemView2.setBackground(com.ugreen.iot.utils.b.b(context2, item4.f28326b, z10));
                constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), constraintLayout2.getPaddingTop(), constraintLayout2.getPaddingRight(), z10 ? (int) ((8.0f * context2.getResources().getDisplayMetrics().density) + 0.5f) : 0);
                constraintLayout2.setOnClickListener(new J7.b(item4, 8));
                break;
            case 4:
                m0 binding5 = (m0) obj2;
                ItemData item5 = (ItemData) obj3;
                ((Integer) obj4).getClass();
                kotlin.jvm.internal.h.g(holder, "holder");
                kotlin.jvm.internal.h.g(binding5, "binding");
                kotlin.jvm.internal.h.g(item5, "item");
                UListItemView uListItemView3 = binding5.f1961b;
                ConstraintLayout constraintLayout3 = binding5.f1960a;
                uListItemView3.setIcon(kotlin.reflect.full.a.v(item5.getDraId(), constraintLayout3.getContext()));
                uListItemView3.setTitle(item5.getName());
                if (item5.getDes().length() == 0) {
                    uListItemView3.setRightText("");
                } else {
                    uListItemView3.setRightText(item5.getDes());
                }
                Context context3 = constraintLayout3.getContext();
                kotlin.jvm.internal.h.f(context3, "getContext(...)");
                uListItemView3.setBackground(com.ugreen.iot.utils.b.b(context3, item5.isTop(), item5.isBottom()));
                constraintLayout3.setPadding(constraintLayout3.getPaddingLeft(), constraintLayout3.getPaddingTop(), constraintLayout3.getPaddingRight(), item5.isBottom() ? DensityUtil.dip2px(constraintLayout3.getContext(), 8.0f) : 0);
                uListItemView3.setDividerShow(!item5.isBottom());
                constraintLayout3.setOnClickListener(new J7.b(item5, 9));
                break;
            case 5:
                n0 binding6 = (n0) obj2;
                H item6 = (H) obj3;
                ((Integer) obj4).getClass();
                kotlin.jvm.internal.h.g(holder, "<unused var>");
                kotlin.jvm.internal.h.g(binding6, "binding");
                kotlin.jvm.internal.h.g(item6, "item");
                ConstraintLayout constraintLayout4 = binding6.f1975a;
                Context context4 = constraintLayout4.getContext();
                UListItemView uListItemView4 = binding6.f1976b;
                uListItemView4.setTitle(item6.f28241a);
                uListItemView4.setDescription(item6.f28242b);
                uListItemView4.setRightText(item6.c);
                uListItemView4.setRightTextColorRes(item6.f28243d);
                uListItemView4.setArrowShow(true);
                uListItemView4.setDividerShow(false);
                kotlin.jvm.internal.h.d(context4);
                uListItemView4.setBackground(com.ugreen.iot.utils.b.a(context4));
                constraintLayout4.setPadding(constraintLayout4.getPaddingLeft(), constraintLayout4.getPaddingTop(), constraintLayout4.getPaddingRight(), (int) ((8.0f * context4.getResources().getDisplayMetrics().density) + 0.5f));
                constraintLayout4.setClickable(true);
                constraintLayout4.setFocusable(true);
                constraintLayout4.setOnClickListener(new J7.b(item6, 10));
                break;
            case 6:
                o0 binding7 = (o0) obj2;
                I item7 = (I) obj3;
                ((Integer) obj4).getClass();
                kotlin.jvm.internal.h.g(holder, "<unused var>");
                kotlin.jvm.internal.h.g(binding7, "binding");
                ConstraintLayout constraintLayout5 = binding7.f1993a;
                kotlin.jvm.internal.h.g(item7, "item");
                p051dc.a aVar2 = item7.f28251h;
                boolean z11 = item7.f28250g;
                UListItemView uListItemView5 = binding7.c;
                uListItemView5.setTitle(item7.f28245a);
                String str2 = item7.c;
                uListItemView5.setRightText(str2 == null ? item7.f28246b : "");
                uListItemView5.setArrowShow(item7.f28248e);
                uListItemView5.setDividerShow(!z11);
                Context context5 = constraintLayout5.getContext();
                kotlin.jvm.internal.h.d(context5);
                uListItemView5.setBackground(com.ugreen.iot.utils.b.b(context5, item7.f28249f, z11));
                constraintLayout5.setPadding(constraintLayout5.getPaddingLeft(), constraintLayout5.getPaddingTop(), constraintLayout5.getPaddingRight(), z11 ? (int) ((8.0f * context5.getResources().getDisplayMetrics().density) + 0.5f) : 0);
                ImageView imageView = binding7.f1994b;
                int i3 = item7.f28247d;
                imageView.setVisibility(str2 != null ? 0 : 8);
                if (str2 != null) {
                    ((com.bumptech.glide.i) ((com.bumptech.glide.i) com.bumptech.glide.b.d(imageView).i(str2).j(i3)).b(com.bumptech.glide.request.f.t()).f(i3)).x(imageView);
                }
                constraintLayout5.setClickable(aVar2 != null);
                constraintLayout5.setFocusable(aVar2 != null);
                F0.a.n(constraintLayout5, new K5.d(item7, 14));
                break;
            default:
                F9.T binding8 = (F9.T) obj2;
                String item8 = (String) obj3;
                ((Integer) obj4).intValue();
                kotlin.jvm.internal.h.g(holder, "holder");
                kotlin.jvm.internal.h.g(binding8, "binding");
                kotlin.jvm.internal.h.g(item8, "item");
                binding8.f1856a.setText(item8);
                break;
        }
        return kotlin.m.f33901a;
    }

    public /* synthetic */ C1537a(com.ugreen.common.base.b bVar, int i3) {
        this.f28276a = i3;
    }
}
