package p000;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hz5 implements Comparable {

    /* JADX INFO: renamed from: j */
    public static final String f13543j;

    /* JADX INFO: renamed from: i */
    public final k41 f13544i;

    static {
        String str = File.separator;
        str.getClass();
        f13543j = str;
    }

    public hz5(k41 k41Var) {
        k41Var.getClass();
        this.f13544i = k41Var;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m4800a() {
        ArrayList arrayList = new ArrayList();
        int iM2714c = AbstractC0151e.m2714c(this);
        k41 k41Var = this.f13544i;
        if (iM2714c == -1) {
            iM2714c = 0;
        } else if (iM2714c < k41Var.mo1486d() && k41Var.mo1490i(iM2714c) == 92) {
            iM2714c++;
        }
        int iMo1486d = k41Var.mo1486d();
        int i = iM2714c;
        while (iM2714c < iMo1486d) {
            if (k41Var.mo1490i(iM2714c) == 47 || k41Var.mo1490i(iM2714c) == 92) {
                arrayList.add(k41Var.mo1495o(i, iM2714c));
                i = iM2714c + 1;
            }
            iM2714c++;
        }
        if (i < k41Var.mo1486d()) {
            arrayList.add(k41Var.mo1495o(i, k41Var.mo1486d()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final String m4801b() {
        k41 k41Var = AbstractC0151e.f6958a;
        k41 k41VarM6015p = this.f13544i;
        int iM6014k = k41.m6014k(k41VarM6015p, k41Var);
        if (iM6014k == -1) {
            iM6014k = k41.m6014k(k41VarM6015p, AbstractC0151e.f6959b);
        }
        if (iM6014k != -1) {
            k41VarM6015p = k41.m6015p(k41VarM6015p, iM6014k + 1, 0, 2);
        } else if (m4805f() != null && k41VarM6015p.mo1486d() == 2) {
            k41VarM6015p = k41.f17258l;
        }
        return k41VarM6015p.m6017r();
    }

    /* JADX INFO: renamed from: c */
    public final hz5 m4802c() {
        k41 k41Var = AbstractC0151e.f6961d;
        k41 k41Var2 = this.f13544i;
        if (z14.m12812k(k41Var2, k41Var)) {
            return null;
        }
        k41 k41Var3 = AbstractC0151e.f6958a;
        if (z14.m12812k(k41Var2, k41Var3)) {
            return null;
        }
        k41 k41Var4 = AbstractC0151e.f6959b;
        if (z14.m12812k(k41Var2, k41Var4)) {
            return null;
        }
        k41 k41Var5 = AbstractC0151e.f6962e;
        k41Var2.getClass();
        k41Var5.getClass();
        int iMo1486d = k41Var2.mo1486d();
        byte[] bArr = k41Var5.f17259i;
        if (k41Var2.mo1492l(iMo1486d - bArr.length, k41Var5, bArr.length) && (k41Var2.mo1486d() == 2 || k41Var2.mo1492l(k41Var2.mo1486d() - 3, k41Var3, 1) || k41Var2.mo1492l(k41Var2.mo1486d() - 3, k41Var4, 1))) {
            return null;
        }
        int iM6014k = k41.m6014k(k41Var2, k41Var3);
        if (iM6014k == -1) {
            iM6014k = k41.m6014k(k41Var2, k41Var4);
        }
        if (iM6014k == 2 && m4805f() != null) {
            if (k41Var2.mo1486d() != 3) {
                return new hz5(k41.m6015p(k41Var2, 0, 3, 1));
            }
            return null;
        }
        if (iM6014k == 1) {
            k41Var4.getClass();
            if (k41Var2.mo1492l(0, k41Var4, k41Var4.mo1486d())) {
                return null;
            }
        }
        if (iM6014k != -1) {
            return iM6014k == 0 ? new hz5(k41.m6015p(k41Var2, 0, 1, 1)) : new hz5(k41.m6015p(k41Var2, 0, iM6014k, 1));
        }
        if (m4805f() == null) {
            return new hz5(k41Var);
        }
        if (k41Var2.mo1486d() != 2) {
            return new hz5(k41.m6015p(k41Var2, 0, 2, 1));
        }
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        hz5 hz5Var = (hz5) obj;
        hz5Var.getClass();
        return this.f13544i.compareTo(hz5Var.f13544i);
    }

    /* JADX INFO: renamed from: d */
    public final hz5 m4803d(hz5 hz5Var) {
        hz5Var.getClass();
        k41 k41Var = hz5Var.f13544i;
        int iM2714c = AbstractC0151e.m2714c(this);
        k41 k41Var2 = this.f13544i;
        hz5 hz5Var2 = iM2714c == -1 ? null : new hz5(k41Var2.mo1495o(0, iM2714c));
        int iM2714c2 = AbstractC0151e.m2714c(hz5Var);
        if (!z14.m12812k(hz5Var2, iM2714c2 == -1 ? null : new hz5(k41Var.mo1495o(0, iM2714c2)))) {
            b85.m948r("Paths of different roots cannot be relative to each other: ", this, " and ", hz5Var);
            return null;
        }
        ArrayList arrayListM4800a = m4800a();
        ArrayList arrayListM4800a2 = hz5Var.m4800a();
        int iMin = Math.min(arrayListM4800a.size(), arrayListM4800a2.size());
        int i = 0;
        while (i < iMin && z14.m12812k(arrayListM4800a.get(i), arrayListM4800a2.get(i))) {
            i++;
        }
        if (i == iMin && k41Var2.mo1486d() == k41Var.mo1486d()) {
            return C0431ll.m6871q(".");
        }
        if (arrayListM4800a2.subList(i, arrayListM4800a2.size()).indexOf(AbstractC0151e.f6962e) != -1) {
            b85.m948r("Impossible relative path to resolve: ", this, " and ", hz5Var);
            return null;
        }
        if (z14.m12812k(k41Var, AbstractC0151e.f6961d)) {
            return this;
        }
        s01 s01Var = new s01();
        k41 k41VarM2713b = AbstractC0151e.m2713b(hz5Var);
        if (k41VarM2713b == null && (k41VarM2713b = AbstractC0151e.m2713b(this)) == null) {
            k41VarM2713b = AbstractC0151e.m2717f(f13543j);
        }
        int size = arrayListM4800a2.size();
        for (int i2 = i; i2 < size; i2++) {
            s01Var.m9464S(AbstractC0151e.f6962e);
            s01Var.m9464S(k41VarM2713b);
        }
        int size2 = arrayListM4800a.size();
        while (i < size2) {
            s01Var.m9464S((k41) arrayListM4800a.get(i));
            s01Var.m9464S(k41VarM2713b);
            i++;
        }
        return AbstractC0151e.m2715d(s01Var, false);
    }

    /* JADX INFO: renamed from: e */
    public final hz5 m4804e(String str) {
        str.getClass();
        s01 s01Var = new s01();
        s01Var.m9471e0(str);
        return AbstractC0151e.m2712a(this, AbstractC0151e.m2715d(s01Var, false), false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof hz5) && z14.m12812k(((hz5) obj).f13544i, this.f13544i);
    }

    /* JADX INFO: renamed from: f */
    public final Character m4805f() {
        k41 k41Var = AbstractC0151e.f6958a;
        k41 k41Var2 = this.f13544i;
        if (k41.m6013g(k41Var2, k41Var) != -1 || k41Var2.mo1486d() < 2 || k41Var2.mo1490i(1) != 58) {
            return null;
        }
        char cMo1490i = (char) k41Var2.mo1490i(0);
        if (('a' > cMo1490i || cMo1490i >= '{') && ('A' > cMo1490i || cMo1490i >= '[')) {
            return null;
        }
        return Character.valueOf(cMo1490i);
    }

    public final int hashCode() {
        return this.f13544i.hashCode();
    }

    public final File toFile() {
        return new File(this.f13544i.m6017r());
    }

    public final String toString() {
        return this.f13544i.m6017r();
    }
}
