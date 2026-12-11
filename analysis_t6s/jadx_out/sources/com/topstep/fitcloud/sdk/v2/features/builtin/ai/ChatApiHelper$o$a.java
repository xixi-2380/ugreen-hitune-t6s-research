package com.topstep.fitcloud.sdk.v2.features.builtin.ai;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ChatApiHelper$o$a extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f26876a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatApiHelper$o$a(Function1 function1) {
        super(1);
        this.f26876a = function1;
    }

    public final void a(String it) {
        h.g(it, "it");
        this.f26876a.invoke(it);
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        String it = (String) obj;
        h.g(it, "it");
        this.f26876a.invoke(it);
        return m.f33901a;
    }
}
