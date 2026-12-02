package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ke2 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17717i = 2;

    /* JADX INFO: renamed from: j */
    public final Iterator f17718j;

    /* JADX INFO: renamed from: k */
    public int f17719k;

    public ke2(eq8 eq8Var) {
        this.f17719k = eq8Var.f8212b;
        this.f17718j = eq8Var.f8211a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.f17717i;
        Iterator it = this.f17718j;
        switch (b) {
            case 0:
                break;
            case 1:
                return it.hasNext();
            default:
                return this.f17719k > 0 && it.hasNext();
        }
        while (this.f17719k > 0 && it.hasNext()) {
            it.next();
            this.f17719k--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.f17717i;
        Iterator it = this.f17718j;
        switch (b) {
            case 0:
                break;
            case 1:
                int i = this.f17719k;
                this.f17719k = i + 1;
                if (i >= 0) {
                    return new ix3(i, it.next());
                }
                zl5.m13018R();
                throw null;
            default:
                int i2 = this.f17719k;
                if (i2 != 0) {
                    this.f17719k = i2 - 1;
                    return it.next();
                }
                bf2.m1136e();
                return null;
        }
        while (this.f17719k > 0 && it.hasNext()) {
            it.next();
            this.f17719k--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f17717i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ke2(Iterator it) {
        it.getClass();
        this.f17718j = it;
    }

    public ke2(le2 le2Var) {
        this.f17718j = le2Var.f19635a.iterator();
        this.f17719k = le2Var.f19636b;
    }
}
