package J2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends com.facebook.datasource.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2868b;
    public final /* synthetic */ c c;

    public a(c cVar, String str, boolean z10) {
        this.c = cVar;
        this.f2867a = str;
        this.f2868b = z10;
    }

    @Override // com.facebook.datasource.c
    public final void onFailureImpl(com.facebook.datasource.d dVar) {
        com.facebook.datasource.b bVar = (com.facebook.datasource.b) dVar;
        this.c.k(this.f2867a, bVar, bVar.c(), true);
    }

    @Override // com.facebook.datasource.c
    public final void onNewResultImpl(com.facebook.datasource.d dVar) {
        com.facebook.datasource.b bVar = (com.facebook.datasource.b) dVar;
        boolean zF = bVar.f();
        float fD = bVar.d();
        Object result = bVar.getResult();
        if (result != null) {
            this.c.l(this.f2867a, bVar, result, fD, zF, this.f2868b, false);
        } else if (zF) {
            this.c.k(this.f2867a, bVar, new NullPointerException(), true);
        }
    }

    @Override // com.facebook.datasource.c, com.facebook.datasource.f
    public final void onProgressUpdate(com.facebook.datasource.d dVar) {
        com.facebook.datasource.b bVar = (com.facebook.datasource.b) dVar;
        boolean zF = bVar.f();
        float fD = bVar.d();
        String str = this.f2867a;
        c cVar = this.c;
        if (!cVar.g(str, bVar)) {
            cVar.h("ignore_old_datasource @ onProgress", null);
            bVar.close();
        } else {
            if (zF) {
                return;
            }
            M2.a aVar = cVar.f2876f;
            com.facebook.drawee.drawable.e eVar = aVar.f3318e;
            if (eVar.c(3) == null) {
                return;
            }
            eVar.f19958r++;
            aVar.i(fD);
            eVar.a();
        }
    }
}
