package p000;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x0a extends kc9 implements ListIterator {

    /* JADX INFO: renamed from: j */
    public final int f39533j;

    /* JADX INFO: renamed from: k */
    public int f39534k;

    /* JADX INFO: renamed from: l */
    public final g1a f39535l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0a(g1a g1aVar, int i) {
        super((byte) 2);
        int size = g1aVar.size();
        if (i < 0 || i > size) {
            fr2.m3616o(jt4.m5852H(i, "index", size));
            throw null;
        }
        this.f39533j = size;
        this.f39534k = i;
        this.f39535l = g1aVar;
    }

    /* JADX INFO: renamed from: a */
    public final Object m11758a(int i) {
        return this.f39535l.get(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f39534k < this.f39533j;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f39534k > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            bf2.m1136e();
            return null;
        }
        int i = this.f39534k;
        this.f39534k = i + 1;
        return m11758a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f39534k;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            bf2.m1136e();
            return null;
        }
        int i = this.f39534k - 1;
        this.f39534k = i;
        return m11758a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f39534k - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
