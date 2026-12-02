package p000;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iz8 extends kz8 {

    /* JADX INFO: renamed from: e */
    public final fl7 f15442e;

    /* JADX INFO: renamed from: f */
    public final fl7 f15443f;

    /* JADX INFO: renamed from: g */
    public final int[] f15444g;

    /* JADX INFO: renamed from: h */
    public final int[] f15445h;

    /* JADX INFO: renamed from: i */
    public final os3 f15446i;

    public iz8(fl7 fl7Var, fl7 fl7Var2, int[] iArr) {
        int iCeil;
        fl7 fl7Var3 = fl7Var;
        int i = fl7Var3.f9572l;
        int i2 = fl7Var3.f9572l;
        int i3 = 1;
        du4.m2555o(i == iArr.length);
        this.f15444g = iArr;
        this.f15445h = new int[iArr.length];
        for (int i4 = 0; i4 < iArr.length; i4++) {
            this.f15445h[iArr[i4]] = i4;
        }
        js3 js3Var = ms3.f22705j;
        String str = "initialCapacity";
        j15.m5454j(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i2) {
            jz8 jz8Var = (jz8) fl7Var3.get(i5);
            if (i2 > i3 && Objects.equals(jz8Var.f17077a, jz8.f17065o)) {
                jz8 jz8Var2 = new jz8();
                jz8Var2.m5908a(new Object(), jz8Var.f17078b, jz8Var.f17079c, jz8Var.f17080d, jz8Var.f17081e, jz8Var.f17082f, jz8Var.f17083g, jz8Var.f17084h, jz8Var.f17086j, jz8Var.f17087k, jz8Var.f17088l, jz8Var.f17089m, jz8Var.f17090n);
                jz8Var2.f17085i = jz8Var.f17085i;
                jz8Var = jz8Var2;
            }
            int i7 = i6 + 1;
            int iM5258e = is3.m5258e(objArrCopyOf.length, i7);
            if (iM5258e > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM5258e);
            }
            objArrCopyOf[i6] = jz8Var;
            i5++;
            fl7Var3 = fl7Var;
            i6 = i7;
            i3 = i3;
            str = str;
        }
        this.f15442e = ms3.m7320j(i6, objArrCopyOf);
        j15.m5454j(4, str);
        Object[] objArrCopyOf2 = new Object[4];
        int i8 = fl7Var2.f9572l;
        if (i8 < 3) {
            j15.m5454j(i8, "expectedSize");
            iCeil = i8 + 1;
        } else {
            iCeil = i8 < 1073741824 ? (int) Math.ceil(((double) i8) / 0.75d) : Integer.MAX_VALUE;
        }
        HashMap map = new HashMap(iCeil);
        int i9 = 0;
        int i10 = 0;
        while (i10 < fl7Var2.f9572l) {
            hz8 hz8Var = (hz8) fl7Var2.get(i10);
            if (hz8Var.f13553b == null) {
                hz8 hz8Var2 = new hz8();
                hz8Var2.m4806a(hz8Var.f13552a, new Object(), hz8Var.f13554c, hz8Var.f13555d, hz8Var.f13556e, hz8Var.f13558g, hz8Var.f13557f);
                hz8Var = hz8Var2;
            }
            int i11 = i9 + 1;
            int iM5258e2 = is3.m5258e(objArrCopyOf2.length, i11);
            objArrCopyOf2 = iM5258e2 > objArrCopyOf2.length ? Arrays.copyOf(objArrCopyOf2, iM5258e2) : objArrCopyOf2;
            objArrCopyOf2[i9] = hz8Var;
            Object obj = hz8Var.f13553b;
            obj.getClass();
            if (!map.containsKey(obj)) {
                map.put(obj, Integer.valueOf(i10));
            }
            i10++;
            i9 = i11;
        }
        this.f15443f = ms3.m7320j(i9, objArrCopyOf2);
        this.f15446i = os3.m8130a(map);
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: a */
    public final int mo5384a(boolean z) {
        if (m6432l()) {
            return -1;
        }
        if (z) {
            return this.f15444g[0];
        }
        return 0;
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: b */
    public final int mo4333b(Object obj) {
        Integer num = (Integer) this.f15446i.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: c */
    public final int mo5385c(boolean z) {
        if (m6432l()) {
            return -1;
        }
        fl7 fl7Var = this.f15442e;
        if (!z) {
            return fl7Var.f9572l - 1;
        }
        return this.f15444g[fl7Var.f9572l - 1];
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: d */
    public final int mo5386d(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == mo5385c(z)) {
            if (i2 == 2) {
                return mo5384a(z);
            }
            return -1;
        }
        if (!z) {
            return i + 1;
        }
        return this.f15444g[this.f15445h[i] + 1];
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: e */
    public final hz8 mo5387e(int i, hz8 hz8Var, boolean z) {
        hz8 hz8Var2 = (hz8) this.f15443f.get(i);
        hz8Var.m4806a(hz8Var2.f13552a, hz8Var2.f13553b, hz8Var2.f13554c, hz8Var2.f13555d, hz8Var2.f13556e, hz8Var2.f13558g, hz8Var2.f13557f);
        return hz8Var;
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: g */
    public final int mo4334g() {
        return this.f15443f.f9572l;
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: h */
    public final int mo5388h(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == mo5384a(z)) {
            if (i2 == 2) {
                return mo5385c(z);
            }
            return -1;
        }
        if (!z) {
            return i - 1;
        }
        return this.f15444g[this.f15445h[i] - 1];
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: i */
    public final Object mo4335i(int i) {
        Object obj = ((hz8) this.f15443f.get(i)).f13553b;
        obj.getClass();
        return obj;
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: j */
    public final jz8 mo5389j(int i, jz8 jz8Var) {
        jz8 jz8Var2 = (jz8) this.f15442e.get(i);
        jz8Var.m5908a(jz8Var2.f17077a, jz8Var2.f17078b, jz8Var2.f17079c, jz8Var2.f17080d, jz8Var2.f17081e, jz8Var2.f17082f, jz8Var2.f17083g, jz8Var2.f17084h, jz8Var2.f17086j, jz8Var2.f17087k, jz8Var2.f17088l, jz8Var2.f17089m, jz8Var2.f17090n);
        jz8Var.f17085i = jz8Var2.f17085i;
        return jz8Var;
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: k */
    public final int mo4336k() {
        return this.f15442e.f9572l;
    }
}
