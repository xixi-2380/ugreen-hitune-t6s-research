package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.VirtualViewExperimentalManagerInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class VirtualViewExperimentalManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & VirtualViewExperimentalManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public VirtualViewExperimentalManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t3, String str, Object obj) {
        str.getClass();
        if (str.equals("renderState")) {
            ((VirtualViewExperimentalManagerInterface) this.mViewManager).setRenderState(t3, obj != null ? ((Double) obj).intValue() : 0);
        } else if (str.equals("initialHidden")) {
            ((VirtualViewExperimentalManagerInterface) this.mViewManager).setInitialHidden(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
        } else {
            super.kotlinCompat$setProperty(t3, str, obj);
        }
    }
}
