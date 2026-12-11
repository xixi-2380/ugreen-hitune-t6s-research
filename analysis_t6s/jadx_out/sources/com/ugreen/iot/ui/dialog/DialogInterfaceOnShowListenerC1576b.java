package com.ugreen.iot.ui.dialog;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ugreen.common.utils.DrawableBuilder$ShapeType;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: renamed from: com.ugreen.iot.ui.dialog.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class DialogInterfaceOnShowListenerC1576b implements DialogInterface.OnShowListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28582b;

    public /* synthetic */ DialogInterfaceOnShowListenerC1576b(Object obj, int i3) {
        this.f28581a = i3;
        this.f28582b = obj;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i3;
        Drawable drawableA;
        switch (this.f28581a) {
            case 0:
                AbstractC1577c abstractC1577c = (AbstractC1577c) this.f28582b;
                kotlin.jvm.internal.h.e(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                View viewFindViewById = ((M4.i) dialogInterface).findViewById(R.id.design_bottom_sheet);
                if (viewFindViewById != null) {
                    viewFindViewById.getLayoutParams().height = -2;
                    androidx.compose.ui.input.pointer.r rVar = new androidx.compose.ui.input.pointer.r();
                    DrawableBuilder$ShapeType drawableBuilder$ShapeType = DrawableBuilder$ShapeType.RECTANGLE;
                    rVar.f11432b = drawableBuilder$ShapeType;
                    com.ugreen.common.utils.d dVar = new com.ugreen.common.utils.d();
                    dVar.f27682a = CropImageView.DEFAULT_ASPECT_RATIO;
                    dVar.f27683b = CropImageView.DEFAULT_ASPECT_RATIO;
                    dVar.c = CropImageView.DEFAULT_ASPECT_RATIO;
                    dVar.f27684d = CropImageView.DEFAULT_ASPECT_RATIO;
                    rVar.c = dVar;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    rVar.f11433d = linkedHashMap;
                    Resources resources = abstractC1577c.getResources();
                    kotlin.jvm.internal.h.f(resources, "getResources(...)");
                    rVar.f11431a = true;
                    rVar.f11434e = resources;
                    dVar.f27682a = 40.0f;
                    dVar.f27683b = 40.0f;
                    dVar.c = CropImageView.DEFAULT_ASPECT_RATIO;
                    dVar.f27684d = CropImageView.DEFAULT_ASPECT_RATIO;
                    abstractC1577c.requireContext().getColor(R.color.white);
                    if (linkedHashMap.isEmpty()) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        int i10 = com.ugreen.common.utils.e.f27685a[drawableBuilder$ShapeType.ordinal()];
                        if (i10 != 1) {
                            i3 = 2;
                            if (i10 == 2) {
                                i3 = 1;
                            } else if (i10 != 3) {
                                if (i10 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                i3 = 3;
                            }
                        } else {
                            i3 = 0;
                        }
                        gradientDrawable.setShape(i3);
                        gradientDrawable.setCornerRadii(rVar.b());
                        drawableA = gradientDrawable;
                    } else {
                        drawableA = rVar.a();
                    }
                    viewFindViewById.setBackground(drawableA);
                    BottomSheetBehavior bottomSheetBehaviorC = BottomSheetBehavior.C(viewFindViewById);
                    bottomSheetBehaviorC.N(3);
                    bottomSheetBehaviorC.f21069J = true;
                    return;
                }
                return;
            case 1:
                AbstractC1578d abstractC1578d = (AbstractC1578d) this.f28582b;
                kotlin.jvm.internal.h.e(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                View viewFindViewById2 = ((M4.i) dialogInterface).findViewById(R.id.design_bottom_sheet);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.getLayoutParams().height = abstractC1578d.c;
                    viewFindViewById2.setBackground(kotlin.reflect.full.a.v(R.drawable.bg_dialog_round_bottom, abstractC1578d.requireActivity()));
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) ((io.mimi.sdk.ux.widget.c) this.f28582b).findViewById(R.id.design_bottom_sheet);
                if (frameLayout != null) {
                    BottomSheetBehavior.C(frameLayout).M(frameLayout.getHeight());
                    frameLayout.requestLayout();
                    return;
                }
                return;
        }
    }
}
