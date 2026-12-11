package p144l1;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f35458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f35459b;
    public ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35460d;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BleFileDataAck{ackGroup=");
        sb2.append(this.f35458a);
        sb2.append(", ackSeq=");
        sb2.append(this.f35459b);
        sb2.append(", ackFlag=");
        sb2.append(this.c);
        sb2.append(", ackCmdType=");
        return D0.c.m(sb2, this.f35460d, '}');
    }
}
