package com.facebook.react.views.text.internal.span;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.ViewGroupClickEvent;
import com.quick.qt.analytics.pro.j;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012\"\u0004\b\u001b\u0010\u0006¨\u0006\u001c"}, d2 = {"Lcom/facebook/react/views/text/internal/span/ReactClickableSpan;", "Landroid/text/style/ClickableSpan;", "Lcom/facebook/react/views/text/internal/span/ReactSpan;", "", "reactTag", "<init>", "(I)V", "Landroid/view/View;", "view", "Lkotlin/m;", ViewProps.ON_CLICK, "(Landroid/view/View;)V", "Landroid/text/TextPaint;", j.aK, "updateDrawState", "(Landroid/text/TextPaint;)V", "I", "getReactTag", "()I", "", "isKeyboardFocused", "Z", "()Z", "setKeyboardFocused", "(Z)V", "focusBgColor", "getFocusBgColor", "setFocusBgColor", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactClickableSpan extends ClickableSpan implements ReactSpan {
    private int focusBgColor;
    private boolean isKeyboardFocused;
    private final int reactTag;

    public ReactClickableSpan(int i3) {
        this.reactTag = i3;
    }

    public final int getFocusBgColor() {
        return this.focusBgColor;
    }

    public final int getReactTag() {
        return this.reactTag;
    }

    /* JADX INFO: renamed from: isKeyboardFocused, reason: from getter */
    public final boolean getIsKeyboardFocused() {
        return this.isKeyboardFocused;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        h.g(view, "view");
        Context context = view.getContext();
        h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(reactContext, this.reactTag);
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new ViewGroupClickEvent(UIManagerHelper.getSurfaceId(reactContext), this.reactTag));
        }
    }

    public final void setFocusBgColor(int i3) {
        this.focusBgColor = i3;
    }

    public final void setKeyboardFocused(boolean z10) {
        this.isKeyboardFocused = z10;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds) {
        h.g(ds, "ds");
        if (this.isKeyboardFocused) {
            ds.bgColor = this.focusBgColor;
        }
    }
}
