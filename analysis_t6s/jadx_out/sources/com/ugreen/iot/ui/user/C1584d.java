package com.ugreen.iot.ui.user;

import com.ugreen.uikit.dialog.C1713l;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1584d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28990a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AboutActivity f28991b;
    public final /* synthetic */ String c;

    public /* synthetic */ C1584d(AboutActivity aboutActivity, String str) {
        this.f28991b = aboutActivity;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f28990a) {
            case 0:
                return AboutActivity$showTipDialog$1.invokeSuspend$lambda$1(this.c, this.f28991b, (C1713l) obj);
            default:
                return AboutActivity$startShareLog$1.AnonymousClass1.invokeSuspend$lambda$1(this.f28991b, this.c, (String) obj);
        }
    }

    public /* synthetic */ C1584d(String str, AboutActivity aboutActivity) {
        this.c = str;
        this.f28991b = aboutActivity;
    }
}
