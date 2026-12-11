package M4;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.C0863b;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends C0863b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3371b;

    public /* synthetic */ e(Object obj, int i3) {
        this.f3370a = i3;
        this.f3371b = obj;
    }

    @Override // androidx.core.view.C0863b
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f3370a) {
            case 3:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) this.f3371b).f21231d);
                break;
            default:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }

    @Override // androidx.core.view.C0863b
    public final void onInitializeAccessibilityNodeInfo(View view, o0.e eVar) {
        int i3 = this.f3370a;
        Object obj = this.f3371b;
        switch (i3) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = eVar.f36228a;
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                if (((i) obj).j) {
                    eVar.a(1048576);
                    accessibilityNodeInfo.setDismissable(true);
                } else {
                    accessibilityNodeInfo.setDismissable(false);
                }
                break;
            case 1:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                int i10 = MaterialButtonToggleGroup.k;
                int i11 = -1;
                if (view instanceof MaterialButton) {
                    int i12 = 0;
                    for (int i13 = 0; i13 < materialButtonToggleGroup.getChildCount(); i13++) {
                        if (materialButtonToggleGroup.getChildAt(i13) == view) {
                            i11 = i12;
                        } else {
                            if ((materialButtonToggleGroup.getChildAt(i13) instanceof MaterialButton) && materialButtonToggleGroup.c(i13)) {
                                i12++;
                            }
                        }
                    }
                }
                eVar.s(we.h.a(0, 1, i11, 1, ((MaterialButton) view).f21122o));
                break;
            case 2:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                MaterialCalendar materialCalendar = (MaterialCalendar) obj;
                eVar.v(materialCalendar.f21159m.getVisibility() == 0 ? materialCalendar.getString(R.string.mtrl_picker_toggle_to_year_selection) : materialCalendar.getString(R.string.mtrl_picker_toggle_to_day_selection));
                break;
            case 3:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                eVar.o(checkableImageButton.f21232e);
                eVar.f36228a.setChecked(checkableImageButton.f21231d);
                break;
            case 4:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.o(((NavigationMenuItemView) obj).x);
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.a(1048576);
                eVar.f36228a.setDismissable(true);
                break;
        }
    }

    @Override // androidx.core.view.C0863b
    public boolean performAccessibilityAction(View view, int i3, Bundle bundle) {
        switch (this.f3370a) {
            case 0:
                if (i3 == 1048576) {
                    i iVar = (i) this.f3371b;
                    if (iVar.j) {
                        iVar.cancel();
                        return true;
                    }
                }
                return super.performAccessibilityAction(view, i3, bundle);
            case 5:
                if (i3 != 1048576) {
                    return super.performAccessibilityAction(view, i3, bundle);
                }
                ((p060e5.h) ((p060e5.f) this.f3371b)).a(3);
                return true;
            default:
                return super.performAccessibilityAction(view, i3, bundle);
        }
    }
}
