package org.bouncycastle.pqc.crypto.xmss;

import java.io.Serializable;
import java.util.Stack;

/* JADX INFO: loaded from: classes5.dex */
class BDSTreeHash implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;
    private int height;
    private final int initialHeight;
    private int nextIndex;
    private XMSSNode tailNode;
    private boolean initialized = false;
    private boolean finished = false;

    public BDSTreeHash(int i3) {
        this.initialHeight = i3;
    }

    public int getHeight() {
        if (!this.initialized || this.finished) {
            return Integer.MAX_VALUE;
        }
        return this.height;
    }

    public int getIndexLeaf() {
        return this.nextIndex;
    }

    public XMSSNode getTailNode() {
        return this.tailNode;
    }

    public void initialize(int i3) {
        this.tailNode = null;
        this.height = this.initialHeight;
        this.nextIndex = i3;
        this.initialized = true;
        this.finished = false;
    }

    public boolean isFinished() {
        return this.finished;
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    public void setNode(XMSSNode xMSSNode) {
        this.tailNode = xMSSNode;
        int height = xMSSNode.getHeight();
        this.height = height;
        if (height == this.initialHeight) {
            this.finished = true;
        }
    }

    public void update(Stack<XMSSNode> stack, i iVar, byte[] bArr, byte[] bArr2, h hVar) {
        int i3;
        long j;
        int i10;
        int i11;
        int i12;
        if (hVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.finished || !this.initialized) {
            throw new IllegalStateException("finished or not initialized");
        }
        f fVar = new f(1);
        fVar.c = hVar.f36644a;
        fVar.f36645b = hVar.f36645b;
        int i13 = this.nextIndex;
        fVar.f36630e = i13;
        fVar.f36631f = hVar.f36637f;
        fVar.f36632g = hVar.f36638g;
        fVar.f36646d = hVar.f36646d;
        h hVar2 = new h(fVar);
        long j2 = hVar2.f36645b;
        f fVar2 = new f(0);
        int i14 = hVar2.f36644a;
        fVar2.c = i14;
        fVar2.f36645b = j2;
        fVar2.f36630e = i13;
        g gVar = new g(fVar2);
        d dVar = new d();
        dVar.c = i14;
        dVar.f36645b = j2;
        dVar.f36627f = i13;
        e eVar = new e(dVar);
        iVar.d(iVar.c(bArr2, hVar2), bArr);
        XMSSNode xMSSNodeC = com.bumptech.glide.c.C(iVar, iVar.b(hVar2), gVar);
        while (true) {
            i3 = eVar.f36646d;
            j = eVar.f36645b;
            boolean zIsEmpty = stack.isEmpty();
            i10 = eVar.f36629f;
            i11 = eVar.f36628e;
            i12 = eVar.f36644a;
            if (zIsEmpty || stack.peek().getHeight() != xMSSNodeC.getHeight() || stack.peek().getHeight() == this.initialHeight) {
                break;
            }
            d dVar2 = new d();
            dVar2.c = i12;
            dVar2.f36645b = j;
            dVar2.f36626e = i11;
            dVar2.f36627f = (i10 - 1) / 2;
            dVar2.f36646d = i3;
            e eVar2 = new e(dVar2);
            XMSSNode xMSSNodeL = com.bumptech.glide.c.L(iVar, stack.pop(), xMSSNodeC, eVar2);
            XMSSNode xMSSNode = new XMSSNode(xMSSNodeL.getHeight() + 1, xMSSNodeL.getValue());
            d dVar3 = new d();
            dVar3.c = eVar2.f36644a;
            dVar3.f36645b = eVar2.f36645b;
            dVar3.f36626e = eVar2.f36628e + 1;
            dVar3.f36627f = eVar2.f36629f;
            dVar3.f36646d = eVar2.f36646d;
            eVar = new e(dVar3);
            xMSSNodeC = xMSSNode;
        }
        XMSSNode xMSSNode2 = this.tailNode;
        if (xMSSNode2 == null) {
            this.tailNode = xMSSNodeC;
        } else if (xMSSNode2.getHeight() == xMSSNodeC.getHeight()) {
            d dVar4 = new d();
            dVar4.c = i12;
            dVar4.f36645b = j;
            dVar4.f36626e = i11;
            dVar4.f36627f = (i10 - 1) / 2;
            dVar4.f36646d = i3;
            xMSSNodeC = new XMSSNode(this.tailNode.getHeight() + 1, com.bumptech.glide.c.L(iVar, this.tailNode, xMSSNodeC, new e(dVar4)).getValue());
            this.tailNode = xMSSNodeC;
        } else {
            stack.push(xMSSNodeC);
        }
        if (this.tailNode.getHeight() == this.initialHeight) {
            this.finished = true;
        } else {
            this.height = xMSSNodeC.getHeight();
            this.nextIndex++;
        }
    }

    public BDSTreeHash clone() {
        BDSTreeHash bDSTreeHash = new BDSTreeHash(this.initialHeight);
        bDSTreeHash.tailNode = this.tailNode;
        bDSTreeHash.height = this.height;
        bDSTreeHash.nextIndex = this.nextIndex;
        bDSTreeHash.initialized = this.initialized;
        bDSTreeHash.finished = this.finished;
        return bDSTreeHash;
    }
}
