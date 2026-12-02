package p000;

import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: p */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0557p extends x83 implements y73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f26543p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0557p(r49 r49Var) {
        super(1, r49Var, r49.class, "open", "open(Ljava/util/List;)V", 0);
        this.f26543p = (byte) 4;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        Object[] objArr;
        String str;
        String str2;
        Object value;
        String str3;
        Object value2;
        String str4;
        List list;
        Object value3;
        w11 w11Var;
        boolean zContains;
        Set set;
        Object value4;
        Object value5;
        byte b = this.f26543p;
        boolean z = false;
        int i = 0;
        int i2 = 0;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f41330j;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                AbstractC0817w abstractC0817w = (AbstractC0817w) obj2;
                he5 he5Var = abstractC0817w.f37875M;
                if (zBooleanValue) {
                    abstractC0817w.m11228y1();
                } else {
                    if (abstractC0817w.f37881y != null) {
                        Object[] objArr2 = he5Var.f12619c;
                        long[] jArr = he5Var.f12617a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i3 = 0;
                            while (true) {
                                long j = jArr[i3];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i4 = 8;
                                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                                    int i6 = 0;
                                    while (i6 < i5) {
                                        if ((j & 255) < 128) {
                                            e65.m2776G(abstractC0817w.m7465b1(), null, null, new C0743u(abstractC0817w, (d37) objArr2[(i3 << 3) + i6], null, (byte) 0), 3);
                                        }
                                        j >>= i4;
                                        i6++;
                                        i4 = i4;
                                        objArr2 = objArr2;
                                    }
                                    objArr = objArr2;
                                    if (i5 == i4) {
                                    }
                                } else {
                                    objArr = objArr2;
                                }
                                if (i3 != length) {
                                    i3++;
                                    objArr2 = objArr;
                                }
                            }
                        }
                        d37 d37Var = abstractC0817w.f37877O;
                        if (d37Var != null) {
                            e65.m2776G(abstractC0817w.m7465b1(), null, null, new C0743u(abstractC0817w, d37Var, null, (byte) 1), 3);
                        }
                    }
                    he5Var.m4484a();
                    abstractC0817w.f37877O = null;
                    abstractC0817w.mo4029z1();
                }
                return dc9Var;
            case 1:
                return Long.valueOf(((C0715t8) obj2).m10099b(((Number) obj).intValue()));
            case 2:
                t06 t06Var = (t06) obj;
                t06Var.getClass();
                C0715t8 c0715t8 = (C0715t8) obj2;
                c0715t8.getClass();
                if ((t06Var instanceof m06) && (((m06) t06Var).f20643a instanceof qh7)) {
                    c0715t8.f33512m.mo3253d(dc9Var);
                } else {
                    c0715t8.m10109l();
                }
                return dc9Var;
            case 3:
                return Long.valueOf(((C0715t8) obj2).m10099b(((Number) obj).intValue()));
            case 4:
                List list2 = (List) obj;
                list2.getClass();
                ((r49) obj2).m9202a(list2);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0798vh) obj2).m11026b((nn1) obj);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                Surface surface = (Surface) obj;
                surface.getClass();
                ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = (ChoreographerFrameCallbackC0539oi) obj2;
                choreographerFrameCallbackC0539oi.m8022h(new C0087ca(choreographerFrameCallbackC0539oi, surface, choreographerFrameCallbackC0539oi.f25428p.f25167g ? 0L : 1L, choreographerFrameCallbackC0539oi.f25421i.getDisplay()));
                choreographerFrameCallbackC0539oi.f25410H = 0L;
                choreographerFrameCallbackC0539oi.m8023i();
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                String str5 = (String) obj;
                str5.getClass();
                return ld0.m6760m((id0) obj2, str5);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                dr1 dr1Var = (dr1) obj;
                dr1Var.getClass();
                C0185ex c0185ex = (C0185ex) obj2;
                Set set2 = C0185ex.f8511g;
                c0185ex.getClass();
                if (C0185ex.f8512h.m12222d(dr1Var.f6548a) && dr1Var.f6550c > ((Number) c0185ex.f8519e.mo240b()).longValue()) {
                    String str6 = dr1Var.f6549b;
                    if (!nl8.m7654p0(str6) && str6.length() <= 8192) {
                        for (int i7 = 0; i7 < str6.length(); i7++) {
                            char cCharAt = str6.charAt(i7);
                            if (cCharAt > ' ' && cCharAt != 127) {
                            }
                        }
                        try {
                            vd9 vd9VarM8844c = qp4.m8844c(str6);
                            if (z14.m12812k(vd9VarM8844c.f36928r, eb9.f7441l) && !nl8.m7654p0(vd9VarM8844c.f36919i) && (((str = vd9VarM8844c.f36923m) == null || str.length() == 0) && ((str2 = vd9VarM8844c.f36924n) == null || str2.length() == 0))) {
                                z = true;
                            }
                        } catch (cb9 | IllegalArgumentException unused) {
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 9:
                String str7 = (String) obj;
                str7.getClass();
                y60 y60Var = (y60) obj2;
                y60Var.getClass();
                x10 x10Var = y60Var.f41399g;
                mg8 mg8Var = x10Var.f39542f.f32186i;
                if (x10Var.m11762d() && ((o20) mg8Var.getValue()).f24716j && !((o20) mg8Var.getValue()).f24718l) {
                    mg8 mg8Var2 = x10Var.f39541e;
                    do {
                        value = mg8Var2.getValue();
                    } while (!mg8Var2.m7179k(value, o20.m7795a((o20) value, false, null, null, null, false, false, null, false, str7, false, false, null, null, null, 31743)));
                }
                return dc9Var;
            case 10:
                List list3 = (List) obj;
                list3.getClass();
                ((r49) obj2).m9202a(list3);
                return dc9Var;
            case 11:
                nh7 nh7Var = (nh7) obj;
                nh7Var.getClass();
                y60 y60Var2 = (y60) obj2;
                y60Var2.getClass();
                ah7 ah7Var = y60Var2.f41397e;
                ah7Var.getClass();
                ah7Var.m303g(new ug7(nh7Var));
                return dc9Var;
            case 12:
                int iIntValue = ((Number) obj).intValue();
                y60 y60Var3 = (y60) obj2;
                mg8 mg8Var3 = y60Var3.f41396d;
                fb4 fb4Var = ((n60) mg8Var3.getValue()).f23308a;
                if (fb4Var != null && (str3 = y60Var3.f41403k) != null) {
                    long j2 = y60Var3.f41405m;
                    List list4 = ((n60) mg8Var3.getValue()).f23309b;
                    if (iIntValue >= 0 && iIntValue < list4.size()) {
                        e65.m2776G(r00.m9066R(y60Var3), null, null, new u60(y60Var3, j2, list4, iIntValue, str3, fb4Var, null), 3);
                    }
                }
                return dc9Var;
            case 13:
                mc5 mc5Var = (mc5) obj;
                mc5Var.getClass();
                ((cb0) obj2).m1655x(mc5Var);
                return dc9Var;
            case 14:
                String str8 = (String) obj;
                str8.getClass();
                return ld0.m6760m((id0) obj2, str8);
            case 15:
                lo0 lo0Var = (lo0) obj;
                lo0Var.getClass();
                un0 un0Var = (un0) obj2;
                un0Var.getClass();
                un0Var.f35913d.m8793j(lo0Var);
                return dc9Var;
            case 16:
                String str9 = (String) obj;
                str9.getClass();
                un0 un0Var2 = (un0) obj2;
                un0Var2.getClass();
                qn0 qn0Var = un0Var2.f35913d;
                qn0Var.getClass();
                mg8 mg8Var4 = qn0Var.f29045l;
                do {
                    value2 = mg8Var4.getValue();
                } while (!mg8Var4.m7179k(value2, rn0.m9332a((rn0) value2, 0L, null, null, null, str9, null, null, false, false, false, false, null, null, null, null, 65503)));
                return dc9Var;
            case 17:
                fu0 fu0Var = (fu0) obj;
                qn0 qn0Var2 = ((un0) obj2).f35913d;
                mg8 mg8Var5 = qn0Var2.f29045l;
                if (((rn0) mg8Var5.getValue()).f30783g != fu0Var) {
                    qn0Var2.f29051r++;
                    xf8 xf8Var = qn0Var2.f29022C;
                    if (xf8Var != null) {
                        xf8Var.mo895i(null);
                    }
                    qn0Var2.f29056w = in0.f14877i;
                    qn0Var2.f29054u = null;
                    qn0Var2.f29058y = null;
                    qn0Var2.m8787d();
                    while (true) {
                        Object value6 = mg8Var5.getValue();
                        fu0 fu0Var2 = fu0Var;
                        if (!mg8Var5.m7179k(value6, rn0.m9332a((rn0) value6, 0L, null, null, wn2.f38991i, null, fu0Var2, null, true, qn0Var2.f29055v == in0.f14879k, false, false, qn0Var2.f29057x, null, null, null, 58543))) {
                            fu0Var = fu0Var2;
                        } else if (qn0Var2.f29049p && qn0Var2.f29048o && qn0Var2.f29035b.f32186i.getValue() != null) {
                            qn0Var2.m8791h(null);
                        }
                    }
                }
                return dc9Var;
            case 18:
                hn0 hn0Var = (hn0) obj;
                hn0Var.getClass();
                un0 un0Var3 = (un0) obj2;
                un0Var3.getClass();
                qn0 qn0Var3 = un0Var3.f35913d;
                qn0Var3.getClass();
                mg8 mg8Var6 = qn0Var3.f29045l;
                if (((rn0) mg8Var6.getValue()).f30784h != hn0Var) {
                    while (true) {
                        Object value7 = mg8Var6.getValue();
                        hn0 hn0Var2 = hn0Var;
                        if (!mg8Var6.m7179k(value7, rn0.m9332a((rn0) value7, 0L, null, null, null, null, null, hn0Var2, false, false, false, false, null, null, null, null, 65407))) {
                            hn0Var = hn0Var2;
                        } else if (hn0Var2 != hn0.f13047i && qn0Var3.f29049p && qn0Var3.f29058y == null && (str4 = qn0Var3.f29054u) != null) {
                            qn0Var3.m8791h(str4);
                        }
                    }
                }
                return dc9Var;
            case 19:
                List list5 = (List) obj;
                list5.getClass();
                un0 un0Var4 = (un0) obj2;
                un0Var4.getClass();
                qn0 qn0Var4 = un0Var4.f35913d;
                LinkedHashMap linkedHashMap = qn0Var4.f29031L;
                mg8 mg8Var7 = qn0Var4.f29045l;
                if (qn0Var4.f29049p && ((rn0) mg8Var7.getValue()).f30777a == null) {
                    List list6 = ((rn0) mg8Var7.getValue()).f30780d;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list6) {
                        if (((kl0) obj3).f18230d > 0) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj4 = arrayList.get(i8);
                        i8++;
                        arrayList2.add(((kl0) obj4).f18227a);
                    }
                    Set setM12046Y0 = xb1.m12046Y0(arrayList2);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj5 : list5) {
                        if (setM12046Y0.contains((String) obj5)) {
                            arrayList3.add(obj5);
                        }
                    }
                    Set setM12046Y1 = xb1.m12046Y0(arrayList3);
                    Set setKeySet = linkedHashMap.keySet();
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj6 : setKeySet) {
                        if (!setM12046Y1.contains((String) obj6)) {
                            arrayList4.add(obj6);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i2 < size2) {
                        Object obj7 = arrayList4.get(i2);
                        i2++;
                        p34 p34Var = (p34) linkedHashMap.remove((String) obj7);
                        if (p34Var != null) {
                            p34Var.mo895i(null);
                        }
                    }
                    Iterator it = setM12046Y1.iterator();
                    while (it.hasNext()) {
                        qn0Var4.m8798o((String) it.next());
                    }
                }
                return dc9Var;
            case 20:
                String str10 = (String) obj;
                str10.getClass();
                zr0 zr0Var = (zr0) obj2;
                zr0Var.getClass();
                if (!str10.equals(((as0) zr0Var.f43795d.getValue()).f1582a)) {
                    zr0Var.m13096b(str10, !nl8.m7654p0(str10));
                }
                return dc9Var;
            case 21:
                String str11 = (String) obj;
                str11.getClass();
                v11 v11Var = (v11) obj2;
                mg8 mg8Var8 = v11Var.f36391h;
                if (!v11Var.f36394k && v11Var.m10866a() && !str11.equals(v11Var.f36388e)) {
                    w11 w11Var2 = (w11) mg8Var8.getValue();
                    if (!w11Var2.f37930e && !w11Var2.f37931f && !w11Var2.f37932g && !w11Var2.f37934i && !w11Var2.f37928c.contains(str11) && ((list = w11Var2.f37926a) == null || !list.isEmpty())) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (z14.m12812k(((jk4) it2.next()).f16351a, str11)) {
                                do {
                                    value3 = mg8Var8.getValue();
                                    w11Var = (w11) value3;
                                    zContains = w11Var.f37927b.contains(str11);
                                    set = w11Var.f37927b;
                                } while (!mg8Var8.m7179k(value3, w11.m11231a(w11Var, null, zContains ? i15.m4845o(set, str11) : i15.m4849s(set, str11), null, null, false, false, false, false, null, 381)));
                            }
                        }
                    }
                }
                return dc9Var;
            case 22:
                return ((l41) obj2).mo3914e((nn1) obj);
            case 23:
                String str12 = (String) obj;
                str12.getClass();
                eq1 eq1Var = (eq1) obj2;
                eq1Var.getClass();
                cq1 cq1Var = eq1Var.f8193b;
                cq1Var.getClass();
                if (cq1Var.m2045a()) {
                    mg8 mg8Var9 = cq1Var.f4938g;
                    do {
                        value4 = mg8Var9.getValue();
                    } while (!mg8Var9.m7179k(value4, dq1.m2444a((dq1) value4, nl8.m7637J0(40, str12), null, null, false, null, false, null, 110)));
                }
                return dc9Var;
            case 24:
                String str13 = (String) obj;
                str13.getClass();
                eq1 eq1Var2 = (eq1) obj2;
                eq1Var2.getClass();
                cq1 cq1Var2 = eq1Var2.f8193b;
                cq1Var2.getClass();
                if (cq1Var2.m2045a()) {
                    mg8 mg8Var10 = cq1Var2.f4938g;
                    do {
                        value5 = mg8Var10.getValue();
                    } while (!mg8Var10.m7179k(value5, dq1.m2444a((dq1) value5, null, nl8.m7637J0(180, str13), null, false, null, false, null, 109)));
                }
                return dc9Var;
            case 25:
                String str14 = (String) obj;
                str14.getClass();
                return ld0.m6760m((id0) obj2, str14);
            case 26:
                String str15 = (String) obj;
                str15.getClass();
                return ld0.m6760m((id0) obj2, str15);
            case 27:
                String str16 = (String) obj;
                str16.getClass();
                return ld0.m6760m((id0) obj2, str16);
            case 28:
                ((d52) obj2).m2231t((String) obj);
                return dc9Var;
            default:
                String str17 = (String) obj;
                str17.getClass();
                x52 x52Var = (x52) obj2;
                x52Var.getClass();
                u52 u52Var = x52Var.f39750b;
                mg8 mg8Var11 = u52Var.f35122l;
                if (u52Var.m10608b()) {
                    ArrayList arrayListM10954b = ((v52) mg8Var11.getValue()).m10954b();
                    if (!arrayListM10954b.isEmpty()) {
                        int size3 = arrayListM10954b.size();
                        while (i < size3) {
                            Object obj8 = arrayListM10954b.get(i);
                            i++;
                            if (z14.m12812k(((n52) obj8).f23252a, str17)) {
                                mg8Var11.m7181m(null, v52.m10953a((v52) mg8Var11.getValue(), null, false, false, null, null, null, false, new j52(str17), 367));
                            }
                        }
                    }
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0557p(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f26543p = b;
    }
}
