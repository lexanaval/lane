package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class us8 implements Appendable {

    /* JADX INFO: renamed from: i */
    public final vs8 f36089i;

    /* JADX INFO: renamed from: j */
    public final y04 f36090j;

    /* JADX INFO: renamed from: k */
    public final j81 f36091k;

    /* JADX INFO: renamed from: l */
    public mx8 f36092l;

    /* JADX INFO: renamed from: m */
    public boolean f36093m;

    /* JADX INFO: renamed from: n */
    public ep3 f36094n;

    /* JADX INFO: renamed from: o */
    public long f36095o;

    /* JADX INFO: renamed from: p */
    public dx8 f36096p;

    /* JADX INFO: renamed from: q */
    public kf5 f36097q;

    /* JADX INFO: renamed from: r */
    public ox5 f36098r;

    public us8(vs8 vs8Var, ep3 ep3Var, vs8 vs8Var2, y04 y04Var, int i) {
        kf5 kf5Var = null;
        ep3Var = (i & 2) != 0 ? null : ep3Var;
        vs8Var2 = (i & 4) != 0 ? vs8Var : vs8Var2;
        y04Var = (i & 8) != 0 ? null : y04Var;
        this.f36089i = vs8Var2;
        this.f36090j = y04Var;
        j81 j81Var = new j81();
        j81Var.f15884l = vs8Var;
        j81Var.f15882j = -1;
        j81Var.f15883k = -1;
        this.f36091k = j81Var;
        zv8 zv8Var = vs8Var.f37526j;
        List list = vs8Var.f37525i;
        this.f36092l = zv8Var != null ? new mx8(zv8Var.f43993a, 2) : null;
        this.f36094n = ep3Var != null ? new ep3(ep3Var) : null;
        this.f36095o = vs8Var.f37528l;
        this.f36096p = vs8Var.f37529m;
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            C0662rt[] c0662rtArr = new C0662rt[size];
            for (int i2 = 0; i2 < size; i2++) {
                c0662rtArr[i2] = (C0662rt) list.get(i2);
            }
            kf5Var = new kf5(size, c0662rtArr);
        }
        this.f36097q = kf5Var;
    }

    /* JADX INFO: renamed from: d */
    public static void m10793d(us8 us8Var, int i, int i2, CharSequence charSequence, int i3, boolean z, int i4) {
        if ((i4 & 16) != 0) {
            i3 = charSequence.length();
        }
        if ((i4 & 32) != 0) {
            z = false;
        }
        j81 j81Var = us8Var.f36091k;
        if (i > i2) {
            vy3.m11157a("Expected start=" + i + " <= end=" + i2);
        }
        if (i3 < 0) {
            vy3.m11157a("Expected textStart=0 <= textEnd=" + i3);
        }
        int iM7752k = nv4.m7752k(i, 0, j81Var.length());
        int iM7752k2 = nv4.m7752k(i2, 0, j81Var.length());
        int iM7752k3 = nv4.m7752k(0, 0, charSequence.length());
        int iM7752k4 = nv4.m7752k(i3, 0, charSequence.length());
        us8Var.m10796b(iM7752k, iM7752k2, iM7752k4 - iM7752k3, z);
        us8Var.f36091k.m5527a(iM7752k, iM7752k2, charSequence, iM7752k3, iM7752k4);
        us8Var.m10799f(null);
        us8Var.f36098r = null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    /* JADX INFO: renamed from: h */
    public static vs8 m10794h(us8 us8Var, long j, dx8 dx8Var, int i) {
        List list;
        if ((i & 1) != 0) {
            j = us8Var.f36095o;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            dx8Var = us8Var.f36096p;
        }
        dx8 dx8Var2 = dx8Var;
        kf5 kf5Var = us8Var.f36097q;
        if (kf5Var != null) {
            List listM6252f = kf5Var.m6252f();
            if (((ne5) listM6252f).isEmpty()) {
                list = null;
            } else {
                list = listM6252f;
            }
        } else {
            list = null;
        }
        return new vs8(us8Var.f36091k.toString(), j2, dx8Var2, null, list, null, s85.m9672s(us8Var), 8);
    }

    /* JADX INFO: renamed from: a */
    public final ep3 m10795a() {
        ep3 ep3Var = this.f36094n;
        if (ep3Var != null) {
            return ep3Var;
        }
        ep3 ep3Var2 = new ep3((ep3) null);
        this.f36094n = ep3Var2;
        return ep3Var2;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence != null) {
            j81 j81Var = this.f36091k;
            m10796b(j81Var.length(), j81Var.length(), charSequence.length(), false);
            j81Var.m5527a(j81Var.length(), j81Var.length(), charSequence, 0, charSequence.length());
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:201:0x0375  */
    /* JADX WARN: Code duplicated, block: B:203:0x0379  */
    /* JADX WARN: Code duplicated, block: B:212:0x0399  */
    /* JADX WARN: Code duplicated, block: B:219:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:221:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:222:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:245:0x0407  */
    /* JADX WARN: Code duplicated, block: B:251:0x042c  */
    /* JADX WARN: Code duplicated, block: B:253:0x0436 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:255:0x0442  */
    /* JADX WARN: Code duplicated, block: B:262:0x0458  */
    /* JADX WARN: Code duplicated, block: B:264:0x045c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:268:0x0484  */
    /* JADX WARN: Code duplicated, block: B:269:0x048b  */
    /* JADX WARN: Code duplicated, block: B:270:0x048d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:274:0x0495  */
    /* JADX WARN: Code duplicated, block: B:278:0x04af A[LOOP:10: B:277:0x04ad->B:278:0x04af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:315:0x0400 A[EDGE_INSN: B:315:0x0400->B:243:0x0400 BREAK  A[LOOP:7: B:210:0x0396->B:318:0x0396, LOOP_LABEL: LOOP:7: B:210:0x0396->B:318:0x0396], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x03e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x03b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x03a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x039f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x039c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x0397 A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final void m10796b(int i, int i2, int i3, boolean z) {
        int i4;
        long j;
        int i5;
        int i6;
        be5 be5VarM5928o;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iM1124c;
        long jM5927n;
        int i13;
        int i14;
        int iM11367b0;
        int iM11367b1;
        int i15;
        int iM7361c;
        long jM11340C;
        int iM11367b2;
        int iM5924k;
        char c;
        int i16;
        int iM11367b3;
        ep3 ep3VarM10795a = m10795a();
        if (i != i2 || i3 != 0) {
            int iMin = Math.min(i, i2);
            int iMax = Math.max(i, i2);
            int i17 = i3 - (iMax - iMin);
            s71 s71Var = null;
            int i18 = 0;
            boolean z2 = false;
            while (true) {
                kf5 kf5Var = (kf5) ep3VarM10795a.f8166j;
                if (i18 >= kf5Var.f17778k) {
                    break;
                }
                s71 s71Var2 = (s71) kf5Var.f17776i[i18];
                int i19 = s71Var2.f31716a;
                if ((iMin > i19 || i19 > iMax) && ((iMin > (i4 = s71Var2.f31717b) || (i4 > iMax && i19 > iMin)) && (iMax > i4 || i19 > iMax))) {
                    if (i19 > iMax && !z2) {
                        ep3VarM10795a.m3123m(s71Var, iMin, iMax, i17, z);
                        z2 = true;
                    }
                    if (z2) {
                        s71Var2.f31716a += i17;
                        s71Var2.f31717b += i17;
                    }
                    ((kf5) ep3VarM10795a.f8167k).m6248b(s71Var2);
                } else if (s71Var == null) {
                    s71Var = s71Var2;
                } else {
                    s71Var.f31717b = s71Var2.f31717b;
                    s71Var.f31719d = s71Var2.f31719d;
                    s71Var.f31720e = s71Var.f31720e || s71Var2.f31720e;
                }
                i18++;
            }
            if (!z2) {
                ep3VarM10795a.m3123m(s71Var, iMin, iMax, i17, z);
            }
            kf5 kf5Var2 = (kf5) ep3VarM10795a.f8166j;
            ep3VarM10795a.f8166j = (kf5) ep3VarM10795a.f8167k;
            ep3VarM10795a.f8167k = kf5Var2;
            kf5Var2.m6253g();
        }
        y04 y04Var = this.f36090j;
        if (y04Var != null) {
            y04Var.m12380i(i, i2, i3);
        }
        this.f36095o = sd5.m9745r(i, i2, i3, this.f36095o);
        mx8 mx8Var = this.f36092l;
        if (mx8Var != null) {
            k04 k04Var = mx8Var.f22965b;
            if (!mx8Var.f22964a) {
                vy3.m11159c("This buffer is immutable");
            }
            int i20 = k04Var.f17108d;
            ge5 ge5Var = k04Var.f17106b;
            int i21 = k04Var.f17109e;
            if (i20 == i21) {
                return;
            }
            int i22 = i2 - i;
            int i23 = i3 - i22;
            char c2 = 2;
            if (i20 == i21 || mx8Var.m7361c() >= i23) {
                j = 2147483647L;
            } else {
                int iM7361c2 = (mx8Var.m7361c() - i23) + 1000;
                int i24 = mx8Var.f22966c;
                be5 be5VarM5928o2 = k04Var.m5928o();
                j = 2147483647L;
                int i25 = k04Var.f17108d;
                if (i25 != i21 && k04Var.m5922i(i25) >= i24 && k04Var.m5923j(k04Var.f17108d) <= Integer.MAX_VALUE) {
                    int iM5921h = k04Var.f17108d;
                    char c3 = 0;
                    while (iM5921h != i21) {
                        if (c3 != 0) {
                            if (c3 == 1) {
                                if (k04Var.m5926m(iM5921h) <= Integer.MAX_VALUE && k04Var.m5920g(iM5921h) >= i24) {
                                    be5VarM5928o2.m1122a(iM5921h);
                                }
                                if (k04Var.m5925l(iM5921h) == i21 || k04Var.m5922i(k04Var.m5925l(iM5921h)) < i24 || k04Var.m5923j(k04Var.m5925l(iM5921h)) > Integer.MAX_VALUE) {
                                    c3 = 2;
                                } else {
                                    iM5921h = k04Var.m5925l(iM5921h);
                                    c3 = 0;
                                }
                            } else if (c3 == c2) {
                                if (k04Var.m5924k(iM5921h) != i21) {
                                    c3 = iM5921h == k04Var.m5921h(k04Var.m5924k(iM5921h)) ? (char) 1 : (char) 2;
                                }
                                iM5921h = k04Var.m5924k(iM5921h);
                            }
                        } else if (k04Var.m5921h(iM5921h) == i21 || k04Var.m5922i(k04Var.m5921h(iM5921h)) < i24) {
                            c3 = 1;
                        } else {
                            iM5921h = k04Var.m5921h(iM5921h);
                            c3 = 0;
                        }
                        c2 = 2;
                    }
                }
                int i26 = be5VarM5928o2.f2555b;
                int i27 = i24;
                int i28 = 0;
                int i29 = 0;
                while (i28 < i26) {
                    int iM1124c2 = be5VarM5928o2.m1124c(i28);
                    long jM5927n2 = k04Var.m5927n(iM1124c2);
                    int i30 = iM7361c2;
                    int iM11367b4 = C0823w5.m11367b0(jM5927n2) > mx8Var.f22966c ? C0823w5.m11367b0(jM5927n2) + i30 : C0823w5.m11367b0(jM5927n2);
                    int i31 = (int) (jM5927n2 & 2147483647L);
                    if (i31 > mx8Var.f22966c) {
                        i31 += i30;
                    }
                    long jM11340C2 = C0823w5.m11340C(iM11367b4, i31, C0823w5.m11363Z(jM5927n2), C0823w5.m11365a0(jM5927n2));
                    int iM5926m = k04Var.m5926m(iM1124c2);
                    ge5Var.m4054f(iM1124c2 + 2, jM11340C2);
                    k04Var.m5938y(iM1124c2);
                    int iM11367b5 = C0823w5.m11367b0(jM11340C2);
                    if (iM11367b5 >= ((int) (jM11340C2 & 2147483647L))) {
                        k04Var.m5917d(iM1124c2);
                        k04Var.m5918e(iM1124c2);
                    } else if (iM11367b5 < i27 || iM11367b5 > Integer.MAX_VALUE || (iM11367b5 != iM5926m && iM5926m < i24)) {
                        k04Var.m5917d(iM1124c2);
                        be5VarM5928o2.m1127f(i29, be5VarM5928o2.m1124c(i28));
                        i29++;
                    } else {
                        i27 = iM11367b5;
                    }
                    i28++;
                    iM7361c2 = i30;
                }
                int i32 = iM7361c2;
                for (int i33 = 0; i33 < i29; i33++) {
                    int iM1124c3 = be5VarM5928o2.m1124c(i33);
                    k04Var.m5932s(iM1124c3, 0);
                    k04Var.m5934u(iM1124c3, k04Var.m5927n(iM1124c3));
                    k04Var.m5933t(iM1124c3, i21);
                    k04Var.m5936w(iM1124c3, i21);
                    k04Var.m5914a(iM1124c3);
                }
                be5VarM5928o2.f2555b = 0;
                k04Var.m5916c();
                mx8Var.f22967d += i32;
            }
            int i34 = mx8Var.f22966c;
            if (i >= i34) {
                i5 = i - i34;
                if (i5 != 0) {
                    int i35 = mx8Var.f22967d;
                    i6 = i35 + i5;
                    be5VarM5928o = k04Var.m5928o();
                    i7 = k04Var.f17108d;
                    if (i7 != i21 && k04Var.m5922i(i7) >= i35 && k04Var.m5923j(k04Var.f17108d) <= i6) {
                        iM5924k = k04Var.f17108d;
                        loop7: while (true) {
                            c = 0;
                            while (true) {
                                if (iM5924k != i21) {
                                    break loop7;
                                }
                                if (c != 0) {
                                    if (k04Var.m5921h(iM5924k) == i21 && k04Var.m5922i(k04Var.m5921h(iM5924k)) >= i35) {
                                        iM5924k = k04Var.m5921h(iM5924k);
                                        break;
                                    }
                                    c = 1;
                                } else if (c != 1) {
                                    if (k04Var.m5926m(iM5924k) <= i6 && k04Var.m5920g(iM5924k) >= i35) {
                                        be5VarM5928o.m1122a(iM5924k);
                                    }
                                    if (k04Var.m5925l(iM5924k) == i21 && k04Var.m5922i(k04Var.m5925l(iM5924k)) >= i35 && k04Var.m5923j(k04Var.m5925l(iM5924k)) <= i6) {
                                        iM5924k = k04Var.m5925l(iM5924k);
                                        break;
                                    }
                                    c = 2;
                                } else if (c != 2) {
                                    if (k04Var.m5924k(iM5924k) != i21) {
                                        if (iM5924k == k04Var.m5921h(k04Var.m5924k(iM5924k))) {
                                            c = 1;
                                        } else {
                                            c = 2;
                                        }
                                    }
                                    iM5924k = k04Var.m5924k(iM5924k);
                                }
                            }
                        }
                    }
                    i9 = i35;
                    i10 = 0;
                    i11 = 0;
                    for (i8 = be5VarM5928o.f2555b; i10 < i8; i8 = i14) {
                        iM1124c = be5VarM5928o.m1124c(i10);
                        jM5927n = k04Var.m5927n(iM1124c);
                        int i36 = i5;
                        if (C0823w5.m11367b0(jM5927n) == i6 || !C0823w5.m11363Z(jM5927n)) {
                            i13 = mx8Var.f22967d;
                            i14 = i8;
                            iM11367b0 = C0823w5.m11367b0(jM5927n);
                            if (i13 <= iM11367b0 || iM11367b0 >= i6) {
                                iM11367b1 = C0823w5.m11367b0(jM5927n);
                            } else {
                                iM11367b1 = C0823w5.m11367b0(jM5927n) - mx8Var.m7361c();
                            }
                        } else {
                            iM11367b1 = C0823w5.m11367b0(jM5927n) - mx8Var.m7361c();
                            i14 = i8;
                        }
                        i15 = (int) (jM5927n & j);
                        if (i15 == i6 || C0823w5.m11365a0(jM5927n)) {
                            if (mx8Var.f22967d <= i15 && i15 < i6) {
                                iM7361c = mx8Var.m7361c();
                            }
                            jM11340C = C0823w5.m11340C(iM11367b1, i15, C0823w5.m11363Z(jM5927n), C0823w5.m11365a0(jM5927n));
                            int iM5926m2 = k04Var.m5926m(iM1124c);
                            ge5Var.m4054f(iM1124c + 2, jM11340C);
                            k04Var.m5938y(iM1124c);
                            iM11367b2 = C0823w5.m11367b0(jM11340C);
                            if (iM11367b2 >= ((int) (jM11340C & j))) {
                                k04Var.m5917d(iM1124c);
                                k04Var.m5918e(iM1124c);
                            } else if (iM11367b2 >= i9 || iM11367b2 > i6 || (iM11367b2 != iM5926m2 && iM5926m2 < i35)) {
                                k04Var.m5917d(iM1124c);
                                be5VarM5928o.m1127f(i11, be5VarM5928o.m1124c(i10));
                                i11++;
                            } else {
                                i9 = iM11367b2;
                            }
                            i10++;
                            i5 = i36;
                        } else {
                            iM7361c = mx8Var.m7361c();
                        }
                        i15 -= iM7361c;
                        jM11340C = C0823w5.m11340C(iM11367b1, i15, C0823w5.m11363Z(jM5927n), C0823w5.m11365a0(jM5927n));
                        int iM5926m3 = k04Var.m5926m(iM1124c);
                        ge5Var.m4054f(iM1124c + 2, jM11340C);
                        k04Var.m5938y(iM1124c);
                        iM11367b2 = C0823w5.m11367b0(jM11340C);
                        if (iM11367b2 >= ((int) (jM11340C & j))) {
                            k04Var.m5917d(iM1124c);
                            k04Var.m5918e(iM1124c);
                        } else if (iM11367b2 >= i9) {
                            k04Var.m5917d(iM1124c);
                            be5VarM5928o.m1127f(i11, be5VarM5928o.m1124c(i10));
                            i11++;
                        } else {
                            k04Var.m5917d(iM1124c);
                            be5VarM5928o.m1127f(i11, be5VarM5928o.m1124c(i10));
                            i11++;
                        }
                        i10++;
                        i5 = i36;
                    }
                    int i37 = i5;
                    for (i12 = 0; i12 < i11; i12++) {
                        int iM1124c4 = be5VarM5928o.m1124c(i12);
                        k04Var.m5932s(iM1124c4, 0);
                        k04Var.m5934u(iM1124c4, k04Var.m5927n(iM1124c4));
                        k04Var.m5933t(iM1124c4, i21);
                        k04Var.m5936w(iM1124c4, i21);
                        k04Var.m5914a(iM1124c4);
                    }
                    be5VarM5928o.f2555b = 0;
                    k04Var.m5916c();
                    mx8Var.f22966c += i37;
                    mx8Var.f22967d += i37;
                }
                mx8Var.m7359a(i22);
            } else if (i2 <= i34) {
                int i38 = i34 - i2;
                if (i38 != 0) {
                    int i39 = i34 - i38;
                    be5 be5VarM5928o3 = k04Var.m5928o();
                    int i40 = k04Var.f17108d;
                    if (i40 != i21 && k04Var.m5922i(i40) >= i39 && k04Var.m5923j(k04Var.f17108d) <= i34) {
                        int iM5924k2 = k04Var.f17108d;
                        loop3: while (true) {
                            char c4 = 0;
                            while (true) {
                                if (iM5924k2 == i21) {
                                    break loop3;
                                }
                                if (c4 == 0) {
                                    if (k04Var.m5921h(iM5924k2) != i21 && k04Var.m5922i(k04Var.m5921h(iM5924k2)) >= i39) {
                                        iM5924k2 = k04Var.m5921h(iM5924k2);
                                        break;
                                    }
                                    c4 = 1;
                                } else if (c4 == 1) {
                                    if (k04Var.m5926m(iM5924k2) <= i34 && k04Var.m5920g(iM5924k2) >= i39) {
                                        be5VarM5928o3.m1122a(iM5924k2);
                                    }
                                    if (k04Var.m5925l(iM5924k2) != i21 && k04Var.m5922i(k04Var.m5925l(iM5924k2)) >= i39 && k04Var.m5923j(k04Var.m5925l(iM5924k2)) <= i34) {
                                        iM5924k2 = k04Var.m5925l(iM5924k2);
                                        break;
                                    }
                                    c4 = 2;
                                } else if (c4 == 2) {
                                    if (k04Var.m5924k(iM5924k2) != i21) {
                                        c4 = iM5924k2 == k04Var.m5921h(k04Var.m5924k(iM5924k2)) ? (char) 1 : (char) 2;
                                    }
                                    iM5924k2 = k04Var.m5924k(iM5924k2);
                                }
                            }
                        }
                    }
                    int i41 = i39;
                    int i42 = 0;
                    int i43 = 0;
                    for (int i44 = be5VarM5928o3.f2555b; i42 < i44; i44 = i16) {
                        int iM1124c5 = be5VarM5928o3.m1124c(i42);
                        long jM5927n3 = k04Var.m5927n(iM1124c5);
                        int i45 = i38;
                        if (C0823w5.m11367b0(jM5927n3) == i39 && C0823w5.m11363Z(jM5927n3)) {
                            iM11367b3 = C0823w5.m11367b0(jM5927n3);
                            i16 = i44;
                        } else {
                            int i46 = mx8Var.f22966c;
                            i16 = i44;
                            int iM11367b6 = C0823w5.m11367b0(jM5927n3);
                            iM11367b3 = (i39 > iM11367b6 || iM11367b6 > i46) ? C0823w5.m11367b0(jM5927n3) : C0823w5.m11367b0(jM5927n3) + mx8Var.m7361c();
                        }
                        int iM7361c3 = (int) (jM5927n3 & j);
                        if (iM7361c3 != i39 || C0823w5.m11365a0(jM5927n3)) {
                            int i47 = mx8Var.f22966c;
                            if (i39 <= iM7361c3 && iM7361c3 <= i47) {
                                iM7361c3 += mx8Var.m7361c();
                            }
                        }
                        long jM11340C3 = C0823w5.m11340C(iM11367b3, iM7361c3, C0823w5.m11363Z(jM5927n3), C0823w5.m11365a0(jM5927n3));
                        int iM5926m4 = k04Var.m5926m(iM1124c5);
                        ge5Var.m4054f(iM1124c5 + 2, jM11340C3);
                        k04Var.m5938y(iM1124c5);
                        int iM11367b7 = C0823w5.m11367b0(jM11340C3);
                        if (iM11367b7 >= ((int) (jM11340C3 & j))) {
                            k04Var.m5917d(iM1124c5);
                            k04Var.m5918e(iM1124c5);
                        } else if (iM11367b7 < i41 || iM11367b7 > i34 || (iM11367b7 != iM5926m4 && iM5926m4 < i39)) {
                            k04Var.m5917d(iM1124c5);
                            be5VarM5928o3.m1127f(i43, be5VarM5928o3.m1124c(i42));
                            i43++;
                        } else {
                            i41 = iM11367b7;
                        }
                        i42++;
                        i38 = i45;
                    }
                    int i48 = i38;
                    for (int i49 = 0; i49 < i43; i49++) {
                        int iM1124c6 = be5VarM5928o3.m1124c(i49);
                        k04Var.m5932s(iM1124c6, 0);
                        k04Var.m5934u(iM1124c6, k04Var.m5927n(iM1124c6));
                        k04Var.m5933t(iM1124c6, i21);
                        k04Var.m5936w(iM1124c6, i21);
                        k04Var.m5914a(iM1124c6);
                    }
                    be5VarM5928o3.f2555b = 0;
                    k04Var.m5916c();
                    mx8Var.f22966c -= i48;
                    mx8Var.f22967d -= i48;
                }
                mx8Var.m7360b(i22);
            } else if (i2 >= i34) {
                mx8Var.m7360b(i34 - i);
                mx8Var.m7359a(i2 - i34);
            } else {
                i5 = i - i34;
                if (i5 != 0) {
                    int i310 = mx8Var.f22967d;
                    i6 = i310 + i5;
                    be5VarM5928o = k04Var.m5928o();
                    i7 = k04Var.f17108d;
                    if (i7 != i21) {
                        iM5924k = k04Var.f17108d;
                        loop7: while (true) {
                            c = 0;
                            while (true) {
                                if (iM5924k != i21) {
                                    break loop7;
                                    break loop7;
                                }
                                if (c != 0) {
                                    if (k04Var.m5921h(iM5924k) == i21) {
                                    }
                                    c = 1;
                                } else if (c != 1) {
                                    if (k04Var.m5926m(iM5924k) <= i6) {
                                        be5VarM5928o.m1122a(iM5924k);
                                    }
                                    if (k04Var.m5925l(iM5924k) == i21) {
                                    }
                                    c = 2;
                                } else if (c != 2) {
                                    if (k04Var.m5924k(iM5924k) != i21) {
                                        if (iM5924k == k04Var.m5921h(k04Var.m5924k(iM5924k))) {
                                            c = 1;
                                        } else {
                                            c = 2;
                                        }
                                    }
                                    iM5924k = k04Var.m5924k(iM5924k);
                                }
                            }
                        }
                    }
                    i9 = i310;
                    i10 = 0;
                    i11 = 0;
                    while (i10 < i8) {
                        iM1124c = be5VarM5928o.m1124c(i10);
                        jM5927n = k04Var.m5927n(iM1124c);
                        int i311 = i5;
                        if (C0823w5.m11367b0(jM5927n) == i6) {
                            i13 = mx8Var.f22967d;
                            i14 = i8;
                            iM11367b0 = C0823w5.m11367b0(jM5927n);
                            if (i13 <= iM11367b0) {
                                iM11367b1 = C0823w5.m11367b0(jM5927n);
                            } else {
                                iM11367b1 = C0823w5.m11367b0(jM5927n);
                            }
                        } else {
                            i13 = mx8Var.f22967d;
                            i14 = i8;
                            iM11367b0 = C0823w5.m11367b0(jM5927n);
                            if (i13 <= iM11367b0) {
                                iM11367b1 = C0823w5.m11367b0(jM5927n);
                            } else {
                                iM11367b1 = C0823w5.m11367b0(jM5927n);
                            }
                        }
                        i15 = (int) (jM5927n & j);
                        if (i15 == i6) {
                            if (mx8Var.f22967d <= i15) {
                                iM7361c = mx8Var.m7361c();
                                i15 -= iM7361c;
                            }
                        } else if (mx8Var.f22967d <= i15) {
                            iM7361c = mx8Var.m7361c();
                            i15 -= iM7361c;
                        }
                        jM11340C = C0823w5.m11340C(iM11367b1, i15, C0823w5.m11363Z(jM5927n), C0823w5.m11365a0(jM5927n));
                        int iM5926m5 = k04Var.m5926m(iM1124c);
                        ge5Var.m4054f(iM1124c + 2, jM11340C);
                        k04Var.m5938y(iM1124c);
                        iM11367b2 = C0823w5.m11367b0(jM11340C);
                        if (iM11367b2 >= ((int) (jM11340C & j))) {
                            k04Var.m5917d(iM1124c);
                            k04Var.m5918e(iM1124c);
                        } else if (iM11367b2 >= i9) {
                            k04Var.m5917d(iM1124c);
                            be5VarM5928o.m1127f(i11, be5VarM5928o.m1124c(i10));
                            i11++;
                        } else {
                            k04Var.m5917d(iM1124c);
                            be5VarM5928o.m1127f(i11, be5VarM5928o.m1124c(i10));
                            i11++;
                        }
                        i10++;
                        i5 = i311;
                    }
                    int i312 = i5;
                    while (i12 < i11) {
                        int iM1124c7 = be5VarM5928o.m1124c(i12);
                        k04Var.m5932s(iM1124c7, 0);
                        k04Var.m5934u(iM1124c7, k04Var.m5927n(iM1124c7));
                        k04Var.m5933t(iM1124c7, i21);
                        k04Var.m5936w(iM1124c7, i21);
                        k04Var.m5914a(iM1124c7);
                    }
                    be5VarM5928o.f2555b = 0;
                    k04Var.m5916c();
                    mx8Var.f22966c += i312;
                    mx8Var.f22967d += i312;
                }
                mx8Var.m7359a(i22);
            }
            mx8Var.f22966c += i3;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10797c(int i, String str, int i2) {
        m10793d(this, i, i2, str, str.length(), false, 32);
    }

    /* JADX INFO: renamed from: e */
    public final void m10798e(int i, int i2, List list) {
        j81 j81Var = this.f36091k;
        if (i < 0 || i > j81Var.length()) {
            fr2.m3616o(tc5.m10167j(i, j81Var.length(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > j81Var.length()) {
            fr2.m3616o(tc5.m10167j(i2, j81Var.length(), "end (", ") offset is outside of text region "));
            return;
        }
        if (i >= i2) {
            fr2.m3618q(tc5.m10167j(i, i2, "Do not set reversed or empty range: ", " > "));
            return;
        }
        m10799f(new dx8(qr4.m8900c(i, i2)));
        kf5 kf5Var = this.f36097q;
        if (kf5Var != null) {
            kf5Var.m6253g();
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.f36097q == null) {
            this.f36097q = new kf5(0, new C0662rt[16]);
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            C0662rt c0662rt = (C0662rt) list.get(i3);
            kf5 kf5Var2 = this.f36097q;
            if (kf5Var2 != null) {
                kf5Var2.m6248b(C0662rt.m9417a(c0662rt, null, c0662rt.f31101b + i, c0662rt.f31102c + i, 9));
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m10799f(dx8 dx8Var) {
        if (dx8Var != null && !dx8.m2611d(dx8Var.f6870a)) {
            this.f36096p = dx8Var;
            return;
        }
        this.f36096p = null;
        kf5 kf5Var = this.f36097q;
        if (kf5Var != null) {
            kf5Var.m6253g();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m10800g(long j) {
        long jM8900c = qr4.m8900c(0, this.f36091k.length());
        if (!dx8.m2608a(jM8900c, j)) {
            vy3.m11157a("Expected " + dx8.m2616i(j) + " to be in " + dx8.m2616i(jM8900c));
        }
        this.f36095o = j;
        this.f36098r = null;
    }

    public final String toString() {
        return this.f36091k.toString();
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        j81 j81Var = this.f36091k;
        m10796b(j81Var.length(), j81Var.length(), 1, false);
        int length = j81Var.length();
        int length2 = j81Var.length();
        String strValueOf = String.valueOf(c);
        j81Var.m5527a(length, length2, strValueOf, 0, strValueOf.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence != null) {
            j81 j81Var = this.f36091k;
            m10796b(j81Var.length(), j81Var.length(), i2 - i, false);
            int length = j81Var.length();
            int length2 = j81Var.length();
            CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
            j81Var.m5527a(length, length2, charSequenceSubSequence, 0, charSequenceSubSequence.length());
        }
        return this;
    }
}
