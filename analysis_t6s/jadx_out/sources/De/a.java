package De;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.textinput.ReactTextChangedEvent;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WritableMap f1158b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i3, int i10, WritableMap writableMap, int i11) {
        super(i3, i10);
        this.f1157a = i11;
        this.f1158b = writableMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public boolean canCoalesce() {
        switch (this.f1157a) {
            case 6:
                return false;
            case 7:
                return false;
            case 8:
                return false;
            case 9:
                return false;
            case 10:
                return false;
            case 11:
                return false;
            case 12:
                return false;
            case 13:
                return false;
            case 14:
                return false;
            case 15:
                return false;
            case 16:
                return false;
            default:
                return super.canCoalesce();
        }
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void dispatch(RCTEventEmitter rctEventEmitter) {
        switch (this.f1157a) {
            case 6:
                h.g(rctEventEmitter, "rctEventEmitter");
                rctEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), this.f1158b);
                break;
            case 7:
                h.g(rctEventEmitter, "rctEventEmitter");
                rctEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), this.f1158b);
                break;
            case 8:
                h.g(rctEventEmitter, "rctEventEmitter");
                rctEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), this.f1158b);
                break;
            case 9:
                h.g(rctEventEmitter, "rctEventEmitter");
                rctEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), this.f1158b);
                break;
            case 10:
                h.g(rctEventEmitter, "rctEventEmitter");
                rctEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), this.f1158b);
                break;
            case 11:
                h.g(rctEventEmitter, "rctEventEmitter");
                rctEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), this.f1158b);
                break;
            case 12:
                h.g(rctEventEmitter, "rctEventEmitter");
                rctEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), this.f1158b);
                break;
            case 13:
                h.g(rctEventEmitter, "rctEventEmitter");
                rctEventEmitter.receiveEvent(getViewTag(), "topMessage", this.f1158b);
                break;
            case 14:
                h.g(rctEventEmitter, "rctEventEmitter");
                rctEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), this.f1158b);
                break;
            case 15:
                h.g(rctEventEmitter, "rctEventEmitter");
                rctEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), this.f1158b);
                break;
            case 16:
                h.g(rctEventEmitter, "rctEventEmitter");
                rctEventEmitter.receiveEvent(getViewTag(), "topShouldStartLoadWithRequest", this.f1158b);
                break;
            default:
                super.dispatch(rctEventEmitter);
                break;
        }
    }

    @Override // com.facebook.react.uimanager.events.Event
    public short getCoalescingKey() {
        switch (this.f1157a) {
            case 6:
                return (short) 0;
            case 7:
                return (short) 0;
            case 8:
                return (short) 0;
            case 9:
                return (short) 0;
            case 10:
                return (short) 0;
            case 11:
                return (short) 0;
            case 12:
                return (short) 0;
            case 13:
                return (short) 0;
            case 14:
                return (short) 0;
            case 15:
                return (short) 0;
            case 16:
                return (short) 0;
            default:
                return super.getCoalescingKey();
        }
    }

    @Override // com.facebook.react.uimanager.events.Event
    public WritableMap getEventData() {
        switch (this.f1157a) {
            case 0:
                return this.f1158b;
            case 1:
                return this.f1158b;
            case 2:
                return this.f1158b;
            case 3:
                return this.f1158b;
            case 4:
                return this.f1158b;
            case 5:
                return this.f1158b;
            default:
                return super.getEventData();
        }
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final String getEventName() {
        switch (this.f1157a) {
            case 0:
                return ReactTextChangedEvent.EVENT_NAME;
            case 1:
                return "onCompletion";
            case 2:
                return "onFailure";
            case 3:
                return "onProgress";
            case 4:
                return "onStart";
            case 5:
                return "onSuccess";
            case 6:
                return "topLoadingSubResourceError";
            case 7:
                return "topCustomMenuSelection";
            case 8:
                return "topHttpError";
            case 9:
                return "topLoadingError";
            case 10:
                return "topLoadingFinish";
            case 11:
                return "topLoadingProgress";
            case 12:
                return "topLoadingStart";
            case 13:
                return "topMessage";
            case 14:
                return "topOpenWindow";
            case 15:
                return "topRenderProcessGone";
            default:
                return "topShouldStartLoadWithRequest";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i3, WritableMap writableMap, int i10, boolean z10) {
        super(i3);
        this.f1157a = i10;
        this.f1158b = writableMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(WritableMap mEventData, int i3, int i10) {
        super(i3);
        this.f1157a = i10;
        switch (i10) {
            case 16:
                super(i3);
                this.f1158b = mEventData;
                mEventData.putString("navigationType", "other");
                mEventData.putBoolean("isTopFrame", true);
                break;
            default:
                h.g(mEventData, "mEventData");
                this.f1158b = mEventData;
                break;
        }
    }
}
