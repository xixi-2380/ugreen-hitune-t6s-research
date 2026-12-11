package Id;

/* JADX INFO: renamed from: Id.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC0231c extends AbstractC0230b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0232d f2795b;

    public AbstractC0231c(boolean z10, C0232d c0232d) {
        super(z10);
        this.f2795b = c0232d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AbstractC0231c)) {
            return false;
        }
        C0232d c0232d = ((AbstractC0231c) obj).f2795b;
        C0232d c0232d2 = this.f2795b;
        if (c0232d2 == null) {
            return c0232d == null;
        }
        return c0232d2.equals(c0232d);
    }

    public int hashCode() {
        int i3 = !this.f2794a ? 1 : 0;
        C0232d c0232d = this.f2795b;
        return c0232d != null ? i3 ^ c0232d.hashCode() : i3;
    }
}
