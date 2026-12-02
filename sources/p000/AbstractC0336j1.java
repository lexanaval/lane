package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: j1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0336j1 extends AbstractC0117d1 {
    /* JADX INFO: renamed from: c */
    public abstract AbstractC0336j1 mo5421c(int i, Object obj);

    @Override // p000.AbstractC0854x, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p000.AbstractC0854x, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public abstract AbstractC0336j1 mo5422f(Object obj);

    /* JADX INFO: renamed from: g */
    public AbstractC0336j1 mo5423g(Collection collection) {
        z16 z16VarMo5424h = mo5424h();
        z16VarMo5424h.addAll(collection);
        return z16VarMo5424h.m12836f();
    }

    /* JADX INFO: renamed from: h */
    public abstract z16 mo5424h();

    /* JADX INFO: renamed from: i */
    public abstract AbstractC0336j1 mo5425i(C0301i1 c0301i1);

    @Override // p000.AbstractC0117d1, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: j */
    public abstract AbstractC0336j1 mo5426j(int i);

    /* JADX INFO: renamed from: k */
    public abstract AbstractC0336j1 mo5427k(int i, Object obj);

    @Override // p000.AbstractC0117d1, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // p000.AbstractC0117d1, java.util.List
    public final List subList(int i, int i2) {
        return new ls3(this, i, i2);
    }
}
