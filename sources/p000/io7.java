package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class io7 {

    /* JADX INFO: renamed from: a */
    public static final go7 f14948a = new go7();

    /* JADX INFO: renamed from: b */
    public static final we2 f14949b = new we2(new gf7(25), (byte) 1);

    /* JADX INFO: renamed from: c */
    public static final ho7 f14950c = ho7.f13129p;

    /* JADX INFO: renamed from: a */
    public static final ArrayList m5231a(ArrayList arrayList, sd7 sd7Var) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Set set = ((po7) obj).f27602a;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (z14.m12812k((sd7) it.next(), sd7Var)) {
                        arrayList2.add(obj);
                        break;
                    }
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            return arrayList2;
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Set set2 = ((po7) obj2).f27602a;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                Iterator it2 = set2.iterator();
                do {
                    if (it2.hasNext()) {
                    }
                } while (((sd7) it2.next()).getClass() != sd7Var.getClass());
            }
            arrayList3.add(obj2);
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0149 A[PHI: r0
  0x0149: PHI (r0v11 java.util.ArrayList) = (r0v10 java.util.ArrayList), (r0v13 java.util.ArrayList), (r0v16 java.util.ArrayList) binds: [B:48:0x00ec, B:63:0x0135, B:67:0x0147] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Iterable, java.util.List] */
    /* JADX INFO: renamed from: b */
    public static final po7 m5232b(do7 do7Var, fo7 fo7Var) {
        sd7 sd7Var;
        do7Var.getClass();
        fo7Var.getClass();
        List listM12040T0 = xb1.m12040T0(do7Var.f6459b);
        rd4 rd4Var = fo7Var.f9727a;
        tx7 tx7Var = fo7Var.f9728b;
        zk7 zk7Var = fo7Var.f9729c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM12040T0) {
            Set set = ((po7) obj).f27602a;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                do {
                    if (it.hasNext()) {
                        sd7Var = (sd7) it.next();
                        if ((sd7Var instanceof rd4) || (sd7Var instanceof tx7)) {
                            break;
                        }
                    }
                } while (!(sd7Var instanceof zk7));
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listM12040T0) {
            Set set2 = ((po7) obj2).f27602a;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    if (z14.m12812k((sd7) it2.next(), rd4Var)) {
                        arrayList2.add(obj2);
                        break;
                    }
                }
            }
        }
        int i = 0;
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList2.get(i2);
                i2++;
                Set set3 = ((po7) obj3).f27602a;
                if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                    Iterator it3 = set3.iterator();
                    while (it3.hasNext()) {
                        if (z14.m12812k((sd7) it3.next(), tx7Var)) {
                            arrayList3.add(obj3);
                            break;
                        }
                    }
                }
            }
            ArrayList arrayListM5231a = m5231a(arrayList3, zk7Var);
            if (arrayListM5231a.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj4 = arrayList2.get(i3);
                    i3++;
                    Set set4 = ((po7) obj4).f27602a;
                    if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                        Iterator it4 = set4.iterator();
                        do {
                            if (it4.hasNext()) {
                            }
                        } while (!(((sd7) it4.next()) instanceof tx7));
                    }
                    arrayList4.add(obj4);
                }
                arrayListM5231a = m5231a(arrayList4, zk7Var);
                if (!arrayListM5231a.isEmpty()) {
                    arrayList = arrayListM5231a;
                } else if (tx7Var.f34833i.length() == 0) {
                    arrayListM5231a = m5231a(arrayList2, zk7Var);
                    if (!arrayListM5231a.isEmpty()) {
                        arrayList = arrayListM5231a;
                    }
                }
            } else {
                arrayList = arrayListM5231a;
            }
        }
        if (arrayList.size() == 1) {
            return (po7) xb1.m12058i0(arrayList);
        }
        ArrayList arrayListM5231a2 = m5231a(arrayList, fo7Var.f9730d);
        if (arrayListM5231a2.size() == 1) {
            return (po7) xb1.m12058i0(arrayListM5231a2);
        }
        short s = fo7Var.f9731e.f13716i;
        ArrayList arrayList5 = new ArrayList();
        cq2 cq2Var = i42.f13715r;
        for (Object obj5 : cq2Var) {
            if (((i42) obj5).f13716i >= s) {
                arrayList5.add(obj5);
            }
        }
        ?? arrayList6 = wn2.f38991i;
        for (i42 i42Var : xb1.m12032L0(arrayList5, new vk4((byte) 15))) {
            ArrayList arrayList7 = new ArrayList();
            int size3 = arrayListM5231a2.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj6 = arrayListM5231a2.get(i4);
                i4++;
                Set set5 = ((po7) obj6).f27602a;
                if (!(set5 instanceof Collection) || !set5.isEmpty()) {
                    Iterator it5 = set5.iterator();
                    while (it5.hasNext()) {
                        if (((sd7) it5.next()) == i42Var) {
                            arrayList7.add(obj6);
                            break;
                        }
                    }
                }
            }
            if (!arrayList7.isEmpty()) {
                arrayList6 = arrayList7;
                break;
            }
            arrayList6 = arrayList7;
        }
        if (arrayList6.isEmpty()) {
            i42 i42Var2 = i42.f13708k;
            ArrayList arrayListM12071v0 = xb1.m12071v0(cq2Var, i42Var2);
            ArrayList arrayList8 = new ArrayList();
            int size4 = arrayListM12071v0.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj7 = arrayListM12071v0.get(i5);
                i5++;
                if (((i42) obj7).f13716i < s) {
                    arrayList8.add(obj7);
                }
            }
            for (i42 i42Var3 : xb1.m12032L0(arrayList8, new vk4((byte) 16))) {
                arrayList6 = new ArrayList();
                int size5 = arrayListM5231a2.size();
                int i6 = 0;
                while (i6 < size5) {
                    Object obj8 = arrayListM5231a2.get(i6);
                    i6++;
                    Set set6 = ((po7) obj8).f27602a;
                    if (!(set6 instanceof Collection) || !set6.isEmpty()) {
                        Iterator it6 = set6.iterator();
                        while (it6.hasNext()) {
                            if (((sd7) it6.next()) == i42Var3) {
                                arrayList6.add(obj8);
                                break;
                            }
                        }
                    }
                }
                if (!arrayList6.isEmpty()) {
                    break;
                }
            }
            if (arrayList6.isEmpty()) {
                arrayList6 = new ArrayList();
                int size6 = arrayListM5231a2.size();
                int i7 = 0;
                while (i7 < size6) {
                    Object obj9 = arrayListM5231a2.get(i7);
                    i7++;
                    Set set7 = ((po7) obj9).f27602a;
                    if (!(set7 instanceof Collection) || !set7.isEmpty()) {
                        Iterator it7 = set7.iterator();
                        do {
                            if (it7.hasNext()) {
                            }
                        } while (!(((sd7) it7.next()) instanceof i42));
                    }
                    arrayList6.add(obj9);
                }
                if (arrayList6.isEmpty()) {
                    arrayList6 = new ArrayList();
                    int size7 = arrayListM5231a2.size();
                    while (i < size7) {
                        Object obj10 = arrayListM5231a2.get(i);
                        i++;
                        Set set8 = ((po7) obj10).f27602a;
                        if (!(set8 instanceof Collection) || !set8.isEmpty()) {
                            Iterator it8 = set8.iterator();
                            while (it8.hasNext()) {
                                if (((sd7) it8.next()) == i42Var2) {
                                    arrayList6.add(obj10);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        ?? r8 = arrayList6;
        if (r8.size() == 1) {
            return (po7) xb1.m12058i0(r8);
        }
        boolean zIsEmpty = r8.isEmpty();
        String str = do7Var.f6458a;
        if (zIsEmpty) {
            b85.m937f(str, "' not found", "Resource with ID='");
            return null;
        }
        throw new IllegalStateException(("Resource with ID='" + str + "' has more than one file: " + xb1.m12066q0(r8, null, null, null, new oa7((byte) 18), 31)).toString());
    }
}
