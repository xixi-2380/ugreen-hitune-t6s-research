package com.github.douglasjunior.reactNativePdfRenderer.modules;

import A0.a;
import L3.g;
import L3.i;
import android.text.TextUtils;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.viewmanagers.RNPdfRendererViewManagerInterface;
import com.github.douglasjunior.reactNativePdfRenderer.b;
import com.github.douglasjunior.reactNativePdfRenderer.c;
import com.github.douglasjunior.reactNativePdfRenderer.d;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@ReactModule(name = "RNPdfRendererView")
public class PdfRendererViewManager extends SimpleViewManager<i> implements RNPdfRendererViewManagerInterface<i>, g {
    private final ReactApplicationContext mReactApplicationContext;

    public PdfRendererViewManager(ReactApplicationContext reactApplicationContext) {
        this.mReactApplicationContext = reactApplicationContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onError, reason: merged with bridge method [inline-methods] */
    public void lambda$setParams$0(i iVar) {
        sendEvent(iVar, new c(UIManagerHelper.getSurfaceId(this.mReactApplicationContext), iVar.getId(), 0));
    }

    private void sendEvent(i iVar, Event<?> event) {
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(this.mReactApplicationContext, iVar.getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(event);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return d.a();
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNPdfRendererView";
    }

    @Override // L3.g
    public void onPageChange(i iVar, int i3, int i10) {
        sendEvent(iVar, new b(UIManagerHelper.getSurfaceId(this.mReactApplicationContext), iVar.getId(), i3, i10));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public i createViewInstance(ThemedReactContext themedReactContext) {
        return new i(this.mReactApplicationContext, this);
    }

    @Override // com.facebook.react.viewmanagers.RNPdfRendererViewManagerInterface
    @ReactProp(name = "distanceBetweenPages")
    public void setDistanceBetweenPages(i iVar, float f10) {
        iVar.setDistanceBetweenPages(f10);
    }

    @Override // com.facebook.react.viewmanagers.RNPdfRendererViewManagerInterface
    @ReactProp(name = "maxPageResolution")
    public void setMaxPageResolution(i iVar, float f10) {
        iVar.setMaxPageResolution(f10);
    }

    @Override // com.facebook.react.viewmanagers.RNPdfRendererViewManagerInterface
    @ReactProp(name = "params")
    public void setParams(final i iVar, ReadableMap readableMap) {
        final a aVar = new a(12, this, iVar);
        if (readableMap == null) {
            return;
        }
        String string = readableMap.getString("source");
        final boolean z10 = readableMap.hasKey("singlePage") && readableMap.getBoolean("singlePage");
        final float fFloatValue = readableMap.hasKey("maxZoom") ? Double.valueOf(readableMap.getDouble("maxZoom")).floatValue() : 5.0f;
        if (TextUtils.isEmpty(string)) {
            return;
        }
        final File file = new File(string.replace("file://", ""));
        iVar.post(new Runnable() { // from class: com.github.douglasjunior.reactNativePdfRenderer.a
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                i iVar2 = iVar;
                boolean z11 = z10;
                float f10 = fFloatValue;
                File file2 = file;
                try {
                    iVar2.setSinglePage(z11);
                    iVar2.setMaxZoom(f10);
                    iVar2.setOverScrollMode(z11 ? 2 : 1);
                    iVar2.c(file2);
                    iVar2.f3187g = false;
                    iVar2.requestLayout();
                } catch (IOException unused) {
                    aVar.run();
                }
            }
        });
    }
}
