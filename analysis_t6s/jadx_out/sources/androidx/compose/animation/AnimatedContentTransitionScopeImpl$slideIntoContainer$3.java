package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "S", "it", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class AnimatedContentTransitionScopeImpl$slideIntoContainer$3 extends Lambda implements Function1 {
    final /* synthetic */ Function1 $initialOffset;
    final /* synthetic */ C0405k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedContentTransitionScopeImpl$slideIntoContainer$3(Function1 function1, C0405k c0405k) {
        super(1);
        this.$initialOffset = function1;
        this.this$0 = c0405k;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    public final Integer invoke(int i3) {
        Function1 function1 = this.$initialOffset;
        int iE = (int) (C0405k.e(this.this$0) & 4294967295L);
        long jD = C0405k.d(this.this$0, F0.a.a(i3, i3), C0405k.e(this.this$0));
        int i10 = T.i.c;
        return (Integer) function1.invoke(Integer.valueOf(iE - ((int) (jD & 4294967295L))));
    }
}
