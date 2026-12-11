package com.baidu.mapapi.map;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    WearMapView.OnDismissCallback f17738a;

    public SwipeDismissView(Context context, View view) {
        super(context);
        this.f17738a = null;
        a(context, view);
    }

    public void a(Context context, View view) {
        setOnTouchListener(new SwipeDismissTouchListener(view, new Object(), new z(this)));
    }

    public void setCallback(WearMapView.OnDismissCallback onDismissCallback) {
        this.f17738a = onDismissCallback;
    }

    public SwipeDismissView(Context context, AttributeSet attributeSet, View view) {
        super(context, attributeSet);
        this.f17738a = null;
        a(context, view);
    }

    public SwipeDismissView(Context context, AttributeSet attributeSet, int i3, View view) {
        super(context, attributeSet, i3);
        this.f17738a = null;
        a(context, view);
    }
}
