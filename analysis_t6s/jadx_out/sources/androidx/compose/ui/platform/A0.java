package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import androidx.compose.ui.graphics.C0721d;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A0 implements InterfaceC0805f0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f11772g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RenderNode f11773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11774b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11777f;

    public A0(r rVar) {
        RenderNode renderNodeCreate = RenderNode.create("Compose", rVar);
        this.f11773a = renderNodeCreate;
        if (f11772g) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                F0 f10 = F0.f11834a;
                f10.c(renderNodeCreate, f10.a(renderNodeCreate));
                f10.d(renderNodeCreate, f10.b(renderNodeCreate));
            }
            E0.f11831a.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
            f11772g = false;
        }
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void A(float f10) {
        this.f11773a.setPivotY(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void B(float f10) {
        this.f11773a.setScaleY(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void C(Outline outline) {
        this.f11773a.setOutline(outline);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void D(G1.d dVar, androidx.compose.ui.graphics.M m2, Function1 function1) {
        Canvas canvasStart = this.f11773a.start(e(), getHeight());
        C0721d c0721d = (C0721d) dVar.f2105b;
        Canvas canvas = c0721d.f11234a;
        c0721d.f11234a = canvasStart;
        if (m2 != null) {
            c0721d.m();
            c0721d.o(m2);
        }
        function1.invoke(c0721d);
        if (m2 != null) {
            c0721d.h();
        }
        ((C0721d) dVar.f2105b).f11234a = canvas;
        this.f11773a.end(canvasStart);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void E(float f10) {
        this.f11773a.setAlpha(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void F(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            F0.f11834a.c(this.f11773a, i3);
        }
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void G() {
        this.f11773a.setTranslationX(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final int H() {
        return this.f11775d;
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void I(boolean z10) {
        this.f11773a.setClipToOutline(z10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void J(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            F0.f11834a.d(this.f11773a, i3);
        }
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final float K() {
        return this.f11773a.getElevation();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final float a() {
        return this.f11773a.getAlpha();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void b(Canvas canvas) {
        ((DisplayListCanvas) canvas).drawRenderNode(this.f11773a);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final int c() {
        return this.f11774b;
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void d(float f10) {
        this.f11773a.setTranslationY(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final int e() {
        return this.f11775d - this.f11774b;
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void f(boolean z10) {
        this.f11777f = z10;
        this.f11773a.setClipToBounds(z10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final boolean g(int i3, int i10, int i11, int i12) {
        this.f11774b = i3;
        this.c = i10;
        this.f11775d = i11;
        this.f11776e = i12;
        return this.f11773a.setLeftTopRightBottom(i3, i10, i11, i12);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final int getHeight() {
        return this.f11776e - this.c;
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void h() {
        E0.f11831a.a(this.f11773a);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void i(float f10) {
        this.f11773a.setElevation(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void j(int i3) {
        this.c += i3;
        this.f11776e += i3;
        this.f11773a.offsetTopAndBottom(i3);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final boolean k() {
        return this.f11773a.isValid();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final boolean l() {
        return this.f11773a.setHasOverlappingRendering(true);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void m() {
        this.f11773a.setRotationX(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final boolean n() {
        return this.f11777f;
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final int o() {
        return this.c;
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void p() {
        this.f11773a.setRotationY(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void q(float f10) {
        this.f11773a.setScaleX(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void r() {
        this.f11773a.setLayerType(0);
        this.f11773a.setHasOverlappingRendering(true);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final boolean t() {
        return this.f11773a.getClipToOutline();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void u(float f10) {
        this.f11773a.setCameraDistance(-f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void v(Matrix matrix) {
        this.f11773a.getMatrix(matrix);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void w(int i3) {
        this.f11774b += i3;
        this.f11775d += i3;
        this.f11773a.offsetLeftAndRight(i3);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final int x() {
        return this.f11776e;
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void y(float f10) {
        this.f11773a.setRotation(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void z(float f10) {
        this.f11773a.setPivotX(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void s(androidx.compose.ui.graphics.Q q3) {
    }
}
