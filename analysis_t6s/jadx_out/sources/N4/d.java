package N4;

import P5.k;
import androidx.compose.ui.semantics.p;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.util.Comparator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3740b;

    public /* synthetic */ d(Object obj, int i3) {
        this.f3739a = i3;
        this.f3740b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3739a) {
            case 0:
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.f3740b;
                int iCompareTo = Boolean.valueOf(materialButton.f21122o).compareTo(Boolean.valueOf(materialButton2.f21122o));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton2)));
            case 1:
                int iCompare = ((k) this.f3740b).compare(obj, obj2);
                return iCompare != 0 ? iCompare : R5.a.l(Integer.valueOf(((p) obj).f12135g), Integer.valueOf(((p) obj2).f12135g));
            default:
                AbstractC2037w abstractC2037w = (AbstractC2037w) obj;
                Function1 function1 = (Function1) this.f3740b;
                h.d(abstractC2037w);
                String string = function1.invoke(abstractC2037w).toString();
                AbstractC2037w abstractC2037w2 = (AbstractC2037w) obj2;
                h.d(abstractC2037w2);
                return R5.a.l(string, function1.invoke(abstractC2037w2).toString());
        }
    }
}
