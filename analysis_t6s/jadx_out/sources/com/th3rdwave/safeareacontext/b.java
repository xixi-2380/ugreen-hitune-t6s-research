package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.events.Event;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f26788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f26789b;

    public b(int i3, int i10, a aVar, c cVar) {
        super(i3, i10);
        this.f26788a = aVar;
        this.f26789b = cVar;
    }

    @Override // com.facebook.react.uimanager.events.Event
    /* JADX INFO: renamed from: getEventData */
    public final WritableMap getAccessibilityEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putMap("insets", com.bumptech.glide.e.r(this.f26788a));
        c rect = this.f26789b;
        kotlin.jvm.internal.h.g(rect, "rect");
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putDouble("x", PixelUtil.toDIPFromPixel(rect.f26790a));
        writableMapCreateMap2.putDouble("y", PixelUtil.toDIPFromPixel(rect.f26791b));
        writableMapCreateMap2.putDouble("width", PixelUtil.toDIPFromPixel(rect.c));
        writableMapCreateMap2.putDouble("height", PixelUtil.toDIPFromPixel(rect.f26792d));
        writableMapCreateMap.putMap("frame", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final String getEventName() {
        return "topInsetsChange";
    }
}
