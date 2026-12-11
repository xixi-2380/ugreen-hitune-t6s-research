package io.mimi.sdk.ux.widget.adapter;

import android.view.View;
import androidx.recyclerview.widget.AbstractC1004s0;
import androidx.recyclerview.widget.AbstractC1014x0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.V;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends AbstractC1014x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V f32621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SnapOnScrollListener$Behavior f32622b;
    public final Function1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32623d;

    public a(V v3, Function1 function1) {
        SnapOnScrollListener$Behavior behavior = SnapOnScrollListener$Behavior.NOTIFY_ON_SCROLL;
        h.g(behavior, "behavior");
        this.f32621a = v3;
        this.f32622b = behavior;
        this.c = function1;
        this.f32623d = -1;
    }

    public final void a(RecyclerView recyclerView) {
        View viewFindSnapView;
        V v3 = this.f32621a;
        h.g(v3, "<this>");
        AbstractC1004s0 layoutManager = recyclerView.getLayoutManager();
        int position = -1;
        if (layoutManager != null && (viewFindSnapView = v3.findSnapView(layoutManager)) != null) {
            position = layoutManager.getPosition(viewFindSnapView);
        }
        if (this.f32623d != position) {
            this.c.invoke(Integer.valueOf(position));
            this.f32623d = position;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1014x0
    public final void onScrollStateChanged(RecyclerView recyclerView, int i3) {
        if (this.f32622b == SnapOnScrollListener$Behavior.NOTIFY_ON_SCROLL_STATE_IDLE && i3 == 0) {
            a(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1014x0
    public final void onScrolled(RecyclerView recyclerView, int i3, int i10) {
        if (this.f32622b == SnapOnScrollListener$Behavior.NOTIFY_ON_SCROLL) {
            a(recyclerView);
        }
    }
}
