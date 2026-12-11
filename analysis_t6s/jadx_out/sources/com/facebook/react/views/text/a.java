package com.facebook.react.views.text;

import C3.b;
import C3.f;
import C3.g;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaNodeJNIBase;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements f, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ReactTextShadowNode f20393a;

    public /* synthetic */ a(ReactTextShadowNode reactTextShadowNode) {
        this.f20393a = reactTextShadowNode;
    }

    @Override // C3.f
    public long measure(g gVar, float f10, YogaMeasureMode yogaMeasureMode, float f11, YogaMeasureMode yogaMeasureMode2) {
        return ReactTextShadowNode.textMeasureFunction$lambda$2(this.f20393a, (YogaNodeJNIBase) gVar, f10, yogaMeasureMode, f11, yogaMeasureMode2);
    }
}
