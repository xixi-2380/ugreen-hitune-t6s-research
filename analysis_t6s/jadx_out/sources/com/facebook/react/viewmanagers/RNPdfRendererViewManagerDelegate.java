package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNPdfRendererViewManagerInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RNPdfRendererViewManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNPdfRendererViewManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNPdfRendererViewManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t3, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -995427962:
                if (str.equals("params")) {
                    b10 = 0;
                }
                break;
            case -762428641:
                if (str.equals("maxPageResolution")) {
                    b10 = 1;
                }
                break;
            case 699560241:
                if (str.equals("distanceBetweenPages")) {
                    b10 = 2;
                }
                break;
        }
        switch (b10) {
            case 0:
                ((RNPdfRendererViewManagerInterface) this.mViewManager).setParams(t3, (ReadableMap) obj);
                break;
            case 1:
                ((RNPdfRendererViewManagerInterface) this.mViewManager).setMaxPageResolution(t3, obj != null ? ((Double) obj).floatValue() : Float.NaN);
                break;
            case 2:
                ((RNPdfRendererViewManagerInterface) this.mViewManager).setDistanceBetweenPages(t3, obj != null ? ((Double) obj).floatValue() : Float.NaN);
                break;
            default:
                super.kotlinCompat$setProperty(t3, str, obj);
                break;
        }
    }
}
