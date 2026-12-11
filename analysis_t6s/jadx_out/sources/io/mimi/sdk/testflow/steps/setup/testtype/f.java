package io.mimi.sdk.testflow.steps.setup.testtype;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.M0;
import com.ugreen.iot.R;
import io.mimi.sdk.testflow.activity.TestType;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends AbstractC0979f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f32463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f32464b;

    public f(Function1 function1, List items) {
        kotlin.jvm.internal.h.g(items, "items");
        this.f32463a = items;
        this.f32464b = function1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final int getItemCount() {
        return this.f32463a.size();
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onBindViewHolder(M0 m2, int i3) {
        a aVar;
        e holder = (e) m2;
        kotlin.jvm.internal.h.g(holder, "holder");
        List list = this.f32463a;
        final TestType testType = (TestType) list.get(i3);
        Eb.a aVar2 = holder.f32461a;
        kotlin.jvm.internal.h.g(testType, "testType");
        int i10 = g.f32465a[testType.ordinal()];
        if (i10 == 1) {
            aVar = new a(R.string.mimi_flow_test_selection_item_mt_title, R.string.mimi_flow_test_selection_item_mt_subtitle, R.drawable.mimi_ic_bubble_selected);
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            aVar = new a(R.string.mimi_flow_test_selection_item_ptt_title, R.string.mimi_flow_test_selection_item_ptt_subtitle, R.drawable.mimi_ic_signal_selected);
        }
        final Function1 function1 = holder.f32462b.f32464b;
        ((ImageView) aVar2.f1354b).setImageResource(aVar.c);
        ((TextView) aVar2.f1356e).setText(aVar.f32449a);
        ((TextView) aVar2.c).setText(aVar.f32450b);
        final float f10 = function1 != null ? 1.0f : 0.3f;
        View view = holder.itemView;
        kotlin.jvm.internal.h.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
        com.bumptech.glide.d.D((ViewGroup) view, new Function1() { // from class: io.mimi.sdk.testflow.steps.setup.testtype.TestTypeListAdapter$ViewHolder$bindView$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return m.f33901a;
            }

            public final void invoke(View it) {
                kotlin.jvm.internal.h.g(it, "it");
                it.setAlpha(f10);
            }
        });
        if (function1 != null) {
            Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
            FrameLayout frameLayout = (FrameLayout) aVar2.f1355d;
            kotlin.jvm.internal.h.f(frameLayout, "binding.root");
            io.mimi.sdk.ux.util.e.c(frameLayout, new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.testtype.TestTypeListAdapter$ViewHolder$bindView$1$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m690invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m690invoke() {
                    function1.invoke(testType);
                }
            });
        }
        View view2 = holder.itemView;
        kotlin.jvm.internal.h.f(view2, "holder.itemView");
        io.mimi.sdk.ux.widget.adapter.b.a(view2, i3, list.size());
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final M0 onCreateViewHolder(ViewGroup parent, int i3) {
        kotlin.jvm.internal.h.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.mimi_layout_test_type_item, parent, false);
        int i10 = R.id.iconIv;
        ImageView imageView = (ImageView) p095h3.d.t(R.id.iconIv, viewInflate);
        if (imageView != null) {
            i10 = R.id.subtitleTv;
            TextView textView = (TextView) p095h3.d.t(R.id.subtitleTv, viewInflate);
            if (textView != null) {
                i10 = R.id.titleTv;
                TextView textView2 = (TextView) p095h3.d.t(R.id.titleTv, viewInflate);
                if (textView2 != null) {
                    return new e(this, new Eb.a((FrameLayout) viewInflate, imageView, textView, textView2));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }
}
