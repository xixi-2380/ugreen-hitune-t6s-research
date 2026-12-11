package kotlin.reflect.jvm.internal.impl.descriptors;

import android.text.TextUtils;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1981w implements p268w0.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34132b;

    public /* synthetic */ C1981w(String str, int i3) {
        this.f34131a = i3;
        this.f34132b = str;
    }

    @Override // p268w0.m
    public boolean i(CharSequence charSequence, int i3, int i10, p268w0.t tVar) {
        if (!TextUtils.equals(charSequence.subSequence(i3, i10), this.f34132b)) {
            return true;
        }
        tVar.c = (tVar.c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.f34131a) {
            case 0:
                return this.f34132b;
            default:
                return super.toString();
        }
    }

    @Override // p268w0.m
    public Object getResult() {
        return this;
    }
}
