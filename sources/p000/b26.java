package p000;

import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b26 extends AbstractC0153e1 {

    /* JADX INFO: renamed from: k */
    public final z16 f1980k;

    /* JADX INFO: renamed from: l */
    public int f1981l;

    /* JADX INFO: renamed from: m */
    public r89 f1982m;

    /* JADX INFO: renamed from: n */
    public int f1983n;

    public b26(z16 z16Var, int i) {
        super(i, z16Var.f42716p);
        this.f1980k = z16Var;
        this.f1981l = z16Var.m12837h();
        this.f1983n = -1;
        m836c();
    }

    /* JADX INFO: renamed from: a */
    public final void m835a() {
        if (this.f1981l != this.f1980k.m12837h()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // p000.AbstractC0153e1, java.util.ListIterator
    public final void add(Object obj) {
        m835a();
        int i = this.f6998i;
        z16 z16Var = this.f1980k;
        z16Var.add(i, obj);
        this.f6998i++;
        this.f6999j = z16Var.mo526a();
        this.f1981l = z16Var.m12837h();
        this.f1983n = -1;
        m836c();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: c */
    public final void m836c() {
        z16 z16Var = this.f1980k;
        Object[] objArr = z16Var.f42714n;
        if (objArr == null) {
            this.f1982m = null;
            return;
        }
        int i = (z16Var.f42716p - 1) & (-32);
        int i2 = this.f6998i;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (z16Var.f42712l / 5) + 1;
        r89 r89Var = this.f1982m;
        if (r89Var == null) {
            this.f1982m = new r89(objArr, i2, i, i3);
            return;
        }
        r89Var.f6998i = i2;
        r89Var.f6999j = i;
        r89Var.f30155k = i3;
        Object[] objArr2 = r89Var.f30156l;
        if (objArr2.length < i3) {
            objArr2 = new Object[i3];
            r89Var.f30156l = objArr2;
        }
        objArr2[0] = objArr;
        ?? r0 = i2 == i ? 1 : 0;
        r89Var.f30157m = r0;
        r89Var.m9210c(i2 - r0, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        m835a();
        if (!hasNext()) {
            bf2.m1136e();
            return null;
        }
        int i = this.f6998i;
        this.f1983n = i;
        r89 r89Var = this.f1982m;
        z16 z16Var = this.f1980k;
        if (r89Var == null) {
            Object[] objArr = z16Var.f42715o;
            this.f6998i = i + 1;
            return objArr[i];
        }
        if (r89Var.hasNext()) {
            this.f6998i++;
            return r89Var.next();
        }
        Object[] objArr2 = z16Var.f42715o;
        int i2 = this.f6998i;
        this.f6998i = i2 + 1;
        return objArr2[i2 - r89Var.f6999j];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        m835a();
        if (!hasPrevious()) {
            bf2.m1136e();
            return null;
        }
        int i = this.f6998i;
        this.f1983n = i - 1;
        r89 r89Var = this.f1982m;
        z16 z16Var = this.f1980k;
        if (r89Var == null) {
            Object[] objArr = z16Var.f42715o;
            int i2 = i - 1;
            this.f6998i = i2;
            return objArr[i2];
        }
        int i3 = r89Var.f6999j;
        if (i <= i3) {
            this.f6998i = i - 1;
            return r89Var.previous();
        }
        Object[] objArr2 = z16Var.f42715o;
        int i4 = i - 1;
        this.f6998i = i4;
        return objArr2[i4 - i3];
    }

    @Override // p000.AbstractC0153e1, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        m835a();
        int i = this.f1983n;
        if (i == -1) {
            throw new IllegalStateException();
        }
        z16 z16Var = this.f1980k;
        z16Var.mo527c(i);
        int i2 = this.f1983n;
        if (i2 < this.f6998i) {
            this.f6998i = i2;
        }
        this.f6999j = z16Var.mo526a();
        this.f1981l = z16Var.m12837h();
        this.f1983n = -1;
        m836c();
    }

    @Override // p000.AbstractC0153e1, java.util.ListIterator
    public final void set(Object obj) {
        m835a();
        int i = this.f1983n;
        if (i == -1) {
            throw new IllegalStateException();
        }
        z16 z16Var = this.f1980k;
        z16Var.set(i, obj);
        this.f1981l = z16Var.m12837h();
        m836c();
    }
}
