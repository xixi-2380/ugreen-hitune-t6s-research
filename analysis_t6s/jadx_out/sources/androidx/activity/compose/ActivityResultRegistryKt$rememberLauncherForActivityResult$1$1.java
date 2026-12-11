package androidx.activity.compose;

import androidx.compose.runtime.F;
import androidx.compose.runtime.G;
import androidx.compose.runtime.Q0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"I", "O", "Landroidx/compose/runtime/G;", "Landroidx/compose/runtime/F;", "invoke", "(Landroidx/compose/runtime/G;)Landroidx/compose/runtime/F;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1 extends Lambda implements Function1 {
    final /* synthetic */ androidx.activity.result.k $activityResultRegistry;
    final /* synthetic */ p068f.b $contract;
    final /* synthetic */ Q0 $currentOnResult;
    final /* synthetic */ String $key;
    final /* synthetic */ a $realLauncher;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1(a aVar, androidx.activity.result.k kVar, String str, p068f.b bVar, Q0 q3) {
        super(1);
        this.$activityResultRegistry = kVar;
        this.$key = str;
        this.$contract = bVar;
        this.$currentOnResult = q3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(Q0 q3, Object obj) {
        ((Function1) q3.getValue()).invoke(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final F invoke(G g3) {
        androidx.activity.result.k kVar = this.$activityResultRegistry;
        String str = this.$key;
        p068f.b bVar = this.$contract;
        final Q0 q3 = this.$currentOnResult;
        kVar.d(str, bVar, new androidx.activity.result.c() { // from class: androidx.activity.compose.b
            @Override // androidx.activity.result.c
            public final void onActivityResult(Object obj) {
                ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1.invoke$lambda$0(q3, obj);
            }
        });
        throw null;
    }
}
