package io.netty.channel.unix;

import io.netty.util.internal.EmptyArrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class PeerCredentials {
    private final int[] gids;
    private final int pid;
    private final int uid;

    public PeerCredentials(int i3, int i10, int... iArr) {
        this.pid = i3;
        this.uid = i10;
        this.gids = iArr == null ? EmptyArrays.EMPTY_INTS : iArr;
    }

    public int[] gids() {
        return (int[]) this.gids.clone();
    }

    public int pid() {
        return this.pid;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("UserCredentials[pid=");
        sb2.append(this.pid);
        sb2.append("; uid=");
        sb2.append(this.uid);
        sb2.append("; gids=[");
        int[] iArr = this.gids;
        if (iArr.length > 0) {
            sb2.append(iArr[0]);
            for (int i3 = 1; i3 < this.gids.length; i3++) {
                sb2.append(", ");
                sb2.append(this.gids[i3]);
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    public int uid() {
        return this.uid;
    }
}
