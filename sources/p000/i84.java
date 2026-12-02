package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i84 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14061i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ qx7 f14062j;

    public /* synthetic */ i84(qx7 qx7Var, byte b) {
        this.f14061i = b;
        this.f14062j = qx7Var;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:61:0x01be  */
    /* JADX WARN: Code duplicated, block: B:66:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x01b8 A[SYNTHETIC] */
    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        HashSet hashSet;
        ArrayList arrayList;
        dc9 dc9Var;
        byte b = this.f14061i;
        dc9 dc9Var2 = dc9.f5870a;
        ng3 ng3Var = null;
        qx7 qx7Var = this.f14062j;
        switch (b) {
            case 0:
                za4 za4Var = (za4) obj;
                List list = (List) obj2;
                za4Var.getClass();
                list.getClass();
                bj6 bj6Var = (bj6) qx7Var.m9028e(fk7.m3566a(bj6.class), null, null);
                if (!nl8.m7654p0(za4Var.f43073b) && !nl8.m7654p0(za4Var.f43074c) && !list.isEmpty() && list.size() == za4Var.f43083l.f41727b) {
                    if (list.isEmpty()) {
                        hashSet = new HashSet();
                        arrayList = new ArrayList();
                        for (Object obj3 : list) {
                            if (hashSet.add(lq4.m6950j((j39) obj3))) {
                                arrayList.add(obj3);
                            }
                        }
                        if (arrayList.size() == list.size()) {
                            e65.m2776G(bj6Var.f2751o, null, null, new zi6(bj6Var, bj6Var.m1194c(), za4Var, list, null), 3);
                        }
                    } else {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (nl8.m7654p0(((j39) it.next()).f15651a)) {
                            }
                        }
                        hashSet = new HashSet();
                        arrayList = new ArrayList();
                        while (r2.hasNext()) {
                            if (hashSet.add(lq4.m6950j((j39) obj3))) {
                                arrayList.add(obj3);
                            }
                        }
                        if (arrayList.size() == list.size()) {
                            e65.m2776G(bj6Var.f2751o, null, null, new zi6(bj6Var, bj6Var.m1194c(), za4Var, list, null), 3);
                        }
                    }
                }
                return dc9Var2;
            default:
                String str = (String) obj;
                String str2 = (String) obj2;
                fh3 fh3Var = (fh3) qx7Var.m9028e(fk7.m3566a(fh3.class), null, null);
                if (str == null || str2 == null) {
                    dc9Var = dc9Var2;
                    fh3Var.m3509d();
                } else {
                    lg3 lg3VarM3518n = fh3Var.m3518n();
                    if (lg3VarM3518n == null) {
                        dc9Var = dc9Var2;
                    } else {
                        long j = 1;
                        fh3Var.f9438o++;
                        mg8 mg8Var = fh3Var.f9435l;
                        while (true) {
                            Object value = mg8Var.getValue();
                            ng3 ng3Var2 = (ng3) value;
                            if (ng3Var2 == null) {
                                ng3Var2 = new ng3(lg3VarM3518n);
                            } else {
                                if (!z14.m12812k(ng3Var2.f23782a, lg3VarM3518n)) {
                                    ng3Var2 = ng3Var;
                                }
                                if (ng3Var2 == null) {
                                    ng3Var2 = new ng3(lg3VarM3518n);
                                }
                            }
                            ng3 ng3Var3 = ng3Var2;
                            long j2 = ng3Var3.f23789h + j;
                            List list2 = ng3Var3.f23783b;
                            int i = 10;
                            ArrayList arrayList2 = new ArrayList(yb1.m12566V(list2, 10));
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                og3 og3Var = (og3) it2.next();
                                oe9 oe9Var = og3Var.f25343a;
                                List list3 = oe9Var.f25270i;
                                ArrayList arrayList3 = new ArrayList(yb1.m12566V(list3, i));
                                Iterator it3 = list3.iterator();
                                while (it3.hasNext()) {
                                    jh3 jh3Var = (jh3) it3.next();
                                    List list4 = jh3Var.f16239d;
                                    dc9 dc9Var3 = dc9Var2;
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Object obj4 : list4) {
                                        Iterator it4 = it3;
                                        lg3 lg3Var = lg3VarM3518n;
                                        rg3 rg3Var = (rg3) obj4;
                                        Iterator it5 = it2;
                                        if (!z14.m12812k(rg3Var.f30435b, str) || !z14.m12812k(rg3Var.f30434a, str2)) {
                                            arrayList4.add(obj4);
                                        }
                                        it3 = it4;
                                        it2 = it5;
                                        lg3VarM3518n = lg3Var;
                                    }
                                    arrayList3.add(jh3.m5697a(jh3Var, arrayList4, null, 119));
                                    it3 = it3;
                                    dc9Var2 = dc9Var3;
                                    lg3VarM3518n = lg3VarM3518n;
                                }
                                arrayList2.add(new og3(oe9.m8001a(oe9Var, arrayList3, null, 767), og3Var.f25344b, og3Var.f25345c));
                                it2 = it2;
                                dc9Var2 = dc9Var2;
                                lg3VarM3518n = lg3VarM3518n;
                                i = 10;
                            }
                            dc9Var = dc9Var2;
                            lg3 lg3Var2 = lg3VarM3518n;
                            if (!mg8Var.m7179k(value, ng3.m7495a(ng3Var3, arrayList2, null, null, null, true, false, j2, 0L, null, null, 1885))) {
                                dc9Var2 = dc9Var;
                                lg3VarM3518n = lg3Var2;
                                ng3Var = null;
                                j = 1;
                            }
                        }
                    }
                }
                e65.m2776G((zo1) qx7Var.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a), null, null, new r84(qx7Var, null, (byte) 1), 3);
                return dc9Var;
        }
    }
}
