package androidx.activity.compose;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.runtime.InterfaceC0707t;
import androidx.compose.runtime.R0;
import androidx.compose.ui.platform.N;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/t;", "Landroid/app/Activity;", "invoke", "(Landroidx/compose/runtime/t;)Landroid/app/Activity;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LocalActivityKt$LocalActivity$1 extends Lambda implements Function1 {
    public static final LocalActivityKt$LocalActivity$1 INSTANCE = new LocalActivityKt$LocalActivity$1();

    public LocalActivityKt$LocalActivity$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Activity invoke(InterfaceC0707t interfaceC0707t) {
        R0 r3 = N.f11852b;
        InterfaceC0688l0 interfaceC0688l0 = (InterfaceC0688l0) interfaceC0707t;
        interfaceC0688l0.getClass();
        Context baseContext = (Context) C0663c.L(interfaceC0688l0, r3);
        while (baseContext instanceof ContextWrapper) {
            if (baseContext instanceof Activity) {
                return (Activity) baseContext;
            }
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        baseContext = null;
        return (Activity) baseContext;
    }
}
