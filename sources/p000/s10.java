package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s10 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31409i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f31410j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f31411k;

    public /* synthetic */ s10(Object obj, Object obj2, byte b) {
        this.f31409i = b;
        this.f31410j = obj;
        this.f31411k = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m9529a(int i, nn1 nn1Var) {
        eg8 eg8Var;
        if (nn1Var instanceof eg8) {
            eg8Var = (eg8) nn1Var;
            int i2 = eg8Var.f7658n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eg8Var.f7658n = i2 - Integer.MIN_VALUE;
            } else {
                eg8Var = new eg8(this, nn1Var);
            }
        } else {
            eg8Var = new eg8(this, nn1Var);
        }
        Object obj = eg8Var.f7656l;
        int i3 = eg8Var.f7658n;
        dc9 dc9Var = dc9.f5870a;
        if (i3 != 0) {
            if (i3 == 1) {
                yy4.m12769w(obj);
                return dc9Var;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        if (i > 0) {
            xj7 xj7Var = (xj7) this.f31410j;
            if (!xj7Var.f40405i) {
                xj7Var.f40405i = true;
                fx2 fx2Var = (fx2) this.f31411k;
                eg8Var.f7658n = 1;
                Object objMo104j = fx2Var.mo104j(m88.f21013i, eg8Var);
                ap1 ap1Var = ap1.f1423i;
                if (objMo104j == ap1Var) {
                    return ap1Var;
                }
            }
        }
        return dc9Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: b */
    public final Object m9530b(long j, nn1 nn1Var) {
        z97 z97Var;
        String str;
        j39 j39Var;
        if (nn1Var instanceof z97) {
            z97Var = (z97) nn1Var;
            int i = z97Var.f43051n;
            if ((i & Integer.MIN_VALUE) != 0) {
                z97Var.f43051n = i - Integer.MIN_VALUE;
            } else {
                z97Var = new z97(this, nn1Var);
            }
        } else {
            z97Var = new z97(this, nn1Var);
        }
        Object objM5082f = z97Var.f43049l;
        int i2 = z97Var.f43051n;
        if (i2 == 0) {
            yy4.m12769w(objM5082f);
            ig9 ig9Var = (ig9) this.f31410j;
            z97Var.f43051n = 1;
            objM5082f = ig9Var.m5082f(z97Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM5082f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM5082f);
        }
        C0561p3 c0561p3 = (C0561p3) objM5082f;
        if (c0561p3 != null) {
            qw3 qw3Var = ((ca7) this.f31411k).f3985e;
            qw3Var.getClass();
            mg8 mg8Var = qw3Var.f29441b;
            Object value = mg8Var.getValue();
            r97 r97Var = value instanceof r97 ? (r97) value : null;
            if (r97Var != null) {
                m77 m77Var = r97Var.f30182a;
                if (m77Var.f20981j && z14.m12812k(m77Var.f20972a, c0561p3.f26708c)) {
                    String str2 = c0561p3.f26721p;
                    if (str2 == null || nl8.m7654p0(str2)) {
                        str2 = null;
                    }
                    o97 o97Var = m77Var.f20980i;
                    if (o97Var == null || (j39Var = o97Var.f25029d) == null || (str = j39Var.f15651a) == null || nl8.m7654p0(str)) {
                        str = null;
                    }
                    boolean z = !z14.m12812k(str2, str) || (str2 == null && o97Var != null);
                    if (z) {
                        qw3Var.m8974c();
                    }
                    Object value2 = mg8Var.getValue();
                    r97 r97Var2 = value2 instanceof r97 ? (r97) value2 : null;
                    if (r97Var2 != null) {
                        m77 m77Var2 = r97Var2.f30182a;
                        String str3 = c0561p3.f26706a;
                        long j2 = c0561p3.f26715j;
                        r97 r97VarM9215a = r97.m9215a(r97Var2, m77.m7114a(m77Var2, str3, c0561p3.f26707b, c0561p3.f26709d, c0561p3.f26716k, c0561p3.f26722q, null, z ? null : m77Var2.f20980i, false, j2 > c04.f3512a.mo6876m().m12c(), Long.valueOf(j2), 14017), false, null, false, null, 30);
                        qw3Var.f29462w = r97VarM9215a;
                        mg8Var.m7180l(r97VarM9215a);
                    }
                    if (z && str2 != null) {
                        qw3Var.m8987p();
                    }
                }
            }
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: c */
    public final Object m9531c(t07 t07Var, nn1 nn1Var) {
        w84 w84Var;
        id0 id0Var = (id0) this.f31411k;
        if (nn1Var instanceof w84) {
            w84Var = (w84) nn1Var;
            int i = w84Var.f38352n;
            if ((i & Integer.MIN_VALUE) != 0) {
                w84Var.f38352n = i - Integer.MIN_VALUE;
            } else {
                w84Var = new w84(this, nn1Var);
            }
        } else {
            w84Var = new w84(this, nn1Var);
        }
        Object obj = w84Var.f38350l;
        int i2 = w84Var.f38352n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            rm6 rm6Var = (rm6) this.f31410j;
            String strM5004m = id0Var.m5004m();
            long jM5005n = id0Var.m5005n();
            w84Var.f38352n = 1;
            Object objM9325f = rm6Var.m9325f(strM5004m, jM5005n, w84Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM9325f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:255:0x04d6 A[LOOP:2: B:240:0x0472->B:255:0x04d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:368:0x074f  */
    /* JADX WARN: Code duplicated, block: B:391:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:416:0x080c  */
    /* JADX WARN: Code duplicated, block: B:457:0x04b2 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        C0665rw c0665rw;
        tx2 tx2Var;
        ay2 ay2Var;
        ny2 ny2Var;
        fx2 fx2Var;
        Object value;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        mg8 mg8Var;
        Object value2;
        Integer num;
        Object value3;
        cz4 cz4Var;
        w97 w97VarM11172K;
        Object obj2 = obj;
        byte b = this.f31409i;
        ap1 ap1Var = ap1.f1423i;
        byte b2 = 0;
        byte b3 = 2;
        byte b4 = 1;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f31411k;
        Object obj4 = this.f31410j;
        switch (b) {
            case 0:
                if (((Number) obj2).intValue() >= ((o20) obj4).f24712f.size() - 3) {
                    ((w73) obj3).mo240b();
                }
                return dc9Var;
            case 1:
                if (((cb0) obj4).m1651t((t90) obj2)) {
                    ((w73) ((ef5) obj3).getValue()).mo240b();
                }
                return dc9Var;
            case 2:
                C0665rw c0665rw2 = (C0665rw) obj2;
                b04.m782t(nn1Var.mo914q());
                oa1 oa1Var = ((C0133dh) obj4).f6151a;
                c0665rw2.getClass();
                mg8 mg8Var2 = (mg8) oa1Var.f25077k;
                while (true) {
                    Object value4 = mg8Var2.getValue();
                    C0739tw c0739tw = (C0739tw) value4;
                    if (c0739tw.f34750a != obj3 || z14.m12812k(c0739tw.f34751b, c0665rw2)) {
                        c0665rw = c0665rw2;
                    } else {
                        c0665rw = c0665rw2;
                        c0739tw = new C0739tw(c0739tw.f34750a, c0665rw, c0739tw.f34752c, c0739tw.f34753d + 1);
                    }
                    if (mg8Var2.m7179k(value4, c0739tw)) {
                        oa1Var.m7898O(c0739tw);
                        return dc9Var;
                    }
                    c0665rw2 = c0665rw;
                }
                break;
            case 3:
                if (nn1Var instanceof tx2) {
                    tx2Var = (tx2) nn1Var;
                    int i = tx2Var.f34812n;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        tx2Var.f34812n = i - Integer.MIN_VALUE;
                    } else {
                        tx2Var = new tx2(this, nn1Var);
                    }
                } else {
                    tx2Var = new tx2(this, nn1Var);
                }
                Object obj5 = tx2Var.f34810l;
                int i2 = tx2Var.f34812n;
                if (i2 == 0) {
                    yy4.m12769w(obj5);
                    ak7 ak7Var = (ak7) obj4;
                    int i3 = ak7Var.f987i;
                    if (i3 >= 1) {
                        tx2Var.f34812n = 1;
                        if (((fx2) obj3).mo104j(obj2, tx2Var) == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        ak7Var.f987i = i3 + 1;
                    }
                } else {
                    if (i2 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj5);
                }
                return dc9Var;
            case 4:
                if (nn1Var instanceof ay2) {
                    ay2Var = (ay2) nn1Var;
                    int i4 = ay2Var.f1831m;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        ay2Var.f1831m = i4 - Integer.MIN_VALUE;
                    } else {
                        ay2Var = new ay2(this, nn1Var);
                    }
                } else {
                    ay2Var = new ay2(this, nn1Var);
                }
                Object objMo5o = ay2Var.f1830l;
                int i5 = ay2Var.f1831m;
                if (i5 != 0) {
                    if (i5 == 1) {
                        obj2 = ay2Var.f1833o;
                        yy4.m12769w(objMo5o);
                    } else {
                        if (i5 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(objMo5o);
                    }
                    return dc9Var;
                }
                yy4.m12769w(objMo5o);
                ay2Var.f1833o = obj2;
                ay2Var.f1831m = 1;
                objMo5o = ((C0650rh) obj4).mo5o(obj2, ay2Var);
                if (objMo5o == ap1Var) {
                    return ap1Var;
                }
                if (!((Boolean) objMo5o).booleanValue()) {
                    throw new C0225g(this);
                }
                ay2Var.f1833o = null;
                ay2Var.f1831m = 2;
                if (((fx2) obj3).mo104j(obj2, ay2Var) == ap1Var) {
                    return ap1Var;
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                if (nn1Var instanceof ny2) {
                    ny2Var = (ny2) nn1Var;
                    int i6 = ny2Var.f24553m;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        ny2Var.f24553m = i6 - Integer.MIN_VALUE;
                    } else {
                        ny2Var = new ny2(this, nn1Var);
                    }
                } else {
                    ny2Var = new ny2(this, nn1Var);
                }
                Object obj6 = ny2Var.f24552l;
                int i7 = ny2Var.f24553m;
                if (i7 != 0) {
                    if (i7 == 1) {
                        fx2 fx2Var2 = ny2Var.f24556p;
                        Object obj7 = ny2Var.f24555o;
                        yy4.m12769w(obj6);
                        fx2Var = fx2Var2;
                        obj2 = obj7;
                    } else {
                        if (i7 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj6);
                    }
                    return dc9Var;
                }
                yy4.m12769w(obj6);
                fx2Var = (fx2) obj4;
                ny2Var.f24555o = obj2;
                ny2Var.f24556p = fx2Var;
                ny2Var.f24553m = 1;
                if (((m83) obj3).mo5o(obj2, ny2Var) == ap1Var) {
                    return ap1Var;
                }
                ny2Var.f24555o = null;
                ny2Var.f24556p = null;
                ny2Var.f24553m = 2;
                if (fx2Var.mo104j(obj2, ny2Var) == ap1Var) {
                    return ap1Var;
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                d99 d99Var = (d99) obj2;
                List list = (List) d99Var.f5746i;
                List list2 = (List) d99Var.f5747j;
                List list3 = (List) d99Var.f5748k;
                ((ef5) obj3).setValue(xb1.m12046Y0(list));
                e53 e53Var = (e53) obj4;
                list2.getClass();
                List listM11794p = list3 == null ? x11.m11794p(list, e53Var.f7141k, wn2.f38991i) : x11.m11794p(list, list3, list2);
                Set setM12046Y0 = xb1.m12046Y0(xb1.m12073x0(list, list2));
                Map map = ((z43) e53Var.f7135e.f32186i.getValue()).f42838a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    List list4 = (List) entry.getValue();
                    if (list4 == null || !list4.isEmpty()) {
                        Iterator it = list4.iterator();
                        while (it.hasNext()) {
                            if (setM12046Y0.contains(((c43) it.next()).f3686a)) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                            break;
                        }
                    }
                }
                Set setKeySet = linkedHashMap.keySet();
                if (setKeySet.isEmpty()) {
                    setKeySet = i15.m4855y(1);
                }
                Set set = setKeySet;
                e53Var.f7141k = listM11794p;
                e53Var.f7142l = set;
                if (e53Var.f7140j) {
                    e53Var.f7132b.m10014m(e53Var.f7139i, listM11794p, set);
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                bg7 bg7Var = (bg7) obj2;
                if (bg7Var.f2619a == dg7.f6137j && bg7Var.f2622d.equals(((id0) obj4).f14322p.f32186i.getValue())) {
                    x63 x63Var = ((u73) obj3).f35235g;
                    String str = bg7Var.f2620b;
                    boolean z = bg7Var.f2621c;
                    x63Var.getClass();
                    str.getClass();
                    mg8 mg8Var3 = x63Var.f39809k;
                    j39 j39Var = ((i73) mg8Var3.getValue()).f13937a;
                    if (j39Var != null && z14.m12812k(j39Var.f15651a, str)) {
                        j39 j39VarM9709c = ((sa6) x63Var.f39800b.f32186i.getValue()).m9709c();
                        if (z14.m12812k(j39VarM9709c != null ? mr9.m7310r(j39VarM9709c) : null, mr9.m7310r(j39Var))) {
                            x63Var.f39815q++;
                            do {
                                value = mg8Var3.getValue();
                            } while (!mg8Var3.m7179k(value, i73.m4897a((i73) value, null, null, false, null, false, false, Boolean.valueOf(z), false, false, false, null, null, 0L, false, false, false, null, 131007)));
                        }
                    }
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                nh3 nh3Var = (nh3) obj2;
                mh3 mh3Var = (mh3) obj4;
                int i8 = nh3Var.f23814a;
                int i9 = nh3Var.f23815b;
                boolean z2 = nh3Var.f23816c;
                int i10 = nh3Var.f23817d;
                boolean z3 = nh3Var.f23818e;
                String str2 = nh3Var.f23819f;
                String str3 = nh3Var.f23820g;
                boolean z4 = nh3Var.f23821h;
                boolean z5 = nh3Var.f23822i;
                LinkedHashSet linkedHashSet = (LinkedHashSet) mh3Var.f22238f;
                Integer num2 = (Integer) mh3Var.f22236d;
                boolean zM12812k = z14.m12812k((String) mh3Var.f22237e, str2);
                if (z5 || !zM12812k) {
                    mh3Var.f22237e = str2;
                    mh3Var.f22235c = true;
                    mh3Var.f22234b = 0;
                    linkedHashSet.clear();
                } else if (num2 != null && z2) {
                    if (i8 > num2.intValue() || (i8 == num2.intValue() && i9 > mh3Var.f22233a)) {
                        mh3Var.f22235c = true;
                        mh3Var.f22234b = 0;
                    } else if (i8 < num2.intValue() || (i8 == num2.intValue() && i9 < mh3Var.f22233a)) {
                        mh3Var.f22235c = false;
                    }
                }
                mh3Var.f22236d = Integer.valueOf(i8);
                mh3Var.f22233a = i9;
                if (!z5 && z3 && z4 && i10 <= 6 && mh3Var.f22235c && mh3Var.f22234b < 2 && str3 != null) {
                    if (nl8.m7654p0(str3)) {
                        str3 = null;
                    }
                    if (str3 != null && linkedHashSet.add(str3)) {
                        mh3Var.f22234b++;
                        Set set2 = xi3.f40358b;
                        ((w73) ((ef5) obj3).getValue()).mo240b();
                    }
                }
                return dc9Var;
            case 9:
                C0561p3 c0561p3 = (C0561p3) obj2;
                t07 t07Var = (t07) obj4;
                hu3 hu3Var = (hu3) obj3;
                if (z14.m12812k(t07Var, hu3Var.f13332c.f32186i.getValue()) && z14.m12812k(t07Var, hu3Var.f13339j) && ((xt3) hu3Var.f13335f.getValue()).f40873b != null && c0561p3 != null && c0561p3.f26715j > c04.f3512a.mo6876m().m12c()) {
                    hu3Var.m4709t(null);
                }
                return dc9Var;
            case 10:
                int iIntValue = ((Number) obj2).intValue();
                pv3 pv3Var = (pv3) obj4;
                if (pv3Var.f27929k != null && pv3Var.f27930l < pv3Var.f27928j && !pv3Var.f27931m && pv3Var.f27932n == null && iIntValue >= pv3Var.f27926h.size() - 5) {
                    ((w73) obj3).mo240b();
                }
                return dc9Var;
            case 11:
                return m9531c((t07) obj2, nn1Var);
            case 12:
                C0702sw c0702sw = (C0702sw) obj2;
                long j = c0702sw.f32950b;
                bk7 bk7Var = (bk7) obj4;
                if (j != bk7Var.f2804i) {
                    bk7Var.f2804i = j;
                    C0552ov c0552ov = (C0552ov) obj3;
                    Boolean bool4 = c0702sw.f32949a;
                    mg8 mg8Var4 = c0552ov.f26317o;
                    while (true) {
                        Object value5 = mg8Var4.getValue();
                        mo2 mo2Var = (mo2) value5;
                        long j2 = mo2Var.f22543a + 1;
                        long j3 = mo2Var.f22548f + 1;
                        if (mo2Var.f22545c != null) {
                            bool = Boolean.TRUE;
                        } else {
                            bool = Boolean.FALSE;
                            if (!z14.m12812k(bool4, bool) && !z14.m12812k(mo2Var.f22546d, bool)) {
                                bool2 = null;
                            }
                            bool3 = bool4;
                            if (mg8Var4.m7179k(value5, mo2.m7261b(mo2Var, j2, bool3, null, bool2, false, j3, null, 68))) {
                                mg8Var = c0552ov.f26320r;
                                do {
                                    value2 = mg8Var.getValue();
                                } while (!mg8Var.m7179k(value2, Long.valueOf(((Number) value2).longValue() + 1)));
                                e65.m2776G(c0552ov.f26304b, null, null, new C0177ep(c0552ov, false ? 1 : 0, b4), 3);
                            } else {
                                bool4 = bool3;
                            }
                        }
                        bool2 = bool;
                        bool3 = bool4;
                        if (mg8Var4.m7179k(value5, mo2.m7261b(mo2Var, j2, bool3, null, bool2, false, j3, null, 68))) {
                            mg8Var = c0552ov.f26320r;
                            do {
                                value2 = mg8Var.getValue();
                            } while (!mg8Var.m7179k(value2, Long.valueOf(((Number) value2).longValue() + 1)));
                            e65.m2776G(c0552ov.f26304b, null, null, new C0177ep(c0552ov, false ? 1 : 0, b4), 3);
                        } else {
                            bool4 = bool3;
                        }
                    }
                }
                return dc9Var;
            case 13:
                a14 a14Var = (a14) obj2;
                vo4 vo4Var = (vo4) obj3;
                pe5 pe5Var = (pe5) obj4;
                if ((a14Var instanceof sk3) || (a14Var instanceof fz2) || (a14Var instanceof d37)) {
                    pe5Var.m8393a(a14Var);
                } else if (a14Var instanceof tk3) {
                    pe5Var.m8403k(((tk3) a14Var).f34214a);
                } else if (a14Var instanceof gz2) {
                    pe5Var.m8403k(((gz2) a14Var).f11969a);
                } else if (a14Var instanceof e37) {
                    pe5Var.m8403k(((e37) a14Var).f7079a);
                } else if (a14Var instanceof c37) {
                    pe5Var.m8403k(((c37) a14Var).f3626a);
                }
                Object[] objArr = pe5Var.f27193a;
                int i11 = pe5Var.f27194b;
                int i12 = 0;
                while (b2 < i11) {
                    a14 a14Var2 = (a14) objArr[b2];
                    if (a14Var2 instanceof sk3) {
                        vo4Var.getClass();
                        i12 |= 2;
                    } else if (a14Var2 instanceof fz2) {
                        vo4Var.getClass();
                        i12 |= 1;
                    } else if (a14Var2 instanceof d37) {
                        vo4Var.getClass();
                        i12 |= 4;
                    }
                    b2++;
                }
                vo4Var.f37360b.m4728i(i12);
                return dc9Var;
            case 14:
                yf3 yf3Var = (yf3) obj2;
                jq4 jq4Var = (jq4) obj4;
                LinkedHashSet linkedHashSet2 = jq4Var.f16684a;
                yf3Var.getClass();
                if (yf3Var.f41805g) {
                    linkedHashSet2.clear();
                    jq4Var.f16686c = 2;
                }
                int i13 = yf3Var.f41799a;
                Integer numValueOf = Integer.valueOf(i13);
                int i14 = yf3Var.f41800b;
                ox5 ox5Var = new ox5(numValueOf, Integer.valueOf(i14));
                if (yf3Var.f41801c && (i13 > ((Number) jq4Var.f16685b.f26456i).intValue() || (i13 == ((Number) jq4Var.f16685b.f26456i).intValue() && i14 > ((Number) jq4Var.f16685b.f26457j).intValue()))) {
                    jq4Var.f16686c = 2;
                }
                jq4Var.f16685b = ox5Var;
                String str4 = yf3Var.f41803e;
                if (str4 != null) {
                    String str5 = nl8.m7654p0(str4) ? null : str4;
                    if (str5 != null && yf3Var.f41804f && (num = yf3Var.f41802d) != null && num.intValue() <= 5 && jq4Var.f16686c != 0 && !linkedHashSet2.contains(str5)) {
                        linkedHashSet2.add(str5);
                        jq4Var.f16686c--;
                        o98 o98Var = ar4.f1534c;
                        ((w73) ((ef5) obj3).getValue()).mo240b();
                    }
                }
                return dc9Var;
            case 15:
                ox5 ox5Var2 = (ox5) obj2;
                C0561p3 c0561p4 = (C0561p3) ox5Var2.f26456i;
                wv6 wv6Var = (wv6) ox5Var2.f26457j;
                uz4 uz4Var = (uz4) obj4;
                if (z14.m12812k(uz4Var.f36311c.f14322p.f32186i.getValue(), (t07) obj3)) {
                    mg8 mg8Var5 = uz4Var.f36323o;
                    do {
                        value3 = mg8Var5.getValue();
                        cz4Var = (cz4) value3;
                        if (c0561p4 != null) {
                            w97VarM11172K = vz4.m11172K(c0561p4);
                        } else {
                            w97VarM11172K = cz4Var.f5290a;
                            if (!(w97VarM11172K instanceof s97)) {
                                w97VarM11172K = null;
                            }
                            if (w97VarM11172K == null) {
                                w97VarM11172K = (!wv6Var.f39347d || wv6Var.f39348e == null) ? q97.f28543a : u97.f35311a;
                            }
                        }
                    } while (!mg8Var5.m7179k(value3, cz4.m2181a(cz4Var, w97VarM11172K, z14.m12812k(wv6Var.f39348e, qk5.f28926i), null, 0L, null, 28)));
                }
                return dc9Var;
            case 16:
                xf8 xf8Var = ((jq5) obj4).f16687a;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                hq5 hq5Var = (hq5) obj3;
                if (!hq5Var.f13215j && !z14.m12812k(hq5Var.m4659b(), hq5Var.f13213h) && hq5Var.m4664g() && hq5Var.f13214i) {
                    hq5Var.m4662e(true);
                }
                return dc9Var;
            case 17:
                long jLongValue = ((Number) obj2).longValue();
                l86 l86Var = (l86) obj3;
                bk7 bk7Var2 = (bk7) obj4;
                if (jLongValue != bk7Var2.f2804i) {
                    bk7Var2.f2804i = jLongValue;
                    l86Var.m6666x();
                    l86Var.f19350Z.clear();
                    l86Var.m6622U();
                }
                return dc9Var;
            case 18:
                C0561p3 c0561p5 = (C0561p3) obj2;
                md6 md6Var = (md6) obj4;
                kd6 kd6Var = md6Var.f22083j;
                if (kd6Var == null) {
                    return dc9Var;
                }
                t07 t07Var2 = (t07) obj3;
                if (!kd6Var.f17682a.equals(t07Var2) || !z14.m12812k(t07Var2, md6Var.f22076c.f32186i.getValue())) {
                    kd6Var = null;
                }
                if (kd6Var == null || md6Var.f22079f.getValue() == null || c0561p5 == null || c0561p5.f26715j <= c04.f3512a.mo6876m().m12c()) {
                    return dc9Var;
                }
                md6Var.f22085l++;
                xf8 xf8Var2 = md6Var.f22086m;
                if (xf8Var2 != null) {
                    xf8Var2.mo895i(null);
                }
                md6Var.f22086m = null;
                return md6Var.m7161t(kd6Var, nn1Var);
            case 19:
                zo1 zo1Var = (zo1) obj3;
                a14 a14Var3 = (a14) obj2;
                i37 i37Var = (i37) obj4;
                Object objM12822v = z14.m12822v(i37Var, qc4.f28609c);
                LinkedHashSet linkedHashSet3 = i37Var.f13691A;
                EnumC0218ft enumC0218ft = (EnumC0218ft) objM12822v;
                nn1 nn1Var2 = null;
                if (a14Var3 instanceof d37) {
                    linkedHashSet3.add(a14Var3);
                    i37Var.f13696z = ((d37) a14Var3).f5435a;
                    xf8 xf8Var3 = i37Var.f13692B;
                    if (xf8Var3 != null) {
                        xf8Var3.mo895i(null);
                    }
                    i37Var.f13692B = e65.m2776G(zo1Var, null, null, new h37(i37Var, enumC0218ft, nn1Var2, b2), 3);
                } else if (a14Var3 instanceof e37) {
                    if (linkedHashSet3.remove(((e37) a14Var3).f7079a) && linkedHashSet3.isEmpty()) {
                        i37Var.f13692B = e65.m2776G(zo1Var, null, null, new C0177ep(i37Var.f13692B, i37Var, enumC0218ft, nn1Var2, (byte) 18), 3);
                    }
                } else if ((a14Var3 instanceof c37) && linkedHashSet3.remove(((c37) a14Var3).f3626a) && linkedHashSet3.isEmpty()) {
                    xf8 xf8Var4 = i37Var.f13692B;
                    if (xf8Var4 != null) {
                        xf8Var4.mo895i(null);
                    }
                    i37Var.f13692B = e65.m2776G(zo1Var, null, null, new h37(i37Var, enumC0218ft, nn1Var2, b4), 3);
                }
                return dc9Var;
            case 20:
                return m9530b(((Number) obj2).longValue(), nn1Var);
            case 21:
                a14 a14Var4 = (a14) obj2;
                C0361jp c0361jp = (C0361jp) obj4;
                if (!(a14Var4 instanceof f37)) {
                    zo1 zo1Var2 = (zo1) obj3;
                    C0917yp c0917yp = c0361jp.f16563B;
                    float f = 0.0f;
                    if (c0917yp == null) {
                        boolean z6 = c0361jp.f16571x;
                        v32 v32Var = c0361jp.f16562A;
                        c0917yp = new C0917yp();
                        c0917yp.f42170a = z6;
                        c0917yp.f42171b = v32Var;
                        c0917yp.f42172c = l14.m6454a(0.0f);
                        c0917yp.f42173d = new ArrayList();
                        x11.m11768C(c0361jp);
                        c0361jp.f16563B = c0917yp;
                    }
                    ArrayList arrayList = (ArrayList) c0917yp.f42173d;
                    if (a14Var4 instanceof sk3) {
                        arrayList.add(a14Var4);
                    } else if (a14Var4 instanceof tk3) {
                        arrayList.remove(((tk3) a14Var4).f34214a);
                    } else if (a14Var4 instanceof fz2) {
                        arrayList.add(a14Var4);
                    } else if (a14Var4 instanceof gz2) {
                        arrayList.remove(((gz2) a14Var4).f11969a);
                    } else if (a14Var4 instanceof vc2) {
                        arrayList.add(a14Var4);
                    } else if (a14Var4 instanceof wc2) {
                        arrayList.remove(((wc2) a14Var4).f38508a);
                    } else if (a14Var4 instanceof uc2) {
                        arrayList.remove(((uc2) a14Var4).f35409a);
                    }
                    a14 a14Var5 = (a14) xb1.m12068s0(arrayList);
                    if (!z14.m12812k((a14) c0917yp.f42174e, a14Var5)) {
                        if (a14Var5 != null) {
                            ((v32) c0917yp.f42171b).mo240b();
                            boolean z7 = a14Var5 instanceof sk3;
                            if (z7) {
                                f = 0.08f;
                            } else if (a14Var5 instanceof fz2) {
                                f = 0.1f;
                            } else if (a14Var5 instanceof vc2) {
                                f = 0.16f;
                            }
                            k99 k99Var = rr7.f31059a;
                            if (!z7 && ((a14Var5 instanceof fz2) || (a14Var5 instanceof vc2))) {
                                k99Var = new k99(45, 0, cf2.f4166c);
                            }
                            e65.m2776G(zo1Var2, null, null, new og8(c0917yp, f, k99Var, null), 3);
                        } else {
                            a14 a14Var6 = (a14) c0917yp.f42174e;
                            k99 k99Var2 = rr7.f31059a;
                            if (!(a14Var6 instanceof sk3) && !(a14Var6 instanceof fz2) && (a14Var6 instanceof vc2)) {
                                k99Var2 = new k99(150, 0, cf2.f4166c);
                            }
                            e65.m2776G(zo1Var2, null, null, new m98(c0917yp, k99Var2, false ? 1 : 0, b3), 3);
                        }
                        c0917yp.f42174e = a14Var5;
                    }
                } else if (c0361jp.f16566E) {
                    c0361jp.m5822n1((f37) a14Var4);
                } else {
                    c0361jp.f16567F.m8393a(a14Var4);
                }
                return dc9Var;
            case 22:
                return m9529a(((Number) obj2).intValue(), nn1Var);
            case 23:
                nq5 nq5Var = (nq5) obj2;
                long j4 = nq5Var.f24231a;
                mu8 mu8Var = (mu8) obj4;
                C0585pr c0585pr = mu8Var.f22801D;
                if ((((nq5) c0585pr.m8478e()).f24231a & 9223372034707292159L) == 9205357640488583168L || (9223372034707292159L & j4) == 9205357640488583168L || Float.intBitsToFloat((int) (((nq5) c0585pr.m8478e()).f24231a & 4294967295L)) == Float.intBitsToFloat((int) (4294967295L & j4))) {
                    Object objM8480g = c0585pr.m8480g(nn1Var, nq5Var);
                    return objM8480g == ap1Var ? objM8480g : dc9Var;
                }
                e65.m2776G((zo1) obj3, null, null, new C0121d5(mu8Var, j4, null, (byte) 9), 3);
                return dc9Var;
            default:
                a14 a14Var7 = (a14) obj2;
                ak7 ak7Var2 = (ak7) obj4;
                if (a14Var7 instanceof d37) {
                    ak7Var2.f987i++;
                } else if ((a14Var7 instanceof e37) || (a14Var7 instanceof c37)) {
                    ak7Var2.f987i--;
                }
                boolean z8 = ak7Var2.f987i > 0;
                my8 my8Var = (my8) obj3;
                if (my8Var.f23018z != z8) {
                    my8Var.f23018z = z8;
                    yb4.m12594x(my8Var);
                }
                return dc9Var;
        }
    }
}
