package com.facebook.react.views.virtual;

import android.graphics.Rect;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/views/virtual/VirtualViewModeChangeEmitter;", "", "Lcom/facebook/react/views/virtual/VirtualViewMode;", RtspHeaders.Values.MODE, "Landroid/graphics/Rect;", "targetRect", "thresholdRect", "", "synchronous", "Lkotlin/m;", "emitModeChange", "(Lcom/facebook/react/views/virtual/VirtualViewMode;Landroid/graphics/Rect;Landroid/graphics/Rect;Z)V", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VirtualViewModeChangeEmitter {
    void emitModeChange(VirtualViewMode mode, Rect targetRect, Rect thresholdRect, boolean synchronous);
}
