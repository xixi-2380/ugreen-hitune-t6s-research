package io.mimi.sdk.ux.widget;

import M4.j;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/ux/widget/BaseBottomSheetDialogFragment;", "LM4/j;", "<init>", "()V", "libux_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class BaseBottomSheetDialogFragment extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f32616b = new p051dc.a() { // from class: io.mimi.sdk.ux.widget.BaseBottomSheetDialogFragment$backPressHandler$1
        @Override // p051dc.a
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    };
    public final boolean c = true;

    /* JADX INFO: renamed from: k */
    public boolean getF31952e() {
        return false;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public boolean getC() {
        return this.c;
    }

    @Override // M4.j, p107i.B, androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        h.f(contextRequireContext, "requireContext()");
        c cVar = new c(contextRequireContext, R.style.MimiBottomSheetDialogTheme);
        cVar.f32626r = true;
        super.onCreateDialog(bundle);
        cVar.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: io.mimi.sdk.ux.widget.a
            /* JADX WARN: Type inference failed for: r1v6, types: [dc.a, java.lang.Object] */
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i3, KeyEvent keyEvent) {
                if (i3 == 4 && keyEvent.getAction() == 1) {
                    return ((Boolean) this.f32618a.f32616b.invoke()).booleanValue();
                }
                return false;
            }
        });
        cVar.f32626r = getC();
        cVar.f32625q = getF31952e();
        return cVar;
    }

    @Override // androidx.fragment.app.H
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        h.g(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.mimi_fragment_dialog_bottom_sheet, viewGroup, false);
        h.f(viewInflate, "inflater.inflate(R.layou…_sheet, container, false)");
        return viewInflate;
    }
}
