package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n54 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public final l54 f23280i;

    /* JADX INFO: renamed from: j */
    public final oe7 f23281j;

    /* JADX INFO: renamed from: k */
    public final a74 f23282k;

    public n54(l54 l54Var, oe7 oe7Var, a74 a74Var) {
        this.f23280i = l54Var;
        this.f23281j = oe7Var;
        this.f23282k = a74Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f23281j.m11747x() != 10;
    }

    @Override // java.util.Iterator
    public final Object next() {
        a74 a74Var = this.f23282k;
        return new ui8(this.f23280i, nq9.OBJ, this.f23281j, a74Var.mo24e(), null).mo9454h(a74Var);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
