package p170n3;

import com.facebook.react.jstasks.HeadlessJsTaskContext;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HeadlessJsTaskContext f36112b;
    public final /* synthetic */ int c;

    public /* synthetic */ a(HeadlessJsTaskContext headlessJsTaskContext, int i3, int i10) {
        this.f36111a = i10;
        this.f36112b = headlessJsTaskContext;
        this.c = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f36111a) {
            case 0:
                this.f36112b.finishTask(this.c);
                break;
            default:
                HeadlessJsTaskContext.finishTask$lambda$4(this.f36112b, this.c);
                break;
        }
    }
}
