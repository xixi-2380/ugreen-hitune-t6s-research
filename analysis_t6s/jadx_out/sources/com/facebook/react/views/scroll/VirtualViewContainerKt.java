package com.facebook.react.views.scroll;

import android.graphics.Rect;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011"}, d2 = {"Landroid/graphics/Rect;", "rect1", "rect2", "", "rectsOverlap", "(Landroid/graphics/Rect;Landroid/graphics/Rect;)Z", "", "subtag", "Lkotlin/Function0;", "block", "Lkotlin/m;", "debugLog", "(Ljava/lang/String;Ldc/a;)V", "DEBUG_TAG", "Ljava/lang/String;", "IS_DEBUG_BUILD", "Z", "ReactAndroid_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VirtualViewContainerKt {
    private static final String DEBUG_TAG = "VirtualViewContainerState";
    private static final boolean IS_DEBUG_BUILD;

    static {
        IS_DEBUG_BUILD = ReactBuildConfig.DEBUG || ReactBuildConfig.IS_INTERNAL_BUILD || ReactBuildConfig.ENABLE_PERFETTO;
    }

    public static final void debugLog(String subtag, p051dc.a block) {
        h.g(subtag, "subtag");
        h.g(block, "block");
        if (IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            p252u2.a.a("VirtualViewContainerState:".concat(subtag), (String) block.invoke());
        }
    }

    public static /* synthetic */ void debugLog$default(String subtag, p051dc.a block, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            block = new p051dc.a() { // from class: com.facebook.react.views.scroll.VirtualViewContainerKt.debugLog.1
                @Override // p051dc.a
                public final String invoke() {
                    return "";
                }
            };
        }
        h.g(subtag, "subtag");
        h.g(block, "block");
        if (IS_DEBUG_BUILD && ReactNativeFeatureFlags.enableVirtualViewDebugFeatures()) {
            p252u2.a.a("VirtualViewContainerState:".concat(subtag), (String) block.invoke());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rectsOverlap(Rect rect, Rect rect2) {
        return rect.top < rect2.bottom && rect2.top < rect.bottom && rect.left < rect2.right && rect2.left < rect.right;
    }
}
