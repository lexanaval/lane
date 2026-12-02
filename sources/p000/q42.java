package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q42 extends tg8 implements jg8 {

    /* JADX INFO: renamed from: j */
    public final w73 f28328j;

    /* JADX INFO: renamed from: k */
    public final zd8 f28329k;

    /* JADX INFO: renamed from: l */
    public p42 f28330l = new p42(sd8.m9761h().mo2857g());

    public q42(w73 w73Var, zd8 zd8Var) {
        this.f28328j = w73Var;
        this.f28329k = zd8Var;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: a */
    public final ug8 mo2374a() {
        return this.f28330l;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: f */
    public final void mo2375f(ug8 ug8Var) {
        this.f28330l = (p42) ug8Var;
    }

    @Override // p000.jg8
    public final Object getValue() {
        y73 y73VarMo1705e = sd8.m9761h().mo1705e();
        if (y73VarMo1705e != null) {
            y73VarMo1705e.mo37c(this);
        }
        nd8 nd8VarM9761h = sd8.m9761h();
        return m8641h((p42) sd8.m9760g(this.f28330l, nd8VarM9761h), nd8VarM9761h, true, this.f28328j).f26800f;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0095 A[Catch: all -> 0x00ab, LOOP:1: B:14:0x0045->B:28:0x0095, LOOP_END, TryCatch #3 {all -> 0x00ab, blocks: (B:8:0x0023, B:10:0x002f, B:11:0x0037, B:14:0x0045, B:16:0x0055, B:18:0x0061, B:20:0x006b, B:22:0x0083, B:24:0x0089, B:28:0x0095, B:29:0x0098), top: B:94:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0098 A[EDGE_INSN: B:99:0x0098->B:29:0x0098 BREAK  A[LOOP:1: B:14:0x0045->B:28:0x0095], SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public final p42 m8641h(p42 p42Var, nd8 nd8Var, boolean z, w73 w73Var) {
        p42 p42Var2;
        zd8 zd8Var;
        int i;
        if (p42Var.m8314d(this, nd8Var)) {
            if (z) {
                kf5 kf5VarM270a = ae8.m270a();
                Object[] objArr = kf5VarM270a.f17776i;
                int i2 = kf5VarM270a.f17778k;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((j93) objArr[i3]).m5537b();
                }
                try {
                    le5 le5Var = p42Var.f26799e;
                    j05 j05Var = ae8.f651a;
                    u04 u04Var = (u04) j05Var.get();
                    if (u04Var == null) {
                        u04Var = new u04();
                        j05Var.m5398C(u04Var);
                    }
                    int i4 = u04Var.f34938a;
                    Object[] objArr2 = le5Var.f19640b;
                    int[] iArr = le5Var.f19641c;
                    long[] jArr = le5Var.f19639a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i5 != length) {
                                    break;
                                    break;
                                }
                                i5++;
                            } else {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                int i8 = 0;
                                while (i8 < i7) {
                                    if ((j & 255) < 128) {
                                        int i9 = (i5 << 3) + i8;
                                        sg8 sg8Var = (sg8) objArr2[i9];
                                        i = i6;
                                        u04Var.f34938a = i4 + iArr[i9];
                                        y73 y73VarMo1705e = nd8Var.mo1705e();
                                        if (y73VarMo1705e != null) {
                                            y73VarMo1705e.mo37c(sg8Var);
                                        }
                                    } else {
                                        i = i6;
                                    }
                                    j >>= i;
                                    i8++;
                                    i6 = i;
                                }
                                if (i7 != i6) {
                                    break;
                                }
                                if (i5 != length) {
                                    break;
                                }
                                i5++;
                            }
                        }
                    }
                    u04Var.f34938a = i4;
                } finally {
                    Object[] objArr3 = kf5VarM270a.f17776i;
                    int i10 = kf5VarM270a.f17778k;
                    for (int i11 = 0; i11 < i10; i11++) {
                        ((j93) objArr3[i11]).m5536a();
                    }
                }
            }
            return p42Var;
        }
        le5 le5Var2 = new le5();
        j05 j05Var2 = ae8.f651a;
        u04 u04Var2 = (u04) j05Var2.get();
        if (u04Var2 == null) {
            u04Var2 = new u04();
            j05Var2.m5398C(u04Var2);
        }
        u04 u04Var3 = u04Var2;
        int i12 = u04Var3.f34938a;
        kf5 kf5VarM270a2 = ae8.m270a();
        Object[] objArr4 = kf5VarM270a2.f17776i;
        int i13 = kf5VarM270a2.f17778k;
        for (int i14 = 0; i14 < i13; i14++) {
            ((j93) objArr4[i14]).m5537b();
        }
        try {
            u04Var3.f34938a = i12 + 1;
            Object objM4157e = gm7.m4157e(new o42((byte) 0, i12, this, u04Var3, le5Var2), w73Var);
            u04Var3.f34938a = i12;
            Object[] objArr5 = kf5VarM270a2.f17776i;
            int i15 = kf5VarM270a2.f17778k;
            for (int i16 = 0; i16 < i15; i16++) {
                ((j93) objArr5[i16]).m5536a();
            }
            Object obj = sd8.f32154c;
            synchronized (obj) {
                nd8 nd8VarM9761h = sd8.m9761h();
                Object obj2 = p42Var.f26800f;
                if (obj2 == p42.f26796h || (zd8Var = this.f28329k) == null || !zd8Var.mo2373h(objM4157e, obj2)) {
                    p42 p42Var3 = this.f28330l;
                    synchronized (obj) {
                        ug8 ug8VarM9764k = sd8.m9764k(p42Var3, this);
                        ug8VarM9764k.mo2575a(p42Var3);
                        ug8VarM9764k.f35652a = nd8VarM9761h.mo2857g();
                        p42Var2 = (p42) ug8VarM9764k;
                        p42Var2.f26799e = le5Var2;
                        p42Var2.f26801g = p42Var2.m8315e(this, nd8VarM9761h);
                        p42Var2.f26800f = objM4157e;
                    }
                    return p42Var2;
                }
                p42Var.f26799e = le5Var2;
                p42Var.f26801g = p42Var.m8315e(this, nd8VarM9761h);
                p42Var2 = p42Var;
            }
            u04 u04Var4 = (u04) ae8.f651a.get();
            if (u04Var4 == null || u04Var4.f34938a != 0) {
                return p42Var2;
            }
            sd8.m9761h().mo1710m();
            synchronized (obj) {
                nd8 nd8VarM9761h2 = sd8.m9761h();
                p42Var2.f26797c = nd8VarM9761h2.mo2857g();
                p42Var2.f26798d = nd8VarM9761h2.mo1706h();
                return p42Var2;
            }
        } catch (Throwable th) {
            Object[] objArr6 = kf5VarM270a2.f17776i;
            int i17 = kf5VarM270a2.f17778k;
            for (int i18 = 0; i18 < i17; i18++) {
                ((j93) objArr6[i18]).m5536a();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    public final p42 m8642i() {
        nd8 nd8VarM9761h = sd8.m9761h();
        return m8641h((p42) sd8.m9760g(this.f28330l, nd8VarM9761h), nd8VarM9761h, false, this.f28328j);
    }

    public final String toString() {
        p42 p42Var = (p42) sd8.m9759f(this.f28330l);
        return "DerivedState(value=" + (p42Var.m8314d(this, sd8.m9761h()) ? String.valueOf(p42Var.f26800f) : "<Not calculated>") + ")@" + hashCode();
    }
}
