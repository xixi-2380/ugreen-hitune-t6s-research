package com.ugreen.iot.ui.user;

import androidx.fragment.app.AbstractC0924k0;
import androidx.p011lifecycle.C0963v;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C1617f0;
import com.ugreen.iot.viewModel.q0;
import com.ugreen.uikit.dialog.C1713l;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class Y implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PersonalCenterActivityNew f28975b;

    public /* synthetic */ Y(PersonalCenterActivityNew personalCenterActivityNew, int i3) {
        this.f28974a = i3;
        this.f28975b = personalCenterActivityNew;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        String str2;
        int i3 = this.f28974a;
        int i10 = 5;
        String str3 = "";
        kotlin.m mVar = kotlin.m.f33901a;
        PersonalCenterActivityNew personalCenterActivityNew = this.f28975b;
        switch (i3) {
            case 0:
                HttpResult httpResult = (HttpResult) obj;
                int i11 = PersonalCenterActivityNew.x;
                if (httpResult instanceof HttpResult.Success) {
                    HttpResult.Success success = (HttpResult.Success) httpResult;
                    if (((BaseResponse) success.getData()).getCode() == 100000) {
                        q0 q0VarH = personalCenterActivityNew.H();
                        MMKV mmkv = personalCenterActivityNew.f28352b;
                        Integer num = (Integer) q0VarH.f29260b.b("key_is_upload_files");
                        if ((num != null ? num.intValue() : 0) == 1) {
                            String str4 = (String) personalCenterActivityNew.H().f29260b.b("key_access_url");
                            personalCenterActivityNew.f28935u = str4;
                            mmkv.m("pic", str4);
                            personalCenterActivityNew.M();
                        } else {
                            Integer num2 = (Integer) personalCenterActivityNew.H().f29260b.b("key_is_upload_files");
                            if ((num2 != null ? num2.intValue() : 0) == 2) {
                                mmkv.m("nickName", personalCenterActivityNew.H().i());
                                personalCenterActivityNew.H().f29260b.d(personalCenterActivityNew.H().i(), "key_nick_name");
                                personalCenterActivityNew.M();
                            }
                        }
                    } else if (((BaseResponse) success.getData()).getCode() == 200089 || ((BaseResponse) success.getData()).getCode() == 200090) {
                        C0963v c0963vH = androidx.p011lifecycle.A.h(personalCenterActivityNew);
                        Zc.e eVar = kotlinx.coroutines.L.f35054a;
                        kotlinx.coroutines.D.A(c0963vH, kotlinx.coroutines.internal.m.f35302a, null, new PersonalCenterActivityNew$initListener$2$1(personalCenterActivityNew, null), 2);
                    }
                } else {
                    if (!(httpResult instanceof HttpResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String string = personalCenterActivityNew.getString(R.string.no_network);
                    kotlin.jvm.internal.h.f(string, "getString(...)");
                    personalCenterActivityNew.v(string);
                }
                return mVar;
            case 1:
                return PersonalCenterActivityNew$initListener$1$1.invokeSuspend$lambda$1(personalCenterActivityNew, (C1713l) obj);
            case 2:
                int i12 = PersonalCenterActivityNew.x;
                if (((Boolean) obj).booleanValue()) {
                    C1617f0 c1617f0I = personalCenterActivityNew.I();
                    String str5 = (String) personalCenterActivityNew.H().f29260b.b("key_object_key");
                    if (str5 == null) {
                        str5 = "";
                    }
                    c1617f0I.E("", str5);
                } else {
                    String string2 = personalCenterActivityNew.getString(R.string.image_uploaded_failed);
                    kotlin.jvm.internal.h.f(string2, "getString(...)");
                    personalCenterActivityNew.v(string2);
                }
                return mVar;
            case 3:
                int i13 = PersonalCenterActivityNew.x;
                if (((Boolean) obj).booleanValue()) {
                    AbstractC0924k0 supportFragmentManager = personalCenterActivityNew.getSupportFragmentManager();
                    kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
                    com.ugreen.uikit.dialog.e0.d(supportFragmentManager, R.string.loading);
                } else {
                    com.ugreen.uikit.dialog.f0 f0Var = com.ugreen.uikit.dialog.e0.f29737a;
                    if (f0Var != null) {
                        f0Var.dismissAllowingStateLoss();
                    }
                    com.ugreen.uikit.dialog.e0.f29737a = null;
                }
                return mVar;
            case 4:
                String name = (String) obj;
                int i14 = PersonalCenterActivityNew.x;
                kotlin.jvm.internal.h.g(name, "name");
                if (!kotlin.text.q.N0(name)) {
                    personalCenterActivityNew.I().E(name, "");
                    personalCenterActivityNew.H().f29260b.d(name, "key_nick_name");
                    personalCenterActivityNew.M();
                }
                return mVar;
            case 5:
                List items = (List) obj;
                int i15 = PersonalCenterActivityNew.x;
                kotlin.jvm.internal.h.g(items, "items");
                com.ugreen.uikit.dialog.A a2 = (com.ugreen.uikit.dialog.A) kotlin.collections.s.E0(items);
                Object obj2 = a2 != null ? a2.f29651a : null;
                if (kotlin.jvm.internal.h.b(obj2, "camera")) {
                    personalCenterActivityNew.J(0);
                } else if (kotlin.jvm.internal.h.b(obj2, "album")) {
                    personalCenterActivityNew.J(1);
                }
                return mVar;
            case 6:
                C1713l show = (C1713l) obj;
                int i16 = PersonalCenterActivityNew.x;
                kotlin.jvm.internal.h.g(show, "$this$show");
                show.f29763a = new X(personalCenterActivityNew, i10);
                return mVar;
            case 7:
                com.ugreen.uikit.dialog.O showActionSheet = (com.ugreen.uikit.dialog.O) obj;
                int i17 = PersonalCenterActivityNew.x;
                kotlin.jvm.internal.h.g(showActionSheet, "$this$showActionSheet");
                showActionSheet.f29681e = new Y(personalCenterActivityNew, i10);
                return mVar;
            default:
                Result result = (Result) obj;
                int i18 = PersonalCenterActivityNew.x;
                if (Result.m715isSuccessimpl(result.getValue())) {
                    q0 q0VarH2 = personalCenterActivityNew.H();
                    Object value = result.getValue();
                    if (Result.m714isFailureimpl(value)) {
                        value = null;
                    }
                    c9.a aVar = (c9.a) value;
                    if (aVar == null || (str = aVar.f14187b) == null) {
                        str = "";
                    }
                    q0VarH2.f29260b.d(str, "key_access_url");
                    q0 q0VarH3 = personalCenterActivityNew.H();
                    Object value2 = result.getValue();
                    c9.a aVar2 = (c9.a) (Result.m714isFailureimpl(value2) ? null : value2);
                    if (aVar2 != null && (str2 = aVar2.f14186a) != null) {
                        str3 = str2;
                    }
                    q0VarH3.f29260b.d(str3, "key_object_key");
                } else {
                    String string3 = personalCenterActivityNew.getString(R.string.no_network);
                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                    personalCenterActivityNew.v(string3);
                }
                return mVar;
        }
    }
}
