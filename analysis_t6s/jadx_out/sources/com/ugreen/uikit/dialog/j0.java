package com.ugreen.uikit.dialog;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.I0;
import androidx.core.view.L0;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f29758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f29759b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FunctionReferenceImpl f29761e;

    public j0(Context context) {
        super(context);
        this.f29758a = new Rect();
        setImportantForAccessibility(2);
        androidx.core.view.B b10 = new androidx.core.view.B() { // from class: com.ugreen.uikit.dialog.i0
            @Override // androidx.core.view.B
            public final L0 onApplyWindowInsets(View view, L0 l3) {
                kotlin.jvm.internal.h.g(view, "<unused var>");
                I0 i3 = l3.f12715a;
                p093h0.c cVarG = i3.g(647);
                kotlin.jvm.internal.h.f(cVarG, "getInsets(...)");
                int i10 = cVarG.c;
                int i11 = cVarG.f30716b;
                p093h0.c cVarG2 = i3.g(8);
                kotlin.jvm.internal.h.f(cVarG2, "getInsets(...)");
                int iMax = Math.max(cVarG.f30717d, cVarG2.f30717d);
                j0 j0Var = this.f29756a;
                int paddingLeft = j0Var.getPaddingLeft();
                int i12 = cVarG.f30715a;
                if (paddingLeft != i12 || j0Var.getPaddingTop() != i11 || j0Var.getPaddingRight() != i10 || j0Var.getPaddingBottom() != iMax) {
                    j0Var.setPadding(i12, i11, i10, iMax);
                }
                return L0.f12714b;
            }
        };
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        androidx.core.view.W.m(this, b10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002a, code lost:
    
        if (r7.f29760d != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007c, code lost:
    
        if (r2 == false) goto L45;
     */
    /* JADX WARN: Type inference failed for: r8v6, types: [dc.a, kotlin.jvm.internal.FunctionReferenceImpl] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.h.g(r8, r0)
            boolean r0 = r7.c
            if (r0 != 0) goto Le
            boolean r8 = super.dispatchTouchEvent(r8)
            return r8
        Le:
            int r0 = r8.getActionMasked()
            android.graphics.Rect r1 = r7.f29758a
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L5b
            if (r0 == r3) goto L2d
            r1 = 2
            if (r0 == r1) goto L28
            r1 = 3
            if (r0 == r1) goto L21
            goto L7f
        L21:
            boolean r0 = r7.f29760d
            if (r0 == 0) goto L7f
            r7.f29760d = r2
            return r3
        L28:
            boolean r0 = r7.f29760d
            if (r0 == 0) goto L7f
            goto L7e
        L2d:
            boolean r0 = r7.f29760d
            if (r0 == 0) goto L7f
            float r0 = r8.getX()
            float r8 = r8.getY()
            android.view.View r4 = r7.f29759b
            if (r4 != 0) goto L3f
        L3d:
            r8 = r2
            goto L4f
        L3f:
            int r5 = r4.getVisibility()
            if (r5 == 0) goto L46
            goto L3d
        L46:
            r4.getHitRect(r1)
            int r0 = (int) r0
            int r8 = (int) r8
            boolean r8 = r1.contains(r0, r8)
        L4f:
            r7.f29760d = r2
            if (r8 != 0) goto L7e
            kotlin.jvm.internal.FunctionReferenceImpl r8 = r7.f29761e
            if (r8 == 0) goto L7e
            r8.invoke()
            return r3
        L5b:
            float r0 = r8.getX()
            float r4 = r8.getY()
            android.view.View r5 = r7.f29759b
            if (r5 != 0) goto L68
            goto L78
        L68:
            int r6 = r5.getVisibility()
            if (r6 == 0) goto L6f
            goto L78
        L6f:
            r5.getHitRect(r1)
            int r0 = (int) r0
            int r2 = (int) r4
            boolean r2 = r1.contains(r0, r2)
        L78:
            r0 = r2 ^ 1
            r7.f29760d = r0
            if (r2 != 0) goto L7f
        L7e:
            return r3
        L7f:
            boolean r8 = super.dispatchTouchEvent(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.uikit.dialog.j0.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        androidx.core.view.U.c(this);
    }

    public final void setDialogContent(View content) {
        kotlin.jvm.internal.h.g(content, "content");
        removeAllViews();
        this.f29759b = content;
        addView(content, new FrameLayout.LayoutParams(-1, -2, 80));
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        androidx.core.view.U.c(this);
    }

    public final void setScrimAmount(float f10) {
        setBackgroundColor(p093h0.b.i(p195p6.a.h(R.color.color_mask_default, this), p078fc.b.X(p000a.a.o(f10, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f) * 255)));
    }
}
