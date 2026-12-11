package com.ugreen.iot.ui.user;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ugreen.iot.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/iot/ui/user/AccountSecurityActivity;", "Lcom/ugreen/iot/base/f;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSecurityActivity extends com.ugreen.iot.base.f {
    public static final /* synthetic */ int j = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Eb.f f28852i;

    @Override // com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_account_security, (ViewGroup) null, false);
        int i3 = R.id.include_title;
        View viewT = p095h3.d.t(R.id.include_title, viewInflate);
        if (viewT != null) {
            Eb.b bVarD = Eb.b.d(viewT);
            i3 = R.id.ll_cancel_account;
            LinearLayout linearLayout = (LinearLayout) p095h3.d.t(R.id.ll_cancel_account, viewInflate);
            if (linearLayout != null) {
                i3 = R.id.ll_change_password;
                LinearLayout linearLayout2 = (LinearLayout) p095h3.d.t(R.id.ll_change_password, viewInflate);
                if (linearLayout2 != null) {
                    i3 = R.id.tv_account;
                    TextView textView = (TextView) p095h3.d.t(R.id.tv_account, viewInflate);
                    if (textView != null) {
                        LinearLayout linearLayout3 = (LinearLayout) viewInflate;
                        this.f28852i = new Eb.f(linearLayout3, bVarD, linearLayout, linearLayout2, textView);
                        setContentView(linearLayout3);
                        Eb.f fVar = this.f28852i;
                        if (fVar == null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        ((TextView) ((Eb.b) fVar.c).c).setText(getString(R.string.account_security));
                        Eb.f fVar2 = this.f28852i;
                        if (fVar2 == null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        final int i10 = 0;
                        ((ImageView) ((Eb.b) fVar2.c).f1359d).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.g

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ AccountSecurityActivity f29003b;

                            {
                                this.f29003b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i11 = i10;
                                AccountSecurityActivity accountSecurityActivity = this.f29003b;
                                switch (i11) {
                                    case 0:
                                        int i12 = AccountSecurityActivity.j;
                                        accountSecurityActivity.finish();
                                        break;
                                    case 1:
                                        int i13 = AccountSecurityActivity.j;
                                        accountSecurityActivity.startActivity(new Intent(accountSecurityActivity, (Class<?>) ChangePasswordActivity.class));
                                        break;
                                    default:
                                        int i14 = AccountSecurityActivity.j;
                                        Intent intent = new Intent(accountSecurityActivity, (Class<?>) CancelWithdrawActivity.class);
                                        intent.putExtra("pageType", accountSecurityActivity.getString(R.string.cancel_account));
                                        accountSecurityActivity.startActivity(intent);
                                        break;
                                }
                            }
                        });
                        String strJ = this.f28352b.j("account", "");
                        Eb.f fVar3 = this.f28852i;
                        if (fVar3 == null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        ((TextView) fVar3.f1380d).setText(strJ);
                        o();
                        Eb.f fVar4 = this.f28852i;
                        if (fVar4 == null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        final int i11 = 1;
                        ((LinearLayout) fVar4.f1382f).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.g

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ AccountSecurityActivity f29003b;

                            {
                                this.f29003b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i12 = i11;
                                AccountSecurityActivity accountSecurityActivity = this.f29003b;
                                switch (i12) {
                                    case 0:
                                        int i13 = AccountSecurityActivity.j;
                                        accountSecurityActivity.finish();
                                        break;
                                    case 1:
                                        int i14 = AccountSecurityActivity.j;
                                        accountSecurityActivity.startActivity(new Intent(accountSecurityActivity, (Class<?>) ChangePasswordActivity.class));
                                        break;
                                    default:
                                        int i15 = AccountSecurityActivity.j;
                                        Intent intent = new Intent(accountSecurityActivity, (Class<?>) CancelWithdrawActivity.class);
                                        intent.putExtra("pageType", accountSecurityActivity.getString(R.string.cancel_account));
                                        accountSecurityActivity.startActivity(intent);
                                        break;
                                }
                            }
                        });
                        Eb.f fVar5 = this.f28852i;
                        if (fVar5 == null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        final int i12 = 2;
                        ((LinearLayout) fVar5.f1381e).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.g

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ AccountSecurityActivity f29003b;

                            {
                                this.f29003b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i13 = i12;
                                AccountSecurityActivity accountSecurityActivity = this.f29003b;
                                switch (i13) {
                                    case 0:
                                        int i14 = AccountSecurityActivity.j;
                                        accountSecurityActivity.finish();
                                        break;
                                    case 1:
                                        int i15 = AccountSecurityActivity.j;
                                        accountSecurityActivity.startActivity(new Intent(accountSecurityActivity, (Class<?>) ChangePasswordActivity.class));
                                        break;
                                    default:
                                        int i16 = AccountSecurityActivity.j;
                                        Intent intent = new Intent(accountSecurityActivity, (Class<?>) CancelWithdrawActivity.class);
                                        intent.putExtra("pageType", accountSecurityActivity.getString(R.string.cancel_account));
                                        accountSecurityActivity.startActivity(intent);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
