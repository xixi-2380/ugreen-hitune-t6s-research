package io.mimi.sdk.ux.widget;

import M4.i;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.L0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ugreen.iot.R;
import kotlin.jvm.internal.h;
import kotlin.m;
import p051dc.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f32625q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f32626r;

    @Override // M4.i, android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            AbstractC0880j0.k(window, false);
        }
        View viewFindViewById = findViewById(R.id.container);
        if (viewFindViewById != null) {
            viewFindViewById.setFitsSystemWindows(false);
            com.bumptech.glide.e.b(viewFindViewById, new p() { // from class: io.mimi.sdk.ux.widget.EdgeToEdgeBottomSheetDialog$onAttachedToWindow$2$1
                @Override // p051dc.p
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((View) obj, (L0) obj2, (p093h0.c) obj3, (p093h0.c) obj4);
                    return m.f33901a;
                }

                public final void invoke(View insetView, L0 windowInsets, p093h0.c cVar, p093h0.c initialMargins) {
                    h.g(insetView, "insetView");
                    h.g(windowInsets, "windowInsets");
                    h.g(cVar, "<anonymous parameter 2>");
                    h.g(initialMargins, "initialMargins");
                    ViewGroup.LayoutParams layoutParams = insetView.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMargins(marginLayoutParams.leftMargin, initialMargins.f30716b + windowInsets.f12715a.g(519).f30716b, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                    insetView.setLayoutParams(marginLayoutParams);
                }
            });
        }
        View viewFindViewById2 = findViewById(R.id.coordinator);
        if (viewFindViewById2 == null) {
            return;
        }
        viewFindViewById2.setFitsSystemWindows(false);
    }

    @Override // M4.i, androidx.activity.p, android.app.Dialog
    public final void onStart() {
        super.onStart();
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: io.mimi.sdk.ux.widget.b
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                c this$0 = this.f32624a;
                h.g(this$0, "this$0");
                FrameLayout frameLayout = (FrameLayout) this$0.findViewById(R.id.design_bottom_sheet);
                if (frameLayout != null) {
                    frameLayout.setBackgroundResource(android.R.color.transparent);
                    if (this$0.f32625q) {
                        frameLayout.getLayoutParams().height = -1;
                        frameLayout.requestLayout();
                    }
                    final BottomSheetBehavior bottomSheetBehaviorC = BottomSheetBehavior.C(frameLayout);
                    new p051dc.a() { // from class: io.mimi.sdk.ux.widget.EdgeToEdgeBottomSheetDialog$onStart$1$1$expand$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m702invoke();
                            return m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m702invoke() {
                            bottomSheetBehaviorC.N(3);
                        }
                    }.invoke();
                    bottomSheetBehaviorC.f21070K = !this$0.f32626r;
                }
            }
        });
    }

    @Override // M4.i, p107i.A, androidx.activity.p, android.app.Dialog
    public final void setContentView(final View view) {
        h.g(view, "view");
        super.setContentView(view);
        View viewFindViewWithTag = view.findViewWithTag(getContext().getString(R.string.mimi_edge_to_edge_offset_view_root_tag));
        if (viewFindViewWithTag != null) {
            view = viewFindViewWithTag;
        }
        com.bumptech.glide.e.b(view, new p() { // from class: io.mimi.sdk.ux.widget.EdgeToEdgeBottomSheetDialog$addBottomInsets$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // p051dc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((View) obj, (L0) obj2, (p093h0.c) obj3, (p093h0.c) obj4);
                return m.f33901a;
            }

            public final void invoke(View insetView, L0 windowInsets, p093h0.c initialPadding, p093h0.c cVar) {
                h.g(insetView, "insetView");
                h.g(windowInsets, "windowInsets");
                h.g(initialPadding, "initialPadding");
                h.g(cVar, "<anonymous parameter 3>");
                View view2 = view;
                ViewGroup.LayoutParams layoutParams = insetView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), initialPadding.f30717d + windowInsets.f12715a.g(519).f30717d);
                insetView.setLayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            }
        });
    }
}
