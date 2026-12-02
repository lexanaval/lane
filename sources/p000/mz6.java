package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mz6 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23039i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jg8 f23040j;

    public /* synthetic */ mz6(jg8 jg8Var, byte b) {
        this.f23039i = b;
        this.f23040j = jg8Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        ae2 ae2Var;
        final jg8 jg8Var;
        final int i;
        final float f;
        byte b = this.f23039i;
        dc9 dc9Var = dc9.f5870a;
        C0769up c0769up = ti1.f33974a;
        lb5 lb5Var = lb5.f19503i;
        jg8 jg8Var2 = this.f23040j;
        switch (b) {
            case 0:
                wz0 wz0Var = (wz0) obj;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                mx0 mx0Var = fv7.f10109n;
                wz0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= k93Var.m6070f(wz0Var) ? 4 : 2;
                }
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                    boolean zM6070f = k93Var.m6070f(jg8Var2);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new dx6(jg8Var2, (byte) 3);
                        k93Var.m6083l0(objM6051Q);
                    }
                    z14.m12803a(ob5VarM7960d, (y73) objM6051Q, k93Var, 6);
                    ob5 ob5VarM7970n = ob8.m7970n(jo7.m5784G(wz0Var.m11727b(lb5Var, mx0Var), 0.0f, wz0Var.m11728c() * (-0.32999998f), 1), 46.0f);
                    boolean zM6070f2 = k93Var.m6070f(jg8Var2);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (zM6070f2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new dx6(jg8Var2, (byte) 4);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    ob5 ob5VarM12788B = z14.m12788B(ob5VarM7970n, (y73) objM6051Q2);
                    Object objM6051Q3 = k93Var.m6051Q();
                    if (objM6051Q3 == c0769up) {
                        objM6051Q3 = new yy6((byte) 2);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    z14.m12803a(ob5VarM12788B, (y73) objM6051Q3, k93Var, 48);
                    int i2 = 0;
                    while (i2 < 3) {
                        long jM7785b = nz6.m7785b(i2, 0.0f);
                        if (i2 != 0) {
                            ae2Var = i2 != 1 ? (ae2) ud2.f35476r.getValue() : (ae2) ud2.f35473o.getValue();
                        } else {
                            ae2Var = (ae2) ud2.f35478t.getValue();
                        }
                        lx5 lx5VarM4698b = hr3.m4698b(ae2Var, k93Var, 0);
                        long j = bc1.f2451e;
                        ob5 ob5VarM7970n2 = ob8.m7970n(jo7.m5783F(wz0Var.m11727b(lb5Var, mx0Var), (Float.intBitsToFloat((int) (jM7785b >> 32)) - 0.5f) * wz0Var.m11729d(), (Float.intBitsToFloat((int) (jM7785b & 4294967295L)) - 0.5f) * wz0Var.m11728c()), i2 == 1 ? 56.0f : 46.0f);
                        boolean zM6070f3 = k93Var.m6070f(jg8Var2) | k93Var.m6066d(i2);
                        Object objM6051Q4 = k93Var.m6051Q();
                        if (zM6070f3 || objM6051Q4 == c0769up) {
                            objM6051Q4 = new hw6(jg8Var2, i2, (byte) 1);
                            k93Var.m6083l0(objM6051Q4);
                        }
                        lq3.m6936b(lx5VarM4698b, null, z14.m12788B(ob5VarM7970n2, (y73) objM6051Q4), j, k93Var, 3128, 0);
                        i2++;
                    }
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 1:
                qh1 qh1Var = fv7.f10073D;
                qh1 qh1Var2 = fv7.f10076G;
                qh1 qh1Var3 = fv7.f10074E;
                qh1 qh1Var4 = fv7.f10075F;
                wz0 wz0Var2 = (wz0) obj;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kx0 kx0Var = fv7.f10118w;
                boolean z = true;
                mx0 mx0Var2 = fv7.f10109n;
                wz0Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= k93Var2.m6070f(wz0Var2) ? 4 : 2;
                }
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    k93Var2.m6056W();
                    return dc9Var;
                }
                float fMin = Math.min(wz0Var2.m11729d() / 320.0f, Math.min(wz0Var2.m11728c() / 300.0f, 1.0f));
                float fM11729d = wz0Var2.m11729d() * 0.35f;
                float fM11728c = wz0Var2.m11728c() * 0.65f;
                float fM11729d2 = wz0Var2.m11729d() * 0.245f;
                float fM11728c2 = wz0Var2.m11728c() * 0.43f;
                float f2 = 28.0f * fMin;
                mt7 mt7VarM8136b = ot7.m8136b(f2);
                mt7 mt7VarM8136b2 = ot7.m8136b(f2);
                qh1 qh1Var5 = qh1Var;
                ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
                jg8 jg8Var3 = this.f23040j;
                boolean zM6070f4 = k93Var2.m6070f(jg8Var3);
                Object objM6051Q5 = k93Var2.m6051Q();
                if (zM6070f4 || objM6051Q5 == c0769up) {
                    objM6051Q5 = new dx6(jg8Var3, (byte) 5);
                    k93Var2.m6083l0(objM6051Q5);
                }
                qz0.m9034a(k15.m5965v(z14.m12788B(ob5VarM7960d2, (y73) objM6051Q5), bc1.f2454h, d07.f5328b, null, 12), k93Var2, 0);
                k93Var2.m6065c0(-56638407);
                qh1 qh1Var6 = qh1Var3;
                qh1 qh1Var7 = qh1Var4;
                kx0 kx0Var2 = kx0Var;
                Iterator it = zl5.m13005E(new td7(-6.0f, "128 kbps", jd4.m5641b(mc4.f21823p0, new Object[0])), new td7(5.0f, "192 kbps", jd4.m5641b(mc4.f21350Jb, new Object[0])), new td7(-11.0f, "320 kbps", jd4.m5641b(mc4.f21924v6, new Object[0]))).iterator();
                int i3 = 0;
                while (true) {
                    boolean zHasNext = it.hasNext();
                    dc4 dc4Var = te4.f33812a0;
                    if (!zHasNext) {
                        kx0 kx0Var3 = kx0Var2;
                        jg8 jg8Var4 = jg8Var3;
                        float f3 = fMin;
                        k93 k93Var3 = k93Var2;
                        qh1 qh1Var8 = qh1Var5;
                        qh1 qh1Var9 = qh1Var2;
                        qh1 qh1Var10 = qh1Var6;
                        qh1 qh1Var11 = qh1Var7;
                        k93Var3.m6090p(false);
                        ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(jo7.m5784G(wz0Var2.m11727b(lb5Var, fv7.f10112q), 0.0f, (-wz0Var2.m11728c()) * 0.045f, 1), 0.95f), fM11728c2);
                        boolean zM6070f5 = k93Var3.m6070f(jg8Var4) | k93Var3.m6064c(f3);
                        Object objM6051Q6 = k93Var3.m6051Q();
                        if (zM6070f5 || objM6051Q6 == c0769up) {
                            objM6051Q6 = new ib3(jg8Var4, f3, (byte) 7);
                            k93Var3.m6083l0(objM6051Q6);
                        }
                        ob5 ob5VarM5965v = k15.m5965v(e72.m2814h(z14.m12788B(ob5VarM7964h, (y73) objM6051Q6), mt7VarM8136b2), jo7.m5801h(4282796079L), d07.f5329c, null, 12);
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                        int iHashCode = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l = k93Var3.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM5965v);
                        ni1.f23866d.getClass();
                        k93Var3.m6071f0();
                        if (k93Var3.f17469S) {
                            k93Var3.m6080k(dc4Var);
                        } else {
                            k93Var3.m6089o0();
                        }
                        tt4.m10372G(qh1Var11, k93Var3, s15VarM9036c);
                        tt4.m10372G(qh1Var10, k93Var3, n16VarM6082l);
                        ml1.m7232t(iHashCode, k93Var3, qh1Var9, k93Var3);
                        tt4.m10372G(qh1Var8, k93Var3, ob5VarM11941P);
                        ob5 ob5VarM10834b = uz0.f36301a.m10834b(lb5Var, mx0Var2);
                        xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, kx0Var3, k93Var3, 48);
                        int iHashCode2 = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l2 = k93Var3.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM10834b);
                        k93Var3.m6071f0();
                        if (k93Var3.f17469S) {
                            k93Var3.m6080k(dc4Var);
                        } else {
                            k93Var3.m6089o0();
                        }
                        tt4.m10372G(qh1Var11, k93Var3, xc1VarM11457a);
                        tt4.m10372G(qh1Var10, k93Var3, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var3, qh1Var9, k93Var3);
                        tt4.m10372G(qh1Var8, k93Var3, ob5VarM11941P2);
                        ob5 ob5VarM7971o = ob8.m7971o(lb5Var, 20.0f * f3, 17.0f * f3);
                        Object objM6051Q7 = k93Var3.m6051Q();
                        if (objM6051Q7 == c0769up) {
                            objM6051Q7 = new yy6((byte) 9);
                            k93Var3.m6083l0(objM6051Q7);
                        }
                        z14.m12803a(ob5VarM7971o, (y73) objM6051Q7, k93Var3, 48);
                        xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 13.0f * f3));
                        cu7 cu7VarM628a = au7.m628a(new C0964zz(5.0f * f3, true, new fr2((byte) 3)), fv7.f10115t, k93Var3, 48);
                        int iHashCode3 = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l3 = k93Var3.m6082l();
                        ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, lb5Var);
                        k93Var3.m6071f0();
                        if (k93Var3.f17469S) {
                            k93Var3.m6080k(dc4Var);
                        } else {
                            k93Var3.m6089o0();
                        }
                        tt4.m10372G(qh1Var11, k93Var3, cu7VarM628a);
                        tt4.m10372G(qh1Var10, k93Var3, n16VarM6082l3);
                        ml1.m7232t(iHashCode3, k93Var3, qh1Var9, k93Var3);
                        tt4.m10372G(qh1Var8, k93Var3, ob5VarM11941P3);
                        d07.m2190b(f3, k93Var3, 0);
                        pw8.m8565b("FLAC", null, d07.f5327a, qu4.m8959o(12), null, null, cp4.m1996C(k93Var3), 0L, null, null, qu4.m8959o(17), 0, false, 0, 0, null, null, k93Var3, 24966, 48, 259946);
                        k93Var3.m6090p(true);
                        xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 7.0f * f3));
                        pw8.m8565b(ec4.m2880a((dl8) gk8.f11418r.getValue(), new Object[0], k93Var3), null, jo7.m5801h(4289441158L), qu4.m8959o(10), null, null, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(14), 0, false, 0, 0, null, null, k93Var3, 24960, 48, 259946);
                        k93Var3.m6090p(true);
                        k93Var3.m6090p(true);
                        return dc9Var;
                    }
                    Object next = it.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        zl5.m13018R();
                        throw null;
                    }
                    td7 td7Var = (td7) next;
                    Iterator it2 = it;
                    ob5 ob5VarM7964h2 = ob8.m7964h(ob8.m7974r(jo7.m5783F(wz0Var2.m11727b(lb5Var, mx0Var2), (i3 - 1) * fM11729d2, ((-wz0Var2.m11728c()) * 0.02f) - ((1.0f - fMin) * 20.0f)), fM11729d), fM11728c);
                    boolean zM6070f6 = k93Var2.m6070f(jg8Var3) | k93Var2.m6066d(i3) | k93Var2.m6064c(fMin) | k93Var2.m6070f(td7Var);
                    Object objM6051Q8 = k93Var2.m6051Q();
                    if (zM6070f6 || objM6051Q8 == c0769up) {
                        jg8 jg8Var5 = jg8Var3;
                        float f4 = fMin;
                        int i5 = i3;
                        objM6051Q8 = new sd6(jg8Var5, i5, f4, td7Var, (byte) 2);
                        jg8Var = jg8Var5;
                        i = i5;
                        f = f4;
                        k93Var2.m6083l0(objM6051Q8);
                    } else {
                        int i6 = i3;
                        jg8Var = jg8Var3;
                        f = fMin;
                        i = i6;
                    }
                    ob5 ob5VarM2814h = e72.m2814h(z14.m12788B(ob5VarM7964h2, (y73) objM6051Q8), mt7VarM8136b);
                    float f5 = fM11728c;
                    float f6 = fM11729d;
                    ob5 ob5VarM7533T = ni0.m7533T(kg3.m6292o(C0863x8.m11969p(ob5VarM2814h, jo7.m5801h(4279440402L), e65.f7205r), 0.6f, bc1.m1005c(0.025f, bc1.f2451e), mt7VarM8136b), 6.0f, 20.0f * f, 6.0f, 0.0f, 8);
                    mt7 mt7Var = mt7VarM8136b;
                    kx0 kx0Var4 = kx0Var2;
                    xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(10.0f * f, z, new fr2((byte) 3)), kx0Var4, k93Var2, 48);
                    int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l4 = k93Var2.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM7533T);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    qh1 qh1Var12 = qh1Var7;
                    tt4.m10372G(qh1Var12, k93Var2, xc1VarM11457a2);
                    qh1 qh1Var13 = qh1Var6;
                    tt4.m10372G(qh1Var13, k93Var2, n16VarM6082l4);
                    qh1 qh1Var14 = qh1Var2;
                    ml1.m7232t(iHashCode4, k93Var2, qh1Var14, k93Var2);
                    qh1 qh1Var15 = qh1Var5;
                    tt4.m10372G(qh1Var15, k93Var2, ob5VarM11941P4);
                    ob5 ob5VarM7971o2 = ob8.m7971o(lb5Var, 22.0f * f, 18.0f * f);
                    boolean zM6066d = k93Var2.m6066d(i) | k93Var2.m6070f(jg8Var) | k93Var2.m6064c(f);
                    Object objM6051Q9 = k93Var2.m6051Q();
                    if (zM6066d || objM6051Q9 == c0769up) {
                        objM6051Q9 = new y73() { // from class: b07
                            @Override // p000.y73
                            /* JADX INFO: renamed from: c */
                            public final Object mo37c(Object obj4) {
                                md2 md2Var = (md2) obj4;
                                md2Var.getClass();
                                int i7 = i;
                                int i8 = i7 + 1;
                                for (int i9 = 0; i9 < i8; i9++) {
                                    float f7 = i9;
                                    float fFloatValue = ((Number) jg8Var.getValue()).floatValue() - (0.018f * f7);
                                    if (fFloatValue < 0.0f) {
                                        fFloatValue = 0.0f;
                                    }
                                    float fM8198z = ov6.m8198z(d07.m2191c(i7, fFloatValue), 0.17f, (0.23f * f7) + 0.22f, Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)));
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) / 2.0f;
                                    float fMo859r0 = md2Var.mo859r0(5.0f) * (f7 - (i7 / 2.0f));
                                    float f8 = f;
                                    float f9 = (fMo859r0 * f8) + fIntBitsToFloat;
                                    md2.m7139F0(md2Var, jo7.m5801h(4286677371L), (((long) Float.floatToRawIntBits(f9)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) - fM8198z)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), md2Var.mo859r0(2.3f) * f8, 1, 480);
                                }
                                return dc9.f5870a;
                            }
                        };
                        k93Var2.m6083l0(objM6051Q9);
                    }
                    z14.m12803a(ob5VarM7971o2, (y73) objM6051Q9, k93Var2, 0);
                    k93 k93Var4 = k93Var2;
                    pw8.m8565b(td7Var.f33782a, null, jo7.m5801h(4288914328L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(16), 0, false, 1, 0, null, null, k93Var4, 24960, 24624, 243562);
                    pw8.m8565b(td7Var.f33783b, null, jo7.m5801h(4283519564L), qu4.m8959o(9), null, null, cp4.m1997D(k93Var4), 0L, null, null, qu4.m8959o(13), 0, false, 1, 0, null, null, k93Var4, 24960, 24624, 243562);
                    k93Var4.m6090p(true);
                    k93Var2 = k93Var4;
                    z = true;
                    qh1Var5 = qh1Var15;
                    qh1Var6 = qh1Var13;
                    qh1Var2 = qh1Var14;
                    qh1Var7 = qh1Var12;
                    fM11729d = f6;
                    it = it2;
                    fM11728c = f5;
                    fMin = f;
                    kx0Var2 = kx0Var4;
                    jg8Var3 = jg8Var;
                    mt7VarM8136b = mt7Var;
                    i3 = i4;
                }
                break;
            default:
                u15 u15Var = (u15) obj;
                o15 o15Var = (o15) obj2;
                u15Var.getClass();
                o15Var.getClass();
                l36 l36VarMo30s = o15Var.mo30s(nl1.m7596a(((nl1) obj3).f24018a, 0, 0, 0, 0, 11));
                int iM7752k = nv4.m7752k(j15.m5435C(((Number) jg8Var2.getValue()).floatValue() * l36VarMo30s.f19044j), 0, l36VarMo30s.f19044j);
                return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j - iM7752k, xn2.f40641i, new C0080c3(l36VarMo30s, iM7752k, (byte) 2));
        }
    }
}
