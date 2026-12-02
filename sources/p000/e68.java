package p000;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e68 extends AbstractC0264h1 implements Serializable {

    /* JADX INFO: renamed from: j */
    public static final e68 f7223j = new e68(g05.f10303v);

    /* JADX INFO: renamed from: i */
    public final g05 f7224i;

    public e68() {
        this.f7224i = new g05();
    }

    @Override // p000.AbstractC0264h1
    /* JADX INFO: renamed from: a */
    public final int mo2805a() {
        return this.f7224i.f10312q;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.f7224i.m3886a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        this.f7224i.m3888d();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f7224i.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f7224i.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f7224i.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        g05 g05Var = this.f7224i;
        g05Var.getClass();
        return new d05(g05Var, (byte) 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        g05 g05Var = this.f7224i;
        g05Var.m3888d();
        int iM3892h = g05Var.m3892h(obj);
        if (iM3892h < 0) {
            return false;
        }
        g05Var.m3896l(iM3892h);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        this.f7224i.m3888d();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        this.f7224i.m3888d();
        return super.retainAll(collection);
    }

    public e68(g05 g05Var) {
        g05Var.getClass();
        this.f7224i = g05Var;
    }
}
