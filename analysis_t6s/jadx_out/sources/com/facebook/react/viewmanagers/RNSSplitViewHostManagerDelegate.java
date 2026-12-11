package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSSplitViewHostManagerInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RNSSplitViewHostManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSSplitViewHostManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSSplitViewHostManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t3, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "preferredSplitBehavior":
                ((RNSSplitViewHostManagerInterface) this.mViewManager).setPreferredSplitBehavior(t3, (String) obj);
                break;
            case "orientation":
                ((RNSSplitViewHostManagerInterface) this.mViewManager).setOrientation(t3, (String) obj);
                break;
            case "primaryEdge":
                ((RNSSplitViewHostManagerInterface) this.mViewManager).setPrimaryEdge(t3, (String) obj);
                break;
            case "showInspector":
                ((RNSSplitViewHostManagerInterface) this.mViewManager).setShowInspector(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "showSecondaryToggleButton":
                ((RNSSplitViewHostManagerInterface) this.mViewManager).setShowSecondaryToggleButton(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "preferredDisplayMode":
                ((RNSSplitViewHostManagerInterface) this.mViewManager).setPreferredDisplayMode(t3, (String) obj);
                break;
            case "presentsWithGesture":
                ((RNSSplitViewHostManagerInterface) this.mViewManager).setPresentsWithGesture(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "displayModeButtonVisibility":
                ((RNSSplitViewHostManagerInterface) this.mViewManager).setDisplayModeButtonVisibility(t3, (String) obj);
                break;
            case "columnMetrics":
                ((RNSSplitViewHostManagerInterface) this.mViewManager).setColumnMetrics(t3, (ReadableMap) obj);
                break;
            default:
                super.kotlinCompat$setProperty(t3, str, obj);
                break;
        }
    }
}
