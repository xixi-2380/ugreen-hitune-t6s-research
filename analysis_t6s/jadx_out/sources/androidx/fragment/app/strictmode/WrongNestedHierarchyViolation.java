package androidx.fragment.app.strictmode;

import androidx.compose.foundation.text.o;
import androidx.fragment.app.H;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/fragment/app/strictmode/WrongNestedHierarchyViolation;", "Landroidx/fragment/app/strictmode/Violation;", "Landroidx/fragment/app/H;", "fragment", "expectedParentFragment", "", "containerId", "<init>", "(Landroidx/fragment/app/H;Landroidx/fragment/app/H;I)V", "Landroidx/fragment/app/H;", "getExpectedParentFragment", "()Landroidx/fragment/app/H;", "I", "getContainerId", "()I", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WrongNestedHierarchyViolation extends Violation {
    private final int containerId;
    private final H expectedParentFragment;

    public WrongNestedHierarchyViolation(H fragment, H expectedParentFragment, int i3) {
        h.g(fragment, "fragment");
        h.g(expectedParentFragment, "expectedParentFragment");
        StringBuilder sb2 = new StringBuilder("Attempting to nest fragment ");
        sb2.append(fragment);
        sb2.append(" within the view of parent fragment ");
        sb2.append(expectedParentFragment);
        sb2.append(" via container with ID ");
        super(fragment, o.p(sb2, i3, " without using parent's childFragmentManager"));
        this.expectedParentFragment = expectedParentFragment;
        this.containerId = i3;
    }

    public final int getContainerId() {
        return this.containerId;
    }

    public final H getExpectedParentFragment() {
        return this.expectedParentFragment;
    }
}
