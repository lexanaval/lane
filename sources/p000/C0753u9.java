package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: u9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0753u9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35292i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f35293j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f35294k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f35295l;

    public /* synthetic */ C0753u9(boolean z, w73 w73Var, w73 w73Var2, y73 y73Var) {
        this.f35292i = (byte) 14;
        this.f35294k = z;
        this.f35295l = w73Var;
        this.f35293j = y73Var;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0303  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        bi5 bi5VarM5113f;
        qi5 qi5Var;
        uk5 uk5Var;
        uk5 uk5Var2;
        Long l;
        se6 se6Var;
        Object value;
        byte b = this.f35292i;
        final byte b2 = 3;
        final byte b3 = 0;
        dc9 dc9Var = dc9.f5870a;
        final byte b4 = 1;
        boolean z = this.f35294k;
        Object obj2 = this.f35293j;
        Object obj3 = this.f35295l;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj3;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                mi4Var.m7191T(arrayList.size(), new C0236ga(new C0856x1((byte) 13), arrayList, (byte) 0), new C0273ha(arrayList, (byte) 0), new bh1(802480018, true, new y30(arrayList, z, (y73) obj2, (byte) 2)));
                return dc9Var;
            case 1:
                List list = (List) obj3;
                mi4 mi4Var2 = (mi4) obj;
                mi4Var2.getClass();
                mi4Var2.m7191T(list.size(), new C0236ga(new C0938z9((byte) 21), list, (byte) 10), new C0791va(list, (byte) 6), new bh1(2039820996, true, new y30(list, (y73) obj2, z)));
                return dc9Var;
            case 2:
                bz0 bz0Var = (bz0) obj3;
                w73 w73Var = (w73) obj2;
                w73 w73Var2 = (w73) obj;
                w73Var2.getClass();
                if (z) {
                    bz0Var.m1383c(true, new C0311ib(w73Var, w73Var2, (byte) 1));
                }
                return dc9Var;
            case 3:
                bi5 bi5Var = (bi5) obj3;
                i82 i82Var = new jn4() { // from class: i82

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ boolean f14058i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ de8 f14059j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ bi5 f14060k;

                    public /* synthetic */ i82() {
                        z = z;
                        de8Var = de8Var;
                        bi5Var = bi5Var;
                    }

                    @Override // p000.jn4
                    /* JADX INFO: renamed from: i */
                    public final void mo1224i(mn4 mn4Var, dn4 dn4Var) {
                        boolean z2 = z;
                        de8 de8Var = de8Var;
                        bi5 bi5Var2 = bi5Var;
                        if (z2 && !de8Var.contains(bi5Var2)) {
                            de8Var.add(bi5Var2);
                        }
                        if (dn4Var == dn4.ON_START && !de8Var.contains(bi5Var2)) {
                            de8Var.add(bi5Var2);
                        }
                        if (dn4Var == dn4.ON_STOP) {
                            de8Var.remove(bi5Var2);
                        }
                    }
                };
                bi5Var.f2697p.f7762j.m8800a(i82Var);
                return new f90(bi5Var, i82Var, (byte) 3);
            case 4:
                sn4 sn4Var = (sn4) obj;
                sn4Var.getClass();
                return new qi3(sn4Var, z, (yi4) obj3, (ef5) obj2);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                xi5 xi5Var = (xi5) obj3;
                el2 el2Var = (el2) obj2;
                sn4 sn4Var2 = (sn4) obj;
                sn4Var2.getClass();
                if (z && (bi5VarM5113f = xi5Var.f40371b.m5113f()) != null && (qi5Var = bi5VarM5113f.f2691j) != null) {
                    int i = qi5.f28866m;
                    if (s85.m9673t(qi5Var, fk7.m3566a(ai3.class))) {
                        el2Var.m2992D();
                        wk2 wk2Var = (wk2) el2Var.f7925l.f32186i.getValue();
                        if (wk2Var.f38866g != null) {
                            mg8 mg8Var = el2Var.f7924k;
                            wk2 wk2VarM11574a = wk2.m11574a(wk2Var, null, 63);
                            mg8Var.getClass();
                            mg8Var.m7181m(null, wk2VarM11574a);
                        }
                        el2Var.f7935v = true;
                        if (((Boolean) el2Var.f7922i.mo240b()).booleanValue()) {
                            xg1 xg1Var = el2Var.f7936w;
                            if (xg1Var != null) {
                                xg1Var.m12139s();
                            }
                            el2Var.m2998x();
                        } else {
                            el2Var.m2994t();
                        }
                    }
                }
                return new C0710t3(sn4Var2, el2Var, (byte) 4);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                eo5 eo5Var = (eo5) obj3;
                uk5 uk5Var3 = (uk5) obj2;
                fo5 fo5Var = (fo5) obj;
                fo5Var.getClass();
                boolean z2 = fo5Var.f9713e && !eo5Var.f8105v.isEmpty();
                if (z) {
                    uk5Var2 = uk5Var3;
                    uk5Var = null;
                } else {
                    uk5Var = uk5Var3;
                    uk5Var2 = null;
                }
                return fo5.m3597a(fo5Var, null, null, false, false, z2, uk5Var2, uk5Var, false, null, null, 899);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                final l12 l12Var = (l12) obj3;
                final zo1 zo1Var = (zo1) obj2;
                o38 o38Var = (o38) obj;
                if (z) {
                    w73 w73Var3 = new w73() { // from class: pw5
                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            byte b5 = b3;
                            zo1 zo1Var2 = zo1Var;
                            l12 l12Var2 = l12Var;
                            boolean z3 = false;
                            switch (b5) {
                                case 0:
                                    if (l12Var2.mo2592c()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 0), 3);
                                        z3 = true;
                                    }
                                    break;
                                case 1:
                                    if (l12Var2.mo2593d()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 1), 3);
                                        z3 = true;
                                    }
                                    break;
                                case 2:
                                    if (l12Var2.mo2592c()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 0), 3);
                                        z3 = true;
                                    }
                                    break;
                                default:
                                    if (l12Var2.mo2593d()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 1), 3);
                                        z3 = true;
                                    }
                                    break;
                            }
                            return Boolean.valueOf(z3);
                        }
                    };
                    z64[] z64VarArr = m38.f20786a;
                    o38Var.mo1515a(b38.f2039y, new C0191f2(null, w73Var3));
                    o38Var.mo1515a(b38.f2012A, new C0191f2(null, new w73() { // from class: pw5
                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            byte b5 = b4;
                            zo1 zo1Var2 = zo1Var;
                            l12 l12Var2 = l12Var;
                            boolean z3 = false;
                            switch (b5) {
                                case 0:
                                    if (l12Var2.mo2592c()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 0), 3);
                                        z3 = true;
                                    }
                                    break;
                                case 1:
                                    if (l12Var2.mo2593d()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 1), 3);
                                        z3 = true;
                                    }
                                    break;
                                case 2:
                                    if (l12Var2.mo2592c()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 0), 3);
                                        z3 = true;
                                    }
                                    break;
                                default:
                                    if (l12Var2.mo2593d()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 1), 3);
                                        z3 = true;
                                    }
                                    break;
                            }
                            return Boolean.valueOf(z3);
                        }
                    }));
                } else {
                    final byte b5 = 2;
                    w73 w73Var4 = new w73() { // from class: pw5
                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            byte b6 = b5;
                            zo1 zo1Var2 = zo1Var;
                            l12 l12Var2 = l12Var;
                            boolean z3 = false;
                            switch (b6) {
                                case 0:
                                    if (l12Var2.mo2592c()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 0), 3);
                                        z3 = true;
                                    }
                                    break;
                                case 1:
                                    if (l12Var2.mo2593d()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 1), 3);
                                        z3 = true;
                                    }
                                    break;
                                case 2:
                                    if (l12Var2.mo2592c()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 0), 3);
                                        z3 = true;
                                    }
                                    break;
                                default:
                                    if (l12Var2.mo2593d()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 1), 3);
                                        z3 = true;
                                    }
                                    break;
                            }
                            return Boolean.valueOf(z3);
                        }
                    };
                    z64[] z64VarArr2 = m38.f20786a;
                    o38Var.mo1515a(b38.f2040z, new C0191f2(null, w73Var4));
                    o38Var.mo1515a(b38.f2013B, new C0191f2(null, new w73() { // from class: pw5
                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            byte b6 = b2;
                            zo1 zo1Var2 = zo1Var;
                            l12 l12Var2 = l12Var;
                            boolean z3 = false;
                            switch (b6) {
                                case 0:
                                    if (l12Var2.mo2592c()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 0), 3);
                                        z3 = true;
                                    }
                                    break;
                                case 1:
                                    if (l12Var2.mo2593d()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 1), 3);
                                        z3 = true;
                                    }
                                    break;
                                case 2:
                                    if (l12Var2.mo2592c()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 0), 3);
                                        z3 = true;
                                    }
                                    break;
                                default:
                                    if (l12Var2.mo2593d()) {
                                        e65.m2776G(zo1Var2, null, null, new qw5(l12Var2, null, (byte) 1), 3);
                                        z3 = true;
                                    }
                                    break;
                            }
                            return Boolean.valueOf(z3);
                        }
                    }));
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                e19 e19Var = (e19) obj2;
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7098p(o38Var2, z);
                if (((yd6) obj3).f41712b == e19Var) {
                    m38.m7100r(o38Var2, jd4.m5641b(mc4.f21498T9, new Object[0]));
                }
                return dc9Var;
            case 9:
                re6 re6Var = (re6) obj3;
                w73 w73Var5 = (w73) obj2;
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                if (!z || (l = (Long) w73Var5.mo240b()) == null) {
                    return dc9Var;
                }
                long jLongValue = l.longValue();
                float f = re6Var.f30377g;
                long j = re6Var.f30373c;
                long j2 = re6Var.f30375e;
                qe6 qe6Var = re6Var.f30371a;
                long j3 = qe6Var.f28693b;
                if (jLongValue >= qe6Var.f28694c || j3 > jLongValue || j <= 0) {
                    se6Var = null;
                } else {
                    long j4 = (jLongValue - j3) - ((long) re6Var.f30372b);
                    if (j4 >= 0) {
                        float fMo1146a = te6.f33860a.mo1146a(te6.m10266d(j4, 180L));
                        if (j4 < j) {
                            double d = re6Var.f30374d;
                            double d2 = (j4 % d) / d;
                            double d3 = 12.566370614359172d * d2;
                            double dSin = Math.sin(d3);
                            double dCos = Math.cos(d3);
                            float fAbs = (float) (((1.0d - Math.abs((((((1.0d - dCos) * 0.008d) + d2) - ((0.084d - ((dCos - dSin) * 0.0046d)) * dSin)) * 2.0d) - 1.0d)) * 0.25d) + 1.0d);
                            ot1 ot1Var = te6.f33861b;
                            se6Var = new se6(fMo1146a, fAbs, te6.m10265c(j4, 0, ot1Var.mo1146a(te6.m10266d(j4, j2))), te6.m10265c(j4, 1, ot1Var.mo1146a(te6.m10266d(j4 - j2, j2))), te6.m10265c(j4, 2, ot1Var.mo1146a(te6.m10266d(j4 - (j2 << 1), re6Var.f30376f)) * f));
                        } else {
                            long j5 = j4 - j;
                            float fM10266d = te6.m10266d(j5 - 750, 250L);
                            se6Var = new se6((1.0f - te6.f33864e.mo1146a(fM10266d)) * fMo1146a, j5 < 750 ? (te6.f33862c.mo1146a(te6.m10266d(j5, 750L)) * 0.25f) + 1.0f : 1.25f - (te6.f33863d.mo1146a(fM10266d) * 0.85f), te6.m10265c(j4, 0, 1.0f), te6.m10265c(j4, 1, 1.0f), te6.m10265c(j4, 2, (te6.m10266d(j5, 750L) * (1.0f - f)) + f));
                        }
                    } else {
                        se6Var = null;
                    }
                }
                if (se6Var == null || se6Var.f32181a <= 0.0f) {
                    return dc9Var;
                }
                float fMo859r0 = md2Var.mo859r0(3.5f);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) / 2.0f;
                boolean z3 = md2Var.getLayoutDirection() == ce4.f4130i;
                float f2 = se6Var.f32182b;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * (z3 ? 0.41f : 0.59f))) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
                oa1 oa1VarMo194y0 = md2Var.mo194y0();
                long jM7889E = oa1VarMo194y0.m7889E();
                oa1VarMo194y0.m7923v().mo9341i();
                try {
                    ((ct7) oa1VarMo194y0.f25076j).m2128u(jFloatToRawIntBits, f2, f2);
                    te6.m10264b(md2Var, z3, fMo859r0, fIntBitsToFloat, se6Var, 0.09f, se6Var.f32183c);
                    te6.m10264b(md2Var, z3, fMo859r0, fIntBitsToFloat, se6Var, 0.41f, se6Var.f32184d);
                    te6.m10264b(md2Var, z3, fMo859r0, fIntBitsToFloat, se6Var, 0.73f, se6Var.f32185e);
                    return dc9Var;
                } finally {
                    ov6.m8194v(oa1VarMo194y0, jM7889E);
                }
            case 10:
                ms6 ms6Var = (ms6) obj3;
                String str = (String) obj2;
                sn4 sn4Var3 = (sn4) obj;
                sn4Var3.getClass();
                ms6Var.f22715h = z;
                ei6 ei6Var = ms6Var.f22713f;
                fr6 fr6Var = ms6Var.f22710c;
                jk4 jk4Var = ((fs6) fr6Var.f9882m.f32186i.getValue()).f9923a;
                mg8 mg8Var2 = fr6Var.f9882m.f32186i;
                ei6Var.m2939g(jk4Var, z, ((fs6) mg8Var2.getValue()).f9922B);
                mg8 mg8Var3 = fr6Var.f9881l;
                if (z) {
                    fr6Var.m3627b();
                }
                Boolean bool = fr6Var.f9861E;
                fr6Var.f9861E = Boolean.valueOf(z);
                if (!z14.m12812k(bool, Boolean.valueOf(z)) && (bool != null || z)) {
                    if (z) {
                        do {
                            value = mg8Var3.getValue();
                        } while (!mg8Var3.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, true, co2.f4694i, null, false, 218103807)));
                    }
                    if (((fs6) mg8Var3.getValue()).f9940r) {
                        fr6Var.f9865I = true;
                    } else {
                        String str2 = fr6Var.f9885p;
                        if (str2 != null) {
                            if (((fs6) mg8Var3.getValue()).f9931i || ((fs6) mg8Var3.getValue()).f9927e || ((fs6) mg8Var3.getValue()).f9923a == null) {
                                fr6Var.m3633h(str2, fr6Var.f9886q, true);
                            } else {
                                fr6Var.m3639s();
                            }
                        }
                    }
                }
                ms6Var.m7328w((fs6) mg8Var2.getValue());
                ms6Var.m7326u(str, true);
                return new om0(sn4Var3, ms6Var, str, (byte) 4);
            case 11:
                Boolean bool2 = (Boolean) obj2;
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7089g(o38Var3, (String) obj3);
                if (bool2 != null) {
                    m38.m7098p(o38Var3, bool2.booleanValue());
                }
                if (z) {
                    m38.m7100r(o38Var3, jd4.m5641b(mc4.f21226B7, new Object[0]));
                    m38.m7096n(o38Var3, da7.f5780d);
                }
                return dc9Var;
            case 12:
                String strM5641b = (String) obj2;
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7089g(o38Var4, (String) obj3);
                if (z) {
                    strM5641b = jd4.m5641b(mc4.f21379La, strM5641b);
                }
                m38.m7100r(o38Var4, strM5641b);
                return dc9Var;
            case 13:
                ni7 ni7Var = (ni7) obj3;
                oi7 oi7Var = (oi7) obj2;
                mi4 mi4Var3 = (mi4) obj;
                mi4Var3.getClass();
                boolean z4 = this.f35294k;
                mi4.m7188S(mi4Var3, null, new bh1(680014623, true, new hi7(ni7Var, z4, oi7Var, (byte) 1)), 3);
                mi4.m7188S(mi4Var3, null, new bh1(1542048406, true, new hi7(ni7Var, oi7Var, z4, (byte) 2)), 3);
                mi4.m7188S(mi4Var3, null, new bh1(705253463, true, new hi7(ni7Var, oi7Var, z4, (byte) 3)), 3);
                mi4.m7188S(mi4Var3, null, new bh1(-131541480, true, new hi7(ni7Var, z4, oi7Var, (byte) 0)), 3);
                mi4.m7188S(mi4Var3, null, new bh1(-968336423, true, new t87(ni7Var, oi7Var, (byte) 2)), 3);
                ArrayList arrayListM7581c = ni7Var.m7581c();
                mi4Var3.m7191T(arrayListM7581c.size(), new m67(new oa7((byte) 10), arrayListM7581c, (byte) 6), new C0273ha(arrayListM7581c, (byte) 2), new bh1(802480018, true, new bq5(arrayListM7581c, ni7Var, z4, oi7Var, (byte) 1)));
                return dc9Var;
            default:
                w73 w73Var6 = (w73) obj3;
                y73 y73Var = (y73) obj2;
                d98 d98Var = (d98) obj;
                if (z && d98Var == d98.f5744k) {
                    d98Var = d98.f5743j;
                }
                return new c98(z, w73Var6, d98Var, y73Var);
        }
    }

    public /* synthetic */ C0753u9(Object obj, boolean z, Object obj2, byte b) {
        this.f35292i = b;
        this.f35295l = obj;
        this.f35294k = z;
        this.f35293j = obj2;
    }

    public /* synthetic */ C0753u9(Object obj, Object obj2, boolean z, byte b) {
        this.f35292i = b;
        this.f35295l = obj;
        this.f35293j = obj2;
        this.f35294k = z;
    }

    public /* synthetic */ C0753u9(boolean z, Object obj, Object obj2, byte b) {
        this.f35292i = b;
        this.f35294k = z;
        this.f35295l = obj;
        this.f35293j = obj2;
    }
}
