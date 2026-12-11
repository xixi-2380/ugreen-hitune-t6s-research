package com.facebook.react.views.scroll;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.views.virtual.VirtualViewMode;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\nJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/facebook/react/views/scroll/VirtualViewContainerState;", "", "Landroid/view/ViewGroup;", "scrollView", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/facebook/react/views/scroll/VirtualView;", "virtualView", "Lkotlin/m;", "updateModes", "(Lcom/facebook/react/views/scroll/VirtualView;)V", "cleanup", "()V", "onChange", "remove", "updateState", "", "prerenderRatio", "D", "", "virtualViews", "Ljava/util/Set;", "Landroid/graphics/Rect;", "emptyRect", "Landroid/graphics/Rect;", "visibleRect", "prerenderRect", "Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;", "onWindowFocusChangeListener", "Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;", "Landroid/view/ViewGroup;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VirtualViewContainerState {
    private final Rect emptyRect;
    private final ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener;
    private final double prerenderRatio;
    private final Rect prerenderRect;
    private final ViewGroup scrollView;
    private final Set<VirtualView> virtualViews;
    private final Rect visibleRect;

    public VirtualViewContainerState(ViewGroup scrollView) {
        h.g(scrollView, "scrollView");
        this.prerenderRatio = ReactNativeFeatureFlags.virtualViewPrerenderRatio();
        this.virtualViews = new LinkedHashSet();
        this.emptyRect = new Rect();
        this.visibleRect = new Rect();
        this.prerenderRect = new Rect();
        a aVar = ReactNativeFeatureFlags.enableVirtualViewWindowFocusDetection() ? new a(this, 0) : null;
        this.onWindowFocusChangeListener = aVar;
        this.scrollView = scrollView;
        if (aVar != null) {
            scrollView.getViewTreeObserver().addOnWindowFocusChangeListener(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onWindowFocusChangeListener$lambda$0(VirtualViewContainerState virtualViewContainerState, boolean z10) {
        if (VirtualViewContainerKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            p252u2.a.a("VirtualViewContainerState:onWindowFocusChanged", "");
        }
        updateModes$default(virtualViewContainerState, null, 1, null);
    }

    private final void updateModes(VirtualView virtualView) {
        this.scrollView.getDrawingRect(this.visibleRect);
        if (this.visibleRect.isEmpty()) {
            if (VirtualViewContainerKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
                p252u2.a.a("VirtualViewContainerState:updateModes", "scrollView visibleRect is empty");
                return;
            }
            return;
        }
        this.prerenderRect.set(this.visibleRect);
        Rect rect = this.prerenderRect;
        rect.inset((int) (((double) (-rect.width())) * this.prerenderRatio), (int) (((double) (-this.prerenderRect.height())) * this.prerenderRatio));
        for (VirtualView virtualView2 : virtualView != null ? kotlin.reflect.full.a.H(virtualView) : this.virtualViews) {
            Rect containerRelativeRect = virtualView2.getContainerRelativeRect();
            VirtualViewMode virtualViewMode = VirtualViewMode.Hidden;
            Rect rect2 = this.emptyRect;
            if (VirtualViewContainerKt.rectsOverlap(containerRelativeRect, this.visibleRect)) {
                rect2 = this.visibleRect;
                virtualViewMode = (this.onWindowFocusChangeListener == null || this.scrollView.hasWindowFocus()) ? VirtualViewMode.Visible : VirtualViewMode.Prerender;
            } else if (VirtualViewContainerKt.rectsOverlap(containerRelativeRect, this.prerenderRect)) {
                virtualViewMode = VirtualViewMode.Prerender;
                rect2 = this.prerenderRect;
            }
            if (VirtualViewContainerKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
                p252u2.a.a("VirtualViewContainerState:updateModes", "virtualView=" + virtualView2.getVirtualViewID() + " mode=" + virtualViewMode + "  rect=" + containerRelativeRect + " thresholdRect=" + rect2);
            }
            virtualView2.onModeChange(virtualViewMode, rect2);
        }
    }

    public static /* synthetic */ void updateModes$default(VirtualViewContainerState virtualViewContainerState, VirtualView virtualView, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            virtualView = null;
        }
        virtualViewContainerState.updateModes(virtualView);
    }

    public final void cleanup() {
        if (this.onWindowFocusChangeListener != null) {
            this.scrollView.getViewTreeObserver().removeOnWindowFocusChangeListener(this.onWindowFocusChangeListener);
        }
    }

    public final void onChange(VirtualView virtualView) {
        h.g(virtualView, "virtualView");
        if (this.virtualViews.add(virtualView)) {
            if (VirtualViewContainerKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
                p252u2.a.a("VirtualViewContainerState:add", "virtualViewID=" + virtualView.getVirtualViewID());
            }
        } else if (VirtualViewContainerKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            p252u2.a.a("VirtualViewContainerState:update", "virtualViewID=" + virtualView.getVirtualViewID());
        }
        updateModes(virtualView);
    }

    public final void remove(VirtualView virtualView) {
        h.g(virtualView, "virtualView");
        this.virtualViews.remove(virtualView);
        if (VirtualViewContainerKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            p252u2.a.a("VirtualViewContainerState:remove", "virtualViewID=" + virtualView.getVirtualViewID());
        }
    }

    public final void updateState() {
        if (VirtualViewContainerKt.IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            p252u2.a.a("VirtualViewContainerState:updateState", "");
        }
        updateModes$default(this, null, 1, null);
    }
}
