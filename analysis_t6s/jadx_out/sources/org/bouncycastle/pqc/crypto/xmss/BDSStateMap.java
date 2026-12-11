package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public class BDSStateMap implements Serializable {
    private static final long serialVersionUID = -3464451825208522308L;
    private final Map<Integer, BDS> bdsState = new TreeMap();
    private transient long maxIndex;

    public BDSStateMap(long j) {
        this.maxIndex = j;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.maxIndex = objectInputStream.available() != 0 ? objectInputStream.readLong() : 0L;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(this.maxIndex);
    }

    public BDS get(int i3) {
        return this.bdsState.get(Integer.valueOf(i3));
    }

    public long getMaxIndex() {
        return this.maxIndex;
    }

    public boolean isEmpty() {
        return this.bdsState.isEmpty();
    }

    public void put(int i3, BDS bds) {
        this.bdsState.put(Integer.valueOf(i3), bds);
    }

    public BDS update(int i3, byte[] bArr, byte[] bArr2, h hVar) {
        return this.bdsState.put(Integer.valueOf(i3), this.bdsState.get(Integer.valueOf(i3)).getNextState(bArr, bArr2, hVar));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ba  */
    public void updateState(l lVar, long j, byte[] bArr, byte[] bArr2) {
        long j2;
        long j3;
        int i3;
        p pVar;
        l lVar2 = lVar;
        p pVar2 = lVar2.f36649b;
        int i10 = pVar2.f36669b;
        long j9 = j >> i10;
        long j10 = (1 << i10) - 1;
        int i11 = (int) (j & j10);
        f fVar = new f(1);
        fVar.f36645b = j9;
        fVar.f36630e = i11;
        h hVar = new h(fVar);
        int i12 = 1;
        int i13 = 1 << i10;
        int i14 = i13 - 1;
        if (i11 < i14) {
            if (get(0) == null || i11 == 0) {
                put(0, new BDS(pVar2, bArr, bArr2, hVar));
            }
            update(0, bArr, bArr2, hVar);
        }
        while (i12 < lVar2.f36650d) {
            int i15 = i10;
            long j11 = j9;
            int i16 = (int) (j11 & j10);
            long j12 = j11 >> i15;
            f fVar2 = new f(1);
            fVar2.c = i12;
            fVar2.f36645b = j12;
            fVar2.f36630e = i16;
            h hVar2 = new h(fVar2);
            if (this.bdsState.get(Integer.valueOf(i12)) != null) {
                j2 = j12;
                if (j == 0) {
                    j3 = j10;
                    i3 = i15;
                } else {
                    j3 = j10;
                    i3 = i15;
                    if (j % ((long) Math.pow(i13, i12 + 1)) == 0) {
                    }
                }
                if (i16 < i14 || j == 0) {
                    pVar = pVar2;
                } else {
                    pVar = pVar2;
                    if ((j + 1) % ((long) Math.pow(i13, i12)) == 0) {
                        update(i12, bArr, bArr2, hVar2);
                    }
                }
                i12++;
                pVar2 = pVar;
                i10 = i3;
                j9 = j2;
                j10 = j3;
                lVar2 = lVar;
            } else {
                j2 = j12;
                j3 = j10;
                i3 = i15;
            }
            this.bdsState.put(Integer.valueOf(i12), new BDS(pVar2, bArr, bArr2, hVar2));
            if (i16 < i14) {
                pVar = pVar2;
            } else {
                pVar = pVar2;
            }
            i12++;
            pVar2 = pVar;
            i10 = i3;
            j9 = j2;
            j10 = j3;
            lVar2 = lVar;
        }
    }

    public BDSStateMap withWOTSDigest(C1922q c1922q) {
        BDSStateMap bDSStateMap = new BDSStateMap(this.maxIndex);
        for (Integer num : this.bdsState.keySet()) {
            bDSStateMap.bdsState.put(num, this.bdsState.get(num).withWOTSDigest(c1922q));
        }
        return bDSStateMap;
    }

    public BDSStateMap(BDSStateMap bDSStateMap, long j) {
        for (Integer num : bDSStateMap.bdsState.keySet()) {
            this.bdsState.put(num, new BDS(bDSStateMap.bdsState.get(num)));
        }
        this.maxIndex = j;
    }

    public BDSStateMap(l lVar, long j, byte[] bArr, byte[] bArr2) {
        this.maxIndex = (1 << lVar.c) - 1;
        for (long j2 = 0; j2 < j; j2++) {
            updateState(lVar, j2, bArr, bArr2);
        }
    }
}
