package com.swmansion.rnscreens.events;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f26157b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final short f26158d;

    public d(int i3, int i10, float f10, boolean z10, boolean z11, short s10) {
        super(i3, i10);
        this.f26156a = f10;
        this.f26157b = z10;
        this.c = z11;
        this.f26158d = s10;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final short getCoalescingKey() {
        return this.f26158d;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, this.f26156a);
        writableMapCreateMap.putInt("closing", this.f26157b ? 1 : 0);
        writableMapCreateMap.putInt("goingForward", this.c ? 1 : 0);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final String getEventName() {
        return "topTransitionProgress";
    }
}
