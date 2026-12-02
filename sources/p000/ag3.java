package p000;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ag3 implements ListIterator, s64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f728i;

    /* JADX INFO: renamed from: j */
    public int f729j;

    /* JADX INFO: renamed from: k */
    public int f730k;

    /* JADX INFO: renamed from: l */
    public int f731l;

    /* JADX INFO: renamed from: m */
    public final Object f732m;

    public ag3(de8 de8Var, int i) {
        this.f728i = (byte) 3;
        this.f732m = de8Var;
        this.f729j = i - 1;
        this.f730k = -1;
        this.f731l = C0863x8.m11938M(de8Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m290a() {
        if (((AbstractList) ((ap4) this.f732m).f1441m).modCount != this.f731l) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        byte b = this.f728i;
        Object obj2 = this.f732m;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                m290a();
                ap4 ap4Var = (ap4) obj2;
                int i = this.f729j;
                this.f729j = i + 1;
                ap4Var.add(i, obj);
                this.f730k = -1;
                this.f731l = ((AbstractList) ap4Var).modCount;
                return;
            case 2:
                m291c();
                bp4 bp4Var = (bp4) obj2;
                int i2 = this.f729j;
                this.f729j = i2 + 1;
                bp4Var.add(i2, obj);
                this.f730k = -1;
                this.f731l = ((AbstractList) bp4Var).modCount;
                return;
            default:
                m292d();
                de8 de8Var = (de8) obj2;
                de8Var.add(this.f729j + 1, obj);
                this.f730k = -1;
                this.f729j++;
                this.f731l = C0863x8.m11938M(de8Var);
                return;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m291c() {
        if (((AbstractList) ((bp4) this.f732m)).modCount != this.f731l) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m292d() {
        if (C0863x8.m11938M((de8) this.f732m) != this.f731l) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.f728i;
        Object obj = this.f732m;
        switch (b) {
            case 0:
                return this.f729j < this.f731l;
            case 1:
                return this.f729j < ((ap4) obj).f1439k;
            case 2:
                return this.f729j < ((bp4) obj).f3092j;
            default:
                return this.f729j < ((de8) obj).size() - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f728i) {
            case 0:
                return this.f729j > this.f730k;
            case 1:
                return this.f729j > 0;
            case 2:
                return this.f729j > 0;
            default:
                return this.f729j >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.f728i;
        Object obj = this.f732m;
        switch (b) {
            case 0:
                pe5 pe5Var = ((cg3) obj).f4231i;
                int i = this.f729j;
                this.f729j = i + 1;
                Object objM8399g = pe5Var.m8399g(i);
                objM8399g.getClass();
                return (nb5) objM8399g;
            case 1:
                m290a();
                int i2 = this.f729j;
                ap4 ap4Var = (ap4) obj;
                if (i2 >= ap4Var.f1439k) {
                    bf2.m1136e();
                    return null;
                }
                this.f729j = i2 + 1;
                this.f730k = i2;
                return ap4Var.f1437i[ap4Var.f1438j + i2];
            case 2:
                m291c();
                int i3 = this.f729j;
                bp4 bp4Var = (bp4) obj;
                if (i3 >= bp4Var.f3092j) {
                    bf2.m1136e();
                    return null;
                }
                this.f729j = i3 + 1;
                this.f730k = i3;
                return bp4Var.f3091i[i3];
            default:
                m292d();
                int i4 = this.f729j + 1;
                this.f730k = i4;
                de8 de8Var = (de8) obj;
                C0863x8.m11950Z(i4, de8Var.size());
                Object obj2 = de8Var.get(i4);
                this.f729j = i4;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f728i) {
            case 0:
                return this.f729j - this.f730k;
            case 1:
                return this.f729j;
            case 2:
                return this.f729j;
            default:
                return this.f729j + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.f728i;
        Object obj = this.f732m;
        switch (b) {
            case 0:
                pe5 pe5Var = ((cg3) obj).f4231i;
                int i = this.f729j - 1;
                this.f729j = i;
                Object objM8399g = pe5Var.m8399g(i);
                objM8399g.getClass();
                return (nb5) objM8399g;
            case 1:
                m290a();
                int i2 = this.f729j;
                if (i2 <= 0) {
                    bf2.m1136e();
                    return null;
                }
                int i3 = i2 - 1;
                this.f729j = i3;
                this.f730k = i3;
                ap4 ap4Var = (ap4) obj;
                return ap4Var.f1437i[ap4Var.f1438j + i3];
            case 2:
                m291c();
                int i4 = this.f729j;
                if (i4 <= 0) {
                    bf2.m1136e();
                    return null;
                }
                int i5 = i4 - 1;
                this.f729j = i5;
                this.f730k = i5;
                return ((bp4) obj).f3091i[i5];
            default:
                m292d();
                de8 de8Var = (de8) obj;
                C0863x8.m11950Z(this.f729j, de8Var.size());
                int i6 = this.f729j;
                this.f730k = i6;
                Object obj2 = de8Var.get(i6);
                this.f729j--;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.f728i) {
            case 0:
                return (this.f729j - this.f730k) - 1;
            case 1:
                i = this.f729j;
                break;
            case 2:
                i = this.f729j;
                break;
            default:
                return this.f729j;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        byte b = this.f728i;
        Object obj = this.f732m;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                ap4 ap4Var = (ap4) obj;
                m290a();
                int i = this.f730k;
                if (i == -1) {
                    fr2.m3619r("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                ap4Var.mo527c(i);
                this.f729j = this.f730k;
                this.f730k = -1;
                this.f731l = ((AbstractList) ap4Var).modCount;
                return;
            case 2:
                bp4 bp4Var = (bp4) obj;
                m291c();
                int i2 = this.f730k;
                if (i2 == -1) {
                    fr2.m3619r("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                bp4Var.mo527c(i2);
                this.f729j = this.f730k;
                this.f730k = -1;
                this.f731l = ((AbstractList) bp4Var).modCount;
                return;
            default:
                m292d();
                de8 de8Var = (de8) obj;
                de8Var.remove(this.f730k);
                this.f729j--;
                this.f730k = -1;
                this.f731l = C0863x8.m11938M(de8Var);
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        byte b = this.f728i;
        Object obj2 = this.f732m;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                m290a();
                int i = this.f730k;
                if (i != -1) {
                    ((ap4) obj2).set(i, obj);
                    return;
                } else {
                    fr2.m3619r("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            case 2:
                m291c();
                int i2 = this.f730k;
                if (i2 != -1) {
                    ((bp4) obj2).set(i2, obj);
                    return;
                } else {
                    fr2.m3619r("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            default:
                de8 de8Var = (de8) obj2;
                m292d();
                int i3 = this.f730k;
                if (i3 < 0) {
                    fr2.m3619r("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                    return;
                } else {
                    de8Var.set(i3, obj);
                    this.f731l = C0863x8.m11938M(de8Var);
                    return;
                }
        }
    }

    public ag3(bp4 bp4Var, int i) {
        this.f728i = (byte) 2;
        this.f732m = bp4Var;
        this.f729j = i;
        this.f730k = -1;
        this.f731l = ((AbstractList) bp4Var).modCount;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ag3(cg3 cg3Var, int i, int i2) {
        this(cg3Var, (i2 & 1) != 0 ? 0 : i, 0, cg3Var.f4231i.f27194b);
        this.f728i = (byte) 0;
    }

    public ag3(cg3 cg3Var, int i, int i2, int i3) {
        this.f728i = (byte) 0;
        this.f732m = cg3Var;
        this.f729j = i;
        this.f730k = i2;
        this.f731l = i3;
    }

    public ag3(ap4 ap4Var, int i) {
        this.f728i = (byte) 1;
        this.f732m = ap4Var;
        this.f729j = i;
        this.f730k = -1;
        this.f731l = ((AbstractList) ap4Var).modCount;
    }
}
