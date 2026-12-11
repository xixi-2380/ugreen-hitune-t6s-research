package com.ugreen.iot.ui.user;

import androidx.recyclerview.widget.M0;
import com.ugreen.uikit.widget.UListItemView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1602w extends M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UListItemView f29048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f29049b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1602w(UListItemView uListItemView, Function1 onClick) {
        super(uListItemView);
        kotlin.jvm.internal.h.g(onClick, "onClick");
        this.f29048a = uListItemView;
        this.f29049b = onClick;
    }
}
