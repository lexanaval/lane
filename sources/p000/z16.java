package p000;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z16 extends AbstractC0227g1 implements Collection, t64 {

    /* JADX INFO: renamed from: i */
    public AbstractC0336j1 f42709i;

    /* JADX INFO: renamed from: j */
    public Object[] f42710j;

    /* JADX INFO: renamed from: k */
    public Object[] f42711k;

    /* JADX INFO: renamed from: l */
    public int f42712l;

    /* JADX INFO: renamed from: m */
    public C0431ll f42713m = new C0431ll((byte) 22);

    /* JADX INFO: renamed from: n */
    public Object[] f42714n;

    /* JADX INFO: renamed from: o */
    public Object[] f42715o;

    /* JADX INFO: renamed from: p */
    public int f42716p;

    public z16(AbstractC0336j1 abstractC0336j1, Object[] objArr, Object[] objArr2, int i) {
        this.f42709i = abstractC0336j1;
        this.f42710j = objArr;
        this.f42711k = objArr2;
        this.f42712l = i;
        this.f42714n = objArr;
        this.f42715o = objArr2;
        this.f42716p = abstractC0336j1.mo34a();
    }

    /* JADX INFO: renamed from: g */
    public static void m12827g(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    /* JADX INFO: renamed from: A */
    public final int m12828A(y73 y73Var, int i, b14 b14Var) {
        int iM12855z = m12855z(y73Var, this.f42715o, i, b14Var);
        Object obj = b14Var.f1949a;
        if (iM12855z == i) {
            return i;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iM12855z, i, (Object) null);
        this.f42715o = objArr;
        this.f42716p -= i - iM12855z;
        return iM12855z;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m12829B(y73 y73Var) {
        int i;
        y73 y73Var2 = y73Var;
        int iM12835H = m12835H();
        Object[] objArrM12847r = null;
        b14 b14Var = new b14(null);
        boolean z = false;
        if (this.f42714n != null) {
            AbstractC0153e1 abstractC0153e1M12842m = m12842m(0);
            int iM12855z = 32;
            while (true) {
                if (iM12855z != 32) {
                    int i2 = (abstractC0153e1M12842m.f6998i - 1) << 5;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int iM12854y = iM12855z;
                    while (abstractC0153e1M12842m.hasNext()) {
                        iM12854y = m12854y(y73Var2, (Object[]) abstractC0153e1M12842m.next(), 32, iM12854y, b14Var, arrayList2, arrayList);
                        y73Var2 = y73Var;
                    }
                    int iM12854y2 = m12854y(y73Var, this.f42715o, iM12835H, iM12854y, b14Var, arrayList2, arrayList);
                    Object obj = b14Var.f1949a;
                    obj.getClass();
                    Object[] objArr = (Object[]) obj;
                    Arrays.fill(objArr, iM12854y2, 32, (Object) null);
                    boolean zIsEmpty = arrayList.isEmpty();
                    Object[] objArrM12850u = this.f42714n;
                    if (zIsEmpty) {
                        objArrM12850u.getClass();
                    } else {
                        objArrM12850u = m12850u(objArrM12850u, i2, this.f42712l, arrayList.iterator());
                    }
                    int size = i2 + (arrayList.size() << 5);
                    if ((size & 31) != 0) {
                        yu6.m12719a("invalid size");
                    }
                    if (size == 0) {
                        this.f42712l = 0;
                    } else {
                        int i3 = size - 1;
                        while (true) {
                            i = this.f42712l;
                            if ((i3 >> i) != 0) {
                                break;
                            }
                            this.f42712l = i - 5;
                            Object[] objArr2 = objArrM12850u[0];
                            objArr2.getClass();
                            objArrM12850u = objArr2;
                        }
                        objArrM12847r = m12847r(objArrM12850u, i3, i);
                    }
                    this.f42714n = objArrM12847r;
                    this.f42715o = objArr;
                    this.f42716p = size + iM12854y2;
                } else {
                    if (!abstractC0153e1M12842m.hasNext()) {
                        int iM12828A = m12828A(y73Var2, iM12835H, b14Var);
                        if (iM12828A == 0) {
                            m12849t(this.f42714n, this.f42716p, this.f42712l);
                        }
                        if (iM12828A == iM12835H) {
                            break;
                        }
                        break;
                    }
                    iM12855z = m12855z(y73Var2, (Object[]) abstractC0153e1M12842m.next(), 32, b14Var);
                }
                z = true;
                break;
            }
        } else if (m12828A(y73Var2, iM12835H, b14Var) != iM12835H) {
            z = true;
            break;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    /* JADX INFO: renamed from: C */
    public final Object[] m12830C(Object[] objArr, int i, int i2, b14 b14Var) {
        int iM7060u = m15.m7060u(i2, i);
        if (i == 0) {
            Object obj = objArr[iM7060u];
            Object[] objArrM12843n = m12843n(objArr);
            r00.m9109r(iM7060u, iM7060u + 1, 32, objArr, objArrM12843n);
            objArrM12843n[31] = b14Var.f1949a;
            b14Var.f1949a = obj;
            return objArrM12843n;
        }
        int iM7060u2 = objArr[31] == null ? m15.m7060u(m12832E() - 1, i) : 31;
        Object[] objArrM12843n2 = m12843n(objArr);
        int i3 = i - 5;
        int i4 = iM7060u + 1;
        if (i4 <= iM7060u2) {
            while (true) {
                Object obj2 = objArrM12843n2[iM7060u2];
                obj2.getClass();
                objArrM12843n2[iM7060u2] = m12830C((Object[]) obj2, i3, 0, b14Var);
                if (iM7060u2 == i4) {
                    break;
                }
                iM7060u2--;
            }
        }
        Object obj3 = objArrM12843n2[iM7060u];
        obj3.getClass();
        objArrM12843n2[iM7060u] = m12830C((Object[]) obj3, i3, i2, b14Var);
        return objArrM12843n2;
    }

    /* JADX INFO: renamed from: D */
    public final Object m12831D(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.f42716p - i;
        Object[] objArr2 = this.f42715o;
        if (i4 == 1) {
            Object obj = objArr2[0];
            m12849t(objArr, i, i2);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] objArrM12843n = m12843n(objArr2);
        r00.m9109r(i3, i3 + 1, i4, objArr2, objArrM12843n);
        objArrM12843n[i4 - 1] = null;
        this.f42714n = objArr;
        this.f42715o = objArrM12843n;
        this.f42716p = (i + i4) - 1;
        this.f42712l = i2;
        return obj2;
    }

    /* JADX INFO: renamed from: E */
    public final int m12832E() {
        int i = this.f42716p;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    /* JADX INFO: renamed from: F */
    public final Object[] m12833F(Object[] objArr, int i, int i2, Object obj, b14 b14Var) {
        int iM7060u = m15.m7060u(i2, i);
        Object[] objArrM12843n = m12843n(objArr);
        if (i != 0) {
            Object obj2 = objArrM12843n[iM7060u];
            obj2.getClass();
            objArrM12843n[iM7060u] = m12833F((Object[]) obj2, i - 5, i2, obj, b14Var);
            return objArrM12843n;
        }
        if (objArrM12843n != objArr) {
            ((AbstractList) this).modCount++;
        }
        b14Var.f1949a = objArrM12843n[iM7060u];
        objArrM12843n[iM7060u] = obj;
        return objArrM12843n;
    }

    /* JADX INFO: renamed from: G */
    public final void m12834G(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrM12845p;
        if (i3 < 1) {
            yu6.m12719a("requires at least one nullBuffer");
        }
        Object[] objArrM12843n = m12843n(objArr);
        objArr2[0] = objArrM12843n;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            r00.m9109r(size + 1, i4, i2, objArrM12843n, objArr3);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArrM12845p = objArrM12843n;
            } else {
                objArrM12845p = m12845p();
                i3--;
                objArr2[i3] = objArrM12845p;
            }
            int i7 = i2 - i6;
            r00.m9109r(0, i7, i2, objArrM12843n, objArr3);
            r00.m9109r(size + 1, i4, i7, objArrM12843n, objArrM12845p);
            objArr3 = objArrM12845p;
        }
        Iterator it = collection.iterator();
        m12827g(objArrM12843n, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArrM12845p2 = m12845p();
            m12827g(objArrM12845p2, 0, it);
            objArr2[i8] = objArrM12845p2;
        }
        m12827g(objArr3, 0, it);
    }

    /* JADX INFO: renamed from: H */
    public final int m12835H() {
        int i = this.f42716p;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // p000.AbstractC0227g1
    /* JADX INFO: renamed from: a */
    public final int mo526a() {
        return this.f42716p;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        gp4.m4240i(i, mo526a());
        if (i == mo526a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iM12832E = m12832E();
        if (i >= iM12832E) {
            m12840k(i - iM12832E, obj, this.f42714n);
            return;
        }
        b14 b14Var = new b14(null);
        Object[] objArr = this.f42714n;
        objArr.getClass();
        m12840k(0, b14Var.f1949a, m12839j(objArr, this.f42712l, i, obj, b14Var));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] objArrM12845p;
        gp4.m4240i(i, this.f42716p);
        if (i == this.f42716p) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.f42716p - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.f42715o;
            Object[] objArrM12843n = m12843n(objArr);
            r00.m9109r(size2 + 1, i3, m12835H(), objArr, objArrM12843n);
            m12827g(objArrM12843n, i3, collection.iterator());
            this.f42715o = objArrM12843n;
            this.f42716p = collection.size() + this.f42716p;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iM12835H = m12835H();
        int size3 = collection.size() + this.f42716p;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= m12832E()) {
            objArrM12845p = m12845p();
            collection2 = collection;
            m12834G(collection2, i, this.f42715o, iM12835H, objArr2, size, objArrM12845p);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.f42715o;
            if (size3 > iM12835H) {
                int i4 = size3 - iM12835H;
                Object[] objArrM12844o = m12844o(i4, objArr3);
                m12838i(collection2, i, i4, objArr2, size, objArrM12844o);
                objArr2 = objArr2;
                objArrM12845p = objArrM12844o;
            } else {
                objArrM12845p = m12845p();
                int i5 = iM12835H - size3;
                r00.m9109r(0, i5, iM12835H, objArr3, objArrM12845p);
                int i6 = 32 - i5;
                Object[] objArrM12844o2 = m12844o(i6, this.f42715o);
                int i7 = size - 1;
                objArr2[i7] = objArrM12844o2;
                m12838i(collection2, i, i6, objArr2, i7, objArrM12844o2);
                collection2 = collection2;
            }
        }
        this.f42714n = m12851v(this.f42714n, i2, objArr2);
        this.f42715o = objArrM12845p;
        this.f42716p = collection2.size() + this.f42716p;
        return true;
    }

    @Override // p000.AbstractC0227g1
    /* JADX INFO: renamed from: c */
    public final Object mo527c(int i) {
        gp4.m4239h(i, mo526a());
        ((AbstractList) this).modCount++;
        int iM12832E = m12832E();
        if (i >= iM12832E) {
            return m12831D(this.f42714n, iM12832E, this.f42712l, i - iM12832E);
        }
        b14 b14Var = new b14(this.f42715o[0]);
        Object[] objArr = this.f42714n;
        objArr.getClass();
        m12831D(m12830C(objArr, this.f42712l, i, b14Var), iM12832E, this.f42712l, 0);
        return b14Var.f1949a;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC0336j1 m12836f() {
        AbstractC0336j1 y16Var;
        Object[] objArr = this.f42714n;
        if (objArr == this.f42710j && this.f42715o == this.f42711k) {
            y16Var = this.f42709i;
        } else {
            this.f42713m = new C0431ll((byte) 22);
            this.f42710j = objArr;
            Object[] objArr2 = this.f42715o;
            this.f42711k = objArr2;
            if (objArr == null) {
                y16Var = objArr2.length == 0 ? kc8.f17611j : new kc8(Arrays.copyOf(this.f42715o, mo526a()));
            } else {
                objArr.getClass();
                y16Var = new y16(objArr, this.f42715o, mo526a(), this.f42712l);
            }
        }
        this.f42709i = y16Var;
        return y16Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        gp4.m4239h(i, mo526a());
        if (m12832E() <= i) {
            objArr = this.f42715o;
        } else {
            Object[] objArr2 = this.f42714n;
            objArr2.getClass();
            for (int i2 = this.f42712l; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[m15.m7060u(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    /* JADX INFO: renamed from: h */
    public final int m12837h() {
        return ((AbstractList) this).modCount;
    }

    /* JADX INFO: renamed from: i */
    public final void m12838i(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.f42714n == null) {
            fr2.m3619r("root is null");
            return;
        }
        int i4 = i >> 5;
        AbstractC0153e1 abstractC0153e1M12842m = m12842m(m12832E() >> 5);
        int i5 = i3;
        Object[] objArrM12844o = objArr2;
        while (abstractC0153e1M12842m.f6998i - 1 != i4) {
            Object[] objArr3 = (Object[]) abstractC0153e1M12842m.previous();
            r00.m9109r(0, 32 - i2, 32, objArr3, objArrM12844o);
            objArrM12844o = m12844o(i2, objArr3);
            i5--;
            objArr[i5] = objArrM12844o;
        }
        Object[] objArr4 = (Object[]) abstractC0153e1M12842m.previous();
        int iM12832E = i3 - (((m12832E() >> 5) - 1) - i4);
        if (iM12832E < i3) {
            objArr2 = objArr[iM12832E];
            objArr2.getClass();
        }
        m12834G(collection, i, objArr4, 32, objArr, iM12832E, objArr2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: j */
    public final Object[] m12839j(Object[] objArr, int i, int i2, Object obj, b14 b14Var) {
        Object obj2;
        int iM7060u = m15.m7060u(i2, i);
        if (i == 0) {
            b14Var.f1949a = objArr[31];
            Object[] objArrM12843n = m12843n(objArr);
            r00.m9109r(iM7060u + 1, iM7060u, 31, objArr, objArrM12843n);
            objArrM12843n[iM7060u] = obj;
            return objArrM12843n;
        }
        Object[] objArrM12843n2 = m12843n(objArr);
        int i3 = i - 5;
        Object obj3 = objArrM12843n2[iM7060u];
        obj3.getClass();
        objArrM12843n2[iM7060u] = m12839j((Object[]) obj3, i3, i2, obj, b14Var);
        while (true) {
            iM7060u++;
            if (iM7060u >= 32 || (obj2 = objArrM12843n2[iM7060u]) == null) {
                break;
            }
            objArrM12843n2[iM7060u] = m12839j((Object[]) obj2, i3, 0, b14Var.f1949a, b14Var);
        }
        return objArrM12843n2;
    }

    /* JADX INFO: renamed from: k */
    public final void m12840k(int i, Object obj, Object[] objArr) {
        int iM12835H = m12835H();
        Object[] objArrM12843n = m12843n(this.f42715o);
        Object[] objArr2 = this.f42715o;
        if (iM12835H >= 32) {
            Object obj2 = objArr2[31];
            r00.m9109r(i + 1, i, 31, objArr2, objArrM12843n);
            objArrM12843n[i] = obj;
            m12852w(objArr, objArrM12843n, m12846q(obj2));
            return;
        }
        r00.m9109r(i + 1, i, iM12835H, objArr2, objArrM12843n);
        objArrM12843n[i] = obj;
        this.f42714n = objArr;
        this.f42715o = objArrM12843n;
        this.f42716p++;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m12841l(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f42713m;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        gp4.m4240i(i, this.f42716p);
        return new b26(this, i);
    }

    /* JADX INFO: renamed from: m */
    public final AbstractC0153e1 m12842m(int i) {
        Object[] objArr = this.f42714n;
        if (objArr == null) {
            fr2.m3619r("Invalid root");
            return null;
        }
        int iM12832E = m12832E() >> 5;
        gp4.m4240i(i, iM12832E);
        int i2 = this.f42712l;
        return i2 == 0 ? new u01(i, objArr) : new r89(objArr, i, iM12832E, i2 / 5);
    }

    /* JADX INFO: renamed from: n */
    public final Object[] m12843n(Object[] objArr) {
        if (objArr == null) {
            return m12845p();
        }
        if (m12841l(objArr)) {
            return objArr;
        }
        Object[] objArrM12845p = m12845p();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        r00.m9118w(0, length, 6, objArr, objArrM12845p);
        return objArrM12845p;
    }

    /* JADX INFO: renamed from: o */
    public final Object[] m12844o(int i, Object[] objArr) {
        if (m12841l(objArr)) {
            r00.m9109r(i, 0, 32 - i, objArr, objArr);
            return objArr;
        }
        Object[] objArrM12845p = m12845p();
        r00.m9109r(i, 0, 32 - i, objArr, objArrM12845p);
        return objArrM12845p;
    }

    /* JADX INFO: renamed from: p */
    public final Object[] m12845p() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f42713m;
        return objArr;
    }

    /* JADX INFO: renamed from: q */
    public final Object[] m12846q(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f42713m;
        return objArr;
    }

    /* JADX INFO: renamed from: r */
    public final Object[] m12847r(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            yu6.m12719a("shift should be positive");
        }
        if (i2 == 0) {
            return objArr;
        }
        int iM7060u = m15.m7060u(i, i2);
        Object obj = objArr[iM7060u];
        obj.getClass();
        Object objM12847r = m12847r((Object[]) obj, i, i2 - 5);
        if (iM7060u < 31) {
            int i3 = iM7060u + 1;
            if (objArr[i3] != null) {
                if (m12841l(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] objArrM12845p = m12845p();
                r00.m9109r(0, 0, i3, objArr, objArrM12845p);
                objArr = objArrM12845p;
            }
        }
        if (objM12847r == objArr[iM7060u]) {
            return objArr;
        }
        Object[] objArrM12843n = m12843n(objArr);
        objArrM12843n[iM7060u] = objM12847r;
        return objArrM12843n;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return m12829B(new C0301i1(collection, (byte) 1));
    }

    /* JADX INFO: renamed from: s */
    public final Object[] m12848s(Object[] objArr, int i, int i2, b14 b14Var) {
        Object[] objArrM12848s;
        int iM7060u = m15.m7060u(i2 - 1, i);
        if (i == 5) {
            b14Var.f1949a = objArr[iM7060u];
            objArrM12848s = null;
        } else {
            Object obj = objArr[iM7060u];
            obj.getClass();
            objArrM12848s = m12848s((Object[]) obj, i - 5, i2, b14Var);
        }
        if (objArrM12848s == null && iM7060u == 0) {
            return null;
        }
        Object[] objArrM12843n = m12843n(objArr);
        objArrM12843n[iM7060u] = objArrM12848s;
        return objArrM12843n;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        gp4.m4239h(i, mo526a());
        if (m12832E() > i) {
            b14 b14Var = new b14(null);
            Object[] objArr = this.f42714n;
            objArr.getClass();
            this.f42714n = m12833F(objArr, this.f42712l, i, obj, b14Var);
            return b14Var.f1949a;
        }
        Object[] objArrM12843n = m12843n(this.f42715o);
        if (objArrM12843n != this.f42715o) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrM12843n[i2];
        objArrM12843n[i2] = obj;
        this.f42715o = objArrM12843n;
        return obj2;
    }

    /* JADX INFO: renamed from: t */
    public final void m12849t(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.f42714n = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f42715o = objArr;
            this.f42716p = i;
            this.f42712l = i2;
            return;
        }
        b14 b14Var = new b14(null);
        objArr.getClass();
        Object[] objArrM12848s = m12848s(objArr, i2, i, b14Var);
        objArrM12848s.getClass();
        Object obj = b14Var.f1949a;
        obj.getClass();
        this.f42715o = (Object[]) obj;
        this.f42716p = i;
        if (objArrM12848s[1] == null) {
            this.f42714n = (Object[]) objArrM12848s[0];
            this.f42712l = i2 - 5;
        } else {
            this.f42714n = objArrM12848s;
            this.f42712l = i2;
        }
    }

    /* JADX INFO: renamed from: u */
    public final Object[] m12850u(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            yu6.m12719a("invalid buffersIterator");
        }
        if (!(i2 >= 0)) {
            yu6.m12719a("negative shift");
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrM12843n = m12843n(objArr);
        int iM7060u = m15.m7060u(i, i2);
        int i3 = i2 - 5;
        objArrM12843n[iM7060u] = m12850u((Object[]) objArrM12843n[iM7060u], i, i3, it);
        while (true) {
            iM7060u++;
            if (iM7060u >= 32 || !it.hasNext()) {
                break;
            }
            objArrM12843n[iM7060u] = m12850u((Object[]) objArrM12843n[iM7060u], 0, i3, it);
        }
        return objArrM12843n;
    }

    /* JADX INFO: renamed from: v */
    public final Object[] m12851v(Object[] objArr, int i, Object[][] objArr2) {
        C0002a1 c0002a1 = new C0002a1(objArr2, (byte) 1);
        int i2 = i >> 5;
        int i3 = this.f42712l;
        Object[] objArrM12850u = i2 < (1 << i3) ? m12850u(objArr, i, i3, c0002a1) : m12843n(objArr);
        while (c0002a1.hasNext()) {
            this.f42712l += 5;
            objArrM12850u = m12846q(objArrM12850u);
            int i4 = this.f42712l;
            m12850u(objArrM12850u, 1 << i4, i4, c0002a1);
        }
        return objArrM12850u;
    }

    /* JADX INFO: renamed from: w */
    public final void m12852w(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.f42716p;
        int i2 = i >> 5;
        int i3 = this.f42712l;
        if (i2 > (1 << i3)) {
            this.f42714n = m12853x(this.f42712l + 5, m12846q(objArr), objArr2);
            this.f42715o = objArr3;
            this.f42712l += 5;
            this.f42716p++;
            return;
        }
        if (objArr == null) {
            this.f42714n = objArr2;
            this.f42715o = objArr3;
            this.f42716p = i + 1;
        } else {
            this.f42714n = m12853x(i3, objArr, objArr2);
            this.f42715o = objArr3;
            this.f42716p++;
        }
    }

    /* JADX INFO: renamed from: x */
    public final Object[] m12853x(int i, Object[] objArr, Object[] objArr2) {
        int iM7060u = m15.m7060u(mo526a() - 1, i);
        Object[] objArrM12843n = m12843n(objArr);
        if (i == 5) {
            objArrM12843n[iM7060u] = objArr2;
            return objArrM12843n;
        }
        objArrM12843n[iM7060u] = m12853x(i - 5, (Object[]) objArrM12843n[iM7060u], objArr2);
        return objArrM12843n;
    }

    /* JADX INFO: renamed from: y */
    public final int m12854y(y73 y73Var, Object[] objArr, int i, int i2, b14 b14Var, ArrayList arrayList, ArrayList arrayList2) {
        if (m12841l(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = b14Var.f1949a;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrM12845p = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) y73Var.mo37c(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArrM12845p = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : m12845p();
                    i2 = 0;
                }
                objArrM12845p[i2] = obj2;
                i2++;
            }
        }
        b14Var.f1949a = objArrM12845p;
        if (objArr2 != objArrM12845p) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    /* JADX INFO: renamed from: z */
    public final int m12855z(y73 y73Var, Object[] objArr, int i, b14 b14Var) {
        Object[] objArrM12843n = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) y73Var.mo37c(obj)).booleanValue()) {
                if (!z) {
                    objArrM12843n = m12843n(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrM12843n[i2] = obj;
                i2++;
            }
        }
        b14Var.f1949a = objArrM12843n;
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iM12835H = m12835H();
        if (iM12835H < 32) {
            Object[] objArrM12843n = m12843n(this.f42715o);
            objArrM12843n[iM12835H] = obj;
            this.f42715o = objArrM12843n;
            this.f42716p = mo526a() + 1;
        } else {
            m12852w(this.f42714n, this.f42715o, m12846q(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iM12835H = m12835H();
        Iterator it = collection.iterator();
        if (32 - iM12835H >= collection.size()) {
            Object[] objArrM12843n = m12843n(this.f42715o);
            m12827g(objArrM12843n, iM12835H, it);
            this.f42715o = objArrM12843n;
            this.f42716p = collection.size() + this.f42716p;
            return true;
        }
        int size = ((collection.size() + iM12835H) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrM12843n2 = m12843n(this.f42715o);
        m12827g(objArrM12843n2, iM12835H, it);
        objArr[0] = objArrM12843n2;
        for (int i = 1; i < size; i++) {
            Object[] objArrM12845p = m12845p();
            m12827g(objArrM12845p, 0, it);
            objArr[i] = objArrM12845p;
        }
        this.f42714n = m12851v(this.f42714n, m12832E(), objArr);
        Object[] objArrM12845p2 = m12845p();
        m12827g(objArrM12845p2, 0, it);
        this.f42715o = objArrM12845p2;
        this.f42716p = collection.size() + this.f42716p;
        return true;
    }
}
