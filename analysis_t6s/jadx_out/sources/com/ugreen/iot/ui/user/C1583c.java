package com.ugreen.iot.ui.user;

import android.content.Intent;
import android.net.Uri;
import java.io.Serializable;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1583c implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.f f28987b;
    public final /* synthetic */ Serializable c;

    public /* synthetic */ C1583c(AboutActivity aboutActivity, String str) {
        this.f28986a = 1;
        this.f28987b = aboutActivity;
        this.c = str;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f28986a;
        kotlin.m mVar = kotlin.m.f33901a;
        com.ugreen.iot.base.f fVar = this.f28987b;
        Serializable serializable = this.c;
        switch (i3) {
            case 0:
                return AboutActivity$showTipDialog$1.invokeSuspend$lambda$1$lambda$0((String) serializable, (AboutActivity) fVar);
            case 1:
                int i10 = AboutActivity.f28843v;
                ((AboutActivity) fVar).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) serializable)));
                return mVar;
            default:
                LoginActivity loginActivity = (LoginActivity) fVar;
                int i11 = LoginActivity.f28905u;
                if (((Ref$BooleanRef) serializable).element) {
                    loginActivity.startActivity(new Intent(loginActivity, (Class<?>) ForgotPasswordActivity.class));
                }
                return mVar;
        }
    }

    public /* synthetic */ C1583c(Serializable serializable, com.ugreen.iot.base.f fVar, int i3) {
        this.f28986a = i3;
        this.c = serializable;
        this.f28987b = fVar;
    }
}
