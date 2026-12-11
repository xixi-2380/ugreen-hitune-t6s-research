package com.horcrux.svg;

import com.facebook.react.uimanager.ThemedReactContext;
import java.util.HashMap;

/* JADX INFO: renamed from: com.horcrux.svg.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1361s extends AbstractC1342e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f22444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FilterProperties$Units f22445b;
    public FilterProperties$Units c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FilterRegion f22446d;

    public C1361s(ThemedReactContext themedReactContext) {
        super(themedReactContext);
        this.f22444a = new HashMap();
        this.f22446d = new FilterRegion();
    }

    @Override // com.horcrux.svg.VirtualView
    public final void saveDefinition() {
        SvgView svgView;
        if (this.mName == null || (svgView = getSvgView()) == null) {
            return;
        }
        svgView.defineFilter(this, this.mName);
    }
}
