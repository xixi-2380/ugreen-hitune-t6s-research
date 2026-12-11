package com.ugreen.iot.ui.user;

import com.ugreen.uikit.dialog.C1713l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1599t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29044b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C1599t(int i3, Object obj, Object obj2) {
        this.f29043a = i3;
        this.f29044b = obj;
        this.c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f29043a;
        Object obj2 = this.c;
        Object obj3 = this.f29044b;
        switch (i3) {
            case 0:
                return ConnectUsActivity$startShareLog$1.AnonymousClass1.invokeSuspend$lambda$1((ConnectUsActivity) obj3, (String) obj2, (String) obj);
            default:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj3;
                C1713l show = (C1713l) obj;
                int i10 = LoginActivity.f28905u;
                kotlin.jvm.internal.h.g(show, "$this$show");
                show.f29763a = new C1585e(ref$BooleanRef, 3);
                show.f29765d = new C1583c(ref$BooleanRef, (LoginActivity) obj2, 2);
                return kotlin.m.f33901a;
        }
    }
}
