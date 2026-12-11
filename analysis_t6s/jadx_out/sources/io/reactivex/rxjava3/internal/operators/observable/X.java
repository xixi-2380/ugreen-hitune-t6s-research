package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32894a;

    public final W a() {
        switch (this.f32894a) {
            case 0:
                final int i3 = 1;
                final boolean z10 = false;
                return new ObservableReplay$BoundedReplayBuffer<T>(i3, z10) { // from class: io.reactivex.rxjava3.internal.operators.observable.ObservableReplay$SizeBoundReplayBuffer
                    private static final long serialVersionUID = -5898283885385201806L;
                    final int limit;

                    {
                        super(z10);
                        this.limit = i3;
                    }

                    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
                    public void truncate() {
                        if (this.size > this.limit) {
                            removeFirst();
                        }
                    }
                };
            default:
                return new ObservableReplay$UnboundedReplayBuffer(16);
        }
    }
}
