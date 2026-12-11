package com.ugreen.iot.ui.user;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class PersonalCenterActivityNew$buildPersonalCenterItems$groups$3 extends FunctionReferenceImpl implements p051dc.a {
    public PersonalCenterActivityNew$buildPersonalCenterItems$groups$3(Object obj) {
        super(0, obj, PersonalCenterActivityNew.class, "openChangePasswordPage", "openChangePasswordPage()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m501invoke();
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m501invoke() {
        PersonalCenterActivityNew personalCenterActivityNew = (PersonalCenterActivityNew) this.receiver;
        int i3 = PersonalCenterActivityNew.x;
        if (personalCenterActivityNew.K()) {
            personalCenterActivityNew.L(new X(personalCenterActivityNew, 4));
        } else {
            personalCenterActivityNew.O();
        }
    }
}
