package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xc6 {

    /* JADX INFO: renamed from: a */
    public final C0585pr f40111a = l14.m6454a(1.0f);

    /* JADX INFO: renamed from: b */
    public long f40112b;

    /* JADX INFO: renamed from: c */
    public final ky5 f40113c;

    public xc6(ox5 ox5Var, Object obj) {
        Object objM13004D;
        if (obj == null || ox5Var == null) {
            objM13004D = wn2.f38991i;
        } else {
            long j = this.f40112b + 1;
            this.f40112b = j;
            objM13004D = zl5.m13004D(new vc6(j, ox5Var, obj, 1.0f, 1.0f, 0.0f, 0.0f));
        }
        this.f40113c = i15.m4847q(objM13004D);
    }

    /* JADX INFO: renamed from: a */
    public final float m12088a(vc6 vc6Var) {
        vc6Var.getClass();
        float f = vc6Var.f36857d;
        return ov6.m8174b(vc6Var.f36858e, f, ((Number) this.f40111a.m8478e()).floatValue(), f);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX INFO: renamed from: b */
    public final Object m12089b(ox5 ox5Var, Object obj, int i, boolean z, int i2, pn1 pn1Var) {
        wc6 wc6Var;
        float f;
        C0585pr c0585pr;
        Object objPrevious;
        vc6 vc6Var;
        float f2;
        Object obj2;
        int i3;
        ox5 ox5Var2;
        ArrayList arrayList;
        int i4 = i;
        boolean z2 = z;
        if (pn1Var instanceof wc6) {
            wc6Var = (wc6) pn1Var;
            int i5 = wc6Var.f38547u;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                wc6Var.f38547u = i5 - Integer.MIN_VALUE;
            } else {
                wc6Var = new wc6(this, pn1Var);
            }
        } else {
            wc6Var = new wc6(this, pn1Var);
        }
        wc6 wc6Var2 = wc6Var;
        Object obj3 = wc6Var2.f38545s;
        int i6 = wc6Var2.f38547u;
        ky5 ky5Var = this.f40113c;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        if (i6 != 0) {
            if (i6 == 1) {
                int i7 = wc6Var2.f38543q;
                z2 = wc6Var2.f38544r;
                int i8 = wc6Var2.f38542p;
                arrayList = wc6Var2.f38541o;
                vc6Var = wc6Var2.f38540n;
                f = 0.18f;
                obj2 = wc6Var2.f38539m;
                ox5 ox5Var3 = wc6Var2.f38538l;
                yy4.m12769w(obj3);
                i3 = i7;
                i4 = i8;
                ox5Var2 = ox5Var3;
                f2 = 0.0f;
            } else {
                if (i6 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj3);
            }
            ky5Var.setValue(zl5.m13004D(vc6.m10999a((vc6) xb1.m12067r0(m12090c()), null, 1.0f, 1.0f, 0.0f, 0.0f, 7)));
            return dc9Var;
        }
        f = 0.18f;
        yy4.m12769w(obj3);
        vc6 vc6Var2 = (vc6) xb1.m12068s0(m12090c());
        if (z14.m12812k(vc6Var2 != null ? vc6Var2.f36855b : null, ox5Var)) {
            return dc9Var;
        }
        if (m12090c().isEmpty()) {
            long j = this.f40112b + 1;
            this.f40112b = j;
            ky5Var.setValue(zl5.m13004D(new vc6(j, ox5Var, obj, 1.0f, 1.0f, 0.0f, 0.0f)));
            return dc9Var;
        }
        List listM12090c = m12090c();
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(listM12090c, 10));
        Iterator it = listM12090c.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c0585pr = this.f40111a;
            if (!zHasNext) {
                break;
            }
            vc6 vc6Var3 = (vc6) it.next();
            float fM12088a = m12088a(vc6Var3);
            float f3 = vc6Var3.f36859f;
            arrayList2.add(vc6.m10999a(vc6Var3, null, fM12088a, 0.0f, ov6.m8174b(vc6Var3.f36860g, f3, ((Number) c0585pr.m8478e()).floatValue(), f3), 0.0f, 87));
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj4 = arrayList2.get(i9);
            i9++;
            if (((vc6) obj4).f36857d > 0.01f) {
                arrayList3.add(obj4);
            }
        }
        ListIterator listIterator = arrayList3.listIterator(arrayList3.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!z14.m12812k(((vc6) objPrevious).f36855b, ox5Var));
        vc6Var = (vc6) objPrevious;
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj5 = arrayList3.get(i10);
            i10++;
            if (!z14.m12812k(((vc6) obj5).f36855b, ox5Var)) {
                arrayList4.add(obj5);
            }
        }
        if (arrayList4.size() > 3) {
            arrayList4 = xb1.m12073x0(zl5.m13004D(xb1.m12058i0(arrayList4)), xb1.m12034N0(2, arrayList4));
        }
        ArrayList arrayList5 = new ArrayList(yb1.m12566V(arrayList4, 10));
        int size3 = arrayList4.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj6 = arrayList4.get(i11);
            i11++;
            vc6 vc6Var4 = (vc6) obj6;
            arrayList5.add(vc6.m10999a(vc6Var4, null, 0.0f, z2 ? 0.0f : vc6Var4.f36857d, 0.0f, z2 ? (-i4) * 0.18f : 0.0f, 47));
        }
        f2 = 0.0f;
        Float f4 = new Float(0.0f);
        wc6Var2.f38538l = ox5Var;
        obj2 = obj;
        wc6Var2.f38539m = obj2;
        wc6Var2.f38540n = vc6Var;
        wc6Var2.f38541o = arrayList5;
        wc6Var2.f38542p = i4;
        wc6Var2.f38544r = z2;
        i3 = i2;
        wc6Var2.f38543q = i3;
        wc6Var2.f38547u = 1;
        if (c0585pr.m8480g(wc6Var2, f4) == ap1Var) {
            return ap1Var;
        }
        ox5Var2 = ox5Var;
        arrayList = arrayList5;
        Object obj7 = obj2;
        long j2 = this.f40112b + 1;
        this.f40112b = j2;
        if (vc6Var != null) {
            f2 = vc6Var.f36857d;
        }
        ky5Var.setValue(xb1.m12074y0(arrayList, new vc6(j2, ox5Var2, obj7, f2, 1.0f, vc6Var != null ? vc6Var.f36859f : i4 * f, 0.0f)));
        Float f5 = new Float(1.0f);
        k99 k99VarM11780Q = x11.m11780Q(i3, 0, cf2.f4164a, 2);
        wc6Var2.f38538l = null;
        wc6Var2.f38539m = null;
        wc6Var2.f38540n = null;
        wc6Var2.f38541o = null;
        wc6Var2.f38542p = i4;
        wc6Var2.f38544r = z2;
        wc6Var2.f38543q = i3;
        wc6Var2.f38547u = 2;
        if (C0585pr.m8474b(this.f40111a, f5, k99VarM11780Q, null, null, wc6Var2, 12) == ap1Var) {
            return ap1Var;
        }
        ky5Var.setValue(zl5.m13004D(vc6.m10999a((vc6) xb1.m12067r0(m12090c()), null, 1.0f, 1.0f, 0.0f, 0.0f, 7)));
        return dc9Var;
    }

    /* JADX INFO: renamed from: c */
    public final List m12090c() {
        return (List) this.f40113c.getValue();
    }
}
