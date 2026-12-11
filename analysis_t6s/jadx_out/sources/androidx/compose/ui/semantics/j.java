package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f12106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f12107b;
    public static final u c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f12108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f12109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u f12110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u f12111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f12112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u f12113i;
    public static final u j;
    public static final u k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final u f12114l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final u f12115m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final u f12116n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final u f12117o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final u f12118p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final u f12119q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final u f12120r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final u f12121s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final u f12122t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final u f12123u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final u f12124v;
    public static final u w;
    public static final u x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final u f12125y;

    static {
        SemanticsPropertiesKt$ActionPropertyKey$1 semanticsPropertiesKt$ActionPropertyKey$1 = new Function2() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
            @Override // kotlin.jvm.functions.Function2
            public final a invoke(a aVar, a aVar2) {
                String str;
                kotlin.a aVar3;
                if (aVar == null || (str = aVar.f12090a) == null) {
                    str = aVar2.f12090a;
                }
                if (aVar == null || (aVar3 = aVar.f12091b) == null) {
                    aVar3 = aVar2.f12091b;
                }
                return new a(str, aVar3);
            }
        };
        f12106a = t.b("GetTextLayoutResult", semanticsPropertiesKt$ActionPropertyKey$1);
        f12107b = t.b("OnClick", semanticsPropertiesKt$ActionPropertyKey$1);
        c = t.b("OnLongClick", semanticsPropertiesKt$ActionPropertyKey$1);
        f12108d = t.b("ScrollBy", semanticsPropertiesKt$ActionPropertyKey$1);
        f12109e = t.b("ScrollToIndex", semanticsPropertiesKt$ActionPropertyKey$1);
        f12110f = t.b("SetProgress", semanticsPropertiesKt$ActionPropertyKey$1);
        f12111g = t.b("SetSelection", semanticsPropertiesKt$ActionPropertyKey$1);
        f12112h = t.b("SetText", semanticsPropertiesKt$ActionPropertyKey$1);
        f12113i = t.b("SetTextSubstitution", semanticsPropertiesKt$ActionPropertyKey$1);
        j = t.b("ShowTextSubstitution", semanticsPropertiesKt$ActionPropertyKey$1);
        k = t.b("ClearTextSubstitution", semanticsPropertiesKt$ActionPropertyKey$1);
        f12114l = t.b("InsertTextAtCursor", semanticsPropertiesKt$ActionPropertyKey$1);
        f12115m = t.b("PerformImeAction", semanticsPropertiesKt$ActionPropertyKey$1);
        f12116n = t.b("CopyText", semanticsPropertiesKt$ActionPropertyKey$1);
        f12117o = t.b("CutText", semanticsPropertiesKt$ActionPropertyKey$1);
        f12118p = t.b("PasteText", semanticsPropertiesKt$ActionPropertyKey$1);
        f12119q = t.b("Expand", semanticsPropertiesKt$ActionPropertyKey$1);
        f12120r = t.b("Collapse", semanticsPropertiesKt$ActionPropertyKey$1);
        f12121s = t.b("Dismiss", semanticsPropertiesKt$ActionPropertyKey$1);
        f12122t = t.b("RequestFocus", semanticsPropertiesKt$ActionPropertyKey$1);
        f12123u = t.a("CustomActions");
        f12124v = t.b("PageUp", semanticsPropertiesKt$ActionPropertyKey$1);
        w = t.b("PageLeft", semanticsPropertiesKt$ActionPropertyKey$1);
        x = t.b("PageDown", semanticsPropertiesKt$ActionPropertyKey$1);
        f12125y = t.b("PageRight", semanticsPropertiesKt$ActionPropertyKey$1);
    }
}
