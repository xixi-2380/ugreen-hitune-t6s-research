package io.mimi.sdk.ux.util.extension;

import android.view.View;
import android.view.ViewGroup;
import com.bumptech.glide.d;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "it", "Lkotlin/m;", "invoke", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ViewExtensionKt$setEnabledRecursively$1 extends Lambda implements Function1 {
    final /* synthetic */ boolean $enabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewExtensionKt$setEnabledRecursively$1(boolean z10) {
        super(1);
        this.$enabled = z10;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((View) obj);
        return m.f33901a;
    }

    public final void invoke(View it) {
        h.g(it, "it");
        boolean z10 = this.$enabled;
        it.setEnabled(z10);
        if (it instanceof ViewGroup) {
            d.D((ViewGroup) it, new ViewExtensionKt$setEnabledRecursively$1(z10));
        }
    }
}
