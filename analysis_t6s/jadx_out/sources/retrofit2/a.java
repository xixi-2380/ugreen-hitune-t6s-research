package retrofit2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DefaultCallAdapterFactory.ExecutorCallbackCall.AnonymousClass1 f37560b;
    public final /* synthetic */ Callback c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f37561d;

    public /* synthetic */ a(DefaultCallAdapterFactory.ExecutorCallbackCall.AnonymousClass1 anonymousClass1, Callback callback, Object obj, int i3) {
        this.f37559a = i3;
        this.f37560b = anonymousClass1;
        this.c = callback;
        this.f37561d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37559a) {
            case 0:
                this.f37560b.lambda$onResponse$0(this.c, (Response) this.f37561d);
                break;
            default:
                this.f37560b.lambda$onFailure$1(this.c, (Throwable) this.f37561d);
                break;
        }
    }
}
