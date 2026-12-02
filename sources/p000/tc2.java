package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tc2 extends k32 implements qt6, xx3, jj1, cd2 {

    /* JADX INFO: renamed from: A */
    public boolean f33679A;

    /* JADX INFO: renamed from: B */
    public ee5 f33680B;

    /* JADX INFO: renamed from: C */
    public f11 f33681C;

    /* JADX INFO: renamed from: D */
    public vc2 f33682D;

    /* JADX INFO: renamed from: E */
    public boolean f33683E;

    /* JADX INFO: renamed from: F */
    public boolean f33684F;

    /* JADX INFO: renamed from: G */
    public ub2 f33685G;

    /* JADX INFO: renamed from: H */
    public long f33686H = 0;

    /* JADX INFO: renamed from: I */
    public z93 f33687I;

    /* JADX INFO: renamed from: J */
    public z93 f33688J;

    /* JADX INFO: renamed from: K */
    public xb2 f33689K;

    /* JADX INFO: renamed from: L */
    public wb2 f33690L;

    /* JADX INFO: renamed from: M */
    public vb2 f33691M;

    /* JADX INFO: renamed from: N */
    public dz0 f33692N;

    /* JADX INFO: renamed from: O */
    public rg2 f33693O;

    /* JADX INFO: renamed from: P */
    public gf3 f33694P;

    /* JADX INFO: renamed from: Q */
    public wx3 f33695Q;

    /* JADX INFO: renamed from: y */
    public bv5 f33696y;

    /* JADX INFO: renamed from: z */
    public y73 f33697z;

    public tc2(y73 y73Var, boolean z, ee5 ee5Var, bv5 bv5Var) {
        this.f33696y = bv5Var;
        this.f33697z = y73Var;
        this.f33679A = z;
        this.f33680B = ee5Var;
    }

    /* JADX INFO: renamed from: u1 */
    public static void m10141u1(tc2 tc2Var, nt6 nt6Var, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        wb2 wb2Var = tc2Var.f33690L;
        if (wb2Var == null) {
            wb2Var = new wb2();
            wb2Var.f38464r = null;
            wb2Var.f38465s = Long.MAX_VALUE;
            wb2Var.f38466t = false;
            tc2Var.f33690L = wb2Var;
        }
        wb2Var.f38464r = nt6Var;
        wb2Var.f38465s = j;
        gf3 gf3Var = tc2Var.f33694P;
        bv5 bv5Var = tc2Var.f33696y;
        if (gf3Var == null) {
            tc2Var.f33694P = new gf3(bv5Var);
        } else {
            gf3Var.f11007b = bv5Var;
            gf3Var.f11006a = j2;
        }
        wb2Var.f38466t = false;
        tc2Var.f33692N = wb2Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: A1 */
    public final Object m10142A1(bc2 bc2Var, pn1 pn1Var) throws Throwable {
        sc2 sc2Var;
        if (pn1Var instanceof sc2) {
            sc2Var = (sc2) pn1Var;
            int i = sc2Var.f32105o;
            if ((i & Integer.MIN_VALUE) != 0) {
                sc2Var.f32105o = i - Integer.MIN_VALUE;
            } else {
                sc2Var = new sc2(this, pn1Var);
            }
        } else {
            sc2Var = new sc2(this, pn1Var);
        }
        Object obj = sc2Var.f32103m;
        int i2 = sc2Var.f32105o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            vc2 vc2Var = this.f33682D;
            if (vc2Var != null) {
                ee5 ee5Var = this.f33680B;
                if (ee5Var != null) {
                    wc2 wc2Var = new wc2(vc2Var);
                    sc2Var.f32102l = bc2Var;
                    sc2Var.f32105o = 1;
                    Object objM2885a = ee5Var.m2885a(wc2Var, sc2Var);
                    ap1 ap1Var = ap1.f1423i;
                    if (objM2885a == ap1Var) {
                        return ap1Var;
                    }
                }
            }
            mo3410x1(bc2Var);
            return dc9.f5870a;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        bc2Var = sc2Var.f32102l;
        yy4.m12769w(obj);
        this.f33682D = null;
        mo3410x1(bc2Var);
        return dc9.f5870a;
    }

    @Override // p000.xx3
    /* JADX INFO: renamed from: B */
    public final void mo3986B(C0950zl c0950zl, gt6 gt6Var) {
        long j;
        Object obj;
        char c;
        Object obj2;
        bv5 bv5Var;
        float fIntBitsToFloat;
        boolean z;
        long jFloatToRawIntBits;
        float fIntBitsToFloat2;
        float fIntBitsToFloat3;
        wx3 wx3Var;
        Object obj3;
        wx3 wx3Var2;
        Object obj4;
        Object obj5;
        int i = c0950zl.f43516j;
        ArrayList arrayList = (ArrayList) c0950zl.f43517k;
        if (this.f33679A) {
            wx3 wx3Var3 = this.f33695Q;
            if (wx3Var3 == null) {
                wx3Var3 = new wx3(this);
                this.f33695Q = wx3Var3;
            }
            if (this.f33688J == null) {
                z93 z93Var = new z93(wx3Var3);
                m5993n1(z93Var);
                this.f33688J = z93Var;
            }
            wx3 wx3Var4 = this.f33695Q;
            if (wx3Var4 != null) {
                tc2 tc2Var = wx3Var4.f39379i;
                fy5 fy5Var = wx3Var4.f39384n;
                Object obj6 = fy5Var;
                if (fy5Var == null) {
                    rx3 rx3Var = wx3Var4.f39380j;
                    rx3 rx3Var2 = rx3Var;
                    if (rx3Var == null) {
                        rx3 rx3Var3 = new rx3();
                        rx3Var3.f31274s = qx3.f29511k;
                        rx3Var3.f31275t = false;
                        rx3Var3.f31276u = false;
                        wx3Var4.f39380j = rx3Var3;
                        rx3Var2 = rx3Var3;
                    }
                    wx3Var4.f39384n = rx3Var2;
                    obj6 = rx3Var2;
                }
                boolean z2 = obj6 instanceof rx3;
                gt6 gt6Var2 = gt6.f11790i;
                gt6 gt6Var3 = gt6.f11791j;
                if (z2) {
                    rx3 rx3Var4 = (rx3) obj6;
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (!vv6.m11123i((px3) arrayList.get(i2))) {
                            return;
                        }
                    }
                    px3 px3Var = (px3) xb1.m12058i0(arrayList);
                    int i3 = vx3.f37756a[rx3Var4.f31274s.ordinal()];
                    qx3 qx3Var = qx3.f29510j;
                    qx3 qx3Var2 = qx3.f29509i;
                    qx3 qx3Var3 = i3 == 1 ? !tc2Var.mo3407F1() ? qx3Var2 : qx3Var : rx3Var4.f31274s;
                    rx3Var4.f31274s = qx3Var3;
                    if (gt6Var == gt6Var2) {
                        if (qx3Var3 == qx3Var) {
                            px3Var.f28060i = true;
                            rx3Var4.f31275t = true;
                        }
                        rx3Var4.f31276u = true;
                    }
                    if (gt6Var == gt6Var3) {
                        if (qx3Var3 == qx3Var2) {
                            wx3.m11702c(wx3Var4, px3Var, px3Var.f28052a, 0L, 12);
                            return;
                        }
                        if (rx3Var4.f31275t) {
                            wx3Var4.m11707f(px3Var, px3Var, new ox3(i), 0L);
                            wx3Var4.m11706e(px3Var, new ox3(i), 0L);
                            long j2 = px3Var.f28052a;
                            ux3 ux3Var = wx3Var4.f39381k;
                            if (ux3Var == null) {
                                ux3Var = new ux3();
                                ux3Var.f36251s = Long.MAX_VALUE;
                                wx3Var4.f39381k = ux3Var;
                            }
                            ux3Var.f36251s = j2;
                            wx3Var4.f39384n = ux3Var;
                            return;
                        }
                        return;
                    }
                    return;
                }
                boolean z3 = obj6 instanceof tx3;
                gt6 gt6Var4 = gt6.f11792k;
                if (z3) {
                    tx3 tx3Var = (tx3) obj6;
                    if (gt6Var != gt6Var2) {
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                wx3Var = wx3Var4;
                                obj3 = null;
                                break;
                            }
                            obj3 = arrayList.get(i4);
                            wx3Var = wx3Var4;
                            if (mt6.m7329a(((px3) obj3).f28052a, tx3Var.f34814t)) {
                                break;
                            }
                            i4++;
                            wx3Var4 = wx3Var;
                        }
                        px3 px3Var2 = (px3) obj3;
                        if (px3Var2 == null) {
                            int size3 = arrayList.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size3) {
                                    obj5 = null;
                                    break;
                                }
                                obj5 = arrayList.get(i5);
                                if (((px3) obj5).f28055d) {
                                    break;
                                } else {
                                    i5++;
                                }
                            }
                            px3Var2 = (px3) obj5;
                            if (px3Var2 == null) {
                                wx3Var.m11703a();
                                return;
                            }
                            tx3Var.f34814t = px3Var2.f28052a;
                        }
                        px3 px3Var3 = px3Var2;
                        if (gt6Var != gt6Var3) {
                            wx3Var2 = wx3Var;
                        } else if (px3Var3.f28060i) {
                            wx3Var2 = wx3Var;
                            px3 px3Var4 = tx3Var.f34813s;
                            if (px3Var4 == null) {
                                fr2.m3618q("AwaitTouchSlop.initialDown was not initialized");
                                return;
                            }
                            long j3 = tx3Var.f34814t;
                            gf3 gf3Var = wx3Var2.f39386p;
                            if (gf3Var == null) {
                                fr2.m3618q("AwaitTouchSlop.touchSlopDetector was not initialized");
                                return;
                            }
                            wx3Var2.m11704b(px3Var4, j3, gf3Var);
                        } else if (vv6.m11124j(px3Var3)) {
                            int size4 = arrayList.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size4) {
                                    obj4 = null;
                                    break;
                                }
                                obj4 = arrayList.get(i6);
                                if (((px3) obj4).f28055d) {
                                    break;
                                } else {
                                    i6++;
                                }
                            }
                            px3 px3Var5 = (px3) obj4;
                            if (px3Var5 == null) {
                                wx3Var.m11703a();
                            } else {
                                tx3Var.f34814t = px3Var5.f28052a;
                            }
                            wx3Var2 = wx3Var;
                        } else {
                            float fMo7996f = ((zj9) z14.m12822v(tc2Var, oj1.f25537t)).mo7996f();
                            wx3Var2 = wx3Var;
                            gf3 gf3Var2 = wx3Var2.f39386p;
                            if (gf3Var2 == null) {
                                fr2.m3618q("Touch slop detector not initialized.");
                                return;
                            }
                            long jM4070a = gf3.m4070a(gf3Var2, vv6.m11139y(px3Var3, tc2Var.f33696y, new ox3(i), true), fMo7996f);
                            if ((9223372034707292159L & jM4070a) != 9205357640488583168L) {
                                px3Var3.f28060i = true;
                                px3 px3Var6 = tx3Var.f34813s;
                                px3Var6.getClass();
                                wx3Var2.m11707f(px3Var6, px3Var3, new ox3(i), jM4070a);
                                wx3Var2.m11706e(px3Var3, new ox3(i), jM4070a);
                                long j4 = px3Var3.f28052a;
                                ux3 ux3Var2 = wx3Var2.f39381k;
                                if (ux3Var2 == null) {
                                    ux3Var2 = new ux3();
                                    ux3Var2.f36251s = Long.MAX_VALUE;
                                    wx3Var2.f39381k = ux3Var2;
                                }
                                ux3Var2.f36251s = j4;
                                wx3Var2.f39384n = ux3Var2;
                            } else {
                                tx3Var.f34815u = true;
                            }
                        }
                        if (gt6Var == gt6Var4 && tx3Var.f34815u) {
                            if (!px3Var3.f28060i) {
                                tx3Var.f34815u = false;
                                return;
                            }
                            px3 px3Var7 = tx3Var.f34813s;
                            if (px3Var7 == null) {
                                fr2.m3618q("AwaitTouchSlop.initialDown was not initialized");
                                return;
                            }
                            long j5 = tx3Var.f34814t;
                            gf3 gf3Var3 = wx3Var2.f39386p;
                            if (gf3Var3 != null) {
                                wx3Var2.m11704b(px3Var7, j5, gf3Var3);
                                return;
                            } else {
                                fr2.m3618q("AwaitTouchSlop.touchSlopDetector was not initialized");
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                boolean z4 = obj6 instanceof sx3;
                long j6 = 4294967295L;
                char c2 = ' ';
                bv5 bv5Var2 = bv5.f3295j;
                if (z4) {
                    sx3 sx3Var = (sx3) obj6;
                    if (gt6Var == gt6Var4) {
                        int size5 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size5) {
                                z = true;
                                break;
                            } else {
                                if (((px3) arrayList.get(i7)).f28060i) {
                                    z = false;
                                    break;
                                }
                                i7++;
                            }
                        }
                        int size6 = arrayList.size();
                        for (int i8 = 0; i8 < size6; i8++) {
                            if (((px3) arrayList.get(i8)).f28055d) {
                                if (arrayList.isEmpty()) {
                                    break;
                                }
                                if (z) {
                                    px3 px3Var8 = (px3) xb1.m12058i0(arrayList);
                                    bv5 bv5Var3 = tc2Var.f33696y;
                                    if (bv5Var3 == null) {
                                        jFloatToRawIntBits = px3Var8.f28054c;
                                    } else {
                                        if (i == 1) {
                                            fIntBitsToFloat2 = Float.intBitsToFloat((int) (px3Var8.f28054c >> 32));
                                        } else if (i == 2) {
                                            fIntBitsToFloat2 = Float.intBitsToFloat((int) (px3Var8.f28054c & 4294967295L));
                                        } else {
                                            jFloatToRawIntBits = px3Var8.f28054c;
                                        }
                                        jFloatToRawIntBits = bv5Var3 == bv5Var2 ? ((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32 : ((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L;
                                    }
                                    px3 px3Var9 = sx3Var.f33009s;
                                    px3Var9.getClass();
                                    long jFloatToRawIntBits2 = px3Var9.f28054c;
                                    bv5 bv5Var4 = tc2Var.f33696y;
                                    if (bv5Var4 != null) {
                                        if (i == 1) {
                                            fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32));
                                        } else if (i == 2) {
                                            fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L));
                                        }
                                        jFloatToRawIntBits2 = bv5Var4 == bv5Var2 ? ((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32 : ((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L;
                                    }
                                    long jM7694f = nq5.m7694f(jFloatToRawIntBits, jFloatToRawIntBits2);
                                    px3 px3Var10 = sx3Var.f33009s;
                                    if (px3Var10 != null) {
                                        wx3.m11702c(wx3Var4, px3Var10, sx3Var.f33010t, jM7694f, 8);
                                        return;
                                    } else {
                                        fr2.m3618q("AwaitGesturePickup.initialDown was not initialized.");
                                        return;
                                    }
                                }
                                return;
                            }
                        }
                        wx3Var4.m11703a();
                        return;
                    }
                    return;
                }
                if (!(obj6 instanceof ux3)) {
                    fr2.m3615n();
                    return;
                }
                ux3 ux3Var3 = (ux3) obj6;
                if (gt6Var == gt6Var3) {
                    long j7 = ux3Var3.f36251s;
                    int size7 = arrayList.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size7) {
                            j = j6;
                            obj = null;
                            break;
                        }
                        obj = arrayList.get(i9);
                        j = j6;
                        if (mt6.m7329a(((px3) obj).f28052a, j7)) {
                            break;
                        }
                        i9++;
                        j6 = j;
                    }
                    px3 px3Var11 = (px3) obj;
                    if (px3Var11 != null) {
                        long j8 = px3Var11.f28054c;
                        boolean zM11124j = vv6.m11124j(px3Var11);
                        yb2 yb2Var = yb2.f41622a;
                        if (!zM11124j) {
                            if (px3Var11.f28060i) {
                                tc2Var.m10153v1(yb2Var);
                                return;
                            } else {
                                if (nq5.m7692d(vv6.m11139y(px3Var11, tc2Var.f33696y, new ox3(i), true)) != 0.0f) {
                                    wx3Var4.m11706e(px3Var11, new ox3(i), vv6.m11139y(px3Var11, tc2Var.f33696y, new ox3(i), false));
                                    px3Var11.f28060i = true;
                                    return;
                                }
                                return;
                            }
                        }
                        int size8 = arrayList.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size8) {
                                c = c2;
                                obj2 = null;
                                break;
                            }
                            Object obj7 = arrayList.get(i10);
                            c = c2;
                            if (((px3) obj7).f28055d) {
                                obj2 = obj7;
                                break;
                            } else {
                                i10++;
                                c2 = c;
                            }
                        }
                        px3 px3Var12 = (px3) obj2;
                        if (px3Var12 != null) {
                            ux3Var3.f36251s = px3Var12.f28052a;
                            return;
                        }
                        if (px3Var11.f28060i || !vv6.m11124j(px3Var11)) {
                            tc2Var.m10153v1(yb2Var);
                        } else {
                            rg2 rg2VarM11705d = wx3Var4.m11705d();
                            bv5 bv5Var5 = tc2Var.f33696y;
                            tf1 tf1Var = wx3Var4.f39387q;
                            pe5 pe5Var = (pe5) tf1Var.f33881k;
                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j8 >> c));
                            float fIntBitsToFloat5 = Float.intBitsToFloat((int) (j8 & j));
                            if (vv6.m11123i(px3Var11)) {
                                tf1Var.f33880j = 0;
                                pe5Var.m8396d();
                            }
                            if (vv6.m11124j(px3Var11) || vv6.m11123i(px3Var11)) {
                                bv5Var = bv5Var2;
                            } else {
                                if (pe5Var.f27194b == 3) {
                                    int i11 = tf1Var.f33880j;
                                    tf1Var.f33880j = i11 + 1;
                                    pe5Var.m8407o(i11, px3Var11);
                                } else {
                                    pe5Var.m8393a(px3Var11);
                                }
                                if (tf1Var.f33880j == 3) {
                                    tf1Var.f33880j = 0;
                                }
                                Object[] objArr = pe5Var.f27193a;
                                int i12 = pe5Var.f27194b;
                                float fIntBitsToFloat6 = 0.0f;
                                for (int i13 = 0; i13 < i12; i13++) {
                                    fIntBitsToFloat6 += Float.intBitsToFloat((int) (((px3) objArr[i13]).f28054c >> c));
                                }
                                int i14 = pe5Var.f27194b;
                                fIntBitsToFloat4 = fIntBitsToFloat6 / i14;
                                Object[] objArr2 = pe5Var.f27193a;
                                float fIntBitsToFloat7 = 0.0f;
                                int i15 = 0;
                                while (i15 < i14) {
                                    fIntBitsToFloat7 += Float.intBitsToFloat((int) (((px3) objArr2[i15]).f28054c & j));
                                    i15++;
                                    bv5Var2 = bv5Var2;
                                }
                                bv5Var = bv5Var2;
                                fIntBitsToFloat5 = fIntBitsToFloat7 / pe5Var.f27194b;
                            }
                            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) << c) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & j);
                            if (bv5Var5 != null) {
                                if (i == 1) {
                                    fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits3 >> c));
                                } else if (i == 2) {
                                    fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits3 & j));
                                }
                                jFloatToRawIntBits3 = bv5Var5 == bv5Var ? ((long) Float.floatToRawIntBits(fIntBitsToFloat)) << c : ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j;
                            }
                            rg2VarM11705d.m9272h(px3Var11.f28053b, jFloatToRawIntBits3);
                            float fMo12296e = ((zj9) z14.m12822v(tc2Var, oj1.f25537t)).mo12296e();
                            long jM9275o = wx3Var4.m11705d().m9275o(cp4.m2029l(fMo12296e, fMo12296e));
                            wx3Var4.m11705d().m9281v();
                            tc2Var.m10153v1(new bc2(ed2.m2882a(jM9275o), true));
                        }
                        wx3Var4.m11703a();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: B1 */
    public final u71 m10143B1() {
        f11 f11Var = this.f33681C;
        if (f11Var != null) {
            return f11Var;
        }
        fr2.m3618q("Events channel not initialized.");
        return null;
    }

    /* JADX INFO: renamed from: C1 */
    public final rg2 m10144C1() {
        rg2 rg2Var = this.f33693O;
        if (rg2Var != null) {
            return rg2Var;
        }
        fr2.m3618q("Velocity Tracker not initialized.");
        return null;
    }

    /* JADX INFO: renamed from: D1 */
    public final void m10145D1(long j, nt6 nt6Var) {
        this.f33686H = nq5.m7695g(this.f33686H, j);
        gp4.m4236e(m10144C1(), nt6Var);
        m10143B1().mo3253d(new zb2(j, false));
    }

    /* JADX INFO: renamed from: E1 */
    public final void m10146E1(nt6 nt6Var, nt6 nt6Var2, long j) {
        if (this.f33693O == null) {
            this.f33693O = new rg2((byte) 25);
        }
        gp4.m4236e(m10144C1(), nt6Var);
        long jM7694f = nq5.m7694f(nt6Var2.f24345c, j);
        if (((Boolean) this.f33697z.mo37c(new vt6(nt6Var.f24351i))).booleanValue()) {
            if (!this.f33683E) {
                if (this.f33681C == null) {
                    this.f33681C = fy5.m3814c(Integer.MAX_VALUE, 6, null);
                }
                m10147G1();
            }
            m10143B1().mo3253d(new ac2(jM7694f));
        }
    }

    /* JADX WARN: Code duplicated, block: B:99:0x01ba  */
    @Override // p000.qt6
    /* JADX INFO: renamed from: F */
    public void mo3598F(ft6 ft6Var, gt6 gt6Var, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        String str;
        boolean z;
        Object obj4;
        Object obj5;
        boolean z2 = true;
        this.f33684F = true;
        if (this.f33679A) {
            if (this.f33687I == null) {
                z93 z93Var = new z93(this);
                m5993n1(z93Var);
                this.f33687I = z93Var;
            }
            dz0 dz0Var = this.f33692N;
            Object obj6 = dz0Var;
            if (dz0Var == null) {
                ub2 ub2Var = this.f33685G;
                ub2 ub2Var2 = ub2Var;
                if (ub2Var == null) {
                    ub2 ub2Var3 = new ub2();
                    ub2Var3.f35378r = tb2.f33640k;
                    ub2Var3.f35379s = false;
                    ub2Var3.f35380t = false;
                    this.f33685G = ub2Var3;
                    ub2Var2 = ub2Var3;
                }
                this.f33692N = ub2Var2;
                obj6 = ub2Var2;
            }
            boolean z3 = obj6 instanceof ub2;
            gt6 gt6Var2 = gt6.f11790i;
            gt6 gt6Var3 = gt6.f11791j;
            if (z3) {
                ub2 ub2Var4 = (ub2) obj6;
                if (ft6Var.f9983a.isEmpty() || !pq8.m8469e(ft6Var, false)) {
                    return;
                }
                nt6 nt6Var = (nt6) xb1.m12058i0(ft6Var.f9983a);
                int i = pc2.f27100a[ub2Var4.f35378r.ordinal()];
                tb2 tb2Var = tb2.f33639j;
                tb2 tb2Var2 = tb2.f33638i;
                tb2 tb2Var3 = i == 1 ? !mo3407F1() ? tb2Var2 : tb2Var : ub2Var4.f35378r;
                ub2Var4.f35378r = tb2Var3;
                if (gt6Var == gt6Var2) {
                    if (tb2Var3 == tb2Var) {
                        nt6Var.m7707a();
                        ub2Var4.f35379s = true;
                    }
                    ub2Var4.f35380t = true;
                }
                if (gt6Var == gt6Var3) {
                    if (tb2Var3 == tb2Var2) {
                        m10141u1(this, nt6Var, nt6Var.f24343a, 0L, 12);
                        return;
                    }
                    if (ub2Var4.f35379s) {
                        m10146E1(nt6Var, nt6Var, 0L);
                        m10145D1(0L, nt6Var);
                        long j2 = nt6Var.f24343a;
                        xb2 xb2Var = this.f33689K;
                        if (xb2Var == null) {
                            xb2Var = new xb2();
                            xb2Var.f40045r = Long.MAX_VALUE;
                            this.f33689K = xb2Var;
                        }
                        xb2Var.f40045r = j2;
                        this.f33692N = xb2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            boolean z4 = obj6 instanceof wb2;
            gt6 gt6Var4 = gt6.f11792k;
            if (!z4) {
                if (obj6 instanceof vb2) {
                    vb2 vb2Var = (vb2) obj6;
                    if (gt6Var == gt6Var4) {
                        List list = ft6Var.f9983a;
                        int size = list.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            if (((nt6) list.get(i2)).m7709c()) {
                                z2 = false;
                                break;
                            }
                        }
                        int size2 = list.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            if (((nt6) list.get(i3)).f24346d) {
                                if (list.isEmpty()) {
                                    break;
                                }
                                if (z2) {
                                    long j3 = ((nt6) xb1.m12058i0(list)).f24345c;
                                    nt6 nt6Var2 = vb2Var.f36826r;
                                    nt6Var2.getClass();
                                    long jM7694f = nq5.m7694f(j3, nt6Var2.f24345c);
                                    nt6 nt6Var3 = vb2Var.f36826r;
                                    if (nt6Var3 != null) {
                                        m10141u1(this, nt6Var3, vb2Var.f36827s, jM7694f, 8);
                                        return;
                                    } else {
                                        fr2.m3618q("AwaitGesturePickup.initialDown was not initialized.");
                                        return;
                                    }
                                }
                                return;
                            }
                        }
                        m10151s1();
                        return;
                    }
                    return;
                }
                if (!(obj6 instanceof xb2)) {
                    fr2.m3615n();
                    return;
                }
                xb2 xb2Var2 = (xb2) obj6;
                if (gt6Var == gt6Var3) {
                    long j4 = xb2Var2.f40045r;
                    List list2 = ft6Var.f9983a;
                    int size3 = list2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size3) {
                            obj = null;
                            break;
                        }
                        obj = list2.get(i4);
                        if (mt6.m7329a(((nt6) obj).f24343a, j4)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    nt6 nt6Var4 = (nt6) obj;
                    if (nt6Var4 != null) {
                        boolean zM2039v = cp4.m2039v(nt6Var4);
                        Object obj7 = yb2.f41622a;
                        if (!zM2039v) {
                            if (nt6Var4.m7709c()) {
                                m10143B1().mo3253d(obj7);
                                return;
                            } else {
                                if (nq5.m7692d(cp4.m2003J(nt6Var4, true)) != 0.0f) {
                                    m10145D1(cp4.m2003J(nt6Var4, false), nt6Var4);
                                    nt6Var4.m7707a();
                                    return;
                                }
                                return;
                            }
                        }
                        List list3 = ft6Var.f9983a;
                        int size4 = list3.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size4) {
                                obj2 = null;
                                break;
                            }
                            Object obj8 = list3.get(i5);
                            if (((nt6) obj8).f24346d) {
                                obj2 = obj8;
                                break;
                            }
                            i5++;
                        }
                        nt6 nt6Var5 = (nt6) obj2;
                        if (nt6Var5 != null) {
                            xb2Var2.f40045r = nt6Var5.f24343a;
                            return;
                        }
                        if (nt6Var4.m7709c() || !cp4.m2039v(nt6Var4)) {
                            m10143B1().mo3253d(obj7);
                        } else {
                            float fMo12296e = ((zj9) z14.m12822v(this, oj1.f25537t)).mo12296e();
                            gp4.m4236e(m10144C1(), nt6Var4);
                            long jM9275o = m10144C1().m9275o(cp4.m2029l(fMo12296e, fMo12296e));
                            m10144C1().m9281v();
                            m10143B1().mo3253d(new bc2(ed2.m2882a(jM9275o), false));
                            this.f33684F = false;
                        }
                        m10151s1();
                        return;
                    }
                    return;
                }
                return;
            }
            wb2 wb2Var = (wb2) obj6;
            if (gt6Var != gt6Var2) {
                List list4 = ft6Var.f9983a;
                int size5 = list4.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj3 = null;
                        break;
                    }
                    Object obj9 = list4.get(i6);
                    if (mt6.m7329a(((nt6) obj9).f24343a, wb2Var.f38465s)) {
                        obj3 = obj9;
                        break;
                    }
                    i6++;
                }
                nt6 nt6Var6 = (nt6) obj3;
                if (nt6Var6 == null) {
                    int size6 = list4.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size6) {
                            obj5 = null;
                            break;
                        }
                        obj5 = list4.get(i7);
                        if (((nt6) obj5).f24346d) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                    nt6Var6 = (nt6) obj5;
                    if (nt6Var6 == null) {
                        m10151s1();
                        return;
                    }
                    wb2Var.f38465s = nt6Var6.f24343a;
                }
                if (gt6Var != gt6Var3) {
                    str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                } else if (nt6Var6.m7709c()) {
                    str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                    nt6 nt6Var7 = wb2Var.f38464r;
                    if (nt6Var7 == null) {
                        fr2.m3618q("AwaitTouchSlop.initialDown was not initialized");
                        return;
                    }
                    long j5 = wb2Var.f38465s;
                    gf3 gf3Var = this.f33694P;
                    if (gf3Var == null) {
                        fr2.m3618q(str);
                        return;
                    }
                    m10152t1(nt6Var7, j5, gf3Var);
                } else if (cp4.m2039v(nt6Var6)) {
                    int size7 = list4.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= size7) {
                            obj4 = null;
                            break;
                        }
                        Object obj10 = list4.get(i8);
                        if (((nt6) obj10).f24346d) {
                            obj4 = obj10;
                            break;
                        }
                        i8++;
                    }
                    nt6 nt6Var8 = (nt6) obj4;
                    if (nt6Var8 == null) {
                        m10151s1();
                    } else {
                        wb2Var.f38465s = nt6Var8.f24343a;
                    }
                    str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                } else {
                    float fM4785s0 = hz0.m4785s0((zj9) z14.m12822v(this, oj1.f25537t), nt6Var6.f24351i);
                    gf3 gf3Var2 = this.f33694P;
                    if (gf3Var2 == null) {
                        fr2.m3618q("Touch slop detector not initialized.");
                        return;
                    }
                    long jM4070a = gf3.m4070a(gf3Var2, cp4.m2003J(nt6Var6, true), fM4785s0);
                    if ((jM4070a & 9223372034707292159L) != 9205357640488583168L) {
                        str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                        long jM7695g = nq5.m7695g(this.f33686H, cp4.m2003J(nt6Var6, false));
                        this.f33686H = jM7695g;
                        float fAtan2 = ((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (this.f33686H & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (jM7695g >> 32))))) * 57.29578f;
                        bv5 bv5Var = this.f33696y;
                        if (bv5Var != null) {
                            dd2 dd2Var = ed2.f7532a;
                            if (bv5Var != bv5.f3295j ? fAtan2 <= 30.0f || fAtan2 > 90.0f : fAtan2 > 30.0f) {
                                z = false;
                            } else {
                                z = true;
                            }
                        } else {
                            z = true;
                        }
                        xj7 xj7Var = new xj7();
                        ks1 ks1Var = new ks1(fAtan2, xj7Var, (byte) 1);
                        dd2 dd2Var2 = ed2.f7532a;
                        vz4.m11177P(this, z93.f43037x, new C0534od(new s11(ks1Var, (byte) 16), (byte) 8));
                        if (z || !xj7Var.f40405i) {
                            nt6Var6.m7707a();
                            nt6 nt6Var9 = wb2Var.f38464r;
                            nt6Var9.getClass();
                            m10146E1(nt6Var9, nt6Var6, jM4070a);
                            m10145D1(jM4070a, nt6Var6);
                            long j6 = nt6Var6.f24343a;
                            xb2 xb2Var3 = this.f33689K;
                            if (xb2Var3 == null) {
                                xb2Var3 = new xb2();
                                xb2Var3.f40045r = Long.MAX_VALUE;
                                this.f33689K = xb2Var3;
                            }
                            xb2Var3.f40045r = j6;
                            this.f33692N = xb2Var3;
                        } else {
                            wb2Var.f38466t = true;
                        }
                    } else {
                        str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                        wb2Var.f38466t = true;
                        this.f33686H = nq5.m7695g(this.f33686H, cp4.m2003J(nt6Var6, true));
                    }
                }
                if (gt6Var == gt6Var4 && wb2Var.f38466t) {
                    if (!nt6Var6.m7709c()) {
                        wb2Var.f38466t = false;
                        return;
                    }
                    nt6 nt6Var10 = wb2Var.f38464r;
                    if (nt6Var10 == null) {
                        fr2.m3618q("AwaitTouchSlop.initialDown was not initialized");
                        return;
                    }
                    long j7 = wb2Var.f38465s;
                    gf3 gf3Var3 = this.f33694P;
                    if (gf3Var3 != null) {
                        m10152t1(nt6Var10, j7, gf3Var3);
                    } else {
                        fr2.m3618q(str);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: F1 */
    public boolean mo3407F1() {
        zy7 zy7Var = ((ty7) this).f34867Z;
        if (zy7Var.f44106a.mo2590a()) {
            return true;
        }
        C0098cl c0098cl = zy7Var.f44107b;
        return c0098cl != null ? c0098cl.m1804e() : false;
    }

    /* JADX INFO: renamed from: G1 */
    public final void m10147G1() {
        this.f33683E = true;
        if (this.f33681C == null) {
            this.f33681C = fy5.m3814c(Integer.MAX_VALUE, 6, null);
        }
        e65.m2776G(m7465b1(), null, null, new zs0(this, null, (byte) 2), 3);
    }

    /* JADX INFO: renamed from: H1 */
    public final void m10148H1(y73 y73Var, boolean z, ee5 ee5Var, bv5 bv5Var, boolean z2) {
        this.f33697z = y73Var;
        boolean z3 = true;
        if (this.f33679A != z) {
            this.f33679A = z;
            if (!z) {
                z93 z93Var = this.f33688J;
                if (z93Var != null) {
                    m5994o1(z93Var);
                }
                z93 z93Var2 = this.f33687I;
                if (z93Var2 != null) {
                    m5994o1(z93Var2);
                }
                this.f33688J = null;
                this.f33687I = null;
                m10150q1();
                this.f33695Q = null;
            }
            z2 = true;
        }
        if (!z14.m12812k(this.f33680B, ee5Var)) {
            m10150q1();
            this.f33680B = ee5Var;
        }
        if (this.f33696y != bv5Var) {
            this.f33696y = bv5Var;
        } else {
            z3 = z2;
        }
        if (z3) {
            boolean z4 = this.f33684F;
            yb2 yb2Var = yb2.f41622a;
            if (z4) {
                m10151s1();
                if (this.f33683E) {
                    m10143B1().mo3253d(yb2Var);
                }
                this.f33693O = null;
            }
            wx3 wx3Var = this.f33695Q;
            if (wx3Var != null) {
                wx3Var.m11703a();
                tc2 tc2Var = wx3Var.f39379i;
                if (tc2Var.f33683E) {
                    tc2Var.m10153v1(yb2Var);
                }
                wx3Var.f39385o = null;
                tf1 tf1Var = wx3Var.f39388r;
                tf1Var.f33880j = 0;
                ((ge5) tf1Var.f33881k).f10967b = 0;
            }
        }
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: R */
    public final void mo3599R() {
        if (this.f33684F) {
            m10151s1();
            if (this.f33683E) {
                m10143B1().mo3253d(yb2.f41622a);
            }
            this.f33693O = null;
        }
        this.f33684F = false;
    }

    @Override // p000.y93
    /* JADX INFO: renamed from: a0 */
    public final String mo10149a0() {
        if (!this.f33679A) {
            return "idle";
        }
        dz0 dz0Var = this.f33692N;
        if (dz0Var instanceof ub2) {
            return ((ub2) dz0Var).f35380t ? "waiting" : "idle";
        }
        if ((dz0Var instanceof wb2) || (dz0Var instanceof vb2)) {
            return "waiting";
        }
        return dz0Var instanceof xb2 ? "recognized" : "idle";
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        this.f33683E = false;
        m10150q1();
        z93 z93Var = this.f33688J;
        if (z93Var != null) {
            m5994o1(z93Var);
        }
        z93 z93Var2 = this.f33687I;
        if (z93Var2 != null) {
            m5994o1(z93Var2);
        }
        this.f33688J = null;
        this.f33687I = null;
    }

    @Override // p000.cd2
    /* JADX INFO: renamed from: j0 */
    public final bv5 mo1674j0() {
        return this.f33696y;
    }

    /* JADX INFO: renamed from: q1 */
    public final void m10150q1() {
        vc2 vc2Var = this.f33682D;
        if (vc2Var != null) {
            ee5 ee5Var = this.f33680B;
            if (ee5Var != null) {
                ee5Var.m2886b(new uc2(vc2Var));
            }
            this.f33682D = null;
        }
    }

    /* JADX INFO: renamed from: r1 */
    public abstract Object mo3408r1(C0314ie c0314ie, zs0 zs0Var);

    /* JADX INFO: renamed from: s1 */
    public final void m10151s1() {
        this.f33686H = 0L;
        ub2 ub2Var = this.f33685G;
        tb2 tb2Var = tb2.f33640k;
        if (ub2Var == null) {
            ub2Var = new ub2();
            ub2Var.f35378r = tb2Var;
            ub2Var.f35379s = false;
            ub2Var.f35380t = false;
            this.f33685G = ub2Var;
        }
        ub2Var.f35378r = tb2Var;
        ub2Var.f35379s = false;
        ub2Var.f35380t = false;
        this.f33692N = ub2Var;
    }

    /* JADX INFO: renamed from: t1 */
    public final void m10152t1(nt6 nt6Var, long j, gf3 gf3Var) {
        vb2 vb2Var = this.f33691M;
        if (vb2Var == null) {
            vb2Var = new vb2();
            vb2Var.f36826r = null;
            vb2Var.f36827s = Long.MAX_VALUE;
            this.f33691M = vb2Var;
        }
        vb2Var.f36826r = nt6Var;
        vb2Var.f36827s = j;
        gf3Var.f11006a = 0L;
        this.f33692N = vb2Var;
    }

    /* JADX INFO: renamed from: v1 */
    public final void m10153v1(cc2 cc2Var) {
        if ((cc2Var instanceof ac2) && !this.f33683E) {
            this.f33683E = true;
            m10147G1();
        }
        m10143B1().mo3253d(cc2Var);
    }

    @Override // p000.xx3
    /* JADX INFO: renamed from: w0 */
    public final void mo3988w0() {
        wx3 wx3Var = this.f33695Q;
        if (wx3Var != null) {
            wx3Var.m11703a();
            tc2 tc2Var = wx3Var.f39379i;
            if (tc2Var.f33683E) {
                tc2Var.m10153v1(yb2.f41622a);
            }
            wx3Var.f39385o = null;
            tf1 tf1Var = wx3Var.f39388r;
            tf1Var.f33880j = 0;
            ((ge5) tf1Var.f33881k).f10967b = 0;
        }
    }

    /* JADX INFO: renamed from: x1 */
    public void mo3410x1(bc2 bc2Var) {
        if (this.f23514v) {
            e65.m2776G(m7465b1(), null, null, new C0092cf(this, bc2Var, null, (byte) 1), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: y1 */
    public final Object m10154y1(pn1 pn1Var) throws Throwable {
        qc2 qc2Var;
        if (pn1Var instanceof qc2) {
            qc2Var = (qc2) pn1Var;
            int i = qc2Var.f28597n;
            if ((i & Integer.MIN_VALUE) != 0) {
                qc2Var.f28597n = i - Integer.MIN_VALUE;
            } else {
                qc2Var = new qc2(this, pn1Var);
            }
        } else {
            qc2Var = new qc2(this, pn1Var);
        }
        Object obj = qc2Var.f28595l;
        int i2 = qc2Var.f28597n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            vc2 vc2Var = this.f33682D;
            if (vc2Var != null) {
                ee5 ee5Var = this.f33680B;
                if (ee5Var != null) {
                    uc2 uc2Var = new uc2(vc2Var);
                    qc2Var.f28597n = 1;
                    Object objM2885a = ee5Var.m2885a(uc2Var, qc2Var);
                    ap1 ap1Var = ap1.f1423i;
                    if (objM2885a == ap1Var) {
                        return ap1Var;
                    }
                }
            }
            mo3410x1(new bc2(0L, false));
            return dc9.f5870a;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        this.f33682D = null;
        mo3410x1(new bc2(0L, false));
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: z1 */
    public final Object m10155z1(ac2 ac2Var, pn1 pn1Var) {
        rc2 rc2Var;
        ee5 ee5Var;
        vc2 vc2Var;
        ac2 ac2Var2;
        vc2 vc2Var2;
        if (pn1Var instanceof rc2) {
            rc2Var = (rc2) pn1Var;
            int i = rc2Var.f30289p;
            if ((i & Integer.MIN_VALUE) != 0) {
                rc2Var.f30289p = i - Integer.MIN_VALUE;
            } else {
                rc2Var = new rc2(this, pn1Var);
            }
        } else {
            rc2Var = new rc2(this, pn1Var);
        }
        Object obj = rc2Var.f30287n;
        int i2 = rc2Var.f30289p;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            vc2 vc2Var3 = this.f33682D;
            if (vc2Var3 != null && (ee5Var = this.f33680B) != null) {
                uc2 uc2Var = new uc2(vc2Var3);
                rc2Var.f30285l = ac2Var;
                rc2Var.f30289p = 1;
                if (ee5Var.m2885a(uc2Var, rc2Var) != ap1Var) {
                }
                return ap1Var;
            }
            this.f33682D = vc2Var;
            mo3409w1(ac2Var.f495a);
            return dc9.f5870a;
        }
        if (i2 == 1) {
            ac2Var = rc2Var.f30285l;
            yy4.m12769w(obj);
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vc2Var2 = rc2Var.f30286m;
            ac2Var2 = rc2Var.f30285l;
            yy4.m12769w(obj);
        }
        vc2Var = vc2Var2;
        ac2Var = ac2Var2;
        this.f33682D = vc2Var;
        mo3409w1(ac2Var.f495a);
        return dc9.f5870a;
        vc2Var = new vc2();
        ee5 ee5Var2 = this.f33680B;
        if (ee5Var2 != null) {
            rc2Var.f30285l = ac2Var;
            rc2Var.f30286m = vc2Var;
            rc2Var.f30289p = 2;
            if (ee5Var2.m2885a(vc2Var, rc2Var) != ap1Var) {
                ac2Var2 = ac2Var;
                vc2Var2 = vc2Var;
                vc2Var = vc2Var2;
                ac2Var = ac2Var2;
            }
            return ap1Var;
        }
        this.f33682D = vc2Var;
        mo3409w1(ac2Var.f495a);
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: w1 */
    public void mo3409w1(long j) {
    }
}
