package androidx.compose.ui.semantics;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f12142a = t.b("ContentDescription", new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$ContentDescription$1
        @Override // kotlin.jvm.functions.Function2
        public final List<String> invoke(List<String> list, List<String> list2) {
            if (list == null) {
                return list2;
            }
            ArrayList arrayListG1 = kotlin.collections.s.g1(list);
            arrayListG1.addAll(list2);
            return arrayListG1;
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f12143b = t.a("StateDescription");
    public static final u c = t.a("ProgressBarRangeInfo");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f12144d = t.b("PaneTitle", new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$PaneTitle$1
        @Override // kotlin.jvm.functions.Function2
        public final String invoke(String str, String str2) {
            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f12145e = t.a("SelectableGroup");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u f12146f = t.a("CollectionInfo");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u f12147g = t.a("CollectionItemInfo");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f12148h = t.a("Heading");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u f12149i = t.a("Disabled");
    public static final u j = t.a("LiveRegion");
    public static final u k = t.a("Focused");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final u f12150l = t.a("IsTraversalGroup");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final u f12151m = new u("InvisibleToUser", new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$InvisibleToUser$1
        @Override // kotlin.jvm.functions.Function2
        public final kotlin.m invoke(kotlin.m mVar, kotlin.m mVar2) {
            return mVar;
        }
    });

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final u f12152n = t.b("TraversalIndex", new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$TraversalIndex$1
        public final Float invoke(Float f10, float f11) {
            return f10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((Float) obj, ((Number) obj2).floatValue());
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final u f12153o = t.a("HorizontalScrollAxisRange");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final u f12154p = t.a("VerticalScrollAxisRange");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final u f12155q = t.b("IsPopup", new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$IsPopup$1
        @Override // kotlin.jvm.functions.Function2
        public final kotlin.m invoke(kotlin.m mVar, kotlin.m mVar2) {
            throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final u f12156r = t.b("IsDialog", new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$IsDialog$1
        @Override // kotlin.jvm.functions.Function2
        public final kotlin.m invoke(kotlin.m mVar, kotlin.m mVar2) {
            throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
        }
    });

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final u f12157s = t.b("Role", new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$Role$1
        @Override // kotlin.jvm.functions.Function2
        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m345invokeqtAw6s((h) obj, ((h) obj2).f12103a);
        }

        /* JADX INFO: renamed from: invoke-qtA-w6s, reason: not valid java name */
        public final h m345invokeqtAw6s(h hVar, int i3) {
            return hVar;
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final u f12158t = new u(new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$TestTag$1
        @Override // kotlin.jvm.functions.Function2
        public final String invoke(String str, String str2) {
            return str;
        }
    }, false, "TestTag");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final u f12159u = t.b("Text", new Function2() { // from class: androidx.compose.ui.semantics.SemanticsProperties$Text$1
        @Override // kotlin.jvm.functions.Function2
        public final List<androidx.compose.ui.text.f> invoke(List<androidx.compose.ui.text.f> list, List<androidx.compose.ui.text.f> list2) {
            if (list == null) {
                return list2;
            }
            ArrayList arrayListG1 = kotlin.collections.s.g1(list);
            arrayListG1.addAll(list2);
            return arrayListG1;
        }
    });

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final u f12160v = new u("TextSubstitution");
    public static final u w = new u("IsShowingTextSubstitution");
    public static final u x = t.a("EditableText");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final u f12161y = t.a("TextSelectionRange");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final u f12162z = t.a("ImeAction");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final u f12137A = t.a("Selected");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final u f12138B = t.a("ToggleableState");

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final u f12139C = t.a("Password");

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final u f12140D = t.a("Error");

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final u f12141E = new u("IndexForKey");
}
