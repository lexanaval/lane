package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w10 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f37919m;

    /* JADX INFO: renamed from: n */
    public boolean f37920n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f37921o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f37922p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f37923q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f37924r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f37925s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w10(y24 y24Var, int i, String str, long j, long j2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f37919m = (byte) 1;
        this.f37925s = y24Var;
        this.f37921o = i;
        this.f37922p = str;
        this.f37923q = j;
        this.f37924r = j2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f37919m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((w10) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f37919m;
        Object obj2 = this.f37925s;
        switch (b) {
            case 0:
                return new w10((x10) obj2, this.f37922p, this.f37921o, this.f37923q, this.f37924r, nn1Var, (byte) 0);
            case 1:
                return new w10((y24) obj2, this.f37921o, this.f37922p, this.f37923q, this.f37924r, nn1Var);
            default:
                return new w10((c39) obj2, this.f37922p, this.f37921o, this.f37923q, this.f37924r, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM1414b;
        Object value;
        Object value2;
        o20 o20Var;
        ArrayList arrayList;
        kx5 kx5Var;
        int i;
        Object objMo25g;
        Object objM76b;
        byte b = this.f37919m;
        qo1 qo1Var = this.f27540j;
        long j = this.f37924r;
        long j2 = this.f37923q;
        String str = this.f37922p;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = this.f37925s;
        int i2 = this.f37921o;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                x10 x10Var = (x10) obj2;
                mg8 mg8Var = x10Var.f39541e;
                boolean z = this.f37920n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        objM1414b = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                c02 c02Var = x10Var.f39538b;
                this.f37920n = true;
                objM1414b = i2 >= 1 ? c02Var.m1414b(str, new C0049b8(c02Var, str, i2, null), this) : c02.m1413a();
                if (objM1414b == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) objM1414b;
                if (x10Var.m11759a(j2) && j == x10Var.f39544h) {
                    if (qq7Var instanceof pq7) {
                        x10Var.f39551o = null;
                        do {
                            value2 = mg8Var.getValue();
                            o20Var = (o20) value2;
                            Iterable iterableM12073x0 = i2 == 1 ? ((kx5) ((pq7) qq7Var).f27693a).f18780a : xb1.m12073x0(o20Var.f24712f, ((kx5) ((pq7) qq7Var).f27693a).f18780a);
                            HashSet hashSet = new HashSet();
                            arrayList = new ArrayList();
                            for (Object obj3 : iterableM12073x0) {
                                if (hashSet.add(((w00) obj3).f37886a)) {
                                    arrayList.add(obj3);
                                }
                            }
                            kx5Var = (kx5) ((pq7) qq7Var).f27693a;
                            i = kx5Var.f18782c;
                        } while (!mg8Var.m7179k(value2, o20.m7795a(o20Var, false, null, null, arrayList, false, true, i < kx5Var.f18784e ? new Integer(i + 1) : null, false, null, false, false, null, null, null, 48671)));
                    } else {
                        if (!(qq7Var instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        x10Var.f39551o = new Integer(i2);
                        do {
                            value = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value, o20.m7795a((o20) value, false, null, null, null, false, false, null, false, null, false, false, null, jd4.m5641b(mc4.f21506U2, new Object[0]), null, 49087)));
                    }
                }
                return dc9Var;
            case 1:
                y24 y24Var = (y24) obj2;
                mg8 mg8Var2 = y24Var.f41202l;
                boolean z2 = this.f37920n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        objMo25g = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                io5 io5Var = y24Var.f41195e;
                Integer num = new Integer(i2);
                this.f37920n = true;
                objMo25g = io5Var.mo25g(num, str, this);
                if (objMo25g == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var2 = (qq7) objMo25g;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (y24Var.m12399a(j2) && j == y24Var.f41206p) {
                    if (qq7Var2 instanceof nq7) {
                        y24Var.m12405g(i2, (uk5) ((nq7) qq7Var2).f24238a);
                    } else {
                        if (!(qq7Var2 instanceof pq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        kx5 kx5Var2 = (kx5) ((pq7) qq7Var2).f27693a;
                        if (kx5Var2.f18782c != i2) {
                            y24Var.m12405g(i2, new rk5("Unexpected friends page"));
                        } else {
                            y24Var.f41207q = i2;
                            List list = i2 == 1 ? wn2.f38991i : ((z24) mg8Var2.getValue()).f42742c;
                            ArrayList arrayListM12073x0 = xb1.m12073x0(list, kx5Var2.f18780a);
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayListM12073x0.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj4 = arrayListM12073x0.get(i3);
                                i3++;
                                if (!nl8.m7654p0(((re9) obj4).f30389g)) {
                                    arrayList2.add(obj4);
                                }
                            }
                            HashSet hashSet2 = new HashSet();
                            ArrayList arrayList3 = new ArrayList();
                            int size2 = arrayList2.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                Object obj5 = arrayList2.get(i4);
                                i4++;
                                if (hashSet2.add(((re9) obj5).f30389g)) {
                                    arrayList3.add(obj5);
                                }
                            }
                            int i5 = arrayList3.size() == list.size() ? y24Var.f41208r + 1 : 0;
                            y24Var.f41208r = i5;
                            boolean z3 = kx5Var2.f18782c < kx5Var2.f18784e && i5 < 2;
                            while (true) {
                                Object value3 = mg8Var2.getValue();
                                ArrayList arrayList4 = arrayList3;
                                if (!mg8Var2.m7179k(value3, z24.m12867b((z24) value3, null, arrayList4, null, null, null, null, null, false, false, z3, false, null, null, null, null, null, null, false, null, null, 4192507))) {
                                    arrayList3 = arrayList4;
                                } else if (((z24) mg8Var2.getValue()).m12869c().isEmpty() && z3) {
                                    y24Var.m12406h(i2 + 1);
                                }
                            }
                        }
                    }
                }
                return dc9Var;
            default:
                c39 c39Var = (c39) obj2;
                mg8 mg8Var3 = c39Var.f3658j;
                boolean z4 = this.f37920n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        objM76b = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                t29 t29Var = c39Var.f3650b;
                String str2 = c39Var.f3666r;
                this.f37920n = true;
                objM76b = ((a29) t29Var).m76b(str, i2, str2, this);
                if (objM76b == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var3 = (qq7) objM76b;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (c39Var.m1545w(j2) && j == c39Var.f3661m) {
                    c39Var.f3669u = null;
                    if (qq7Var3 instanceof pq7) {
                        c39Var.f3664p = i2;
                        kx5 kx5Var3 = (kx5) ((pq7) qq7Var3).f27693a;
                        List list2 = kx5Var3.f18780a;
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            c39Var.f3647Q.remove(((pd4) it.next()).f27138a);
                        }
                        List list3 = ((d39) mg8Var3.getValue()).f5448b;
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj6 : list2) {
                            if (!c39Var.m1546x((pd4) obj6)) {
                                arrayList5.add(obj6);
                            }
                        }
                        ArrayList arrayList6 = new ArrayList(yb1.m12566V(arrayList5, 10));
                        int size3 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj7 = arrayList5.get(i6);
                            i6++;
                            arrayList6.add(c39Var.m1537S((pd4) obj7));
                        }
                        ArrayList arrayListM12073x1 = xb1.m12073x0(list3, arrayList6);
                        ArrayList arrayList7 = new ArrayList();
                        int size4 = arrayListM12073x1.size();
                        int i7 = 0;
                        while (i7 < size4) {
                            Object obj8 = arrayListM12073x1.get(i7);
                            i7++;
                            if (!c39Var.m1546x((pd4) obj8)) {
                                arrayList7.add(obj8);
                            }
                        }
                        HashSet hashSet3 = new HashSet();
                        ArrayList arrayList8 = new ArrayList();
                        int size5 = arrayList7.size();
                        int i8 = 0;
                        while (i8 < size5) {
                            Object obj9 = arrayList7.get(i8);
                            i8++;
                            if (hashSet3.add(((pd4) obj9).f27138a)) {
                                arrayList8.add(obj9);
                            }
                        }
                        mg8Var3.m7181m(null, d39.m2214b((d39) mg8Var3.getValue(), arrayList8, 0L, c39Var.m1527I(arrayList8.size(), kx5Var3.f18781b, list2), false, false, false, null, null, !list2.isEmpty() && i2 < kx5Var3.f18784e, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -587, 15));
                    } else {
                        if (!(qq7Var3 instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        mg8Var3.m7181m(null, d39.m2214b((d39) mg8Var3.getValue(), null, 0L, 0L, false, false, false, null, qp4.m8865x((uk5) ((nq7) qq7Var3).f24238a, jd4.m5641b(mc4.f21889t2, new Object[0])), false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -321, 15));
                    }
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w10(Object obj, String str, int i, long j, long j2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f37919m = b;
        this.f37925s = obj;
        this.f37922p = str;
        this.f37921o = i;
        this.f37923q = j;
        this.f37924r = j2;
    }
}
