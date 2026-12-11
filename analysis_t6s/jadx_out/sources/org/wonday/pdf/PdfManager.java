package org.wonday.pdf;

import android.content.Context;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.viewmanagers.RNPDFPdfViewManagerDelegate;
import com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface;
import com.github.barteksc.pdfviewer.util.FitPolicy;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@ReactModule(name = PdfManager.REACT_CLASS)
public class PdfManager extends SimpleViewManager<a> implements RNPDFPdfViewManagerInterface<a> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String REACT_CLASS = "RNPDFPdfView";
    private Context context;
    private final ViewManagerDelegate<a> mDelegate = new RNPDFPdfViewManagerDelegate(this);
    private a pdfView;

    public PdfManager() {
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ViewManagerDelegate<a> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(a aVar) {
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    public void setShowsHorizontalScrollIndicator(a aVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    public void setShowsVerticalScrollIndicator(a aVar, boolean z10) {
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public a createViewInstance(ThemedReactContext themedReactContext) {
        a aVar = new a(themedReactContext);
        aVar.f36917N = 1;
        aVar.f36918O = false;
        aVar.f36919P = 1.0f;
        aVar.f36920Q = 1.0f;
        aVar.f36921R = 3.0f;
        aVar.f36923T = 10;
        aVar.f36924U = "";
        aVar.V = true;
        aVar.f36925W = true;
        aVar.f36926a0 = true;
        aVar.f36927b0 = false;
        aVar.f36928c0 = false;
        aVar.f36929d0 = false;
        aVar.f36930e0 = FitPolicy.WIDTH;
        aVar.f36931f0 = false;
        aVar.f36932g0 = true;
        aVar.f36933h0 = false;
        aVar.f36934i0 = CropImageView.DEFAULT_ASPECT_RATIO;
        aVar.f36935j0 = CropImageView.DEFAULT_ASPECT_RATIO;
        aVar.k0 = CropImageView.DEFAULT_ASPECT_RATIO;
        aVar.f36936l0 = 0;
        aVar.f36937m0 = 0;
        this.pdfView = aVar;
        return aVar;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(a aVar) {
        super.onAfterUpdateTransaction(aVar);
        aVar.v();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(a aVar, String str, ReadableArray readableArray) {
        R5.a.h(aVar);
        if ("setNativePage".equals(str)) {
            R5.a.h(readableArray);
            setNativePage(aVar, readableArray.getInt(0));
        }
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "enableAnnotationRendering")
    public void setEnableAnnotationRendering(a aVar, boolean z10) {
        aVar.setEnableAnnotationRendering(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "enableAntialiasing")
    public void setEnableAntialiasing(a aVar, boolean z10) {
        aVar.setEnableAntialiasing(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "enableDoubleTapZoom")
    public void setEnableDoubleTapZoom(a aVar, boolean z10) {
        aVar.setEnableDoubleTapZoom(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "enablePaging")
    public void setEnablePaging(a aVar, boolean z10) {
        aVar.setEnablePaging(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "enableRTL")
    public void setEnableRTL(a aVar, boolean z10) {
        this.pdfView.setEnableRTL(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "fitPolicy")
    public void setFitPolicy(a aVar, int i3) {
        aVar.setFitPolicy(i3);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "horizontal")
    public void setHorizontal(a aVar, boolean z10) {
        aVar.setHorizontal(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "maxScale")
    public void setMaxScale(a aVar, float f10) {
        aVar.setMaxScale(f10);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "minScale")
    public void setMinScale(a aVar, float f10) {
        aVar.setMinScale(f10);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    public void setNativePage(a aVar, int i3) {
        this.pdfView.setPage(i3);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "page")
    public void setPage(a aVar, int i3) {
        aVar.setPage(i3);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "password")
    public void setPassword(a aVar, String str) {
        aVar.setPassword(str);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "path")
    public void setPath(a aVar, String str) {
        aVar.setPath(str);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "scale")
    public void setScale(a aVar, float f10) {
        aVar.setScale(f10);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "scrollEnabled")
    public void setScrollEnabled(a aVar, boolean z10) {
        this.pdfView.setScrollEnabled(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "singlePage")
    public void setSinglePage(a aVar, boolean z10) {
        aVar.setSinglePage(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface
    @ReactProp(name = "spacing")
    public void setSpacing(a aVar, int i3) {
        aVar.setSpacing(i3);
    }

    public PdfManager(ReactApplicationContext reactApplicationContext) {
        this.context = reactApplicationContext;
    }
}
