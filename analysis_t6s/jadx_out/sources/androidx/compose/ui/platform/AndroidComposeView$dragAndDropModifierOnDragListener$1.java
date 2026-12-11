package androidx.compose.ui.platform;

import android.content.res.Resources;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class AndroidComposeView$dragAndDropModifierOnDragListener$1 extends FunctionReferenceImpl implements p051dc.o {
    public AndroidComposeView$dragAndDropModifierOnDragListener$1(Object obj) {
        super(3, obj, r.class, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", 0);
    }

    @Override // p051dc.o
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        if (obj == null) {
            return m328invoke12SF9DM(null, ((F.f) obj2).f1567a, (Function1) obj3);
        }
        throw new ClassCastException();
    }

    /* JADX INFO: renamed from: invoke-12SF9DM, reason: not valid java name */
    public final Boolean m328invoke12SF9DM(androidx.compose.ui.draganddrop.h hVar, long j, Function1 function1) {
        r rVar = (r) this.receiver;
        Class cls = r.f11986v0;
        Resources resources = rVar.getContext().getResources();
        return Boolean.valueOf(H.f11841a.a(rVar, hVar, new androidx.compose.ui.draganddrop.a(new T.c(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), j, function1)));
    }
}
