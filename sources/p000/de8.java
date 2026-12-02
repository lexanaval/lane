package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class de8 implements Parcelable, sg8, List, RandomAccess, u64 {
    public static final Parcelable.Creator<de8> CREATOR = new ce8((byte) 0);

    /* JADX INFO: renamed from: i */
    public pg8 f6022i;

    public de8(AbstractC0336j1 abstractC0336j1) {
        nd8 nd8VarM9761h = sd8.m9761h();
        pg8 pg8Var = new pg8(nd8VarM9761h.mo2857g(), abstractC0336j1);
        if (!(nd8VarM9761h instanceof wb3)) {
            pg8Var.f35653b = new pg8(1L, abstractC0336j1);
        }
        this.f6022i = pg8Var;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: a */
    public final ug8 mo2374a() {
        return this.f6022i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        AbstractC0336j1 abstractC0336j1;
        nd8 nd8VarM9761h;
        boolean zM11967n;
        do {
            synchronized (C0863x8.f39940s) {
                pg8 pg8Var = this.f6022i;
                pg8Var.getClass();
                pg8 pg8Var2 = (pg8) sd8.m9759f(pg8Var);
                i = pg8Var2.f27265d;
                abstractC0336j1 = pg8Var2.f27264c;
            }
            abstractC0336j1.getClass();
            AbstractC0336j1 abstractC0336j1Mo5422f = abstractC0336j1.mo5422f(obj);
            if (abstractC0336j1Mo5422f.equals(abstractC0336j1)) {
                return false;
            }
            pg8 pg8Var3 = this.f6022i;
            pg8Var3.getClass();
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                zM11967n = C0863x8.m11967n((pg8) sd8.m9776w(pg8Var3, this, nd8VarM9761h), i, abstractC0336j1Mo5422f, true);
            }
            sd8.m9765l(nd8VarM9761h, this);
        } while (!zM11967n);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        AbstractC0336j1 abstractC0336j1;
        nd8 nd8VarM9761h;
        boolean zM11967n;
        do {
            synchronized (C0863x8.f39940s) {
                pg8 pg8Var = this.f6022i;
                pg8Var.getClass();
                pg8 pg8Var2 = (pg8) sd8.m9759f(pg8Var);
                i = pg8Var2.f27265d;
                abstractC0336j1 = pg8Var2.f27264c;
            }
            abstractC0336j1.getClass();
            AbstractC0336j1 abstractC0336j1Mo5423g = abstractC0336j1.mo5423g(collection);
            if (z14.m12812k(abstractC0336j1Mo5423g, abstractC0336j1)) {
                return false;
            }
            pg8 pg8Var3 = this.f6022i;
            pg8Var3.getClass();
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                zM11967n = C0863x8.m11967n((pg8) sd8.m9776w(pg8Var3, this, nd8VarM9761h), i, abstractC0336j1Mo5423g, true);
            }
            sd8.m9765l(nd8VarM9761h, this);
        } while (!zM11967n);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        nd8 nd8VarM9761h;
        pg8 pg8Var = this.f6022i;
        pg8Var.getClass();
        synchronized (sd8.f32154c) {
            nd8VarM9761h = sd8.m9761h();
            pg8 pg8Var2 = (pg8) sd8.m9776w(pg8Var, this, nd8VarM9761h);
            synchronized (C0863x8.f39940s) {
                pg8Var2.f27264c = kc8.f17611j;
                pg8Var2.f27265d++;
                pg8Var2.f27266e++;
            }
        }
        sd8.m9765l(nd8VarM9761h, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return C0863x8.m11937L(this).f27264c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return C0863x8.m11937L(this).f27264c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: f */
    public final void mo2375f(ug8 ug8Var) {
        ug8Var.f35653b = this.f6022i;
        this.f6022i = (pg8) ug8Var;
    }

    /* JADX INFO: renamed from: g */
    public final void m2376g(int i, int i2) {
        int i3;
        AbstractC0336j1 abstractC0336j1;
        nd8 nd8VarM9761h;
        boolean zM11967n;
        do {
            synchronized (C0863x8.f39940s) {
                pg8 pg8Var = this.f6022i;
                pg8Var.getClass();
                pg8 pg8Var2 = (pg8) sd8.m9759f(pg8Var);
                i3 = pg8Var2.f27265d;
                abstractC0336j1 = pg8Var2.f27264c;
            }
            abstractC0336j1.getClass();
            z16 z16VarMo5424h = abstractC0336j1.mo5424h();
            z16VarMo5424h.subList(i, i2).clear();
            AbstractC0336j1 abstractC0336j1M12836f = z16VarMo5424h.m12836f();
            if (z14.m12812k(abstractC0336j1M12836f, abstractC0336j1)) {
                return;
            }
            pg8 pg8Var3 = this.f6022i;
            pg8Var3.getClass();
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                zM11967n = C0863x8.m11967n((pg8) sd8.m9776w(pg8Var3, this, nd8VarM9761h), i3, abstractC0336j1M12836f, true);
            }
            sd8.m9765l(nd8VarM9761h, this);
        } while (!zM11967n);
    }

    @Override // java.util.List
    public final Object get(int i) {
        return C0863x8.m11937L(this).f27264c.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return C0863x8.m11937L(this).f27264c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return C0863x8.m11937L(this).f27264c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return C0863x8.m11937L(this).f27264c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new ag3(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        AbstractC0336j1 abstractC0336j1;
        nd8 nd8VarM9761h;
        boolean zM11967n;
        do {
            synchronized (C0863x8.f39940s) {
                pg8 pg8Var = this.f6022i;
                pg8Var.getClass();
                pg8 pg8Var2 = (pg8) sd8.m9759f(pg8Var);
                i = pg8Var2.f27265d;
                abstractC0336j1 = pg8Var2.f27264c;
            }
            abstractC0336j1.getClass();
            int iIndexOf = abstractC0336j1.indexOf(obj);
            AbstractC0336j1 abstractC0336j1Mo5426j = iIndexOf != -1 ? abstractC0336j1.mo5426j(iIndexOf) : abstractC0336j1;
            if (abstractC0336j1Mo5426j.equals(abstractC0336j1)) {
                return false;
            }
            pg8 pg8Var3 = this.f6022i;
            pg8Var3.getClass();
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                zM11967n = C0863x8.m11967n((pg8) sd8.m9776w(pg8Var3, this, nd8VarM9761h), i, abstractC0336j1Mo5426j, true);
            }
            sd8.m9765l(nd8VarM9761h, this);
        } while (!zM11967n);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        AbstractC0336j1 abstractC0336j1;
        nd8 nd8VarM9761h;
        boolean zM11967n;
        do {
            synchronized (C0863x8.f39940s) {
                pg8 pg8Var = this.f6022i;
                pg8Var.getClass();
                pg8 pg8Var2 = (pg8) sd8.m9759f(pg8Var);
                i = pg8Var2.f27265d;
                abstractC0336j1 = pg8Var2.f27264c;
            }
            abstractC0336j1.getClass();
            AbstractC0336j1 abstractC0336j1Mo5425i = abstractC0336j1.mo5425i(new C0301i1(collection, (byte) 0));
            if (z14.m12812k(abstractC0336j1Mo5425i, abstractC0336j1)) {
                return false;
            }
            pg8 pg8Var3 = this.f6022i;
            pg8Var3.getClass();
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                zM11967n = C0863x8.m11967n((pg8) sd8.m9776w(pg8Var3, this, nd8VarM9761h), i, abstractC0336j1Mo5425i, true);
            }
            sd8.m9765l(nd8VarM9761h, this);
        } while (!zM11967n);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return C0863x8.m11942Q(this, new C0301i1(collection, (byte) 2));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        AbstractC0336j1 abstractC0336j1;
        nd8 nd8VarM9761h;
        boolean zM11967n;
        Object obj2 = get(i);
        do {
            synchronized (C0863x8.f39940s) {
                pg8 pg8Var = this.f6022i;
                pg8Var.getClass();
                pg8 pg8Var2 = (pg8) sd8.m9759f(pg8Var);
                i2 = pg8Var2.f27265d;
                abstractC0336j1 = pg8Var2.f27264c;
            }
            abstractC0336j1.getClass();
            AbstractC0336j1 abstractC0336j1Mo5427k = abstractC0336j1.mo5427k(i, obj);
            if (abstractC0336j1Mo5427k.equals(abstractC0336j1)) {
                break;
            }
            pg8 pg8Var3 = this.f6022i;
            pg8Var3.getClass();
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                zM11967n = C0863x8.m11967n((pg8) sd8.m9776w(pg8Var3, this, nd8VarM9761h), i2, abstractC0336j1Mo5427k, false);
            }
            sd8.m9765l(nd8VarM9761h, this);
        } while (!zM11967n);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return C0863x8.m11937L(this).f27264c.mo34a();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            yu6.m12719a("fromIndex or toIndex are out of bounds");
        }
        return new pm8(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC0021ak.m327E(this);
    }

    public final String toString() {
        pg8 pg8Var = this.f6022i;
        pg8Var.getClass();
        return "SnapshotStateList(value=" + ((pg8) sd8.m9759f(pg8Var)).f27264c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC0336j1 abstractC0336j1 = C0863x8.m11937L(this).f27264c;
        int iMo34a = abstractC0336j1.mo34a();
        parcel.writeInt(iMo34a);
        for (int i2 = 0; i2 < iMo34a; i2++) {
            parcel.writeValue(abstractC0336j1.get(i2));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC0021ak.m328F(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new ag3(this, i);
    }

    public de8() {
        this(kc8.f17611j);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        AbstractC0336j1 abstractC0336j1;
        nd8 nd8VarM9761h;
        boolean zM11967n;
        do {
            synchronized (C0863x8.f39940s) {
                pg8 pg8Var = this.f6022i;
                pg8Var.getClass();
                pg8 pg8Var2 = (pg8) sd8.m9759f(pg8Var);
                i2 = pg8Var2.f27265d;
                abstractC0336j1 = pg8Var2.f27264c;
            }
            abstractC0336j1.getClass();
            AbstractC0336j1 abstractC0336j1Mo5421c = abstractC0336j1.mo5421c(i, obj);
            if (abstractC0336j1Mo5421c.equals(abstractC0336j1)) {
                return;
            }
            pg8 pg8Var3 = this.f6022i;
            pg8Var3.getClass();
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                zM11967n = C0863x8.m11967n((pg8) sd8.m9776w(pg8Var3, this, nd8VarM9761h), i2, abstractC0336j1Mo5421c, true);
            }
            sd8.m9765l(nd8VarM9761h, this);
        } while (!zM11967n);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return C0863x8.m11942Q(this, new zb4(i, (Object) collection, (byte) 8));
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        AbstractC0336j1 abstractC0336j1;
        nd8 nd8VarM9761h;
        boolean zM11967n;
        Object obj = get(i);
        do {
            synchronized (C0863x8.f39940s) {
                pg8 pg8Var = this.f6022i;
                pg8Var.getClass();
                pg8 pg8Var2 = (pg8) sd8.m9759f(pg8Var);
                i2 = pg8Var2.f27265d;
                abstractC0336j1 = pg8Var2.f27264c;
            }
            abstractC0336j1.getClass();
            AbstractC0336j1 abstractC0336j1Mo5426j = abstractC0336j1.mo5426j(i);
            if (abstractC0336j1Mo5426j.equals(abstractC0336j1)) {
                break;
            }
            pg8 pg8Var3 = this.f6022i;
            pg8Var3.getClass();
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                zM11967n = C0863x8.m11967n((pg8) sd8.m9776w(pg8Var3, this, nd8VarM9761h), i2, abstractC0336j1Mo5426j, true);
            }
            sd8.m9765l(nd8VarM9761h, this);
        } while (!zM11967n);
        return obj;
    }
}
