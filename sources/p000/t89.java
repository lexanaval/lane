package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t89 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public Object[] f33559i = s89.f31799e.f31803d;

    /* JADX INFO: renamed from: j */
    public int f33560j;

    /* JADX INFO: renamed from: k */
    public int f33561k;

    /* JADX INFO: renamed from: a */
    public final void m10117a(Object[] objArr, int i, int i2) {
        this.f33559i = objArr;
        this.f33560j = i;
        this.f33561k = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f33561k < this.f33560j;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
