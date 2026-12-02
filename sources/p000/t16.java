package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t16 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f33226i = 1;

    /* JADX INFO: renamed from: j */
    public final Iterator f33227j;

    public t16(q16 q16Var) {
        t89[] t89VarArr = new t89[8];
        for (int i = 0; i < 8; i++) {
            t89VarArr[i] = new v89(this);
        }
        this.f33227j = new r16(q16Var, t89VarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f33226i) {
            case 0:
                return ((r16) this.f33227j).f26636k;
            default:
                return this.f33227j.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f33226i) {
            case 0:
                return (Map.Entry) ((r16) this.f33227j).next();
            default:
                return (ii9) this.f33227j.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f33226i) {
            case 0:
                ((r16) this.f33227j).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public t16(gi9 gi9Var) {
        this.f33227j = gi9Var.f11197r.iterator();
    }
}
