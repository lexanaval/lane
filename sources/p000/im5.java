package p000;

import android.os.Build;
import android.view.ViewParent;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class im5 extends xu4 implements o15, be4 {

    /* JADX INFO: renamed from: d0 */
    public static final wl5 f14780d0 = new wl5((byte) 1);

    /* JADX INFO: renamed from: e0 */
    public static final wl5 f14781e0 = new wl5((byte) 2);

    /* JADX INFO: renamed from: f0 */
    public static final ar7 f14782f0 = new ar7();

    /* JADX INFO: renamed from: g0 */
    public static final ud4 f14783g0 = new ud4();

    /* JADX INFO: renamed from: h0 */
    public static final float[] f14784h0 = l15.m6480a();

    /* JADX INFO: renamed from: i0 */
    public static final gm5 f14785i0 = new gm5();

    /* JADX INFO: renamed from: j0 */
    public static final C0431ll f14786j0 = new C0431ll((byte) 24);

    /* JADX INFO: renamed from: C */
    public final te4 f14787C;

    /* JADX INFO: renamed from: D */
    public im5 f14788D;

    /* JADX INFO: renamed from: E */
    public im5 f14789E;

    /* JADX INFO: renamed from: F */
    public boolean f14790F;

    /* JADX INFO: renamed from: G */
    public boolean f14791G;

    /* JADX INFO: renamed from: H */
    public y73 f14792H;

    /* JADX INFO: renamed from: I */
    public e42 f14793I;

    /* JADX INFO: renamed from: J */
    public ce4 f14794J;

    /* JADX INFO: renamed from: L */
    public t15 f14796L;

    /* JADX INFO: renamed from: M */
    public le5 f14797M;

    /* JADX INFO: renamed from: O */
    public float f14799O;

    /* JADX INFO: renamed from: P */
    public we5 f14800P;

    /* JADX INFO: renamed from: Q */
    public ud4 f14801Q;

    /* JADX INFO: renamed from: S */
    public uj7 f14803S;

    /* JADX INFO: renamed from: T */
    public uj7 f14804T;

    /* JADX INFO: renamed from: U */
    public boolean f14805U;

    /* JADX INFO: renamed from: V */
    public boolean f14806V;

    /* JADX INFO: renamed from: W */
    public dd3 f14807W;

    /* JADX INFO: renamed from: X */
    public x61 f14808X;

    /* JADX INFO: renamed from: Y */
    public iw3 f14809Y;

    /* JADX INFO: renamed from: Z */
    public final fm5 f14810Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f14811a0;

    /* JADX INFO: renamed from: b0 */
    public zv5 f14812b0;

    /* JADX INFO: renamed from: c0 */
    public dd3 f14813c0;

    /* JADX INFO: renamed from: K */
    public float f14795K = 0.8f;

    /* JADX INFO: renamed from: N */
    public long f14798N = 0;

    /* JADX INFO: renamed from: R */
    public k78 f14802R = e65.f7205r;

    public im5(te4 te4Var) {
        this.f14787C = te4Var;
        this.f14793I = te4Var.f33821G;
        this.f14794J = te4Var.f33822H;
        uj7 uj7Var = uj7.f35798e;
        this.f14803S = uj7Var;
        this.f14804T = uj7Var;
        this.f14810Z = new fm5(this, (byte) 1);
    }

    /* JADX INFO: renamed from: F1 */
    public static im5 m5146F1(be4 be4Var) {
        im5 im5Var;
        av4 av4Var = be4Var instanceof av4 ? (av4) be4Var : null;
        if (av4Var != null && (im5Var = av4Var.f1722i.f43945C) != null) {
            return im5Var;
        }
        be4Var.getClass();
        return (im5) be4Var;
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: A0 */
    public final boolean mo5147A0() {
        return this.f14796L != null;
    }

    /* JADX INFO: renamed from: A1 */
    public final void m5148A1(long j, float f, y73 y73Var, dd3 dd3Var) {
        te4 te4Var = this.f14787C;
        if (dd3Var != null) {
            if (y73Var != null) {
                sy3.m9964a("both ways to create layers shouldn't be used together");
            }
            if (this.f14813c0 != dd3Var) {
                this.f14813c0 = null;
                m5160J1(null, false);
                this.f14813c0 = dd3Var;
            }
            if (this.f14812b0 == null) {
                ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a = we4.m11489a(te4Var);
                iw3 iw3Var = this.f14809Y;
                if (iw3Var == null) {
                    iw3 iw3Var2 = new iw3(this, new fm5(this, (byte) 0), (byte) 10);
                    this.f14809Y = iw3Var2;
                    iw3Var = iw3Var2;
                }
                fm5 fm5Var = this.f14810Z;
                zv5 zv5VarM6850e = viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.m6850e(iw3Var, fm5Var, dd3Var);
                gd3 gd3Var = (gd3) zv5VarM6850e;
                gd3Var.m4034e(this.f19045k);
                gd3Var.m4033d(j);
                this.f14812b0 = zv5VarM6850e;
                te4Var.f33832R = true;
                fm5Var.mo240b();
            }
        } else {
            if (this.f14813c0 != null) {
                this.f14813c0 = null;
                m5160J1(null, false);
            }
            m5160J1(y73Var, false);
        }
        if (!p04.m8246b(this.f14798N, j)) {
            we4.m11489a(te4Var).m6848Q(-4.0f);
            this.f14798N = j;
            zv5 zv5Var = this.f14812b0;
            if (zv5Var != null) {
                ((gd3) zv5Var).m4033d(j);
            } else {
                im5 im5Var = this.f14789E;
                if (im5Var != null) {
                    im5Var.m5183r1();
                }
            }
            te4Var.m10219Q(this);
            xu4.m12318J0(this);
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = te4Var.f33853v;
            if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
                viewTreeObserverOnGlobalLayoutListenerC0429lj.m6862z(te4Var);
            }
        }
        this.f14799O = f;
        if (this == ((im5) te4Var.f33828N.f13142e) && !this.f40908w) {
            we4.m11489a(te4Var).getRectManager().m11041g(te4Var);
        }
        if (this.f40908w) {
            return;
        }
        m12324v0(mo5151C0());
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: B */
    public final be4 mo631B() {
        boolean z = mo5175j1().f23514v;
        te4 te4Var = this.f14787C;
        if (!z) {
            StringBuilder sb = new StringBuilder("LayoutCoordinate operations are only valid when isAttached is true");
            for (te4 te4VarM10252u = te4Var; te4VarM10252u != null; te4VarM10252u = te4VarM10252u.m10252u()) {
                sb.append("\n|");
                sb.append(te4VarM10252u);
                sb.append(" isAttached=");
                sb.append(te4VarM10252u.m10213K());
                sb.append(" modifier=");
                sb.append(te4VarM10252u.f33833S);
                sb.append(" tail=");
                sb.append(mo5175j1());
            }
            sy3.m9965b(sb.toString());
        }
        m5185t1();
        return ((im5) te4Var.f33828N.f13142e).f14789E;
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: B0 */
    public final te4 mo5149B0() {
        return this.f14787C;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX INFO: renamed from: B1 */
    public final void m5150B1(we5 we5Var, boolean z, boolean z2) {
        long jFloatToRawIntBits;
        zv5 zv5Var = this.f14812b0;
        if (zv5Var != null) {
            if (this.f14791G) {
                if (z2) {
                    long jM5174i1 = m5174i1();
                    float f = we5Var.f38613a;
                    float f2 = we5Var.f38614b;
                    if (we5Var.f38615c >= 0.0f) {
                        long j = this.f19045k;
                        if (f > ((int) (j >> 32)) || we5Var.f38616d < 0.0f || f2 > ((int) (j & 4294967295L))) {
                            jFloatToRawIntBits = 0;
                        } else {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jM5174i1 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM5174i1 & 4294967295L));
                            float f3 = (fIntBitsToFloat - (we5Var.f38615c - we5Var.f38613a)) / 2.0f;
                            if (f3 > 0.0f) {
                                f -= f3;
                            } else {
                                float f4 = (-fIntBitsToFloat) / 2.0f;
                                if (f < f4) {
                                    f = f4;
                                }
                            }
                            float f5 = (fIntBitsToFloat2 - (we5Var.f38616d - we5Var.f38614b)) / 2.0f;
                            if (f5 > 0.0f) {
                                f2 -= f5;
                            } else {
                                float f6 = (-fIntBitsToFloat2) / 2.0f;
                                if (f2 < f6) {
                                    f2 = f6;
                                }
                            }
                            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
                        }
                    } else {
                        jFloatToRawIntBits = 0;
                    }
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                    long j2 = this.f19045k;
                    float f7 = (int) (j2 >> 32);
                    int i = (int) (jM5174i1 >> 32);
                    float f8 = (int) (j2 & 4294967295L);
                    int i2 = (int) (jM5174i1 & 4294967295L);
                    we5Var.m11490a(fIntBitsToFloat3, fIntBitsToFloat4, Math.min(Float.intBitsToFloat(i) + f7, Math.max(f7, Float.intBitsToFloat(i) + fIntBitsToFloat3)), Math.min(Float.intBitsToFloat(i2) + f8, Math.max(f8, Float.intBitsToFloat(i2) + fIntBitsToFloat4)));
                } else if (z) {
                    long j3 = this.f19045k;
                    we5Var.m11490a(0.0f, 0.0f, (int) (j3 >> 32), (int) (j3 & 4294967295L));
                }
                if (we5Var.m11491b()) {
                    return;
                }
            }
            gd3 gd3Var = (gd3) zv5Var;
            float[] fArrM4031b = gd3Var.m4031b();
            if (!gd3Var.f10911A) {
                if (fArrM4031b == null) {
                    we5Var.f38613a = 0.0f;
                    we5Var.f38614b = 0.0f;
                    we5Var.f38615c = 0.0f;
                    we5Var.f38616d = 0.0f;
                } else {
                    l15.m6482c(fArrM4031b, we5Var);
                }
            }
        }
        long j4 = this.f14798N;
        float f9 = (int) (j4 >> 32);
        we5Var.f38613a += f9;
        we5Var.f38615c += f9;
        float f10 = (int) (j4 & 4294967295L);
        we5Var.f38614b += f10;
        we5Var.f38616d += f10;
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: C0 */
    public final t15 mo5151C0() {
        t15 t15Var = this.f14796L;
        if (t15Var != null) {
            return t15Var;
        }
        fr2.m3619r("Asking for measurement result of unmeasured layout modifier");
        return null;
    }

    /* JADX INFO: renamed from: C1 */
    public final void m5152C1() {
        if (this.f14812b0 != null) {
            if (this.f14813c0 != null) {
                this.f14813c0 = null;
            }
            m5160J1(null, false);
            this.f14787C.m10225X(false);
        }
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: D0 */
    public final xu4 mo5153D0() {
        return this.f14789E;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [nb5] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [nb5] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [kf5] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [kf5] */
    /* JADX INFO: renamed from: D1 */
    public final void m5154D1(t15 t15Var) {
        im5 im5Var;
        t15 t15Var2 = this.f14796L;
        if (t15Var != t15Var2) {
            this.f14796L = t15Var;
            te4 te4Var = this.f14787C;
            int i = 0;
            if (t15Var2 == null || t15Var.mo277b() != t15Var2.mo277b() || t15Var.mo276a() != t15Var2.mo276a()) {
                int iMo277b = t15Var.mo277b();
                int iMo276a = t15Var.mo276a();
                zv5 zv5Var = this.f14812b0;
                if (zv5Var != null) {
                    ((gd3) zv5Var).m4034e((((long) iMo277b) << 32) | (((long) iMo276a) & 4294967295L));
                } else if (te4Var.m10214L() && (im5Var = this.f14789E) != null) {
                    im5Var.m5183r1();
                }
                m6526i0((((long) iMo277b) << 32) | (((long) iMo276a) & 4294967295L));
                if (this.f14792H != null) {
                    m5161K1(false);
                }
                boolean zM5755g = jm5.m5755g(4);
                nb5 nb5VarMo5175j1 = mo5175j1();
                if (zM5755g || (nb5VarMo5175j1 = nb5VarMo5175j1.f23505m) != null) {
                    for (nb5 nb5VarM5178m1 = m5178m1(zM5755g); nb5VarM5178m1 != null && (nb5VarM5178m1.f23504l & 4) != 0; nb5VarM5178m1 = nb5VarM5178m1.f23506n) {
                        if ((nb5VarM5178m1.f23503k & 4) != 0) {
                            ?? M11348K = nb5VarM5178m1;
                            ?? kf5Var = 0;
                            while (M11348K != 0) {
                                if (M11348K instanceof kd2) {
                                    ((kd2) M11348K).mo6188X();
                                } else if ((M11348K.f23503k & 4) != 0 && (M11348K instanceof k32)) {
                                    nb5 nb5Var = ((k32) M11348K).f17225x;
                                    int i2 = 0;
                                    M11348K = M11348K;
                                    kf5Var = kf5Var;
                                    while (nb5Var != null) {
                                        if ((nb5Var.f23503k & 4) != 0) {
                                            i2++;
                                            kf5Var = kf5Var;
                                            if (i2 == 1) {
                                                M11348K = nb5Var;
                                            } else {
                                                if (kf5Var == 0) {
                                                    kf5Var = new kf5(0, new nb5[16]);
                                                }
                                                if (M11348K != 0) {
                                                    kf5Var.m6248b(M11348K);
                                                    M11348K = 0;
                                                }
                                                kf5Var.m6248b(nb5Var);
                                            }
                                        }
                                        nb5Var = nb5Var.f23506n;
                                        M11348K = M11348K;
                                        kf5Var = kf5Var;
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                M11348K = C0823w5.m11348K(kf5Var);
                            }
                        }
                        if (nb5VarM5178m1 == nb5VarMo5175j1) {
                            break;
                        }
                    }
                }
                ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = te4Var.f33853v;
                if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
                    viewTreeObserverOnGlobalLayoutListenerC0429lj.m6862z(te4Var);
                }
                te4Var.m10219Q(this);
            }
            le5 le5Var = this.f14797M;
            if ((le5Var == null || le5Var.f19643e == 0) && t15Var.mo278c().isEmpty()) {
                return;
            }
            le5 le5Var2 = this.f14797M;
            Map mapMo278c = t15Var.mo278c();
            if (le5Var2 != null && le5Var2.f19643e == mapMo278c.size()) {
                Object[] objArr = le5Var2.f19640b;
                int[] iArr = le5Var2.f19641c;
                long[] jArr = le5Var2.f19639a;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i3 = 0;
                loop0: while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = i; i5 < i4; i5++) {
                            if ((255 & j) < 128) {
                                int i6 = (i3 << 3) + i5;
                                Object obj = objArr[i6];
                                int i7 = iArr[i6];
                                Integer num = (Integer) mapMo278c.get((AbstractC0685sf) obj);
                                if (num == null || num.intValue() != i7) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            return;
                        }
                    }
                    if (i3 == length) {
                        return;
                    }
                    i3++;
                    i = 0;
                }
            }
            te4Var.f33829O.f40198p.f29736G.m10695f();
            le5 le5Var3 = this.f14797M;
            if (le5Var3 == null) {
                le5 le5Var4 = ap5.f1442a;
                le5Var3 = new le5();
                this.f14797M = le5Var3;
            }
            le5Var3.m6776a();
            for (Map.Entry entry : t15Var.mo278c().entrySet()) {
                le5Var3.m6783h(((Number) entry.getValue()).intValue(), entry.getKey());
            }
        }
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: E0 */
    public final long mo5155E0() {
        return this.f14798N;
    }

    /* JADX INFO: renamed from: E1 */
    public final void m5156E1(nb5 nb5Var, hm5 hm5Var, long j, cg3 cg3Var, int i, boolean z, float f) {
        int i2;
        pe5 pe5Var = cg3Var.f4231i;
        if (nb5Var == null) {
            mo5182q1(hm5Var, j, cg3Var, i, z);
            return;
        }
        if (!hm5Var.mo4619g(nb5Var)) {
            m5156E1(du4.m2533D(nb5Var, hm5Var.mo4151f()), hm5Var, j, cg3Var, i, z, f);
            return;
        }
        if (!hm5Var.mo4150e(nb5Var)) {
            m5192y1(du4.m2533D(nb5Var, hm5Var.mo4151f()), hm5Var, j, cg3Var, i, z, f, false);
            return;
        }
        ge5 ge5Var = cg3Var.f4232j;
        int i3 = cg3Var.f4233k;
        int i4 = pe5Var.f27194b;
        if (i3 != i4 - 1) {
            long jM1723a = cg3Var.m1723a();
            int i5 = cg3Var.f4233k;
            int i6 = pe5Var.f27194b;
            int i7 = i6 - 1;
            cg3Var.f4233k = i7;
            cg3Var.m1724c(i6, pe5Var.f27194b);
            cg3Var.f4233k++;
            pe5Var.m8393a(nb5Var);
            ge5Var.m4049a(ni0.m7554j(f, z, false));
            m5192y1(du4.m2533D(nb5Var, hm5Var.mo4151f()), hm5Var, j, cg3Var, i, z, f, false);
            cg3Var.f4233k = i7;
            long jM1723a2 = cg3Var.m1723a();
            if (cg3Var.f4233k + 1 >= pe5Var.f27194b - 1 || zl5.m13035n(jM1723a, jM1723a2) <= 0) {
                cg3Var.m1724c(cg3Var.f4233k + 1, pe5Var.f27194b);
            } else {
                int i8 = i5 + 1;
                boolean zM13002B = zl5.m13002B(jM1723a2);
                int i9 = cg3Var.f4233k;
                cg3Var.m1724c(i8, zM13002B ? i9 + 2 : i9 + 1);
            }
            cg3Var.f4233k = i5;
            return;
        }
        int i10 = i3 + 1;
        cg3Var.m1724c(i10, i4);
        cg3Var.f4233k++;
        pe5Var.m8393a(nb5Var);
        ge5Var.m4049a(ni0.m7554j(f, z, false));
        m5192y1(du4.m2533D(nb5Var, hm5Var.mo4151f()), hm5Var, j, cg3Var, i, z, f, false);
        cg3Var.f4233k = i3;
        if (i10 == pe5Var.f27194b - 1 || zl5.m13002B(cg3Var.m1723a())) {
            int i11 = cg3Var.f4233k;
            int i12 = i11 + 1;
            pe5Var.m8404l(i12);
            if (i12 < 0 || i12 >= (i2 = ge5Var.f10967b)) {
                fr2.m3616o("Index must be between 0 and size");
                return;
            }
            long[] jArr = ge5Var.f10966a;
            long j2 = jArr[i12];
            if (i12 != i2 - 1) {
                r00.m9115u(jArr, jArr, i12, i11 + 2, i2);
            }
            ge5Var.f10967b--;
        }
    }

    /* JADX INFO: renamed from: G1 */
    public final uj7 m5157G1() {
        if (mo5175j1().f23514v) {
            be4 be4VarM11930E = C0863x8.m11930E(this);
            we5 we5Var = this.f14800P;
            if (we5Var == null) {
                we5Var = new we5();
                this.f14800P = we5Var;
            }
            long jM5166W0 = m5166W0(m5174i1());
            float f = m5176k1() ? this.f14803S.f35799a : 0.0f;
            float f2 = m5176k1() ? this.f14803S.f35800b : 0.0f;
            float fMo3181Z = m5176k1() ? this.f14803S.f35801c : mo3181Z();
            float fMo3180X = m5176k1() ? this.f14803S.f35802d : mo3180X();
            int i = (int) (jM5166W0 >> 32);
            we5Var.f38613a = f - Float.intBitsToFloat(i);
            int i2 = (int) (jM5166W0 & 4294967295L);
            we5Var.f38614b = f2 - Float.intBitsToFloat(i2);
            we5Var.f38615c = Float.intBitsToFloat(i) + fMo3181Z;
            we5Var.f38616d = Float.intBitsToFloat(i2) + fMo3180X;
            while (this != be4VarM11930E) {
                this.m5150B1(we5Var, false, true);
                if (!we5Var.m11491b()) {
                    this = this.f14789E;
                    this.getClass();
                }
            }
            return new uj7(we5Var.f38613a, we5Var.f38614b, we5Var.f38615c, we5Var.f38616d);
        }
        return uj7.f35798e;
    }

    /* JADX INFO: renamed from: H1 */
    public final void m5158H1(im5 im5Var, float[] fArr) {
        float[] fArrM4030a;
        if (z14.m12812k(im5Var, this)) {
            return;
        }
        im5 im5Var2 = this.f14789E;
        im5Var2.getClass();
        im5Var2.m5158H1(im5Var, fArr);
        if (!p04.m8246b(this.f14798N, 0L)) {
            float[] fArr2 = f14784h0;
            l15.m6483d(fArr2);
            long j = this.f14798N;
            l15.m6487h(fArr2, -((int) (j >> 32)), -((int) (j & 4294967295L)));
            l15.m6486g(fArr, fArr2);
        }
        zv5 zv5Var = this.f14812b0;
        if (zv5Var == null || (fArrM4030a = ((gd3) zv5Var).m4030a()) == null) {
            return;
        }
        l15.m6486g(fArr, fArrM4030a);
    }

    /* JADX INFO: renamed from: I1 */
    public final void m5159I1(im5 im5Var, float[] fArr) {
        while (!this.equals(im5Var)) {
            zv5 zv5Var = this.f14812b0;
            if (zv5Var != null) {
                l15.m6486g(fArr, ((gd3) zv5Var).m4031b());
            }
            long j = this.f14798N;
            if (!p04.m8246b(j, 0L)) {
                float[] fArr2 = f14784h0;
                l15.m6483d(fArr2);
                l15.m6487h(fArr2, (int) (j >> 32), (int) (j & 4294967295L));
                l15.m6486g(fArr, fArr2);
            }
            this = this.f14789E;
            this.getClass();
        }
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: J */
    public final long mo632J(be4 be4Var, long j) {
        return mo634M(be4Var, j);
    }

    /* JADX INFO: renamed from: J1 */
    public final void m5160J1(y73 y73Var, boolean z) {
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj;
        kf5 kf5Var;
        if (y73Var != null && this.f14813c0 != null) {
            sy3.m9964a("layerBlock can't be provided when explicitLayer is provided");
        }
        te4 te4Var = this.f14787C;
        boolean z2 = (!z && this.f14792H == y73Var && z14.m12812k(this.f14793I, te4Var.f33821G) && this.f14794J == te4Var.f33822H) ? false : true;
        this.f14793I = te4Var.f33821G;
        this.f14794J = te4Var.f33822H;
        boolean zM10213K = te4Var.m10213K();
        fm5 fm5Var = this.f14810Z;
        if (zM10213K && y73Var != null) {
            this.f14792H = y73Var;
            if (this.f14812b0 != null) {
                if (z2) {
                    m5161K1(true);
                    return;
                }
                return;
            }
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a = we4.m11489a(te4Var);
            iw3 iw3Var = this.f14809Y;
            if (iw3Var == null) {
                iw3 iw3Var2 = new iw3(this, new fm5(this, (byte) 0), (byte) 10);
                this.f14809Y = iw3Var2;
                iw3Var = iw3Var2;
            }
            zv5 zv5VarM6850e = viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.m6850e(iw3Var, fm5Var, null);
            gd3 gd3Var = (gd3) zv5VarM6850e;
            gd3Var.m4034e(this.f19045k);
            gd3Var.m4033d(this.f14798N);
            this.f14812b0 = zv5VarM6850e;
            m5161K1(true);
            te4Var.f33832R = true;
            fm5Var.mo240b();
            return;
        }
        this.f14792H = null;
        zv5 zv5Var = this.f14812b0;
        if (zv5Var != null) {
            gd3 gd3Var2 = (gd3) zv5Var;
            if (!m15.m7061v(gd3Var2.m4031b())) {
                te4Var.m10219Q(this);
            }
            gd3Var2.f10917l = null;
            gd3Var2.f10918m = null;
            gd3Var2.f10920o = true;
            gd3Var2.m4035f(false);
            ad3 ad3Var = gd3Var2.f10915j;
            if (ad3Var != null) {
                ad3Var.mo242a(gd3Var2.f10914i);
                ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj2 = gd3Var2.f10916k;
                gl9 gl9Var = viewTreeObserverOnGlobalLayoutListenerC0429lj2.f19904x0;
                while (true) {
                    Reference referencePoll = ((ReferenceQueue) gl9Var.f11459j).poll();
                    kf5Var = (kf5) gl9Var.f11458i;
                    if (referencePoll == null) {
                        break;
                    } else {
                        kf5Var.m6256j(referencePoll);
                    }
                }
                kf5Var.m6248b(new WeakReference(gd3Var2, (ReferenceQueue) gl9Var.f11459j));
                viewTreeObserverOnGlobalLayoutListenerC0429lj2.f19841I.m8403k(gd3Var2);
            }
            this.f14812b0 = null;
            te4Var.f33832R = true;
            fm5Var.mo240b();
            if (mo5175j1().f23514v && te4Var.m10214L() && (viewTreeObserverOnGlobalLayoutListenerC0429lj = te4Var.f33853v) != null) {
                viewTreeObserverOnGlobalLayoutListenerC0429lj.m6862z(te4Var);
            }
        }
        this.f14811a0 = false;
    }

    /* JADX INFO: renamed from: K1 */
    public final void m5161K1(boolean z) {
        char c;
        long j;
        boolean z2;
        te4 te4Var;
        fm5 fm5Var;
        int i;
        fm5 fm5Var2;
        if (this.f14813c0 == null) {
            zv5 zv5Var = this.f14812b0;
            y73 y73Var = this.f14792H;
            if (zv5Var == null) {
                if (y73Var == null) {
                    return;
                }
                sy3.m9965b("null layer with a non-null layerBlock");
                return;
            }
            if (y73Var == null) {
                throw ov6.m8177e("updateLayerParameters requires a non-null layerBlock");
            }
            ar7 ar7Var = f14782f0;
            ar7Var.m561a();
            te4 te4Var2 = this.f14787C;
            ar7Var.f1547B = te4Var2.f33821G;
            ar7Var.f1548C = te4Var2.f33822H;
            ar7Var.f1570z = x11.m11778O(this.f19045k);
            xj7 xj7Var = new xj7();
            we4.m11489a(te4Var2).getSnapshotObserver().f3348a.m4495d(new qw4(y73Var, this, xj7Var, (byte) 3), f14780d0, this);
            ud4 ud4Var = this.f14801Q;
            if (ud4Var == null) {
                ud4Var = new ud4();
                this.f14801Q = ud4Var;
            }
            ud4 ud4Var2 = f14783g0;
            ud4Var2.getClass();
            ud4Var2.f35490a = ud4Var.f35490a;
            ud4Var2.f35491b = ud4Var.f35491b;
            ud4Var2.f35492c = ud4Var.f35492c;
            ud4Var2.f35493d = ud4Var.f35493d;
            ud4Var2.f35494e = ud4Var.f35494e;
            ud4Var2.f35495f = ud4Var.f35495f;
            ud4Var2.f35496g = ud4Var.f35496g;
            ud4Var2.f35497h = ud4Var.f35497h;
            ud4Var2.f35498i = ud4Var.f35498i;
            ud4Var.f35490a = ar7Var.f1554j;
            ud4Var.f35491b = ar7Var.f1555k;
            ud4Var.f35492c = ar7Var.f1557m;
            ud4Var.f35493d = ar7Var.f1558n;
            ud4Var.f35494e = ar7Var.f1562r;
            ud4Var.f35495f = ar7Var.f1563s;
            ud4Var.f35496g = ar7Var.f1564t;
            ud4Var.f35497h = ar7Var.f1565u;
            ud4Var.f35498i = ar7Var.f1566v;
            gd3 gd3Var = (gd3) zv5Var;
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = gd3Var.f10916k;
            int i2 = ar7Var.f1553i | gd3Var.f10927v;
            gd3Var.f10925t = ar7Var.f1548C;
            e42 e42Var = ar7Var.f1547B;
            gd3Var.f10924s = e42Var;
            if ((1048576 & i2) != 0) {
                dd3 dd3Var = gd3Var.f10914i;
                ar7Var.f1546A.getClass();
                int iMo849H0 = e42Var.mo849H0(0.0f);
                ar7Var.f1546A.getClass();
                int iMo849H1 = e42Var.mo849H0(0.0f);
                ar7Var.f1546A.getClass();
                int iMo849H2 = e42Var.mo849H0(0.0f);
                ar7Var.f1546A.getClass();
                dd3Var.m2341h(iMo849H0, iMo849H1, iMo849H2, e42Var.mo849H0(0.0f));
                gd3Var.m4032c();
            }
            int i3 = i2 & 4096;
            if (i3 != 0) {
                gd3Var.f10928w = ar7Var.f1566v;
            }
            if ((i2 & 1) != 0) {
                dd3 dd3Var2 = gd3Var.f10914i;
                float f = ar7Var.f1554j;
                fd3 fd3Var = dd3Var2.f5889a;
                if (fd3Var.mo3429c() != f) {
                    fd3Var.mo3411A(f);
                }
            }
            if ((i2 & 2) != 0) {
                dd3 dd3Var3 = gd3Var.f10914i;
                float f2 = ar7Var.f1555k;
                fd3 fd3Var2 = dd3Var3.f5889a;
                if (fd3Var2.mo3424N() != f2) {
                    fd3Var2.mo3440n(f2);
                }
            }
            if ((i2 & 4) != 0) {
                gd3Var.f10914i.m2340g(ar7Var.f1556l);
            }
            if ((i2 & 8) != 0) {
                dd3 dd3Var4 = gd3Var.f10914i;
                float f3 = ar7Var.f1557m;
                fd3 fd3Var3 = dd3Var4.f5889a;
                if (fd3Var3.mo3414D() != f3) {
                    fd3Var3.mo3419I(f3);
                }
            }
            if ((i2 & 16) != 0) {
                dd3 dd3Var5 = gd3Var.f10914i;
                float f4 = ar7Var.f1558n;
                fd3 fd3Var4 = dd3Var5.f5889a;
                if (fd3Var4.mo3450x() != f4) {
                    fd3Var4.mo3433g(f4);
                }
            }
            if ((i2 & 32) != 0) {
                dd3 dd3Var6 = gd3Var.f10914i;
                float f5 = ar7Var.f1559o;
                fd3 fd3Var5 = dd3Var6.f5889a;
                if (fd3Var5.mo3423M() != f5) {
                    fd3Var5.mo3430d(f5);
                    dd3Var6.f5895g = true;
                    dd3Var6.m2334a();
                }
                if (ar7Var.f1559o > 0.0f && !gd3Var.f10912B && (fm5Var2 = gd3Var.f10918m) != null) {
                    fm5Var2.mo240b();
                }
            }
            if ((i2 & 64) != 0) {
                dd3 dd3Var7 = gd3Var.f10914i;
                long j2 = ar7Var.f1560p;
                fd3 fd3Var6 = dd3Var7.f5889a;
                long jMo3446t = fd3Var6.mo3446t();
                int i4 = bc1.f2456j;
                if (!ua9.m10669a(j2, jMo3446t)) {
                    fd3Var6.mo3452z(j2);
                }
            }
            if ((i2 & 128) != 0) {
                dd3 dd3Var8 = gd3Var.f10914i;
                long j3 = ar7Var.f1561q;
                fd3 fd3Var7 = dd3Var8.f5889a;
                long jMo3451y = fd3Var7.mo3451y();
                int i5 = bc1.f2456j;
                if (!ua9.m10669a(j3, jMo3451y)) {
                    fd3Var7.mo3420J(j3);
                }
            }
            if ((i2 & 1024) != 0) {
                dd3 dd3Var9 = gd3Var.f10914i;
                float f6 = ar7Var.f1564t;
                fd3 fd3Var8 = dd3Var9.f5889a;
                if (fd3Var8.mo3444r() != f6) {
                    fd3Var8.mo3432f(f6);
                }
            }
            if ((i2 & 256) != 0) {
                dd3 dd3Var10 = gd3Var.f10914i;
                float f7 = ar7Var.f1562r;
                fd3 fd3Var9 = dd3Var10.f5889a;
                if (fd3Var9.mo3417G() != f7) {
                    fd3Var9.mo3425O(f7);
                }
            }
            if ((i2 & 512) != 0) {
                dd3 dd3Var11 = gd3Var.f10914i;
                float f8 = ar7Var.f1563s;
                fd3 fd3Var10 = dd3Var11.f5889a;
                if (fd3Var10.mo3442p() != f8) {
                    fd3Var10.mo3428b(f8);
                }
            }
            if ((i2 & 2048) != 0) {
                dd3 dd3Var12 = gd3Var.f10914i;
                float f9 = ar7Var.f1565u;
                fd3 fd3Var11 = dd3Var12.f5889a;
                if (fd3Var11.mo3412B() != f9) {
                    fd3Var11.mo3422L(f9);
                }
            }
            if (i3 != 0) {
                j = 4294967295L;
                boolean zM5524a = j79.m5524a(gd3Var.f10928w, j79.f15875b);
                dd3 dd3Var13 = gd3Var.f10914i;
                if (zM5524a) {
                    c = ' ';
                    if (!nq5.m7691c(dd3Var13.f5914z, 9205357640488583168L)) {
                        dd3Var13.f5914z = 9205357640488583168L;
                        dd3Var13.f5889a.mo3445s(9205357640488583168L);
                    }
                } else {
                    c = ' ';
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gd3Var.f10928w >> 32)) * ((int) (gd3Var.f10919n >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gd3Var.f10928w & 4294967295L)) * ((int) (gd3Var.f10919n & 4294967295L)))) & 4294967295L);
                    if (!nq5.m7691c(dd3Var13.f5914z, jFloatToRawIntBits)) {
                        dd3Var13.f5914z = jFloatToRawIntBits;
                        dd3Var13.f5889a.mo3445s(jFloatToRawIntBits);
                    }
                }
            } else {
                c = ' ';
                j = 4294967295L;
            }
            if ((i2 & 16384) != 0) {
                dd3 dd3Var14 = gd3Var.f10914i;
                boolean z3 = ar7Var.f1568x;
                if (dd3Var14.f5887A != z3) {
                    dd3Var14.f5887A = z3;
                    dd3Var14.f5895g = true;
                    dd3Var14.m2334a();
                }
            }
            if ((131072 & i2) != 0) {
                dd3 dd3Var15 = gd3Var.f10914i;
                gy0 gy0Var = ar7Var.f1549D;
                fd3 fd3Var12 = dd3Var15.f5889a;
                if (!z14.m12812k(fd3Var12.mo3431e(), gy0Var)) {
                    fd3Var12.mo3415E(gy0Var);
                }
            }
            if ((262144 & i2) != 0) {
                dd3 dd3Var16 = gd3Var.f10914i;
                fc1 fc1Var = ar7Var.f1550E;
                fd3 fd3Var13 = dd3Var16.f5889a;
                if (!z14.m12812k(fd3Var13.mo3439m(), fc1Var)) {
                    fd3Var13.mo3448v(fc1Var);
                }
            }
            if ((524288 & i2) != 0) {
                dd3 dd3Var17 = gd3Var.f10914i;
                byte b = ar7Var.f1551F;
                fd3 fd3Var14 = dd3Var17.f5889a;
                if (fd3Var14.mo3426P() != b) {
                    fd3Var14.mo3435i(b);
                }
            }
            if ((32768 & i2) != 0) {
                dd3 dd3Var18 = gd3Var.f10914i;
                byte b2 = ar7Var.f1569y;
                if (b2 == 0) {
                    i = 0;
                } else if (b2 == 1) {
                    i = 1;
                } else {
                    i = 2;
                    if (b2 != 2) {
                        fr2.m3619r("Not supported composition strategy");
                        return;
                    }
                }
                fd3 fd3Var15 = dd3Var18.f5889a;
                if (fd3Var15.mo3438l() != i) {
                    fd3Var15.mo3418H(i);
                }
            }
            if ((i2 & 7963) != 0) {
                gd3Var.f10930y = true;
                gd3Var.f10931z = true;
            }
            if (z14.m12812k(gd3Var.f10929x, ar7Var.f1552G)) {
                te4Var2 = te4Var2;
                xj7Var = xj7Var;
                z2 = false;
            } else {
                cr4 cr4Var = ar7Var.f1552G;
                gd3Var.f10929x = cr4Var;
                if (cr4Var == null) {
                    te4Var2 = te4Var2;
                    xj7Var = xj7Var;
                } else {
                    dd3 dd3Var19 = gd3Var.f10914i;
                    if (cr4Var instanceof iv5) {
                        uj7 uj7Var = ((iv5) cr4Var).f15269b;
                        char c2 = c;
                        float f10 = uj7Var.f35799a;
                        float f11 = uj7Var.f35800b;
                        dd3Var19.m2342i((((long) Float.floatToRawIntBits(f10)) << c2) | (((long) Float.floatToRawIntBits(f11)) & j), (((long) Float.floatToRawIntBits(uj7Var.f35801c - f10)) << c2) | (((long) Float.floatToRawIntBits(uj7Var.f35802d - f11)) & j), 0.0f);
                    } else {
                        char c3 = c;
                        if (cr4Var instanceof hv5) {
                            C0951zm c0951zm = ((hv5) cr4Var).f13378b;
                            dd3Var19.f5899k = null;
                            dd3Var19.f5897i = 9205357640488583168L;
                            dd3Var19.f5896h = 0L;
                            dd3Var19.f5898j = 0.0f;
                            dd3Var19.f5895g = true;
                            dd3Var19.f5902n = false;
                            dd3Var19.f5900l = c0951zm;
                            dd3Var19.m2334a();
                        } else {
                            if (!(cr4Var instanceof jv5)) {
                                fr2.m3615n();
                                return;
                            }
                            jv5 jv5Var = (jv5) cr4Var;
                            C0951zm c0951zm2 = jv5Var.f16825c;
                            if (c0951zm2 != null) {
                                dd3Var19.f5899k = null;
                                dd3Var19.f5897i = 9205357640488583168L;
                                dd3Var19.f5896h = 0L;
                                dd3Var19.f5898j = 0.0f;
                                dd3Var19.f5895g = true;
                                dd3Var19.f5902n = false;
                                dd3Var19.f5900l = c0951zm2;
                                dd3Var19.m2334a();
                            } else {
                                jt7 jt7Var = jv5Var.f16824b;
                                dd3Var19.m2342i((((long) Float.floatToRawIntBits(jt7Var.f16770a)) << c3) | (((long) Float.floatToRawIntBits(jt7Var.f16771b)) & j), (((long) Float.floatToRawIntBits(jt7Var.m5881b())) << c3) | (((long) Float.floatToRawIntBits(jt7Var.m5880a())) & j), Float.intBitsToFloat((int) (jt7Var.f16777h >> c3)));
                            }
                        }
                        if (Build.VERSION.SDK_INT < 33 && (((cr4Var instanceof hv5) || ((cr4Var instanceof jv5) && !f95.m3352t(((jv5) cr4Var).f16824b))) && (fm5Var = gd3Var.f10918m) != null)) {
                            fm5Var.mo240b();
                        }
                    }
                    if (Build.VERSION.SDK_INT < 33) {
                        fm5Var.mo240b();
                    }
                }
                z2 = true;
            }
            gd3Var.f10927v = ar7Var.f1553i;
            if (i2 != 0 || z2) {
                ViewParent parent = viewTreeObserverOnGlobalLayoutListenerC0429lj.getParent();
                if (parent != null) {
                    parent.onDescendantInvalidated(viewTreeObserverOnGlobalLayoutListenerC0429lj, viewTreeObserverOnGlobalLayoutListenerC0429lj);
                }
                if (ViewTreeObserverOnGlobalLayoutListenerC0429lj.m6830p()) {
                    viewTreeObserverOnGlobalLayoutListenerC0429lj.m6848Q(0.0f);
                }
            }
            boolean z4 = this.f14791G;
            this.f14791G = ar7Var.f1568x;
            this.f14795K = ar7Var.f1556l;
            boolean z5 = ud4Var2.f35490a == ud4Var.f35490a && ud4Var2.f35491b == ud4Var.f35491b && ud4Var2.f35492c == ud4Var.f35492c && ud4Var2.f35493d == ud4Var.f35493d && ud4Var2.f35494e == ud4Var.f35494e && ud4Var2.f35495f == ud4Var.f35495f && ud4Var2.f35496g == ud4Var.f35496g && ud4Var2.f35497h == ud4Var.f35497h && j79.m5524a(ud4Var2.f35498i, ud4Var.f35498i);
            if (!z || (z5 && z4 == this.f14791G && !xj7Var.f40405i)) {
                te4Var = te4Var2;
            } else {
                te4Var = te4Var2;
                ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj2 = te4Var.f33853v;
                if (viewTreeObserverOnGlobalLayoutListenerC0429lj2 != null) {
                    viewTreeObserverOnGlobalLayoutListenerC0429lj2.m6862z(te4Var);
                }
            }
            if (z5) {
                return;
            }
            te4Var.m10219Q(this);
            if (te4Var.f33838X > 0) {
                ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a = we4.m11489a(te4Var);
                d65 d65Var = (d65) viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.f19866b0.f1683f;
                if (te4Var.f33838X > 0) {
                    ((kf5) d65Var.f5580j).m6248b(te4Var);
                    te4Var.f33837W = true;
                }
                viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.m6841J(null);
            }
        }
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: L */
    public final long mo633L(long j) {
        if (!mo5175j1().f23514v) {
            sy3.m9965b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return mo634M(C0863x8.m11930E(this), we4.m11489a(this.f14787C).m6842K(j));
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0176  */
    /* JADX INFO: renamed from: L1 */
    public final boolean m5162L1(long j) {
        boolean z;
        boolean z2;
        boolean zM6151y;
        if (((((j & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        zv5 zv5Var = this.f14812b0;
        if (zv5Var == null || !this.f14791G) {
            return true;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        dd3 dd3Var = ((gd3) zv5Var).f10914i;
        if (dd3Var.f5887A) {
            cr4 cr4VarM2338e = dd3Var.m2338e();
            if (cr4VarM2338e instanceof iv5) {
                uj7 uj7Var = ((iv5) cr4VarM2338e).f15269b;
                if (uj7Var.f35799a > fIntBitsToFloat || fIntBitsToFloat >= uj7Var.f35801c || uj7Var.f35800b > fIntBitsToFloat2 || fIntBitsToFloat2 >= uj7Var.f35802d) {
                    z = false;
                    z2 = true;
                }
                z = false;
                z2 = true;
            } else if (cr4VarM2338e instanceof jv5) {
                jt7 jt7Var = ((jv5) cr4VarM2338e).f16824b;
                float f = jt7Var.f16770a;
                long j2 = jt7Var.f16775f;
                long j3 = jt7Var.f16777h;
                long j4 = jt7Var.f16776g;
                float f2 = jt7Var.f16773d;
                float f3 = jt7Var.f16771b;
                z = false;
                float f4 = jt7Var.f16772c;
                z2 = true;
                long j5 = jt7Var.f16774e;
                if (fIntBitsToFloat >= f && fIntBitsToFloat < f4 && fIntBitsToFloat2 >= f3 && fIntBitsToFloat2 < f2) {
                    int i = (int) (j5 >> 32);
                    int i2 = (int) (j2 >> 32);
                    if (Float.intBitsToFloat(i2) + Float.intBitsToFloat(i) <= jt7Var.m5881b()) {
                        int i3 = (int) (j3 >> 32);
                        int i4 = (int) (j4 >> 32);
                        if (Float.intBitsToFloat(i4) + Float.intBitsToFloat(i3) <= jt7Var.m5881b()) {
                            int i5 = (int) (j5 & 4294967295L);
                            int i6 = (int) (j3 & 4294967295L);
                            if (Float.intBitsToFloat(i6) + Float.intBitsToFloat(i5) <= jt7Var.m5880a()) {
                                int i7 = (int) (j2 & 4294967295L);
                                int i8 = (int) (j4 & 4294967295L);
                                if (Float.intBitsToFloat(i8) + Float.intBitsToFloat(i7) <= jt7Var.m5880a()) {
                                    float fIntBitsToFloat3 = Float.intBitsToFloat(i) + f;
                                    float fIntBitsToFloat4 = Float.intBitsToFloat(i5) + f3;
                                    float fIntBitsToFloat5 = f4 - Float.intBitsToFloat(i2);
                                    float fIntBitsToFloat6 = Float.intBitsToFloat(i7) + f3;
                                    float fIntBitsToFloat7 = f4 - Float.intBitsToFloat(i4);
                                    float fIntBitsToFloat8 = f2 - Float.intBitsToFloat(i8);
                                    float fIntBitsToFloat9 = f2 - Float.intBitsToFloat(i6);
                                    float fIntBitsToFloat10 = Float.intBitsToFloat(i3) + f;
                                    if (fIntBitsToFloat < fIntBitsToFloat3 && fIntBitsToFloat2 < fIntBitsToFloat4) {
                                        zM6151y = ka5.m6151y(fIntBitsToFloat, fIntBitsToFloat2, jt7Var.f16774e, fIntBitsToFloat3, fIntBitsToFloat4);
                                    } else if (fIntBitsToFloat < fIntBitsToFloat10 && fIntBitsToFloat2 > fIntBitsToFloat9) {
                                        zM6151y = ka5.m6151y(fIntBitsToFloat, fIntBitsToFloat2, jt7Var.f16777h, fIntBitsToFloat10, fIntBitsToFloat9);
                                    } else if (fIntBitsToFloat <= fIntBitsToFloat5 || fIntBitsToFloat2 >= fIntBitsToFloat6) {
                                        zM6151y = (fIntBitsToFloat <= fIntBitsToFloat7 || fIntBitsToFloat2 <= fIntBitsToFloat8) ? z2 : ka5.m6151y(fIntBitsToFloat, fIntBitsToFloat2, jt7Var.f16776g, fIntBitsToFloat7, fIntBitsToFloat8);
                                    } else {
                                        zM6151y = ka5.m6151y(fIntBitsToFloat, fIntBitsToFloat2, jt7Var.f16775f, fIntBitsToFloat5, fIntBitsToFloat6);
                                    }
                                } else {
                                    C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                                    C0951zm.m13051c(c0951zmM1818a, jt7Var);
                                    zM6151y = ka5.m6149w(fIntBitsToFloat, fIntBitsToFloat2, c0951zmM1818a);
                                }
                            } else {
                                C0951zm c0951zmM1818a2 = AbstractC0100cn.m1818a();
                                C0951zm.m13051c(c0951zmM1818a2, jt7Var);
                                zM6151y = ka5.m6149w(fIntBitsToFloat, fIntBitsToFloat2, c0951zmM1818a2);
                            }
                        } else {
                            C0951zm c0951zmM1818a3 = AbstractC0100cn.m1818a();
                            C0951zm.m13051c(c0951zmM1818a3, jt7Var);
                            zM6151y = ka5.m6149w(fIntBitsToFloat, fIntBitsToFloat2, c0951zmM1818a3);
                        }
                    } else {
                        C0951zm c0951zmM1818a4 = AbstractC0100cn.m1818a();
                        C0951zm.m13051c(c0951zmM1818a4, jt7Var);
                        zM6151y = ka5.m6149w(fIntBitsToFloat, fIntBitsToFloat2, c0951zmM1818a4);
                    }
                }
            } else {
                z = false;
                z2 = true;
                if (!(cr4VarM2338e instanceof hv5)) {
                    fr2.m3615n();
                    return false;
                }
                zM6151y = ka5.m6149w(fIntBitsToFloat, fIntBitsToFloat2, ((hv5) cr4VarM2338e).f13378b);
            }
            zM6151y = z;
        } else {
            z = false;
            z2 = true;
        }
        return zM6151y ? z2 : z;
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: M */
    public final long mo634M(be4 be4Var, long j) {
        if (be4Var instanceof av4) {
            av4 av4Var = (av4) be4Var;
            av4Var.f1722i.f43945C.m5185t1();
            return av4Var.mo634M(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        im5 im5VarM5146F1 = m5146F1(be4Var);
        im5VarM5146F1.m5185t1();
        im5 im5VarM5171f1 = m5171f1(im5VarM5146F1);
        while (im5VarM5146F1 != im5VarM5171f1) {
            zv5 zv5Var = im5VarM5146F1.f14812b0;
            if (zv5Var != null) {
                gd3 gd3Var = (gd3) zv5Var;
                float[] fArrM4031b = gd3Var.m4031b();
                if (!gd3Var.f10911A) {
                    j = l15.m6481b(j, fArrM4031b);
                }
            }
            j = dz0.m2648c0(j, im5VarM5146F1.f14798N);
            im5VarM5146F1 = im5VarM5146F1.f14789E;
            im5VarM5146F1.getClass();
        }
        return m5165V0(im5VarM5171f1, j);
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: N */
    public final uj7 mo635N(be4 be4Var, boolean z) {
        if (!mo5175j1().f23514v) {
            sy3.m9965b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!be4Var.mo639g()) {
            sy3.m9965b("LayoutCoordinates " + be4Var + " is not attached!");
        }
        im5 im5VarM5146F1 = m5146F1(be4Var);
        im5VarM5146F1.m5185t1();
        im5 im5VarM5171f1 = m5171f1(im5VarM5146F1);
        we5 we5Var = this.f14800P;
        if (we5Var == null) {
            we5Var = new we5();
            this.f14800P = we5Var;
        }
        we5Var.f38613a = 0.0f;
        we5Var.f38614b = 0.0f;
        we5Var.f38615c = (int) (be4Var.mo642k() >> 32);
        we5Var.f38616d = (int) (be4Var.mo642k() & 4294967295L);
        while (im5VarM5146F1 != im5VarM5171f1) {
            im5VarM5146F1.m5150B1(we5Var, z, false);
            if (we5Var.m11491b()) {
                return uj7.f35798e;
            }
            im5VarM5146F1 = im5VarM5146F1.f14789E;
            im5VarM5146F1.getClass();
        }
        m5164U0(im5VarM5171f1, we5Var, z);
        return new uj7(we5Var.f38613a, we5Var.f38614b, we5Var.f38615c, we5Var.f38616d);
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: P */
    public final long mo636P(long j) {
        if (!mo5175j1().f23514v) {
            sy3.m9965b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        m5185t1();
        while (this != null) {
            te4 te4Var = this.f14787C;
            if (this == ((im5) te4Var.f33828N.f13142e) && !te4Var.f33842k) {
                long jM11038b = we4.m11489a(te4Var).getRectManager().m11038b(te4Var);
                if (!p04.m8246b(jM11038b, 9223372034707292159L)) {
                    return dz0.m2648c0(j, jM11038b);
                }
            }
            zv5 zv5Var = this.f14812b0;
            if (zv5Var != null) {
                gd3 gd3Var = (gd3) zv5Var;
                float[] fArrM4031b = gd3Var.m4031b();
                if (!gd3Var.f10911A) {
                    j = l15.m6481b(j, fArrM4031b);
                }
            }
            j = dz0.m2648c0(j, this.f14798N);
            this = this.f14789E;
        }
        return j;
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: R0 */
    public final void mo5163R0() {
        dd3 dd3Var = this.f14813c0;
        long j = this.f14798N;
        if (dd3Var != null) {
            mo3184d0(j, this.f14799O, dd3Var);
        } else {
            mo3183c0(j, this.f14799O, this.f14792H);
        }
    }

    /* JADX INFO: renamed from: U0 */
    public final void m5164U0(im5 im5Var, we5 we5Var, boolean z) {
        if (im5Var != this) {
            im5 im5Var2 = this.f14789E;
            if (im5Var2 != null) {
                im5Var2.m5164U0(im5Var, we5Var, z);
            }
            long j = this.f14798N;
            float f = (int) (j >> 32);
            we5Var.f38613a -= f;
            we5Var.f38615c -= f;
            float f2 = (int) (j & 4294967295L);
            we5Var.f38614b -= f2;
            we5Var.f38616d -= f2;
            zv5 zv5Var = this.f14812b0;
            if (zv5Var != null) {
                gd3 gd3Var = (gd3) zv5Var;
                float[] fArrM4030a = gd3Var.m4030a();
                if (!gd3Var.f10911A) {
                    if (fArrM4030a == null) {
                        we5Var.f38613a = 0.0f;
                        we5Var.f38614b = 0.0f;
                        we5Var.f38615c = 0.0f;
                        we5Var.f38616d = 0.0f;
                    } else {
                        l15.m6482c(fArrM4030a, we5Var);
                    }
                }
                if (this.f14791G && z) {
                    long j2 = this.f19045k;
                    we5Var.m11490a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                }
            }
        }
    }

    /* JADX INFO: renamed from: V0 */
    public final long m5165V0(im5 im5Var, long j) {
        if (im5Var == this) {
            return j;
        }
        im5 im5Var2 = this.f14789E;
        return (im5Var2 == null || z14.m12812k(im5Var, im5Var2)) ? m5172g1(j) : m5172g1(im5Var2.m5165V0(im5Var, j));
    }

    /* JADX INFO: renamed from: W0 */
    public final long m5166W0(long j) {
        float fMo3181Z;
        float fMo3180X;
        if (m5176k1()) {
            uj7 uj7Var = this.f14803S;
            fMo3181Z = uj7Var.f35801c - uj7Var.f35799a;
        } else {
            fMo3181Z = mo3181Z();
        }
        if (m5176k1()) {
            uj7 uj7Var2 = this.f14803S;
            fMo3180X = uj7Var2.f35802d - uj7Var2.f35800b;
        } else {
            fMo3180X = mo3180X();
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - fMo3181Z;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - fMo3180X;
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat / 2.0f))) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 / 2.0f))) & 4294967295L);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return this.f14787C.f33821G.mo184b();
    }

    /* JADX INFO: renamed from: b1 */
    public final float m5167b1(long j, long j2) {
        if (mo3181Z() >= Float.intBitsToFloat((int) (j2 >> 32)) && mo3180X() >= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jM5166W0 = m5166W0(j2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM5166W0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM5166W0 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat3 < 0.0f ? -fIntBitsToFloat3 : fIntBitsToFloat3 - mo3181Z());
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat4 < 0.0f ? -fIntBitsToFloat4 : fIntBitsToFloat4 - mo3180X()))) & 4294967295L);
        if ((fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) && Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) <= fIntBitsToFloat && Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits)) <= fIntBitsToFloat2) {
            return nq5.m7693e(jFloatToRawIntBits);
        }
        return Float.POSITIVE_INFINITY;
    }

    /* JADX INFO: renamed from: c1 */
    public final void m5168c1(x61 x61Var, dd3 dd3Var) {
        zv5 zv5Var = this.f14812b0;
        if (zv5Var == null) {
            long j = this.f14798N;
            float f = (int) (j >> 32);
            float f2 = (int) (j & 4294967295L);
            x61Var.mo9347o(f, f2);
            m5169d1(x61Var, dd3Var);
            x61Var.mo9347o(-f, -f2);
            return;
        }
        gd3 gd3Var = (gd3) zv5Var;
        a71 a71Var = gd3Var.f10926u;
        gd3Var.m4036g();
        gd3Var.f10912B = gd3Var.f10914i.f5889a.mo3423M() > 0.0f;
        oa1 oa1Var = a71Var.f301j;
        oa1Var.m7904V(x61Var);
        oa1Var.f25077k = dd3Var;
        b04.m781s(a71Var, gd3Var.f10914i);
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: d */
    public final long mo638d(long j) {
        long jMo636P = mo636P(j);
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a = we4.m11489a(this.f14787C);
        viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.m6836E();
        return l15.m6481b(jMo636P, viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.f19871g0);
    }

    @Override // p000.l36
    /* JADX INFO: renamed from: d0 */
    public void mo3184d0(long j, float f, dd3 dd3Var) {
        m5148A1(j, f, null, dd3Var);
        if (this.f40907v) {
            return;
        }
        this.f14787C.f33829O.f40198p.m9131w0();
    }

    /* JADX INFO: renamed from: d1 */
    public final void m5169d1(x61 x61Var, dd3 dd3Var) {
        im5 im5Var;
        x61 x61Var2;
        dd3 dd3Var2;
        nb5 nb5VarM5177l1 = m5177l1(4);
        if (nb5VarM5177l1 == null) {
            mo5193z1(x61Var, dd3Var);
            return;
        }
        te4 te4Var = this.f14787C;
        te4Var.getClass();
        ve4 sharedDrawScope = we4.m11489a(te4Var).getSharedDrawScope();
        long jM11778O = x11.m11778O(this.f19045k);
        sharedDrawScope.getClass();
        kf5 kf5Var = null;
        while (nb5VarM5177l1 != null) {
            if (nb5VarM5177l1 instanceof kd2) {
                im5Var = this;
                x61Var2 = x61Var;
                dd3Var2 = dd3Var;
                sharedDrawScope.m11010c(x61Var2, jM11778O, im5Var, (kd2) nb5VarM5177l1, dd3Var2);
            } else {
                im5Var = this;
                x61Var2 = x61Var;
                dd3Var2 = dd3Var;
                if ((nb5VarM5177l1.f23503k & 4) != 0 && (nb5VarM5177l1 instanceof k32)) {
                    int i = 0;
                    for (nb5 nb5Var = ((k32) nb5VarM5177l1).f17225x; nb5Var != null; nb5Var = nb5Var.f23506n) {
                        if ((nb5Var.f23503k & 4) != 0) {
                            i++;
                            if (i == 1) {
                                nb5VarM5177l1 = nb5Var;
                            } else {
                                if (kf5Var == null) {
                                    kf5Var = new kf5(0, new nb5[16]);
                                }
                                if (nb5VarM5177l1 != null) {
                                    kf5Var.m6248b(nb5VarM5177l1);
                                    nb5VarM5177l1 = null;
                                }
                                kf5Var.m6248b(nb5Var);
                            }
                        }
                    }
                    if (i == 1) {
                    }
                }
                x61Var = x61Var2;
                this = im5Var;
                dd3Var = dd3Var2;
            }
            nb5VarM5177l1 = C0823w5.m11348K(kf5Var);
            x61Var = x61Var2;
            this = im5Var;
            dd3Var = dd3Var2;
        }
    }

    /* JADX INFO: renamed from: e1 */
    public abstract void mo5170e1();

    /* JADX INFO: renamed from: f1 */
    public final im5 m5171f1(im5 im5Var) {
        te4 te4VarM10252u = im5Var.f14787C;
        te4 te4Var = this.f14787C;
        if (te4VarM10252u == te4Var) {
            nb5 nb5VarMo5175j1 = im5Var.mo5175j1();
            nb5 nb5VarMo5175j2 = mo5175j1();
            if (!nb5VarMo5175j2.f23501i.f23514v) {
                sy3.m9965b("visitLocalAncestors called on an unattached node");
            }
            nb5 nb5Var = nb5VarMo5175j2.f23501i;
            while (true) {
                nb5Var = nb5Var.f23505m;
                if (nb5Var == null) {
                    break;
                }
                if ((nb5Var.f23503k & 2) != 0 && nb5Var == nb5VarMo5175j1) {
                    return im5Var;
                }
            }
            return this;
        }
        while (te4VarM10252u.f33855x > te4Var.f33855x) {
            te4VarM10252u = te4VarM10252u.m10252u();
            te4VarM10252u.getClass();
        }
        te4 te4VarM10252u2 = te4Var;
        while (te4VarM10252u2.f33855x > te4VarM10252u.f33855x) {
            te4VarM10252u2 = te4VarM10252u2.m10252u();
            te4VarM10252u2.getClass();
        }
        while (te4VarM10252u != te4VarM10252u2) {
            te4VarM10252u = te4VarM10252u.m10252u();
            te4VarM10252u2 = te4VarM10252u2.m10252u();
            if (te4VarM10252u == null || te4VarM10252u2 == null) {
                fr2.m3618q("layouts are not part of the same hierarchy");
                return null;
            }
        }
        if (te4VarM10252u2 != te4Var) {
            if (te4VarM10252u != im5Var.f14787C) {
                return (yy3) te4VarM10252u.f33828N.f13141d;
            }
            return im5Var;
        }
        return this;
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: g */
    public final boolean mo639g() {
        return mo5175j1().f23514v;
    }

    /* JADX INFO: renamed from: g1 */
    public final long m5172g1(long j) {
        long j2 = this.f14798N;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) - ((int) (j2 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L);
        zv5 zv5Var = this.f14812b0;
        if (zv5Var != null) {
            gd3 gd3Var = (gd3) zv5Var;
            float[] fArrM4030a = gd3Var.m4030a();
            if (fArrM4030a == null) {
                return 9187343241974906880L;
            }
            if (!gd3Var.f10911A) {
                return l15.m6481b(jFloatToRawIntBits, fArrM4030a);
            }
        }
        return jFloatToRawIntBits;
    }

    @Override // p000.t14
    public final ce4 getLayoutDirection() {
        return this.f14787C.f33822H;
    }

    /* JADX INFO: renamed from: h1 */
    public abstract zu4 mo5173h1();

    @Override // p000.be4
    /* JADX INFO: renamed from: i */
    public final void mo640i(float[] fArr) {
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a = we4.m11489a(this.f14787C);
        m5159I1(m5146F1(C0863x8.m11930E(this)), fArr);
        viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.m6856t(fArr);
    }

    /* JADX INFO: renamed from: i1 */
    public final long m5174i1() {
        return this.f14793I.mo850P0(this.f14787C.f33823I.mo7995d());
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: j */
    public final void mo641j(be4 be4Var, float[] fArr) {
        im5 im5VarM5146F1 = m5146F1(be4Var);
        im5VarM5146F1.m5185t1();
        im5 im5VarM5171f1 = m5171f1(im5VarM5146F1);
        l15.m6483d(fArr);
        im5VarM5146F1.m5159I1(im5VarM5171f1, fArr);
        m5158H1(im5VarM5171f1, fArr);
    }

    /* JADX INFO: renamed from: j1 */
    public abstract nb5 mo5175j1();

    @Override // p000.be4
    /* JADX INFO: renamed from: k */
    public final long mo642k() {
        return this.f19045k;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return this.f14787C.f33821G.mo188k0();
    }

    /* JADX INFO: renamed from: k1 */
    public final boolean m5176k1() {
        return this.f14805U && !this.f14803S.m10736j();
    }

    /* JADX INFO: renamed from: l1 */
    public final nb5 m5177l1(int i) {
        boolean zM5755g = jm5.m5755g(i);
        nb5 nb5VarMo5175j1 = mo5175j1();
        if (!zM5755g && (nb5VarMo5175j1 = nb5VarMo5175j1.f23505m) == null) {
            return null;
        }
        for (nb5 nb5VarM5178m1 = m5178m1(zM5755g); nb5VarM5178m1 != null && (nb5VarM5178m1.f23504l & i) != 0; nb5VarM5178m1 = nb5VarM5178m1.f23506n) {
            if ((nb5VarM5178m1.f23503k & i) != 0) {
                return nb5VarM5178m1;
            }
            if (nb5VarM5178m1 == nb5VarMo5175j1) {
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m1 */
    public final nb5 m5178m1(boolean z) {
        nb5 nb5VarMo5175j1;
        C0288hp c0288hp = this.f14787C.f33828N;
        if (((im5) c0288hp.f13142e) == this) {
            return (nb5) c0288hp.f13144g;
        }
        im5 im5Var = this.f14789E;
        if (!z) {
            if (im5Var != null) {
                return im5Var.mo5175j1();
            }
            return null;
        }
        if (im5Var == null || (nb5VarMo5175j1 = im5Var.mo5175j1()) == null) {
            return null;
        }
        return nb5VarMo5175j1.f23506n;
    }

    /* JADX INFO: renamed from: n1 */
    public final void m5179n1(nb5 nb5Var, hm5 hm5Var, long j, cg3 cg3Var, int i, boolean z) {
        if (nb5Var == null) {
            mo5182q1(hm5Var, j, cg3Var, i, z);
            return;
        }
        if (!hm5Var.mo4619g(nb5Var)) {
            m5179n1(du4.m2533D(nb5Var, hm5Var.mo4151f()), hm5Var, j, cg3Var, i, z);
            return;
        }
        int i2 = cg3Var.f4233k;
        pe5 pe5Var = cg3Var.f4231i;
        cg3Var.m1724c(i2 + 1, pe5Var.f27194b);
        cg3Var.f4233k++;
        pe5Var.m8393a(nb5Var);
        cg3Var.f4232j.m4049a(ni0.m7554j(-1.0f, z, false));
        m5179n1(du4.m2533D(nb5Var, hm5Var.mo4151f()), hm5Var, j, cg3Var, i, z);
        cg3Var.f4233k = i2;
    }

    /* JADX INFO: renamed from: o1 */
    public final void m5180o1(nb5 nb5Var, hm5 hm5Var, long j, cg3 cg3Var, int i, boolean z, float f) {
        if (nb5Var == null) {
            mo5182q1(hm5Var, j, cg3Var, i, z);
            return;
        }
        if (!hm5Var.mo4619g(nb5Var)) {
            m5180o1(du4.m2533D(nb5Var, hm5Var.mo4151f()), hm5Var, j, cg3Var, i, z, f);
            return;
        }
        int i2 = cg3Var.f4233k;
        pe5 pe5Var = cg3Var.f4231i;
        cg3Var.m1724c(i2 + 1, pe5Var.f27194b);
        cg3Var.f4233k++;
        pe5Var.m8393a(nb5Var);
        cg3Var.f4232j.m4049a(ni0.m7554j(f, z, false));
        m5192y1(du4.m2533D(nb5Var, hm5Var.mo4151f()), hm5Var, j, cg3Var, i, z, f, true);
        cg3Var.f4233k = i2;
    }

    /* JADX INFO: renamed from: p1 */
    public final void m5181p1(hm5 hm5Var, long j, cg3 cg3Var, int i, boolean z) {
        boolean z2;
        pe5 pe5Var = cg3Var.f4231i;
        nb5 nb5VarM5177l1 = m5177l1(hm5Var.mo4151f());
        boolean z3 = false;
        if (!m5162L1(j)) {
            if (i == 1) {
                float fM5167b1 = m5167b1(j, m5174i1());
                if ((Float.floatToRawIntBits(fM5167b1) & Integer.MAX_VALUE) < 2139095040) {
                    if (cg3Var.f4233k != pe5Var.f27194b - 1) {
                        if (zl5.m13035n(cg3Var.m1723a(), ni0.m7554j(fM5167b1, false, false)) <= 0) {
                            return;
                        }
                    }
                    m5180o1(nb5VarM5177l1, hm5Var, j, cg3Var, i, false, fM5167b1);
                    return;
                }
                return;
            }
            return;
        }
        if (nb5VarM5177l1 == null) {
            mo5182q1(hm5Var, j, cg3Var, i, z);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < mo3181Z() && fIntBitsToFloat2 < mo3180X()) {
            m5179n1(nb5VarM5177l1, hm5Var, j, cg3Var, i, z);
            return;
        }
        float fM5167b2 = i == 1 ? m5167b1(j, m5174i1()) : Float.POSITIVE_INFINITY;
        if ((Float.floatToRawIntBits(fM5167b2) & Integer.MAX_VALUE) < 2139095040) {
            if (cg3Var.f4233k == pe5Var.f27194b - 1) {
                z2 = z;
            } else {
                z2 = z;
                if (zl5.m13035n(cg3Var.m1723a(), ni0.m7554j(fM5167b2, z2, false)) > 0) {
                }
            }
            z3 = true;
        } else {
            z2 = z;
        }
        m5192y1(nb5VarM5177l1, hm5Var, j, cg3Var, i, z2, fM5167b2, z3);
    }

    /* JADX INFO: renamed from: q1 */
    public void mo5182q1(hm5 hm5Var, long j, cg3 cg3Var, int i, boolean z) {
        im5 im5Var = this.f14788D;
        if (im5Var != null) {
            im5Var.m5181p1(hm5Var, im5Var.m5172g1(j), cg3Var, i, z);
        }
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: r */
    public final long mo643r(long j) {
        if (!mo5175j1().f23514v) {
            sy3.m9965b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return we4.m11489a(this.f14787C).m6857u(mo636P(j));
    }

    /* JADX INFO: renamed from: r1 */
    public final void m5183r1() {
        zv5 zv5Var = this.f14812b0;
        if (zv5Var != null) {
            ((gd3) zv5Var).m4032c();
            return;
        }
        im5 im5Var = this.f14789E;
        if (im5Var != null) {
            im5Var.m5183r1();
        }
    }

    /* JADX INFO: renamed from: s1 */
    public final boolean m5184s1() {
        if (this.f14812b0 != null && this.f14795K <= 0.0f) {
            return true;
        }
        im5 im5Var = this.f14789E;
        if (im5Var != null) {
            return im5Var.m5184s1();
        }
        return false;
    }

    /* JADX INFO: renamed from: t1 */
    public final void m5185t1() {
        this.f14787C.f33829O.m12101b();
    }

    @Override // p000.be4
    /* JADX INFO: renamed from: u */
    public final long mo644u(long j) {
        if (!mo5175j1().f23514v) {
            sy3.m9965b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        be4 be4VarM11930E = C0863x8.m11930E(this);
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a = we4.m11489a(this.f14787C);
        viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.m6836E();
        return mo634M(be4VarM11930E, nq5.m7694f(l15.m6481b(j, viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.f19872h0), be4VarM11930E.mo636P(0L)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [nb5] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [nb5] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX INFO: renamed from: u1 */
    public final void m5186u1() {
        nb5 nb5VarMo5175j1;
        boolean zM5755g = jm5.m5755g(128);
        nb5 nb5VarM5178m1 = m5178m1(zM5755g);
        if (nb5VarM5178m1 == null || (nb5VarM5178m1.f23501i.f23504l & 128) == 0) {
            return;
        }
        nd8 nd8VarM4155c = gm7.m4155c();
        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
        try {
            if (!zM5755g) {
                nb5VarMo5175j1 = mo5175j1().f23505m;
                if (nb5VarMo5175j1 != null) {
                }
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            }
            nb5VarMo5175j1 = mo5175j1();
            for (nb5 nb5VarM5178m2 = m5178m1(zM5755g); nb5VarM5178m2 != null && (nb5VarM5178m2.f23504l & 128) != 0; nb5VarM5178m2 = nb5VarM5178m2.f23506n) {
                if ((nb5VarM5178m2.f23503k & 128) != 0) {
                    ?? M11348K = nb5VarM5178m2;
                    ?? kf5Var = 0;
                    while (M11348K != 0) {
                        if (M11348K instanceof x15) {
                            ((x15) M11348K).mo3649a(this.f19045k);
                        } else if ((M11348K.f23503k & 128) != 0 && (M11348K instanceof k32)) {
                            nb5 nb5Var = ((k32) M11348K).f17225x;
                            int i = 0;
                            M11348K = M11348K;
                            kf5Var = kf5Var;
                            while (nb5Var != null) {
                                if ((nb5Var.f23503k & 128) != 0) {
                                    i++;
                                    kf5Var = kf5Var;
                                    if (i == 1) {
                                        M11348K = nb5Var;
                                    } else {
                                        if (kf5Var == 0) {
                                            kf5Var = new kf5(0, new nb5[16]);
                                        }
                                        if (M11348K != 0) {
                                            kf5Var.m6248b(M11348K);
                                            M11348K = 0;
                                        }
                                        kf5Var.m6248b(nb5Var);
                                    }
                                }
                                nb5Var = nb5Var.f23506n;
                                M11348K = M11348K;
                                kf5Var = kf5Var;
                            }
                            if (i != 1) {
                            }
                        }
                        M11348K = C0823w5.m11348K(kf5Var);
                    }
                }
                if (nb5VarM5178m2 == nb5VarMo5175j1) {
                    break;
                }
            }
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
        } catch (Throwable th) {
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [nb5] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [nb5] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX INFO: renamed from: v1 */
    public final void m5187v1() {
        boolean zM5755g = jm5.m5755g(4194304);
        nb5 nb5VarMo5175j1 = mo5175j1();
        if (zM5755g || (nb5VarMo5175j1 = nb5VarMo5175j1.f23505m) != null) {
            for (nb5 nb5VarM5178m1 = m5178m1(zM5755g); nb5VarM5178m1 != null && (nb5VarM5178m1.f23504l & 4194304) != 0; nb5VarM5178m1 = nb5VarM5178m1.f23506n) {
                if ((nb5VarM5178m1.f23503k & 4194304) != 0) {
                    ?? M11348K = nb5VarM5178m1;
                    ?? kf5Var = 0;
                    while (M11348K != 0) {
                        if (M11348K instanceof zd4) {
                            ((zd4) M11348K).mo2458r(this);
                        } else if ((M11348K.f23503k & 4194304) != 0 && (M11348K instanceof k32)) {
                            nb5 nb5Var = ((k32) M11348K).f17225x;
                            int i = 0;
                            M11348K = M11348K;
                            kf5Var = kf5Var;
                            while (nb5Var != null) {
                                if ((nb5Var.f23503k & 4194304) != 0) {
                                    i++;
                                    kf5Var = kf5Var;
                                    if (i == 1) {
                                        M11348K = nb5Var;
                                    } else {
                                        if (kf5Var == 0) {
                                            kf5Var = new kf5(0, new nb5[16]);
                                        }
                                        if (M11348K != 0) {
                                            kf5Var.m6248b(M11348K);
                                            M11348K = 0;
                                        }
                                        kf5Var.m6248b(nb5Var);
                                    }
                                }
                                nb5Var = nb5Var.f23506n;
                                M11348K = M11348K;
                                kf5Var = kf5Var;
                            }
                            if (i != 1) {
                            }
                        }
                        M11348K = C0823w5.m11348K(kf5Var);
                    }
                }
                if (nb5VarM5178m1 == nb5VarMo5175j1) {
                    return;
                }
            }
        }
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: w0 */
    public final xu4 mo5188w0() {
        return this.f14788D;
    }

    /* JADX INFO: renamed from: w1 */
    public final void m5189w1() {
        this.f14790F = true;
        this.f14810Z.mo240b();
        m5152C1();
        if (p04.m8246b(this.f14798N, 0L)) {
            return;
        }
        this.f14787C.m10219Q(this);
    }

    /* JADX INFO: renamed from: x1 */
    public final void m5191x1() {
        boolean zM5755g = jm5.m5755g(1048576);
        nb5 nb5VarM5178m1 = m5178m1(zM5755g);
        if (nb5VarM5178m1 == null || (nb5VarM5178m1.f23501i.f23504l & 1048576) == 0) {
            return;
        }
        nb5 nb5VarMo5175j1 = mo5175j1();
        if (zM5755g || (nb5VarMo5175j1 = nb5VarMo5175j1.f23505m) != null) {
            for (nb5 nb5VarM5178m2 = m5178m1(zM5755g); nb5VarM5178m2 != null && (nb5VarM5178m2.f23504l & 1048576) != 0; nb5VarM5178m2 = nb5VarM5178m2.f23506n) {
                if ((nb5VarM5178m2.f23503k & 1048576) != 0) {
                    nb5 nb5VarM11348K = nb5VarM5178m2;
                    kf5 kf5Var = null;
                    while (nb5VarM11348K != null) {
                        if (nb5VarM11348K instanceof zz2) {
                        } else if ((nb5VarM11348K.f23503k & 1048576) != 0 && (nb5VarM11348K instanceof k32)) {
                            int i = 0;
                            for (nb5 nb5Var = ((k32) nb5VarM11348K).f17225x; nb5Var != null; nb5Var = nb5Var.f23506n) {
                                if ((nb5Var.f23503k & 1048576) != 0) {
                                    i++;
                                    if (i == 1) {
                                        nb5VarM11348K = nb5Var;
                                    } else {
                                        if (kf5Var == null) {
                                            kf5Var = new kf5(0, new nb5[16]);
                                        }
                                        if (nb5VarM11348K != null) {
                                            kf5Var.m6248b(nb5VarM11348K);
                                            nb5VarM11348K = null;
                                        }
                                        kf5Var.m6248b(nb5Var);
                                    }
                                }
                            }
                            if (i != 1) {
                            }
                        }
                        nb5VarM11348K = C0823w5.m11348K(kf5Var);
                    }
                }
                if (nb5VarM5178m2 == nb5VarMo5175j1) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [nb5] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [nb5] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // p000.l36, p000.o15
    /* JADX INFO: renamed from: y */
    public final Object mo31y() {
        te4 te4Var = this.f14787C;
        if (!te4Var.f33828N.m4646g(64)) {
            return null;
        }
        mo5175j1();
        Object objMo4048c = null;
        for (nb5 nb5Var = (dq8) te4Var.f33828N.f13143f; nb5Var != null; nb5Var = nb5Var.f23505m) {
            if ((nb5Var.f23503k & 64) != 0) {
                ?? M11348K = nb5Var;
                ?? kf5Var = 0;
                while (M11348K != 0) {
                    if (M11348K instanceof my5) {
                        objMo4048c = ((my5) M11348K).mo4048c(te4Var.f33821G, objMo4048c);
                    } else if ((M11348K.f23503k & 64) != 0 && (M11348K instanceof k32)) {
                        nb5 nb5Var2 = ((k32) M11348K).f17225x;
                        int i = 0;
                        M11348K = M11348K;
                        kf5Var = kf5Var;
                        while (nb5Var2 != null) {
                            if ((nb5Var2.f23503k & 64) != 0) {
                                i++;
                                kf5Var = kf5Var;
                                if (i == 1) {
                                    M11348K = nb5Var2;
                                } else {
                                    if (kf5Var == 0) {
                                        kf5Var = new kf5(0, new nb5[16]);
                                    }
                                    if (M11348K != 0) {
                                        kf5Var.m6248b(M11348K);
                                        M11348K = 0;
                                    }
                                    kf5Var.m6248b(nb5Var2);
                                }
                            }
                            nb5Var2 = nb5Var2.f23506n;
                            M11348K = M11348K;
                            kf5Var = kf5Var;
                        }
                        if (i != 1) {
                        }
                    }
                    M11348K = C0823w5.m11348K(kf5Var);
                }
            }
        }
        return objMo4048c;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01d5 A[PHI: r3
  0x01d5: PHI (r3v18 ??) = (r3v1 ??), (r3v1 ??), (r3v20 ??) binds: [B:55:0x019e, B:57:0x01a2, B:71:0x01cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [nb5] */
    /* JADX WARN: Type inference failed for: r2v22, types: [nb5] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v18, types: [kf5] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22, types: [kf5] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX INFO: renamed from: y1 */
    public final void m5192y1(nb5 nb5Var, hm5 hm5Var, long j, cg3 cg3Var, int i, boolean z, float f, boolean z2) {
        char c;
        int i2;
        ?? M11348K;
        pe5 pe5Var = cg3Var.f4231i;
        if (nb5Var == null) {
            mo5182q1(hm5Var, j, cg3Var, i, z);
            return;
        }
        if (!hm5Var.mo4619g(nb5Var)) {
            m5192y1(du4.m2533D(nb5Var, hm5Var.mo4151f()), hm5Var, j, cg3Var, i, z, f, z2);
            return;
        }
        int i3 = i;
        if (i3 == 3 || i3 == 4) {
            ?? r2 = nb5Var;
            ?? kf5Var = 0;
            while (r2 != 0) {
                if (r2 instanceof qt6) {
                    long jMo6902u = ((qt6) r2).mo6902u();
                    int i4 = (int) (j >> 32);
                    float fIntBitsToFloat = Float.intBitsToFloat(i4);
                    te4 te4Var = this.f14787C;
                    ce4 ce4Var = te4Var.f33822H;
                    int i5 = a19.f48b;
                    long j2 = Long.MIN_VALUE & jMo6902u;
                    ce4 ce4Var2 = ce4.f4130i;
                    if (j2 == 0 || ce4Var == ce4Var2) {
                        c = 30;
                        i2 = (int) jMo6902u;
                    } else {
                        c = 30;
                        i2 = (int) (jMo6902u >> 30);
                    }
                    if (fIntBitsToFloat < (-(i2 & 32767))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i4) >= mo3181Z() + (((j2 == 0 || te4Var.f33822H == ce4Var2) ? (int) (jMo6902u >> c) : (int) jMo6902u) & 32767)) {
                        break;
                    }
                    int i6 = (int) (j & 4294967295L);
                    if (Float.intBitsToFloat(i6) < (-(((int) (jMo6902u >> 15)) & 32767))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i6) >= (((int) (jMo6902u >> 45)) & 32767) + mo3180X()) {
                        break;
                    }
                    ge5 ge5Var = cg3Var.f4232j;
                    int i7 = cg3Var.f4233k;
                    int i8 = pe5Var.f27194b;
                    if (i7 == i8 - 1) {
                        cg3Var.m1724c(i7 + 1, i8);
                        cg3Var.f4233k++;
                        pe5Var.m8393a(nb5Var);
                        ge5Var.m4049a(ni0.m7554j(0.0f, z, true));
                        m5192y1(du4.m2533D(nb5Var, hm5Var.mo4151f()), hm5Var, j, cg3Var, i3, z, f, z2);
                        cg3Var.f4233k = i7;
                        return;
                    }
                    long jM1723a = cg3Var.m1723a();
                    int i9 = cg3Var.f4233k;
                    if (!zl5.m13002B(jM1723a)) {
                        if (zl5.m13042u(jM1723a) > 0.0f) {
                            int i10 = cg3Var.f4233k;
                            cg3Var.m1724c(i10 + 1, pe5Var.f27194b);
                            cg3Var.f4233k++;
                            pe5Var.m8393a(nb5Var);
                            ge5Var.m4049a(ni0.m7554j(0.0f, z, true));
                            m5192y1(du4.m2533D(nb5Var, hm5Var.mo4151f()), hm5Var, j, cg3Var, i, z, f, z2);
                            cg3Var.f4233k = i10;
                            return;
                        }
                        return;
                    }
                    int i11 = pe5Var.f27194b;
                    int i12 = i11 - 1;
                    cg3Var.f4233k = i12;
                    cg3Var.m1724c(i11, pe5Var.f27194b);
                    cg3Var.f4233k++;
                    pe5Var.m8393a(nb5Var);
                    ge5Var.m4049a(ni0.m7554j(0.0f, z, true));
                    m5192y1(du4.m2533D(nb5Var, hm5Var.mo4151f()), hm5Var, j, cg3Var, i, z, f, z2);
                    cg3Var.f4233k = i12;
                    if (zl5.m13042u(cg3Var.m1723a()) < 0.0f) {
                        cg3Var.m1724c(i9 + 1, cg3Var.f4233k + 1);
                    }
                    cg3Var.f4233k = i9;
                    return;
                }
                if ((r2.f23503k & 16) == 0 || !(r2 instanceof k32)) {
                    M11348K = C0823w5.m11348K(kf5Var);
                } else {
                    nb5 nb5Var2 = ((k32) r2).f17225x;
                    int i13 = 0;
                    M11348K = r2;
                    kf5Var = kf5Var;
                    while (nb5Var2 != null) {
                        if ((nb5Var2.f23503k & 16) != 0) {
                            i13++;
                            kf5Var = kf5Var;
                            if (i13 == 1) {
                                M11348K = nb5Var2;
                            } else {
                                if (kf5Var == 0) {
                                    kf5Var = new kf5(0, new nb5[16]);
                                }
                                if (M11348K != 0) {
                                    kf5Var.m6248b(M11348K);
                                    M11348K = 0;
                                }
                                kf5Var.m6248b(nb5Var2);
                            }
                        }
                        nb5Var2 = nb5Var2.f23506n;
                        M11348K = M11348K;
                        kf5Var = kf5Var;
                    }
                    if (i13 != 1) {
                        M11348K = C0823w5.m11348K(kf5Var);
                    }
                }
                i3 = i;
                r2 = M11348K;
                kf5Var = kf5Var;
            }
        }
        if (z2) {
            m5180o1(nb5Var, hm5Var, j, cg3Var, i, z, f);
        } else {
            m5156E1(nb5Var, hm5Var, j, cg3Var, i, z, f);
        }
    }

    @Override // p000.xu4, p000.aw5
    /* JADX INFO: renamed from: z */
    public final boolean mo669z() {
        return (this.f14812b0 == null || this.f14790F || !this.f14787C.m10213K()) ? false : true;
    }

    /* JADX INFO: renamed from: z1 */
    public void mo5193z1(x61 x61Var, dd3 dd3Var) {
        te4 te4Var = this.f14787C;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a = we4.m11489a(te4Var);
        kf5 kf5VarM10256y = te4Var.m10256y();
        Object[] objArr = kf5VarM10256y.f17776i;
        int i = kf5VarM10256y.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            te4 te4Var2 = (te4) objArr[i2];
            if (te4Var2.m10214L()) {
                te4Var2.m10240i(x61Var, dd3Var);
            }
        }
        if (viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.getShowLayoutBounds()) {
            C0617qm c0617qm = yy3.f42524m0;
            long j = this.f19045k;
            x61Var.mo9344l(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, c0617qm);
        }
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: x0 */
    public final be4 mo5190x0() {
        return this;
    }
}
