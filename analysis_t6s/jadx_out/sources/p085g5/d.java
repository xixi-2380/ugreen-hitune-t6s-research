package p085g5;

import com.bumptech.glide.c;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30498e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(n nVar, int i3) {
        super(nVar);
        this.f30498e = i3;
    }

    @Override // p085g5.o
    public void q() {
        switch (this.f30498e) {
            case 0:
                n nVar = this.f30541b;
                nVar.f30532o = null;
                CheckableImageButton checkableImageButton = nVar.f30526g;
                checkableImageButton.setOnLongClickListener(null);
                c.S(checkableImageButton, null);
                break;
        }
    }
}
