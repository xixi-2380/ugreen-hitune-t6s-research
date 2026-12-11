package com.ugreen.iot.ui.user;

import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class Z implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PersonalInformationActivity f28977b;

    public /* synthetic */ Z(PersonalInformationActivity personalInformationActivity, int i3) {
        this.f28976a = i3;
        this.f28977b = personalInformationActivity;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f28976a;
        kotlin.m mVar = kotlin.m.f33901a;
        PersonalInformationActivity personalInformationActivity = this.f28977b;
        switch (i3) {
            case 0:
                int i10 = PersonalInformationActivity.f28937r;
                personalInformationActivity.I().u();
                MMKV mmkv = personalInformationActivity.f28352b;
                mmkv.m("userId", "");
                mmkv.m("token", "");
                mmkv.m("refreshToken", "");
                mmkv.m("account", "");
                mmkv.m("nickName", "");
                mmkv.m("realName", "");
                mmkv.m("pic", "");
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.i("BaseActivity2", "isLoginApp userId is null, token is null");
                personalInformationActivity.q();
                break;
            case 1:
                int i11 = PersonalInformationActivity.f28937r;
                personalInformationActivity.J(0);
                break;
            default:
                int i12 = PersonalInformationActivity.f28937r;
                personalInformationActivity.J(1);
                break;
        }
        return mVar;
    }
}
