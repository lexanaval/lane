package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wa0 {

    /* JADX INFO: renamed from: a */
    public static final long f38414a = jo7.m5801h(4279374354L);

    /* JADX INFO: renamed from: b */
    public static final long f38415b = jo7.m5801h(4286940549L);

    /* JADX INFO: renamed from: c */
    public static final long f38416c = jo7.m5801h(4279703319L);

    /* JADX INFO: renamed from: d */
    public static final long f38417d = jo7.m5801h(4280163870L);

    /* JADX INFO: renamed from: e */
    public static final long f38418e = jo7.m5801h(4281216558L);

    /* JADX INFO: renamed from: f */
    public static final long f38419f = jo7.m5801h(4282861101L);

    /* JADX INFO: renamed from: g */
    public static final long f38420g = jo7.m5801h(4294967240L);

    /* JADX INFO: renamed from: h */
    public static final long f38421h = jo7.m5801h(4289636755L);

    /* JADX INFO: renamed from: i */
    public static final List f38422i = zl5.m13004D(new pe8(jo7.m5801h(4281677109L), 4539628427565386957L, 0.95f, 0.55f, 0.44f));

    /* JADX INFO: renamed from: a */
    public static final void m11432a(final s90 s90Var, final m83 m83Var, final y73 y73Var, final w73 w73Var, final float f, ob5 ob5Var, final boolean z, final boolean z2, final String str, final w73 w73Var2, jy7 jy7Var, k93 k93Var, final int i) {
        int i2;
        String str2;
        final ob5 ob5Var2;
        final jy7 jy7Var2;
        jy7 jy7VarM6740H;
        ob5 ob5Var3;
        r90 r90Var;
        s90Var.getClass();
        m83Var.getClass();
        y73Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(-319569746);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(s90Var) : k93Var.m6074h(s90Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(m83Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6064c(f) ? 16384 : 8192;
        }
        int i3 = i2 | 196608;
        if ((1572864 & i) == 0) {
            i3 |= k93Var.m6072g(z) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= k93Var.m6072g(z2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            str2 = str;
            i3 |= k93Var.m6070f(str2) ? 67108864 : 33554432;
        } else {
            str2 = str;
        }
        if ((805306368 & i) == 0) {
            i3 |= k93Var.m6074h(w73Var2) ? 536870912 : 268435456;
        }
        int i4 = i3;
        if (k93Var.m6053T(i4 & 1, (i4 & 306783379) != 306783378)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                jy7VarM6740H = ld0.m6740H(k93Var);
                ob5Var3 = lb5.f19503i;
            } else {
                k93Var.m6056W();
                ob5Var3 = ob5Var;
                jy7VarM6740H = jy7Var;
            }
            k93Var.m6091q();
            Object[] objArr = new Object[0];
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = new u50((byte) 4);
                k93Var.m6083l0(objM6051Q);
            }
            final ef5 ef5Var = (ef5) cp4.m2007N(objArr, (w73) objM6051Q, k93Var, 48);
            final boolean z3 = (z || z2) ? false : true;
            final String strM2880a = ec4.m2880a((dl8) gk8.f11351H.getValue(), new Object[0], k93Var);
            String strM2880a2 = ec4.m2880a((dl8) gk8.f11347F.getValue(), new Object[0], k93Var);
            String strM2880a3 = ec4.m2880a((dl8) gk8.f11345E.getValue(), new Object[0], k93Var);
            final String str3 = str2;
            final String strM2880a4 = strM2880a2;
            bh1 bh1VarM2831y = e72.m2831y(2025829057, new n83() { // from class: oa0
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj2, Object obj3, Object obj4) {
                    k93 k93Var2 = (k93) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((yc1) obj2).getClass();
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                        String strM2880a5 = ec4.m2880a((dl8) kk8.f18181d0.getValue(), new Object[0], k93Var2);
                        final byte b = 0;
                        final String str4 = strM2880a;
                        final s90 s90Var2 = s90Var;
                        final boolean z4 = z3;
                        final ef5 ef5Var2 = ef5Var;
                        wa0.m11434c(strM2880a5, e72.m2831y(851454425, new n83() { // from class: ua0
                            @Override // p000.n83
                            /* JADX INFO: renamed from: g */
                            public final Object mo25g(Object obj5, Object obj6, Object obj7) {
                                byte b2 = b;
                                dc9 dc9Var = dc9.f5870a;
                                r90 r90Var2 = r90.f30162l;
                                C0769up c0769up = ti1.f33974a;
                                ef5 ef5Var3 = ef5Var2;
                                s90 s90Var3 = s90Var2;
                                switch (b2) {
                                    case 0:
                                        k93 k93Var3 = (k93) obj6;
                                        int iIntValue2 = ((Integer) obj7).intValue();
                                        ((yc1) obj5).getClass();
                                        if (!k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                            k93Var3.m6056W();
                                        } else {
                                            r90 r90Var3 = s90Var3.f31805a;
                                            r90 r90Var4 = s90Var3.f31806b;
                                            String strM11441j = wa0.m11441j(r90Var3, k93Var3);
                                            boolean z5 = s90Var3.f31805a == r90Var2;
                                            bh1 bh1Var = C0863x8.f39923b;
                                            boolean zM6070f = k93Var3.m6070f(ef5Var3);
                                            Object objM6051Q2 = k93Var3.m6051Q();
                                            if (zM6070f || objM6051Q2 == c0769up) {
                                                objM6051Q2 = new C0126da(ef5Var3, (byte) 20);
                                                k93Var3.m6083l0(objM6051Q2);
                                            }
                                            String str5 = str4;
                                            boolean z6 = z4;
                                            wa0.m11437f(str5, strM11441j, z6, z5, bh1Var, (w73) objM6051Q2, k93Var3, 24576, 0);
                                            fy5.m3815d(null, 0.5f, jo7.m5801h(4280361249L), k93Var3, 432, 1);
                                            String strM11441j2 = wa0.m11441j(r90Var4, k93Var3);
                                            boolean z7 = r90Var4 == r90Var2;
                                            bh1 bh1Var2 = C0863x8.f39924c;
                                            boolean zM6070f2 = k93Var3.m6070f(ef5Var3);
                                            Object objM6051Q3 = k93Var3.m6051Q();
                                            if (zM6070f2 || objM6051Q3 == c0769up) {
                                                objM6051Q3 = new C0126da(ef5Var3, (byte) 21);
                                                k93Var3.m6083l0(objM6051Q3);
                                            }
                                            wa0.m11437f("Wi-Fi", strM11441j2, z6, z7, bh1Var2, (w73) objM6051Q3, k93Var3, 24582, 0);
                                        }
                                        break;
                                    default:
                                        k93 k93Var4 = (k93) obj6;
                                        int iIntValue3 = ((Integer) obj7).intValue();
                                        ((yc1) obj5).getClass();
                                        if (!k93Var4.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                            k93Var4.m6056W();
                                        } else {
                                            r90 r90Var5 = s90Var3.f31807c;
                                            r90 r90Var6 = s90Var3.f31808d;
                                            String strM11441j3 = wa0.m11441j(r90Var5, k93Var4);
                                            boolean z8 = s90Var3.f31807c == r90Var2;
                                            bh1 bh1Var3 = C0863x8.f39925d;
                                            boolean zM6070f3 = k93Var4.m6070f(ef5Var3);
                                            Object objM6051Q4 = k93Var4.m6051Q();
                                            if (zM6070f3 || objM6051Q4 == c0769up) {
                                                objM6051Q4 = new C0126da(ef5Var3, (byte) 18);
                                                k93Var4.m6083l0(objM6051Q4);
                                            }
                                            String str6 = str4;
                                            boolean z9 = z4;
                                            wa0.m11437f(str6, strM11441j3, z9, z8, bh1Var3, (w73) objM6051Q4, k93Var4, 24576, 0);
                                            fy5.m3815d(null, 0.5f, jo7.m5801h(4280361249L), k93Var4, 432, 1);
                                            String strM11441j4 = wa0.m11441j(r90Var6, k93Var4);
                                            boolean z10 = r90Var6 == r90Var2;
                                            bh1 bh1Var4 = C0863x8.f39926e;
                                            boolean zM6070f4 = k93Var4.m6070f(ef5Var3);
                                            Object objM6051Q5 = k93Var4.m6051Q();
                                            if (zM6070f4 || objM6051Q5 == c0769up) {
                                                objM6051Q5 = new C0126da(ef5Var3, (byte) 19);
                                                k93Var4.m6083l0(objM6051Q5);
                                            }
                                            wa0.m11437f("Wi-Fi", strM11441j4, z9, z10, bh1Var4, (w73) objM6051Q5, k93Var4, 24582, 0);
                                        }
                                        break;
                                }
                                return dc9Var;
                            }
                        }, k93Var2), k93Var2, 48);
                        lb5 lb5Var = lb5.f19503i;
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 24.0f));
                        final byte b2 = 1;
                        wa0.m11434c(strM2880a4, e72.m2831y(1329263106, new n83() { // from class: ua0
                            @Override // p000.n83
                            /* JADX INFO: renamed from: g */
                            public final Object mo25g(Object obj5, Object obj6, Object obj7) {
                                byte b3 = b2;
                                dc9 dc9Var = dc9.f5870a;
                                r90 r90Var2 = r90.f30162l;
                                C0769up c0769up = ti1.f33974a;
                                ef5 ef5Var3 = ef5Var2;
                                s90 s90Var3 = s90Var2;
                                switch (b3) {
                                    case 0:
                                        k93 k93Var3 = (k93) obj6;
                                        int iIntValue2 = ((Integer) obj7).intValue();
                                        ((yc1) obj5).getClass();
                                        if (!k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                            k93Var3.m6056W();
                                        } else {
                                            r90 r90Var3 = s90Var3.f31805a;
                                            r90 r90Var4 = s90Var3.f31806b;
                                            String strM11441j = wa0.m11441j(r90Var3, k93Var3);
                                            boolean z5 = s90Var3.f31805a == r90Var2;
                                            bh1 bh1Var = C0863x8.f39923b;
                                            boolean zM6070f = k93Var3.m6070f(ef5Var3);
                                            Object objM6051Q2 = k93Var3.m6051Q();
                                            if (zM6070f || objM6051Q2 == c0769up) {
                                                objM6051Q2 = new C0126da(ef5Var3, (byte) 20);
                                                k93Var3.m6083l0(objM6051Q2);
                                            }
                                            String str5 = str4;
                                            boolean z6 = z4;
                                            wa0.m11437f(str5, strM11441j, z6, z5, bh1Var, (w73) objM6051Q2, k93Var3, 24576, 0);
                                            fy5.m3815d(null, 0.5f, jo7.m5801h(4280361249L), k93Var3, 432, 1);
                                            String strM11441j2 = wa0.m11441j(r90Var4, k93Var3);
                                            boolean z7 = r90Var4 == r90Var2;
                                            bh1 bh1Var2 = C0863x8.f39924c;
                                            boolean zM6070f2 = k93Var3.m6070f(ef5Var3);
                                            Object objM6051Q3 = k93Var3.m6051Q();
                                            if (zM6070f2 || objM6051Q3 == c0769up) {
                                                objM6051Q3 = new C0126da(ef5Var3, (byte) 21);
                                                k93Var3.m6083l0(objM6051Q3);
                                            }
                                            wa0.m11437f("Wi-Fi", strM11441j2, z6, z7, bh1Var2, (w73) objM6051Q3, k93Var3, 24582, 0);
                                        }
                                        break;
                                    default:
                                        k93 k93Var4 = (k93) obj6;
                                        int iIntValue3 = ((Integer) obj7).intValue();
                                        ((yc1) obj5).getClass();
                                        if (!k93Var4.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                            k93Var4.m6056W();
                                        } else {
                                            r90 r90Var5 = s90Var3.f31807c;
                                            r90 r90Var6 = s90Var3.f31808d;
                                            String strM11441j3 = wa0.m11441j(r90Var5, k93Var4);
                                            boolean z8 = s90Var3.f31807c == r90Var2;
                                            bh1 bh1Var3 = C0863x8.f39925d;
                                            boolean zM6070f3 = k93Var4.m6070f(ef5Var3);
                                            Object objM6051Q4 = k93Var4.m6051Q();
                                            if (zM6070f3 || objM6051Q4 == c0769up) {
                                                objM6051Q4 = new C0126da(ef5Var3, (byte) 18);
                                                k93Var4.m6083l0(objM6051Q4);
                                            }
                                            String str6 = str4;
                                            boolean z9 = z4;
                                            wa0.m11437f(str6, strM11441j3, z9, z8, bh1Var3, (w73) objM6051Q4, k93Var4, 24576, 0);
                                            fy5.m3815d(null, 0.5f, jo7.m5801h(4280361249L), k93Var4, 432, 1);
                                            String strM11441j4 = wa0.m11441j(r90Var6, k93Var4);
                                            boolean z10 = r90Var6 == r90Var2;
                                            bh1 bh1Var4 = C0863x8.f39926e;
                                            boolean zM6070f4 = k93Var4.m6070f(ef5Var3);
                                            Object objM6051Q5 = k93Var4.m6051Q();
                                            if (zM6070f4 || objM6051Q5 == c0769up) {
                                                objM6051Q5 = new C0126da(ef5Var3, (byte) 19);
                                                k93Var4.m6083l0(objM6051Q5);
                                            }
                                            wa0.m11437f("Wi-Fi", strM11441j4, z9, z10, bh1Var4, (w73) objM6051Q5, k93Var4, 24582, 0);
                                        }
                                        break;
                                }
                                return dc9Var;
                            }
                        }, k93Var2), k93Var2, 48);
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 24.0f));
                        wa0.m11434c(ec4.m2880a((dl8) gk8.f11355J.getValue(), new Object[0], k93Var2), e72.m2831y(-673048223, new la0(s90Var2, z4, ef5Var2, (byte) 0), k93Var2), k93Var2, 48);
                        String str5 = str3;
                        if (str5 == null) {
                            k93Var2.m6065c0(-1405515855);
                            k93Var2.m6090p(false);
                        } else {
                            tc5.m10179v(k93Var2, -1405515854, lb5Var, 16.0f, k93Var2);
                            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                            Object objM6051Q2 = k93Var2.m6051Q();
                            if (objM6051Q2 == ti1.f33974a) {
                                objM6051Q2 = new x50((byte) 3);
                                k93Var2.m6083l0(objM6051Q2);
                            }
                            ob5 ob5VarM2744b = e38.m2744b(ob5VarM7962f, false, (y73) objM6051Q2);
                            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                            int iHashCode = Long.hashCode(k93Var2.f17470T);
                            n16 n16VarM6082l = k93Var2.m6082l();
                            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2744b);
                            ni1.f23866d.getClass();
                            k93Var2.m6071f0();
                            if (k93Var2.f17469S) {
                                k93Var2.m6080k(te4.f33812a0);
                            } else {
                                k93Var2.m6089o0();
                            }
                            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
                            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                            tt4.m10369D(k93Var2);
                            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                            pw8.m8565b(str5, null, jo7.m5801h(4294941855L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259946);
                            o99.m7873s(w73Var2, null, !z2, null, null, null, C0863x8.f39927f, k93Var2, 805306368, 506);
                            k93Var2.m6090p(true);
                            k93Var2.m6090p(false);
                        }
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var);
            int i5 = i4 >> 6;
            ob5 ob5Var4 = ob5Var3;
            u68.m10642a(strM2880a3, w73Var, f, ob5Var4, jy7VarM6740H, "audio_quality_compact_title", f38422i, null, bh1VarM2831y, k93Var, (i5 & 112) | 100859904 | (i5 & 896) | (i5 & 7168), 128);
            h55 h55Var = (h55) ef5Var.getValue();
            if (h55Var == null) {
                k93Var.m6065c0(1643295743);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(1643295744);
                db0 db0Var = h55Var.f12200i;
                if (db0Var == null) {
                    k93Var.m6065c0(-314009001);
                    boolean zM6070f = k93Var.m6070f(ef5Var);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (zM6070f || objM6051Q2 == obj) {
                        objM6051Q2 = new C0126da(ef5Var, (byte) 23);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    m11436e("Motion", z3, 34.0f, (w73) objM6051Q2, e72.m2831y(817203005, new la0(s90Var, z3, y73Var, (byte) 1), k93Var), k93Var, 24966);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(-313531973);
                    int iOrdinal = db0Var.ordinal();
                    if (iOrdinal == 0) {
                        k93Var.m6065c0(1791002741);
                        k93Var.m6090p(false);
                        strM2880a4 = strM2880a;
                    } else if (iOrdinal == 1) {
                        k93Var.m6065c0(-229920344);
                        k93Var.m6090p(false);
                        strM2880a4 = "Wi-Fi";
                    } else if (iOrdinal == 2) {
                        k93Var.m6065c0(1791006328);
                        k93Var.m6090p(false);
                    } else {
                        if (iOrdinal != 3) {
                            throw tc5.m10163f(1791001091, k93Var, false);
                        }
                        k93Var.m6065c0(1791008362);
                        strM2880a4 = ec4.m2880a((dl8) gk8.f11349G.getValue(), new Object[0], k93Var);
                        k93Var.m6090p(false);
                    }
                    int iOrdinal2 = db0Var.ordinal();
                    if (iOrdinal2 == 0) {
                        r90Var = s90Var.f31805a;
                    } else if (iOrdinal2 == 1) {
                        r90Var = s90Var.f31806b;
                    } else if (iOrdinal2 == 2) {
                        r90Var = s90Var.f31807c;
                    } else {
                        if (iOrdinal2 != 3) {
                            fr2.m3615n();
                            return;
                        }
                        r90Var = s90Var.f31808d;
                    }
                    boolean zM6070f2 = k93Var.m6070f(ef5Var);
                    Object objM6051Q3 = k93Var.m6051Q();
                    if (zM6070f2 || objM6051Q3 == obj) {
                        objM6051Q3 = new C0126da(ef5Var, (byte) 24);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    w73 w73Var3 = (w73) objM6051Q3;
                    boolean z4 = z3;
                    m11436e(strM2880a4, z4, 2.0f, w73Var3, e72.m2831y(1505614996, new v20((byte) 1, r90Var, m83Var, db0Var, z4), k93Var), k93Var, 24960);
                    k93Var.m6090p(false);
                }
                k93Var.m6090p(false);
            }
            ob5Var2 = ob5Var4;
            jy7Var2 = jy7VarM6740H;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            jy7Var2 = jy7Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: ta0
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    wa0.m11432a(s90Var, m83Var, y73Var, w73Var, f, ob5Var2, z, z2, str, w73Var2, jy7Var2, (k93) obj2, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m11433b(ob5 ob5Var, k93 k93Var, int i) {
        k93Var.m6067d0(1675536654);
        int i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            sw8 sw8VarM13149a = zw8.m13149a(gp4.m4226E(1, 6, 0, k93Var), "HQ", new lx8(bc1.m1005c(0.055f, f38420g), qu4.m8959o(145), null, null, cp4.m1996C(k93Var), 0L, null, new vl8(((e42) k93Var.m6078j(oj1.f25525h)).mo859r0(0.65f), 0.0f, 0, 0, null, 30), 0, 0, 0L, null, 16760796), 0L, null, null, 1012);
            boolean zM6074h = k93Var.m6074h(sw8VarM13149a);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6074h || objM6051Q == ti1.f33974a) {
                objM6051Q = new ra0(sw8VarM13149a, (byte) 0);
                k93Var.m6083l0(objM6051Q);
            }
            z14.m12803a(ob5Var, (y73) objM6051Q, k93Var, i2 & 14);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0129dd(ob5Var, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m11434c(String str, bh1 bh1Var, k93 k93Var, int i) {
        bh1 bh1Var2;
        byte b;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1608107000);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            long jM8959o = qu4.m8959o(13);
            long jM8959o2 = qu4.m8959o(20);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new x50((byte) 5);
                k93Var2.m6083l0(objM6051Q);
            }
            lb5 lb5Var = lb5.f19503i;
            pw8.m8565b(str, e38.m2744b(lb5Var, false, (y73) objM6051Q), f38415b, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 24960, 48, 259944);
            k93Var2 = k93Var;
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ov6.m8180h(lb5Var, 16.0f, k93Var2, lb5Var, 1.0f), ot7.m8136b(26.0f)), f38414a, e65.f7205r);
            b = 0;
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11969p);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            bh1Var2 = bh1Var;
            bh1Var2.mo25g(yc1.f41668a, k93Var2, 54);
            k93Var2.m6090p(true);
        } else {
            bh1Var2 = bh1Var;
            b = 0;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new qa0(str, bh1Var2, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:103:0x02c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:105:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:110:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:113:0x0312  */
    /* JADX WARN: Code duplicated, block: B:115:0x0330  */
    /* JADX WARN: Code duplicated, block: B:117:0x0341  */
    /* JADX WARN: Code duplicated, block: B:120:0x034f  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:45:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00af  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x011d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0121  */
    /* JADX WARN: Code duplicated, block: B:76:0x0141  */
    /* JADX WARN: Code duplicated, block: B:78:0x0155  */
    /* JADX WARN: Code duplicated, block: B:81:0x018c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0190  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:93:0x0201  */
    /* JADX WARN: Code duplicated, block: B:95:0x0206  */
    /* JADX WARN: Code duplicated, block: B:98:0x024b  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a7  */
    /* JADX INFO: renamed from: d */
    public static final void m11435d(final String str, final boolean z, final boolean z2, boolean z3, boolean z4, boolean z5, final w73 w73Var, k93 k93Var, final int i, final int i2) {
        int i3;
        boolean z6;
        int i4;
        boolean z7;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z8;
        final boolean z9;
        final boolean z10;
        final boolean z11;
        hj7 hj7VarM6095u;
        boolean z12;
        boolean z13;
        boolean z14;
        long j;
        long j2;
        long j3;
        lb5 lb5Var;
        boolean z15;
        dc4 dc4Var;
        boolean z16;
        k93 k93Var2;
        long j4;
        p13 p13Var;
        long j5;
        k93 k93Var3;
        long j6;
        boolean z17;
        long jM1005c;
        String str2;
        k93Var.m6067d0(2141743096);
        int i9 = (k93Var.m6070f(str) ? 4 : 2) | i | (k93Var.m6072g(z) ? 32 : 16) | (k93Var.m6072g(z2) ? 256 : 128);
        int i10 = i2 & 8;
        if (i10 != 0) {
            i3 = i9 | 3072;
        } else {
            i3 = i9 | (k93Var.m6072g(z3) ? 2048 : 1024);
        }
        int i11 = i2 & 16;
        if (i11 == 0) {
            if ((i & 24576) == 0) {
                z6 = z4;
                i3 |= k93Var.m6072g(z6) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                i6 = i3 | 196608;
                z7 = z5;
            } else {
                z7 = z5;
                if (k93Var.m6072g(z7)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i6 = i3 | i5;
            }
            if (k93Var.m6074h(w73Var)) {
                i7 = 1048576;
            } else {
                i7 = 524288;
            }
            i8 = i7 | i6;
            if ((599187 & i8) != 599186) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (k93Var.m6053T(i8 & 1, z8)) {
                if (i10 != 0) {
                    z12 = false;
                } else {
                    z12 = z3;
                }
                if (i11 != 0) {
                    z13 = false;
                } else {
                    z13 = z6;
                }
                if (i4 != 0) {
                    z14 = false;
                } else {
                    z14 = z7;
                }
                if (z12) {
                    j = f38420g;
                } else {
                    j = bc1.f2451e;
                }
                if (z12) {
                    j2 = f38419f;
                } else if (z) {
                    j2 = f38417d;
                } else {
                    j2 = f38416c;
                }
                j3 = j;
                long j7 = j2;
                lb5Var = lb5.f19503i;
                ob5 ob5VarM4742C0 = hz0.m4742C0(C0863x8.m11969p(e72.m2814h(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 56.0f, 0.0f, 2), ot7.m8136b(28.0f)), j7, e65.f7205r), z, z2, new tr7(3), w73Var, 8);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                int iHashCode = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l = k93Var.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM4742C0);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                z15 = k93Var.f17469S;
                dc4Var = te4.f33812a0;
                if (z15) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                qh1 qh1Var = fv7.f10075F;
                tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
                qh1 qh1Var2 = fv7.f10074E;
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
                Integer numValueOf = Integer.valueOf(iHashCode);
                qh1 qh1Var3 = fv7.f10076G;
                tt4.m10372G(qh1Var3, k93Var, numValueOf);
                tt4.m10369D(k93Var);
                qh1 qh1Var4 = fv7.f10073D;
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
                if (z12) {
                    k93Var.m6065c0(77151661);
                    z16 = false;
                    m11433b(uz0.f36301a.mo10593a(lb5Var), k93Var, 0);
                } else {
                    z16 = false;
                    k93Var.m6065c0(-1903220636);
                }
                k93Var.m6090p(z16);
                ob5 ob5VarM7530Q = ni0.m7530Q(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 56.0f, 0.0f, 2), 18.0f, 10.0f);
                cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7530Q);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
                if (z13) {
                    k93Var.m6065c0(145241171);
                    pr3 pr3VarM8860s = qp4.m8860s();
                    if (z14) {
                        str2 = "Lane Premium";
                    } else {
                        str2 = null;
                    }
                    k93Var2 = k93Var;
                    lq3.m6935a(pr3VarM8860s, str2, ob8.m7970n(lb5Var, 12.0f), j3, k93Var2, 384, 0);
                    j4 = j3;
                    xo4.m12268c(k93Var2, ob8.m7970n(lb5Var, 5.0f));
                    k93Var2.m6090p(false);
                } else {
                    k93Var2 = k93Var;
                    j4 = j3;
                    k93Var2.m6065c0(145468928);
                    k93Var2.m6090p(false);
                }
                q03 q03VarM1997D = cp4.m1997D(k93Var2);
                long jM8959o = qu4.m8959o(13);
                long jM8959o2 = qu4.m8959o(20);
                if (z12) {
                    p13Var = p13.f26604p;
                } else {
                    p13Var = p13.f26603o;
                }
                pw8.m8565b(str, new if4(1.0f, true), j4, jM8959o, null, p13Var, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, (i8 & 14) | 24576, 48, 259880);
                j5 = j4;
                if (z12) {
                    k93Var.m6065c0(145727995);
                    j6 = j5;
                    pw8.m8565b("Lossless", ni0.m7533T(lb5Var, 0.0f, 0.0f, 12.0f, 0.0f, 11), f38421h, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 25014, 48, 259944);
                    k93Var3 = k93Var;
                    z17 = false;
                    k93Var3.m6090p(false);
                } else {
                    k93Var3 = k93Var;
                    j6 = j5;
                    z17 = false;
                    k93Var3.m6065c0(145886560);
                    k93Var3.m6090p(false);
                }
                ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 20.0f);
                if (z) {
                    jM1005c = j6;
                } else if (z12) {
                    jM1005c = bc1.m1005c(0.12f, j6);
                } else {
                    jM1005c = f38418e;
                }
                ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM7970n, jM1005c, ot7.f26218a);
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, z17);
                int iHashCode3 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l3 = k93Var3.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, ob5VarM11969p);
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(dc4Var);
                } else {
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var3, s15VarM9036c2);
                tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var3, qh1Var3, k93Var3);
                tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P3);
                if (z) {
                    k93Var3.m6065c0(-1434566908);
                    lq3.m6935a(hz0.m4781o0(), null, ob8.m7970n(lb5Var, 14.0f), f38414a, k93Var3, 3504, 0);
                } else {
                    k93Var3.m6065c0(-1434484262);
                }
                k93Var3.m6090p(z17);
                ov6.m8196x(k93Var3, true, true, true);
                z9 = z12;
                z10 = z13;
                z11 = z14;
            } else {
                k93Var.m6056W();
                z9 = z3;
                z10 = z6;
                z11 = z7;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: pa0
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        wa0.m11435d(str, z, z2, z9, z10, z11, w73Var, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 24576;
        z6 = z4;
        i4 = i2 & 32;
        if (i4 != 0) {
            i6 = i3 | 196608;
            z7 = z5;
        } else {
            z7 = z5;
            if (k93Var.m6072g(z7)) {
                i5 = 131072;
            } else {
                i5 = 65536;
            }
            i6 = i3 | i5;
        }
        if (k93Var.m6074h(w73Var)) {
            i7 = 1048576;
        } else {
            i7 = 524288;
        }
        i8 = i7 | i6;
        if ((599187 & i8) != 599186) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (k93Var.m6053T(i8 & 1, z8)) {
            if (i10 != 0) {
                z12 = false;
            } else {
                z12 = z3;
            }
            if (i11 != 0) {
                z13 = false;
            } else {
                z13 = z6;
            }
            if (i4 != 0) {
                z14 = false;
            } else {
                z14 = z7;
            }
            if (z12) {
                j = f38420g;
            } else {
                j = bc1.f2451e;
            }
            if (z12) {
                j2 = f38419f;
            } else if (z) {
                j2 = f38417d;
            } else {
                j2 = f38416c;
            }
            j3 = j;
            long j8 = j2;
            lb5Var = lb5.f19503i;
            ob5 ob5VarM4742C1 = hz0.m4742C0(C0863x8.m11969p(e72.m2814h(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 56.0f, 0.0f, 2), ot7.m8136b(28.0f)), j8, e65.f7205r), z, z2, new tr7(3), w73Var, 8);
            s15 s15VarM9036c3 = qz0.m9036c(fv7.f10105j, false);
            int iHashCode4 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l4 = k93Var.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarM4742C1);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            z15 = k93Var.f17469S;
            dc4Var = te4.f33812a0;
            if (z15) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var5 = fv7.f10075F;
            tt4.m10372G(qh1Var5, k93Var, s15VarM9036c3);
            qh1 qh1Var6 = fv7.f10074E;
            tt4.m10372G(qh1Var6, k93Var, n16VarM6082l4);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            qh1 qh1Var7 = fv7.f10076G;
            tt4.m10372G(qh1Var7, k93Var, numValueOf2);
            tt4.m10369D(k93Var);
            qh1 qh1Var8 = fv7.f10073D;
            tt4.m10372G(qh1Var8, k93Var, ob5VarM11941P4);
            if (z12) {
                k93Var.m6065c0(77151661);
                z16 = false;
                m11433b(uz0.f36301a.mo10593a(lb5Var), k93Var, 0);
            } else {
                z16 = false;
                k93Var.m6065c0(-1903220636);
            }
            k93Var.m6090p(z16);
            ob5 ob5VarM7530Q2 = ni0.m7530Q(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 56.0f, 0.0f, 2), 18.0f, 10.0f);
            cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode5 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l5 = k93Var.m6082l();
            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var, ob5VarM7530Q2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var, cu7VarM628a2);
            tt4.m10372G(qh1Var6, k93Var, n16VarM6082l5);
            ml1.m7232t(iHashCode5, k93Var, qh1Var7, k93Var);
            tt4.m10372G(qh1Var8, k93Var, ob5VarM11941P5);
            if (z13) {
                k93Var.m6065c0(145241171);
                pr3 pr3VarM8860s2 = qp4.m8860s();
                if (z14) {
                    str2 = "Lane Premium";
                } else {
                    str2 = null;
                }
                k93Var2 = k93Var;
                lq3.m6935a(pr3VarM8860s2, str2, ob8.m7970n(lb5Var, 12.0f), j3, k93Var2, 384, 0);
                j4 = j3;
                xo4.m12268c(k93Var2, ob8.m7970n(lb5Var, 5.0f));
                k93Var2.m6090p(false);
            } else {
                k93Var2 = k93Var;
                j4 = j3;
                k93Var2.m6065c0(145468928);
                k93Var2.m6090p(false);
            }
            q03 q03VarM1997D2 = cp4.m1997D(k93Var2);
            long jM8959o3 = qu4.m8959o(13);
            long jM8959o4 = qu4.m8959o(20);
            if (z12) {
                p13Var = p13.f26604p;
            } else {
                p13Var = p13.f26603o;
            }
            pw8.m8565b(str, new if4(1.0f, true), j4, jM8959o3, null, p13Var, q03VarM1997D2, 0L, null, null, jM8959o4, 0, false, 0, 0, null, null, k93Var, (i8 & 14) | 24576, 48, 259880);
            j5 = j4;
            if (z12) {
                k93Var.m6065c0(145727995);
                j6 = j5;
                pw8.m8565b("Lossless", ni0.m7533T(lb5Var, 0.0f, 0.0f, 12.0f, 0.0f, 11), f38421h, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 25014, 48, 259944);
                k93Var3 = k93Var;
                z17 = false;
                k93Var3.m6090p(false);
            } else {
                k93Var3 = k93Var;
                j6 = j5;
                z17 = false;
                k93Var3.m6065c0(145886560);
                k93Var3.m6090p(false);
            }
            ob5 ob5VarM7970n2 = ob8.m7970n(lb5Var, 20.0f);
            if (z) {
                jM1005c = j6;
            } else if (z12) {
                jM1005c = bc1.m1005c(0.12f, j6);
            } else {
                jM1005c = f38418e;
            }
            ob5 ob5VarM11969p2 = C0863x8.m11969p(ob5VarM7970n2, jM1005c, ot7.f26218a);
            s15 s15VarM9036c4 = qz0.m9036c(fv7.f10109n, z17);
            int iHashCode6 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l6 = k93Var3.m6082l();
            ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var3, ob5VarM11969p2);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var3, s15VarM9036c4);
            tt4.m10372G(qh1Var6, k93Var3, n16VarM6082l6);
            ml1.m7232t(iHashCode6, k93Var3, qh1Var7, k93Var3);
            tt4.m10372G(qh1Var8, k93Var3, ob5VarM11941P6);
            if (z) {
                k93Var3.m6065c0(-1434566908);
                lq3.m6935a(hz0.m4781o0(), null, ob8.m7970n(lb5Var, 14.0f), f38414a, k93Var3, 3504, 0);
            } else {
                k93Var3.m6065c0(-1434484262);
            }
            k93Var3.m6090p(z17);
            ov6.m8196x(k93Var3, true, true, true);
            z9 = z12;
            z10 = z13;
            z11 = z14;
        } else {
            k93Var.m6056W();
            z9 = z3;
            z10 = z6;
            z11 = z7;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: pa0
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    wa0.m11435d(str, z, z2, z9, z10, z11, w73Var, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m11436e(final String str, final boolean z, final float f, final w73 w73Var, final bh1 bh1Var, k93 k93Var, final int i) {
        int i2;
        k93Var.m6067d0(-476306965);
        if ((i & 6) == 0) {
            i2 = i | (k93Var.m6070f(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2 | (k93Var.m6072g(z) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 2048 : 1024);
        if (k93Var.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            final bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(32.0f, 32.0f, 12), f38414a, bc1.f2451e, bc1.m1005c(0.5f, bc1.f2448b), null, new C0938z9((byte) 26), null, e72.m2831y(1682873599, new n83() { // from class: ma0
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj, Object obj2, Object obj3) {
                    k93 k93Var2 = (k93) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((yc1) obj).getClass();
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                        lb5 lb5Var = lb5.f19503i;
                        ob5 ob5VarM7533T = ni0.m7533T(j15.m5470z(ld0.m6747Q(ob8.m7962f(lb5Var, 1.0f), ld0.m6740H(k93Var2), false, 14)), 18.0f, 0.0f, 18.0f, f, 2);
                        C0890xz c0890xz = r00.f29642c;
                        kx0 kx0Var = fv7.f10117v;
                        xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
                        int iHashCode = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l = k93Var2.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
                        ni1.f23866d.getClass();
                        k93Var2.m6071f0();
                        boolean z2 = k93Var2.f17469S;
                        dc4 dc4Var = te4.f33812a0;
                        if (z2) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        qh1 qh1Var = fv7.f10075F;
                        tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                        qh1 qh1Var2 = fv7.f10074E;
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        qh1 qh1Var3 = fv7.f10076G;
                        tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                        tt4.m10369D(k93Var2);
                        qh1 qh1Var4 = fv7.f10073D;
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                        qz0.m9034a(C0863x8.m11969p(ob8.m7971o(ni0.m7533T(new gk3(fv7.f10118w), 0.0f, 24.0f, 0.0f, 28.0f, 5), 36.0f, 3.0f), wa0.f38415b, ot7.f26218a), k93Var2, 0);
                        long j = bc1.f2451e;
                        q03 q03VarM1997D = cp4.m1997D(k93Var2);
                        long jM8959o = qu4.m8959o(22);
                        long jM8959o2 = qu4.m8959o(28);
                        p13 p13Var = p13.f26603o;
                        Object objM6051Q = k93Var2.m6051Q();
                        C0769up c0769up = ti1.f33974a;
                        if (objM6051Q == c0769up) {
                            objM6051Q = new x50((byte) 4);
                            k93Var2.m6083l0(objM6051Q);
                        }
                        pw8.m8565b(str, e38.m2744b(lb5Var, false, (y73) objM6051Q), j, jM8959o, null, p13Var, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var2, 1597824, 48, 259880);
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 18.0f));
                        ob5 ob5VarM4228G = gp4.m4228G(ob8.m7962f(lb5Var, 1.0f));
                        xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(10.0f, true, new fr2((byte) 3)), kx0Var, k93Var2, 6);
                        int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l2 = k93Var2.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM4228G);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a2);
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                        boolean z3 = z;
                        boolean zM6072g = k93Var2.m6072g(z3);
                        bz0 bz0Var = bz0VarM5341K;
                        boolean zM6070f = zM6072g | k93Var2.m6070f(bz0Var);
                        w73 w73Var2 = w73Var;
                        boolean zM6070f2 = zM6070f | k93Var2.m6070f(w73Var2);
                        Object objM6051Q2 = k93Var2.m6051Q();
                        if (zM6070f2 || objM6051Q2 == c0769up) {
                            objM6051Q2 = new C0753u9(z3, (Object) bz0Var, (Object) w73Var2, (byte) 2);
                            k93Var2.m6083l0(objM6051Q2);
                        }
                        bh1Var.mo25g((y73) objM6051Q2, k93Var2, 0);
                        k93Var2.m6090p(true);
                        k93Var2.m6090p(true);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, ((i3 >> 9) & 14) | 905969664, 197040, 17528);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: na0
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    wa0.m11436e(str, z, f, w73Var, bh1Var, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m11437f(final String str, final String str2, final boolean z, boolean z2, bh1 bh1Var, final w73 w73Var, k93 k93Var, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        final bh1 bh1Var2;
        final boolean z4;
        lb5 lb5Var;
        k93Var.m6067d0(1792249565);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | (k93Var.m6070f(str2) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128);
        int i6 = i2 & 8;
        if (i6 != 0) {
            i4 = i5 | 3072;
            z3 = z2;
        } else {
            z3 = z2;
            i4 = i5 | (k93Var.m6072g(z3) ? 2048 : 1024);
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i4 |= 24576;
        } else if ((i & 24576) == 0) {
            i4 |= k93Var.m6074h(bh1Var) ? 16384 : 8192;
        }
        int i8 = i4 | (k93Var.m6074h(w73Var) ? 131072 : 65536);
        if (k93Var.m6053T(i8 & 1, (i8 & 74899) != 74898)) {
            boolean z5 = i6 != 0 ? false : z3;
            bh1 bh1Var3 = i7 != 0 ? null : bh1Var;
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM7530Q = ni0.m7530Q(ds7.m2498q(ob8.m7966j(ob8.m7962f(lb5Var2, 1.0f), 64.0f, 0.0f, 2), z, null, new tr7(0), w73Var, 10), 14.0f, 12.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z6 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z6) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            if (bh1Var3 != null) {
                k93Var.m6065c0(-210090952);
                ob5 ob5VarM7970n = ob8.m7970n(lb5Var2, 18.0f);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7970n);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
                ml1.m7230r((i8 >> 12) & 14, bh1Var3, k93Var, true);
                lb5Var = lb5Var2;
                xo4.m12268c(k93Var, ob8.m7970n(lb5Var, 8.0f));
                k93Var.m6090p(false);
            } else {
                lb5Var = lb5Var2;
                k93Var.m6065c0(-209959295);
                k93Var.m6090p(false);
            }
            bh1 bh1Var4 = bh1Var3;
            long j = bc1.f2451e;
            lb5 lb5Var3 = lb5Var;
            pw8.m8565b(str, new if4(1.0f, true), j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i8 & 14) | 24960, 48, 259944);
            xo4.m12268c(k93Var, ob8.m7970n(lb5Var3, 12.0f));
            long j2 = z5 ? f38420g : f38415b;
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            pw8.m8565b(str2, null, j2, qu4.m8959o(14), null, z5 ? p13.f26603o : p13.f26601m, q03VarM1997D, 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, ((i8 >> 3) & 14) | 24576, 48, 259882);
            xo4.m12268c(k93Var, ob8.m7970n(lb5Var3, 12.0f));
            lq3.m6935a(dz0.m2642W(), null, ob8.m7970n(lb5Var3, 20.0f), j, k93Var, 3504, 0);
            k93Var.m6090p(true);
            z4 = z5;
            bh1Var2 = bh1Var4;
        } else {
            k93Var.m6056W();
            bh1Var2 = bh1Var;
            z4 = z3;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: sa0
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    wa0.m11437f(str, str2, z, z4, bh1Var2, w73Var, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m11438g(int i, k93 k93Var) {
        k93Var.m6067d0(1096067190);
        if (k93Var.m6053T(i & 1, i != 0)) {
            ob5 ob5VarM7971o = ob8.m7971o(lb5.f19503i, 15.0f, 13.0f);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new x50((byte) 6);
                k93Var.m6083l0(objM6051Q);
            }
            z14.m12803a(ob5VarM7971o, (y73) objM6051Q, k93Var, 54);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0938z9(i, (byte) 27);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m11439h(int i, k93 k93Var) {
        k93 k93Var2;
        k93Var.m6067d0(-1622177623);
        if (k93Var.m6053T(i & 1, i != 0)) {
            pr3 pr3VarM8125e = sd5.f32146c;
            if (pr3VarM8125e == null) {
                or3 or3Var = new or3("Outlined.Wifi", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i2 = hi9.f12865a;
                te8 te8Var = new te8(bc1.f2448b);
                vk1 vk1Var = new vk1((byte) 14);
                vk1Var.m11052F(1.0f, 9.0f);
                vk1Var.m11050D(2.0f, 2.0f);
                vk1Var.m11066y(4.97f, -4.97f, 13.03f, -4.97f, 18.0f, 0.0f);
                vk1Var.m11050D(2.0f, -2.0f);
                vk1Var.m11065x(16.93f, 2.93f, 7.08f, 2.93f, 1.0f, 9.0f);
                vk1Var.m11064w();
                vk1Var.m11052F(9.0f, 17.0f);
                vk1Var.m11050D(3.0f, 3.0f);
                vk1Var.m11050D(3.0f, -3.0f);
                vk1Var.m11066y(-1.65f, -1.66f, -4.34f, -1.66f, -6.0f, 0.0f);
                vk1Var.m11064w();
                vk1Var.m11052F(5.0f, 13.0f);
                vk1Var.m11050D(2.0f, 2.0f);
                vk1Var.m11066y(2.76f, -2.76f, 7.24f, -2.76f, 10.0f, 0.0f);
                vk1Var.m11050D(2.0f, -2.0f);
                vk1Var.m11065x(15.14f, 9.14f, 8.87f, 9.14f, 5.0f, 13.0f);
                vk1Var.m11064w();
                or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                pr3VarM8125e = or3Var.m8125e();
                sd5.f32146c = pr3VarM8125e;
            }
            k93Var2 = k93Var;
            lq3.m6935a(pr3VarM8125e, null, ob8.m7970n(lb5.f19503i, 18.0f), bc1.f2451e, k93Var2, 3504, 0);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0938z9(i, (byte) 28);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final String m11440i(mc5 mc5Var, k93 k93Var) {
        int iOrdinal = mc5Var.ordinal();
        if (iOrdinal == 0) {
            k93Var.m6065c0(1049232524);
            String strM2880a = ec4.m2880a((dl8) cj8.f4418D0.getValue(), new Object[0], k93Var);
            k93Var.m6090p(false);
            return strM2880a;
        }
        if (iOrdinal == 1) {
            k93Var.m6065c0(1049234687);
            String strM2880a2 = ec4.m2880a((dl8) gk8.f11357K.getValue(), new Object[0], k93Var);
            k93Var.m6090p(false);
            return strM2880a2;
        }
        if (iOrdinal != 2) {
            throw tc5.m10163f(1049231353, k93Var, false);
        }
        k93Var.m6065c0(1049237241);
        String strM2880a3 = ec4.m2880a((dl8) gk8.f11353I.getValue(), new Object[0], k93Var);
        k93Var.m6090p(false);
        return strM2880a3;
    }

    /* JADX INFO: renamed from: j */
    public static final String m11441j(r90 r90Var, k93 k93Var) {
        int i = r90Var == null ? -1 : va0.f36803a[r90Var.ordinal()];
        if (i == -1) {
            k93Var.m6065c0(-528461399);
            String strM2880a = ec4.m2880a((dl8) cj8.f4418D0.getValue(), new Object[0], k93Var);
            k93Var.m6090p(false);
            return strM2880a;
        }
        if (i == 1) {
            k93Var.m6065c0(-937398637);
            k93Var.m6090p(false);
            return "128 kbps";
        }
        if (i == 2) {
            k93Var.m6065c0(808424608);
            k93Var.m6090p(false);
            return "192 kbps";
        }
        if (i == 3) {
            k93Var.m6065c0(-1975703079);
            k93Var.m6090p(false);
            return "320 kbps";
        }
        if (i != 4) {
            throw tc5.m10163f(-528462147, k93Var, false);
        }
        k93Var.m6065c0(799901980);
        k93Var.m6090p(false);
        return "FLAC";
    }
}
