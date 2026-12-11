package com.google.zxing.pdf417.decoder;

import androidx.recyclerview.widget.V0;
import com.bumptech.glide.load.resource.bitmap.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22222d;

    public e(b bVar, boolean z10) {
        super(bVar);
        this.f22222d = z10;
    }

    public final V0 G() {
        V0[] v0Arr = (V0[]) this.c;
        a aVar = new a();
        a aVar2 = new a();
        a aVar3 = new a();
        a aVar4 = new a();
        for (V0 v1 : v0Arr) {
            if (v1 != null) {
                v1.d();
                int i3 = v1.f13431e % 30;
                int i10 = v1.f13432f;
                if (!this.f22222d) {
                    i10 += 2;
                }
                int i11 = i10 % 3;
                if (i11 == 0) {
                    aVar2.b((i3 * 3) + 1);
                } else if (i11 == 1) {
                    aVar4.b(i3 / 3);
                    aVar3.b(i3 % 3);
                } else if (i11 == 2) {
                    aVar.b(i3 + 1);
                }
            }
        }
        if (aVar.a().length == 0 || aVar2.a().length == 0 || aVar3.a().length == 0 || aVar4.a().length == 0 || aVar.a()[0] < 1 || aVar2.a()[0] + aVar3.a()[0] < 3 || aVar2.a()[0] + aVar3.a()[0] > 90) {
            return null;
        }
        V0 v3 = new V0(aVar.a()[0], aVar2.a()[0], aVar3.a()[0], aVar4.a()[0], 1, (byte) 0);
        H(v0Arr, v3);
        return v3;
    }

    public final void H(V0[] v0Arr, V0 v1) {
        for (int i3 = 0; i3 < v0Arr.length; i3++) {
            V0 v3 = v0Arr[i3];
            if (v3 != null) {
                int i10 = v3.f13431e % 30;
                int i11 = v3.f13432f;
                if (i11 > v1.f13432f) {
                    v0Arr[i3] = null;
                } else {
                    if (!this.f22222d) {
                        i11 += 2;
                    }
                    int i12 = i11 % 3;
                    if (i12 != 0) {
                        if (i12 != 1) {
                            if (i12 == 2 && i10 + 1 != v1.f13429b) {
                                v0Arr[i3] = null;
                            }
                        } else if (i10 / 3 != v1.c || i10 % 3 != v1.f13431e) {
                            v0Arr[i3] = null;
                        }
                    } else if ((i10 * 3) + 1 != v1.f13430d) {
                        v0Arr[i3] = null;
                    }
                }
            }
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.y
    public final String toString() {
        return "IsLeft: " + this.f22222d + '\n' + super.toString();
    }
}
