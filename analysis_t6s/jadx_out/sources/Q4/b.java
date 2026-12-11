package Q4;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.chip.Chip;
import com.ugreen.iot.R;
import java.util.ArrayList;
import java.util.List;
import o0.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends androidx.customview.widget.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Chip f4207a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Chip chip, Chip chip2) {
        super(chip2);
        this.f4207a = chip;
    }

    @Override // androidx.customview.widget.b
    public final int getVirtualViewAt(float f10, float f11) {
        Rect rect = Chip.w;
        Chip chip = this.f4207a;
        return (chip.d() && chip.getCloseIconTouchBounds().contains(f10, f11)) ? 1 : 0;
    }

    @Override // androidx.customview.widget.b
    public final void getVisibleVirtualViews(List list) {
        d dVar;
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(0);
        Rect rect = Chip.w;
        Chip chip = this.f4207a;
        if (!chip.d() || (dVar = chip.f21136e) == null || !dVar.f4224L || chip.f21139h == null) {
            return;
        }
        arrayList.add(1);
    }

    @Override // androidx.customview.widget.b
    public final boolean onPerformActionForVirtualView(int i3, int i10, Bundle bundle) {
        boolean z10 = false;
        if (i10 == 16) {
            Chip chip = this.f4207a;
            if (i3 == 0) {
                return chip.performClick();
            }
            if (i3 == 1) {
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.f21139h;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z10 = true;
                }
                if (chip.f21148s) {
                    chip.f21147r.sendEventForVirtualView(1, 1);
                }
            }
        }
        return z10;
    }

    @Override // androidx.customview.widget.b
    public final void onPopulateNodeForHost(e eVar) {
        Chip chip = this.f4207a;
        d dVar = chip.f21136e;
        eVar.o(dVar != null && dVar.f4230R);
        eVar.q(chip.isClickable());
        eVar.p(chip.getAccessibilityClassName());
        eVar.B(chip.getText());
    }

    @Override // androidx.customview.widget.b
    public final void onPopulateNodeForVirtualView(int i3, e eVar) {
        if (i3 != 1) {
            eVar.t("");
            eVar.n(Chip.w);
            return;
        }
        Chip chip = this.f4207a;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            eVar.t(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            eVar.t(chip.getContext().getString(R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
        }
        eVar.n(chip.getCloseIconTouchBoundsInt());
        eVar.b(o0.d.f36211g);
        eVar.f36228a.setEnabled(chip.isEnabled());
    }

    @Override // androidx.customview.widget.b
    public final void onVirtualViewKeyboardFocusChanged(int i3, boolean z10) {
        if (i3 == 1) {
            Chip chip = this.f4207a;
            chip.f21142m = z10;
            chip.refreshDrawableState();
        }
    }
}
