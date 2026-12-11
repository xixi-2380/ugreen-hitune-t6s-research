package androidx.compose.foundation.text.selection;

import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\"\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0004H ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014j\u0002\b\u0016j\u0002\b\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionMode;", "", "<init>", "(Ljava/lang/String;I)V", "LF/d;", "LF/c;", "offset", "", "containsInclusive-Uv8p0NA", "(LF/d;J)Z", "containsInclusive", "position", "bounds", "", "compare-3MmeM6k$foundation_release", "(JLF/d;)I", "compare", "start", ViewProps.END, "isSelected-2x9bVx0$foundation_release", "(LF/d;JJ)Z", "isSelected", "Vertical", "Horizontal", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum SelectionMode {
    Vertical { // from class: androidx.compose.foundation.text.selection.SelectionMode.Vertical
        @Override // androidx.compose.foundation.text.selection.SelectionMode
        /* JADX INFO: renamed from: compare-3MmeM6k$foundation_release */
        public int mo153compare3MmeM6k$foundation_release(long position, F.d bounds) {
            if (AbstractC0508a.o(bounds, position)) {
                return 0;
            }
            if (F.c.e(position) < bounds.f1556b) {
                return -1;
            }
            return (F.c.d(position) >= bounds.f1555a || F.c.e(position) >= bounds.f1557d) ? 1 : -1;
        }
    },
    Horizontal { // from class: androidx.compose.foundation.text.selection.SelectionMode.Horizontal
        @Override // androidx.compose.foundation.text.selection.SelectionMode
        /* JADX INFO: renamed from: compare-3MmeM6k$foundation_release */
        public int mo153compare3MmeM6k$foundation_release(long position, F.d bounds) {
            if (AbstractC0508a.o(bounds, position)) {
                return 0;
            }
            if (F.c.d(position) < bounds.f1555a) {
                return -1;
            }
            return (F.c.e(position) >= bounds.f1556b || F.c.d(position) >= bounds.c) ? 1 : -1;
        }
    };

    /* synthetic */ SelectionMode(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: containsInclusive-Uv8p0NA, reason: not valid java name */
    private final boolean m152containsInclusiveUv8p0NA(F.d dVar, long j) {
        float f10 = dVar.f1555a;
        float f11 = dVar.c;
        float fD = F.c.d(j);
        if (f10 > fD || fD > f11) {
            return false;
        }
        float f12 = dVar.f1556b;
        float f13 = dVar.f1557d;
        float fE = F.c.e(j);
        return f12 <= fE && fE <= f13;
    }

    /* JADX INFO: renamed from: compare-3MmeM6k$foundation_release, reason: not valid java name */
    public abstract int mo153compare3MmeM6k$foundation_release(long position, F.d bounds);

    /* JADX INFO: renamed from: isSelected-2x9bVx0$foundation_release, reason: not valid java name */
    public final boolean m154isSelected2x9bVx0$foundation_release(F.d bounds, long start, long end) {
        if (m152containsInclusiveUv8p0NA(bounds, start) || m152containsInclusiveUv8p0NA(bounds, end)) {
            return true;
        }
        return (mo153compare3MmeM6k$foundation_release(start, bounds) > 0) ^ (mo153compare3MmeM6k$foundation_release(end, bounds) > 0);
    }
}
