package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bi3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2687i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ yi4 f2688j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f2689k;

    public /* synthetic */ bi3(yi4 yi4Var, ef5 ef5Var, byte b) {
        this.f2687i = b;
        this.f2688j = yi4Var;
        this.f2689k = ef5Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.f2687i;
        boolean z4 = true;
        ef5 ef5Var = this.f2689k;
        yi4 yi4Var = this.f2688j;
        switch (b) {
            case 0:
                return Boolean.valueOf(xi3.m12191m(yi4Var.m12646j(), (vg3) ef5Var.getValue()));
            case 1:
                z24 z24Var = (z24) ef5Var.getValue();
                List list = yi4Var.m12646j().f30566l;
                ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((si4) it.next()).f32354k);
                }
                Set setM12046Y0 = xb1.m12046Y0(arrayList);
                Integer numValueOf = Integer.valueOf(z24Var.f42742c.size());
                List listM12034N0 = xb1.m12034N0(4, z24Var.m12869c());
                if (listM12034N0.isEmpty()) {
                    z = false;
                } else {
                    Iterator it2 = listM12034N0.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = false;
                        } else if (setM12046Y0.contains(((re9) it2.next()).f30389g)) {
                            z = true;
                        }
                    }
                }
                return new d99(numValueOf, Boolean.valueOf(z), Boolean.valueOf(z24Var.f42750k && !z24Var.f42748i && !z24Var.f42749j && z24Var.f42753n == null));
            case 2:
                float f = zn5.f43643d;
                fo5 fo5Var = (fo5) ef5Var.getValue();
                List list2 = yi4Var.m12646j().f30566l;
                ArrayList arrayList2 = new ArrayList(yb1.m12566V(list2, 10));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((si4) it3.next()).f32354k);
                }
                Set setM12046Y1 = xb1.m12046Y0(arrayList2);
                Integer numValueOf2 = Integer.valueOf(fo5Var.f9710b.size());
                List listM12034N1 = xb1.m12034N0(5, fo5Var.f9710b);
                if (listM12034N1.isEmpty()) {
                    z2 = false;
                } else {
                    Iterator it4 = listM12034N1.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (setM12046Y1.contains("notification:" + ((in5) it4.next()).f14903a)) {
                                z2 = true;
                            }
                        } else {
                            z2 = false;
                        }
                    }
                }
                return new d99(numValueOf2, Boolean.valueOf(z2), Boolean.valueOf(fo5Var.f9713e && !fo5Var.f9711c && !fo5Var.f9712d && fo5Var.f9714f == null && fo5Var.f9715g == null));
            case 3:
                return new ox5(Integer.valueOf(((Number) ef5Var.getValue()).intValue()), Integer.valueOf(yi4Var.m12646j().f30569o));
            case 4:
                if (!z14.m12812k((String) ef5Var.getValue(), null)) {
                    ef5Var.setValue(null);
                    d65 d65Var = yi4.f41911y;
                    yi4Var.m12648l(0, 0);
                }
                return dc9.f5870a;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                float f2 = e77.f7283e;
                j77 j77Var = (j77) ef5Var.getValue();
                List list3 = yi4Var.m12646j().f30566l;
                ArrayList arrayList3 = new ArrayList(yb1.m12566V(list3, 10));
                Iterator it5 = list3.iterator();
                while (it5.hasNext()) {
                    arrayList3.add(((si4) it5.next()).f32354k);
                }
                Set setM12046Y2 = xb1.m12046Y0(arrayList3);
                List listM12034N2 = xb1.m12034N0(5, j77Var.f15865b);
                if (listM12034N2.isEmpty()) {
                    z3 = false;
                } else {
                    Iterator it6 = listM12034N2.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            z3 = false;
                        } else if (setM12046Y2.contains("connection:".concat(((w67) it6.next()).f38296a))) {
                            z3 = true;
                        }
                    }
                }
                return new d99(Integer.valueOf(j77Var.f15865b.size()), Boolean.valueOf(z3), Boolean.valueOf(j77Var.f15868e && !j77Var.f15866c && !j77Var.f15867d && j77Var.f15869f == null && j77Var.f15870g == null));
            default:
                int i = um7.f35894d;
                xm7 xm7Var = (xm7) ef5Var.getValue();
                if (!xm7Var.f40616g || xm7Var.f40614e || xm7Var.f40615f || xm7Var.f40621l != null) {
                    z4 = false;
                } else {
                    List list4 = yi4Var.m12646j().f30566l;
                    if (list4.isEmpty()) {
                        z4 = false;
                    } else {
                        Iterator it7 = list4.iterator();
                        while (it7.hasNext()) {
                            Object obj = ((si4) it7.next()).f32354k;
                            String str = obj instanceof String ? (String) obj : null;
                            if (str == null || xm7Var.f40613d.containsKey(str)) {
                            }
                        }
                        z4 = false;
                    }
                }
                return Boolean.valueOf(z4);
        }
    }
}
