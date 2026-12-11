package androidx.compose.ui.text.font;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/font/A;", "typeRequest", "Landroidx/compose/ui/text/font/D;", "invoke", "(Landroidx/compose/ui/text/font/A;)Landroidx/compose/ui/text/font/D;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class FontFamilyResolverImpl$preload$2 extends Lambda implements Function1 {
    final /* synthetic */ l this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FontFamilyResolverImpl$preload$2(l lVar) {
        super(1);
        this.this$0 = lVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final D invoke(A a2) {
        o oVar = this.this$0.f12256d;
        AnonymousClass1 anonymousClass1 = new Function1() { // from class: androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$2.1
            public final void invoke(C c) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C) obj);
                return kotlin.m.f33901a;
            }
        };
        oVar.getClass();
        k kVar = a2.f12240a;
        G1.b bVar = this.this$0.f12257e;
        AnonymousClass2 anonymousClass2 = new Function1() { // from class: androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$2.2
            public final void invoke(C c) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C) obj);
                return kotlin.m.f33901a;
            }
        };
        C cM = bVar.m(a2);
        if (cM != null) {
            return cM;
        }
        throw new IllegalStateException("Could not load font");
    }
}
