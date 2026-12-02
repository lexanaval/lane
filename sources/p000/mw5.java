package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mw5 {

    /* JADX INFO: renamed from: a */
    public final ct7 f22868a;

    /* JADX INFO: renamed from: b */
    public final ce5 f22869b;

    /* JADX INFO: renamed from: c */
    public final de5 f22870c;

    /* JADX INFO: renamed from: d */
    public final ae5 f22871d;

    /* JADX INFO: renamed from: e */
    public final ce5 f22872e;

    /* JADX INFO: renamed from: f */
    public float f22873f;

    /* JADX INFO: renamed from: g */
    public int f22874g;

    /* JADX INFO: renamed from: h */
    public int f22875h;

    /* JADX INFO: renamed from: i */
    public int f22876i;

    /* JADX INFO: renamed from: j */
    public int f22877j;

    /* JADX INFO: renamed from: k */
    public int f22878k;

    /* JADX INFO: renamed from: l */
    public boolean f22879l;

    /* JADX INFO: renamed from: m */
    public int f22880m;

    /* JADX INFO: renamed from: n */
    public final xh4 f22881n;

    /* JADX INFO: renamed from: o */
    public final j05 f22882o;

    public mw5(ct7 ct7Var, xh4 xh4Var, yw5 yw5Var) {
        this.f22868a = ct7Var;
        ce5 ce5Var = o04.f24623a;
        this.f22869b = new ce5();
        this.f22870c = new de5();
        int i = i04.f13578a;
        this.f22871d = new ae5();
        this.f22872e = new ce5();
        this.f22874g = -1;
        this.f22875h = Integer.MAX_VALUE;
        this.f22876i = Integer.MIN_VALUE;
        this.f22881n = xh4Var;
        this.f22882o = new j05(yw5Var);
    }

    /* JADX INFO: renamed from: a */
    public final int m7343a(j05 j05Var, int i, boolean z) {
        List list;
        List list2;
        ce5 ce5Var = this.f22872e;
        if (ce5Var.m7395a(i)) {
            Object objM7396b = ce5Var.m7396b(i);
            objM7396b.getClass();
            return ((h51) objM7396b).f12182b;
        }
        ce5 ce5Var2 = this.f22869b;
        int i2 = 0;
        if (ce5Var2.m7395a(i)) {
            if (!z || (list2 = (List) ce5Var2.m7396b(i)) == null) {
                return -1;
            }
            int size = list2.size();
            while (i2 < size) {
                ((wh4) list2.get(i2)).mo8701a();
                i2++;
            }
            return -1;
        }
        b51 b51Var = new b51(this, j05Var, (byte) 0);
        long j = j05Var.m5409o().f34793u;
        xh4 xh4Var = (xh4) j05Var.f15464l;
        if (xh4Var == null) {
            z14.m12800N("state");
            throw null;
        }
        ce5Var2.m1685i(i, zl5.m13004D(xh4Var.m12144a(i, j, true, new mw4(b51Var, j05Var, (byte) 20))));
        if (!z || (list = (List) ce5Var2.m7396b(i)) == null) {
            return -1;
        }
        int size2 = list.size();
        while (i2 < size2) {
            ((wh4) list.get(i2)).mo8701a();
            i2++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7344b() {
        return (this.f22875h == Integer.MAX_VALUE || this.f22876i == Integer.MIN_VALUE) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: c */
    public final void m7345c(j05 j05Var, int i, int i2) {
        int i3;
        int i4;
        ce5 ce5Var = this.f22872e;
        h51 h51Var = (h51) ce5Var.m7396b(i);
        C0431ll c0431ll = h51.f12180c;
        if (h51Var != null) {
            h51Var.f12182b = i2;
            h51Var.f12181a = c0431ll;
        } else {
            h51Var = new h51();
            h51Var.f12181a = c0431ll;
            h51Var.f12182b = i2;
        }
        ce5Var.m1685i(i, h51Var);
        if (i > this.f22876i) {
            this.f22876i = i;
            this.f22878k -= i2;
        } else if (i < this.f22875h) {
            this.f22875h = i;
            this.f22877j -= i2;
        }
        if (Math.signum(this.f22873f) <= 0.0f) {
            if (this.f22878k > 0) {
                i3 = this.f22876i + 1;
                i4 = i3;
            } else {
                i4 = -1;
            }
        } else if (Math.signum(this.f22873f) <= 0.0f || this.f22877j <= 0) {
            i4 = -1;
        } else {
            i3 = this.f22875h - 1;
            i4 = i3;
        }
        if (i4 > 0 && i4 != -1 && i4 < this.f22880m) {
            b51 b51Var = new b51(this, j05Var, (byte) 1);
            long j = j05Var.m5409o().f34793u;
            xh4 xh4Var = (xh4) j05Var.f15464l;
            if (xh4Var == null) {
                z14.m12800N("state");
                throw null;
            }
            this.f22869b.m1685i(i4, zl5.m13004D(xh4Var.m12144a(i4, j, true, new mw4(b51Var, j05Var, (byte) 20))));
        }
        m7350h();
    }

    /* JADX INFO: renamed from: d */
    public final void m7346d(j05 j05Var, int i, int i2, int i3, int i4, int i5, float f, boolean z) {
        int i6;
        int i7;
        boolean z2 = Math.signum(f) == Math.signum(this.f22873f);
        if (!z) {
            if (!z2 || this.f22879l) {
                this.f22877j = i3 - i5;
                this.f22875h = i;
            } else {
                int iM5435C = j15.m5435C(Math.abs(f)) + this.f22877j;
                int i8 = i3 - i5;
                if (iM5435C > i8) {
                    iM5435C = i8;
                }
                this.f22877j = iM5435C;
            }
            while (this.f22877j > 0 && (i6 = this.f22875h) > 0) {
                int iM7343a = m7343a(j05Var, this.f22875h - 1, i6 + (-1) == i + (-1) && f != 0.0f && Math.abs(f) >= ((float) i5));
                if (iM7343a == -1) {
                    return;
                }
                this.f22875h--;
                this.f22877j -= iM7343a;
            }
            return;
        }
        if (!z2 || this.f22879l) {
            this.f22878k = i3 - i4;
            this.f22876i = i2;
        } else {
            int iM5435C2 = j15.m5435C(Math.abs(f)) + this.f22878k;
            int i9 = i3 - i4;
            if (iM5435C2 > i9) {
                iM5435C2 = i9;
            }
            this.f22878k = iM5435C2;
        }
        while (this.f22878k > 0 && (i7 = this.f22876i) != -1 && i7 < this.f22880m - 1) {
            int iM7343a2 = m7343a(j05Var, this.f22876i + 1, i7 + 1 == i2 + 1 && f != 0.0f && Math.abs(f) >= ((float) i4));
            if (iM7343a2 == -1) {
                return;
            }
            this.f22876i++;
            this.f22878k -= iM7343a2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7347e(float f, tw5 tw5Var) {
        mw5 mw5Var;
        boolean z;
        int i;
        int i2;
        int i3;
        j05 j05Var = this.f22882o;
        j05Var.f15463k = tw5Var;
        j05Var.f15464l = this.f22881n;
        float f2 = -f;
        m7350h();
        if (j05Var.m5407m()) {
            du4.m2565y(j05Var.m5409o());
            j05Var.m5409o();
            this.f22880m = j05Var.m5412r();
            int iM5405k = j05Var.m5405k();
            int iM5408n = j05Var.m5408n();
            int iM5412r = j05Var.m5412r();
            int iM5411q = j05Var.m5411q();
            int iM5410p = j05Var.m5410p();
            ce5 ce5Var = this.f22872e;
            if (f2 <= 0.0f) {
                this.f22877j = 0 - iM5411q;
                this.f22875h = iM5405k;
                while (this.f22877j > 0 && (i3 = this.f22875h) > 0 && ce5Var.m7395a(i3 - 1)) {
                    Object objM7396b = ce5Var.m7396b(this.f22875h - 1);
                    objM7396b.getClass();
                    int i4 = ((h51) objM7396b).f12182b;
                    this.f22875h--;
                    this.f22877j -= i4;
                }
                m7348f(0, this.f22875h - 1);
            } else {
                this.f22878k = 0 - iM5410p;
                this.f22876i = iM5408n;
                while (this.f22878k > 0 && (i2 = this.f22876i) < iM5412r - 1 && ce5Var.m7395a(i2 + 1)) {
                    Object objM7396b2 = ce5Var.m7396b(this.f22876i + 1);
                    objM7396b2.getClass();
                    int i5 = ((h51) objM7396b2).f12182b;
                    this.f22876i++;
                    this.f22878k -= i5;
                }
                m7348f(this.f22876i + 1, iM5412r - 1);
            }
        }
        if (j05Var.m5407m()) {
            du4.m2565y(j05Var.m5409o());
            if (j05Var.m5409o().f34792t != null) {
                i = ((dx5) this.f22868a.f5083j).f6851o;
                z = false;
            } else {
                z = false;
                i = 0;
            }
            mw5Var = this;
            mw5Var.m7346d(j05Var, j05Var.m5405k(), j05Var.m5408n(), i, j05Var.m5410p(), j05Var.m5411q(), f2, f2 <= 0.0f ? true : z);
        } else {
            mw5Var = this;
        }
        mw5Var.f22873f = f2;
        mw5Var.m7350h();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00f5 A[EDGE_INSN: B:102:0x00f5->B:59:0x00f5 BREAK  A[LOOP:4: B:45:0x00c1->B:58:0x00f2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[LOOP:0: B:5:0x0020->B:18:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f2 A[LOOP:4: B:45:0x00c1->B:58:0x00f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x0063 A[EDGE_INSN: B:88:0x0063->B:20:0x0063 BREAK  A[LOOP:0: B:5:0x0020->B:18:0x0056], SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public final void m7348f(int i, int i2) {
        char c;
        long j;
        long j2;
        long j3;
        char c2;
        int[] iArr;
        long[] jArr;
        int i3;
        char c3;
        int i4;
        de5 de5Var = this.f22870c;
        de5Var.m2346b();
        ce5 ce5Var = this.f22869b;
        int[] iArr2 = ce5Var.f23082b;
        long[] jArr2 = ce5Var.f23081a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i5 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j4 = jArr2[i5];
                c = 7;
                j3 = -9187201950435737472L;
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i5 != length) {
                        break;
                        break;
                    }
                    i5++;
                } else {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((j4 & 255) < 128 && i <= (i4 = iArr2[(i5 << 3) + i7]) && i4 <= i2) {
                            de5Var.m2345a(i4);
                        }
                        j4 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    } else if (i5 != length) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        } else {
            c = 7;
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
        }
        ae5 ae5Var = this.f22871d;
        int[] iArr3 = ae5Var.f629b;
        long[] jArr3 = ae5Var.f628a;
        int length2 = jArr3.length - 2;
        if (length2 >= 0) {
            int i8 = 0;
            while (true) {
                long j5 = jArr3[i8];
                if ((((~j5) << c) & j5 & j3) != j3) {
                    int i9 = 8 - ((~(i8 - length2)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j5 & j2) < j) {
                            c3 = c;
                            int i11 = iArr3[(i8 << 3) + i10];
                            if (i <= i11 && i11 <= i2) {
                                de5Var.m2345a(i11);
                            }
                        } else {
                            c3 = c;
                        }
                        j5 >>= 8;
                        i10++;
                        c = c3;
                    }
                    c2 = c;
                    if (i9 != 8) {
                        break;
                    }
                } else {
                    c2 = c;
                }
                if (i8 == length2) {
                    break;
                }
                i8++;
                c = c2;
            }
        } else {
            c2 = c;
        }
        ce5 ce5Var2 = this.f22872e;
        int[] iArr4 = ce5Var2.f23082b;
        long[] jArr4 = ce5Var2.f23081a;
        int length3 = jArr4.length - 2;
        if (length3 >= 0) {
            int i12 = 0;
            while (true) {
                long j6 = jArr4[i12];
                if ((((~j6) << c2) & j6 & j3) == j3) {
                    if (i12 != length3) {
                        break;
                        break;
                    }
                    i12++;
                } else {
                    int i13 = 8 - ((~(i12 - length3)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((j6 & j2) < j && i <= (i3 = iArr4[(i12 << 3) + i14]) && i3 <= i2) {
                            de5Var.m2345a(i3);
                        }
                        j6 >>= 8;
                    }
                    if (i13 != 8) {
                        break;
                    } else if (i12 != length3) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
        }
        int[] iArr5 = de5Var.f5946b;
        long[] jArr5 = de5Var.f5945a;
        int length4 = jArr5.length - 2;
        if (length4 < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j7 = jArr5[i15];
            if ((((~j7) << c2) & j7 & j3) != j3) {
                int i16 = 8 - ((~(i15 - length4)) >>> 31);
                int i17 = 0;
                while (i17 < i16) {
                    if ((j7 & j2) < j) {
                        int i18 = iArr5[(i15 << 3) + i17];
                        List list = (List) ce5Var.m1683g(i18);
                        if (list != null) {
                            int size = list.size();
                            for (int i19 = 0; i19 < size; i19++) {
                                ((wh4) list.get(i19)).cancel();
                            }
                        }
                        int iM261c = ae5Var.m261c(i18);
                        if (iM261c >= 0) {
                            ae5Var.f632e--;
                            long[] jArr6 = ae5Var.f628a;
                            int i20 = ae5Var.f631d;
                            int i21 = iM261c >> 3;
                            int i22 = (iM261c & 7) << 3;
                            long j8 = (jArr6[i21] & (~(j2 << i22))) | (254 << i22);
                            jArr6[i21] = j8;
                            jArr6[(((iM261c - 7) & i20) + (i20 & 7)) >> 3] = j8;
                        }
                        ce5Var2.m1683g(i18);
                    } else {
                        iArr5 = iArr5;
                        jArr5 = jArr5;
                    }
                    j7 >>= 8;
                    i17++;
                    iArr5 = iArr5;
                    jArr5 = jArr5;
                }
                iArr = iArr5;
                jArr = jArr5;
                if (i16 != 8) {
                    return;
                }
            } else {
                iArr = iArr5;
                jArr = jArr5;
            }
            if (i15 == length4) {
                return;
            }
            i15++;
            iArr5 = iArr;
            jArr5 = jArr;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m7349g() {
        this.f22875h = Integer.MAX_VALUE;
        this.f22876i = Integer.MIN_VALUE;
        this.f22877j = 0;
        this.f22878k = 0;
        this.f22879l = false;
        this.f22871d.m259a();
        this.f22872e.m1679c();
        ce5 ce5Var = this.f22869b;
        long[] jArr = ce5Var.f23081a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = ce5Var.f23082b[i4];
                        List list = (List) ce5Var.f23083c[i4];
                        int size = list.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            ((wh4) list.get(i6)).cancel();
                        }
                        ce5Var.m1684h(i4);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m7350h() {
        dz0.m2653h0(this.f22877j, "prefetchWindowStartExtraSpace");
        dz0.m2653h0(this.f22878k, "prefetchWindowEndExtraSpace");
        dz0.m2653h0(this.f22875h, "prefetchWindowStartIndex");
        dz0.m2653h0(this.f22876i, "prefetchWindowEndIndex");
    }
}
