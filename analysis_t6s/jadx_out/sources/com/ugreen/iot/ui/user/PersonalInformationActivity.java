package com.ugreen.iot.ui.user;

import F9.C0217u;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.FileProvider;
import androidx.fragment.app.AbstractC0924k0;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.SelectMimeType;
import com.quick.qt.analytics.pro.az;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dev.C1571j;
import com.ugreen.iot.viewModel.C1617f0;
import com.ugreen.iot.viewModel.r0;
import com.yalantis.ucrop.UCrop;
import java.io.File;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/user/PersonalInformationActivity;", "Lcom/ugreen/iot/base/k;", "LF9/u;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PersonalInformationActivity extends com.ugreen.iot.base.k {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f28937r = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final I2.b f28938n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final I2.b f28939o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f28940p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Uri f28941q;

    public PersonalInformationActivity() {
        super(1);
        com.ugreen.iot.ui.fragment.datamanager.j jVar = new com.ugreen.iot.ui.fragment.datamanager.j(14);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar = null;
        this.f28938n = new I2.b(lVar.b(C1617f0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.PersonalInformationActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, jVar, new p051dc.a() { // from class: com.ugreen.iot.ui.user.PersonalInformationActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar2 = aVar;
                return (aVar2 == null || (cVar = (C0.c) aVar2.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cVar;
            }
        });
        this.f28939o = new I2.b(lVar.b(r0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.PersonalInformationActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.PersonalInformationActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.PersonalInformationActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar2 = aVar;
                return (aVar2 == null || (cVar = (C0.c) aVar2.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cVar;
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00a5  */
    @Override // com.ugreen.iot.base.o
    public final void C() {
        MMKV mmkv = this.f28352b;
        String strJ = mmkv.j("account", "");
        mmkv.j("countryId", "");
        String strJ2 = mmkv.j(az.f24035O, "");
        String strJ3 = mmkv.j(com.ugreen.common.g.f27622B, Locale.getDefault().getLanguage());
        this.f28940p = mmkv.j("pic", "");
        ((com.bumptech.glide.i) com.bumptech.glide.b.b(this).h(this).i(this.f28940p).b(com.bumptech.glide.request.f.t()).f(R.drawable.ic_avatar_default)).x(((C0217u) B()).c);
        ((C0217u) B()).f2026g.setText(strJ);
        ((C0217u) B()).f2027h.setText((String) H().f29264b.b("key_nick_name"));
        if (kotlin.text.q.z0(strJ3 == null ? "zh" : strJ3, "zh", false)) {
            ((C0217u) B()).f2025f.setText(strJ2);
        } else {
            if (strJ3 == null) {
                strJ3 = "zh";
            }
            if (kotlin.text.q.z0(strJ3, "zh-Hans", false)) {
                ((C0217u) B()).f2025f.setText(strJ2);
            } else {
                ((C0217u) B()).f2025f.setText(mmkv.j("countryEn", ""));
            }
        }
        final int i3 = 0;
        I().f29219m.e(this, new C1571j(new Function1(this) { // from class: com.ugreen.iot.ui.user.b0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ PersonalInformationActivity f28985b;

            {
                this.f28985b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String str;
                String str2;
                int i10 = i3;
                String str3 = "";
                kotlin.m mVar = kotlin.m.f33901a;
                PersonalInformationActivity personalInformationActivity = this.f28985b;
                switch (i10) {
                    case 0:
                        HttpResult httpResult = (HttpResult) obj;
                        int i11 = PersonalInformationActivity.f28937r;
                        if (!(httpResult instanceof HttpResult.Success)) {
                            if (!(httpResult instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string = personalInformationActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string, "getString(...)");
                            personalInformationActivity.v(string);
                        }
                        return mVar;
                    case 1:
                        HttpResult httpResult2 = (HttpResult) obj;
                        int i12 = PersonalInformationActivity.f28937r;
                        if (httpResult2 instanceof HttpResult.Success) {
                            if (((BaseResponse) ((HttpResult.Success) httpResult2).getData()).getCode() == 100000) {
                                r0 r0VarH = personalInformationActivity.H();
                                MMKV mmkv2 = personalInformationActivity.f28352b;
                                Integer num = (Integer) r0VarH.f29264b.b("key_is_upload_files");
                                if ((num != null ? num.intValue() : 0) == 1) {
                                    String str4 = (String) personalInformationActivity.H().f29264b.b("key_access_url");
                                    personalInformationActivity.f28940p = str4;
                                    mmkv2.m("pic", str4);
                                    ((com.bumptech.glide.i) com.bumptech.glide.b.b(personalInformationActivity).h(personalInformationActivity).i(personalInformationActivity.f28940p).b(com.bumptech.glide.request.f.t()).f(R.drawable.ic_avatar_default)).x(((C0217u) personalInformationActivity.B()).c);
                                } else {
                                    Integer num2 = (Integer) personalInformationActivity.H().f29264b.b("key_is_upload_files");
                                    if ((num2 != null ? num2.intValue() : 0) == 2) {
                                        mmkv2.m("nickName", (String) personalInformationActivity.H().f29264b.b("key_nick_name"));
                                        ((C0217u) personalInformationActivity.B()).f2027h.setText((String) personalInformationActivity.H().f29264b.b("key_nick_name"));
                                    }
                                }
                            }
                        } else {
                            if (!(httpResult2 instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string2 = personalInformationActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string2, "getString(...)");
                            personalInformationActivity.v(string2);
                        }
                        return mVar;
                    case 2:
                        Result result = (Result) obj;
                        int i13 = PersonalInformationActivity.f28937r;
                        if (Result.m715isSuccessimpl(result.getValue())) {
                            r0 r0VarH2 = personalInformationActivity.H();
                            Object value = result.getValue();
                            if (Result.m714isFailureimpl(value)) {
                                value = null;
                            }
                            c9.a aVar = (c9.a) value;
                            if (aVar == null || (str = aVar.f14187b) == null) {
                                str = "";
                            }
                            r0VarH2.f29264b.d(str, "key_access_url");
                            r0 r0VarH3 = personalInformationActivity.H();
                            Object value2 = result.getValue();
                            c9.a aVar2 = (c9.a) (Result.m714isFailureimpl(value2) ? null : value2);
                            if (aVar2 != null && (str2 = aVar2.f14186a) != null) {
                                str3 = str2;
                            }
                            r0VarH3.f29264b.d(str3, "key_object_key");
                        } else {
                            String string3 = personalInformationActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string3, "getString(...)");
                            personalInformationActivity.v(string3);
                        }
                        return mVar;
                    case 3:
                        int i14 = PersonalInformationActivity.f28937r;
                        if (((Boolean) obj).booleanValue()) {
                            C1617f0 c1617f0I = personalInformationActivity.I();
                            String str5 = (String) personalInformationActivity.H().f29264b.b("key_object_key");
                            kotlin.jvm.internal.h.d(str5);
                            c1617f0I.E("", str5);
                        } else {
                            String string4 = personalInformationActivity.getString(R.string.image_uploaded_failed);
                            kotlin.jvm.internal.h.f(string4, "getString(...)");
                            personalInformationActivity.v(string4);
                        }
                        return mVar;
                    default:
                        int i15 = PersonalInformationActivity.f28937r;
                        if (((Boolean) obj).booleanValue()) {
                            AbstractC0924k0 supportFragmentManager = personalInformationActivity.getSupportFragmentManager();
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
                }
            }
        }, 8));
        final int i10 = 1;
        I().w.e(this, new C1571j(new Function1(this) { // from class: com.ugreen.iot.ui.user.b0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ PersonalInformationActivity f28985b;

            {
                this.f28985b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String str;
                String str2;
                int i11 = i10;
                String str3 = "";
                kotlin.m mVar = kotlin.m.f33901a;
                PersonalInformationActivity personalInformationActivity = this.f28985b;
                switch (i11) {
                    case 0:
                        HttpResult httpResult = (HttpResult) obj;
                        int i12 = PersonalInformationActivity.f28937r;
                        if (!(httpResult instanceof HttpResult.Success)) {
                            if (!(httpResult instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string = personalInformationActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string, "getString(...)");
                            personalInformationActivity.v(string);
                        }
                        return mVar;
                    case 1:
                        HttpResult httpResult2 = (HttpResult) obj;
                        int i13 = PersonalInformationActivity.f28937r;
                        if (httpResult2 instanceof HttpResult.Success) {
                            if (((BaseResponse) ((HttpResult.Success) httpResult2).getData()).getCode() == 100000) {
                                r0 r0VarH = personalInformationActivity.H();
                                MMKV mmkv2 = personalInformationActivity.f28352b;
                                Integer num = (Integer) r0VarH.f29264b.b("key_is_upload_files");
                                if ((num != null ? num.intValue() : 0) == 1) {
                                    String str4 = (String) personalInformationActivity.H().f29264b.b("key_access_url");
                                    personalInformationActivity.f28940p = str4;
                                    mmkv2.m("pic", str4);
                                    ((com.bumptech.glide.i) com.bumptech.glide.b.b(personalInformationActivity).h(personalInformationActivity).i(personalInformationActivity.f28940p).b(com.bumptech.glide.request.f.t()).f(R.drawable.ic_avatar_default)).x(((C0217u) personalInformationActivity.B()).c);
                                } else {
                                    Integer num2 = (Integer) personalInformationActivity.H().f29264b.b("key_is_upload_files");
                                    if ((num2 != null ? num2.intValue() : 0) == 2) {
                                        mmkv2.m("nickName", (String) personalInformationActivity.H().f29264b.b("key_nick_name"));
                                        ((C0217u) personalInformationActivity.B()).f2027h.setText((String) personalInformationActivity.H().f29264b.b("key_nick_name"));
                                    }
                                }
                            }
                        } else {
                            if (!(httpResult2 instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string2 = personalInformationActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string2, "getString(...)");
                            personalInformationActivity.v(string2);
                        }
                        return mVar;
                    case 2:
                        Result result = (Result) obj;
                        int i14 = PersonalInformationActivity.f28937r;
                        if (Result.m715isSuccessimpl(result.getValue())) {
                            r0 r0VarH2 = personalInformationActivity.H();
                            Object value = result.getValue();
                            if (Result.m714isFailureimpl(value)) {
                                value = null;
                            }
                            c9.a aVar = (c9.a) value;
                            if (aVar == null || (str = aVar.f14187b) == null) {
                                str = "";
                            }
                            r0VarH2.f29264b.d(str, "key_access_url");
                            r0 r0VarH3 = personalInformationActivity.H();
                            Object value2 = result.getValue();
                            c9.a aVar2 = (c9.a) (Result.m714isFailureimpl(value2) ? null : value2);
                            if (aVar2 != null && (str2 = aVar2.f14186a) != null) {
                                str3 = str2;
                            }
                            r0VarH3.f29264b.d(str3, "key_object_key");
                        } else {
                            String string3 = personalInformationActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string3, "getString(...)");
                            personalInformationActivity.v(string3);
                        }
                        return mVar;
                    case 3:
                        int i15 = PersonalInformationActivity.f28937r;
                        if (((Boolean) obj).booleanValue()) {
                            C1617f0 c1617f0I = personalInformationActivity.I();
                            String str5 = (String) personalInformationActivity.H().f29264b.b("key_object_key");
                            kotlin.jvm.internal.h.d(str5);
                            c1617f0I.E("", str5);
                        } else {
                            String string4 = personalInformationActivity.getString(R.string.image_uploaded_failed);
                            kotlin.jvm.internal.h.f(string4, "getString(...)");
                            personalInformationActivity.v(string4);
                        }
                        return mVar;
                    default:
                        int i16 = PersonalInformationActivity.f28937r;
                        if (((Boolean) obj).booleanValue()) {
                            AbstractC0924k0 supportFragmentManager = personalInformationActivity.getSupportFragmentManager();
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
                }
            }
        }, 8));
        final int i11 = 2;
        I().f29229y.e(this, new C1571j(new Function1(this) { // from class: com.ugreen.iot.ui.user.b0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ PersonalInformationActivity f28985b;

            {
                this.f28985b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String str;
                String str2;
                int i12 = i11;
                String str3 = "";
                kotlin.m mVar = kotlin.m.f33901a;
                PersonalInformationActivity personalInformationActivity = this.f28985b;
                switch (i12) {
                    case 0:
                        HttpResult httpResult = (HttpResult) obj;
                        int i13 = PersonalInformationActivity.f28937r;
                        if (!(httpResult instanceof HttpResult.Success)) {
                            if (!(httpResult instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string = personalInformationActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string, "getString(...)");
                            personalInformationActivity.v(string);
                        }
                        return mVar;
                    case 1:
                        HttpResult httpResult2 = (HttpResult) obj;
                        int i14 = PersonalInformationActivity.f28937r;
                        if (httpResult2 instanceof HttpResult.Success) {
                            if (((BaseResponse) ((HttpResult.Success) httpResult2).getData()).getCode() == 100000) {
                                r0 r0VarH = personalInformationActivity.H();
                                MMKV mmkv2 = personalInformationActivity.f28352b;
                                Integer num = (Integer) r0VarH.f29264b.b("key_is_upload_files");
                                if ((num != null ? num.intValue() : 0) == 1) {
                                    String str4 = (String) personalInformationActivity.H().f29264b.b("key_access_url");
                                    personalInformationActivity.f28940p = str4;
                                    mmkv2.m("pic", str4);
                                    ((com.bumptech.glide.i) com.bumptech.glide.b.b(personalInformationActivity).h(personalInformationActivity).i(personalInformationActivity.f28940p).b(com.bumptech.glide.request.f.t()).f(R.drawable.ic_avatar_default)).x(((C0217u) personalInformationActivity.B()).c);
                                } else {
                                    Integer num2 = (Integer) personalInformationActivity.H().f29264b.b("key_is_upload_files");
                                    if ((num2 != null ? num2.intValue() : 0) == 2) {
                                        mmkv2.m("nickName", (String) personalInformationActivity.H().f29264b.b("key_nick_name"));
                                        ((C0217u) personalInformationActivity.B()).f2027h.setText((String) personalInformationActivity.H().f29264b.b("key_nick_name"));
                                    }
                                }
                            }
                        } else {
                            if (!(httpResult2 instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string2 = personalInformationActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string2, "getString(...)");
                            personalInformationActivity.v(string2);
                        }
                        return mVar;
                    case 2:
                        Result result = (Result) obj;
                        int i15 = PersonalInformationActivity.f28937r;
                        if (Result.m715isSuccessimpl(result.getValue())) {
                            r0 r0VarH2 = personalInformationActivity.H();
                            Object value = result.getValue();
                            if (Result.m714isFailureimpl(value)) {
                                value = null;
                            }
                            c9.a aVar = (c9.a) value;
                            if (aVar == null || (str = aVar.f14187b) == null) {
                                str = "";
                            }
                            r0VarH2.f29264b.d(str, "key_access_url");
                            r0 r0VarH3 = personalInformationActivity.H();
                            Object value2 = result.getValue();
                            c9.a aVar2 = (c9.a) (Result.m714isFailureimpl(value2) ? null : value2);
                            if (aVar2 != null && (str2 = aVar2.f14186a) != null) {
                                str3 = str2;
                            }
                            r0VarH3.f29264b.d(str3, "key_object_key");
                        } else {
                            String string3 = personalInformationActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string3, "getString(...)");
                            personalInformationActivity.v(string3);
                        }
                        return mVar;
                    case 3:
                        int i16 = PersonalInformationActivity.f28937r;
                        if (((Boolean) obj).booleanValue()) {
                            C1617f0 c1617f0I = personalInformationActivity.I();
                            String str5 = (String) personalInformationActivity.H().f29264b.b("key_object_key");
                            kotlin.jvm.internal.h.d(str5);
                            c1617f0I.E("", str5);
                        } else {
                            String string4 = personalInformationActivity.getString(R.string.image_uploaded_failed);
                            kotlin.jvm.internal.h.f(string4, "getString(...)");
                            personalInformationActivity.v(string4);
                        }
                        return mVar;
                    default:
                        int i17 = PersonalInformationActivity.f28937r;
                        if (((Boolean) obj).booleanValue()) {
                            AbstractC0924k0 supportFragmentManager = personalInformationActivity.getSupportFragmentManager();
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
                }
            }
        }, 8));
        final int i12 = 3;
        I().f29206A.e(this, new C1571j(new Function1(this) { // from class: com.ugreen.iot.ui.user.b0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ PersonalInformationActivity f28985b;

            {
                this.f28985b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String str;
                String str2;
                int i13 = i12;
                String str3 = "";
                kotlin.m mVar = kotlin.m.f33901a;
                PersonalInformationActivity personalInformationActivity = this.f28985b;
                switch (i13) {
                    case 0:
                        HttpResult httpResult = (HttpResult) obj;
                        int i14 = PersonalInformationActivity.f28937r;
                        if (!(httpResult instanceof HttpResult.Success)) {
                            if (!(httpResult instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string = personalInformationActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string, "getString(...)");
                            personalInformationActivity.v(string);
                        }
                        return mVar;
                    case 1:
                        HttpResult httpResult2 = (HttpResult) obj;
                        int i15 = PersonalInformationActivity.f28937r;
                        if (httpResult2 instanceof HttpResult.Success) {
                            if (((BaseResponse) ((HttpResult.Success) httpResult2).getData()).getCode() == 100000) {
                                r0 r0VarH = personalInformationActivity.H();
                                MMKV mmkv2 = personalInformationActivity.f28352b;
                                Integer num = (Integer) r0VarH.f29264b.b("key_is_upload_files");
                                if ((num != null ? num.intValue() : 0) == 1) {
                                    String str4 = (String) personalInformationActivity.H().f29264b.b("key_access_url");
                                    personalInformationActivity.f28940p = str4;
                                    mmkv2.m("pic", str4);
                                    ((com.bumptech.glide.i) com.bumptech.glide.b.b(personalInformationActivity).h(personalInformationActivity).i(personalInformationActivity.f28940p).b(com.bumptech.glide.request.f.t()).f(R.drawable.ic_avatar_default)).x(((C0217u) personalInformationActivity.B()).c);
                                } else {
                                    Integer num2 = (Integer) personalInformationActivity.H().f29264b.b("key_is_upload_files");
                                    if ((num2 != null ? num2.intValue() : 0) == 2) {
                                        mmkv2.m("nickName", (String) personalInformationActivity.H().f29264b.b("key_nick_name"));
                                        ((C0217u) personalInformationActivity.B()).f2027h.setText((String) personalInformationActivity.H().f29264b.b("key_nick_name"));
                                    }
                                }
                            }
                        } else {
                            if (!(httpResult2 instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string2 = personalInformationActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string2, "getString(...)");
                            personalInformationActivity.v(string2);
                        }
                        return mVar;
                    case 2:
                        Result result = (Result) obj;
                        int i16 = PersonalInformationActivity.f28937r;
                        if (Result.m715isSuccessimpl(result.getValue())) {
                            r0 r0VarH2 = personalInformationActivity.H();
                            Object value = result.getValue();
                            if (Result.m714isFailureimpl(value)) {
                                value = null;
                            }
                            c9.a aVar = (c9.a) value;
                            if (aVar == null || (str = aVar.f14187b) == null) {
                                str = "";
                            }
                            r0VarH2.f29264b.d(str, "key_access_url");
                            r0 r0VarH3 = personalInformationActivity.H();
                            Object value2 = result.getValue();
                            c9.a aVar2 = (c9.a) (Result.m714isFailureimpl(value2) ? null : value2);
                            if (aVar2 != null && (str2 = aVar2.f14186a) != null) {
                                str3 = str2;
                            }
                            r0VarH3.f29264b.d(str3, "key_object_key");
                        } else {
                            String string3 = personalInformationActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string3, "getString(...)");
                            personalInformationActivity.v(string3);
                        }
                        return mVar;
                    case 3:
                        int i17 = PersonalInformationActivity.f28937r;
                        if (((Boolean) obj).booleanValue()) {
                            C1617f0 c1617f0I = personalInformationActivity.I();
                            String str5 = (String) personalInformationActivity.H().f29264b.b("key_object_key");
                            kotlin.jvm.internal.h.d(str5);
                            c1617f0I.E("", str5);
                        } else {
                            String string4 = personalInformationActivity.getString(R.string.image_uploaded_failed);
                            kotlin.jvm.internal.h.f(string4, "getString(...)");
                            personalInformationActivity.v(string4);
                        }
                        return mVar;
                    default:
                        int i18 = PersonalInformationActivity.f28937r;
                        if (((Boolean) obj).booleanValue()) {
                            AbstractC0924k0 supportFragmentManager = personalInformationActivity.getSupportFragmentManager();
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
                }
            }
        }, 8));
        final int i13 = 4;
        I().k.e(this, new C1571j(new Function1(this) { // from class: com.ugreen.iot.ui.user.b0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ PersonalInformationActivity f28985b;

            {
                this.f28985b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String str;
                String str2;
                int i14 = i13;
                String str3 = "";
                kotlin.m mVar = kotlin.m.f33901a;
                PersonalInformationActivity personalInformationActivity = this.f28985b;
                switch (i14) {
                    case 0:
                        HttpResult httpResult = (HttpResult) obj;
                        int i15 = PersonalInformationActivity.f28937r;
                        if (!(httpResult instanceof HttpResult.Success)) {
                            if (!(httpResult instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string = personalInformationActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string, "getString(...)");
                            personalInformationActivity.v(string);
                        }
                        return mVar;
                    case 1:
                        HttpResult httpResult2 = (HttpResult) obj;
                        int i16 = PersonalInformationActivity.f28937r;
                        if (httpResult2 instanceof HttpResult.Success) {
                            if (((BaseResponse) ((HttpResult.Success) httpResult2).getData()).getCode() == 100000) {
                                r0 r0VarH = personalInformationActivity.H();
                                MMKV mmkv2 = personalInformationActivity.f28352b;
                                Integer num = (Integer) r0VarH.f29264b.b("key_is_upload_files");
                                if ((num != null ? num.intValue() : 0) == 1) {
                                    String str4 = (String) personalInformationActivity.H().f29264b.b("key_access_url");
                                    personalInformationActivity.f28940p = str4;
                                    mmkv2.m("pic", str4);
                                    ((com.bumptech.glide.i) com.bumptech.glide.b.b(personalInformationActivity).h(personalInformationActivity).i(personalInformationActivity.f28940p).b(com.bumptech.glide.request.f.t()).f(R.drawable.ic_avatar_default)).x(((C0217u) personalInformationActivity.B()).c);
                                } else {
                                    Integer num2 = (Integer) personalInformationActivity.H().f29264b.b("key_is_upload_files");
                                    if ((num2 != null ? num2.intValue() : 0) == 2) {
                                        mmkv2.m("nickName", (String) personalInformationActivity.H().f29264b.b("key_nick_name"));
                                        ((C0217u) personalInformationActivity.B()).f2027h.setText((String) personalInformationActivity.H().f29264b.b("key_nick_name"));
                                    }
                                }
                            }
                        } else {
                            if (!(httpResult2 instanceof HttpResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string2 = personalInformationActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string2, "getString(...)");
                            personalInformationActivity.v(string2);
                        }
                        return mVar;
                    case 2:
                        Result result = (Result) obj;
                        int i17 = PersonalInformationActivity.f28937r;
                        if (Result.m715isSuccessimpl(result.getValue())) {
                            r0 r0VarH2 = personalInformationActivity.H();
                            Object value = result.getValue();
                            if (Result.m714isFailureimpl(value)) {
                                value = null;
                            }
                            c9.a aVar = (c9.a) value;
                            if (aVar == null || (str = aVar.f14187b) == null) {
                                str = "";
                            }
                            r0VarH2.f29264b.d(str, "key_access_url");
                            r0 r0VarH3 = personalInformationActivity.H();
                            Object value2 = result.getValue();
                            c9.a aVar2 = (c9.a) (Result.m714isFailureimpl(value2) ? null : value2);
                            if (aVar2 != null && (str2 = aVar2.f14186a) != null) {
                                str3 = str2;
                            }
                            r0VarH3.f29264b.d(str3, "key_object_key");
                        } else {
                            String string3 = personalInformationActivity.getString(R.string.no_network);
                            kotlin.jvm.internal.h.f(string3, "getString(...)");
                            personalInformationActivity.v(string3);
                        }
                        return mVar;
                    case 3:
                        int i18 = PersonalInformationActivity.f28937r;
                        if (((Boolean) obj).booleanValue()) {
                            C1617f0 c1617f0I = personalInformationActivity.I();
                            String str5 = (String) personalInformationActivity.H().f29264b.b("key_object_key");
                            kotlin.jvm.internal.h.d(str5);
                            c1617f0I.E("", str5);
                        } else {
                            String string4 = personalInformationActivity.getString(R.string.image_uploaded_failed);
                            kotlin.jvm.internal.h.f(string4, "getString(...)");
                            personalInformationActivity.v(string4);
                        }
                        return mVar;
                    default:
                        int i19 = PersonalInformationActivity.f28937r;
                        if (((Boolean) obj).booleanValue()) {
                            AbstractC0924k0 supportFragmentManager = personalInformationActivity.getSupportFragmentManager();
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
                }
            }
        }, 8));
    }

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        setTitle(getString(R.string.personal_info_protection));
        o();
        if (((String) H().f29264b.b("key_nick_name")) == null) {
            r0 r0VarH = H();
            r0VarH.f29264b.d(this.f28352b.j("nickName", ""), "key_nick_name");
        }
        getSupportFragmentManager().g0("change_name_result", this, new d0(this));
        final int i3 = 0;
        ((C0217u) B()).f2022b.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.a0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ PersonalInformationActivity f28981b;

            {
                this.f28981b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i10 = i3;
                PersonalInformationActivity personalInformationActivity = this.f28981b;
                switch (i10) {
                    case 0:
                        int i11 = PersonalInformationActivity.f28937r;
                        String string = personalInformationActivity.getString(R.string.logout);
                        String string2 = personalInformationActivity.getString(R.string.signout_tips);
                        com.ugreen.iot.ui.dialog.C c = new com.ugreen.iot.ui.dialog.C();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("title", string);
                        bundle2.putString("tip", string2);
                        c.setArguments(bundle2);
                        c.f28569d = new Z(personalInformationActivity, 0);
                        c.show(personalInformationActivity.getSupportFragmentManager(), "LogOutDialog");
                        break;
                    case 1:
                        int i12 = PersonalInformationActivity.f28937r;
                        personalInformationActivity.H().f29264b.d(1, "key_is_upload_files");
                        String string3 = personalInformationActivity.getString(R.string.avatar_settings);
                        String string4 = personalInformationActivity.getString(R.string.takePhoto);
                        String string5 = personalInformationActivity.getString(R.string.album);
                        com.ugreen.iot.ui.dialog.y yVar = new com.ugreen.iot.ui.dialog.y();
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("title", string3);
                        bundle3.putString("one_name", string4);
                        bundle3.putString("two_name", string5);
                        yVar.setArguments(bundle3);
                        yVar.f28664d = new Z(personalInformationActivity, 1);
                        yVar.f28665e = new Z(personalInformationActivity, 2);
                        yVar.show(personalInformationActivity.getSupportFragmentManager(), "ImageSelectDialog");
                        break;
                    default:
                        int i13 = PersonalInformationActivity.f28937r;
                        personalInformationActivity.H().f29264b.d(2, "key_is_upload_files");
                        String string6 = personalInformationActivity.getString(R.string.change_nickname);
                        String str = (String) personalInformationActivity.H().f29264b.b("key_nick_name");
                        com.ugreen.iot.ui.dialog.i iVar = new com.ugreen.iot.ui.dialog.i();
                        Bundle bundle4 = new Bundle();
                        bundle4.putString("title", string6);
                        bundle4.putString("name", str);
                        bundle4.putString("tip", null);
                        iVar.setArguments(bundle4);
                        iVar.show(personalInformationActivity.getSupportFragmentManager(), "ChangeNameDialog");
                        break;
                }
            }
        });
        final int i10 = 1;
        ((C0217u) B()).f2023d.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.a0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ PersonalInformationActivity f28981b;

            {
                this.f28981b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                PersonalInformationActivity personalInformationActivity = this.f28981b;
                switch (i11) {
                    case 0:
                        int i12 = PersonalInformationActivity.f28937r;
                        String string = personalInformationActivity.getString(R.string.logout);
                        String string2 = personalInformationActivity.getString(R.string.signout_tips);
                        com.ugreen.iot.ui.dialog.C c = new com.ugreen.iot.ui.dialog.C();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("title", string);
                        bundle2.putString("tip", string2);
                        c.setArguments(bundle2);
                        c.f28569d = new Z(personalInformationActivity, 0);
                        c.show(personalInformationActivity.getSupportFragmentManager(), "LogOutDialog");
                        break;
                    case 1:
                        int i13 = PersonalInformationActivity.f28937r;
                        personalInformationActivity.H().f29264b.d(1, "key_is_upload_files");
                        String string3 = personalInformationActivity.getString(R.string.avatar_settings);
                        String string4 = personalInformationActivity.getString(R.string.takePhoto);
                        String string5 = personalInformationActivity.getString(R.string.album);
                        com.ugreen.iot.ui.dialog.y yVar = new com.ugreen.iot.ui.dialog.y();
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("title", string3);
                        bundle3.putString("one_name", string4);
                        bundle3.putString("two_name", string5);
                        yVar.setArguments(bundle3);
                        yVar.f28664d = new Z(personalInformationActivity, 1);
                        yVar.f28665e = new Z(personalInformationActivity, 2);
                        yVar.show(personalInformationActivity.getSupportFragmentManager(), "ImageSelectDialog");
                        break;
                    default:
                        int i14 = PersonalInformationActivity.f28937r;
                        personalInformationActivity.H().f29264b.d(2, "key_is_upload_files");
                        String string6 = personalInformationActivity.getString(R.string.change_nickname);
                        String str = (String) personalInformationActivity.H().f29264b.b("key_nick_name");
                        com.ugreen.iot.ui.dialog.i iVar = new com.ugreen.iot.ui.dialog.i();
                        Bundle bundle4 = new Bundle();
                        bundle4.putString("title", string6);
                        bundle4.putString("name", str);
                        bundle4.putString("tip", null);
                        iVar.setArguments(bundle4);
                        iVar.show(personalInformationActivity.getSupportFragmentManager(), "ChangeNameDialog");
                        break;
                }
            }
        });
        final int i11 = 2;
        ((C0217u) B()).f2024e.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.a0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ PersonalInformationActivity f28981b;

            {
                this.f28981b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i11;
                PersonalInformationActivity personalInformationActivity = this.f28981b;
                switch (i12) {
                    case 0:
                        int i13 = PersonalInformationActivity.f28937r;
                        String string = personalInformationActivity.getString(R.string.logout);
                        String string2 = personalInformationActivity.getString(R.string.signout_tips);
                        com.ugreen.iot.ui.dialog.C c = new com.ugreen.iot.ui.dialog.C();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("title", string);
                        bundle2.putString("tip", string2);
                        c.setArguments(bundle2);
                        c.f28569d = new Z(personalInformationActivity, 0);
                        c.show(personalInformationActivity.getSupportFragmentManager(), "LogOutDialog");
                        break;
                    case 1:
                        int i14 = PersonalInformationActivity.f28937r;
                        personalInformationActivity.H().f29264b.d(1, "key_is_upload_files");
                        String string3 = personalInformationActivity.getString(R.string.avatar_settings);
                        String string4 = personalInformationActivity.getString(R.string.takePhoto);
                        String string5 = personalInformationActivity.getString(R.string.album);
                        com.ugreen.iot.ui.dialog.y yVar = new com.ugreen.iot.ui.dialog.y();
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("title", string3);
                        bundle3.putString("one_name", string4);
                        bundle3.putString("two_name", string5);
                        yVar.setArguments(bundle3);
                        yVar.f28664d = new Z(personalInformationActivity, 1);
                        yVar.f28665e = new Z(personalInformationActivity, 2);
                        yVar.show(personalInformationActivity.getSupportFragmentManager(), "ImageSelectDialog");
                        break;
                    default:
                        int i15 = PersonalInformationActivity.f28937r;
                        personalInformationActivity.H().f29264b.d(2, "key_is_upload_files");
                        String string6 = personalInformationActivity.getString(R.string.change_nickname);
                        String str = (String) personalInformationActivity.H().f29264b.b("key_nick_name");
                        com.ugreen.iot.ui.dialog.i iVar = new com.ugreen.iot.ui.dialog.i();
                        Bundle bundle4 = new Bundle();
                        bundle4.putString("title", string6);
                        bundle4.putString("name", str);
                        bundle4.putString("tip", null);
                        iVar.setArguments(bundle4);
                        iVar.show(personalInformationActivity.getSupportFragmentManager(), "ChangeNameDialog");
                        break;
                }
            }
        });
    }

    public final r0 H() {
        return (r0) this.f28939o.getValue();
    }

    public final C1617f0 I() {
        return (C1617f0) this.f28938n.getValue();
    }

    public final void J(int i3) {
        if (i3 == 0) {
            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(this), null, null, new PersonalInformationActivity$openCamera$1(this, null), 3);
            return;
        }
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(SelectMimeType.SYSTEM_IMAGE);
        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{SelectMimeType.SYSTEM_IMAGE});
        startActivityForResult(intent, 101);
    }

    public final void K(Intent intent) {
        UCrop.Options options = new UCrop.Options();
        options.setToolbarColor(0);
        options.setStatusBarColor(0);
        if ((intent != null ? intent.getData() : null) != null) {
            Uri uriFromFile = Uri.fromFile(new File(getCacheDir(), "cropped_image.jpg"));
            Uri data = intent.getData();
            if (data != null) {
                UCrop.of(data, uriFromFile).withAspectRatio(1.0f, 1.0f).withMaxResultSize(172, 172).withOptions(options).start(this);
                return;
            }
            return;
        }
        String str = (String) H().f29264b.b("key_camera_file_path");
        File file = str != null ? new File(str) : null;
        if (file == null) {
            return;
        }
        UCrop.of(Uri.fromFile(file), Uri.fromFile(new File(getCacheDir(), "cropped_image.jpg"))).withAspectRatio(1.0f, 1.0f).withMaxResultSize(172, 172).withOptions(options).start(this);
    }

    public final void L() {
        File file = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), androidx.compose.foundation.text.o.j(System.currentTimeMillis(), "legacy_", PictureMimeType.JPG));
        H().f29264b.d(file.getAbsolutePath(), "key_camera_file_path");
        this.f28941q = FileProvider.getUriForFile(this, getPackageName() + ".provider", file);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        Uri uri = this.f28941q;
        if (uri == null) {
            kotlin.jvm.internal.h.n("cameraUri");
            throw null;
        }
        intent.putExtra("output", uri);
        startActivityForResult(intent, 2002);
    }

    @Override // androidx.fragment.app.M, androidx.activity.o, android.app.Activity
    public final void onActivityResult(int i3, int i10, Intent intent) {
        super.onActivityResult(i3, i10, intent);
        if (i3 == 101 && i10 == -1) {
            K(intent);
            return;
        }
        if (i3 == 2002 && i10 == -1) {
            K(intent);
            return;
        }
        if (i3 == 69 && i10 == -1) {
            kotlin.jvm.internal.h.d(intent);
            Uri output = UCrop.getOutput(intent);
            if (output != null) {
                r0 r0VarH = H();
                r0VarH.f29264b.d(String.valueOf(output.getPath()), "key_m_result_uri");
                I().f29212G = String.valueOf(output.getPath());
                I().q();
                return;
            }
            return;
        }
        if (i10 == 96) {
            kotlin.jvm.internal.h.d(intent);
            Throwable error = UCrop.getError(intent);
            if (error != null) {
                String message = error.getMessage();
                if (message == null) {
                    message = "";
                }
                v(message);
            }
        }
    }

    @Override // com.ugreen.iot.base.k, com.ugreen.iot.base.o, com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.M, androidx.activity.o, android.app.Activity
    public final void onRequestPermissionsResult(int i3, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.h.g(permissions, "permissions");
        kotlin.jvm.internal.h.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i3, permissions, grantResults);
        if (i3 == 10002) {
            Integer numValueOf = grantResults.length == 0 ? null : Integer.valueOf(grantResults[0]);
            if (numValueOf != null && numValueOf.intValue() == 0) {
                L();
            }
        }
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_personal_information, (ViewGroup) null, false);
        int i3 = R.id.btn_log_out;
        TextView textView = (TextView) p095h3.d.t(R.id.btn_log_out, viewInflate);
        if (textView != null) {
            i3 = R.id.iv_avatar;
            ImageView imageView = (ImageView) p095h3.d.t(R.id.iv_avatar, viewInflate);
            if (imageView != null) {
                i3 = R.id.ll_modify_avatar;
                LinearLayout linearLayout = (LinearLayout) p095h3.d.t(R.id.ll_modify_avatar, viewInflate);
                if (linearLayout != null) {
                    i3 = R.id.ll_nick_name;
                    LinearLayout linearLayout2 = (LinearLayout) p095h3.d.t(R.id.ll_nick_name, viewInflate);
                    if (linearLayout2 != null) {
                        i3 = R.id.ll_personal;
                        if (((LinearLayout) p095h3.d.t(R.id.ll_personal, viewInflate)) != null) {
                            i3 = R.id.tv_country_code;
                            TextView textView2 = (TextView) p095h3.d.t(R.id.tv_country_code, viewInflate);
                            if (textView2 != null) {
                                i3 = R.id.tv_user_account;
                                TextView textView3 = (TextView) p095h3.d.t(R.id.tv_user_account, viewInflate);
                                if (textView3 != null) {
                                    i3 = R.id.tv_user_name;
                                    TextView textView4 = (TextView) p095h3.d.t(R.id.tv_user_name, viewInflate);
                                    if (textView4 != null) {
                                        return new C0217u((ConstraintLayout) viewInflate, textView, imageView, linearLayout, linearLayout2, textView2, textView3, textView4);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
