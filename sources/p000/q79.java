package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q79 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public final Iterator f28484i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ r79 f28485j;

    public q79(r79 r79Var) {
        this.f28485j = r79Var;
        this.f28484i = r79Var.f30105a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f28484i.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f28485j.f30106b.mo37c(this.f28484i.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
