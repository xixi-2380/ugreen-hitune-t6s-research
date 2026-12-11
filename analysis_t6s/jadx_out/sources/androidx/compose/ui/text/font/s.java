package androidx.compose.ui.text.font;

import com.facebook.react.common.assets.ReactFontManager;
import com.google.protobuf.DescriptorProtos;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f12265b;
    public static final s c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f12266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List f12267e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12268a;

    static {
        s sVar = new s(100);
        s sVar2 = new s(200);
        s sVar3 = new s(300);
        s sVar4 = new s(400);
        s sVar5 = new s(500);
        s sVar6 = new s(600);
        f12265b = sVar6;
        s sVar7 = new s(ReactFontManager.TypefaceStyle.BOLD);
        s sVar8 = new s(800);
        s sVar9 = new s(DescriptorProtos.Edition.EDITION_LEGACY_VALUE);
        c = sVar4;
        f12266d = sVar5;
        f12267e = kotlin.collections.t.b0(sVar, sVar2, sVar3, sVar4, sVar5, sVar6, sVar7, sVar8, sVar9);
    }

    public s(int i3) {
        this.f12268a = i3;
        if (1 > i3 || i3 >= 1001) {
            throw new IllegalArgumentException(p167n.B.b(i3, "Font weight can be in range [1, 1000]. Current value: ").toString());
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(s sVar) {
        return kotlin.jvm.internal.h.i(this.f12268a, sVar.f12268a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            return this.f12268a == ((s) obj).f12268a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f12268a;
    }

    public final String toString() {
        return D0.c.m(new StringBuilder("FontWeight(weight="), this.f12268a, ')');
    }
}
