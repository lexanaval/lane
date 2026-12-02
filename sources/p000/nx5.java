package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nx5 extends nb5 implements ke4, kd2 {

    /* JADX INFO: renamed from: A */
    public float f24528A;

    /* JADX INFO: renamed from: B */
    public fc1 f24529B;

    /* JADX INFO: renamed from: w */
    public lx5 f24530w;

    /* JADX INFO: renamed from: x */
    public boolean f24531x;

    /* JADX INFO: renamed from: y */
    public mx0 f24532y;

    /* JADX INFO: renamed from: z */
    public um1 f24533z;

    /* JADX INFO: renamed from: o1 */
    public static boolean m7772o1(long j) {
        return !ib8.m4952a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    /* JADX INFO: renamed from: p1 */
    public static boolean m7773p1(long j) {
        return !ib8.m4952a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        a71 a71Var = ve4Var.f36969i;
        long jMo713i = this.f24530w.mo713i();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(m7773p1(jMo713i) ? Float.intBitsToFloat((int) (jMo713i >> 32)) : Float.intBitsToFloat((int) (a71Var.mo7155h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(m7772o1(jMo713i) ? Float.intBitsToFloat((int) (jMo713i & 4294967295L)) : Float.intBitsToFloat((int) (a71Var.mo7155h() & 4294967295L)))) & 4294967295L);
        long jM12770x = (Float.intBitsToFloat((int) (a71Var.mo7155h() >> 32)) == 0.0f || Float.intBitsToFloat((int) (a71Var.mo7155h() & 4294967295L)) == 0.0f) ? 0L : yy4.m12770x(jFloatToRawIntBits, this.f24533z.mo5888d(jFloatToRawIntBits, a71Var.mo7155h()));
        long jMo5889a = this.f24532y.mo5889a((((long) Math.round(Float.intBitsToFloat((int) (jM12770x >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jM12770x & 4294967295L)))) & 4294967295L), (((long) Math.round(Float.intBitsToFloat((int) (a71Var.mo7155h() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (a71Var.mo7155h() & 4294967295L)))) & 4294967295L), ve4Var.getLayoutDirection());
        float f = (int) (jMo5889a >> 32);
        float f2 = (int) (jMo5889a & 4294967295L);
        ((ct7) a71Var.f301j.f25076j).m2131x(f, f2);
        try {
            this.f24530w.m7001g(ve4Var, jM12770x, this.f24528A, this.f24529B);
            ((ct7) a71Var.f301j.f25076j).m2131x(-f, -f2);
            ve4Var.m11009a();
        } catch (Throwable th) {
            ((ct7) a71Var.f301j.f25076j).m2131x(-f, -f2);
            throw th;
        }
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: I0 */
    public final int mo4326I0(xu4 xu4Var, o15 o15Var, int i) {
        if (!m7774n1()) {
            return o15Var.mo28l(i);
        }
        long jM7775q1 = m7775q1(ol1.m8072b(0, 0, 0, i, 7));
        return Math.max(nl1.m7605j(jM7775q1), o15Var.mo28l(i));
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        l36 l36VarMo30s = o15Var.mo30s(m7775q1(j));
        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 14));
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: j */
    public final int mo4327j(xu4 xu4Var, o15 o15Var, int i) {
        if (!m7774n1()) {
            return o15Var.mo29q(i);
        }
        long jM7775q1 = m7775q1(ol1.m8072b(0, 0, 0, i, 7));
        return Math.max(nl1.m7605j(jM7775q1), o15Var.mo29q(i));
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: m0 */
    public final int mo4328m0(xu4 xu4Var, o15 o15Var, int i) {
        if (!m7774n1()) {
            return o15Var.mo27a(i);
        }
        long jM7775q1 = m7775q1(ol1.m8072b(0, i, 0, 0, 13));
        return Math.max(nl1.m7604i(jM7775q1), o15Var.mo27a(i));
    }

    /* JADX INFO: renamed from: n1 */
    public final boolean m7774n1() {
        return this.f24531x && this.f24530w.mo713i() != 9205357640488583168L;
    }

    /* JADX INFO: renamed from: q1 */
    public final long m7775q1(long j) {
        boolean z = false;
        boolean z2 = nl1.m7599d(j) && nl1.m7598c(j);
        if (nl1.m7601f(j) && nl1.m7600e(j)) {
            z = true;
        }
        if ((!m7774n1() && z2) || z) {
            return nl1.m7596a(j, nl1.m7603h(j), 0, nl1.m7602g(j), 0, 10);
        }
        long jMo713i = this.f24530w.mo713i();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(ol1.m8077g(m7773p1(jMo713i) ? Math.round(Float.intBitsToFloat((int) (jMo713i >> 32))) : nl1.m7605j(j), j))) << 32) | (((long) Float.floatToRawIntBits(ol1.m8076f(m7772o1(jMo713i) ? Math.round(Float.intBitsToFloat((int) (jMo713i & 4294967295L))) : nl1.m7604i(j), j))) & 4294967295L);
        if (m7774n1()) {
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(!m7773p1(this.f24530w.mo713i()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.f24530w.mo713i() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(!m7772o1(this.f24530w.mo713i()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.f24530w.mo713i() & 4294967295L)))) & 4294967295L);
            jFloatToRawIntBits = (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) == 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) == 0.0f) ? 0L : yy4.m12770x(jFloatToRawIntBits2, this.f24533z.mo5888d(jFloatToRawIntBits2, jFloatToRawIntBits));
        }
        return nl1.m7596a(j, ol1.m8077g(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))), j), 0, ol1.m8076f(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))), j), 0, 10);
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.f24530w + ", sizeToIntrinsics=" + this.f24531x + ", alignment=" + this.f24532y + ", alpha=" + this.f24528A + ", colorFilter=" + this.f24529B + ")";
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: x0 */
    public final int mo4329x0(xu4 xu4Var, o15 o15Var, int i) {
        if (!m7774n1()) {
            return o15Var.mo26S(i);
        }
        long jM7775q1 = m7775q1(ol1.m8072b(0, i, 0, 0, 13));
        return Math.max(nl1.m7604i(jM7775q1), o15Var.mo26S(i));
    }
}
