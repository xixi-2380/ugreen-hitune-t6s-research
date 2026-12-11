package Z6;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6650b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6651d;

    public a(int i3) {
        this.f6649a = i3;
        switch (i3) {
            case 1:
                break;
            default:
                this.f6650b = false;
                this.c = 0;
                this.f6651d = 0;
                break;
        }
    }

    public void a(int i3) {
        if (i3 != 0) {
            this.f6650b = true;
        } else {
            this.f6650b = false;
        }
        if (!this.f6650b) {
            this.c = 0;
            this.f6651d = 0;
        } else if (i3 == 1) {
            this.c = 0;
            this.f6651d = 1;
        } else if (i3 == 2) {
            this.c = 1;
            this.f6651d = 0;
        } else {
            this.c = 0;
            this.f6651d = 0;
        }
    }

    public String toString() {
        switch (this.f6649a) {
            case 0:
                return String.format("activeBankNumber=%d, updateBankNumber=%d", Integer.valueOf(this.c), Integer.valueOf(this.f6651d));
            case 1:
                StringBuilder sb2 = new StringBuilder("DIS {");
                if (this.f6650b) {
                    sb2.append(String.format(Locale.US, "\n\t\tVID=0x%04X(%d), PID=0x%04X(%d)", Integer.valueOf(this.c), Integer.valueOf(this.c), Integer.valueOf(this.f6651d), Integer.valueOf(this.f6651d)));
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public a(int i3, boolean z10, int i10) {
        this.f6649a = 2;
        this.c = i3;
        this.f6650b = z10;
        this.f6651d = i10;
    }
}
