package p000;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kc8 extends AbstractC0336j1 {

    /* JADX INFO: renamed from: j */
    public static final kc8 f17611j = new kc8(new Object[0]);

    /* JADX INFO: renamed from: i */
    public final Object[] f17612i;

    public kc8(Object[] objArr) {
        this.f17612i = objArr;
        int length = objArr.length;
    }

    @Override // p000.AbstractC0854x
    /* JADX INFO: renamed from: a */
    public final int mo34a() {
        return this.f17612i.length;
    }

    @Override // p000.AbstractC0336j1
    /* JADX INFO: renamed from: c */
    public final AbstractC0336j1 mo5421c(int i, Object obj) {
        Object[] objArr = this.f17612i;
        gp4.m4240i(i, objArr.length);
        if (i == objArr.length) {
            return mo5422f(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            r00.m9118w(0, i, 6, objArr, objArr2);
            r00.m9109r(i + 1, i, objArr.length, objArr, objArr2);
            objArr2[i] = obj;
            return new kc8(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        r00.m9109r(i + 1, i, objArr.length - 1, objArr, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new y16(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // p000.AbstractC0336j1
    /* JADX INFO: renamed from: f */
    public final AbstractC0336j1 mo5422f(Object obj) {
        Object[] objArr = this.f17612i;
        if (objArr.length < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
            objArrCopyOf[objArr.length] = obj;
            return new kc8(objArrCopyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new y16(objArr, objArr2, objArr.length + 1, 0);
    }

    @Override // p000.AbstractC0336j1
    /* JADX INFO: renamed from: g */
    public final AbstractC0336j1 mo5423g(Collection collection) {
        Object[] objArr = this.f17612i;
        if (collection.size() + objArr.length > 32) {
            z16 z16VarMo5424h = mo5424h();
            z16VarMo5424h.addAll(collection);
            return z16VarMo5424h.m12836f();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new kc8(objArrCopyOf);
    }

    @Override // java.util.List
    public final Object get(int i) {
        gp4.m4239h(i, mo34a());
        return this.f17612i[i];
    }

    @Override // p000.AbstractC0336j1
    /* JADX INFO: renamed from: h */
    public final z16 mo5424h() {
        return new z16(this, null, this.f17612i, 0);
    }

    @Override // p000.AbstractC0336j1
    /* JADX INFO: renamed from: i */
    public final AbstractC0336j1 mo5425i(C0301i1 c0301i1) {
        Object[] objArr = this.f17612i;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z = false;
        for (int i = 0; i < length2; i++) {
            Object obj = objArr[i];
            if (((Boolean) c0301i1.mo37c(obj)).booleanValue()) {
                if (!z) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    z = true;
                    length = i;
                }
            } else if (z) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? f17611j : new kc8(r00.m9121z(objArrCopyOf, 0, length));
    }

    @Override // p000.AbstractC0117d1, java.util.List
    public final int indexOf(Object obj) {
        return r00.m9067S(this.f17612i, obj);
    }

    @Override // p000.AbstractC0336j1
    /* JADX INFO: renamed from: j */
    public final AbstractC0336j1 mo5426j(int i) {
        Object[] objArr = this.f17612i;
        gp4.m4239h(i, objArr.length);
        if (objArr.length == 1) {
            return f17611j;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        r00.m9109r(i, i + 1, objArr.length, objArr, objArrCopyOf);
        return new kc8(objArrCopyOf);
    }

    @Override // p000.AbstractC0336j1
    /* JADX INFO: renamed from: k */
    public final AbstractC0336j1 mo5427k(int i, Object obj) {
        gp4.m4239h(i, mo34a());
        Object[] objArr = this.f17612i;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = obj;
        return new kc8(objArrCopyOf);
    }

    @Override // p000.AbstractC0117d1, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f17612i;
        objArr.getClass();
        if (obj != null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (!obj.equals(objArr[length])) {
                        if (i < 0) {
                            break;
                        }
                        length = i;
                    } else {
                        return length;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i2 = length2 - 1;
                    if (objArr[length2] == null) {
                        return length2;
                    }
                    if (i2 >= 0) {
                        length2 = i2;
                    }
                }
            }
        }
        return -1;
    }

    @Override // p000.AbstractC0117d1, java.util.List
    public final ListIterator listIterator(int i) {
        Object[] objArr = this.f17612i;
        gp4.m4240i(i, objArr.length);
        return new u01(objArr, i, objArr.length);
    }
}
