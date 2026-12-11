package com.ugreen.iot.ui.user;

import android.os.Bundle;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C1611c0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29028b;

    public /* synthetic */ m0(Object obj, int i3) {
        this.f29027a = i3;
        this.f29028b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f29027a;
        int i10 = 3;
        int i11 = 1;
        Object obj = this.f29028b;
        switch (i3) {
            case 0:
                UserWebViewActivity userWebViewActivity = (UserWebViewActivity) obj;
                if (!userWebViewActivity.f28966s) {
                    userWebViewActivity.f28966s = true;
                    kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(userWebViewActivity), null, null, new UserWebViewActivity$requestTokenRefreshFromH5$1(userWebViewActivity, null), 3);
                    break;
                }
                break;
            case 1:
                UserWebViewActivity userWebViewActivity2 = (UserWebViewActivity) obj;
                if (!userWebViewActivity2.f28966s) {
                    userWebViewActivity2.f28966s = true;
                    kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(userWebViewActivity2), null, null, new UserWebViewActivity$requestTokenRefreshFromH5$1(userWebViewActivity2, null), 3);
                    break;
                }
                break;
            case 2:
                ((UserWebViewActivity) obj).F();
                break;
            case 3:
                UserWebViewActivity userWebViewActivity3 = (UserWebViewActivity) obj;
                int i12 = UserWebViewActivity.w;
                userWebViewActivity3.y();
                userWebViewActivity3.p();
                break;
            case 4:
                int i13 = UserWebViewActivity.w;
                ((UserWebViewActivity) obj).z();
                break;
            case 5:
                UserWebViewActivity userWebViewActivity4 = (UserWebViewActivity) obj;
                ((C1611c0) userWebViewActivity4.j.getValue()).l(userWebViewActivity4, new r(userWebViewActivity4, i10));
                break;
            case 6:
                UserWebViewActivity userWebViewActivity5 = (UserWebViewActivity) obj;
                int i14 = UserWebViewActivity.w;
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                String string = userWebViewActivity5.getString(R.string.selectPhoto);
                String string2 = userWebViewActivity5.getString(R.string.takePhoto);
                String string3 = userWebViewActivity5.getString(R.string.album);
                com.ugreen.iot.ui.dialog.y yVar = new com.ugreen.iot.ui.dialog.y();
                Bundle bundle = new Bundle();
                bundle.putString("title", string);
                bundle.putString("one_name", string2);
                bundle.putString("two_name", string3);
                yVar.setArguments(bundle);
                yVar.f28664d = new l0(ref$BooleanRef, userWebViewActivity5, 0);
                yVar.f28665e = new l0(ref$BooleanRef, userWebViewActivity5, i11);
                yVar.f28666f = new l0(ref$BooleanRef, userWebViewActivity5, 2);
                yVar.show(userWebViewActivity5.getSupportFragmentManager(), "FeedbackImageSelectDialog");
                break;
            default:
                ((C1603x) obj).d();
                break;
        }
    }
}
