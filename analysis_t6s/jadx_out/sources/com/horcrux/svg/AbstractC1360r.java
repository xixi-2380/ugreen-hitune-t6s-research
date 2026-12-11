package com.horcrux.svg;

import android.graphics.Bitmap;
import com.facebook.react.bridge.ReactContext;
import java.util.HashMap;

/* JADX INFO: renamed from: com.horcrux.svg.r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1360r extends AbstractC1342e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FilterRegion f22443b;

    public AbstractC1360r(ReactContext reactContext) {
        super(reactContext);
        this.f22443b = new FilterRegion();
    }

    public static Bitmap c(HashMap map, Bitmap bitmap, String str) {
        Bitmap bitmap2 = str != null ? (Bitmap) map.get(str) : null;
        return bitmap2 != null ? bitmap2 : bitmap;
    }

    public abstract Bitmap b(HashMap map, Bitmap bitmap);

    @Override // com.horcrux.svg.VirtualView
    public final void saveDefinition() {
    }
}
