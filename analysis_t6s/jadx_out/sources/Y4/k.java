package Y4;

import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public l f6212l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public S1.c f6213m;

    @Override // Y4.h
    public final boolean d(boolean z10, boolean z11, boolean z12) {
        boolean zD = super.d(z10, z11, z12);
        if (this.c != null) {
            Settings.Global.getFloat(this.f6200a.getContentResolver(), "animator_duration_scale", 1.0f);
        }
        if (!isRunning()) {
            this.f6213m.c();
        }
        if (z10 && z12) {
            this.f6213m.v();
        }
        return zD;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:40:0x010f  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r14) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y4.k.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f6212l.f6211a.f6234a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        this.f6212l.getClass();
        return -1;
    }
}
