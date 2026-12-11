package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.ui.graphics.AbstractC0730m;
import androidx.compose.ui.graphics.C0721d;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B0 implements InterfaceC0805f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RenderNode f11780a = AbstractC0730m.b();

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void A(float f10) {
        this.f11780a.setPivotY(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void B(float f10) {
        this.f11780a.setScaleY(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void C(Outline outline) {
        this.f11780a.setOutline(outline);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void D(G1.d dVar, androidx.compose.ui.graphics.M m2, Function1 function1) {
        RecordingCanvas recordingCanvasBeginRecording = this.f11780a.beginRecording();
        C0721d c0721d = (C0721d) dVar.f2105b;
        Canvas canvas = c0721d.f11234a;
        c0721d.f11234a = recordingCanvasBeginRecording;
        if (m2 != null) {
            c0721d.m();
            c0721d.o(m2);
        }
        function1.invoke(c0721d);
        if (m2 != null) {
            c0721d.h();
        }
        ((C0721d) dVar.f2105b).f11234a = canvas;
        this.f11780a.endRecording();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void E(float f10) {
        this.f11780a.setAlpha(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void F(int i3) {
        this.f11780a.setAmbientShadowColor(i3);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void G() {
        this.f11780a.setTranslationX(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final int H() {
        return this.f11780a.getRight();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void I(boolean z10) {
        this.f11780a.setClipToOutline(z10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void J(int i3) {
        this.f11780a.setSpotShadowColor(i3);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final float K() {
        return this.f11780a.getElevation();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final float a() {
        return this.f11780a.getAlpha();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void b(Canvas canvas) {
        canvas.drawRenderNode(this.f11780a);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final int c() {
        return this.f11780a.getLeft();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void d(float f10) {
        this.f11780a.setTranslationY(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final int e() {
        return this.f11780a.getWidth();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void f(boolean z10) {
        this.f11780a.setClipToBounds(z10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final boolean g(int i3, int i10, int i11, int i12) {
        return this.f11780a.setPosition(i3, i10, i11, i12);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final int getHeight() {
        return this.f11780a.getHeight();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void h() {
        this.f11780a.discardDisplayList();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void i(float f10) {
        this.f11780a.setElevation(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void j(int i3) {
        this.f11780a.offsetTopAndBottom(i3);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final boolean k() {
        return this.f11780a.hasDisplayList();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final boolean l() {
        return this.f11780a.setHasOverlappingRendering(true);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void m() {
        this.f11780a.setRotationX(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final boolean n() {
        return this.f11780a.getClipToBounds();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final int o() {
        return this.f11780a.getTop();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void p() {
        this.f11780a.setRotationY(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void q(float f10) {
        this.f11780a.setScaleX(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void r() {
        RenderNode renderNode = this.f11780a;
        renderNode.setUseCompositingLayer(false, null);
        renderNode.setHasOverlappingRendering(true);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void s(androidx.compose.ui.graphics.Q q3) {
        if (Build.VERSION.SDK_INT >= 31) {
            C0.f11782a.a(this.f11780a, q3);
        }
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final boolean t() {
        return this.f11780a.getClipToOutline();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void u(float f10) {
        this.f11780a.setCameraDistance(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void v(Matrix matrix) {
        this.f11780a.getMatrix(matrix);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void w(int i3) {
        this.f11780a.offsetLeftAndRight(i3);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final int x() {
        return this.f11780a.getBottom();
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void y(float f10) {
        this.f11780a.setRotationZ(f10);
    }

    @Override // androidx.compose.ui.platform.InterfaceC0805f0
    public final void z(float f10) {
        this.f11780a.setPivotX(f10);
    }
}
