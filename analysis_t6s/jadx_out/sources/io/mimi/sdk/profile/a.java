package io.mimi.sdk.profile;

import R1.z;
import android.content.Context;
import android.content.DialogInterface;
import com.ugreen.iot.R;
import io.mimi.sdk.profile.onboarding.q;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.InterfaceC2084j;
import p107i.C1754g;
import p107i.DialogInterfaceC1755h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f31690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Lambda f31691b;

    /* JADX WARN: Multi-variable type inference failed */
    public a(b bVar, p051dc.a aVar) {
        this.f31690a = bVar;
        this.f31691b = (Lambda) aVar;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [io.mimi.sdk.profile.n] */
    /* JADX WARN: Type inference failed for: r3v0, types: [dc.a, kotlin.jvm.internal.Lambda] */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        q qVar = (q) obj;
        b bVar = this.f31690a;
        DialogInterfaceC1755h dialogInterfaceC1755h = bVar.c;
        if (dialogInterfaceC1755h != null) {
            dialogInterfaceC1755h.hide();
        }
        DialogInterfaceC1755h dialogInterfaceC1755hC = null;
        if (qVar != null) {
            z zVar = bVar.f31693b;
            boolean z10 = qVar.f31829a;
            Context context = zVar.f4433b;
            final ?? r3 = this.f31691b;
            final p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.profile.ForcedLogOutDialogRenderer$showDialog$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m573invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m573invoke() {
                    r3.invoke();
                }
            };
            C1754g c1754g = new C1754g(context, R.style.Dialog_Mimi);
            c1754g.b(z10 ? R.string.mimi_error_auth_forced_logout_anon_title : R.string.mimi_error_auth_forced_logout_user_title);
            c1754g.a(z10 ? R.string.mimi_error_auth_forced_logout_anon_message : R.string.mimi_error_auth_forced_logout_user_message);
            C1754g positiveButton = c1754g.setPositiveButton(R.string.mimi_generic_ok, null);
            positiveButton.f30957a.f30922o = new DialogInterface.OnDismissListener() { // from class: io.mimi.sdk.profile.n
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    p051dc.a onDismiss = aVar;
                    kotlin.jvm.internal.h.g(onDismiss, "$onDismiss");
                    onDismiss.invoke();
                }
            };
            dialogInterfaceC1755hC = positiveButton.c();
        }
        bVar.c = dialogInterfaceC1755hC;
        return kotlin.m.f33901a;
    }
}
