package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x63 {

    /* JADX INFO: renamed from: A */
    public xf8 f39797A;

    /* JADX INFO: renamed from: B */
    public xf8 f39798B;

    /* JADX INFO: renamed from: a */
    public final db1 f39799a;

    /* JADX INFO: renamed from: b */
    public final se7 f39800b;

    /* JADX INFO: renamed from: c */
    public final p73 f39801c;

    /* JADX INFO: renamed from: d */
    public final p73 f39802d;

    /* JADX INFO: renamed from: e */
    public final q73 f39803e;

    /* JADX INFO: renamed from: f */
    public final C0308i8 f39804f;

    /* JADX INFO: renamed from: g */
    public final r73 f39805g;

    /* JADX INFO: renamed from: h */
    public final m83 f39806h;

    /* JADX INFO: renamed from: i */
    public final w73 f39807i;

    /* JADX INFO: renamed from: j */
    public final m83 f39808j;

    /* JADX INFO: renamed from: k */
    public final mg8 f39809k;

    /* JADX INFO: renamed from: l */
    public final se7 f39810l;

    /* JADX INFO: renamed from: m */
    public ox5 f39811m;

    /* JADX INFO: renamed from: n */
    public long f39812n;

    /* JADX INFO: renamed from: o */
    public long f39813o;

    /* JADX INFO: renamed from: p */
    public long f39814p;

    /* JADX INFO: renamed from: q */
    public long f39815q;

    /* JADX INFO: renamed from: r */
    public long f39816r;

    /* JADX INFO: renamed from: s */
    public long f39817s;

    /* JADX INFO: renamed from: t */
    public s96 f39818t;

    /* JADX INFO: renamed from: u */
    public boolean f39819u;

    /* JADX INFO: renamed from: v */
    public boolean f39820v;

    /* JADX INFO: renamed from: w */
    public boolean f39821w;

    /* JADX INFO: renamed from: x */
    public final LinkedHashMap f39822x;

    /* JADX INFO: renamed from: y */
    public xf8 f39823y;

    /* JADX INFO: renamed from: z */
    public xf8 f39824z;

    public x63(db1 db1Var, se7 se7Var, p73 p73Var, p73 p73Var2, q73 q73Var, C0308i8 c0308i8, r73 r73Var, C0455m8 c0455m8, e03 e03Var) {
        String str;
        nn1 nn1Var = null;
        C0271h8 c0271h8 = new C0271h8(2, nn1Var, (byte) 1);
        se7Var.getClass();
        this.f39799a = db1Var;
        this.f39800b = se7Var;
        this.f39801c = p73Var;
        this.f39802d = p73Var2;
        this.f39803e = q73Var;
        this.f39804f = c0308i8;
        this.f39805g = r73Var;
        this.f39806h = c0455m8;
        this.f39807i = e03Var;
        this.f39808j = c0271h8;
        mg8 mg8Var = se7Var.f32186i;
        j39 j39VarM9709c = ((sa6) mg8Var.getValue()).m9709c();
        j39 j39VarM9709c2 = ((sa6) mg8Var.getValue()).m9709c();
        mg8 mg8VarM51e = a25.m51e(new i73(j39VarM9709c, false, false, (j39VarM9709c2 == null || (str = j39VarM9709c2.f15651a) == null || !(nl8.m7654p0(str) ^ true) || (((sa6) mg8Var.getValue()).f32015i instanceof r96)) ? false : true, null, 130942));
        this.f39809k = mg8VarM51e;
        this.f39810l = ni0.m7572t(mg8VarM51e);
        this.f39820v = false;
        this.f39822x = new LinkedHashMap();
        e65.m2776G(db1Var, null, null, new C0045b4(this, nn1Var, (byte) 20), 3);
    }

    /* JADX INFO: renamed from: a */
    public final void m11901a() {
        this.f39817s++;
        xf8 xf8Var = this.f39798B;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f39798B = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m11902b() {
        this.f39814p++;
        xf8 xf8Var = this.f39824z;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f39824z = null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX INFO: renamed from: c */
    public final void m11903c(j39 j39Var, s96 s96Var, boolean z) {
        boolean z2;
        x63 x63Var;
        String str;
        j39 j39Var2 = j39Var;
        boolean z3 = true;
        boolean z4 = (this.f39819u && z14.m12812k(this.f39818t, s96Var)) ? false : true;
        boolean z5 = this.f39811m != null;
        if (z4) {
            this.f39818t = s96Var;
            this.f39819u = true;
            m11901a();
        }
        ox5 ox5VarM7310r = j39Var2 != null ? mr9.m7310r(j39Var2) : null;
        mg8 mg8Var = this.f39809k;
        if (j39Var2 == null || (str = j39Var2.f15651a) == null || !(!nl8.m7654p0(str))) {
            z2 = false;
        } else {
            if (this.f39818t instanceof r96) {
                if (z4) {
                    z2 = false;
                } else {
                    z3 = ((i73) mg8Var.getValue()).f13944h;
                }
            }
            z2 = z3;
        }
        if (!z14.m12812k(this.f39811m, ox5VarM7310r) || j39Var2 == null) {
            x63Var = this;
            x63Var.f39811m = ox5VarM7310r;
            x63Var.f39812n++;
            xf8 xf8Var = x63Var.f39823y;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            x63Var.m11902b();
            x63Var.f39821w = false;
            if (j39Var == null) {
                x63Var.m11910j(null);
                x63Var.m11901a();
            }
            Integer num = ((i73) mg8Var.getValue()).f13948l;
            LinkedHashMap linkedHashMap = x63Var.f39822x;
            r63 r63Var = (r63) linkedHashMap.get(ox5VarM7310r);
            mg8Var.m7181m(null, new i73(j39Var, r63Var != null ? r63Var.f30048a : false, linkedHashMap.containsKey(ox5VarM7310r), z2, num, 128846));
            x63Var.m11908h();
            x63Var.m11907g(false);
        } else {
            while (true) {
                Object value = mg8Var.getValue();
                mg8 mg8Var2 = mg8Var;
                boolean z6 = z2;
                z2 = z6;
                if (mg8Var2.m7179k(value, i73.m4897a((i73) value, j39Var2, null, false, null, false, false, null, z6, false, false, null, null, 0L, false, false, false, null, 130942))) {
                    break;
                }
                j39Var2 = j39Var;
                mg8Var = mg8Var2;
            }
            x63Var = this;
        }
        if (z) {
            if (z4 || !z5) {
                x63Var.m11906f();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: d */
    public final Object m11904d(nn1 nn1Var) {
        s63 s63Var;
        j39 j39Var;
        j39 j39Var2;
        long j;
        long j2;
        long j3;
        Object value;
        Object value2;
        if (nn1Var instanceof s63) {
            s63Var = (s63) nn1Var;
            int i = s63Var.f31687r;
            if ((i & Integer.MIN_VALUE) != 0) {
                s63Var.f31687r = i - Integer.MIN_VALUE;
            } else {
                s63Var = new s63(this, nn1Var);
            }
        } else {
            s63Var = new s63(this, nn1Var);
        }
        Object objMo5o = s63Var.f31685p;
        int i2 = s63Var.f31687r;
        mg8 mg8Var = this.f39809k;
        if (i2 == 0) {
            yy4.m12769w(objMo5o);
            if (((i73) mg8Var.getValue()).f13944h && (j39Var = ((i73) mg8Var.getValue()).f13937a) != null) {
                j39Var2 = !nl8.m7654p0(j39Var.f15651a) ? j39Var : null;
                if (j39Var2 != null) {
                    Boolean bool = ((i73) mg8Var.getValue()).f13943g;
                    if (bool != null) {
                        return bool;
                    }
                    j = this.f39812n;
                    j2 = this.f39814p;
                    long j4 = this.f39815q;
                    String str = j39Var2.f15651a;
                    s63Var.f31681l = j39Var2;
                    s63Var.f31682m = j;
                    s63Var.f31683n = j2;
                    s63Var.f31684o = j4;
                    s63Var.f31687r = 1;
                    objMo5o = this.f39804f.mo5o(str, s63Var);
                    ap1 ap1Var = ap1.f1423i;
                    if (objMo5o == ap1Var) {
                        return ap1Var;
                    }
                    j3 = j4;
                }
            }
            return null;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j3 = s63Var.f31684o;
        j2 = s63Var.f31683n;
        j = s63Var.f31682m;
        j39Var2 = s63Var.f31681l;
        yy4.m12769w(objMo5o);
        qq7 qq7Var = (qq7) objMo5o;
        qo1 qo1Var = s63Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (m11905e(j39Var2, j) && j2 == this.f39814p) {
            if (j3 != this.f39815q) {
                return ((i73) mg8Var.getValue()).f13943g;
            }
            if (qq7Var instanceof pq7) {
                Boolean bool2 = (Boolean) ((pq7) qq7Var).f27693a;
                bool2.getClass();
                if (!((i73) mg8Var.getValue()).f13945i) {
                    do {
                        value2 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value2, i73.m4897a((i73) value2, null, null, false, null, false, false, bool2, false, false, false, null, null, 0L, false, false, false, null, 131007)));
                }
                return bool2;
            }
            if (qq7Var instanceof nq7) {
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, i73.m4897a((i73) value, null, null, false, null, false, false, null, false, false, false, mr9.m7315y((uk5) ((nq7) qq7Var).f24238a, jd4.m5641b(mc4.f21856r1, new Object[0])), null, 0L, false, false, false, null, 130047)));
            } else {
                fr2.m3615n();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m11905e(j39 j39Var, long j) {
        return this.f39812n == j && z14.m12812k(this.f39811m, mr9.m7310r(j39Var));
    }

    /* JADX INFO: renamed from: f */
    public final void m11906f() {
        Object value;
        String str;
        Object value2;
        Object value3;
        m11901a();
        s96 s96Var = this.f39818t;
        r96 r96Var = s96Var instanceof r96 ? (r96) s96Var : null;
        mg8 mg8Var = this.f39809k;
        j39 j39Var = ((i73) mg8Var.getValue()).f13937a;
        if (j39Var != null && (str = j39Var.f15651a) != null && (!nl8.m7654p0(str))) {
            if (!z14.m12812k(r96Var != null ? r96Var.f30179a : null, "lane_likes")) {
                if (r96Var == null) {
                    do {
                        value3 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value3, i73.m4897a((i73) value3, null, null, false, null, false, false, null, true, false, false, null, null, 0L, false, false, false, null, 130943)));
                    return;
                }
                do {
                    value2 = mg8Var.getValue();
                } while (!mg8Var.m7179k(value2, i73.m4897a((i73) value2, null, null, false, null, false, false, null, false, false, false, null, null, 0L, false, false, false, null, 130943)));
                if (!this.f39820v || nl8.m7654p0(r96Var.f30179a)) {
                    return;
                }
                this.f39798B = e65.m2776G(this.f39799a, null, null, new C0082c5((Object) this, (Object) r96Var, this.f39817s, (nn1) null, (byte) 8), 3);
                return;
            }
        }
        do {
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, i73.m4897a((i73) value, null, null, false, null, false, false, null, false, false, false, null, null, 0L, false, false, false, null, 130943)));
    }

    /* JADX INFO: renamed from: g */
    public final void m11907g(boolean z) {
        Object value;
        if (this.f39820v) {
            if (z) {
                m11906f();
            }
            mg8 mg8Var = this.f39809k;
            j39 j39Var = ((i73) mg8Var.getValue()).f13937a;
            if (j39Var != null) {
                if (nl8.m7654p0(j39Var.f15651a)) {
                    j39Var = null;
                }
                if (j39Var != null) {
                    long j = this.f39812n;
                    m11902b();
                    long j2 = this.f39814p;
                    long j3 = this.f39815q;
                    do {
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, i73.m4897a((i73) value, null, null, false, null, false, false, null, false, false, true, null, null, 0L, false, false, false, null, 129535)));
                    this.f39824z = e65.m2776G(this.f39799a, null, null, new u63(this, j39Var, j, j2, j3, null, (byte) 1), 3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m11908h() {
        Object value;
        if (this.f39820v) {
            mg8 mg8Var = this.f39809k;
            j39 j39Var = ((i73) mg8Var.getValue()).f13937a;
            if (j39Var != null) {
                if (nl8.m7654p0(j39Var.f15651a)) {
                    j39Var = null;
                }
                if (j39Var != null) {
                    long j = this.f39812n;
                    long j2 = this.f39813o + 1;
                    this.f39813o = j2;
                    xf8 xf8Var = this.f39823y;
                    if (xf8Var != null) {
                        xf8Var.mo895i(null);
                    }
                    do {
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, i73.m4897a((i73) value, null, null, true, null, false, false, null, false, false, false, null, null, 0L, false, false, false, null, 131059)));
                    this.f39823y = e65.m2776G(this.f39799a, null, null, new t63(this, j39Var, j, j2, null, (byte) 1), 3);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00e3 A[Catch: all -> 0x01a0, LOOP:0: B:44:0x00e3->B:77:?, LOOP_START, TryCatch #0 {all -> 0x01a0, blocks: (B:12:0x0030, B:38:0x00c9, B:40:0x00d9, B:42:0x00df, B:44:0x00e3, B:47:0x0117, B:49:0x011b, B:52:0x015f, B:53:0x0164, B:54:0x0165), top: B:73:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0117 A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:12:0x0030, B:38:0x00c9, B:40:0x00d9, B:42:0x00df, B:44:0x00e3, B:47:0x0117, B:49:0x011b, B:52:0x015f, B:53:0x0164, B:54:0x0165), top: B:73:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x011b A[Catch: all -> 0x01a0, LOOP:1: B:49:0x011b->B:79:?, LOOP_START, TryCatch #0 {all -> 0x01a0, blocks: (B:12:0x0030, B:38:0x00c9, B:40:0x00d9, B:42:0x00df, B:44:0x00e3, B:47:0x0117, B:49:0x011b, B:52:0x015f, B:53:0x0164, B:54:0x0165), top: B:73:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x015f A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:12:0x0030, B:38:0x00c9, B:40:0x00d9, B:42:0x00df, B:44:0x00e3, B:47:0x0117, B:49:0x011b, B:52:0x015f, B:53:0x0164, B:54:0x0165), top: B:73:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x016d A[LOOP:2: B:57:0x016d->B:81:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:67:0x01aa A[LOOP:3: B:67:0x01aa->B:83:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01a2, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a3, code lost:
    
        r9 = r4;
     */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11909i(boolean r34, p000.pn1 r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 477
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.x63.m11909i(boolean, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: j */
    public final void m11910j(Integer num) {
        Object value;
        if (num != null && !zl5.m13005E(15, 30, 60).contains(num)) {
            fr2.m3618q("Failed requirement.");
            return;
        }
        xf8 xf8Var = this.f39797A;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f39797A = null;
        long j = this.f39816r + 1;
        this.f39816r = j;
        mg8 mg8Var = this.f39809k;
        Integer num2 = ((i73) mg8Var.getValue()).f13937a != null ? num : null;
        do {
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, i73.m4897a((i73) value, null, null, false, null, false, false, null, false, false, false, null, num2, 0L, false, false, false, null, 129023)));
        if (num2 == null) {
            return;
        }
        this.f39797A = e65.m2776G(this.f39799a, null, null, new C0082c5((Object) this, (Object) num2, j, (nn1) null, (byte) 9), 3);
    }
}
