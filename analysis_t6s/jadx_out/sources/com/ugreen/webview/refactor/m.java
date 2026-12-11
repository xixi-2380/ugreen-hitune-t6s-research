package com.ugreen.webview.refactor;

import com.ugreen.webview.WebEvent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RefactoredWebViewActivity f29980b;

    public /* synthetic */ m(RefactoredWebViewActivity refactoredWebViewActivity, int i3) {
        this.f29979a = i3;
        this.f29980b = refactoredWebViewActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29979a) {
            case 0:
                return RefactoredWebViewActivity.onCreate$lambda$5$lambda$4(this.f29980b, ((Boolean) obj).booleanValue());
            case 1:
                return RefactoredWebViewActivity.onCreate$lambda$0(this.f29980b, ((Boolean) obj).booleanValue());
            case 2:
                return RefactoredWebViewActivity.onCreate$lambda$1(this.f29980b, ((Boolean) obj).booleanValue());
            case 3:
                return RefactoredWebViewActivity.onCreate$lambda$3(this.f29980b, ((Boolean) obj).booleanValue());
            case 4:
                return RefactoredWebViewActivity.onCreate$lambda$9$lambda$8(this.f29980b, (String) obj);
            default:
                return RefactoredWebViewActivity.onCreate$lambda$10(this.f29980b, (WebEvent) obj);
        }
    }
}
