package p000;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: ee */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0166ee implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7564i;

    /* JADX INFO: renamed from: j */
    public final Object f7565j;

    /* JADX INFO: renamed from: k */
    public final Object f7566k;

    /* JADX INFO: renamed from: l */
    public final Object f7567l;

    public C0166ee(fx2 fx2Var, qo1 qo1Var) {
        this.f7564i = (byte) 14;
        this.f7565j = qo1Var;
        this.f7566k = x11.m11776M(qo1Var);
        this.f7567l = new m98(fx2Var, null, (byte) 16);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:131:0x0246  */
    /* JADX WARN: Code duplicated, block: B:19:0x0063  */
    /* JADX WARN: Code duplicated, block: B:217:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:304:0x053b  */
    /* JADX WARN: Code duplicated, block: B:306:0x053e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:308:0x0542  */
    /* JADX WARN: Code duplicated, block: B:310:0x0545  */
    /* JADX WARN: Code duplicated, block: B:311:0x0547  */
    /* JADX WARN: Code duplicated, block: B:314:0x054e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:322:0x0565  */
    /* JADX WARN: Code duplicated, block: B:324:0x056a  */
    /* JADX WARN: Code duplicated, block: B:326:0x0575  */
    /* JADX WARN: Code duplicated, block: B:328:0x057f  */
    /* JADX WARN: Code duplicated, block: B:332:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:340:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:360:0x061d  */
    /* JADX WARN: Code duplicated, block: B:394:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:412:0x074a  */
    /* JADX WARN: Code duplicated, block: B:438:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:441:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0102  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22, types: [java.lang.String, t07] */
    /* JADX WARN: Type inference failed for: r15v23 */
    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) throws Throwable {
        C0130de c0130de;
        C0351jg c0351jg;
        g60 g60Var;
        ca2 ca2Var;
        ck7 ck7Var;
        long j;
        v86 v86Var;
        v86 v86Var2;
        boolean z;
        float f;
        float fMin;
        float fM7751j;
        Long lValueOf;
        ?? r15;
        mg8 mg8Var;
        q86 q86Var;
        int i;
        v86 v86Var3;
        List listM9055G;
        ck7 ck7Var2;
        vx2 vx2Var;
        yx2 yx2Var;
        boolean z2;
        cq6 cq6Var;
        Object obj2 = obj;
        byte b = this.f7564i;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f7567l;
        Object obj4 = this.f7566k;
        Object obj5 = this.f7565j;
        switch (b) {
            case 0:
                if (nn1Var instanceof C0130de) {
                    c0130de = (C0130de) nn1Var;
                    int i2 = c0130de.f5929m;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c0130de.f5929m = i2 - Integer.MIN_VALUE;
                    } else {
                        c0130de = new C0130de(this, nn1Var);
                    }
                } else {
                    c0130de = new C0130de(this, nn1Var);
                }
                Object obj6 = c0130de.f5928l;
                int i3 = c0130de.f5929m;
                if (i3 == 0) {
                    yy4.m12769w(obj6);
                    sa6 sa6Var = (sa6) obj2;
                    int i4 = AbstractC0498ne.f23709c;
                    k59 k59VarM5872t = jt4.m5872t(((C0943ze) ((ef5) obj3).getValue()).f43205c, sa6Var, (k96) obj4);
                    c0130de.f5929m = 1;
                    if (((fx2) obj5).mo104j(k59VarM5872t, c0130de) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (i3 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj6);
                }
                return dc9Var;
            case 1:
                ck7 ck7Var3 = (ck7) obj5;
                if (nn1Var instanceof C0351jg) {
                    c0351jg = (C0351jg) nn1Var;
                    int i5 = c0351jg.f16180o;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        c0351jg.f16180o = i5 - Integer.MIN_VALUE;
                    } else {
                        c0351jg = new C0351jg(this, nn1Var);
                    }
                } else {
                    c0351jg = new C0351jg(this, nn1Var);
                }
                Object obj7 = c0351jg.f16178m;
                int i6 = c0351jg.f16180o;
                if (i6 == 0) {
                    yy4.m12769w(obj7);
                    p34 p34Var = (p34) ck7Var3.f4584i;
                    if (p34Var != null) {
                        p34Var.mo895i(new C0168eg());
                        c0351jg.f16177l = obj2;
                        c0351jg.f16180o = 1;
                        if (p34Var.mo906t(c0351jg) == ap1Var) {
                            return ap1Var;
                        }
                    }
                } else {
                    if (i6 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = c0351jg.f16177l;
                    yy4.m12769w(obj7);
                }
                zo1 zo1Var = (zo1) obj4;
                ck7Var3.f4584i = e65.m2776G(zo1Var, null, cp1.f4897l, new C0594q((m83) obj3, obj2, zo1Var, null, (byte) 5), 1);
                return dc9Var;
            case 2:
                b89 b89Var = (b89) obj4;
                ((x47) obj5).setValue(Boolean.valueOf(((Boolean) obj2).booleanValue() ? ((Boolean) ((m83) ((ef5) obj3).getValue()).mo5o(b89Var.f2274a.mo5295h1(), b89Var.f2277d.getValue())).booleanValue() : false));
                return dc9Var;
            case 3:
                i10 i10Var = (i10) obj2;
                String str = (String) obj5;
                if (i10Var instanceof g10) {
                    g10 g10Var = (g10) i10Var;
                    String str2 = g10Var.f10338c;
                    if (z14.m12812k(str2, str)) {
                        ((o83) obj4).mo272m(g10Var.f10336a, new Integer(g10Var.f10337b), str2, g10Var.f10339d);
                    }
                } else {
                    if (!(i10Var instanceof h10)) {
                        fr2.m3615n();
                        return null;
                    }
                    h10 h10Var = (h10) i10Var;
                    String str3 = h10Var.f12016b;
                    if (z14.m12812k(str3, str)) {
                        ((n83) obj3).mo25g(h10Var.f12015a, new Integer(0), str3);
                    }
                }
                return dc9Var;
            case 4:
                if (nn1Var instanceof g60) {
                    g60Var = (g60) nn1Var;
                    int i7 = g60Var.f10582m;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        g60Var.f10582m = i7 - Integer.MIN_VALUE;
                    } else {
                        g60Var = new g60(this, nn1Var);
                    }
                } else {
                    g60Var = new g60(this, nn1Var);
                }
                Object obj8 = g60Var.f10581l;
                int i8 = g60Var.f10582m;
                if (i8 == 0) {
                    yy4.m12769w(obj8);
                    k59 k59VarM5872t2 = jt4.m5872t((List) obj4, (sa6) obj2, (n96) obj3);
                    g60Var.f10582m = 1;
                    if (((fx2) obj5).mo104j(k59VarM5872t2, g60Var) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (i8 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj8);
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ck7 ck7Var4 = (ck7) obj3;
                da2 da2Var = (da2) obj4;
                if (nn1Var instanceof ca2) {
                    ca2Var = (ca2) nn1Var;
                    int i9 = ca2Var.f3963n;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        ca2Var.f3963n = i9 - Integer.MIN_VALUE;
                    } else {
                        ca2Var = new ca2(this, nn1Var);
                    }
                } else {
                    ca2Var = new ca2(this, nn1Var);
                }
                Object obj9 = ca2Var.f3961l;
                int i10 = ca2Var.f3963n;
                if (i10 == 0) {
                    yy4.m12769w(obj9);
                    Object objMo37c = da2Var.f5762j.mo37c(obj2);
                    Object obj10 = ck7Var4.f4584i;
                    if (obj10 == vv6.f37618A || !((Boolean) da2Var.f5763k.mo5o(obj10, objMo37c)).booleanValue()) {
                        ck7Var4.f4584i = objMo37c;
                        ca2Var.f3963n = 1;
                        if (((fx2) obj5).mo104j(obj2, ca2Var) == ap1Var) {
                            return ap1Var;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj9);
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                jf2 jf2Var = (jf2) obj2;
                ck7 ck7Var5 = (ck7) obj3;
                ak7 ak7Var = (ak7) obj4;
                gi2 gi2Var = (gi2) obj5;
                boolean z3 = gi2Var.f11148l;
                wh2 wh2Var = gi2Var.f11138b;
                ci2 ci2Var = gi2Var.f11141e;
                LinkedHashMap linkedHashMap = gi2Var.f11144h;
                List list = gi2Var.f11142f;
                if (z3 || !((Boolean) gi2Var.f11137a.f6240b.mo37c(gi2Var.f11139c)).booleanValue()) {
                    return dc9Var;
                }
                long j2 = jf2Var.f16153a;
                long j3 = jf2Var.f16155c;
                int iNextIndex = -1;
                if (j2 < ci2Var.f4335c) {
                    ListIterator listIterator = list.listIterator(list.size());
                    while (listIterator.hasPrevious()) {
                        if (((bh2) listIterator.previous()).f2642b <= j2) {
                            iNextIndex = listIterator.nextIndex();
                        }
                    }
                }
                Long l = gi2Var.f11146j;
                boolean z4 = (l == null || l.longValue() == j3) ? false : true;
                gi2Var.f11146j = new Long(j3);
                bh2 bh2Var = (bh2) xb1.m12061l0(iNextIndex, list);
                if (z4 || !z14.m12812k(gi2Var.f11145i, bh2Var)) {
                    gi2Var.f11152p = 0L;
                }
                bh2 bh2Var2 = gi2Var.f11145i;
                boolean z5 = jf2Var.f16154b;
                boolean z6 = jf2Var.f16156d;
                boolean z7 = z4;
                float fM7751j2 = nv4.m7751j(j2 / 800.0f, 0.0f, 1.0f);
                long j4 = ci2Var.f4335c;
                float f2 = j4 - j2;
                long j5 = j4 - ci2Var.f4336d;
                if (j5 < 1) {
                    j5 = 1;
                }
                float fMin2 = Math.min(fM7751j2, nv4.m7751j(f2 / j5, 0.0f, 1.0f));
                bh2 bh2Var3 = gi2Var.f11145i;
                if (!z5) {
                    gi2Var.m4101b();
                }
                if (bh2Var != null) {
                    long j6 = bh2Var.f2642b;
                    long j7 = j2 - j6;
                    ck7Var = ck7Var5;
                    if (bh2Var.equals(bh2Var3)) {
                        long j8 = gi2Var.f11152p;
                        if (j2 >= j8) {
                            fM7751j = 1.0f;
                        } else {
                            long j9 = gi2Var.f11151o;
                            float f3 = (j2 - j9) / (j8 - j9);
                            float f4 = gi2Var.f11153q;
                            fM7751j = f4 + (nv4.m7751j(f3, 0.0f, 1.0f) * (1.0f - f4));
                        }
                        gi2Var.m4103d(fMin2 * fM7751j, z6);
                        if (z7) {
                            ((ai2) wh2Var).m316h(j7);
                            gi2Var.f11154r = false;
                            gi2Var.f11155s = false;
                        }
                        if (z5) {
                            if (gi2Var.f11147k) {
                                ai2 ai2Var = (ai2) wh2Var;
                                if (!ai2Var.f834d && !ai2Var.f837g && ai2Var.m313e() && ((Boolean) ai2Var.f841k.f2679d.f32186i.getValue()).booleanValue()) {
                                    v86 v86Var4 = ai2Var.f840j;
                                    if (v86Var4 != null) {
                                        ai2Var.m314f(v86Var4, 2000L);
                                    } else if (ai2Var.f836f != null) {
                                        p86 p86Var = ai2Var.f835e;
                                        if (p86Var != null) {
                                            ((wh5) p86Var).m11522g();
                                        }
                                        ai2Var.f837g = true;
                                    }
                                }
                            }
                            gi2Var.f11147k = false;
                            ai2 ai2Var2 = (ai2) wh2Var;
                            p86 p86Var2 = ai2Var2.f835e;
                            if (p86Var2 == null || (mg8Var = ((wh5) p86Var2).f38750i) == null || (q86Var = (q86) mg8Var.getValue()) == null) {
                                lValueOf = null;
                            } else {
                                if (!ai2Var2.f837g || ai2Var2.f834d || q86Var.f28512a != vo2.f37351k || !q86Var.f28513b || q86Var.f28517f != null) {
                                    q86Var = null;
                                }
                                if (q86Var != null) {
                                    lValueOf = Long.valueOf(q86Var.f28514c);
                                } else {
                                    lValueOf = null;
                                }
                            }
                            if (lValueOf == null) {
                                gi2Var.f11154r = true;
                                if (!ai2Var2.f834d && ai2Var2.m313e() && ai2Var2.f837g) {
                                    if (j7 < 0) {
                                        j7 = 0;
                                    }
                                    v86 v86Var5 = ai2Var2.f840j;
                                    if (v86Var5 != null) {
                                        u86 u86Var = v86Var5.f36768q;
                                        if (u86Var == null) {
                                            r15 = 0;
                                            u86Var = new u86((Long) null, 0L, 7);
                                        } else {
                                            r15 = 0;
                                        }
                                        ai2Var2.f840j = v86.m10976a(v86Var5, r15, r15, u86.m10659a(u86Var, j7), 65535);
                                    } else {
                                        p86 p86Var3 = ai2Var2.f835e;
                                        if (p86Var3 != null) {
                                            wh5 wh5Var = (wh5) p86Var3;
                                            vo2 vo2Var = ((q86) wh5Var.f38750i.getValue()).f28512a;
                                            if (vo2Var != vo2.f37352l && vo2Var != vo2.f37353m && wh5Var.f38746e && !((Boolean) wh5Var.f38753l.getValue()).booleanValue()) {
                                                mg8 mg8Var2 = wh5Var.f38757p;
                                                sh5 sh5Var = new sh5(((Number) wh5Var.f38754m.getValue()).longValue(), j7);
                                                mg8Var2.getClass();
                                                mg8Var2.m7181m(null, sh5Var);
                                                if (wh5Var.f38759r.m7179k(Boolean.FALSE, Boolean.TRUE)) {
                                                    wh5Var.f38764w.mo3253d(new mh5(wh5Var, (byte) 1));
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (gi2Var.f11154r) {
                                gi2Var.f11154r = false;
                                if (!gi2Var.f11155s && j7 - lValueOf.longValue() > 1000) {
                                    gi2Var.f11155s = true;
                                    ai2Var2.m316h(j7);
                                }
                            }
                        }
                    } else {
                        if (z7 || bh2Var3 == null) {
                            list = list;
                            iNextIndex = iNextIndex;
                        } else {
                            list = list;
                            iNextIndex = iNextIndex;
                            long j10 = bh2Var3.f2643c;
                            if (j2 < j10 && j6 <= j2) {
                                j = j10 - j2;
                            }
                            v86Var = (v86) linkedHashMap.get(bh2Var);
                            if (z5 || v86Var == null) {
                                v86Var2 = null;
                                if (v86Var != null || z7) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    f = 0.0f;
                                } else {
                                    f = gi2Var.f11149m;
                                }
                                gi2Var.m4103d(f, z6);
                                if (z && bh2Var3 != null) {
                                    gi2Var.m4104e();
                                }
                            } else {
                                if (bh2Var3 != null && z14.m12812k(bh2Var3.f2641a, bh2Var.f2641a)) {
                                    gi2Var.m4104e();
                                }
                                boolean z8 = gi2Var.f11145i == null && j2 > 0;
                                if (z8) {
                                    fMin = 0.0f;
                                } else {
                                    fMin = j > 0 ? Math.min(gi2Var.f11149m, fMin2) : fMin2;
                                }
                                if (fMin < fMin2) {
                                    gi2Var.f11151o = j2;
                                    gi2Var.f11152p = j2 + (z8 ? 250L : j);
                                    gi2Var.f11153q = fMin / fMin2;
                                }
                                gi2Var.m4103d(fMin, z6);
                                if (z7 && gi2Var.f11145i != null && !gi2Var.f11147k) {
                                    j = 120;
                                }
                                u86 u86Var2 = v86Var.f36768q;
                                v86Var2 = null;
                                ((ai2) wh2Var).m314f(v86.m10976a(v86Var, null, null, u86Var2 != null ? u86.m10659a(u86Var2, j7) : null, 65535), j);
                                gi2Var.f11145i = bh2Var;
                                gi2Var.f11147k = false;
                                gi2Var.f11154r = false;
                                gi2Var.f11155s = false;
                            }
                        }
                        j = 0;
                        v86Var = (v86) linkedHashMap.get(bh2Var);
                        if (z5) {
                            v86Var2 = null;
                            if (v86Var != null) {
                                z = true;
                            } else {
                                z = true;
                            }
                            if (z) {
                                f = 0.0f;
                            } else {
                                f = gi2Var.f11149m;
                            }
                            gi2Var.m4103d(f, z6);
                            if (z) {
                                gi2Var.m4104e();
                            }
                        } else {
                            v86Var2 = null;
                            if (v86Var != null) {
                                z = true;
                            } else {
                                z = true;
                            }
                            if (z) {
                                f = 0.0f;
                            } else {
                                f = gi2Var.f11149m;
                            }
                            gi2Var.m4103d(f, z6);
                            if (z) {
                                gi2Var.m4104e();
                            }
                        }
                    }
                    i = iNextIndex;
                    if (i != ak7Var.f987i && z14.m12812k(bh2Var2, gi2Var.f11145i)) {
                        return dc9Var;
                    }
                    ak7Var.f987i = i;
                    if (i < 0) {
                        listM9055G = wn2.f38991i;
                    } else {
                        v86[] v86VarArr = new v86[2];
                        if (z14.m12812k(gi2Var.f11145i, bh2Var)) {
                            v86Var3 = v86Var2;
                        } else {
                            v86Var3 = (v86) linkedHashMap.get(bh2Var);
                        }
                        v86VarArr[0] = v86Var3;
                        v86VarArr[1] = linkedHashMap.get(xb1.m12061l0(i + 1, list));
                        listM9055G = r00.m9055G(v86VarArr);
                    }
                    ck7Var2 = ck7Var;
                    if (!listM9055G.equals(ck7Var2.f4584i)) {
                        return dc9Var;
                    }
                    ck7Var2.f4584i = listM9055G;
                    ((ai2) wh2Var).m315g(listM9055G);
                    return dc9Var;
                }
                gi2Var.m4103d(0.0f, z6);
                if (bh2Var3 != null) {
                    gi2Var.m4104e();
                }
                ck7Var = ck7Var5;
                v86Var2 = null;
                i = iNextIndex;
                if (i != ak7Var.f987i) {
                }
                ak7Var.f987i = i;
                if (i < 0) {
                    listM9055G = wn2.f38991i;
                } else {
                    v86[] v86VarArr2 = new v86[2];
                    if (z14.m12812k(gi2Var.f11145i, bh2Var)) {
                        v86Var3 = (v86) linkedHashMap.get(bh2Var);
                    } else {
                        v86Var3 = v86Var2;
                    }
                    v86VarArr2[0] = v86Var3;
                    v86VarArr2[1] = linkedHashMap.get(xb1.m12061l0(i + 1, list));
                    listM9055G = r00.m9055G(v86VarArr2);
                }
                ck7Var2 = ck7Var;
                if (!listM9055G.equals(ck7Var2.f4584i)) {
                    return dc9Var;
                }
                ck7Var2.f4584i = listM9055G;
                ((ai2) wh2Var).m315g(listM9055G);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                fx2 fx2Var = (fx2) obj5;
                xj7 xj7Var = (xj7) obj4;
                if (nn1Var instanceof vx2) {
                    vx2Var = (vx2) nn1Var;
                    int i11 = vx2Var.f37755o;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        vx2Var.f37755o = i11 - Integer.MIN_VALUE;
                    } else {
                        vx2Var = new vx2(this, nn1Var);
                    }
                } else {
                    vx2Var = new vx2(this, nn1Var);
                }
                Object objMo5o = vx2Var.f37753m;
                int i12 = vx2Var.f37755o;
                if (i12 != 0) {
                    if (i12 != 1) {
                        if (i12 == 2) {
                            obj2 = vx2Var.f37752l;
                            yy4.m12769w(objMo5o);
                            if (!((Boolean) objMo5o).booleanValue()) {
                                xj7Var.f40405i = true;
                                vx2Var.f37752l = null;
                                vx2Var.f37755o = 3;
                                if (fx2Var.mo104j(obj2, vx2Var) == ap1Var) {
                                    return ap1Var;
                                }
                            }
                        } else if (i12 != 3) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    yy4.m12769w(objMo5o);
                } else {
                    yy4.m12769w(objMo5o);
                    if (xj7Var.f40405i) {
                        vx2Var.f37752l = null;
                        vx2Var.f37755o = 1;
                        if (fx2Var.mo104j(obj2, vx2Var) == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        vx2Var.f37752l = obj2;
                        vx2Var.f37755o = 2;
                        objMo5o = ((m83) obj3).mo5o(obj2, vx2Var);
                        if (objMo5o == ap1Var) {
                            return ap1Var;
                        }
                        if (!((Boolean) objMo5o).booleanValue()) {
                            xj7Var.f40405i = true;
                            vx2Var.f37752l = null;
                            vx2Var.f37755o = 3;
                            if (fx2Var.mo104j(obj2, vx2Var) == ap1Var) {
                                return ap1Var;
                            }
                        }
                    }
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                if (nn1Var instanceof yx2) {
                    yx2Var = (yx2) nn1Var;
                    int i13 = yx2Var.f42492n;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        yx2Var.f42492n = i13 - Integer.MIN_VALUE;
                    } else {
                        yx2Var = new yx2(this, nn1Var);
                    }
                } else {
                    yx2Var = new yx2(this, nn1Var);
                }
                Object obj11 = yx2Var.f42490l;
                int i14 = yx2Var.f42492n;
                if (i14 == 0) {
                    yy4.m12769w(obj11);
                    ak7 ak7Var2 = (ak7) obj4;
                    int i15 = ak7Var2.f987i + 1;
                    ak7Var2.f987i = i15;
                    fx2 fx2Var2 = (fx2) obj5;
                    if (i15 >= 1) {
                        yx2Var.f42492n = 2;
                        AbstractC0021ak.m345n(fx2Var2, obj2, obj3, yx2Var);
                        return ap1Var;
                    }
                    yx2Var.f42492n = 1;
                    if (fx2Var2.mo104j(obj2, yx2Var) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (i14 != 1 && i14 != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj11);
                }
                return dc9Var;
            case 9:
                uh0 uh0Var = (uh0) obj2;
                if (((List) ((ef5) obj3).getValue()).size() > 1) {
                    ((ef5) obj5).setValue(Boolean.TRUE);
                    ((gy5) obj4).m4325i(uh0Var.f35658c);
                }
                return dc9Var;
            case 10:
                jn5 jn5Var = (jn5) obj2;
                if (jn5Var == null) {
                    fr2.m3615n();
                    return null;
                }
                if (((Boolean) ((ef5) obj3).getValue()).booleanValue()) {
                    long j11 = jn5Var.f16473b;
                    id0 id0Var = ((jo5) obj5).f16514b;
                    if (id0Var.m5004m() != null && id0Var.m5005n() == j11) {
                        ((y73) ((ef5) obj4).getValue()).mo37c(jn5Var.f16472a);
                    }
                }
                return dc9Var;
            case 11:
                dd6 dd6Var = (dd6) obj2;
                l86 l86Var = (l86) obj5;
                sa6 sa6Var2 = (sa6) l86Var.f19399y.f32186i.getValue();
                md6 md6Var = (md6) obj4;
                dd6Var.getClass();
                kd6 kd6Var = md6Var.f22083j;
                if (kd6Var == null || !md6Var.m7164w() || !kd6Var.f17682a.equals(dd6Var.mo1115a()) || kd6Var.f17683b != dd6Var.mo1118d() || !z14.m12812k(kd6Var.f17684c, dd6Var.mo1116b()) || kd6Var.f17685d != dd6Var.mo1117c()) {
                    z2 = false;
                } else if (dd6Var instanceof bd6) {
                    if (md6Var.f22088o || md6Var.f22079f.getValue() == null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                } else {
                    if (!(dd6Var instanceof cd6)) {
                        fr2.m3615n();
                        return null;
                    }
                    z2 = md6Var.f22088o;
                }
                if (z2) {
                    j39 j39VarM9709c = sa6Var2.m9709c();
                    if (z14.m12812k(j39VarM9709c != null ? j39VarM9709c.f15651a : null, dd6Var.mo1116b()) && sa6Var2.f32024r == dd6Var.mo1117c()) {
                        if (dd6Var instanceof bd6) {
                            ((w73) ((ef5) obj3).getValue()).mo240b();
                        } else {
                            if (!(dd6Var instanceof cd6)) {
                                fr2.m3615n();
                                return null;
                            }
                            l86Var.m6647n();
                            l86Var.m6654q0(((cd6) dd6Var).f4111d);
                            md6Var.m7163v();
                        }
                    }
                }
                return dc9Var;
            case 12:
                if (nn1Var instanceof cq6) {
                    cq6Var = (cq6) nn1Var;
                    int i16 = cq6Var.f4954m;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        cq6Var.f4954m = i16 - Integer.MIN_VALUE;
                    } else {
                        cq6Var = new cq6(this, nn1Var);
                    }
                } else {
                    cq6Var = new cq6(this, nn1Var);
                }
                Object obj12 = cq6Var.f4953l;
                int i17 = cq6Var.f4954m;
                if (i17 == 0) {
                    yy4.m12769w(obj12);
                    sa6 sa6Var3 = (sa6) obj2;
                    float f5 = hq6.f13223c;
                    k59 k59VarM5872t3 = jt4.m5872t(((fs6) ((ef5) obj3).getValue()).f9924b, sa6Var3, (r96) obj4);
                    cq6Var.f4954m = 1;
                    if (((fx2) obj5).mo104j(k59VarM5872t3, cq6Var) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (i17 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj12);
                }
                return dc9Var;
            case 13:
                mo2 mo2Var = (mo2) obj2;
                ck7 ck7Var6 = (ck7) obj3;
                xj7 xj7Var2 = (xj7) obj4;
                if (xj7Var2.f40405i && z14.m12812k(mo2Var.m7263c(), ck7Var6.f4584i)) {
                    return dc9Var;
                }
                xj7Var2.f40405i = true;
                ck7Var6.f4584i = mo2Var.m7263c();
                return ((fx2) obj5).mo104j(mo2Var.m7263c(), nn1Var);
            default:
                Object objM13020T = zl5.m13020T((qo1) obj5, obj2, obj4, (m98) obj3, nn1Var);
                return objM13020T == ap1Var ? objM13020T : dc9Var;
        }
    }

    public C0166ee(jo5 jo5Var, ef5 ef5Var, ef5 ef5Var2) {
        this.f7564i = (byte) 10;
        this.f7565j = jo5Var;
        this.f7567l = ef5Var;
        this.f7566k = ef5Var2;
    }

    public /* synthetic */ C0166ee(Serializable serializable, fx2 fx2Var, Object obj, byte b) {
        this.f7564i = b;
        this.f7566k = serializable;
        this.f7565j = fx2Var;
        this.f7567l = obj;
    }

    public /* synthetic */ C0166ee(Object obj, ck7 ck7Var, fx2 fx2Var, byte b) {
        this.f7564i = b;
        this.f7566k = obj;
        this.f7567l = ck7Var;
        this.f7565j = fx2Var;
    }

    public /* synthetic */ C0166ee(Object obj, Object obj2, Object obj3, byte b) {
        this.f7564i = b;
        this.f7565j = obj;
        this.f7566k = obj2;
        this.f7567l = obj3;
    }

    public C0166ee(ef5 ef5Var, ef5 ef5Var2, gy5 gy5Var) {
        this.f7564i = (byte) 9;
        this.f7567l = ef5Var;
        this.f7565j = ef5Var2;
        this.f7566k = gy5Var;
    }
}
