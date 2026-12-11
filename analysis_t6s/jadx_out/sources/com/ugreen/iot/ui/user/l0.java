package com.ugreen.iot.ui.user;

import android.content.Intent;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.luck.picture.lib.config.SelectMimeType;
import kotlin.Pair;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l0 implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f29024b;
    public final /* synthetic */ UserWebViewActivity c;

    public /* synthetic */ l0(Ref$BooleanRef ref$BooleanRef, UserWebViewActivity userWebViewActivity, int i3) {
        this.f29023a = i3;
        this.f29024b = ref$BooleanRef;
        this.c = userWebViewActivity;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f29023a;
        kotlin.m mVar = kotlin.m.f33901a;
        UserWebViewActivity userWebViewActivity = this.c;
        Ref$BooleanRef ref$BooleanRef = this.f29024b;
        switch (i3) {
            case 0:
                int i10 = UserWebViewActivity.w;
                ref$BooleanRef.element = true;
                kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(userWebViewActivity), null, null, new UserWebViewActivity$launchFeedbackCamera$1(userWebViewActivity, null), 3);
                break;
            case 1:
                int i11 = UserWebViewActivity.w;
                ref$BooleanRef.element = true;
                Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType(SelectMimeType.SYSTEM_IMAGE);
                intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/jpeg", "image/png"});
                userWebViewActivity.startActivityForResult(intent, 1002);
                break;
            default:
                int i12 = UserWebViewActivity.w;
                if (!ref$BooleanRef.element) {
                    userWebViewActivity.C(kotlin.collections.E.O(new Pair("action", "selectFeedbackImages"), new Pair(TmpConstant.PAYLOAD_CODE, 41001), new Pair("message", "user dismissed image picker dialog")));
                }
                break;
        }
        return mVar;
    }
}
