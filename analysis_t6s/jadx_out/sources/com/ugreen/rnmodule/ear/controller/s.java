package com.ugreen.rnmodule.ear.controller;

import android.app.Activity;
import com.ugreen.rnmodule.ear.C1699n;
import com.ugreen.rnmodule.ear.model.ShareFileParams;
import com.ugreen.rnmodule.ear.model.ShareTextParams;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f29567b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function2 f29568d;

    public /* synthetic */ s(Activity activity, Object obj, Function2 function2, int i3) {
        this.f29566a = i3;
        this.f29567b = activity;
        this.c = obj;
        this.f29568d = function2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29566a) {
            case 0:
                Activity activity = this.f29567b;
                ShareTextParams shareTextParams = (ShareTextParams) this.c;
                C1699n c1699n = (C1699n) this.f29568d;
                try {
                    p058e3.a.E(activity, activity, HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE, shareTextParams.getText(), "分享文本", "", -1);
                    c1699n.invoke(Boolean.TRUE, null);
                } catch (Exception e10) {
                    c1699n.invoke(Boolean.FALSE, e10.getMessage());
                    return;
                }
                break;
            default:
                Activity activity2 = this.f29567b;
                ShareFileParams shareFileParams = (ShareFileParams) this.c;
                C1699n c1699n2 = (C1699n) this.f29568d;
                try {
                    p058e3.a.E(activity2, activity2, "*/*", null, shareFileParams.getFileName(), shareFileParams.getFilePath(), 120);
                    c1699n2.invoke(Boolean.TRUE, null);
                } catch (Exception e11) {
                    c1699n2.invoke(Boolean.FALSE, e11.getMessage());
                }
                break;
        }
    }
}
