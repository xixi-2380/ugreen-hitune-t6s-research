package kotlin.io;

import java.io.File;
import java.util.ArrayDeque;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.AbstractC1932b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends AbstractC1932b {
    public final ArrayDeque c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f33878d;

    public g(i iVar) {
        this.f33878d = iVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.c = arrayDeque;
        File file = (File) iVar.f33881b;
        if (file.isDirectory()) {
            arrayDeque.push(b(file));
        } else if (file.isFile()) {
            arrayDeque.push(new d(file));
        } else {
            this.f33838a = 2;
        }
    }

    @Override // kotlin.collections.AbstractC1932b
    public final void a() {
        File file;
        while (true) {
            ArrayDeque arrayDeque = this.c;
            h hVar = (h) arrayDeque.peek();
            if (hVar == null) {
                file = null;
                break;
            }
            File fileA = hVar.a();
            if (fileA == null) {
                arrayDeque.pop();
            } else {
                if (fileA.equals(hVar.f33879a) || !fileA.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                    file = fileA;
                    break;
                }
                arrayDeque.push(b(fileA));
            }
        }
        if (file == null) {
            this.f33838a = 2;
        } else {
            this.f33839b = file;
            this.f33838a = 1;
        }
    }

    public final b b(File file) {
        int i3 = f.f33877a[((FileWalkDirection) this.f33878d.c).ordinal()];
        if (i3 == 1) {
            return new e(file);
        }
        if (i3 == 2) {
            return new c(file);
        }
        throw new NoWhenBranchMatchedException();
    }
}
