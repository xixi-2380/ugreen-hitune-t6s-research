package com.startburst.sdk.core.feed.aigc;

import com.startburst.sdk.api.ITextToImageCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextToImageManager f26042b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ITextToImageCallback f26043d;

    public /* synthetic */ a(TextToImageManager textToImageManager, String str, ITextToImageCallback iTextToImageCallback, int i3) {
        this.f26041a = i3;
        this.f26042b = textToImageManager;
        this.c = str;
        this.f26043d = iTextToImageCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f26041a) {
            case 0:
                this.f26042b.lambda$scheduleNextPolling$4(this.c, this.f26043d);
                break;
            case 1:
                this.f26042b.lambda$startPolling$2(this.c, this.f26043d);
                break;
            case 2:
                this.f26042b.lambda$queryByTaskId$1(this.c, this.f26043d);
                break;
            default:
                this.f26042b.lambda$scheduleNextPolling$3(this.c, this.f26043d);
                break;
        }
    }
}
