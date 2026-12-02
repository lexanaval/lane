package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ij2 {

    /* JADX INFO: renamed from: a */
    public final lf1 f14682a;

    /* JADX INFO: renamed from: b */
    public final boolean f14683b;

    /* JADX INFO: renamed from: c */
    public final wo2 f14684c;

    /* JADX INFO: renamed from: d */
    public final c99 f14685d;

    static {
        int i = lf1.f19662f;
    }

    public ij2(jj2 jj2Var, qf2 qf2Var, lf1 lf1Var, oi8 oi8Var, boolean z) {
        b70 b70Var;
        jj2Var.getClass();
        List list = jj2Var.f16307p;
        qf2Var.getClass();
        lf1Var.getClass();
        oi8Var.getClass();
        Map map = oi8Var.f25510b;
        this.f14682a = lf1Var;
        this.f14683b = z;
        b70 b70Var2 = k70.f17379a;
        ArrayList arrayListM13010J = zl5.m13010J(x11.m11799u(false));
        m5129a(arrayListM13010J, b70Var2, x11.m11799u(true));
        List list2 = jj2Var.f16299h;
        ff2 ff2Var = (ff2) xb1.m12060k0(list2);
        if (ff2Var != null) {
            b70Var = (b70) map.get("album:" + ff2Var.f9300a);
        } else {
            b70Var = null;
        }
        m5129a(arrayListM13010J, b70Var2, b70Var);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m5129a(arrayListM13010J, b70Var2, (b70) map.get(((wj2) it.next()).f38841f));
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            m5129a(arrayListM13010J, b70Var2, (b70) map.get("album:" + ((ff2) it2.next()).f9300a));
        }
        int size = list.size();
        boolean z2 = this.f14683b;
        l70 l70Var = new l70();
        wo2 wo2Var = new wo2();
        wo2Var.f39036c = arrayListM13010J;
        wo2Var.f39034a = size;
        wo2Var.f39035b = z2;
        wo2Var.f39037d = l70Var;
        wo2Var.f39038e = l70Var.m6581a();
        wo2Var.f39039f = new float[]{nv4.m7751j(0.85f, 0.0f, 1.0f), 2.0f, 0.0f, 0.0f};
        this.f14684c = wo2Var;
        this.f14685d = new c99(this.f14682a, new jf1(qf2Var, map), wo2Var, this.f14683b);
    }

    /* JADX INFO: renamed from: a */
    public static final void m5129a(ArrayList arrayList, b70 b70Var, b70 b70Var2) {
        b70 b70Var3 = (b70) xb1.m12067r0(arrayList);
        if (b70Var2 != null) {
            b70Var = b70Var2;
        }
        arrayList.add(ld0.m6755h(b70Var3, b70Var));
    }

    /* JADX INFO: renamed from: b */
    public final dn7 m5130b(float f) {
        lf2 lf2Var;
        lf2 lf2Var2;
        boolean z;
        float fM8174b;
        float fM7536W;
        float fM7751j;
        lf1 lf1Var;
        float f2;
        float f3;
        eo9 eo9Var;
        float f4;
        float f5;
        float f6;
        float f7;
        float fM1992a;
        int i;
        b70 b70VarM1642c;
        float f8;
        float f9;
        int i2;
        float f10;
        float fM1992a2;
        b70 b70VarM1326a;
        float fM6796e = f;
        lf1 lf1Var2 = this.f14682a;
        if (fM6796e < lf1Var2.f19664b) {
            return this.f14684c.m11604b(fM6796e);
        }
        if (this.f14683b && fM6796e < ((uf2) xb1.m12067r0(lf1Var2.f19665c)).f35595b) {
            fM6796e = lf1Var2.m6796e(fM6796e);
        }
        c99 c99Var = this.f14685d;
        boolean z2 = c99Var.f3941a;
        b70 b70VarM1640a = (b70) c99Var.f3948h;
        qf2 qf2Var = ((jf1) c99Var.f3943c).f16151a;
        jj2 jj2Var = qf2Var.f28700a;
        ArrayList arrayList = jj2Var.f16298g;
        List list = jj2Var.f16300i;
        lf1 lf1Var3 = (lf1) c99Var.f3942b;
        ArrayList arrayList2 = lf1Var3.f19665c;
        float f11 = lf1Var3.f19664b;
        int size = arrayList2.size();
        int i3 = 0;
        while (true) {
            lf2Var = lf2.f19673n;
            lf2Var2 = lf2.f19672m;
            if (i3 >= size) {
                z = z2;
                break;
            }
            Object obj = arrayList2.get(i3);
            int i4 = i3 + 1;
            uf2 uf2Var = (uf2) obj;
            z = z2;
            float f12 = uf2Var.f35595b;
            lf2 lf2Var3 = uf2Var.f35594a;
            if (fM6796e < f12) {
                break;
            }
            float f13 = fM6796e - f12;
            ArrayList arrayList3 = arrayList;
            int iOrdinal = lf2Var3.ordinal();
            if (iOrdinal != 0) {
                i = size;
                if (iOrdinal == 1) {
                    ah2 ah2Var = (ah2) xb1.m12068s0(list);
                    b70VarM1642c = c99Var.m1642c(ah2Var != null ? ah2Var.f775b : null);
                } else if (iOrdinal == 2) {
                    xf2 xf2Var = (xf2) xb1.m12060k0(jj2Var.f16303l);
                    b70VarM1642c = c99Var.m1642c(xf2Var != null ? xf2Var.f40225a : null);
                } else if (iOrdinal == 3) {
                    wj2 wj2Var = jj2Var.f16305n;
                    b70VarM1642c = c99Var.m1642c(wj2Var != null ? wj2Var.f38841f : null);
                } else if (iOrdinal == 4) {
                    bv2 bv2Var = (bv2) c99Var.f3950j;
                    qf2Var.getClass();
                    b70 b70Var = bv2Var.f3289c;
                    b70 b70Var2 = bv2Var.f3290d;
                    b70 b70Var3 = bv2Var.f3287a;
                    b70 b70Var4 = bv2Var.f3288b;
                    if (f13 < 2200.0f) {
                        oa1 oa1Var = cp2.f4899a;
                        b70VarM1326a = bv2.m1326a(b70Var3, b70Var4, cp2.m1992a(f13, 250.0f, 1900.0f));
                    } else if (f13 < 5000.0f) {
                        oa1 oa1Var2 = cp2.f4899a;
                        b70VarM1326a = bv2.m1326a(b70Var4, b70Var, cp2.m1992a(f13, 2200.0f, 4800.0f));
                    } else {
                        oa1 oa1Var3 = cp2.f4899a;
                        b70VarM1326a = bv2.m1326a(b70Var, b70Var2, cp2.m1992a(f13, 5000.0f, 7800.0f));
                    }
                    b70VarM1642c = b70VarM1326a;
                } else {
                    if (iOrdinal != 5) {
                        fr2.m3615n();
                        return null;
                    }
                    b70VarM1642c = (b70) c99Var.f3949i;
                }
            } else {
                i = size;
                if2 if2Var = (if2) xb1.m12060k0(arrayList3);
                b70VarM1642c = c99Var.m1642c(if2Var != null ? if2Var.f14471a : null);
            }
            if (lf2Var3 == lf2.f19669j) {
                ac5 ac5Var = jj2Var.f16302k;
                if (z) {
                    i2 = 0;
                } else {
                    qf2Var.getClass();
                    i2 = 1;
                }
                float fM226b = ac5Var.m226b(i2, f13);
                int iM7753l = nv4.m7753l((int) Math.floor(fM226b), zl5.m13045x(list));
                b70 b70VarM1642c2 = c99Var.m1642c(((ah2) list.get(iM7753l)).f775b);
                b70 b70VarM1642c3 = c99Var.m1642c(((ah2) list.get(Math.min(iM7753l + 1, list.size() - 1))).f775b);
                if (z) {
                    f10 = 0.0f;
                    fM1992a2 = fM226b - iM7753l;
                } else {
                    qf2Var.getClass();
                    float f14 = fM226b - iM7753l;
                    oa1 oa1Var4 = cp2.f4899a;
                    f10 = 0.0f;
                    fM1992a2 = cp2.m1992a(f14, 0.0f, 1.0f);
                }
                b70 b70VarM1640a2 = c99.m1640a(b70VarM1642c2, b70VarM1642c3, fM1992a2);
                oa1 oa1Var5 = cp2.f4899a;
                b70VarM1640a = c99.m1640a(b70VarM1640a, b70VarM1640a2, cp2.m1992a(f13, f10, 1400.0f));
            } else {
                oa1 oa1Var6 = cp2.f4899a;
                if (lf2Var3 == lf2Var2) {
                    f9 = 0.0f;
                    f8 = 1000.0f;
                } else {
                    if (lf2Var3 != lf2Var) {
                        f8 = 1800.0f;
                    } else if (z) {
                        f9 = 0.0f;
                        f8 = 280.0f;
                    } else {
                        f8 = 3000.0f;
                    }
                    f9 = 0.0f;
                }
                b70VarM1640a = c99.m1640a(b70VarM1640a, b70VarM1642c, cp2.m1992a(f13, f9, f8));
            }
            i3 = i4;
            z2 = z;
            arrayList = arrayList3;
            size = i;
            qf2Var = qf2Var;
            lf1Var3 = lf1Var3;
        }
        qf2 qf2Var2 = qf2Var;
        lf1 lf1Var4 = lf1Var3;
        float f15 = 0.001f;
        if (z) {
            fM8174b = 0.0f;
        } else {
            oa1 oa1Var7 = cp2.f4899a;
            fM8174b = ov6.m8174b(fM6796e, f11, 0.001f, ((f11 - (cp2.m1992a(f11, 16200.0f, 21800.0f) * 2800.0f)) - (cp2.m1992a(f11, 27500.0f, 33300.0f) * 2400.0f)) * 0.001f);
        }
        float[] fArr = {fM8174b, 0.0f, 1.0f, 0.0f};
        float[] fArr2 = b70VarM1640a.f2192a;
        float[] fArrCopyOf = Arrays.copyOf(fArr2, fArr2.length);
        float[] fArr3 = b70VarM1640a.f2193b;
        float[] fArrCopyOf2 = Arrays.copyOf(fArr3, fArr3.length);
        float[] fArr4 = b70VarM1640a.f2194c;
        float[] fArrCopyOf3 = Arrays.copyOf(fArr4, fArr4.length);
        if (z) {
            fM7536W = 0.0f;
        } else {
            oa1 oa1Var8 = cp2.f4899a;
            fM7536W = ni0.m7536W((f11 - (cp2.m1992a(f11, 16200.0f, 21800.0f) * 2800.0f)) - (cp2.m1992a(f11, 27500.0f, 33300.0f) * 2400.0f), new l70());
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                uf2 uf2Var2 = (uf2) obj2;
                float f16 = uf2Var2.f35595b;
                lf2 lf2Var4 = uf2Var2.f35594a;
                float f17 = (fM6796e - f16) * f15;
                if (lf2Var4 == lf2Var || (lf1Var4.m6794b() && lf2Var4 == lf2Var2)) {
                    if (f17 < 0.0f) {
                        f17 = 0.0f;
                    }
                    fM7751j = f17;
                } else {
                    fM7751j = nv4.m7751j(f17, 0.0f, uf2Var2.f35596c * f15);
                }
                int iOrdinal2 = lf2Var4.ordinal();
                if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 4) {
                        if (iOrdinal2 != 5) {
                            f3 = 5.8f;
                        } else {
                            f2 = 6.0f;
                        }
                        lf1Var = lf1Var4;
                    } else {
                        f3 = 10.5f;
                    }
                    f2 = f3;
                    lf1Var = lf1Var4;
                } else {
                    lf1Var = lf1Var4;
                    f2 = lf1Var.f19663a.f28700a.f16302k.f510f;
                    f15 = f15;
                }
                float fM6792c = ((lf1.m6792c(fM7751j, 0.0f, 0.9f) - lf1.m6792c(fM7751j, f2 - 1.2f, f2)) * 0.42f) + fM7536W;
                if (lf2Var4 == lf2Var2) {
                    float f18 = fM7751j - 7.0f;
                    if (f18 < 0.0f) {
                        f18 = 0.0f;
                    }
                    fM7536W = (f18 * 0.045f) + fM6792c;
                } else {
                    fM7536W = fM6792c;
                }
                if (lf2Var4 == lf2Var) {
                    fM7536W += lf1.m6792c(fM7751j, 4.0f, 6.0f) * 0.12f;
                }
                lf1Var4 = lf1Var;
                f15 = f15;
            }
        }
        float f19 = f15;
        lf1 lf1Var5 = lf1Var4;
        float[] fArr5 = {4.0f, fM7536W, 1.0f, z ? 0.0f : 1.0f};
        float[] fArr6 = (float[]) c99Var.f3945e;
        float[] fArr7 = (float[]) c99Var.f3946f;
        if (!lf1Var5.m6794b() || fM6796e < ((uf2) xb1.m12067r0(arrayList2)).f35595b) {
            eo9Var = null;
        } else {
            float f20 = fM6796e - ((uf2) xb1.m12067r0(arrayList2)).f35595b;
            Integer num = qf2Var2.f28702c;
            num.getClass();
            int iIntValue = num.intValue();
            boolean z3 = c99Var.f3941a;
            if (z3) {
                f4 = 6500.0f;
            } else {
                f4 = f20 < 0.0f ? 0.0f : f20;
            }
            oa1 oa1Var9 = cp2.f4899a;
            float fM1992a3 = cp2.m1992a(f4, 1500.0f, 3900.0f);
            float fM1992a4 = cp2.m1992a(f4, 1000.0f, 5700.0f);
            int iM7752k = nv4.m7752k(iIntValue, 0, 2);
            if (iM7752k != 0) {
                f5 = iM7752k != 1 ? 350.0f : 475.0f - (80.0f * fM1992a4);
            } else {
                f5 = 340.0f;
            }
            float f21 = f5;
            float f22 = 200.0f;
            if (iM7752k != 0 && iM7752k == 1) {
                f22 = 270.0f - (35.0f * fM1992a4);
            }
            float f23 = f22;
            if (iM7752k != 0) {
                f6 = iM7752k != 1 ? 690.0f : 570.0f - (40.0f * fM1992a4);
            } else {
                f6 = 530.0f;
            }
            float f24 = f6;
            float f25 = f4 * f19;
            if (z3) {
                f7 = 0.0f;
                fM1992a = cp2.m1992a(f20, 0.0f, 280.0f);
            } else {
                f7 = 0.0f;
                fM1992a = 1.0f;
            }
            float fM7751j2 = nv4.m7751j(fM1992a * 1.0f, f7, 1.0f);
            float fM1992a5 = cp2.m1992a(f4, 2300.0f, 4500.0f);
            float fM1992a6 = cp2.m1992a(f4, 100.0f, 1900.0f);
            if (iM7752k == 1) {
                f7 = (1.0f - fM1992a4) * 0.12f;
            }
            eo9Var = new eo9(f25, iM7752k, z3, fM7751j2, fM1992a3, fM1992a5, fM1992a6, f23, f24, f21, f7);
        }
        return new dn7(fArr, fArrCopyOf, fArrCopyOf2, fArrCopyOf3, fArr5, fArr6, fArr7, eo9Var);
    }
}
