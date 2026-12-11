package androidx.compose.material3;

import android.content.res.Configuration;
import androidx.compose.ui.graphics.C0726i;
import androidx.compose.ui.layout.InterfaceC0759p;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/draw/c;", "Landroidx/compose/ui/layout/p;", "anchorLayoutCoordinates", "Landroidx/compose/ui/draw/g;", "invoke", "(Landroidx/compose/ui/draw/c;Landroidx/compose/ui/layout/p;)Landroidx/compose/ui/draw/g;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class Tooltip_androidKt$PlainTooltip$customModifier$1$1 extends Lambda implements Function2 {
    final /* synthetic */ S $caretProperties;
    final /* synthetic */ Configuration $configuration;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ T.b $density;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tooltip_androidKt$PlainTooltip$customModifier$1$1(T.b bVar, Configuration configuration, long j, S s10) {
        super(2);
        this.$density = bVar;
        this.$configuration = configuration;
        this.$containerColor = j;
        this.$caretProperties = s10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final androidx.compose.ui.draw.g invoke(androidx.compose.ui.draw.c cVar, final InterfaceC0759p interfaceC0759p) {
        final long j = this.$containerColor;
        final C0726i c0726iG = androidx.compose.ui.graphics.C.g();
        if (interfaceC0759p == null) {
            return cVar.a(new Function1() { // from class: androidx.compose.material3.Tooltip_androidKt$drawCaretWithPath$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((G.c) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(G.c cVar2) {
                    if (interfaceC0759p != null) {
                        androidx.compose.ui.node.D d10 = (androidx.compose.ui.node.D) cVar2;
                        d10.a();
                        G.e.s0(d10, c0726iG, j, CropImageView.DEFAULT_ASPECT_RATIO, null, 60);
                    }
                }
            });
        }
        throw null;
    }
}
