package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RNPDFPdfViewManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNPDFPdfViewManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNPDFPdfViewManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: receiveCommand */
    public void kotlinCompat$receiveCommand(T t3, String str, ReadableArray readableArray) {
        str.getClass();
        if (str.equals("setNativePage")) {
            ((RNPDFPdfViewManagerInterface) this.mViewManager).setNativePage(t3, readableArray.getInt(0));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t3, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -2012158909:
                if (str.equals("spacing")) {
                    b10 = 0;
                }
                break;
            case -1790919953:
                if (str.equals("enablePaging")) {
                    b10 = 1;
                }
                break;
            case -1379690984:
                if (str.equals("minScale")) {
                    b10 = 2;
                }
                break;
            case -1151046732:
                if (str.equals("scrollEnabled")) {
                    b10 = 3;
                }
                break;
            case -922092170:
                if (str.equals("showsVerticalScrollIndicator")) {
                    b10 = 4;
                }
                break;
            case -657951334:
                if (str.equals("enableAnnotationRendering")) {
                    b10 = 5;
                }
                break;
            case -631667225:
                if (str.equals("enableRTL")) {
                    b10 = 6;
                }
                break;
            case 3433103:
                if (str.equals("page")) {
                    b10 = 7;
                }
                break;
            case 3433509:
                if (str.equals("path")) {
                    b10 = 8;
                }
                break;
            case 109250890:
                if (str.equals("scale")) {
                    b10 = 9;
                }
                break;
            case 396505670:
                if (str.equals("maxScale")) {
                    b10 = 10;
                }
                break;
            case 902106275:
                if (str.equals("fitPolicy")) {
                    b10 = 11;
                }
                break;
            case 913503991:
                if (str.equals("singlePage")) {
                    b10 = 12;
                }
                break;
            case 1216985755:
                if (str.equals("password")) {
                    b10 = 13;
                }
                break;
            case 1308044823:
                if (str.equals("enableAntialiasing")) {
                    b10 = 14;
                }
                break;
            case 1387629604:
                if (str.equals("horizontal")) {
                    b10 = 15;
                }
                break;
            case 1539343426:
                if (str.equals("enableDoubleTapZoom")) {
                    b10 = 16;
                }
                break;
            case 1915931784:
                if (str.equals("showsHorizontalScrollIndicator")) {
                    b10 = 17;
                }
                break;
        }
        float fFloatValue = CropImageView.DEFAULT_ASPECT_RATIO;
        switch (b10) {
            case 0:
                ((RNPDFPdfViewManagerInterface) this.mViewManager).setSpacing(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 1:
                ((RNPDFPdfViewManagerInterface) this.mViewManager).setEnablePaging(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 2:
                RNPDFPdfViewManagerInterface rNPDFPdfViewManagerInterface = (RNPDFPdfViewManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNPDFPdfViewManagerInterface.setMinScale(t3, fFloatValue);
                break;
            case 3:
                ((RNPDFPdfViewManagerInterface) this.mViewManager).setScrollEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 4:
                ((RNPDFPdfViewManagerInterface) this.mViewManager).setShowsVerticalScrollIndicator(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 5:
                ((RNPDFPdfViewManagerInterface) this.mViewManager).setEnableAnnotationRendering(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 6:
                ((RNPDFPdfViewManagerInterface) this.mViewManager).setEnableRTL(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 7:
                ((RNPDFPdfViewManagerInterface) this.mViewManager).setPage(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 8:
                ((RNPDFPdfViewManagerInterface) this.mViewManager).setPath(t3, obj != null ? (String) obj : null);
                break;
            case 9:
                RNPDFPdfViewManagerInterface rNPDFPdfViewManagerInterface2 = (RNPDFPdfViewManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNPDFPdfViewManagerInterface2.setScale(t3, fFloatValue);
                break;
            case 10:
                RNPDFPdfViewManagerInterface rNPDFPdfViewManagerInterface3 = (RNPDFPdfViewManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNPDFPdfViewManagerInterface3.setMaxScale(t3, fFloatValue);
                break;
            case 11:
                ((RNPDFPdfViewManagerInterface) this.mViewManager).setFitPolicy(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 12:
                ((RNPDFPdfViewManagerInterface) this.mViewManager).setSinglePage(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 13:
                ((RNPDFPdfViewManagerInterface) this.mViewManager).setPassword(t3, obj != null ? (String) obj : null);
                break;
            case 14:
                ((RNPDFPdfViewManagerInterface) this.mViewManager).setEnableAntialiasing(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 15:
                ((RNPDFPdfViewManagerInterface) this.mViewManager).setHorizontal(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 16:
                ((RNPDFPdfViewManagerInterface) this.mViewManager).setEnableDoubleTapZoom(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 17:
                ((RNPDFPdfViewManagerInterface) this.mViewManager).setShowsHorizontalScrollIndicator(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.kotlinCompat$setProperty(t3, str, obj);
                break;
        }
    }
}
