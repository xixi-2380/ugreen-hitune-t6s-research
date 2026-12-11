package io.mimi.sdk.testflow.steps.explanation;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p051dc.a f32250b;

    public /* synthetic */ a(p051dc.a aVar, int i3) {
        this.f32249a = i3;
        this.f32250b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f32249a) {
            case 0:
                p051dc.a listener = this.f32250b;
                kotlin.jvm.internal.h.g(listener, "$listener");
                listener.invoke();
                break;
            case 1:
                p051dc.a listener2 = this.f32250b;
                kotlin.jvm.internal.h.g(listener2, "$listener");
                listener2.invoke();
                break;
            case 2:
                p051dc.a onExplainerClicked = this.f32250b;
                kotlin.jvm.internal.h.g(onExplainerClicked, "$onExplainerClicked");
                onExplainerClicked.invoke();
                break;
            default:
                p051dc.a onNextClicked = this.f32250b;
                kotlin.jvm.internal.h.g(onNextClicked, "$onNextClicked");
                onNextClicked.invoke();
                break;
        }
    }
}
