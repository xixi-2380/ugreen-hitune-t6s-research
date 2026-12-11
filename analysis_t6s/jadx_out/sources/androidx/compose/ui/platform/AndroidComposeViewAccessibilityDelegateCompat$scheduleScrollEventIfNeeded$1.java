package androidx.compose.ui.platform;

import android.view.accessibility.AccessibilityNodeInfo;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1 extends Lambda implements p051dc.a {
    final /* synthetic */ G0 $scrollObservationScope;
    final /* synthetic */ E this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1(G0 g3, E e10) {
        super(0);
        this.$scrollObservationScope = g3;
        this.this$0 = e10;
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m333invoke();
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m333invoke() {
        androidx.compose.ui.semantics.p pVar;
        androidx.compose.ui.node.B b10;
        G0 g3 = this.$scrollObservationScope;
        androidx.compose.ui.semantics.i iVar = g3.f11839e;
        androidx.compose.ui.semantics.i iVar2 = g3.f11840f;
        Float f10 = g3.c;
        Float f11 = g3.f11838d;
        float fFloatValue = (iVar == null || f10 == null) ? 0.0f : ((Number) iVar.f12104a.invoke()).floatValue() - f10.floatValue();
        float fFloatValue2 = (iVar2 == null || f11 == null) ? 0.0f : ((Number) iVar2.f12104a.invoke()).floatValue() - f11.floatValue();
        if (fFloatValue != CropImageView.DEFAULT_ASPECT_RATIO || fFloatValue2 != CropImageView.DEFAULT_ASPECT_RATIO) {
            E e10 = this.this$0;
            int i3 = this.$scrollObservationScope.f11836a;
            int[] iArr = E.f11796N;
            int iA = e10.A(i3);
            H0 h10 = (H0) this.this$0.n().get(Integer.valueOf(this.this$0.k));
            if (h10 != null) {
                E e11 = this.this$0;
                try {
                    AccessibilityNodeInfo accessibilityNodeInfo = e11.f11818l;
                    if (accessibilityNodeInfo != null) {
                        accessibilityNodeInfo.setBoundsInScreen(e11.e(h10));
                    }
                } catch (IllegalStateException unused) {
                }
            }
            this.this$0.f11810a.invalidate();
            H0 h11 = (H0) this.this$0.n().get(Integer.valueOf(iA));
            if (h11 != null && (pVar = h11.f11842a) != null && (b10 = pVar.c) != null) {
                E e12 = this.this$0;
                if (iVar != null) {
                    e12.f11820n.put(Integer.valueOf(iA), iVar);
                }
                if (iVar2 != null) {
                    e12.f11821o.put(Integer.valueOf(iA), iVar2);
                }
                e12.w(b10);
            }
        }
        if (iVar != null) {
            this.$scrollObservationScope.c = (Float) iVar.f12104a.invoke();
        }
        if (iVar2 != null) {
            this.$scrollObservationScope.f11838d = (Float) iVar2.f12104a.invoke();
        }
    }
}
