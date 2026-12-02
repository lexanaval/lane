package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ev4 extends l36 implements o15, InterfaceC0870xf, nc5 {

    /* JADX INFO: renamed from: D */
    public boolean f8447D;

    /* JADX INFO: renamed from: E */
    public final cv4 f8448E;

    /* JADX INFO: renamed from: G */
    public Object f8450G;

    /* JADX INFO: renamed from: I */
    public final cv4 f8452I;

    /* JADX INFO: renamed from: J */
    public final cv4 f8453J;

    /* JADX INFO: renamed from: K */
    public boolean f8454K;

    /* JADX INFO: renamed from: n */
    public final xe4 f8455n;

    /* JADX INFO: renamed from: o */
    public boolean f8456o;

    /* JADX INFO: renamed from: s */
    public boolean f8460s;

    /* JADX INFO: renamed from: t */
    public boolean f8461t;

    /* JADX INFO: renamed from: u */
    public boolean f8462u;

    /* JADX INFO: renamed from: v */
    public nl1 f8463v;

    /* JADX INFO: renamed from: x */
    public y73 f8465x;

    /* JADX INFO: renamed from: y */
    public dd3 f8466y;

    /* JADX INFO: renamed from: p */
    public int f8457p = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: q */
    public int f8458q = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: r */
    public re4 f8459r = re4.f30361k;

    /* JADX INFO: renamed from: w */
    public long f8464w = 0;

    /* JADX INFO: renamed from: z */
    public dv4 f8467z = dv4.f6746k;

    /* JADX INFO: renamed from: A */
    public final ue4 f8444A = new ue4(this, (byte) 1);

    /* JADX INFO: renamed from: B */
    public final kf5 f8445B = new kf5(0, new ev4[16]);

    /* JADX INFO: renamed from: C */
    public boolean f8446C = true;

    /* JADX INFO: renamed from: F */
    public boolean f8449F = true;

    /* JADX INFO: renamed from: H */
    public long f8451H = ol1.m8072b(0, 0, 0, 0, 15);

    /* JADX WARN: Type inference failed for: r0v6, types: [cv4] */
    /* JADX WARN: Type inference failed for: r5v4, types: [cv4] */
    /* JADX WARN: Type inference failed for: r5v5, types: [cv4] */
    public ev4(xe4 xe4Var) {
        this.f8455n = xe4Var;
        final byte b = 1;
        final byte b2 = 0;
        this.f8448E = new w73(this) { // from class: cv4

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ev4 f5146j;

            {
                this.f5146j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                zu4 zu4VarMo5173h1;
                byte b3 = b2;
                dc9 dc9Var = dc9.f5870a;
                pe5 pe5Var = null;
                placementScope = null;
                placementScope = null;
                k36 placementScope = null;
                ev4 ev4Var = this.f5146j;
                switch (b3) {
                    case 0:
                        xe4 xe4Var2 = ev4Var.f8455n;
                        xe4Var2.f40190h = 0;
                        te4 te4Var = xe4Var2.f40183a;
                        kf5 kf5VarM10203A = te4Var.m10203A();
                        Object[] objArr = kf5VarM10203A.f17776i;
                        int i = kf5VarM10203A.f17778k;
                        for (int i2 = 0; i2 < i; i2++) {
                            ev4 ev4Var2 = ((te4) objArr[i2]).f33829O.f40199q;
                            ev4Var2.getClass();
                            ev4Var2.f8457p = ev4Var2.f8458q;
                            ev4Var2.f8458q = Integer.MAX_VALUE;
                            if (ev4Var2.f8459r == re4.f30360j) {
                                ev4Var2.f8459r = re4.f30361k;
                            }
                        }
                        kf5 kf5VarM10203A2 = te4Var.m10203A();
                        Object[] objArr2 = kf5VarM10203A2.f17776i;
                        int i3 = kf5VarM10203A2.f17778k;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ev4 ev4Var3 = ((te4) objArr2[i4]).f33829O.f40199q;
                            ev4Var3.getClass();
                            ev4Var3.f8444A.f35555d = false;
                        }
                        xy3 xy3Var = ev4Var.mo3185e().f42526l0;
                        if (xy3Var == null) {
                            fr2.m3619r("Expected lookahead delegate");
                            return null;
                        }
                        ne5 ne5Var = (ne5) te4Var.m10245n();
                        int i5 = ((kf5) ne5Var.f23723j).f17778k;
                        for (int i6 = 0; i6 < i5; i6++) {
                            te4 te4Var2 = (te4) ne5Var.get(i6);
                            zu4 zu4VarMo5173h2 = ((im5) te4Var2.f33828N.f13142e).mo5173h1();
                            if (zu4VarMo5173h2 != null) {
                                if (zu4VarMo5173h2.f40908w) {
                                    if (pe5Var == null) {
                                        pe5Var = new pe5();
                                    }
                                    pe5Var.m8393a(te4Var2);
                                }
                                zu4VarMo5173h2.f40908w = xy3Var.f40908w;
                            }
                        }
                        xy3Var.mo5151C0().mo279d();
                        ne5 ne5Var2 = (ne5) te4Var.m10245n();
                        int i7 = ((kf5) ne5Var2.f23723j).f17778k;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= i7) {
                                kf5 kf5VarM10203A3 = te4Var.m10203A();
                                Object[] objArr3 = kf5VarM10203A3.f17776i;
                                int i9 = kf5VarM10203A3.f17778k;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    ev4 ev4Var4 = ((te4) objArr3[i10]).f33829O.f40199q;
                                    ev4Var4.getClass();
                                    int i11 = ev4Var4.f8457p;
                                    int i12 = ev4Var4.f8458q;
                                    if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                                        ev4Var4.m3189p0(true);
                                    }
                                }
                                kf5 kf5VarM10203A4 = te4Var.m10203A();
                                Object[] objArr4 = kf5VarM10203A4.f17776i;
                                int i13 = kf5VarM10203A4.f17778k;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    ev4 ev4Var5 = ((te4) objArr4[i14]).f33829O.f40199q;
                                    ev4Var5.getClass();
                                    ue4 ue4Var = ev4Var5.f8444A;
                                    ue4Var.f35556e = ue4Var.f35555d;
                                }
                                return dc9Var;
                            }
                            te4 te4Var3 = (te4) ne5Var2.get(i8);
                            boolean z = pe5Var != null && pe5Var.m8397e(te4Var3);
                            zu4 zu4VarMo5173h3 = ((im5) te4Var3.f33828N.f13142e).mo5173h1();
                            if (zu4VarMo5173h3 != null) {
                                zu4VarMo5173h3.f40908w = z;
                            }
                            i8++;
                        }
                        break;
                    case 1:
                        zu4 zu4VarMo5173h4 = ev4Var.f8455n.m12100a().mo5173h1();
                        zu4VarMo5173h4.getClass();
                        zu4VarMo5173h4.mo30s(ev4Var.f8451H);
                        return dc9Var;
                    default:
                        xe4 xe4Var3 = ev4Var.f8455n;
                        if (j15.m5465u(xe4Var3.f40183a) || xe4Var3.f40185c) {
                            im5 im5Var = xe4Var3.m12100a().f14789E;
                            if (im5Var != null) {
                                placementScope = im5Var.f40909x;
                            }
                        } else {
                            im5 im5Var2 = xe4Var3.m12100a().f14789E;
                            if (im5Var2 != null && (zu4VarMo5173h1 = im5Var2.mo5173h1()) != null) {
                                placementScope = zu4VarMo5173h1.f40909x;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = we4.m11489a(xe4Var3.f40183a).getPlacementScope();
                        }
                        zu4 zu4VarMo5173h5 = xe4Var3.m12100a().mo5173h1();
                        zu4VarMo5173h5.getClass();
                        k36.m5997i(placementScope, zu4VarMo5173h5, ev4Var.f8464w);
                        return dc9Var;
                }
            }
        };
        this.f8450G = xe4Var.f40198p.f29730A;
        this.f8452I = new w73(this) { // from class: cv4

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ev4 f5146j;

            {
                this.f5146j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                zu4 zu4VarMo5173h1;
                byte b3 = b;
                dc9 dc9Var = dc9.f5870a;
                pe5 pe5Var = null;
                placementScope = null;
                placementScope = null;
                k36 placementScope = null;
                ev4 ev4Var = this.f5146j;
                switch (b3) {
                    case 0:
                        xe4 xe4Var2 = ev4Var.f8455n;
                        xe4Var2.f40190h = 0;
                        te4 te4Var = xe4Var2.f40183a;
                        kf5 kf5VarM10203A = te4Var.m10203A();
                        Object[] objArr = kf5VarM10203A.f17776i;
                        int i = kf5VarM10203A.f17778k;
                        for (int i2 = 0; i2 < i; i2++) {
                            ev4 ev4Var2 = ((te4) objArr[i2]).f33829O.f40199q;
                            ev4Var2.getClass();
                            ev4Var2.f8457p = ev4Var2.f8458q;
                            ev4Var2.f8458q = Integer.MAX_VALUE;
                            if (ev4Var2.f8459r == re4.f30360j) {
                                ev4Var2.f8459r = re4.f30361k;
                            }
                        }
                        kf5 kf5VarM10203A2 = te4Var.m10203A();
                        Object[] objArr2 = kf5VarM10203A2.f17776i;
                        int i3 = kf5VarM10203A2.f17778k;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ev4 ev4Var3 = ((te4) objArr2[i4]).f33829O.f40199q;
                            ev4Var3.getClass();
                            ev4Var3.f8444A.f35555d = false;
                        }
                        xy3 xy3Var = ev4Var.mo3185e().f42526l0;
                        if (xy3Var == null) {
                            fr2.m3619r("Expected lookahead delegate");
                            return null;
                        }
                        ne5 ne5Var = (ne5) te4Var.m10245n();
                        int i5 = ((kf5) ne5Var.f23723j).f17778k;
                        for (int i6 = 0; i6 < i5; i6++) {
                            te4 te4Var2 = (te4) ne5Var.get(i6);
                            zu4 zu4VarMo5173h2 = ((im5) te4Var2.f33828N.f13142e).mo5173h1();
                            if (zu4VarMo5173h2 != null) {
                                if (zu4VarMo5173h2.f40908w) {
                                    if (pe5Var == null) {
                                        pe5Var = new pe5();
                                    }
                                    pe5Var.m8393a(te4Var2);
                                }
                                zu4VarMo5173h2.f40908w = xy3Var.f40908w;
                            }
                        }
                        xy3Var.mo5151C0().mo279d();
                        ne5 ne5Var2 = (ne5) te4Var.m10245n();
                        int i7 = ((kf5) ne5Var2.f23723j).f17778k;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= i7) {
                                kf5 kf5VarM10203A3 = te4Var.m10203A();
                                Object[] objArr3 = kf5VarM10203A3.f17776i;
                                int i9 = kf5VarM10203A3.f17778k;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    ev4 ev4Var4 = ((te4) objArr3[i10]).f33829O.f40199q;
                                    ev4Var4.getClass();
                                    int i11 = ev4Var4.f8457p;
                                    int i12 = ev4Var4.f8458q;
                                    if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                                        ev4Var4.m3189p0(true);
                                    }
                                }
                                kf5 kf5VarM10203A4 = te4Var.m10203A();
                                Object[] objArr4 = kf5VarM10203A4.f17776i;
                                int i13 = kf5VarM10203A4.f17778k;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    ev4 ev4Var5 = ((te4) objArr4[i14]).f33829O.f40199q;
                                    ev4Var5.getClass();
                                    ue4 ue4Var = ev4Var5.f8444A;
                                    ue4Var.f35556e = ue4Var.f35555d;
                                }
                                return dc9Var;
                            }
                            te4 te4Var3 = (te4) ne5Var2.get(i8);
                            boolean z = pe5Var != null && pe5Var.m8397e(te4Var3);
                            zu4 zu4VarMo5173h3 = ((im5) te4Var3.f33828N.f13142e).mo5173h1();
                            if (zu4VarMo5173h3 != null) {
                                zu4VarMo5173h3.f40908w = z;
                            }
                            i8++;
                        }
                        break;
                    case 1:
                        zu4 zu4VarMo5173h4 = ev4Var.f8455n.m12100a().mo5173h1();
                        zu4VarMo5173h4.getClass();
                        zu4VarMo5173h4.mo30s(ev4Var.f8451H);
                        return dc9Var;
                    default:
                        xe4 xe4Var3 = ev4Var.f8455n;
                        if (j15.m5465u(xe4Var3.f40183a) || xe4Var3.f40185c) {
                            im5 im5Var = xe4Var3.m12100a().f14789E;
                            if (im5Var != null) {
                                placementScope = im5Var.f40909x;
                            }
                        } else {
                            im5 im5Var2 = xe4Var3.m12100a().f14789E;
                            if (im5Var2 != null && (zu4VarMo5173h1 = im5Var2.mo5173h1()) != null) {
                                placementScope = zu4VarMo5173h1.f40909x;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = we4.m11489a(xe4Var3.f40183a).getPlacementScope();
                        }
                        zu4 zu4VarMo5173h5 = xe4Var3.m12100a().mo5173h1();
                        zu4VarMo5173h5.getClass();
                        k36.m5997i(placementScope, zu4VarMo5173h5, ev4Var.f8464w);
                        return dc9Var;
                }
            }
        };
        final byte b3 = 2;
        this.f8453J = new w73(this) { // from class: cv4

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ev4 f5146j;

            {
                this.f5146j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                zu4 zu4VarMo5173h1;
                byte b4 = b3;
                dc9 dc9Var = dc9.f5870a;
                pe5 pe5Var = null;
                placementScope = null;
                placementScope = null;
                k36 placementScope = null;
                ev4 ev4Var = this.f5146j;
                switch (b4) {
                    case 0:
                        xe4 xe4Var2 = ev4Var.f8455n;
                        xe4Var2.f40190h = 0;
                        te4 te4Var = xe4Var2.f40183a;
                        kf5 kf5VarM10203A = te4Var.m10203A();
                        Object[] objArr = kf5VarM10203A.f17776i;
                        int i = kf5VarM10203A.f17778k;
                        for (int i2 = 0; i2 < i; i2++) {
                            ev4 ev4Var2 = ((te4) objArr[i2]).f33829O.f40199q;
                            ev4Var2.getClass();
                            ev4Var2.f8457p = ev4Var2.f8458q;
                            ev4Var2.f8458q = Integer.MAX_VALUE;
                            if (ev4Var2.f8459r == re4.f30360j) {
                                ev4Var2.f8459r = re4.f30361k;
                            }
                        }
                        kf5 kf5VarM10203A2 = te4Var.m10203A();
                        Object[] objArr2 = kf5VarM10203A2.f17776i;
                        int i3 = kf5VarM10203A2.f17778k;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ev4 ev4Var3 = ((te4) objArr2[i4]).f33829O.f40199q;
                            ev4Var3.getClass();
                            ev4Var3.f8444A.f35555d = false;
                        }
                        xy3 xy3Var = ev4Var.mo3185e().f42526l0;
                        if (xy3Var == null) {
                            fr2.m3619r("Expected lookahead delegate");
                            return null;
                        }
                        ne5 ne5Var = (ne5) te4Var.m10245n();
                        int i5 = ((kf5) ne5Var.f23723j).f17778k;
                        for (int i6 = 0; i6 < i5; i6++) {
                            te4 te4Var2 = (te4) ne5Var.get(i6);
                            zu4 zu4VarMo5173h2 = ((im5) te4Var2.f33828N.f13142e).mo5173h1();
                            if (zu4VarMo5173h2 != null) {
                                if (zu4VarMo5173h2.f40908w) {
                                    if (pe5Var == null) {
                                        pe5Var = new pe5();
                                    }
                                    pe5Var.m8393a(te4Var2);
                                }
                                zu4VarMo5173h2.f40908w = xy3Var.f40908w;
                            }
                        }
                        xy3Var.mo5151C0().mo279d();
                        ne5 ne5Var2 = (ne5) te4Var.m10245n();
                        int i7 = ((kf5) ne5Var2.f23723j).f17778k;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= i7) {
                                kf5 kf5VarM10203A3 = te4Var.m10203A();
                                Object[] objArr3 = kf5VarM10203A3.f17776i;
                                int i9 = kf5VarM10203A3.f17778k;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    ev4 ev4Var4 = ((te4) objArr3[i10]).f33829O.f40199q;
                                    ev4Var4.getClass();
                                    int i11 = ev4Var4.f8457p;
                                    int i12 = ev4Var4.f8458q;
                                    if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                                        ev4Var4.m3189p0(true);
                                    }
                                }
                                kf5 kf5VarM10203A4 = te4Var.m10203A();
                                Object[] objArr4 = kf5VarM10203A4.f17776i;
                                int i13 = kf5VarM10203A4.f17778k;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    ev4 ev4Var5 = ((te4) objArr4[i14]).f33829O.f40199q;
                                    ev4Var5.getClass();
                                    ue4 ue4Var = ev4Var5.f8444A;
                                    ue4Var.f35556e = ue4Var.f35555d;
                                }
                                return dc9Var;
                            }
                            te4 te4Var3 = (te4) ne5Var2.get(i8);
                            boolean z = pe5Var != null && pe5Var.m8397e(te4Var3);
                            zu4 zu4VarMo5173h3 = ((im5) te4Var3.f33828N.f13142e).mo5173h1();
                            if (zu4VarMo5173h3 != null) {
                                zu4VarMo5173h3.f40908w = z;
                            }
                            i8++;
                        }
                        break;
                    case 1:
                        zu4 zu4VarMo5173h4 = ev4Var.f8455n.m12100a().mo5173h1();
                        zu4VarMo5173h4.getClass();
                        zu4VarMo5173h4.mo30s(ev4Var.f8451H);
                        return dc9Var;
                    default:
                        xe4 xe4Var3 = ev4Var.f8455n;
                        if (j15.m5465u(xe4Var3.f40183a) || xe4Var3.f40185c) {
                            im5 im5Var = xe4Var3.m12100a().f14789E;
                            if (im5Var != null) {
                                placementScope = im5Var.f40909x;
                            }
                        } else {
                            im5 im5Var2 = xe4Var3.m12100a().f14789E;
                            if (im5Var2 != null && (zu4VarMo5173h1 = im5Var2.mo5173h1()) != null) {
                                placementScope = zu4VarMo5173h1.f40909x;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = we4.m11489a(xe4Var3.f40183a).getPlacementScope();
                        }
                        zu4 zu4VarMo5173h5 = xe4Var3.m12100a().mo5173h1();
                        zu4VarMo5173h5.getClass();
                        k36.m5997i(placementScope, zu4VarMo5173h5, ev4Var.f8464w);
                        return dc9Var;
                }
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006a A[Catch: all -> 0x0087, TryCatch #0 {all -> 0x0087, blocks: (B:3:0x0007, B:5:0x000d, B:7:0x0013, B:9:0x0018, B:10:0x001a, B:12:0x001e, B:13:0x0023, B:15:0x0032, B:17:0x0036, B:20:0x003c, B:19:0x003a, B:21:0x003f, B:23:0x0049, B:27:0x0052, B:29:0x007e, B:28:0x006a), top: B:34:0x0007 }] */
    /* JADX INFO: renamed from: A0 */
    public final void m3173A0(long j, y73 y73Var, dd3 dd3Var) throws Throwable {
        xe4 xe4Var = this.f8455n;
        te4 te4Var = xe4Var.f40183a;
        te4 te4Var2 = xe4Var.f40183a;
        try {
            te4 te4VarM10252u = te4Var.m10252u();
            pe4 pe4Var = te4VarM10252u != null ? te4VarM10252u.f33829O.f40186d : null;
            pe4 pe4Var2 = pe4.f27190l;
            if (pe4Var == pe4Var2) {
                xe4Var.f40185c = false;
            }
            if (te4Var2.f33839Y) {
                sy3.m9964a("place is called on a deactivated node");
            }
            xe4Var.f40186d = pe4Var2;
            this.f8461t = true;
            this.f8454K = false;
            if (!p04.m8246b(j, this.f8464w)) {
                if (xe4Var.f40196n || xe4Var.f40195m) {
                    xe4Var.f40188f = true;
                }
                m3191v0();
            }
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a = we4.m11489a(te4Var2);
            this.f8464w = j;
            if (xe4Var.f40188f) {
                xe4Var.m12107h(false);
                this.f8444A.f35558g = false;
                bw5 snapshotObserver = viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.getSnapshotObserver();
                snapshotObserver.f3348a.m4495d(this.f8453J, snapshotObserver.f3354g, te4Var2);
            } else {
                if (this.f8467z != dv4.f6746k) {
                    zu4 zu4VarMo5173h1 = xe4Var.m12100a().mo5173h1();
                    zu4VarMo5173h1.getClass();
                    zu4VarMo5173h1.m13143V0(p04.m8248d(j, zu4VarMo5173h1.f19047m));
                    m3193x0();
                } else {
                    xe4Var.m12107h(false);
                    this.f8444A.f35558g = false;
                    bw5 snapshotObserver2 = viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.getSnapshotObserver();
                    snapshotObserver2.f3348a.m4495d(this.f8453J, snapshotObserver2.f3354g, te4Var2);
                }
            }
            this.f8465x = y73Var;
            this.f8466y = dd3Var;
            xe4Var.f40186d = pe4.f27191m;
        } catch (Throwable th) {
            te4Var.m10228b0(th);
            throw null;
        }
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m3174B0(long j) throws Throwable {
        xe4 xe4Var = this.f8455n;
        te4 te4Var = xe4Var.f40183a;
        te4 te4Var2 = xe4Var.f40183a;
        try {
            if (te4Var.f33839Y) {
                sy3.m9964a("measure is called on a deactivated node");
            }
            te4 te4VarM10252u = te4Var2.m10252u();
            te4Var2.f33827M = te4Var2.f33827M || (te4VarM10252u != null && te4VarM10252u.f33827M);
            if (!te4Var2.f33829O.f40187e) {
                nl1 nl1Var = this.f8463v;
                if (nl1Var == null ? false : nl1.m7597b(nl1Var.f24018a, j)) {
                    ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = te4Var2.f33853v;
                    if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
                        viewTreeObserverOnGlobalLayoutListenerC0429lj.m6851k(te4Var2, true);
                    }
                    te4Var2.m10227a0();
                    return false;
                }
            }
            this.f8463v = new nl1(j);
            m6527j0(j);
            this.f8444A.f35557f = false;
            kf5 kf5VarM10203A = te4Var2.m10203A();
            Object[] objArr = kf5VarM10203A.f17776i;
            int i = kf5VarM10203A.f17778k;
            for (int i2 = 0; i2 < i; i2++) {
                ev4 ev4Var = ((te4) objArr[i2]).f33829O.f40199q;
                ev4Var.getClass();
                ev4Var.f8444A.f35554c = false;
            }
            long j2 = this.f8462u ? this.f19045k : -9223372034707292160L;
            this.f8462u = true;
            zu4 zu4VarMo5173h1 = xe4Var.m12100a().mo5173h1();
            if (zu4VarMo5173h1 == null) {
                sy3.m9965b("Lookahead result from lookaheadRemeasure cannot be null");
            }
            xe4Var.m12102c(j);
            m6526i0((((long) zu4VarMo5173h1.f19043i) << 32) | (((long) zu4VarMo5173h1.f19044j) & 4294967295L));
            return (((int) (j2 >> 32)) == zu4VarMo5173h1.f19043i && ((int) (j2 & 4294967295L)) == zu4VarMo5173h1.f19044j) ? false : true;
        } catch (Throwable th) {
            te4Var.m10228b0(th);
            throw null;
        }
    }

    @Override // p000.nc5
    /* JADX INFO: renamed from: D */
    public final void mo3175D(boolean z) {
        zu4 zu4VarMo5173h1;
        xe4 xe4Var = this.f8455n;
        zu4 zu4VarMo5173h2 = xe4Var.m12100a().mo5173h1();
        if (Boolean.valueOf(z).equals(zu4VarMo5173h2 != null ? Boolean.valueOf(zu4VarMo5173h2.f40905t) : null) || (zu4VarMo5173h1 = xe4Var.m12100a().mo5173h1()) == null) {
            return;
        }
        zu4VarMo5173h1.f40905t = z;
    }

    @Override // p000.InterfaceC0870xf
    /* JADX INFO: renamed from: F */
    public final void mo3176F(m41 m41Var) {
        kf5 kf5VarM10203A = this.f8455n.f40183a.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            ev4 ev4Var = ((te4) objArr[i2]).f33829O.f40199q;
            ev4Var.getClass();
            m41Var.mo37c(ev4Var);
        }
    }

    @Override // p000.InterfaceC0870xf
    /* JADX INFO: renamed from: I */
    public final void mo3177I() {
        this.f8447D = true;
        ue4 ue4Var = this.f8444A;
        ue4Var.m10697h();
        xe4 xe4Var = this.f8455n;
        boolean z = xe4Var.f40188f;
        te4 te4Var = xe4Var.f40183a;
        if (z) {
            kf5 kf5VarM10203A = te4Var.m10203A();
            Object[] objArr = kf5VarM10203A.f17776i;
            int i = kf5VarM10203A.f17778k;
            for (int i2 = 0; i2 < i; i2++) {
                te4 te4Var2 = (te4) objArr[i2];
                xe4 xe4Var2 = te4Var2.f33829O;
                if (xe4Var2.f40187e && te4Var2.m10250s() == re4.f30359i) {
                    ev4 ev4Var = xe4Var2.f40199q;
                    ev4Var.getClass();
                    ev4 ev4Var2 = xe4Var2.f40199q;
                    nl1 nl1Var = ev4Var2 != null ? ev4Var2.f8463v : null;
                    nl1Var.getClass();
                    if (ev4Var.m3174B0(nl1Var.f24018a)) {
                        te4.m10199W(te4Var, false, 7);
                    }
                }
            }
        }
        xy3 xy3Var = mo3185e().f42526l0;
        xy3Var.getClass();
        if (xe4Var.f40189g || (!this.f8460s && !xy3Var.f40908w && xe4Var.f40188f)) {
            xe4Var.f40188f = false;
            pe4 pe4Var = xe4Var.f40186d;
            xe4Var.f40186d = pe4.f27190l;
            xe4Var.m12108i(false);
            bw5 snapshotObserver = we4.m11489a(te4Var).getSnapshotObserver();
            snapshotObserver.f3348a.m4495d(this.f8448E, snapshotObserver.f3355h, te4Var);
            xe4Var.f40186d = pe4Var;
            if (xe4Var.f40195m && xy3Var.f40908w) {
                requestLayout();
            }
            xe4Var.f40189g = false;
        }
        if (ue4Var.f35555d) {
            ue4Var.f35556e = true;
        }
        if (ue4Var.f35553b && ue4Var.m10694e()) {
            ue4Var.m10696g();
        }
        this.f8447D = false;
    }

    @Override // p000.InterfaceC0870xf
    /* JADX INFO: renamed from: R */
    public final void mo3178R() {
        te4.m10199W(this.f8455n.f40183a, false, 7);
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: S */
    public final int mo26S(int i) {
        m3192w0();
        zu4 zu4VarMo5173h1 = this.f8455n.m12100a().mo5173h1();
        zu4VarMo5173h1.getClass();
        return zu4VarMo5173h1.mo26S(i);
    }

    @Override // p000.l36
    /* JADX INFO: renamed from: W */
    public final int mo3179W(AbstractC0685sf abstractC0685sf) {
        xe4 xe4Var = this.f8455n;
        te4 te4VarM10252u = xe4Var.f40183a.m10252u();
        pe4 pe4Var = te4VarM10252u != null ? te4VarM10252u.f33829O.f40186d : null;
        pe4 pe4Var2 = pe4.f27188j;
        ue4 ue4Var = this.f8444A;
        if (pe4Var == pe4Var2) {
            ue4Var.f35554c = true;
        } else {
            te4 te4VarM10252u2 = xe4Var.f40183a.m10252u();
            if ((te4VarM10252u2 != null ? te4VarM10252u2.f33829O.f40186d : null) == pe4.f27190l) {
                ue4Var.f35555d = true;
            }
        }
        this.f8460s = true;
        zu4 zu4VarMo5173h1 = xe4Var.m12100a().mo5173h1();
        zu4VarMo5173h1.getClass();
        int iMo3179W = zu4VarMo5173h1.mo3179W(abstractC0685sf);
        this.f8460s = false;
        return iMo3179W;
    }

    @Override // p000.l36
    /* JADX INFO: renamed from: X */
    public final int mo3180X() {
        zu4 zu4VarMo5173h1 = this.f8455n.m12100a().mo5173h1();
        zu4VarMo5173h1.getClass();
        return zu4VarMo5173h1.mo3180X();
    }

    @Override // p000.l36
    /* JADX INFO: renamed from: Z */
    public final int mo3181Z() {
        zu4 zu4VarMo5173h1 = this.f8455n.m12100a().mo5173h1();
        zu4VarMo5173h1.getClass();
        return zu4VarMo5173h1.mo3181Z();
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: a */
    public final int mo27a(int i) {
        m3192w0();
        zu4 zu4VarMo5173h1 = this.f8455n.m12100a().mo5173h1();
        zu4VarMo5173h1.getClass();
        return zu4VarMo5173h1.mo27a(i);
    }

    @Override // p000.InterfaceC0870xf
    /* JADX INFO: renamed from: c */
    public final ue4 mo3182c() {
        return this.f8444A;
    }

    @Override // p000.l36
    /* JADX INFO: renamed from: c0 */
    public final void mo3183c0(long j, float f, y73 y73Var) throws Throwable {
        m3173A0(j, y73Var, null);
    }

    @Override // p000.l36
    /* JADX INFO: renamed from: d0 */
    public final void mo3184d0(long j, float f, dd3 dd3Var) throws Throwable {
        m3173A0(j, null, dd3Var);
    }

    @Override // p000.InterfaceC0870xf
    /* JADX INFO: renamed from: e */
    public final yy3 mo3185e() {
        return (yy3) this.f8455n.f40183a.f33828N.f13141d;
    }

    @Override // p000.InterfaceC0870xf
    /* JADX INFO: renamed from: f */
    public final InterfaceC0870xf mo3186f() {
        xe4 xe4Var;
        te4 te4VarM10252u = this.f8455n.f40183a.m10252u();
        if (te4VarM10252u == null || (xe4Var = te4VarM10252u.f33829O) == null) {
            return null;
        }
        return xe4Var.f40199q;
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: l */
    public final int mo28l(int i) {
        m3192w0();
        zu4 zu4VarMo5173h1 = this.f8455n.m12100a().mo5173h1();
        zu4VarMo5173h1.getClass();
        return zu4VarMo5173h1.mo28l(i);
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m3187m0() {
        xe4 xe4Var = this.f8455n;
        return j15.m5465u(xe4Var.f40183a) || xe4Var.f40185c;
    }

    @Override // p000.InterfaceC0870xf
    /* JADX INFO: renamed from: n */
    public final int mo3188n() {
        return this.f8458q;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m3189p0(boolean z) {
        if (z) {
            if (m3187m0()) {
                return;
            }
        } else if (!m3187m0()) {
            return;
        }
        this.f8467z = dv4.f6746k;
        kf5 kf5VarM10203A = this.f8455n.f40183a.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            ev4 ev4Var = ((te4) objArr[i2]).f33829O.f40199q;
            ev4Var.getClass();
            ev4Var.m3189p0(true);
        }
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: q */
    public final int mo29q(int i) {
        m3192w0();
        zu4 zu4VarMo5173h1 = this.f8455n.m12100a().mo5173h1();
        zu4VarMo5173h1.getClass();
        return zu4VarMo5173h1.mo29q(i);
    }

    @Override // p000.InterfaceC0870xf
    public final void requestLayout() {
        this.f8455n.f40183a.m10224V(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    @Override // p000.o15
    /* JADX INFO: renamed from: s */
    public final l36 mo30s(long j) throws Throwable {
        re4 re4Var;
        xe4 xe4Var = this.f8455n;
        te4 te4Var = xe4Var.f40183a;
        te4 te4Var2 = xe4Var.f40183a;
        te4 te4VarM10252u = te4Var.m10252u();
        if ((te4VarM10252u != null ? te4VarM10252u.f33829O.f40186d : null) == pe4.f27188j) {
            xe4Var.f40184b = false;
        } else {
            te4 te4VarM10252u2 = te4Var2.m10252u();
            if ((te4VarM10252u2 != null ? te4VarM10252u2.f33829O.f40186d : null) == pe4.f27190l) {
                xe4Var.f40184b = false;
            }
        }
        te4 te4VarM10252u3 = te4Var2.m10252u();
        re4 re4Var2 = re4.f30361k;
        if (te4VarM10252u3 != null) {
            xe4 xe4Var2 = te4VarM10252u3.f33829O;
            if (this.f8459r != re4Var2 && !te4Var2.f33827M) {
                sy3.m9965b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iOrdinal = xe4Var2.f40186d.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                re4Var = re4.f30359i;
            } else {
                if (iOrdinal != 2 && iOrdinal != 3) {
                    bf2.m1145p(xe4Var2.f40186d, "Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                    return null;
                }
                re4Var = re4.f30360j;
            }
            this.f8459r = re4Var;
        } else {
            this.f8459r = re4Var2;
        }
        if (te4Var2.f33825K == re4Var2) {
            te4Var2.m10232e();
        }
        m3174B0(j);
        return this;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m3190t0() {
        dv4 dv4Var = this.f8467z;
        xe4 xe4Var = this.f8455n;
        boolean z = xe4Var.f40185c;
        te4 te4Var = xe4Var.f40183a;
        dv4 dv4Var2 = dv4.f6744i;
        if (z) {
            this.f8467z = dv4.f6745j;
        } else {
            this.f8467z = dv4Var2;
        }
        if (dv4Var != dv4Var2 && xe4Var.f40187e) {
            te4.m10199W(te4Var, true, 6);
        }
        kf5 kf5VarM10203A = te4Var.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            te4 te4Var2 = (te4) objArr[i2];
            ev4 ev4Var = te4Var2.f33829O.f40199q;
            if (ev4Var == null) {
                fr2.m3618q("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                return;
            }
            if (ev4Var.f8458q != Integer.MAX_VALUE) {
                ev4Var.m3190t0();
                te4.m10201Z(te4Var2);
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m3191v0() {
        xe4 xe4Var = this.f8455n;
        if (xe4Var.f40197o > 0) {
            kf5 kf5VarM10203A = xe4Var.f40183a.m10203A();
            Object[] objArr = kf5VarM10203A.f17776i;
            int i = kf5VarM10203A.f17778k;
            for (int i2 = 0; i2 < i; i2++) {
                te4 te4Var = (te4) objArr[i2];
                xe4 xe4Var2 = te4Var.f33829O;
                if ((xe4Var2.f40195m || xe4Var2.f40196n) && !xe4Var2.f40188f) {
                    te4Var.m10224V(false);
                }
                ev4 ev4Var = xe4Var2.f40199q;
                if (ev4Var != null) {
                    ev4Var.m3191v0();
                }
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m3192w0() {
        re4 re4Var;
        xe4 xe4Var = this.f8455n;
        te4.m10199W(xe4Var.f40183a, false, 7);
        te4 te4Var = xe4Var.f40183a;
        te4 te4VarM10252u = te4Var.m10252u();
        if (te4VarM10252u == null || te4Var.f33825K != re4.f30361k) {
            return;
        }
        int iOrdinal = te4VarM10252u.f33829O.f40186d.ordinal();
        if (iOrdinal != 0) {
            re4Var = iOrdinal != 2 ? te4VarM10252u.f33825K : re4.f30360j;
        } else {
            re4Var = re4.f30359i;
        }
        te4Var.f33825K = re4Var;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m3193x0() {
        pe4 pe4Var;
        this.f8454K = true;
        xe4 xe4Var = this.f8455n;
        te4 te4VarM10252u = xe4Var.f40183a.m10252u();
        dv4 dv4Var = this.f8467z;
        if ((dv4Var != dv4.f6744i && !xe4Var.f40185c) || (dv4Var != dv4.f6745j && xe4Var.f40185c)) {
            m3190t0();
            if (this.f8456o && te4VarM10252u != null) {
                te4VarM10252u.m10224V(false);
            }
        }
        if (te4VarM10252u != null) {
            xe4 xe4Var2 = te4VarM10252u.f33829O;
            if (!this.f8456o && ((pe4Var = xe4Var2.f40186d) == pe4.f27189k || pe4Var == pe4.f27190l)) {
                if (this.f8458q != Integer.MAX_VALUE) {
                    sy3.m9965b("Place was called on a node which was placed already");
                }
                int i = xe4Var2.f40190h;
                this.f8458q = i;
                xe4Var2.f40190h = i + 1;
            }
        } else {
            this.f8458q = 0;
        }
        mo3177I();
    }

    @Override // p000.l36, p000.o15
    /* JADX INFO: renamed from: y */
    public final Object mo31y() {
        return this.f8450G;
    }
}
