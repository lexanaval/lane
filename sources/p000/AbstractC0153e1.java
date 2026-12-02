package p000;

import java.util.ListIterator;

/* JADX INFO: renamed from: e1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0153e1 implements ListIterator, s64 {

    /* JADX INFO: renamed from: i */
    public int f6998i;

    /* JADX INFO: renamed from: j */
    public int f6999j;

    public AbstractC0153e1(int i, int i2) {
        this.f6998i = i;
        this.f6999j = i2;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f6998i < this.f6999j;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6998i > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6998i;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6998i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
