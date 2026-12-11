package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.viewmanagers.RNSVGDefsManagerInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RNSVGDefsManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSVGDefsManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSVGDefsManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t3, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1267206133:
                if (str.equals(ViewProps.OPACITY)) {
                    b10 = 0;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b10 = 1;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b10 = 2;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b10 = 3;
                }
                break;
            case -293492298:
                if (str.equals(ViewProps.POINTER_EVENTS)) {
                    b10 = 4;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b10 = 5;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b10 = 6;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b10 = 7;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b10 = 8;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b10 = 9;
                }
                break;
            case 1671764162:
                if (str.equals(ViewProps.DISPLAY)) {
                    b10 = 10;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b10 = 11;
                }
                break;
        }
        switch (b10) {
            case 0:
                this.mViewManager.setOpacity(t3, obj == null ? 1.0f : ((Double) obj).floatValue());
                break;
            case 1:
                ((RNSVGDefsManagerInterface) this.mViewManager).setMatrix(t3, (ReadableArray) obj);
                break;
            case 2:
                ((RNSVGDefsManagerInterface) this.mViewManager).setMarkerEnd(t3, obj != null ? (String) obj : null);
                break;
            case 3:
                ((RNSVGDefsManagerInterface) this.mViewManager).setMarkerMid(t3, obj != null ? (String) obj : null);
                break;
            case 4:
                ((RNSVGDefsManagerInterface) this.mViewManager).setPointerEvents(t3, obj != null ? (String) obj : null);
                break;
            case 5:
                ((RNSVGDefsManagerInterface) this.mViewManager).setMask(t3, obj != null ? (String) obj : null);
                break;
            case 6:
                ((RNSVGDefsManagerInterface) this.mViewManager).setName(t3, obj != null ? (String) obj : null);
                break;
            case 7:
                ((RNSVGDefsManagerInterface) this.mViewManager).setMarkerStart(t3, obj != null ? (String) obj : null);
                break;
            case 8:
                ((RNSVGDefsManagerInterface) this.mViewManager).setClipPath(t3, obj != null ? (String) obj : null);
                break;
            case 9:
                ((RNSVGDefsManagerInterface) this.mViewManager).setClipRule(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 10:
                ((RNSVGDefsManagerInterface) this.mViewManager).setDisplay(t3, obj != null ? (String) obj : null);
                break;
            case 11:
                ((RNSVGDefsManagerInterface) this.mViewManager).setResponsible(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.kotlinCompat$setProperty(t3, str, obj);
                break;
        }
    }
}
