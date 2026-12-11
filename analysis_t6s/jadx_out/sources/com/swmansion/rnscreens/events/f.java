package com.swmansion.rnscreens.events;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f26162b;

    public f(int i3, int i10, int i11, boolean z10) {
        super(i3, i10);
        this.f26161a = i11;
        this.f26162b = z10;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final short getCoalescingKey() {
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(MapBundleKey.MapObjKey.OBJ_SL_INDEX, this.f26161a);
        writableMapCreateMap.putBoolean("isStable", this.f26162b);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final String getEventName() {
        return "topSheetDetentChanged";
    }
}
