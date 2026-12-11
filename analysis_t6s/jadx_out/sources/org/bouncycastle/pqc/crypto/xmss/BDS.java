package org.bouncycastle.pqc.crypto.xmss;

import androidx.compose.runtime.changelist.D;
import com.google.android.exoplayer2.P;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public final class BDS implements Serializable {
    private static final long serialVersionUID = 1;
    private List<XMSSNode> authenticationPath;
    private int index;
    private int k;
    private Map<Integer, XMSSNode> keep;
    private transient int maxIndex;
    private Map<Integer, LinkedList<XMSSNode>> retain;
    private XMSSNode root;
    private Stack<XMSSNode> stack;
    private final List<BDSTreeHash> treeHashInstances;
    private final int treeHeight;
    private boolean used;
    private transient i wotsPlus;

    public BDS(BDS bds) {
        this.wotsPlus = new i(bds.wotsPlus.f36639a);
        this.treeHeight = bds.treeHeight;
        this.k = bds.k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer num : bds.retain.keySet()) {
            this.retain.put(num, (LinkedList) bds.retain.get(num).clone());
        }
        Stack<XMSSNode> stack = new Stack<>();
        this.stack = stack;
        stack.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        Iterator<BDSTreeHash> it = bds.treeHashInstances.iterator();
        while (it.hasNext()) {
            this.treeHashInstances.add(it.next().clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = bds.maxIndex;
        this.used = bds.used;
    }

    private BDSTreeHash getBDSTreeHashInstanceForUpdate() {
        BDSTreeHash bDSTreeHash = null;
        for (BDSTreeHash bDSTreeHash2 : this.treeHashInstances) {
            if (!bDSTreeHash2.isFinished() && bDSTreeHash2.isInitialized() && (bDSTreeHash == null || bDSTreeHash2.getHeight() < bDSTreeHash.getHeight() || (bDSTreeHash2.getHeight() == bDSTreeHash.getHeight() && bDSTreeHash2.getIndexLeaf() < bDSTreeHash.getIndexLeaf()))) {
                bDSTreeHash = bDSTreeHash2;
            }
        }
        return bDSTreeHash;
    }

    private void initialize(byte[] bArr, byte[] bArr2, h hVar) {
        if (hVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        long j = hVar.f36645b;
        int i3 = hVar.f36644a;
        f fVar = new f(0);
        fVar.c = i3;
        fVar.f36645b = j;
        g gVar = new g(fVar);
        d dVar = new d();
        dVar.c = i3;
        dVar.f36645b = j;
        e eVar = new e(dVar);
        for (int i10 = 0; i10 < (1 << this.treeHeight); i10++) {
            f fVar2 = new f(1);
            fVar2.c = hVar.f36644a;
            fVar2.f36645b = hVar.f36645b;
            fVar2.f36630e = i10;
            fVar2.f36631f = hVar.f36637f;
            fVar2.f36632g = hVar.f36638g;
            fVar2.f36646d = hVar.f36646d;
            hVar = new h(fVar2);
            i iVar = this.wotsPlus;
            iVar.d(iVar.c(bArr2, hVar), bArr);
            P pB = this.wotsPlus.b(hVar);
            f fVar3 = new f(0);
            fVar3.c = gVar.f36644a;
            fVar3.f36645b = gVar.f36645b;
            fVar3.f36630e = i10;
            fVar3.f36631f = gVar.f36634f;
            fVar3.f36632g = gVar.f36635g;
            fVar3.f36646d = gVar.f36646d;
            gVar = new g(fVar3);
            XMSSNode xMSSNodeC = com.bumptech.glide.c.C(this.wotsPlus, pB, gVar);
            d dVar2 = new d();
            dVar2.c = eVar.f36644a;
            dVar2.f36645b = eVar.f36645b;
            dVar2.f36627f = i10;
            dVar2.f36646d = eVar.f36646d;
            eVar = new e(dVar2);
            while (!this.stack.isEmpty() && this.stack.peek().getHeight() == xMSSNodeC.getHeight()) {
                int height = i10 / (1 << xMSSNodeC.getHeight());
                if (height == 1) {
                    this.authenticationPath.add(xMSSNodeC);
                }
                if (height == 3 && xMSSNodeC.getHeight() < this.treeHeight - this.k) {
                    this.treeHashInstances.get(xMSSNodeC.getHeight()).setNode(xMSSNodeC);
                }
                if (height >= 3 && (height & 1) == 1 && xMSSNodeC.getHeight() >= this.treeHeight - this.k && xMSSNodeC.getHeight() <= this.treeHeight - 2) {
                    if (this.retain.get(Integer.valueOf(xMSSNodeC.getHeight())) == null) {
                        LinkedList<XMSSNode> linkedList = new LinkedList<>();
                        linkedList.add(xMSSNodeC);
                        this.retain.put(Integer.valueOf(xMSSNodeC.getHeight()), linkedList);
                    } else {
                        this.retain.get(Integer.valueOf(xMSSNodeC.getHeight())).add(xMSSNodeC);
                    }
                }
                d dVar3 = new d();
                dVar3.c = eVar.f36644a;
                dVar3.f36645b = eVar.f36645b;
                dVar3.f36626e = eVar.f36628e;
                dVar3.f36627f = (eVar.f36629f - 1) / 2;
                dVar3.f36646d = eVar.f36646d;
                e eVar2 = new e(dVar3);
                XMSSNode xMSSNodeL = com.bumptech.glide.c.L(this.wotsPlus, this.stack.pop(), xMSSNodeC, eVar2);
                XMSSNode xMSSNode = new XMSSNode(xMSSNodeL.getHeight() + 1, xMSSNodeL.getValue());
                d dVar4 = new d();
                dVar4.c = eVar2.f36644a;
                dVar4.f36645b = eVar2.f36645b;
                dVar4.f36626e = eVar2.f36628e + 1;
                dVar4.f36627f = eVar2.f36629f;
                dVar4.f36646d = eVar2.f36646d;
                eVar = new e(dVar4);
                xMSSNodeC = xMSSNode;
            }
            this.stack.push(xMSSNodeC);
        }
        this.root = this.stack.pop();
    }

    private void nextAuthenticationPath(byte[] bArr, byte[] bArr2, h hVar) {
        List<XMSSNode> list;
        XMSSNode xMSSNodeRemoveFirst;
        h hVar2 = hVar;
        if (hVar2 == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        long j = hVar2.f36645b;
        int i3 = hVar2.f36644a;
        if (this.used) {
            throw new IllegalStateException("index already used");
        }
        int i10 = this.index;
        if (i10 > this.maxIndex - 1) {
            throw new IllegalStateException("index out of bounds");
        }
        int i11 = this.treeHeight;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                i12 = 0;
                break;
            } else if (((i10 >> i12) & 1) == 0) {
                break;
            } else {
                i12++;
            }
        }
        if (((this.index >> (i12 + 1)) & 1) == 0 && i12 < this.treeHeight - 1) {
            this.keep.put(Integer.valueOf(i12), this.authenticationPath.get(i12));
        }
        if (i12 == 0) {
            f fVar = new f(1);
            fVar.c = i3;
            fVar.f36645b = j;
            fVar.f36630e = this.index;
            fVar.f36631f = hVar2.f36637f;
            fVar.f36632g = hVar2.f36638g;
            fVar.f36646d = hVar2.f36646d;
            hVar2 = new h(fVar);
            i iVar = this.wotsPlus;
            iVar.d(iVar.c(bArr2, hVar2), bArr);
            P pB = this.wotsPlus.b(hVar2);
            f fVar2 = new f(0);
            fVar2.c = i3;
            fVar2.f36645b = j;
            fVar2.f36630e = this.index;
            fVar2.f36631f = 0;
            fVar2.f36632g = 0;
            fVar2.f36646d = 0;
            this.authenticationPath.set(0, com.bumptech.glide.c.C(this.wotsPlus, pB, new g(fVar2)));
        } else {
            d dVar = new d();
            dVar.c = i3;
            dVar.f36645b = j;
            int i13 = i12 - 1;
            dVar.f36626e = i13;
            dVar.f36627f = this.index >> i12;
            dVar.f36646d = 0;
            e eVar = new e(dVar);
            i iVar2 = this.wotsPlus;
            iVar2.d(iVar2.c(bArr2, hVar), bArr);
            XMSSNode xMSSNodeL = com.bumptech.glide.c.L(this.wotsPlus, this.authenticationPath.get(i13), this.keep.get(Integer.valueOf(i13)), eVar);
            this.authenticationPath.set(i12, new XMSSNode(xMSSNodeL.getHeight() + 1, xMSSNodeL.getValue()));
            this.keep.remove(Integer.valueOf(i13));
            for (int i14 = 0; i14 < i12; i14++) {
                if (i14 < this.treeHeight - this.k) {
                    list = this.authenticationPath;
                    xMSSNodeRemoveFirst = this.treeHashInstances.get(i14).getTailNode();
                } else {
                    list = this.authenticationPath;
                    xMSSNodeRemoveFirst = this.retain.get(Integer.valueOf(i14)).removeFirst();
                }
                list.set(i14, xMSSNodeRemoveFirst);
            }
            int iMin = Math.min(i12, this.treeHeight - this.k);
            for (int i15 = 0; i15 < iMin; i15++) {
                int i16 = ((1 << i15) * 3) + this.index + 1;
                if (i16 < (1 << this.treeHeight)) {
                    this.treeHashInstances.get(i15).initialize(i16);
                }
            }
        }
        h hVar3 = hVar2;
        for (int i17 = 0; i17 < ((this.treeHeight - this.k) >> 1); i17++) {
            BDSTreeHash bDSTreeHashInstanceForUpdate = getBDSTreeHashInstanceForUpdate();
            if (bDSTreeHashInstanceForUpdate != null) {
                bDSTreeHashInstanceForUpdate.update(this.stack, this.wotsPlus, bArr, bArr2, hVar3);
            }
        }
        this.index++;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.maxIndex = objectInputStream.available() != 0 ? objectInputStream.readInt() : (1 << this.treeHeight) - 1;
        int i3 = this.maxIndex;
        if (i3 > (1 << this.treeHeight) - 1 || this.index > i3 + 1 || objectInputStream.available() != 0) {
            throw new IOException("inconsistent BDS data detected");
        }
    }

    private void validate() {
        if (this.authenticationPath == null) {
            throw new IllegalStateException("authenticationPath == null");
        }
        if (this.retain == null) {
            throw new IllegalStateException("retain == null");
        }
        if (this.stack == null) {
            throw new IllegalStateException("stack == null");
        }
        if (this.treeHashInstances == null) {
            throw new IllegalStateException("treeHashInstances == null");
        }
        if (this.keep == null) {
            throw new IllegalStateException("keep == null");
        }
        if (!com.bumptech.glide.d.Q(this.treeHeight, this.index)) {
            throw new IllegalStateException("index in BDS state out of bounds");
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.maxIndex);
    }

    public List<XMSSNode> getAuthenticationPath() {
        ArrayList arrayList = new ArrayList();
        Iterator<XMSSNode> it = this.authenticationPath.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public int getIndex() {
        return this.index;
    }

    public int getMaxIndex() {
        return this.maxIndex;
    }

    public BDS getNextState(byte[] bArr, byte[] bArr2, h hVar) {
        return new BDS(this, bArr, bArr2, hVar);
    }

    public XMSSNode getRoot() {
        return this.root;
    }

    public int getTreeHeight() {
        return this.treeHeight;
    }

    public boolean isUsed() {
        return this.used;
    }

    public void markUsed() {
        this.used = true;
    }

    public BDS withMaxIndex(int i3, C1922q c1922q) {
        return new BDS(this, i3, c1922q);
    }

    public BDS withWOTSDigest(C1922q c1922q) {
        return new BDS(this, c1922q);
    }

    private BDS(BDS bds, int i3, C1922q c1922q) {
        this.wotsPlus = new i(new D(c1922q));
        this.treeHeight = bds.treeHeight;
        this.k = bds.k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer num : bds.retain.keySet()) {
            this.retain.put(num, (LinkedList) bds.retain.get(num).clone());
        }
        Stack<XMSSNode> stack = new Stack<>();
        this.stack = stack;
        stack.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        Iterator<BDSTreeHash> it = bds.treeHashInstances.iterator();
        while (it.hasNext()) {
            this.treeHashInstances.add(it.next().clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = i3;
        this.used = bds.used;
        validate();
    }

    private BDS(BDS bds, C1922q c1922q) {
        this.wotsPlus = new i(new D(c1922q));
        this.treeHeight = bds.treeHeight;
        this.k = bds.k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer num : bds.retain.keySet()) {
            this.retain.put(num, (LinkedList) bds.retain.get(num).clone());
        }
        Stack<XMSSNode> stack = new Stack<>();
        this.stack = stack;
        stack.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        Iterator<BDSTreeHash> it = bds.treeHashInstances.iterator();
        while (it.hasNext()) {
            this.treeHashInstances.add(it.next().clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = bds.maxIndex;
        this.used = bds.used;
        validate();
    }

    private BDS(BDS bds, byte[] bArr, byte[] bArr2, h hVar) {
        this.wotsPlus = new i(bds.wotsPlus.f36639a);
        this.treeHeight = bds.treeHeight;
        this.k = bds.k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer num : bds.retain.keySet()) {
            this.retain.put(num, (LinkedList) bds.retain.get(num).clone());
        }
        Stack<XMSSNode> stack = new Stack<>();
        this.stack = stack;
        stack.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        Iterator<BDSTreeHash> it = bds.treeHashInstances.iterator();
        while (it.hasNext()) {
            this.treeHashInstances.add(it.next().clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = bds.maxIndex;
        this.used = false;
        nextAuthenticationPath(bArr, bArr2, hVar);
    }

    private BDS(i iVar, int i3, int i10, int i11) {
        this.wotsPlus = iVar;
        this.treeHeight = i3;
        this.maxIndex = i11;
        this.k = i10;
        if (i10 <= i3 && i10 >= 2) {
            int i12 = i3 - i10;
            if (i12 % 2 == 0) {
                this.authenticationPath = new ArrayList();
                this.retain = new TreeMap();
                this.stack = new Stack<>();
                this.treeHashInstances = new ArrayList();
                for (int i13 = 0; i13 < i12; i13++) {
                    this.treeHashInstances.add(new BDSTreeHash(i13));
                }
                this.keep = new TreeMap();
                this.index = 0;
                this.used = false;
                return;
            }
        }
        throw new IllegalArgumentException("illegal value for BDS parameter k");
    }

    public BDS(p pVar, int i3, int i10) {
        this(new i(pVar.f36674h), pVar.f36669b, pVar.c, i10);
        this.maxIndex = i3;
        this.index = i10;
        this.used = true;
    }

    public BDS(p pVar, byte[] bArr, byte[] bArr2, h hVar) {
        i iVar = new i(pVar.f36674h);
        int i3 = pVar.f36669b;
        this(iVar, i3, pVar.c, (1 << i3) - 1);
        initialize(bArr, bArr2, hVar);
    }

    public BDS(p pVar, byte[] bArr, byte[] bArr2, h hVar, int i3) {
        i iVar = new i(pVar.f36674h);
        int i10 = pVar.f36669b;
        this(iVar, i10, pVar.c, (1 << i10) - 1);
        initialize(bArr, bArr2, hVar);
        while (this.index < i3) {
            nextAuthenticationPath(bArr, bArr2, hVar);
            this.used = false;
        }
    }
}
