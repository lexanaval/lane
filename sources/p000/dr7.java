package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dr7 extends AbstractC0227g1 {

    /* JADX INFO: renamed from: i */
    public final ArrayList f6601i;

    public dr7(ArrayList arrayList) {
        this.f6601i = arrayList;
    }

    @Override // p000.AbstractC0227g1
    /* JADX INFO: renamed from: a */
    public final int mo526a() {
        return this.f6601i.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        this.f6601i.add(xb1.m12027G0(i, this), obj);
    }

    @Override // p000.AbstractC0227g1
    /* JADX INFO: renamed from: c */
    public final Object mo527c(int i) {
        return this.f6601i.remove(xb1.m12026F0(i, this));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f6601i.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.f6601i.get(xb1.m12026F0(i, this));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new cr7(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return new cr7(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        return this.f6601i.set(xb1.m12026F0(i, this), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new cr7(this, i);
    }
}
