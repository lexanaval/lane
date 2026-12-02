package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wx3 implements cd2 {

    /* JADX INFO: renamed from: i */
    public final tc2 f39379i;

    /* JADX INFO: renamed from: j */
    public rx3 f39380j;

    /* JADX INFO: renamed from: k */
    public ux3 f39381k;

    /* JADX INFO: renamed from: l */
    public tx3 f39382l;

    /* JADX INFO: renamed from: m */
    public sx3 f39383m;

    /* JADX INFO: renamed from: n */
    public fy5 f39384n;

    /* JADX INFO: renamed from: o */
    public rg2 f39385o;

    /* JADX INFO: renamed from: p */
    public gf3 f39386p;

    /* JADX INFO: renamed from: q */
    public final tf1 f39387q;

    /* JADX INFO: renamed from: r */
    public final tf1 f39388r;

    public wx3(tc2 tc2Var) {
        this.f39379i = tc2Var;
        tf1 tf1Var = new tf1((byte) 2);
        tf1Var.f33881k = new pe5();
        this.f39387q = tf1Var;
        tf1 tf1Var2 = new tf1((byte) 5);
        tf1Var2.f33881k = new ge5();
        this.f39388r = tf1Var2;
    }

    /* JADX INFO: renamed from: c */
    public static void m11702c(wx3 wx3Var, px3 px3Var, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        tc2 tc2Var = wx3Var.f39379i;
        tx3 tx3Var = wx3Var.f39382l;
        if (tx3Var == null) {
            tx3Var = new tx3();
            tx3Var.f34813s = null;
            tx3Var.f34814t = Long.MAX_VALUE;
            tx3Var.f34815u = false;
            wx3Var.f39382l = tx3Var;
        }
        tx3Var.f34813s = px3Var;
        tx3Var.f34814t = j;
        gf3 gf3Var = wx3Var.f39386p;
        bv5 bv5Var = tc2Var.f33696y;
        if (gf3Var == null) {
            wx3Var.f39386p = new gf3(bv5Var);
        } else {
            gf3Var.f11007b = bv5Var;
            gf3Var.f11006a = j2;
        }
        tx3Var.f34815u = false;
        wx3Var.f39384n = tx3Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m11703a() {
        rx3 rx3Var = this.f39380j;
        qx3 qx3Var = qx3.f29511k;
        if (rx3Var == null) {
            rx3Var = new rx3();
            rx3Var.f31274s = qx3Var;
            rx3Var.f31275t = false;
            rx3Var.f31276u = false;
            this.f39380j = rx3Var;
        }
        rx3Var.f31274s = qx3Var;
        rx3Var.f31275t = false;
        rx3Var.f31276u = false;
        this.f39384n = rx3Var;
    }

    @Override // p000.y93
    /* JADX INFO: renamed from: a0 */
    public final String mo10149a0() {
        fy5 fy5Var = this.f39384n;
        if (fy5Var instanceof rx3) {
            return ((rx3) fy5Var).f31276u ? "waiting" : "idle";
        }
        if ((fy5Var instanceof tx3) || (fy5Var instanceof sx3)) {
            return "waiting";
        }
        return fy5Var instanceof ux3 ? "recognized" : "idle";
    }

    /* JADX INFO: renamed from: b */
    public final void m11704b(px3 px3Var, long j, gf3 gf3Var) {
        sx3 sx3Var = this.f39383m;
        if (sx3Var == null) {
            sx3Var = new sx3();
            sx3Var.f33009s = null;
            sx3Var.f33010t = Long.MAX_VALUE;
            this.f39383m = sx3Var;
        }
        sx3Var.f33009s = px3Var;
        sx3Var.f33010t = j;
        gf3Var.f11006a = 0L;
        this.f39384n = sx3Var;
    }

    /* JADX INFO: renamed from: d */
    public final rg2 m11705d() {
        rg2 rg2Var = this.f39385o;
        if (rg2Var != null) {
            return rg2Var;
        }
        fr2.m3618q("Velocity Tracker not initialized.");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m11706e(px3 px3Var, ox3 ox3Var, long j) {
        long j2;
        float fIntBitsToFloat;
        long j3 = px3Var.f28054c;
        tc2 tc2Var = this.f39379i;
        bv5 bv5Var = tc2Var.f33696y;
        bv5Var.getClass();
        dd2 dd2Var = ed2.f7532a;
        long j4 = 4294967295L;
        if (Math.abs(Float.intBitsToFloat((int) (bv5Var == bv5.f3294i ? j & 4294967295L : j >> 32))) > 2.0f) {
            rg2 rg2VarM11705d = m11705d();
            bv5 bv5Var2 = tc2Var.f33696y;
            tf1 tf1Var = this.f39387q;
            pe5 pe5Var = (pe5) tf1Var.f33881k;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 >> 32));
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j3 & 4294967295L));
            if (vv6.m11123i(px3Var)) {
                tf1Var.f33880j = 0;
                pe5Var.m8396d();
            }
            float fIntBitsToFloat4 = 0.0f;
            if (vv6.m11124j(px3Var) || vv6.m11123i(px3Var)) {
                j2 = 4294967295L;
            } else {
                if (pe5Var.f27194b == 3) {
                    int i = tf1Var.f33880j;
                    tf1Var.f33880j = i + 1;
                    pe5Var.m8407o(i, px3Var);
                } else {
                    pe5Var.m8393a(px3Var);
                }
                if (tf1Var.f33880j == 3) {
                    tf1Var.f33880j = 0;
                }
                Object[] objArr = pe5Var.f27193a;
                int i2 = pe5Var.f27194b;
                int i3 = 0;
                float fIntBitsToFloat5 = 0.0f;
                while (i3 < i2) {
                    fIntBitsToFloat5 += Float.intBitsToFloat((int) (((px3) objArr[i3]).f28054c >> 32));
                    i3++;
                    j4 = j4;
                }
                j2 = j4;
                int i4 = pe5Var.f27194b;
                fIntBitsToFloat2 = fIntBitsToFloat5 / i4;
                Object[] objArr2 = pe5Var.f27193a;
                float fIntBitsToFloat6 = 0.0f;
                for (int i5 = 0; i5 < i4; i5++) {
                    fIntBitsToFloat6 += Float.intBitsToFloat((int) (((px3) objArr2[i5]).f28054c & j2));
                }
                fIntBitsToFloat3 = fIntBitsToFloat6 / pe5Var.f27194b;
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & j2);
            if (bv5Var2 != null) {
                int i6 = ox3Var.f26449a;
                if (i6 == 1) {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                } else if (i6 == 2) {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & j2));
                }
                jFloatToRawIntBits = bv5Var2 == bv5.f3295j ? ((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32 : ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2;
            }
            rg2VarM11705d.m9272h(px3Var.f28053b, jFloatToRawIntBits);
            tf1 tf1Var2 = this.f39388r;
            ge5 ge5Var = (ge5) tf1Var2.f33881k;
            if (ge5Var.f10967b == 3) {
                int i7 = tf1Var2.f33880j;
                tf1Var2.f33880j = i7 + 1;
                ge5Var.m4054f(i7, j);
            } else {
                ge5Var.m4049a(j);
            }
            if (tf1Var2.f33880j == 3) {
                tf1Var2.f33880j = 0;
            }
            long[] jArr = ge5Var.f10966a;
            int i8 = ge5Var.f10967b;
            float fIntBitsToFloat7 = 0.0f;
            for (int i9 = 0; i9 < i8; i9++) {
                fIntBitsToFloat7 += Float.intBitsToFloat((int) (jArr[i9] >> 32));
            }
            int i10 = ge5Var.f10967b;
            float f = fIntBitsToFloat7 / i10;
            long[] jArr2 = ge5Var.f10966a;
            for (int i11 = 0; i11 < i10; i11++) {
                fIntBitsToFloat4 = Float.intBitsToFloat((int) (jArr2[i11] & j2)) + fIntBitsToFloat4;
            }
            tc2Var.m10153v1(new zb2((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4 / ge5Var.f10967b)) & j2), true));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11707f(px3 px3Var, px3 px3Var2, ox3 ox3Var, long j) {
        char c;
        long j2;
        float fIntBitsToFloat;
        if (this.f39385o == null) {
            this.f39385o = new rg2((byte) 25);
        }
        rg2 rg2VarM11705d = m11705d();
        tc2 tc2Var = this.f39379i;
        bv5 bv5Var = tc2Var.f33696y;
        tf1 tf1Var = this.f39387q;
        pe5 pe5Var = (pe5) tf1Var.f33881k;
        char c2 = ' ';
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (px3Var.f28054c >> 32));
        long j3 = 4294967295L;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (px3Var.f28054c & 4294967295L));
        if (vv6.m11123i(px3Var)) {
            tf1Var.f33880j = 0;
            pe5Var.m8396d();
        }
        if (vv6.m11124j(px3Var) || vv6.m11123i(px3Var)) {
            c = ' ';
            j2 = 4294967295L;
        } else {
            if (pe5Var.f27194b == 3) {
                int i = tf1Var.f33880j;
                tf1Var.f33880j = i + 1;
                pe5Var.m8407o(i, px3Var);
            } else {
                pe5Var.m8393a(px3Var);
            }
            if (tf1Var.f33880j == 3) {
                tf1Var.f33880j = 0;
            }
            Object[] objArr = pe5Var.f27193a;
            int i2 = pe5Var.f27194b;
            int i3 = 0;
            float fIntBitsToFloat4 = 0.0f;
            while (i3 < i2) {
                char c3 = c2;
                fIntBitsToFloat4 += Float.intBitsToFloat((int) (((px3) objArr[i3]).f28054c >> c3));
                i3++;
                c2 = c3;
            }
            c = c2;
            int i4 = pe5Var.f27194b;
            fIntBitsToFloat2 = fIntBitsToFloat4 / i4;
            Object[] objArr2 = pe5Var.f27193a;
            int i5 = 0;
            float fIntBitsToFloat5 = 0.0f;
            while (i5 < i4) {
                long j4 = j3;
                fIntBitsToFloat5 = Float.intBitsToFloat((int) (((px3) objArr2[i5]).f28054c & j4)) + fIntBitsToFloat5;
                i5++;
                j3 = j4;
            }
            j2 = j3;
            fIntBitsToFloat3 = fIntBitsToFloat5 / pe5Var.f27194b;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << c) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & j2);
        if (bv5Var != null) {
            int i6 = ox3Var.f26449a;
            if (i6 == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> c));
            } else if (i6 == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & j2));
            }
            jFloatToRawIntBits = bv5Var == bv5.f3295j ? ((long) Float.floatToRawIntBits(fIntBitsToFloat)) << c : ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2;
        }
        rg2VarM11705d.m9272h(px3Var.f28053b, jFloatToRawIntBits);
        long jM7694f = nq5.m7694f(vv6.m11110A(px3Var2, tc2Var.f33696y, ox3Var), j);
        if (((Boolean) tc2Var.f33697z.mo37c(new vt6(1))).booleanValue()) {
            tc2Var.m10153v1(new ac2(jM7694f));
        }
        tf1 tf1Var2 = this.f39388r;
        tf1Var2.f33880j = 0;
        ((ge5) tf1Var2.f33881k).f10967b = 0;
    }

    @Override // p000.cd2
    /* JADX INFO: renamed from: j0 */
    public final bv5 mo1674j0() {
        return this.f39379i.f33696y;
    }
}
