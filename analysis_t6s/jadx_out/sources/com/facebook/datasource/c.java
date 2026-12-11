package com.facebook.datasource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements f {
    @Override // com.facebook.datasource.f
    public void onFailure(d dVar) {
        try {
            onFailureImpl(dVar);
        } finally {
            dVar.close();
        }
    }

    public abstract void onFailureImpl(d dVar);

    @Override // com.facebook.datasource.f
    public void onNewResult(d dVar) {
        b bVar = (b) dVar;
        boolean zF = bVar.f();
        try {
            onNewResultImpl(bVar);
        } finally {
            if (zF) {
                bVar.close();
            }
        }
    }

    public abstract void onNewResultImpl(d dVar);

    @Override // com.facebook.datasource.f
    public void onCancellation(d dVar) {
    }

    @Override // com.facebook.datasource.f
    public void onProgressUpdate(d dVar) {
    }
}
