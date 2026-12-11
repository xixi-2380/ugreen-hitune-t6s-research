package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.C0863b;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class N0 extends C0863b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0 f13364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f13365b = new WeakHashMap();

    public N0(O0 o3) {
        this.f13364a = o3;
    }

    @Override // androidx.core.view.C0863b
    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C0863b c0863b = (C0863b) this.f13365b.get(view);
        return c0863b != null ? c0863b.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // androidx.core.view.C0863b
    public final o0.h getAccessibilityNodeProvider(View view) {
        C0863b c0863b = (C0863b) this.f13365b.get(view);
        return c0863b != null ? c0863b.getAccessibilityNodeProvider(view) : super.getAccessibilityNodeProvider(view);
    }

    @Override // androidx.core.view.C0863b
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C0863b c0863b = (C0863b) this.f13365b.get(view);
        if (c0863b != null) {
            c0863b.onInitializeAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        }
    }

    @Override // androidx.core.view.C0863b
    public final void onInitializeAccessibilityNodeInfo(View view, o0.e eVar) {
        O0 o3 = this.f13364a;
        RecyclerView recyclerView = o3.f13370a;
        RecyclerView recyclerView2 = o3.f13370a;
        if (recyclerView.hasPendingAdapterUpdates() || recyclerView2.getLayoutManager() == null) {
            super.onInitializeAccessibilityNodeInfo(view, eVar);
            return;
        }
        recyclerView2.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, eVar);
        C0863b c0863b = (C0863b) this.f13365b.get(view);
        if (c0863b != null) {
            c0863b.onInitializeAccessibilityNodeInfo(view, eVar);
        } else {
            super.onInitializeAccessibilityNodeInfo(view, eVar);
        }
    }

    @Override // androidx.core.view.C0863b
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C0863b c0863b = (C0863b) this.f13365b.get(view);
        if (c0863b != null) {
            c0863b.onPopulateAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    @Override // androidx.core.view.C0863b
    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        C0863b c0863b = (C0863b) this.f13365b.get(viewGroup);
        return c0863b != null ? c0863b.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // androidx.core.view.C0863b
    public final boolean performAccessibilityAction(View view, int i3, Bundle bundle) {
        O0 o3 = this.f13364a;
        RecyclerView recyclerView = o3.f13370a;
        RecyclerView recyclerView2 = o3.f13370a;
        if (recyclerView.hasPendingAdapterUpdates() || recyclerView2.getLayoutManager() == null) {
            return super.performAccessibilityAction(view, i3, bundle);
        }
        C0863b c0863b = (C0863b) this.f13365b.get(view);
        if (c0863b != null) {
            if (c0863b.performAccessibilityAction(view, i3, bundle)) {
                return true;
            }
        } else if (super.performAccessibilityAction(view, i3, bundle)) {
            return true;
        }
        return recyclerView2.getLayoutManager().performAccessibilityActionForItem(view, i3, bundle);
    }

    @Override // androidx.core.view.C0863b
    public final void sendAccessibilityEvent(View view, int i3) {
        C0863b c0863b = (C0863b) this.f13365b.get(view);
        if (c0863b != null) {
            c0863b.sendAccessibilityEvent(view, i3);
        } else {
            super.sendAccessibilityEvent(view, i3);
        }
    }

    @Override // androidx.core.view.C0863b
    public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        C0863b c0863b = (C0863b) this.f13365b.get(view);
        if (c0863b != null) {
            c0863b.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        } else {
            super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        }
    }
}
