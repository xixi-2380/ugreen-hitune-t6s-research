package io.mimi.sdk.authflow.fragment.connectdevice;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.M;
import com.ugreen.iot.R;
import kotlin.Metadata;
import p107i.C1754g;
import p107i.DialogInterfaceC1755h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/authflow/fragment/connectdevice/m;", "Lio/mimi/sdk/authflow/fragment/connectdevice/p;", "<init>", "()V", "libauthflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class m extends p {
    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialog) {
        kotlin.jvm.internal.h.g(dialog, "dialog");
        super.onCancel(dialog);
        ((ScanCodeFragment) k()).l().f31225q = false;
        ((ScanCodeFragment) k()).i();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final Dialog onCreateDialog(Bundle bundle) {
        C1754g c1754g = new C1754g(requireContext(), R.style.Dialog_Mimi);
        c1754g.b(R.string.mimi_device_auth_tv_error_camera_title);
        c1754g.a(R.string.mimi_device_auth_tv_error_camera_message);
        final int i3 = 0;
        c1754g.setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener(this) { // from class: io.mimi.sdk.authflow.fragment.connectdevice.l

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ m f31212b;

            {
                this.f31212b = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                switch (i3) {
                    case 0:
                        m mVar = this.f31212b;
                        ((ScanCodeFragment) mVar.k()).l().f31225q = false;
                        ((ScanCodeFragment) mVar.k()).i();
                        break;
                    default:
                        m mVar2 = this.f31212b;
                        ((ScanCodeFragment) mVar2.k()).l().f31225q = false;
                        ScanCodeFragment scanCodeFragment = (ScanCodeFragment) mVar2.k();
                        M mRequireActivity = scanCodeFragment.requireActivity();
                        Intent intent = new Intent();
                        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.fromParts("package", scanCodeFragment.requireActivity().getPackageName(), null));
                        mRequireActivity.startActivity(intent);
                        scanCodeFragment.l().f31222n = true;
                        break;
                }
            }
        });
        final int i10 = 1;
        c1754g.setPositiveButton(R.string.mimi_device_auth_tv_error_action, new DialogInterface.OnClickListener(this) { // from class: io.mimi.sdk.authflow.fragment.connectdevice.l

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ m f31212b;

            {
                this.f31212b = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                switch (i10) {
                    case 0:
                        m mVar = this.f31212b;
                        ((ScanCodeFragment) mVar.k()).l().f31225q = false;
                        ((ScanCodeFragment) mVar.k()).i();
                        break;
                    default:
                        m mVar2 = this.f31212b;
                        ((ScanCodeFragment) mVar2.k()).l().f31225q = false;
                        ScanCodeFragment scanCodeFragment = (ScanCodeFragment) mVar2.k();
                        M mRequireActivity = scanCodeFragment.requireActivity();
                        Intent intent = new Intent();
                        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.fromParts("package", scanCodeFragment.requireActivity().getPackageName(), null));
                        mRequireActivity.startActivity(intent);
                        scanCodeFragment.l().f31222n = true;
                        break;
                }
            }
        });
        DialogInterfaceC1755h dialogInterfaceC1755hCreate = c1754g.create();
        kotlin.jvm.internal.h.f(dialogInterfaceC1755hCreate, "Builder(requireContext()…gs() }\n        }.create()");
        return dialogInterfaceC1755hCreate;
    }
}
