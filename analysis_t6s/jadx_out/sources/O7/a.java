package O7;

import L7.c;
import b3.s;
import com.facebook.imagepipeline.cache.g;
import com.facebook.imagepipeline.cache.m;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Event implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f3899b = new s(4);
    public static final e c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f3900d = new g(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f3901e = new m(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3902a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i3, int i10, int i11) {
        super(i3, i10);
        this.f3902a = i11;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final short getCoalescingKey() {
        switch (this.f3902a) {
        }
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.Event
    /* JADX INFO: renamed from: getEventData */
    public final WritableMap getAccessibilityEventData() {
        switch (this.f3902a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return Arguments.createMap();
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final String getEventName() {
        switch (this.f3902a) {
            case 0:
                return "topDidAppear";
            case 1:
                return "topDidDisappear";
            case 2:
                return "topWillAppear";
            default:
                return "topWillDisappear";
        }
    }

    @Override // L7.c
    public final String m() {
        switch (this.f3902a) {
            case 0:
                return "onDidAppear";
            case 1:
                return "onDidDisappear";
            case 2:
                return "onWillAppear";
            default:
                return "onWillDisappear";
        }
    }
}
