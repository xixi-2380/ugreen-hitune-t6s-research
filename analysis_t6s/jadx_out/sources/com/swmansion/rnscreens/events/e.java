package com.swmansion.rnscreens.events;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.quick.qt.analytics.pro.j;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Serializable f26160b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i3, int i10, Serializable serializable, int i11) {
        super(i3, i10);
        this.f26159a = i11;
        this.f26160b = serializable;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final short getCoalescingKey() {
        switch (this.f26159a) {
        }
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final WritableMap getEventData() {
        switch (this.f26159a) {
            case 0:
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("text", (String) this.f26160b);
                return writableMapCreateMap;
            case 1:
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putString("text", (String) this.f26160b);
                return writableMapCreateMap2;
            default:
                WritableMap writableMapCreateMap3 = Arguments.createMap();
                writableMapCreateMap3.putString(j.ai, ((Throwable) this.f26160b).getMessage());
                return writableMapCreateMap3;
        }
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final String getEventName() {
        switch (this.f26159a) {
            case 0:
                return "topChangeText";
            case 1:
                return "topSearchButtonPress";
            default:
                return "topAnimationFailure";
        }
    }
}
