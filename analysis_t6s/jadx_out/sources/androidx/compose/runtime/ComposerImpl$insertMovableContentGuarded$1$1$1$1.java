package androidx.compose.runtime;

import androidx.compose.runtime.changelist.C0665a;
import androidx.compose.runtime.changelist.C0666b;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComposerImpl$insertMovableContentGuarded$1$1$1$1 extends Lambda implements p051dc.a {
    final /* synthetic */ C0665a $offsetChanges;
    final /* synthetic */ y0 $reader;
    final /* synthetic */ X $to;
    final /* synthetic */ C0691n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerImpl$insertMovableContentGuarded$1$1$1$1(C0691n c0691n, C0665a c0665a, y0 y0Var, X x) {
        super(0);
        this.this$0 = c0691n;
        this.$offsetChanges = c0665a;
        this.$reader = y0Var;
        this.$to = x;
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m275invoke();
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m275invoke() {
        C0691n c0691n = this.this$0;
        C0666b c0666b = c0691n.f10794L;
        C0665a c0665a = this.$offsetChanges;
        y0 y0Var = this.$reader;
        X x = this.$to;
        C0665a c0665a2 = c0666b.f10700b;
        try {
            c0666b.f10700b = c0665a;
            y0 y0Var2 = c0691n.f10788F;
            int[] iArr = c0691n.f10809n;
            org.bouncycastle.jcajce.util.a aVar = c0691n.f10816u;
            c0691n.f10809n = null;
            c0691n.f10816u = null;
            try {
                c0691n.f10788F = y0Var;
                boolean z10 = c0666b.f10702e;
                try {
                    c0666b.f10702e = false;
                    x.getClass();
                    throw null;
                } catch (Throwable th) {
                    c0666b.f10702e = z10;
                    throw th;
                }
            } catch (Throwable th2) {
                c0691n.f10788F = y0Var2;
                c0691n.f10809n = iArr;
                c0691n.f10816u = aVar;
                throw th2;
            }
        } catch (Throwable th3) {
            c0666b.f10700b = c0665a2;
            throw th3;
        }
    }
}
