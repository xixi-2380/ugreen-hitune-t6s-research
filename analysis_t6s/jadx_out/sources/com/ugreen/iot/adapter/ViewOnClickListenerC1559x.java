package com.ugreen.iot.adapter;

import android.view.View;
import android.widget.RadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.youth.banner.adapter.BannerAdapter;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.ugreen.iot.adapter.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ViewOnClickListenerC1559x implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28329b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28330d;

    public /* synthetic */ ViewOnClickListenerC1559x(C1560y c1560y, int i3, p048d9.a aVar) {
        this.f28328a = 0;
        this.c = c1560y;
        this.f28329b = i3;
        this.f28330d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f28328a) {
            case 0:
                C1560y c1560y = (C1560y) this.c;
                p048d9.a aVar = (p048d9.a) this.f28330d;
                Function2 function2 = c1560y.f28332e;
                if (function2 != null) {
                    function2.invoke(kotlin.reflect.full.a.H(Integer.valueOf(this.f28329b)), kotlin.reflect.full.a.H(aVar));
                }
                break;
            case 1:
                ((BannerAdapter) this.c).lambda$onBindViewHolder$0(this.f28330d, this.f28329b, view);
                break;
            default:
                Eb.k this_with = (Eb.k) this.c;
                io.mimi.sdk.testflow.steps.setup.headphones.b this$0 = (io.mimi.sdk.testflow.steps.setup.headphones.b) this.f28330d;
                kotlin.jvm.internal.h.g(this_with, "$this_with");
                kotlin.jvm.internal.h.g(this$0, "this$0");
                ((ConstraintLayout) this_with.f1400e).setSelected(true);
                ((RadioButton) this_with.f1402g).setChecked(true);
                if (this$0.f32398d == null) {
                    this$0.f32397b.invoke();
                } else {
                    this$0.c.invoke(Integer.valueOf(this.f28329b));
                }
                break;
        }
    }

    public /* synthetic */ ViewOnClickListenerC1559x(Object obj, Object obj2, int i3, int i10) {
        this.f28328a = i10;
        this.c = obj;
        this.f28330d = obj2;
        this.f28329b = i3;
    }
}
