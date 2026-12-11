package com.facebook.react.uimanager;

import android.widget.ImageView;
import com.facebook.react.uimanager.events.TouchEventType;
import com.facebook.react.views.textinput.ReactContentSizeChangedEvent;
import com.facebook.react.views.textinput.ReactTextChangedEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/facebook/react/uimanager/UIManagerModuleConstants;", "", "<init>", "()V", "bubblingEventTypeConstants", "", "", "directEventTypeConstants", "constants", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIManagerModuleConstants {
    public static final UIManagerModuleConstants INSTANCE = new UIManagerModuleConstants();
    public static final Map<String, Object> bubblingEventTypeConstants;
    public static final Map<String, Object> constants;
    public static final Map<String, Object> directEventTypeConstants;

    static {
        Pair pair = new Pair(ReactTextChangedEvent.EVENT_NAME, E.N(new Pair("phasedRegistrationNames", E.O(new Pair("bubbled", "onChange"), new Pair("captured", "onChangeCapture")))));
        Pair pair2 = new Pair("topSelect", E.N(new Pair("phasedRegistrationNames", E.O(new Pair("bubbled", "onSelect"), new Pair("captured", "onSelectCapture")))));
        TouchEventType.Companion companion = TouchEventType.INSTANCE;
        bubblingEventTypeConstants = E.O(pair, pair2, new Pair(companion.getJSEventName(TouchEventType.START), E.N(new Pair("phasedRegistrationNames", E.O(new Pair("bubbled", "onTouchStart"), new Pair("captured", "onTouchStartCapture"))))), new Pair(companion.getJSEventName(TouchEventType.MOVE), E.N(new Pair("phasedRegistrationNames", E.O(new Pair("bubbled", "onTouchMove"), new Pair("captured", "onTouchMoveCapture"))))), new Pair(companion.getJSEventName(TouchEventType.END), E.N(new Pair("phasedRegistrationNames", E.O(new Pair("bubbled", "onTouchEnd"), new Pair("captured", "onTouchEndCapture"))))), new Pair(companion.getJSEventName(TouchEventType.CANCEL), E.N(new Pair("phasedRegistrationNames", E.O(new Pair("bubbled", "onTouchCancel"), new Pair("captured", "onTouchCancelCapture"))))));
        directEventTypeConstants = E.O(new Pair(ReactContentSizeChangedEvent.EVENT_NAME, B.f("registrationName", "onContentSizeChange")), new Pair("topLayout", B.f("registrationName", "onLayout")), new Pair("topLoadingError", B.f("registrationName", "onLoadingError")), new Pair("topLoadingFinish", B.f("registrationName", "onLoadingFinish")), new Pair("topLoadingStart", B.f("registrationName", "onLoadingStart")), new Pair("topSelectionChange", B.f("registrationName", "onSelectionChange")), new Pair("topMessage", B.f("registrationName", "onMessage")), new Pair("topScrollBeginDrag", B.f("registrationName", "onScrollBeginDrag")), new Pair("topScrollEndDrag", B.f("registrationName", "onScrollEndDrag")), new Pair("topScroll", B.f("registrationName", "onScroll")), new Pair("topMomentumScrollBegin", B.f("registrationName", "onMomentumScrollBegin")), new Pair("topMomentumScrollEnd", B.f("registrationName", "onMomentumScrollEnd")));
        constants = E.O(new Pair("UIView", E.N(new Pair("ContentMode", E.O(new Pair("ScaleAspectFit", Integer.valueOf(ImageView.ScaleType.FIT_CENTER.ordinal())), new Pair("ScaleAspectFill", Integer.valueOf(ImageView.ScaleType.CENTER_CROP.ordinal())), new Pair("ScaleAspectCenter", Integer.valueOf(ImageView.ScaleType.CENTER_INSIDE.ordinal())))))), new Pair("StyleConstants", E.N(new Pair("PointerEventsValues", E.O(new Pair("none", Integer.valueOf(PointerEvents.NONE.ordinal())), new Pair("boxNone", Integer.valueOf(PointerEvents.BOX_NONE.ordinal())), new Pair("boxOnly", Integer.valueOf(PointerEvents.BOX_ONLY.ordinal())), new Pair("unspecified", Integer.valueOf(PointerEvents.AUTO.ordinal())))))), new Pair("AccessibilityEventTypes", E.O(new Pair("typeWindowStateChanged", 32), new Pair("typeViewFocused", 8), new Pair("typeViewClicked", 1))));
    }

    private UIManagerModuleConstants() {
    }
}
