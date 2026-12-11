package com.ugreen.iot.ui.fragment.home;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.fragment.app.M;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mmkv.MMKV;
import com.ugreen.iot.R;
import com.ugreen.iot.base.CommonFragmentActivity;
import com.ugreen.iot.data.ItemData;
import com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment;
import com.ugreen.iot.ui.user.AboutActivity;
import com.ugreen.iot.ui.user.FanCommunityActivity;
import com.ugreen.iot.ui.user.InformationProtectionActivity;
import com.ugreen.iot.ui.user.SystemSettingsActivity;
import com.ugreen.iot.ui.user.UserWebViewActivity;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f28776b;

    public /* synthetic */ q(r rVar, int i3) {
        this.f28775a = i3;
        this.f28776b = rVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f28775a;
        kotlin.m mVar = kotlin.m.f33901a;
        r rVar = this.f28776b;
        switch (i3) {
            case 0:
                String string = rVar.getString(R.string.data_manager);
                kotlin.jvm.internal.h.f(string, "getString(...)");
                return new ItemData(R.drawable.ic_mine_database, string, null, 0, false, false, new q(rVar, 6), 60, null);
            case 1:
                rVar.startActivity(new Intent(rVar.requireActivity(), (Class<?>) FanCommunityActivity.class));
                return mVar;
            case 2:
                rVar.startActivity(new Intent(rVar.requireActivity(), (Class<?>) SystemSettingsActivity.class));
                return mVar;
            case 3:
                rVar.startActivity(new Intent(rVar.requireActivity(), (Class<?>) InformationProtectionActivity.class));
                return mVar;
            case 4:
                int i10 = UserWebViewActivity.w;
                M mRequireActivity = rVar.requireActivity();
                kotlin.jvm.internal.h.f(mRequireActivity, "requireActivity(...)");
                String string2 = rVar.getString(R.string.scan_feedback);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
                Intent intent = new Intent(mRequireActivity, (Class<?>) UserWebViewActivity.class);
                intent.putExtra("type", 11);
                intent.putExtra("countryId", "");
                intent.putExtra("title", string2);
                mRequireActivity.startActivity(intent);
                return mVar;
            case 5:
                rVar.startActivity(new Intent(rVar.requireActivity(), (Class<?>) AboutActivity.class));
                return mVar;
            default:
                MMKV mmkv = rVar.c;
                rVar.f28778g = String.valueOf(mmkv.j("userId", ""));
                rVar.f28779h = String.valueOf(mmkv.j("token", ""));
                rVar.f28780i = String.valueOf(mmkv.j(ak.f23976a, ""));
                if (rVar.f28778g.equals("") || rVar.f28779h.equals("") || rVar.f28780i.equals("")) {
                    rVar.p();
                } else if (Build.VERSION.SDK_INT <= 27) {
                    String string3 = rVar.getString(R.string.the_system_version_is_too_low_to_use);
                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                    rVar.o(string3);
                } else if (p162m9.k.f35923d.a().a()) {
                    Context contextRequireContext = rVar.requireContext();
                    kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
                    int i11 = CommonFragmentActivity.f28337m;
                    contextRequireContext.startActivity(new Intent(contextRequireContext, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                } else {
                    Context contextRequireContext2 = rVar.requireContext();
                    kotlin.jvm.internal.h.f(contextRequireContext2, "requireContext(...)");
                    int i12 = CommonFragmentActivity.f28337m;
                    contextRequireContext2.startActivity(new Intent(contextRequireContext2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", DataManagerFragment.class.getName()))));
                }
                return mVar;
        }
    }
}
