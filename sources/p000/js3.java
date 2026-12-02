package p000;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class js3 extends kc9 implements ListIterator {

    /* JADX INFO: renamed from: j */
    public final int f16733j;

    /* JADX INFO: renamed from: k */
    public int f16734k;

    /* JADX INFO: renamed from: l */
    public final ms3 f16735l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js3(ms3 ms3Var, int i) {
        super((byte) 0);
        int size = ms3Var.size();
        du4.m2558r(i, size);
        this.f16733j = size;
        this.f16734k = i;
        this.f16735l = ms3Var;
    }

    /* JADX INFO: renamed from: a */
    public final Object m5840a(int i) {
        return this.f16735l.get(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f16734k < this.f16733j;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f16734k > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            bf2.m1136e();
            return null;
        }
        int i = this.f16734k;
        this.f16734k = i + 1;
        return m5840a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f16734k;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            bf2.m1136e();
            return null;
        }
        int i = this.f16734k - 1;
        this.f16734k = i;
        return m5840a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f16734k - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
