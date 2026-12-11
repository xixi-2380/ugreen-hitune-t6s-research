package com.facebook.react.uimanager;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.bridge.UiThreadUtil;
import com.ugreen.iot.ui.dialog.demo.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B'\b\u0016\u0012\u001c\u0010\t\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\b\u0000\u0012\u00020\b\u0012\u0006\b\u0000\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\u0004\u0010\nB'\b\u0016\u0012\u001c\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0007\u0018\u00010\u000b¢\u0006\u0004\b\u0004\u0010\u000eJ!\u0010\u0010\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00072\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0011J!\u0010\u0013\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0016H\u0017¢\u0006\u0004\b!\u0010\u001aR(\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00070\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%¨\u0006&"}, d2 = {"Lcom/facebook/react/uimanager/ViewManagerRegistry;", "Landroid/content/ComponentCallbacks2;", "Lcom/facebook/react/uimanager/ViewManagerResolver;", "viewManagerResolver", "<init>", "(Lcom/facebook/react/uimanager/ViewManagerResolver;)V", "", "Lcom/facebook/react/uimanager/ViewManager;", "", "viewManagerList", "(Ljava/util/List;)V", "", "", "viewManagerMap", "(Ljava/util/Map;)V", "className", "getViewManagerFromResolver", "(Ljava/lang/String;)Lcom/facebook/react/uimanager/ViewManager;", TmpConstant.PROPERTY_IDENTIFIER_GET, "getViewManagerIfExists", "", "surfaceId", "Lkotlin/m;", "onSurfaceStopped", "(I)V", "invalidate", "()V", MapBundleKey.MapObjKey.OBJ_LEVEL, "onTrimMemory", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "", "viewManagersMap", "Ljava/util/Map;", "Lcom/facebook/react/uimanager/ViewManagerResolver;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewManagerRegistry implements ComponentCallbacks2 {
    private final ViewManagerResolver viewManagerResolver;
    private final Map<String, ViewManager<?, ?>> viewManagersMap;

    public ViewManagerRegistry(ViewManagerResolver viewManagerResolver) {
        h.g(viewManagerResolver, "viewManagerResolver");
        this.viewManagersMap = new LinkedHashMap();
        this.viewManagerResolver = viewManagerResolver;
    }

    private final ViewManager<?, ?> getViewManagerFromResolver(String className) {
        ViewManagerResolver viewManagerResolver = this.viewManagerResolver;
        ViewManager<?, ?> viewManager = viewManagerResolver != null ? viewManagerResolver.getViewManager(className) : null;
        if (viewManager != null) {
            this.viewManagersMap.put(className, viewManager);
        }
        return viewManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m invalidate$lambda$9(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewManager) it.next()).invalidate();
        }
        return m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m onSurfaceStopped$lambda$6(List list, int i3) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewManager) it.next()).onSurfaceStopped(i3);
        }
        return m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m onTrimMemory$lambda$12(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewManager) it.next()).trimMemory();
        }
        return m.f33901a;
    }

    public final synchronized ViewManager<?, ?> get(String className) {
        try {
            h.g(className, "className");
            ViewManager<?, ?> viewManager = this.viewManagersMap.get(className);
            if (viewManager != null) {
                return viewManager;
            }
            String strConcat = "RCT".concat(className);
            ViewManager<?, ?> viewManager2 = this.viewManagersMap.get(strConcat);
            if (viewManager2 != null) {
                return viewManager2;
            }
            if (this.viewManagerResolver == null) {
                throw new IllegalViewOperationException("No ViewManager found for class ".concat(className));
            }
            ViewManager<?, ?> viewManagerFromResolver = getViewManagerFromResolver(className);
            if (viewManagerFromResolver != null) {
                return viewManagerFromResolver;
            }
            ViewManager<?, ?> viewManagerFromResolver2 = getViewManagerFromResolver(strConcat);
            if (viewManagerFromResolver2 != null) {
                return viewManagerFromResolver2;
            }
            throw new IllegalViewOperationException("Can't find ViewManager '" + className + "' nor '" + strConcat + "' in ViewManagerRegistry, existing names are: " + this.viewManagerResolver.getViewManagerNames());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ViewManager<?, ?> getViewManagerIfExists(String className) {
        h.g(className, "className");
        ViewManager<?, ?> viewManager = this.viewManagersMap.get(className);
        if (viewManager != null) {
            return viewManager;
        }
        return this.viewManagerResolver != null ? getViewManagerFromResolver(className) : null;
    }

    public final void invalidate() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.viewManagersMap.values());
        }
        a aVar = new a(0, arrayList);
        if (UiThreadUtil.isOnUiThread()) {
            aVar.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new com.facebook.react.packagerconnection.a(aVar, 3));
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        h.g(newConfig, "newConfig");
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        onTrimMemory(40);
    }

    public final void onSurfaceStopped(int surfaceId) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.viewManagersMap.values());
        }
        b bVar = new b(arrayList, surfaceId, 9);
        if (UiThreadUtil.isOnUiThread()) {
            bVar.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new com.facebook.react.packagerconnection.a(bVar, 5));
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.viewManagersMap.values());
        }
        a aVar = new a(1, arrayList);
        if (UiThreadUtil.isOnUiThread()) {
            aVar.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new com.facebook.react.packagerconnection.a(aVar, 4));
        }
    }

    public ViewManagerRegistry(List<? extends ViewManager> viewManagerList) {
        h.g(viewManagerList, "viewManagerList");
        int iM = E.M(u.h0(viewManagerList));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM < 16 ? 16 : iM);
        for (Object obj : viewManagerList) {
            linkedHashMap.put(((ViewManager) obj).getName(), obj);
        }
        this.viewManagersMap = E.U(linkedHashMap);
        this.viewManagerResolver = null;
    }

    public ViewManagerRegistry(Map<String, ? extends ViewManager<?, ?>> map) {
        this.viewManagersMap = map != null ? E.U(map) : new LinkedHashMap();
        this.viewManagerResolver = null;
    }
}
