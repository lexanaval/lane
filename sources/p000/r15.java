package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r15 extends l36 implements o15, InterfaceC0870xf, nc5 {

    /* JADX INFO: renamed from: A */
    public Object f29730A;

    /* JADX INFO: renamed from: B */
    public boolean f29731B;

    /* JADX INFO: renamed from: C */
    public boolean f29732C;

    /* JADX INFO: renamed from: D */
    public boolean f29733D;

    /* JADX INFO: renamed from: E */
    public boolean f29734E;

    /* JADX INFO: renamed from: F */
    public boolean f29735F;

    /* JADX INFO: renamed from: J */
    public boolean f29739J;

    /* JADX INFO: renamed from: L */
    public final q15 f29741L;

    /* JADX INFO: renamed from: M */
    public final q15 f29742M;

    /* JADX INFO: renamed from: N */
    public float f29743N;

    /* JADX INFO: renamed from: O */
    public boolean f29744O;

    /* JADX INFO: renamed from: P */
    public y73 f29745P;

    /* JADX INFO: renamed from: Q */
    public dd3 f29746Q;

    /* JADX INFO: renamed from: S */
    public float f29748S;

    /* JADX INFO: renamed from: T */
    public final q15 f29749T;

    /* JADX INFO: renamed from: U */
    public boolean f29750U;

    /* JADX INFO: renamed from: n */
    public final xe4 f29751n;

    /* JADX INFO: renamed from: o */
    public boolean f29752o;

    /* JADX INFO: renamed from: r */
    public boolean f29755r;

    /* JADX INFO: renamed from: s */
    public boolean f29756s;

    /* JADX INFO: renamed from: u */
    public boolean f29758u;

    /* JADX INFO: renamed from: w */
    public y73 f29760w;

    /* JADX INFO: renamed from: x */
    public dd3 f29761x;

    /* JADX INFO: renamed from: y */
    public float f29762y;

    /* JADX INFO: renamed from: p */
    public int f29753p = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: q */
    public int f29754q = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: t */
    public re4 f29757t = re4.f30361k;

    /* JADX INFO: renamed from: v */
    public long f29759v = 0;

    /* JADX INFO: renamed from: z */
    public boolean f29763z = true;

    /* JADX INFO: renamed from: G */
    public final ue4 f29736G = new ue4(this, (byte) 0);

    /* JADX INFO: renamed from: H */
    public final kf5 f29737H = new kf5(0, new r15[16]);

    /* JADX INFO: renamed from: I */
    public boolean f29738I = true;

    /* JADX INFO: renamed from: K */
    public long f29740K = ol1.m8072b(0, 0, 0, 0, 15);

    /* JADX INFO: renamed from: R */
    public long f29747R = 0;

    /* JADX WARN: Type inference failed for: r2v3, types: [q15] */
    /* JADX WARN: Type inference failed for: r2v4, types: [q15] */
    /* JADX WARN: Type inference failed for: r7v4, types: [q15] */
    public r15(xe4 xe4Var) {
        this.f29751n = xe4Var;
        final byte b = 1;
        final byte b2 = 0;
        this.f29741L = new w73(this) { // from class: q15

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ r15 f28218j;

            {
                this.f28218j = this;
            }

            /* JADX WARN: Code duplicated, block: B:39:0x0117  */
            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                boolean z;
                byte b3 = b2;
                pe5 pe5Var = null;
                dc9 dc9Var = dc9.f5870a;
                r15 r15Var = this.f28218j;
                switch (b3) {
                    case 0:
                        r15Var.f29751n.m12100a().mo30s(r15Var.f29740K);
                        break;
                    case 1:
                        xe4 xe4Var2 = r15Var.f29751n;
                        xe4Var2.f40191i = 0;
                        te4 te4Var = xe4Var2.f40183a;
                        kf5 kf5VarM10203A = te4Var.m10203A();
                        Object[] objArr = kf5VarM10203A.f17776i;
                        int i = kf5VarM10203A.f17778k;
                        for (int i2 = 0; i2 < i; i2++) {
                            r15 r15Var2 = ((te4) objArr[i2]).f33829O.f40198p;
                            r15Var2.f29753p = r15Var2.f29754q;
                            r15Var2.f29754q = Integer.MAX_VALUE;
                            r15Var2.f29732C = false;
                            if (r15Var2.f29757t == re4.f30360j) {
                                r15Var2.f29757t = re4.f30361k;
                            }
                        }
                        kf5 kf5VarM10203A2 = te4Var.m10203A();
                        Object[] objArr2 = kf5VarM10203A2.f17776i;
                        int i3 = kf5VarM10203A2.f17778k;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((te4) objArr2[i4]).f33829O.f40198p.f29736G.f35555d = false;
                        }
                        ne5 ne5Var = (ne5) te4Var.m10245n();
                        int i5 = ((kf5) ne5Var.f23723j).f17778k;
                        for (int i6 = 0; i6 < i5; i6++) {
                            te4 te4Var2 = (te4) ne5Var.get(i6);
                            if (((im5) te4Var2.f33828N.f13142e).f40908w) {
                                if (pe5Var == null) {
                                    pe5Var = new pe5();
                                }
                                pe5Var.m8393a(te4Var2);
                            }
                            ((im5) te4Var2.f33828N.f13142e).f40908w = r15Var.mo3185e().f40908w;
                        }
                        r15Var.mo3185e().mo5151C0().mo279d();
                        ne5 ne5Var2 = (ne5) te4Var.m10245n();
                        int i7 = ((kf5) ne5Var2.f23723j).f17778k;
                        for (int i8 = 0; i8 < i7; i8++) {
                            te4 te4Var3 = (te4) ne5Var2.get(i8);
                            if (pe5Var != null) {
                                z = true;
                                if (!pe5Var.m8397e(te4Var3)) {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            ((im5) te4Var3.f33828N.f13142e).f40908w = z;
                        }
                        kf5 kf5VarM10203A3 = te4Var.m10203A();
                        Object[] objArr3 = kf5VarM10203A3.f17776i;
                        int i9 = kf5VarM10203A3.f17778k;
                        for (int i10 = 0; i10 < i9; i10++) {
                            te4 te4Var4 = (te4) objArr3[i10];
                            xe4 xe4Var3 = te4Var4.f33829O;
                            if (xe4Var3.f40198p.f29753p != te4Var4.m10253v()) {
                                te4Var.m10220R();
                                te4Var.m10207E();
                                if (te4Var4.m10253v() == Integer.MAX_VALUE) {
                                    if (xe4Var3.f40185c || j15.m5465u(te4Var4)) {
                                        ev4 ev4Var = xe4Var3.f40199q;
                                        ev4Var.getClass();
                                        ev4Var.m3189p0(false);
                                    }
                                    xe4Var3.f40198p.m9129t0();
                                }
                            }
                        }
                        kf5 kf5VarM10203A4 = te4Var.m10203A();
                        Object[] objArr4 = kf5VarM10203A4.f17776i;
                        int i11 = kf5VarM10203A4.f17778k;
                        for (int i12 = 0; i12 < i11; i12++) {
                            ue4 ue4Var = ((te4) objArr4[i12]).f33829O.f40198p.f29736G;
                            ue4Var.f35556e = ue4Var.f35555d;
                        }
                        break;
                    default:
                        xe4 xe4Var4 = r15Var.f29751n;
                        im5 im5Var = xe4Var4.m12100a().f14789E;
                        k36 placementScope = im5Var != null ? im5Var.f40909x : we4.m11489a(xe4Var4.f40183a).getPlacementScope();
                        y73 y73Var = r15Var.f29745P;
                        dd3 dd3Var = r15Var.f29746Q;
                        if (dd3Var != null) {
                            im5 im5VarM12100a = xe4Var4.m12100a();
                            long j = r15Var.f29747R;
                            float f = r15Var.f29748S;
                            placementScope.m6006e(im5VarM12100a);
                            im5VarM12100a.mo3184d0(p04.m8248d(j, im5VarM12100a.f19047m), f, dd3Var);
                        } else if (y73Var == null) {
                            im5 im5VarM12100a2 = xe4Var4.m12100a();
                            long j2 = r15Var.f29747R;
                            float f2 = r15Var.f29748S;
                            placementScope.m6006e(im5VarM12100a2);
                            im5VarM12100a2.mo3183c0(p04.m8248d(j2, im5VarM12100a2.f19047m), f2, null);
                        } else {
                            im5 im5VarM12100a3 = xe4Var4.m12100a();
                            long j3 = r15Var.f29747R;
                            float f3 = r15Var.f29748S;
                            placementScope.m6006e(im5VarM12100a3);
                            im5VarM12100a3.mo3183c0(p04.m8248d(j3, im5VarM12100a3.f19047m), f3, y73Var);
                        }
                        break;
                }
                return dc9Var;
            }
        };
        this.f29742M = new w73(this) { // from class: q15

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ r15 f28218j;

            {
                this.f28218j = this;
            }

            /* JADX WARN: Code duplicated, block: B:39:0x0117  */
            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                boolean z;
                byte b3 = b;
                pe5 pe5Var = null;
                dc9 dc9Var = dc9.f5870a;
                r15 r15Var = this.f28218j;
                switch (b3) {
                    case 0:
                        r15Var.f29751n.m12100a().mo30s(r15Var.f29740K);
                        break;
                    case 1:
                        xe4 xe4Var2 = r15Var.f29751n;
                        xe4Var2.f40191i = 0;
                        te4 te4Var = xe4Var2.f40183a;
                        kf5 kf5VarM10203A = te4Var.m10203A();
                        Object[] objArr = kf5VarM10203A.f17776i;
                        int i = kf5VarM10203A.f17778k;
                        for (int i2 = 0; i2 < i; i2++) {
                            r15 r15Var2 = ((te4) objArr[i2]).f33829O.f40198p;
                            r15Var2.f29753p = r15Var2.f29754q;
                            r15Var2.f29754q = Integer.MAX_VALUE;
                            r15Var2.f29732C = false;
                            if (r15Var2.f29757t == re4.f30360j) {
                                r15Var2.f29757t = re4.f30361k;
                            }
                        }
                        kf5 kf5VarM10203A2 = te4Var.m10203A();
                        Object[] objArr2 = kf5VarM10203A2.f17776i;
                        int i3 = kf5VarM10203A2.f17778k;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((te4) objArr2[i4]).f33829O.f40198p.f29736G.f35555d = false;
                        }
                        ne5 ne5Var = (ne5) te4Var.m10245n();
                        int i5 = ((kf5) ne5Var.f23723j).f17778k;
                        for (int i6 = 0; i6 < i5; i6++) {
                            te4 te4Var2 = (te4) ne5Var.get(i6);
                            if (((im5) te4Var2.f33828N.f13142e).f40908w) {
                                if (pe5Var == null) {
                                    pe5Var = new pe5();
                                }
                                pe5Var.m8393a(te4Var2);
                            }
                            ((im5) te4Var2.f33828N.f13142e).f40908w = r15Var.mo3185e().f40908w;
                        }
                        r15Var.mo3185e().mo5151C0().mo279d();
                        ne5 ne5Var2 = (ne5) te4Var.m10245n();
                        int i7 = ((kf5) ne5Var2.f23723j).f17778k;
                        for (int i8 = 0; i8 < i7; i8++) {
                            te4 te4Var3 = (te4) ne5Var2.get(i8);
                            if (pe5Var != null) {
                                z = true;
                                if (!pe5Var.m8397e(te4Var3)) {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            ((im5) te4Var3.f33828N.f13142e).f40908w = z;
                        }
                        kf5 kf5VarM10203A3 = te4Var.m10203A();
                        Object[] objArr3 = kf5VarM10203A3.f17776i;
                        int i9 = kf5VarM10203A3.f17778k;
                        for (int i10 = 0; i10 < i9; i10++) {
                            te4 te4Var4 = (te4) objArr3[i10];
                            xe4 xe4Var3 = te4Var4.f33829O;
                            if (xe4Var3.f40198p.f29753p != te4Var4.m10253v()) {
                                te4Var.m10220R();
                                te4Var.m10207E();
                                if (te4Var4.m10253v() == Integer.MAX_VALUE) {
                                    if (xe4Var3.f40185c || j15.m5465u(te4Var4)) {
                                        ev4 ev4Var = xe4Var3.f40199q;
                                        ev4Var.getClass();
                                        ev4Var.m3189p0(false);
                                    }
                                    xe4Var3.f40198p.m9129t0();
                                }
                            }
                        }
                        kf5 kf5VarM10203A4 = te4Var.m10203A();
                        Object[] objArr4 = kf5VarM10203A4.f17776i;
                        int i11 = kf5VarM10203A4.f17778k;
                        for (int i12 = 0; i12 < i11; i12++) {
                            ue4 ue4Var = ((te4) objArr4[i12]).f33829O.f40198p.f29736G;
                            ue4Var.f35556e = ue4Var.f35555d;
                        }
                        break;
                    default:
                        xe4 xe4Var4 = r15Var.f29751n;
                        im5 im5Var = xe4Var4.m12100a().f14789E;
                        k36 placementScope = im5Var != null ? im5Var.f40909x : we4.m11489a(xe4Var4.f40183a).getPlacementScope();
                        y73 y73Var = r15Var.f29745P;
                        dd3 dd3Var = r15Var.f29746Q;
                        if (dd3Var != null) {
                            im5 im5VarM12100a = xe4Var4.m12100a();
                            long j = r15Var.f29747R;
                            float f = r15Var.f29748S;
                            placementScope.m6006e(im5VarM12100a);
                            im5VarM12100a.mo3184d0(p04.m8248d(j, im5VarM12100a.f19047m), f, dd3Var);
                        } else if (y73Var == null) {
                            im5 im5VarM12100a2 = xe4Var4.m12100a();
                            long j2 = r15Var.f29747R;
                            float f2 = r15Var.f29748S;
                            placementScope.m6006e(im5VarM12100a2);
                            im5VarM12100a2.mo3183c0(p04.m8248d(j2, im5VarM12100a2.f19047m), f2, null);
                        } else {
                            im5 im5VarM12100a3 = xe4Var4.m12100a();
                            long j3 = r15Var.f29747R;
                            float f3 = r15Var.f29748S;
                            placementScope.m6006e(im5VarM12100a3);
                            im5VarM12100a3.mo3183c0(p04.m8248d(j3, im5VarM12100a3.f19047m), f3, y73Var);
                        }
                        break;
                }
                return dc9Var;
            }
        };
        final byte b3 = 2;
        this.f29749T = new w73(this) { // from class: q15

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ r15 f28218j;

            {
                this.f28218j = this;
            }

            /* JADX WARN: Code duplicated, block: B:39:0x0117  */
            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                boolean z;
                byte b4 = b3;
                pe5 pe5Var = null;
                dc9 dc9Var = dc9.f5870a;
                r15 r15Var = this.f28218j;
                switch (b4) {
                    case 0:
                        r15Var.f29751n.m12100a().mo30s(r15Var.f29740K);
                        break;
                    case 1:
                        xe4 xe4Var2 = r15Var.f29751n;
                        xe4Var2.f40191i = 0;
                        te4 te4Var = xe4Var2.f40183a;
                        kf5 kf5VarM10203A = te4Var.m10203A();
                        Object[] objArr = kf5VarM10203A.f17776i;
                        int i = kf5VarM10203A.f17778k;
                        for (int i2 = 0; i2 < i; i2++) {
                            r15 r15Var2 = ((te4) objArr[i2]).f33829O.f40198p;
                            r15Var2.f29753p = r15Var2.f29754q;
                            r15Var2.f29754q = Integer.MAX_VALUE;
                            r15Var2.f29732C = false;
                            if (r15Var2.f29757t == re4.f30360j) {
                                r15Var2.f29757t = re4.f30361k;
                            }
                        }
                        kf5 kf5VarM10203A2 = te4Var.m10203A();
                        Object[] objArr2 = kf5VarM10203A2.f17776i;
                        int i3 = kf5VarM10203A2.f17778k;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((te4) objArr2[i4]).f33829O.f40198p.f29736G.f35555d = false;
                        }
                        ne5 ne5Var = (ne5) te4Var.m10245n();
                        int i5 = ((kf5) ne5Var.f23723j).f17778k;
                        for (int i6 = 0; i6 < i5; i6++) {
                            te4 te4Var2 = (te4) ne5Var.get(i6);
                            if (((im5) te4Var2.f33828N.f13142e).f40908w) {
                                if (pe5Var == null) {
                                    pe5Var = new pe5();
                                }
                                pe5Var.m8393a(te4Var2);
                            }
                            ((im5) te4Var2.f33828N.f13142e).f40908w = r15Var.mo3185e().f40908w;
                        }
                        r15Var.mo3185e().mo5151C0().mo279d();
                        ne5 ne5Var2 = (ne5) te4Var.m10245n();
                        int i7 = ((kf5) ne5Var2.f23723j).f17778k;
                        for (int i8 = 0; i8 < i7; i8++) {
                            te4 te4Var3 = (te4) ne5Var2.get(i8);
                            if (pe5Var != null) {
                                z = true;
                                if (!pe5Var.m8397e(te4Var3)) {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            ((im5) te4Var3.f33828N.f13142e).f40908w = z;
                        }
                        kf5 kf5VarM10203A3 = te4Var.m10203A();
                        Object[] objArr3 = kf5VarM10203A3.f17776i;
                        int i9 = kf5VarM10203A3.f17778k;
                        for (int i10 = 0; i10 < i9; i10++) {
                            te4 te4Var4 = (te4) objArr3[i10];
                            xe4 xe4Var3 = te4Var4.f33829O;
                            if (xe4Var3.f40198p.f29753p != te4Var4.m10253v()) {
                                te4Var.m10220R();
                                te4Var.m10207E();
                                if (te4Var4.m10253v() == Integer.MAX_VALUE) {
                                    if (xe4Var3.f40185c || j15.m5465u(te4Var4)) {
                                        ev4 ev4Var = xe4Var3.f40199q;
                                        ev4Var.getClass();
                                        ev4Var.m3189p0(false);
                                    }
                                    xe4Var3.f40198p.m9129t0();
                                }
                            }
                        }
                        kf5 kf5VarM10203A4 = te4Var.m10203A();
                        Object[] objArr4 = kf5VarM10203A4.f17776i;
                        int i11 = kf5VarM10203A4.f17778k;
                        for (int i12 = 0; i12 < i11; i12++) {
                            ue4 ue4Var = ((te4) objArr4[i12]).f33829O.f40198p.f29736G;
                            ue4Var.f35556e = ue4Var.f35555d;
                        }
                        break;
                    default:
                        xe4 xe4Var4 = r15Var.f29751n;
                        im5 im5Var = xe4Var4.m12100a().f14789E;
                        k36 placementScope = im5Var != null ? im5Var.f40909x : we4.m11489a(xe4Var4.f40183a).getPlacementScope();
                        y73 y73Var = r15Var.f29745P;
                        dd3 dd3Var = r15Var.f29746Q;
                        if (dd3Var != null) {
                            im5 im5VarM12100a = xe4Var4.m12100a();
                            long j = r15Var.f29747R;
                            float f = r15Var.f29748S;
                            placementScope.m6006e(im5VarM12100a);
                            im5VarM12100a.mo3184d0(p04.m8248d(j, im5VarM12100a.f19047m), f, dd3Var);
                        } else if (y73Var == null) {
                            im5 im5VarM12100a2 = xe4Var4.m12100a();
                            long j2 = r15Var.f29747R;
                            float f2 = r15Var.f29748S;
                            placementScope.m6006e(im5VarM12100a2);
                            im5VarM12100a2.mo3183c0(p04.m8248d(j2, im5VarM12100a2.f19047m), f2, null);
                        } else {
                            im5 im5VarM12100a3 = xe4Var4.m12100a();
                            long j3 = r15Var.f29747R;
                            float f3 = r15Var.f29748S;
                            placementScope.m6006e(im5VarM12100a3);
                            im5VarM12100a3.mo3183c0(p04.m8248d(j3, im5VarM12100a3.f19047m), f3, y73Var);
                        }
                        break;
                }
                return dc9Var;
            }
        };
    }

    /* JADX INFO: renamed from: A0 */
    public final void m9124A0(long j, float f, y73 y73Var, dd3 dd3Var) throws Throwable {
        xe4 xe4Var = this.f29751n;
        te4 te4Var = xe4Var.f40183a;
        te4 te4Var2 = xe4Var.f40183a;
        try {
            this.f29732C = true;
            if ((!p04.m8246b(j, this.f29759v) || y73Var != this.f29760w || this.f29750U) && (xe4Var.f40193k || xe4Var.f40192j || this.f29750U)) {
                this.f29734E = true;
                this.f29750U = false;
            }
            ev4 ev4Var = xe4Var.f40199q;
            if (ev4Var != null) {
                xe4 xe4Var2 = ev4Var.f8455n;
                if (ev4Var.f8467z == dv4.f6746k && !j15.m5465u(xe4Var2.f40183a)) {
                    xe4Var2.f40185c = true;
                }
            }
            ev4 ev4Var2 = xe4Var.f40199q;
            if (ev4Var2 != null && ev4Var2.m3187m0()) {
                im5 im5Var = xe4Var.m12100a().f14789E;
                k36 placementScope = im5Var != null ? im5Var.f40909x : we4.m11489a(te4Var2).getPlacementScope();
                ev4 ev4Var3 = xe4Var.f40199q;
                ev4Var3.getClass();
                te4 te4VarM10252u = te4Var2.m10252u();
                if (te4VarM10252u != null) {
                    te4VarM10252u.f33829O.f40190h = 0;
                }
                ev4Var3.f8458q = Integer.MAX_VALUE;
                placementScope.m6007f(ev4Var3, (int) (j >> 32), (int) (4294967295L & j), 0.0f);
            }
            ev4 ev4Var4 = xe4Var.f40199q;
            if (ev4Var4 != null && !ev4Var4.f8461t) {
                sy3.m9965b("Error: Placement happened before lookahead.");
            }
            m9132x0(j, f, y73Var, dd3Var);
        } catch (Throwable th) {
            te4Var.m10228b0(th);
            throw null;
        }
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m9125B0(long j) throws Throwable {
        xe4 xe4Var = this.f29751n;
        te4 te4Var = xe4Var.f40183a;
        te4 te4Var2 = xe4Var.f40183a;
        try {
            if (te4Var.f33839Y) {
                sy3.m9964a("measure is called on a deactivated node");
            }
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a = we4.m11489a(te4Var2);
            te4 te4VarM10252u = te4Var2.m10252u();
            boolean z = true;
            te4Var2.f33827M = te4Var2.f33827M || (te4VarM10252u != null && te4VarM10252u.f33827M);
            if (!te4Var2.m10248q() && nl1.m7597b(this.f19046l, j)) {
                viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.m6851k(te4Var2, false);
                te4Var2.m10227a0();
                return false;
            }
            this.f29736G.f35557f = false;
            kf5 kf5VarM10203A = te4Var2.m10203A();
            Object[] objArr = kf5VarM10203A.f17776i;
            int i = kf5VarM10203A.f17778k;
            for (int i2 = 0; i2 < i; i2++) {
                ((te4) objArr[i2]).f33829O.f40198p.f29736G.f35554c = false;
            }
            this.f29755r = true;
            long j2 = xe4Var.m12100a().f19045k;
            m6527j0(j);
            pe4 pe4Var = xe4Var.f40186d;
            pe4 pe4Var2 = pe4.f27191m;
            if (pe4Var != pe4Var2) {
                sy3.m9965b("layout state is not idle before measure starts");
            }
            this.f29740K = j;
            pe4 pe4Var3 = pe4.f27187i;
            xe4Var.f40186d = pe4Var3;
            this.f29733D = false;
            bw5 snapshotObserver = we4.m11489a(te4Var2).getSnapshotObserver();
            snapshotObserver.f3348a.m4495d(this.f29741L, snapshotObserver.f3350c, te4Var2);
            if (xe4Var.f40186d == pe4Var3) {
                this.f29734E = true;
                this.f29735F = true;
                xe4Var.f40186d = pe4Var2;
            }
            if (x04.m11749a(xe4Var.m12100a().f19045k, j2) && xe4Var.m12100a().f19043i == this.f19043i && xe4Var.m12100a().f19044j == this.f19044j) {
                z = false;
            }
            m6526i0((((long) xe4Var.m12100a().f19043i) << 32) | (((long) xe4Var.m12100a().f19044j) & 4294967295L));
            return z;
        } catch (Throwable th) {
            te4Var.m10228b0(th);
            throw null;
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m9126C0() {
        xe4 xe4Var = this.f29751n;
        te4 te4Var = xe4Var.f40183a;
        te4 te4Var2 = xe4Var.f40183a;
        if (!te4Var.m10214L() || xe4Var.f40194l <= 0) {
            return;
        }
        xe4 xe4Var2 = te4Var2.f33829O;
        if ((xe4Var2.f40192j || xe4Var2.f40193k) && !xe4Var2.f40198p.f29734E) {
            te4Var2.m10225X(false);
        }
        kf5 kf5VarM10203A = te4Var2.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            ((te4) objArr[i2]).f33829O.f40198p.m9126C0();
        }
    }

    @Override // p000.nc5
    /* JADX INFO: renamed from: D */
    public final void mo3175D(boolean z) {
        xe4 xe4Var = this.f29751n;
        if (z != xe4Var.m12100a().f40905t) {
            xe4Var.m12100a().f40905t = z;
            this.f29750U = true;
        }
    }

    @Override // p000.InterfaceC0870xf
    /* JADX INFO: renamed from: F */
    public final void mo3176F(m41 m41Var) {
        kf5 kf5VarM10203A = this.f29751n.f40183a.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            m41Var.mo37c(((te4) objArr[i2]).f33829O.f40198p);
        }
    }

    @Override // p000.InterfaceC0870xf
    /* JADX INFO: renamed from: I */
    public final void mo3177I() throws Throwable {
        boolean zM9125B0;
        this.f29739J = true;
        ue4 ue4Var = this.f29736G;
        ue4Var.m10697h();
        boolean z = this.f29734E;
        xe4 xe4Var = this.f29751n;
        if (z) {
            kf5 kf5VarM10203A = xe4Var.f40183a.m10203A();
            Object[] objArr = kf5VarM10203A.f17776i;
            int i = kf5VarM10203A.f17778k;
            for (int i2 = 0; i2 < i; i2++) {
                te4 te4Var = (te4) objArr[i2];
                boolean zM10248q = te4Var.m10248q();
                xe4 xe4Var2 = te4Var.f33829O;
                if (zM10248q && te4Var.m10249r() == re4.f30359i) {
                    r15 r15Var = xe4Var2.f40198p;
                    nl1 nl1Var = r15Var.f29755r ? new nl1(r15Var.f19046l) : null;
                    if (nl1Var != null) {
                        if (te4Var.f33825K == re4.f30361k) {
                            te4Var.m10232e();
                        }
                        zM9125B0 = xe4Var2.f40198p.m9125B0(nl1Var.f24018a);
                    } else {
                        zM9125B0 = false;
                    }
                    if (zM9125B0) {
                        te4.m10200Y(xe4Var.f40183a, false, 7);
                    }
                }
            }
        }
        if (this.f29735F || (!this.f29758u && !mo3185e().f40908w && this.f29734E)) {
            this.f29734E = false;
            pe4 pe4Var = xe4Var.f40186d;
            xe4Var.f40186d = pe4.f27189k;
            xe4Var.m12106g(false);
            te4 te4Var2 = xe4Var.f40183a;
            bw5 snapshotObserver = we4.m11489a(te4Var2).getSnapshotObserver();
            snapshotObserver.f3348a.m4495d(this.f29742M, snapshotObserver.f3352e, te4Var2);
            xe4Var.f40186d = pe4Var;
            this.f29735F = false;
        }
        if (ue4Var.f35555d) {
            ue4Var.f35556e = true;
        }
        if (ue4Var.f35553b && ue4Var.m10694e()) {
            ue4Var.m10696g();
        }
        this.f29739J = false;
    }

    @Override // p000.InterfaceC0870xf
    /* JADX INFO: renamed from: R */
    public final void mo3178R() {
        te4.m10200Y(this.f29751n.f40183a, false, 7);
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: S */
    public final int mo26S(int i) {
        xe4 xe4Var = this.f29751n;
        if (!j15.m5465u(xe4Var.f40183a)) {
            m9130v0();
            return xe4Var.m12100a().mo26S(i);
        }
        ev4 ev4Var = xe4Var.f40199q;
        ev4Var.getClass();
        return ev4Var.mo26S(i);
    }

    @Override // p000.l36
    /* JADX INFO: renamed from: W */
    public final int mo3179W(AbstractC0685sf abstractC0685sf) {
        xe4 xe4Var = this.f29751n;
        te4 te4VarM10252u = xe4Var.f40183a.m10252u();
        pe4 pe4Var = te4VarM10252u != null ? te4VarM10252u.f33829O.f40186d : null;
        pe4 pe4Var2 = pe4.f27187i;
        ue4 ue4Var = this.f29736G;
        if (pe4Var == pe4Var2) {
            ue4Var.f35554c = true;
        } else {
            te4 te4VarM10252u2 = xe4Var.f40183a.m10252u();
            if ((te4VarM10252u2 != null ? te4VarM10252u2.f33829O.f40186d : null) == pe4.f27189k) {
                ue4Var.f35555d = true;
            }
        }
        this.f29758u = true;
        int iMo3179W = xe4Var.m12100a().mo3179W(abstractC0685sf);
        this.f29758u = false;
        return iMo3179W;
    }

    @Override // p000.l36
    /* JADX INFO: renamed from: X */
    public final int mo3180X() {
        return this.f29751n.m12100a().mo3180X();
    }

    @Override // p000.l36
    /* JADX INFO: renamed from: Z */
    public final int mo3181Z() {
        return this.f29751n.m12100a().mo3181Z();
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: a */
    public final int mo27a(int i) {
        xe4 xe4Var = this.f29751n;
        if (!j15.m5465u(xe4Var.f40183a)) {
            m9130v0();
            return xe4Var.m12100a().mo27a(i);
        }
        ev4 ev4Var = xe4Var.f40199q;
        ev4Var.getClass();
        return ev4Var.mo27a(i);
    }

    @Override // p000.InterfaceC0870xf
    /* JADX INFO: renamed from: c */
    public final ue4 mo3182c() {
        return this.f29736G;
    }

    @Override // p000.l36
    /* JADX INFO: renamed from: c0 */
    public final void mo3183c0(long j, float f, y73 y73Var) throws Throwable {
        m9124A0(j, f, y73Var, null);
    }

    @Override // p000.l36
    /* JADX INFO: renamed from: d0 */
    public final void mo3184d0(long j, float f, dd3 dd3Var) throws Throwable {
        m9124A0(j, f, null, dd3Var);
    }

    @Override // p000.InterfaceC0870xf
    /* JADX INFO: renamed from: e */
    public final yy3 mo3185e() {
        return (yy3) this.f29751n.f40183a.f33828N.f13141d;
    }

    @Override // p000.InterfaceC0870xf
    /* JADX INFO: renamed from: f */
    public final InterfaceC0870xf mo3186f() {
        xe4 xe4Var;
        te4 te4VarM10252u = this.f29751n.f40183a.m10252u();
        if (te4VarM10252u == null || (xe4Var = te4VarM10252u.f33829O) == null) {
            return null;
        }
        return xe4Var.f40198p;
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: l */
    public final int mo28l(int i) {
        xe4 xe4Var = this.f29751n;
        if (!j15.m5465u(xe4Var.f40183a)) {
            m9130v0();
            return xe4Var.m12100a().mo28l(i);
        }
        ev4 ev4Var = xe4Var.f40199q;
        ev4Var.getClass();
        return ev4Var.mo28l(i);
    }

    /* JADX INFO: renamed from: m0 */
    public final List m9127m0() {
        xe4 xe4Var = this.f29751n;
        xe4Var.f40183a.m10241i0();
        boolean z = this.f29738I;
        kf5 kf5Var = this.f29737H;
        if (!z) {
            return kf5Var.m6252f();
        }
        te4 te4Var = xe4Var.f40183a;
        kf5 kf5VarM10203A = te4Var.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            te4 te4Var2 = (te4) objArr[i2];
            int i3 = kf5Var.f17778k;
            r15 r15Var = te4Var2.f33829O.f40198p;
            if (i3 <= i2) {
                kf5Var.m6248b(r15Var);
            } else {
                Object[] objArr2 = kf5Var.f17776i;
                Object obj = objArr2[i2];
                objArr2[i2] = r15Var;
            }
        }
        kf5Var.m6258l(((kf5) ((ne5) te4Var.m10245n()).f23723j).f17778k, kf5Var.f17778k);
        this.f29738I = false;
        return kf5Var.m6252f();
    }

    @Override // p000.InterfaceC0870xf
    /* JADX INFO: renamed from: n */
    public final int mo3188n() {
        return this.f29754q;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m9128p0() {
        boolean z = this.f29731B;
        this.f29731B = true;
        xe4 xe4Var = this.f29751n;
        te4 te4Var = xe4Var.f40183a;
        C0288hp c0288hp = te4Var.f33828N;
        if (!z) {
            ((yy3) c0288hp.f13141d).m5187v1();
            we4.m11489a(te4Var).getRectManager().m11041g(xe4Var.f40183a);
            if (te4Var.m10248q()) {
                te4.m10200Y(te4Var, true, 6);
            } else if (te4Var.f33829O.f40187e) {
                te4.m10199W(te4Var, true, 6);
            }
        }
        im5 im5Var = ((yy3) c0288hp.f13141d).f14788D;
        for (im5 im5Var2 = (im5) c0288hp.f13142e; !z14.m12812k(im5Var2, im5Var) && im5Var2 != null; im5Var2 = im5Var2.f14788D) {
            if (im5Var2.f14811a0) {
                im5Var2.m5183r1();
            }
        }
        kf5 kf5VarM10203A = te4Var.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            te4 te4Var2 = (te4) objArr[i2];
            if (te4Var2.m10253v() != Integer.MAX_VALUE) {
                te4Var2.f33829O.f40198p.m9128p0();
                te4.m10201Z(te4Var2);
            }
        }
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: q */
    public final int mo29q(int i) {
        xe4 xe4Var = this.f29751n;
        if (!j15.m5465u(xe4Var.f40183a)) {
            m9130v0();
            return xe4Var.m12100a().mo29q(i);
        }
        ev4 ev4Var = xe4Var.f40199q;
        ev4Var.getClass();
        return ev4Var.mo29q(i);
    }

    @Override // p000.InterfaceC0870xf
    public final void requestLayout() {
        this.f29751n.f40183a.m10225X(false);
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: s */
    public final l36 mo30s(long j) throws Throwable {
        re4 re4Var;
        xe4 xe4Var = this.f29751n;
        te4 te4Var = xe4Var.f40183a;
        te4 te4Var2 = xe4Var.f40183a;
        re4 re4Var2 = te4Var.f33825K;
        re4 re4Var3 = re4.f30361k;
        if (re4Var2 == re4Var3) {
            te4Var.m10232e();
        }
        if (j15.m5465u(te4Var2)) {
            ev4 ev4Var = xe4Var.f40199q;
            ev4Var.getClass();
            ev4Var.f8459r = re4Var3;
            ev4Var.mo30s(j);
        }
        te4 te4VarM10252u = te4Var2.m10252u();
        if (te4VarM10252u != null) {
            xe4 xe4Var2 = te4VarM10252u.f33829O;
            if (this.f29757t != re4Var3 && !te4Var2.f33827M) {
                sy3.m9965b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iOrdinal = xe4Var2.f40186d.ordinal();
            if (iOrdinal == 0) {
                re4Var = re4.f30359i;
            } else {
                if (iOrdinal != 2) {
                    bf2.m1145p(xe4Var2.f40186d, "Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                    return null;
                }
                re4Var = re4.f30360j;
            }
            this.f29757t = re4Var;
        } else {
            this.f29757t = re4Var3;
        }
        m9125B0(j);
        return this;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m9129t0() {
        if (this.f29731B) {
            this.f29731B = false;
            xe4 xe4Var = this.f29751n;
            te4 te4Var = xe4Var.f40183a;
            te4 te4Var2 = xe4Var.f40183a;
            we4.m11489a(te4Var).getRectManager().m11042h(te4Var2);
            C0288hp c0288hp = te4Var2.f33828N;
            im5 im5Var = ((yy3) c0288hp.f13141d).f14788D;
            for (im5 im5Var2 = (im5) c0288hp.f13142e; !z14.m12812k(im5Var2, im5Var) && im5Var2 != null; im5Var2 = im5Var2.f14788D) {
                im5Var2.m5191x1();
                im5Var2.m5152C1();
            }
            kf5 kf5VarM10203A = te4Var2.m10203A();
            Object[] objArr = kf5VarM10203A.f17776i;
            int i = kf5VarM10203A.f17778k;
            for (int i2 = 0; i2 < i; i2++) {
                ((te4) objArr[i2]).f33829O.f40198p.m9129t0();
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m9130v0() {
        re4 re4Var;
        xe4 xe4Var = this.f29751n;
        te4.m10200Y(xe4Var.f40183a, false, 7);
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

    /* JADX INFO: renamed from: w0 */
    public final void m9131w0() {
        this.f29744O = true;
        xe4 xe4Var = this.f29751n;
        te4 te4VarM10252u = xe4Var.f40183a.m10252u();
        float f = mo3185e().f14799O;
        te4 te4Var = xe4Var.f40183a;
        C0288hp c0288hp = te4Var.f33828N;
        im5 im5Var = (im5) c0288hp.f13142e;
        yy3 yy3Var = (yy3) c0288hp.f13141d;
        while (im5Var != yy3Var) {
            im5Var.getClass();
            me4 me4Var = (me4) im5Var;
            f += me4Var.f14799O;
            im5Var = me4Var.f14788D;
        }
        if (f != this.f29743N) {
            this.f29743N = f;
            if (te4VarM10252u != null) {
                te4VarM10252u.m10220R();
                te4VarM10252u.m10207E();
            }
        }
        if (!mo3185e().f40908w) {
            boolean z = this.f29731B;
            if (!z || this.f29736G.m10693d()) {
                m9128p0();
            }
            if (z) {
                ((yy3) te4Var.f33828N.f13141d).m5187v1();
            } else {
                if (te4VarM10252u != null) {
                    te4VarM10252u.m10207E();
                }
                if (this.f29752o && te4VarM10252u != null) {
                    te4VarM10252u.m10225X(false);
                }
            }
        }
        if (te4VarM10252u != null) {
            xe4 xe4Var2 = te4VarM10252u.f33829O;
            if (!this.f29752o && xe4Var2.f40186d == pe4.f27189k) {
                if (this.f29754q != Integer.MAX_VALUE) {
                    sy3.m9965b("Place was called on a node which was placed already");
                }
                int i = xe4Var2.f40191i;
                this.f29754q = i;
                xe4Var2.f40191i = i + 1;
            }
        } else {
            this.f29754q = 0;
        }
        mo3177I();
    }

    /* JADX INFO: renamed from: x0 */
    public final void m9132x0(long j, float f, y73 y73Var, dd3 dd3Var) {
        xe4 xe4Var = this.f29751n;
        te4 te4Var = xe4Var.f40183a;
        te4 te4Var2 = xe4Var.f40183a;
        if (te4Var.f33839Y) {
            sy3.m9964a("place is called on a deactivated node");
        }
        xe4Var.f40186d = pe4.f27189k;
        this.f29759v = j;
        this.f29762y = f;
        this.f29760w = y73Var;
        this.f29761x = dd3Var;
        this.f29744O = false;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a = we4.m11489a(te4Var2);
        if (this.f29734E || !this.f29731B) {
            this.f29736G.f35558g = false;
            xe4Var.m12105f(false);
            this.f29745P = y73Var;
            this.f29747R = j;
            this.f29748S = f;
            this.f29746Q = dd3Var;
            bw5 snapshotObserver = viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.getSnapshotObserver();
            snapshotObserver.f3348a.m4495d(this.f29749T, snapshotObserver.f3353f, te4Var2);
        } else {
            im5 im5VarM12100a = xe4Var.m12100a();
            im5VarM12100a.m5148A1(p04.m8248d(j, im5VarM12100a.f19047m), f, y73Var, dd3Var);
            m9131w0();
        }
        xe4Var.f40186d = pe4.f27191m;
        if (xe4Var.m12100a().f40908w && (xe4Var.f40193k || xe4Var.f40192j)) {
            requestLayout();
        }
        this.f29756s = true;
    }

    @Override // p000.l36, p000.o15
    /* JADX INFO: renamed from: y */
    public final Object mo31y() {
        return this.f29730A;
    }
}
