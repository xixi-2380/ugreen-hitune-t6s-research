package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.NativeViewHierarchyOptimizer;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactPropGroup;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends LayoutShadowNode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f26812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f26813b;
    public final float[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f26814d;

    public m() {
        int[] iArr = ViewProps.PADDING_MARGIN_SPACING_TYPES;
        this.f26813b = new float[iArr.length];
        this.c = new float[iArr.length];
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f26813b[i3] = Float.NaN;
            this.c[i3] = Float.NaN;
        }
    }

    public static float a(SafeAreaViewEdgeModes safeAreaViewEdgeModes, float f10, float f11) {
        if (safeAreaViewEdgeModes == SafeAreaViewEdgeModes.OFF) {
            return f11;
        }
        return safeAreaViewEdgeModes == SafeAreaViewEdgeModes.MAXIMUM ? Math.max(f10, f11) : f10 + f11;
    }

    public final void b() {
        k kVar = this.f26812a;
        if (kVar == null) {
            return;
        }
        SafeAreaViewMode safeAreaViewMode = kVar.f26811b;
        SafeAreaViewMode safeAreaViewMode2 = SafeAreaViewMode.PADDING;
        float[] fArr = safeAreaViewMode == safeAreaViewMode2 ? this.f26813b : this.c;
        float f10 = fArr[8];
        if (Float.isNaN(f10)) {
            f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        }
        float f11 = f10;
        float f12 = f11;
        float f13 = f12;
        float f14 = fArr[7];
        if (!Float.isNaN(f14)) {
            f10 = f14;
            f12 = f10;
        }
        float f15 = fArr[6];
        if (!Float.isNaN(f15)) {
            f11 = f15;
            f13 = f11;
        }
        float f16 = fArr[1];
        if (!Float.isNaN(f16)) {
            f10 = f16;
        }
        float f17 = fArr[2];
        if (!Float.isNaN(f17)) {
            f11 = f17;
        }
        float f18 = fArr[3];
        if (!Float.isNaN(f18)) {
            f12 = f18;
        }
        float f19 = fArr[0];
        if (!Float.isNaN(f19)) {
            f13 = f19;
        }
        float pixelFromDIP = PixelUtil.toPixelFromDIP(f10);
        float pixelFromDIP2 = PixelUtil.toPixelFromDIP(f11);
        float pixelFromDIP3 = PixelUtil.toPixelFromDIP(f12);
        float pixelFromDIP4 = PixelUtil.toPixelFromDIP(f13);
        j jVar = kVar.c;
        SafeAreaViewEdgeModes safeAreaViewEdgeModes = jVar.f26809d;
        SafeAreaViewEdgeModes safeAreaViewEdgeModes2 = jVar.c;
        SafeAreaViewEdgeModes safeAreaViewEdgeModes3 = jVar.f26808b;
        SafeAreaViewEdgeModes safeAreaViewEdgeModes4 = jVar.f26807a;
        a aVar = kVar.f26810a;
        if (safeAreaViewMode == safeAreaViewMode2) {
            super.setPadding(1, a(safeAreaViewEdgeModes4, aVar.f26785a, pixelFromDIP));
            super.setPadding(2, a(safeAreaViewEdgeModes3, aVar.f26786b, pixelFromDIP2));
            super.setPadding(3, a(safeAreaViewEdgeModes2, aVar.c, pixelFromDIP3));
            super.setPadding(0, a(safeAreaViewEdgeModes, aVar.f26787d, pixelFromDIP4));
            return;
        }
        super.setMargin(1, a(safeAreaViewEdgeModes4, aVar.f26785a, pixelFromDIP));
        super.setMargin(2, a(safeAreaViewEdgeModes3, aVar.f26786b, pixelFromDIP2));
        super.setMargin(3, a(safeAreaViewEdgeModes2, aVar.c, pixelFromDIP3));
        super.setMargin(0, a(safeAreaViewEdgeModes, aVar.f26787d, pixelFromDIP4));
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public final void onBeforeLayout(NativeViewHierarchyOptimizer nativeViewHierarchyOptimizer) {
        kotlin.jvm.internal.h.g(nativeViewHierarchyOptimizer, "nativeViewHierarchyOptimizer");
        if (this.f26814d) {
            this.f26814d = false;
            b();
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public final void setLocalData(Object data) {
        SafeAreaViewMode safeAreaViewMode;
        kotlin.jvm.internal.h.g(data, "data");
        if (data instanceof k) {
            k kVar = this.f26812a;
            if (kVar != null && (safeAreaViewMode = kVar.f26811b) != ((k) data).f26811b) {
                if (safeAreaViewMode == SafeAreaViewMode.PADDING) {
                    float[] fArr = this.f26813b;
                    super.setPadding(1, fArr[1]);
                    super.setPadding(2, fArr[2]);
                    super.setPadding(3, fArr[3]);
                    super.setPadding(0, fArr[0]);
                } else {
                    float[] fArr2 = this.c;
                    super.setMargin(1, fArr2[1]);
                    super.setMargin(2, fArr2[2]);
                    super.setMargin(3, fArr2[3]);
                    super.setMargin(0, fArr2[0]);
                }
                markUpdated();
            }
            this.f26812a = (k) data;
            this.f26814d = false;
            b();
        }
    }

    @Override // com.facebook.react.uimanager.LayoutShadowNode
    @ReactPropGroup(names = {ViewProps.MARGIN, ViewProps.MARGIN_VERTICAL, ViewProps.MARGIN_HORIZONTAL, ViewProps.MARGIN_START, ViewProps.MARGIN_END, ViewProps.MARGIN_TOP, ViewProps.MARGIN_BOTTOM, ViewProps.MARGIN_LEFT, ViewProps.MARGIN_RIGHT})
    public void setMargins(int i3, Dynamic margin) {
        kotlin.jvm.internal.h.g(margin, "margin");
        this.c[ViewProps.PADDING_MARGIN_SPACING_TYPES[i3]] = margin.getType() == ReadableType.Number ? (float) margin.asDouble() : Float.NaN;
        super.setMargins(i3, margin);
        this.f26814d = true;
    }

    @Override // com.facebook.react.uimanager.LayoutShadowNode
    @ReactPropGroup(names = {ViewProps.PADDING, ViewProps.PADDING_VERTICAL, ViewProps.PADDING_HORIZONTAL, ViewProps.PADDING_START, ViewProps.PADDING_END, ViewProps.PADDING_TOP, ViewProps.PADDING_BOTTOM, ViewProps.PADDING_LEFT, ViewProps.PADDING_RIGHT})
    public void setPaddings(int i3, Dynamic padding) {
        kotlin.jvm.internal.h.g(padding, "padding");
        this.f26813b[ViewProps.PADDING_MARGIN_SPACING_TYPES[i3]] = padding.getType() == ReadableType.Number ? (float) padding.asDouble() : Float.NaN;
        super.setPaddings(i3, padding);
        this.f26814d = true;
    }
}
