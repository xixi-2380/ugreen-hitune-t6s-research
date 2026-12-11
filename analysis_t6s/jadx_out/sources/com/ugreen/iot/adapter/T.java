package com.ugreen.iot.adapter;

import com.ugreen.care.domain.model.SelectorItemType;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class T extends com.ugreen.common.base.b {
    public final SelectorItemType c;

    public T(SelectorItemType type, Function1 function1) {
        kotlin.jvm.internal.h.g(type, "type");
        this.c = type;
        this.f27553b.add(new C1554s(SelectorAdapter$itemBinder$1.INSTANCE, new K5.d(this, 16), new Q(0, this, function1), 7));
    }
}
