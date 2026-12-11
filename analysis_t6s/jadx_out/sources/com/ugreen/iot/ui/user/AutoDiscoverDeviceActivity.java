package com.ugreen.iot.ui.user;

import F9.C0199b;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UListItemView;
import com.ugreen.uikit.widget.USwitch;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/user/AutoDiscoverDeviceActivity;", "Lcom/ugreen/iot/base/k;", "LF9/b;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AutoDiscoverDeviceActivity extends com.ugreen.iot.base.k {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f28853n = 0;

    public AutoDiscoverDeviceActivity() {
        super(1);
    }

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        setTitle(getString(R.string.system_settings_auto_discover_title));
        USwitch uSwitch = ((C0199b) B()).f1880b;
        uSwitch.setChecked(this.f28352b.e(com.ugreen.common.g.f27623C, true));
        uSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ugreen.iot.ui.user.h
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                int i3 = AutoDiscoverDeviceActivity.f28853n;
                kotlin.jvm.internal.h.g(compoundButton, "<unused var>");
                this.f29006a.f28352b.n(com.ugreen.common.g.f27623C, z10);
            }
        });
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_auto_discover_device, (ViewGroup) null, false);
        int i3 = R.id.item_auto_discover_device;
        if (((UListItemView) p095h3.d.t(R.id.item_auto_discover_device, viewInflate)) != null) {
            i3 = R.id.layout_auto_discover_device;
            if (((ConstraintLayout) p095h3.d.t(R.id.layout_auto_discover_device, viewInflate)) != null) {
                i3 = R.id.switch_auto_discover;
                USwitch uSwitch = (USwitch) p095h3.d.t(R.id.switch_auto_discover, viewInflate);
                if (uSwitch != null) {
                    i3 = R.id.tv_auto_discover_description;
                    TextView textView = (TextView) p095h3.d.t(R.id.tv_auto_discover_description, viewInflate);
                    if (textView != null) {
                        return new C0199b((ConstraintLayout) viewInflate, uSwitch, textView);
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
