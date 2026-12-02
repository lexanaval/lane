package p000;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j0a extends kc9 implements ListIterator {

    /* JADX INFO: renamed from: j */
    public final int f15486j;

    /* JADX INFO: renamed from: k */
    public int f15487k;

    /* JADX INFO: renamed from: l */
    public final o0a f15488l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0a(o0a o0aVar, int i) {
        super((byte) 1);
        int size = o0aVar.size();
        if (i < 0 || i > size) {
            fr2.m3616o(bz4.m1411y(i, "index", size));
            throw null;
        }
        this.f15486j = size;
        this.f15487k = i;
        this.f15488l = o0aVar;
    }

    /* JADX INFO: renamed from: a */
    public final Object m5420a(int i) {
        return this.f15488l.get(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f15487k < this.f15486j;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f15487k > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            bf2.m1136e();
            return null;
        }
        int i = this.f15487k;
        this.f15487k = i + 1;
        return m5420a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f15487k;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            bf2.m1136e();
            return null;
        }
        int i = this.f15487k - 1;
        this.f15487k = i;
        return m5420a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f15487k - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
