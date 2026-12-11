package com.ugreen.rnmodule.rn;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.foundation.text.o;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.react.modules.systeminfo.AndroidInfoHelpers;
import com.google.android.material.radiobutton.MaterialRadioButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.utils.s;
import com.ugreen.iot.R;
import com.ugreen.rnmodule.ear.model.BluetoothConnectionState;
import com.ugreen.rnmodule.ear.model.DeviceInitInfoData;
import com.ugreen.rnmodule.ear.model.NativeInitialPropsData;
import com.ugreen.rnmodule.ear.model.UserInitInfoData;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.q;
import p107i.AbstractActivityC1757j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/rnmodule/rn/RNHostConfigActivity;", "Li/j;", "<init>", "()V", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RNHostConfigActivity extends AbstractActivityC1757j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f29619g = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f29620b = AndroidInfoHelpers.DEVICE_LOCALHOST;
    public String c = "8081";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f29621d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SharedPreferences f29622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Eb.e f29623f;

    public static final void f(RNHostConfigActivity rNHostConfigActivity) {
        String strO = o.o(rNHostConfigActivity.f29620b, ":", rNHostConfigActivity.c);
        String strK = D0.c.k("save host post: ", strO);
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.d("RNHostConfigActivity", strK);
        SharedPreferences sharedPreferences = rNHostConfigActivity.f29622e;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.h.n("mPreferences");
            throw null;
        }
        sharedPreferences.edit().putString("debug_http_host", strO).commit();
        String host = rNHostConfigActivity.f29620b;
        kotlin.jvm.internal.h.g(host, "host");
        if (!host.equals(p289y3.a.f39311h)) {
            p289y3.a.f39311h = host;
            k.a("setJsServerHost");
        }
        String post = rNHostConfigActivity.c;
        kotlin.jvm.internal.h.g(post, "post");
        if (post.equals(p289y3.a.f39312i)) {
            return;
        }
        p289y3.a.f39312i = post;
        k.a("setJsServerPort");
    }

    @Override // androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_rn_config, (ViewGroup) null, false);
        int i3 = R.id.componentEditText;
        TextInputEditText textInputEditText = (TextInputEditText) p095h3.d.t(R.id.componentEditText, viewInflate);
        if (textInputEditText != null) {
            i3 = R.id.componentNameLayout;
            if (((TextInputLayout) p095h3.d.t(R.id.componentNameLayout, viewInflate)) != null) {
                i3 = R.id.componentsRadioGroup;
                RadioGroup radioGroup = (RadioGroup) p095h3.d.t(R.id.componentsRadioGroup, viewInflate);
                if (radioGroup != null) {
                    i3 = R.id.debugEnableCheckBox;
                    AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) p095h3.d.t(R.id.debugEnableCheckBox, viewInflate);
                    if (appCompatCheckBox != null) {
                        i3 = R.id.hostEditText;
                        TextInputEditText textInputEditText2 = (TextInputEditText) p095h3.d.t(R.id.hostEditText, viewInflate);
                        if (textInputEditText2 != null) {
                            i3 = R.id.hostInputLayout;
                            if (((TextInputLayout) p095h3.d.t(R.id.hostInputLayout, viewInflate)) != null) {
                                i3 = R.id.ipAddressInfoText;
                                TextView textView = (TextView) p095h3.d.t(R.id.ipAddressInfoText, viewInflate);
                                if (textView != null) {
                                    i3 = R.id.portEditText;
                                    TextInputEditText textInputEditText3 = (TextInputEditText) p095h3.d.t(R.id.portEditText, viewInflate);
                                    if (textInputEditText3 != null) {
                                        i3 = R.id.portInputLayout;
                                        if (((TextInputLayout) p095h3.d.t(R.id.portInputLayout, viewInflate)) != null) {
                                            i3 = R.id.radioEarbuds;
                                            if (((MaterialRadioButton) p095h3.d.t(R.id.radioEarbuds, viewInflate)) != null) {
                                                i3 = R.id.radioExample;
                                                if (((MaterialRadioButton) p095h3.d.t(R.id.radioExample, viewInflate)) != null) {
                                                    i3 = R.id.radioSmartCharger;
                                                    if (((MaterialRadioButton) p095h3.d.t(R.id.radioSmartCharger, viewInflate)) != null) {
                                                        i3 = R.id.startRNButton;
                                                        AppCompatButton appCompatButton = (AppCompatButton) p095h3.d.t(R.id.startRNButton, viewInflate);
                                                        if (appCompatButton != null) {
                                                            i3 = R.id.title_text_view;
                                                            if (((AppCompatTextView) p095h3.d.t(R.id.title_text_view, viewInflate)) != null) {
                                                                ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                                                                this.f29623f = new Eb.e(constraintLayout, textInputEditText, radioGroup, appCompatCheckBox, textInputEditText2, textView, textInputEditText3, appCompatButton);
                                                                setContentView(constraintLayout);
                                                                this.f29622e = PreferenceManager.getDefaultSharedPreferences(this);
                                                                com.gyf.immersionbar.g gVarA = com.gyf.immersionbar.m.f22291a.a(this);
                                                                gVarA.f22285h.getClass();
                                                                gVarA.j();
                                                                gVarA.f();
                                                                gVarA.d();
                                                                Eb.e eVar = this.f29623f;
                                                                if (eVar == null) {
                                                                    kotlin.jvm.internal.h.n("mBinding");
                                                                    throw null;
                                                                }
                                                                eVar.c.setText("Genymotion/VirtualBox虚拟机，默认IP地址为：10.0.3.2\nGoogle原生Android模拟器，默认IP地址为：10.0.2.2\n真机，默认IP地址为：localhost");
                                                                SharedPreferences sharedPreferences = this.f29622e;
                                                                if (sharedPreferences == null) {
                                                                    kotlin.jvm.internal.h.n("mPreferences");
                                                                    throw null;
                                                                }
                                                                String string = sharedPreferences.getString("debug_http_host", "");
                                                                if (string != null && !TextUtils.isEmpty(string)) {
                                                                    String strConcat = "host post cache: ".concat(string);
                                                                    boolean z10 = com.ugreen.common.l.f27667a;
                                                                    Log.d("RNHostConfigActivity", strConcat);
                                                                    List listY0 = q.Y0(string, new String[]{":"});
                                                                    this.f29620b = (String) listY0.get(0);
                                                                    this.c = (String) listY0.get(1);
                                                                    Eb.e eVar2 = this.f29623f;
                                                                    if (eVar2 == null) {
                                                                        kotlin.jvm.internal.h.n("mBinding");
                                                                        throw null;
                                                                    }
                                                                    ((TextInputEditText) eVar2.f1375g).setText(this.f29620b);
                                                                    Eb.e eVar3 = this.f29623f;
                                                                    if (eVar3 == null) {
                                                                        kotlin.jvm.internal.h.n("mBinding");
                                                                        throw null;
                                                                    }
                                                                    ((TextInputEditText) eVar3.f1376h).setText(this.c);
                                                                }
                                                                Eb.e eVar4 = this.f29623f;
                                                                if (eVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("mBinding");
                                                                    throw null;
                                                                }
                                                                ((AppCompatCheckBox) eVar4.f1374f).setChecked(p289y3.a.f39308e);
                                                                Eb.e eVar5 = this.f29623f;
                                                                if (eVar5 == null) {
                                                                    kotlin.jvm.internal.h.n("mBinding");
                                                                    throw null;
                                                                }
                                                                ((AppCompatCheckBox) eVar5.f1374f).setOnCheckedChangeListener(new com.facebook.react.views.switchview.a(1));
                                                                Eb.e eVar6 = this.f29623f;
                                                                if (eVar6 == null) {
                                                                    kotlin.jvm.internal.h.n("mBinding");
                                                                    throw null;
                                                                }
                                                                ((TextInputEditText) eVar6.f1375g).setText(this.f29620b);
                                                                Eb.e eVar7 = this.f29623f;
                                                                if (eVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("mBinding");
                                                                    throw null;
                                                                }
                                                                ((TextInputEditText) eVar7.f1375g).addTextChangedListener(new d(this, 0));
                                                                Eb.e eVar8 = this.f29623f;
                                                                if (eVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("mBinding");
                                                                    throw null;
                                                                }
                                                                ((TextInputEditText) eVar8.f1376h).setText(this.c);
                                                                Eb.e eVar9 = this.f29623f;
                                                                if (eVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("mBinding");
                                                                    throw null;
                                                                }
                                                                ((TextInputEditText) eVar9.f1376h).addTextChangedListener(new d(this, 1));
                                                                String string2 = MMKV.k().getString("RNCustomComponent", "");
                                                                String str = string2 != null ? string2 : "";
                                                                this.f29621d = str;
                                                                Eb.e eVar10 = this.f29623f;
                                                                if (eVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("mBinding");
                                                                    throw null;
                                                                }
                                                                ((TextInputEditText) eVar10.f1372d).setText(str);
                                                                Eb.e eVar11 = this.f29623f;
                                                                if (eVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("mBinding");
                                                                    throw null;
                                                                }
                                                                ((TextInputEditText) eVar11.f1372d).addTextChangedListener(new d(this, 2));
                                                                Eb.e eVar12 = this.f29623f;
                                                                if (eVar12 == null) {
                                                                    kotlin.jvm.internal.h.n("mBinding");
                                                                    throw null;
                                                                }
                                                                ((RadioGroup) eVar12.f1373e).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.ugreen.rnmodule.rn.b
                                                                    @Override // android.widget.RadioGroup.OnCheckedChangeListener
                                                                    public final void onCheckedChanged(RadioGroup view, int i10) {
                                                                        String str2;
                                                                        int i11 = RNHostConfigActivity.f29619g;
                                                                        kotlin.jvm.internal.h.g(view, "view");
                                                                        if (i10 == R.id.radioEarbuds) {
                                                                            str2 = "Headphones";
                                                                        } else if (i10 == R.id.radioSmartCharger) {
                                                                            str2 = "SmartCharger";
                                                                        } else {
                                                                            str2 = i10 == R.id.radioExample ? "example" : "";
                                                                        }
                                                                        RNHostConfigActivity rNHostConfigActivity = this.f29629a;
                                                                        rNHostConfigActivity.f29621d = str2;
                                                                        Eb.e eVar13 = rNHostConfigActivity.f29623f;
                                                                        if (eVar13 == null) {
                                                                            kotlin.jvm.internal.h.n("mBinding");
                                                                            throw null;
                                                                        }
                                                                        ((TextInputEditText) eVar13.f1372d).setText(str2);
                                                                        MMKV.k().putString("RNCustomComponent", rNHostConfigActivity.f29621d);
                                                                        String componentName = rNHostConfigActivity.f29621d;
                                                                        kotlin.jvm.internal.h.g(componentName, "componentName");
                                                                        if (componentName.equals(p289y3.a.f39310g)) {
                                                                            return;
                                                                        }
                                                                        p289y3.a.f39310g = componentName;
                                                                    }
                                                                });
                                                                Eb.e eVar13 = this.f29623f;
                                                                if (eVar13 != null) {
                                                                    ((AppCompatButton) eVar13.f1377i).setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.rnmodule.rn.c
                                                                        @Override // android.view.View.OnClickListener
                                                                        public final void onClick(View view) {
                                                                            RNHostConfigActivity rNHostConfigActivity = this.f29630a;
                                                                            Eb.e eVar14 = rNHostConfigActivity.f29623f;
                                                                            if (eVar14 == null) {
                                                                                kotlin.jvm.internal.h.n("mBinding");
                                                                                throw null;
                                                                            }
                                                                            if (!((AppCompatCheckBox) eVar14.f1374f).isChecked()) {
                                                                                s.a(rNHostConfigActivity, "请先启用JS服务");
                                                                                return;
                                                                            }
                                                                            if (rNHostConfigActivity.f29621d.length() == 0) {
                                                                                s.a(rNHostConfigActivity, "ComponentName不能为空");
                                                                                return;
                                                                            }
                                                                            if (rNHostConfigActivity.f29620b.length() == 0) {
                                                                                s.a(rNHostConfigActivity, "Host不能为空");
                                                                                return;
                                                                            }
                                                                            if (rNHostConfigActivity.c.length() == 0) {
                                                                                s.a(rNHostConfigActivity, "Port不能为空");
                                                                                return;
                                                                            }
                                                                            int i10 = ReactNativeEarActivity.f29624e;
                                                                            String mainComponentName = rNHostConfigActivity.f29621d;
                                                                            kotlin.jvm.internal.h.g(mainComponentName, "mainComponentName");
                                                                            F0.a.d0(rNHostConfigActivity, new NativeInitialPropsData(null, new DeviceInitInfoData(false, "UGREEN HiTune S8", "9C:13:9E:43:02:DE", "030002", null, null, BluetoothConnectionState.CONNECTED, null, "UGREEN HiTune S8", null, false, 1712, null), new UserInitInfoData(true, false, false, "1314009", "zh", "CN", "light", 4, null), null, 9, null), mainComponentName);
                                                                        }
                                                                    });
                                                                    return;
                                                                } else {
                                                                    kotlin.jvm.internal.h.n("mBinding");
                                                                    throw null;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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
