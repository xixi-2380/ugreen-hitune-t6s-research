package com.swmansion.rnscreens;

import android.view.View;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.viewmanagers.RNSScreenStackManagerDelegate;
import com.facebook.react.viewmanagers.RNSScreenStackManagerInterface;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@ReactModule(name = ScreenStackViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0007\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u00012B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u0017\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020(H\u0014¢\u0006\u0004\b)\u0010*J\u001b\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020,0+H\u0016¢\u0006\u0004\b-\u0010.R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/swmansion/rnscreens/D;", "Lcom/facebook/react/viewmanagers/RNSScreenStackManagerInterface;", "<init>", "()V", "Lcom/swmansion/rnscreens/n;", "screen", "Lkotlin/m;", "prepareOutTransition", "(Lcom/swmansion/rnscreens/n;)V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/ThemedReactContext;", "reactContext", "createViewInstance", "(Lcom/facebook/react/uimanager/ThemedReactContext;)Lcom/swmansion/rnscreens/D;", "parent", "Landroid/view/View;", MapBundleKey.OfflineMapKey.OFFLINE_CHILD, "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "addView", "(Lcom/swmansion/rnscreens/D;Landroid/view/View;I)V", "removeViewAt", "(Lcom/swmansion/rnscreens/D;I)V", "invalidate", "getChildCount", "(Lcom/swmansion/rnscreens/D;)I", "getChildAt", "(Lcom/swmansion/rnscreens/D;I)Landroid/view/View;", "Lcom/facebook/react/bridge/ReactApplicationContext;", com.quick.qt.analytics.pro.j.al, "Lcom/facebook/react/uimanager/LayoutShadowNode;", "createShadowNodeInstance", "(Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/uimanager/LayoutShadowNode;", "", "needsCustomLayoutForChildren", "()Z", "Lcom/facebook/react/uimanager/ViewManagerDelegate;", "getDelegate", "()Lcom/facebook/react/uimanager/ViewManagerDelegate;", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "delegate", "Lcom/facebook/react/uimanager/ViewManagerDelegate;", "Companion", "com/swmansion/rnscreens/P", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenStackViewManager extends ViewGroupManager<D> implements RNSScreenStackManagerInterface<D> {
    public static final P Companion = new P();
    public static final String REACT_CLASS = "RNSScreenStack";
    private final ViewManagerDelegate<D> delegate;

    public ScreenStackViewManager() {
        super(null, 1, null);
        this.delegate = new RNSScreenStackManagerDelegate(this);
    }

    private final void prepareOutTransition(C1395n screen) {
        if (screen == null || screen.f26185p) {
            return;
        }
        screen.f26185p = true;
        screen.d(screen);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ViewManagerDelegate<D> getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return kotlin.collections.E.P(new Pair("topFinishTransitioning", kotlin.collections.E.P(new Pair("registrationName", "onFinishTransitioning"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        ConcurrentHashMap concurrentHashMap = NativeProxy.f26108a;
        NativeProxy.f26108a.clear();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.IViewManagerWithChildren
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public LayoutShadowNode createShadowNodeInstance(ReactApplicationContext context) {
        kotlin.jvm.internal.h.g(context, "context");
        return new U(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public D createViewInstance(ThemedReactContext reactContext) {
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        return new D(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(D parent, View child, int index) {
        kotlin.jvm.internal.h.g(parent, "parent");
        kotlin.jvm.internal.h.g(child, "child");
        if (child instanceof C1395n) {
            ConcurrentHashMap concurrentHashMap = NativeProxy.f26108a;
            C1395n c1395n = (C1395n) child;
            NativeProxy.f26108a.put(Integer.valueOf(c1395n.getId()), new WeakReference(c1395n));
            InterfaceC1405y interfaceC1405yA = parent.a(c1395n);
            c1395n.setFragmentWrapper(interfaceC1405yA);
            parent.f26194a.add(index, interfaceC1405yA);
            c1395n.setContainer(parent);
            parent.e();
            return;
        }
        throw new IllegalArgumentException("Attempt attach child that is not of type Screen");
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(D parent, int index) {
        kotlin.jvm.internal.h.g(parent, "parent");
        return ((ScreenFragment) ((InterfaceC1405y) parent.f26194a.get(index))).n();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(D parent) {
        kotlin.jvm.internal.h.g(parent, "parent");
        return parent.getScreenCount();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(D parent, int index) {
        kotlin.jvm.internal.h.g(parent, "parent");
        C1395n c1395nN = ((ScreenFragment) ((InterfaceC1405y) parent.f26194a.get(index))).n();
        prepareOutTransition(c1395nN);
        parent.i(index);
        ConcurrentHashMap concurrentHashMap = NativeProxy.f26108a;
        NativeProxy.f26108a.remove(Integer.valueOf(c1395nN.getId()));
    }
}
