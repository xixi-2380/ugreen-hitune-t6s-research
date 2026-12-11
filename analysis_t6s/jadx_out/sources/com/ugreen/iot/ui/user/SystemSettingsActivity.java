package com.ugreen.iot.ui.user;

import F9.C0221y;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mmkv.MMKV;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UListItemView;
import java.util.Locale;
import kotlin.Metadata;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/ugreen/iot/ui/user/SystemSettingsActivity;", "Lcom/ugreen/iot/base/k;", "LF9/y;", "<init>", "()V", "Lcom/ugreen/common/c;", "event", "Lkotlin/m;", "onEvent", "(Lcom/ugreen/common/c;)V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemSettingsActivity extends com.ugreen.iot.base.k {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f28952n = 0;

    public SystemSettingsActivity() {
        super(1);
    }

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        setTitle(getString(R.string.system_settings_title));
        final int i3 = 0;
        ((C0221y) B()).c.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.i0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SystemSettingsActivity f29011b;

            {
                this.f29011b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i10 = i3;
                SystemSettingsActivity systemSettingsActivity = this.f29011b;
                switch (i10) {
                    case 0:
                        int i11 = SystemSettingsActivity.f28952n;
                        systemSettingsActivity.startActivity(new Intent(systemSettingsActivity, (Class<?>) LanguageSetActivity.class));
                        break;
                    case 1:
                        int i12 = SystemSettingsActivity.f28952n;
                        systemSettingsActivity.startActivity(new Intent(systemSettingsActivity, (Class<?>) PermissionActivity.class));
                        break;
                    default:
                        int i13 = SystemSettingsActivity.f28952n;
                        systemSettingsActivity.startActivity(new Intent(systemSettingsActivity, (Class<?>) AutoDiscoverDeviceActivity.class));
                        break;
                }
            }
        });
        final int i10 = 1;
        ((C0221y) B()).f2065d.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.i0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SystemSettingsActivity f29011b;

            {
                this.f29011b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                SystemSettingsActivity systemSettingsActivity = this.f29011b;
                switch (i11) {
                    case 0:
                        int i12 = SystemSettingsActivity.f28952n;
                        systemSettingsActivity.startActivity(new Intent(systemSettingsActivity, (Class<?>) LanguageSetActivity.class));
                        break;
                    case 1:
                        int i13 = SystemSettingsActivity.f28952n;
                        systemSettingsActivity.startActivity(new Intent(systemSettingsActivity, (Class<?>) PermissionActivity.class));
                        break;
                    default:
                        int i14 = SystemSettingsActivity.f28952n;
                        systemSettingsActivity.startActivity(new Intent(systemSettingsActivity, (Class<?>) AutoDiscoverDeviceActivity.class));
                        break;
                }
            }
        });
        final int i11 = 2;
        ((C0221y) B()).f2064b.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.user.i0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SystemSettingsActivity f29011b;

            {
                this.f29011b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i11;
                SystemSettingsActivity systemSettingsActivity = this.f29011b;
                switch (i12) {
                    case 0:
                        int i13 = SystemSettingsActivity.f28952n;
                        systemSettingsActivity.startActivity(new Intent(systemSettingsActivity, (Class<?>) LanguageSetActivity.class));
                        break;
                    case 1:
                        int i14 = SystemSettingsActivity.f28952n;
                        systemSettingsActivity.startActivity(new Intent(systemSettingsActivity, (Class<?>) PermissionActivity.class));
                        break;
                    default:
                        int i15 = SystemSettingsActivity.f28952n;
                        systemSettingsActivity.startActivity(new Intent(systemSettingsActivity, (Class<?>) AutoDiscoverDeviceActivity.class));
                        break;
                }
            }
        });
    }

    public final void H() {
        String str = com.ugreen.common.g.f27622B;
        MMKV mmkv = this.f28352b;
        String strJ = mmkv.j(str, "");
        String language = strJ != null ? strJ : "";
        if (kotlin.text.q.N0(language)) {
            language = Locale.getDefault().getLanguage();
        }
        UListItemView uListItemView = ((C0221y) B()).c;
        kotlin.jvm.internal.h.d(language);
        uListItemView.setRightText(com.ugreen.common.utils.g.e(this, language));
        ((C0221y) B()).f2064b.setRightText(getString(mmkv.e(com.ugreen.common.g.f27623C, true) ? R.string.system_settings_status_on : R.string.system_settings_status_off));
    }

    @we.j(threadMode = ThreadMode.MAIN)
    public final void onEvent(com.ugreen.common.c event) {
        kotlin.jvm.internal.h.g(event, "event");
        if (event.f27559a.equals("Language settings")) {
            t(false);
            setTitle(getString(R.string.system_settings_title));
            ((C0221y) B()).c.setTitle(getString(R.string.language_settings));
            ((C0221y) B()).f2065d.setTitle(getString(R.string.permission_title));
            ((C0221y) B()).f2064b.setTitle(getString(R.string.system_settings_auto_discover_device));
            H();
        }
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onResume() {
        super.onResume();
        H();
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_system_settings, (ViewGroup) null, false);
        int i3 = R.id.item_auto_discover_device;
        UListItemView uListItemView = (UListItemView) p095h3.d.t(R.id.item_auto_discover_device, viewInflate);
        if (uListItemView != null) {
            i3 = R.id.item_language_settings;
            UListItemView uListItemView2 = (UListItemView) p095h3.d.t(R.id.item_language_settings, viewInflate);
            if (uListItemView2 != null) {
                i3 = R.id.item_permission_management;
                UListItemView uListItemView3 = (UListItemView) p095h3.d.t(R.id.item_permission_management, viewInflate);
                if (uListItemView3 != null) {
                    i3 = R.id.ll_general_settings;
                    if (((LinearLayout) p095h3.d.t(R.id.ll_general_settings, viewInflate)) != null) {
                        return new C0221y((LinearLayout) viewInflate, uListItemView, uListItemView2, uListItemView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.iot.base.o
    public final void C() {
    }
}
