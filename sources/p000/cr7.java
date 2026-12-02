package p000;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cr7 implements ListIterator, s64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5005i = 2;

    /* JADX INFO: renamed from: j */
    public final Object f5006j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f5007k;

    public cr7(z05 z05Var, int i) {
        this.f5007k = z05Var;
        this.f5006j = ((List) z05Var.f42571j).listIterator(xb1.m12027G0(i, z05Var));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f5005i) {
            case 0:
                ListIterator listIterator = (ListIterator) this.f5006j;
                listIterator.add(obj);
                listIterator.previous();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.f5005i;
        Object obj = this.f5006j;
        switch (b) {
            case 0:
                return ((ListIterator) obj).hasPrevious();
            case 1:
                return ((ListIterator) obj).hasPrevious();
            default:
                return ((ak7) obj).f987i < ((pm8) this.f5007k).f27525l - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        byte b = this.f5005i;
        Object obj = this.f5006j;
        switch (b) {
            case 0:
                return ((ListIterator) obj).hasNext();
            case 1:
                return ((ListIterator) obj).hasNext();
            default:
                return ((ak7) obj).f987i >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.f5005i;
        Object obj = this.f5006j;
        switch (b) {
            case 0:
                return ((ListIterator) obj).previous();
            case 1:
                return ((ListIterator) obj).previous();
            default:
                ak7 ak7Var = (ak7) obj;
                int i = ak7Var.f987i + 1;
                pm8 pm8Var = (pm8) this.f5007k;
                C0863x8.m11950Z(i, pm8Var.f27525l);
                ak7Var.f987i = i;
                return pm8Var.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        int iPreviousIndex;
        int size;
        byte b = this.f5005i;
        Object obj = this.f5007k;
        Object obj2 = this.f5006j;
        switch (b) {
            case 0:
                iPreviousIndex = ((ListIterator) obj2).previousIndex();
                size = ((dr7) obj).size();
                break;
            case 1:
                iPreviousIndex = ((ListIterator) obj2).previousIndex();
                size = ((z05) obj).size();
                break;
            default:
                return ((ak7) obj2).f987i + 1;
        }
        return (size - 1) - iPreviousIndex;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.f5005i;
        Object obj = this.f5006j;
        switch (b) {
            case 0:
                return ((ListIterator) obj).next();
            case 1:
                return ((ListIterator) obj).next();
            default:
                ak7 ak7Var = (ak7) obj;
                int i = ak7Var.f987i;
                pm8 pm8Var = (pm8) this.f5007k;
                C0863x8.m11950Z(i, pm8Var.f27525l);
                ak7Var.f987i = i - 1;
                return pm8Var.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int iNextIndex;
        int size;
        byte b = this.f5005i;
        Object obj = this.f5007k;
        Object obj2 = this.f5006j;
        switch (b) {
            case 0:
                iNextIndex = ((ListIterator) obj2).nextIndex();
                size = ((dr7) obj).size();
                break;
            case 1:
                iNextIndex = ((ListIterator) obj2).nextIndex();
                size = ((z05) obj).size();
                break;
            default:
                return ((ak7) obj2).f987i;
        }
        return (size - 1) - iNextIndex;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f5005i) {
            case 0:
                ((ListIterator) this.f5006j).remove();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f5005i) {
            case 0:
                ((ListIterator) this.f5006j).set(obj);
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public cr7(dr7 dr7Var, int i) {
        this.f5007k = dr7Var;
        this.f5006j = dr7Var.f6601i.listIterator(xb1.m12027G0(i, dr7Var));
    }

    public cr7(ak7 ak7Var, pm8 pm8Var) {
        this.f5006j = ak7Var;
        this.f5007k = pm8Var;
    }
}
