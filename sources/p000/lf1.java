package p000;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lf1 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f19662f = 0;

    /* JADX INFO: renamed from: a */
    public final qf2 f19663a;

    /* JADX INFO: renamed from: b */
    public final float f19664b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f19665c;

    /* JADX INFO: renamed from: d */
    public final float f19666d;

    /* JADX INFO: renamed from: e */
    public final bp4 f19667e;

    static {
        int i = qf2.f28699d;
    }

    public lf1(qf2 qf2Var) {
        float f;
        float f2;
        float f3;
        qf2Var.getClass();
        this.f19663a = qf2Var;
        jj2 jj2Var = qf2Var.f28700a;
        float f4 = jj2Var.f16307p.size() == 0 ? 29300.0f : 51900.0f;
        this.f19664b = f4;
        LinkedHashSet linkedHashSet = jj2Var.f16306o;
        ArrayList arrayList = new ArrayList();
        if (linkedHashSet.contains(mf2.f22139l)) {
            arrayList.add(new ox5(lf2.f19668i, Float.valueOf(12500.0f)));
        }
        boolean zContains = linkedHashSet.contains(mf2.f22140m);
        lf2 lf2Var = lf2.f19669j;
        if (zContains) {
            arrayList.add(new ox5(lf2Var, Float.valueOf(jj2Var.f16302k.f507c)));
        }
        if (linkedHashSet.contains(mf2.f22141n)) {
            arrayList.add(new ox5(lf2.f19670k, Float.valueOf(9500.0f)));
        }
        if (linkedHashSet.contains(mf2.f22142o)) {
            arrayList.add(new ox5(lf2.f19671l, Float.valueOf(8500.0f)));
        }
        arrayList.add(new ox5(lf2.f19672m, Float.valueOf(13000.0f)));
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ox5 ox5Var = (ox5) obj;
            lf2 lf2Var2 = (lf2) ox5Var.f26456i;
            float fFloatValue = ((Number) ox5Var.f26457j).floatValue();
            uf2 uf2Var = new uf2(lf2Var2, f4, fFloatValue);
            f4 += fFloatValue;
            arrayList2.add(uf2Var);
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        if (this.f19663a.f28702c != null) {
            float f5 = f4 - 1500.0f;
            arrayList3.add(new uf2(lf2.f19673n, f5, 9500.0f));
            f4 = f5 + 9500.0f;
        }
        this.f19665c = arrayList3;
        this.f19666d = f4;
        bp4 bp4VarM13037p = zl5.m13037p();
        int i2 = this.f19663a.f28700a.f16307p.isEmpty() ? 4 : 8;
        for (int i3 = 0; i3 < i2; i3++) {
            switch (i3) {
                case 0:
                    f2 = 0.0f;
                    break;
                case 1:
                    f2 = 6800.0f;
                    break;
                case 2:
                    f2 = 16800.0f;
                    break;
                case 3:
                    f2 = 19000.0f;
                    break;
                case 4:
                    f2 = 30000.0f;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    f2 = 31700.0f;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    f2 = 37100.0f;
                    break;
                default:
                    f2 = 43500.0f;
                    break;
            }
            switch (i3) {
                case 0:
                    f3 = 4800.0f;
                    break;
                case 1:
                    f3 = 14500.0f;
                    break;
                case 2:
                    f3 = 18250.0f;
                    break;
                case 3:
                    f3 = 27300.0f;
                    break;
                case 4:
                    f3 = 31250.0f;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    f3 = 35900.0f;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    f3 = 40700.0f;
                    break;
                default:
                    f3 = 48200.0f;
                    break;
            }
            bp4VarM13037p.add(new kf1(f2, f3));
        }
        ArrayList arrayList4 = this.f19665c;
        int size2 = arrayList4.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList4.get(i4);
            i4++;
            uf2 uf2Var2 = (uf2) obj2;
            lf2 lf2Var3 = uf2Var2.f35594a;
            float f6 = uf2Var2.f35595b;
            if (lf2Var3 == lf2Var) {
                jj2 jj2Var2 = this.f19663a.f28700a;
                ac5 ac5Var = jj2Var2.f16302k;
                int size3 = jj2Var2.f16300i.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    if (i5 == 0) {
                        f = f6;
                    } else {
                        ac5Var.getClass();
                        f = (i5 * 1150.0f) + 1400.0f + f6;
                    }
                    ac5Var.getClass();
                    bp4VarM13037p.add(new kf1(f, (i5 * 1150.0f) + 1400.0f + 300.0f + f6));
                }
                bp4VarM13037p.add(new kf1(f6 + ac5Var.f509e, m6795d(uf2Var2)));
            } else {
                bp4VarM13037p.add(new kf1(f6, m6795d(uf2Var2)));
            }
        }
        this.f19667e = zl5.m13034m(bp4VarM13037p);
    }

    /* JADX INFO: renamed from: c */
    public static final float m6792c(float f, float f2, float f3) {
        float f4 = f - f2;
        float f5 = f3 - f2;
        float fM7751j = nv4.m7751j(f4 / f5, 0.0f, 1.0f);
        float f6 = f - f3;
        return ov6.m8198z(fM7751j, fM7751j, 2.5f - (3.0f * fM7751j), f5 * fM7751j * fM7751j * fM7751j * fM7751j) + (f6 >= 0.0f ? f6 : 0.0f);
    }

    /* JADX INFO: renamed from: a */
    public final uf2 m6793a(float f) {
        Object objPrevious;
        ArrayList arrayList = this.f19665c;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (f < ((uf2) objPrevious).f35595b);
        uf2 uf2Var = (uf2) objPrevious;
        return uf2Var == null ? (uf2) xb1.m12058i0(arrayList) : uf2Var;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6794b() {
        return this.f19663a.f28702c != null;
    }

    /* JADX INFO: renamed from: d */
    public final float m6795d(uf2 uf2Var) {
        float f;
        uf2Var.getClass();
        float f2 = uf2Var.f35595b;
        int iOrdinal = uf2Var.f35594a.ordinal();
        if (iOrdinal == 0) {
            f = 9300.0f;
        } else if (iOrdinal == 1) {
            f = this.f19663a.f28700a.f16302k.f508d;
        } else if (iOrdinal == 2) {
            f = 7200.0f;
        } else if (iOrdinal == 3) {
            f = 7000.0f;
        } else if (iOrdinal == 4) {
            f = 9500.0f;
        } else {
            if (iOrdinal != 5) {
                fr2.m3615n();
                return 0.0f;
            }
            f = 7500.0f;
        }
        return f2 + f;
    }

    /* JADX INFO: renamed from: e */
    public final float m6796e(float f) {
        if (f < this.f19664b) {
            return f;
        }
        uf2 uf2VarM6793a = m6793a(f);
        if (uf2VarM6793a.f35594a != lf2.f19669j) {
            return m6795d(uf2VarM6793a);
        }
        float f2 = uf2VarM6793a.f35595b;
        ac5 ac5Var = this.f19663a.f28700a.f16302k;
        float f3 = f - f2;
        return f2 + (f3 >= 15400.0f - ac5Var.f506b ? ac5Var.f508d : (ac5Var.m227c(f3) * 1150.0f) + 1400.0f + 300.0f);
    }
}
