package p000;

import com.skiy.lane.internal.C0103N;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wh5 implements p86, l90 {

    /* JADX INFO: renamed from: K */
    public static final mg8 f38731K = a25.m51e(0L);

    /* JADX INFO: renamed from: A */
    public w73 f38732A;

    /* JADX INFO: renamed from: B */
    public y73 f38733B;

    /* JADX INFO: renamed from: C */
    public w73 f38734C;

    /* JADX INFO: renamed from: D */
    public w73 f38735D;

    /* JADX INFO: renamed from: E */
    public w73 f38736E;

    /* JADX INFO: renamed from: F */
    public boolean f38737F;

    /* JADX INFO: renamed from: G */
    public boolean f38738G;

    /* JADX INFO: renamed from: H */
    public final boolean f38739H;

    /* JADX INFO: renamed from: I */
    public final xf8 f38740I;

    /* JADX INFO: renamed from: J */
    public final xf8 f38741J;

    /* JADX INFO: renamed from: a */
    public final dg5 f38742a;

    /* JADX INFO: renamed from: b */
    public final zo1 f38743b;

    /* JADX INFO: renamed from: c */
    public final b12 f38744c;

    /* JADX INFO: renamed from: d */
    public final w73 f38745d;

    /* JADX INFO: renamed from: e */
    public final boolean f38746e;

    /* JADX INFO: renamed from: f */
    public final long f38747f;

    /* JADX INFO: renamed from: g */
    public final mg8 f38748g;

    /* JADX INFO: renamed from: h */
    public final mg8 f38749h;

    /* JADX INFO: renamed from: i */
    public final mg8 f38750i;

    /* JADX INFO: renamed from: j */
    public final mg8 f38751j;

    /* JADX INFO: renamed from: k */
    public final mg8 f38752k;

    /* JADX INFO: renamed from: l */
    public final mg8 f38753l;

    /* JADX INFO: renamed from: m */
    public final mg8 f38754m;

    /* JADX INFO: renamed from: n */
    public final mg8 f38755n;

    /* JADX INFO: renamed from: o */
    public final mg8 f38756o;

    /* JADX INFO: renamed from: p */
    public final mg8 f38757p;

    /* JADX INFO: renamed from: q */
    public final mg8 f38758q;

    /* JADX INFO: renamed from: r */
    public final mg8 f38759r;

    /* JADX INFO: renamed from: s */
    public long f38760s;

    /* JADX INFO: renamed from: t */
    public sh5 f38761t;

    /* JADX INFO: renamed from: u */
    public float f38762u;

    /* JADX INFO: renamed from: v */
    public final mg8 f38763v;

    /* JADX INFO: renamed from: w */
    public final f11 f38764w;

    /* JADX INFO: renamed from: x */
    public final f11 f38765x;

    /* JADX INFO: renamed from: y */
    public final C0543om f38766y;

    /* JADX INFO: renamed from: z */
    public w73 f38767z;

    public wh5(dg5 dg5Var, zo1 zo1Var, b12 b12Var, qh5 qh5Var, y73 y73Var, int i) {
        mg8 mg8Var;
        Object value;
        w73 xj2Var = (i & 8) != 0 ? new xj2((byte) 7) : qh5Var;
        boolean z = (i & 16) == 0;
        long jLongValue = 0;
        b12Var.getClass();
        this.f38742a = dg5Var;
        this.f38743b = zo1Var;
        this.f38744c = b12Var;
        this.f38745d = xj2Var;
        this.f38746e = z;
        if (z) {
            do {
                mg8Var = f38731K;
                value = mg8Var.getValue();
                jLongValue = ((Number) value).longValue() + 1;
            } while (!mg8Var.m7179k(value, Long.valueOf(jLongValue)));
        }
        this.f38747f = jLongValue;
        this.f38748g = a25.m51e(0L);
        mg8 mg8VarM51e = a25.m51e(new q86(null, 0L, 0L, null, 127));
        this.f38749h = mg8VarM51e;
        this.f38750i = mg8VarM51e;
        this.f38751j = a25.m51e(null);
        Boolean bool = Boolean.FALSE;
        this.f38752k = a25.m51e(bool);
        this.f38753l = a25.m51e(bool);
        this.f38754m = a25.m51e(0L);
        this.f38755n = a25.m51e(bool);
        this.f38756o = a25.m51e(bool);
        this.f38757p = a25.m51e(null);
        this.f38758q = a25.m51e(Float.valueOf(1.0f));
        this.f38759r = a25.m51e(bool);
        this.f38760s = -1L;
        this.f38762u = Float.NaN;
        this.f38763v = a25.m51e(rh5.f30495i);
        this.f38764w = fy5.m3814c(Integer.MAX_VALUE, 6, null);
        this.f38765x = fy5.m3814c(-1, 6, null);
        this.f38766y = (C0543om) y73Var.mo37c(this);
        this.f38767z = new dy4(0, this, wh5.class, "play", "play()V", 0, (byte) 11);
        this.f38732A = new dy4(0, this, wh5.class, "pause", "pause()V", 0, (byte) 10);
        this.f38733B = new v84(1, this, wh5.class, "seekTo", "seekTo(J)V", 0, (byte) 22);
        this.f38734C = new dy4(0, this, wh5.class, "stop", "stop()V", 0, (byte) 12);
        this.f38735D = new xr4((byte) 28);
        this.f38736E = new xr4((byte) 27);
        this.f38739H = true;
        this.f38740I = e65.m2776G(this.f38743b, this.f38744c, null, new C0092cf(this, null, (byte) 14), 2);
        this.f38741J = e65.m2776G(this.f38743b, null, null, new vh5(this, null), 3);
    }

    /* JADX INFO: renamed from: a */
    public final void m11516a() {
        float fFloatValue = ((Number) this.f38758q.getValue()).floatValue();
        if (fFloatValue != this.f38762u) {
            C0103N.f4874a.b04(m11518c(), 9, (long) (nv4.m7751j(fFloatValue, 0.0f, 1.0f) * 1000.0f), 0L, "");
            this.f38762u = fFloatValue;
        }
        sh5 sh5Var = (sh5) this.f38757p.getValue();
        if (sh5Var == null || sh5Var.equals(this.f38761t)) {
            return;
        }
        long j = sh5Var.f32298a;
        if (j == this.f38760s && j == ((Number) this.f38754m.getValue()).longValue()) {
            C0103N.f4874a.b04(m11518c(), 10, sh5Var.f32299b, 0L, "");
            this.f38761t = sh5Var;
        }
    }

    /* JADX INFO: renamed from: b */
    public final v86 m11517b(v86 v86Var) {
        return (!v86Var.f36766o || ((Boolean) this.f38745d.mo240b()).booleanValue()) ? v86Var : v86.m10976a(v86Var, null, null, null, 114687);
    }

    /* JADX INFO: renamed from: c */
    public final long m11518c() {
        return ((Number) this.f38748g.getValue()).longValue();
    }

    /* JADX INFO: renamed from: d */
    public final void m11519d(final v86 v86Var, boolean z, final int i) {
        mg8 mg8Var;
        Object value;
        if (((Boolean) this.f38753l.getValue()).booleanValue()) {
            return;
        }
        do {
            mg8Var = this.f38754m;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, Long.valueOf(((Number) value).longValue() + 1)));
        final long jLongValue = ((Number) mg8Var.getValue()).longValue();
        Boolean bool = Boolean.FALSE;
        mg8 mg8Var2 = this.f38752k;
        mg8Var2.getClass();
        mg8Var2.m7181m(null, bool);
        mg8 mg8Var3 = this.f38755n;
        mg8Var3.getClass();
        mg8Var3.m7181m(null, bool);
        Boolean boolValueOf = Boolean.valueOf(z);
        mg8 mg8Var4 = this.f38756o;
        mg8Var4.getClass();
        mg8Var4.m7181m(null, boolValueOf);
        String str = v86Var.f36763l;
        String str2 = v86Var.f36753b;
        long jM11518c = m11518c();
        C0543om c0543om = this.f38766y;
        c0543om.m8088c(jM11518c, str, str2);
        w86 w86Var = new w86(v86Var.f36753b, v86Var.f36754c, v86Var.f36755d, v86Var.f36756e, v86Var.f36758g, v86Var.f36764m);
        mg8 mg8Var5 = this.f38751j;
        mg8Var5.getClass();
        mg8Var5.m7181m(null, w86Var);
        q86 q86Var = new q86(vo2.f37350j, 0L, 0L, null, 126);
        mg8 mg8Var6 = this.f38749h;
        mg8Var6.getClass();
        mg8Var6.m7181m(null, q86Var);
        c0543om.m8091f();
        this.f38764w.mo3253d(new w73() { // from class: ph5
            /* JADX WARN: Code duplicated, block: B:92:0x0194  */
            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                boolean z2;
                long j;
                String str3;
                dc9 dc9Var = dc9.f5870a;
                wh5 wh5Var = this.f27289i;
                long j2 = jLongValue;
                v86 v86Var2 = v86Var;
                int i2 = i;
                if (!((Boolean) wh5Var.f38753l.getValue()).booleanValue() && ((Number) wh5Var.f38754m.getValue()).longValue() == j2) {
                    boolean zBooleanValue = ((Boolean) wh5Var.f38756o.getValue()).booleanValue();
                    boolean z3 = !zBooleanValue || (wh5Var.f38746e && wh5Var.f38763v.getValue() == rh5.f30496j) || wh5Var.f38766y.m8086a();
                    if (!((Boolean) wh5Var.f38753l.getValue()).booleanValue() && ((Number) wh5Var.f38754m.getValue()).longValue() == j2) {
                        if (!z3 && ((Boolean) wh5Var.f38756o.getValue()).booleanValue()) {
                            wh5Var.m11520e();
                            return dc9Var;
                        }
                        wh5Var.f38766y.m8088c(wh5Var.m11518c(), v86Var2.f36763l, v86Var2.f36753b);
                        long jM11518c2 = wh5Var.m11518c();
                        String str4 = v86Var2.f36763l;
                        if (str4 == null) {
                            str4 = "";
                        }
                        C0103N c0103n = C0103N.f4874a;
                        c0103n.b04(jM11518c2, 3, 0L, 0L, str4);
                        dg5 dg5Var = wh5Var.f38742a;
                        long jM11518c3 = wh5Var.m11518c();
                        v86 v86VarM11517b = wh5Var.m11517b(v86Var2);
                        boolean z4 = zBooleanValue && ((Boolean) wh5Var.f38756o.getValue()).booleanValue() && wh5Var.f38763v.getValue() != rh5.f30496j;
                        C0432lm c0432lm = (C0432lm) dg5Var;
                        synchronized (c0432lm.f20038m) {
                            if (c0432lm.f20039n.m1737a(v86VarM11517b)) {
                                c0432lm.f20039n.m1738b(v86VarM11517b);
                                c0103n.b04(c0432lm.f20036k.get(), 8, v86VarM11517b.f36766o ? 1L : 0L, 0L, "");
                                String str5 = v86VarM11517b.f36752a;
                                String str6 = v86VarM11517b.f36753b;
                                String str7 = v86VarM11517b.f36761j;
                                if (str7 == null) {
                                    str7 = "";
                                }
                                String str8 = str7;
                                q90 q90Var = v86VarM11517b.f36762k;
                                if (q90Var != null) {
                                    j = 0;
                                    str3 = q90Var.f28530b;
                                } else {
                                    j = 0;
                                    str3 = null;
                                }
                                if (str3 == null) {
                                    str3 = "";
                                }
                                String str9 = str3;
                                int i3 = q90Var != null ? q90Var.f28529a : 0;
                                long j3 = v86VarM11517b.f36758g;
                                long j4 = j3 < j ? j : j3;
                                Double d = v86VarM11517b.f36759h;
                                double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
                                Double d2 = v86VarM11517b.f36760i;
                                double dDoubleValue2 = d2 != null ? d2.doubleValue() : 0.0d;
                                boolean z5 = v86VarM11517b.f36759h != null;
                                boolean z6 = v86VarM11517b.f36760i != null;
                                int i4 = i2 < 0 ? 0 : i2;
                                String str10 = v86VarM11517b.f36765n;
                                long jM10977b = v86VarM11517b.m10977b();
                                u86 u86Var = v86VarM11517b.f36768q;
                                if (c0103n.b12(jM11518c3, str5, str6, str8, str9, i3, j4, dDoubleValue, dDoubleValue2, z5, z6, z4, i4, str10, jM10977b, u86Var != null ? u86Var.f35280b : j, u86Var != null ? u86Var.f35281c : j) == 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                z2 = false;
                            }
                        }
                        if (!((Boolean) wh5Var.f38753l.getValue()).booleanValue() && ((Number) wh5Var.f38754m.getValue()).longValue() == j2) {
                            mg8 mg8Var7 = wh5Var.f38752k;
                            Boolean boolValueOf2 = Boolean.valueOf(z2);
                            mg8Var7.getClass();
                            mg8Var7.m7181m(null, boolValueOf2);
                            if (wh5Var.f38746e && z2) {
                                wh5Var.f38760s = j2;
                                wh5Var.m11516a();
                            }
                            if (!z2) {
                                mg8 mg8Var8 = wh5Var.f38749h;
                                q86 q86Var2 = new q86(vo2.f37353m, 0L, 0L, jd4.m5641b(mc4.f21551X2, new Object[0]), 110);
                                mg8Var8.getClass();
                                mg8Var8.m7181m(null, q86Var2);
                                wh5Var.f38766y.m8091f();
                                return dc9Var;
                            }
                        }
                    }
                }
                return dc9Var;
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final void m11520e() {
        Boolean bool = Boolean.FALSE;
        mg8 mg8Var = this.f38752k;
        mg8Var.getClass();
        mg8Var.m7181m(null, bool);
        mg8 mg8Var2 = this.f38756o;
        mg8Var2.getClass();
        mg8Var2.m7181m(null, bool);
        q86 q86Var = new q86(vo2.f37353m, 0L, 0L, jd4.m5641b(mc4.f21563Y, new Object[0]), 110);
        mg8 mg8Var3 = this.f38749h;
        mg8Var3.getClass();
        mg8Var3.m7181m(null, q86Var);
        this.f38766y.m8091f();
    }

    /* JADX INFO: renamed from: f */
    public final void m11521f() {
        if (((Boolean) this.f38753l.getValue()).booleanValue()) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        mg8 mg8Var = this.f38756o;
        mg8Var.getClass();
        mg8Var.m7181m(null, bool);
        this.f38766y.m8091f();
        this.f38764w.mo3253d(new mh5(this, (byte) 3));
    }

    /* JADX INFO: renamed from: g */
    public final void m11522g() {
        if (((Boolean) this.f38753l.getValue()).booleanValue()) {
            return;
        }
        long jLongValue = ((Number) this.f38754m.getValue()).longValue();
        Boolean bool = Boolean.TRUE;
        mg8 mg8Var = this.f38756o;
        mg8Var.getClass();
        mg8Var.m7181m(null, bool);
        this.f38766y.m8091f();
        this.f38764w.mo3253d(new oh5(this, jLongValue, (byte) 0));
    }

    /* JADX INFO: renamed from: h */
    public final void m11523h(w86 w86Var, long j, long j2) {
        mg8 mg8Var;
        Object value;
        if (((Boolean) this.f38753l.getValue()).booleanValue()) {
            return;
        }
        do {
            mg8Var = this.f38754m;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, Long.valueOf(((Number) value).longValue() + 1)));
        Boolean bool = Boolean.FALSE;
        mg8 mg8Var2 = this.f38752k;
        mg8Var2.getClass();
        mg8Var2.m7181m(null, bool);
        mg8 mg8Var3 = this.f38756o;
        mg8Var3.getClass();
        mg8Var3.m7181m(null, bool);
        long jM11518c = m11518c();
        C0543om c0543om = this.f38766y;
        c0543om.m8088c(jM11518c, null, null);
        mg8 mg8Var4 = this.f38751j;
        mg8Var4.getClass();
        mg8Var4.m7181m(null, w86Var);
        q86 q86Var = new q86(vo2.f37351k, j, j2, null, 114);
        mg8 mg8Var5 = this.f38749h;
        mg8Var5.getClass();
        mg8Var5.m7181m(null, q86Var);
        c0543om.m8091f();
        c0543om.f25862f.post(new RunnableC0469mm(c0543om, (byte) 0));
    }

    /* JADX INFO: renamed from: i */
    public final void m11524i(long j) {
        if (((Boolean) this.f38753l.getValue()).booleanValue()) {
            return;
        }
        this.f38764w.mo3253d(new oh5(this, j, (byte) 1));
    }

    /* JADX INFO: renamed from: j */
    public final void m11525j(float f) {
        if (!this.f38746e || ((Boolean) this.f38753l.getValue()).booleanValue()) {
            return;
        }
        Float fValueOf = Float.valueOf(f);
        mg8 mg8Var = this.f38758q;
        mg8Var.getClass();
        mg8Var.m7181m(null, fValueOf);
        if (this.f38759r.m7179k(Boolean.FALSE, Boolean.TRUE)) {
            this.f38764w.mo3253d(new mh5(this, (byte) 1));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m11526k(List list) {
        if (((Boolean) this.f38753l.getValue()).booleanValue()) {
            return;
        }
        this.f38764w.mo3253d(new qh5(this, list, (byte) 0));
    }

    /* JADX INFO: renamed from: l */
    public final void m11527l() {
        mg8 mg8Var;
        Object value;
        if (((Boolean) this.f38753l.getValue()).booleanValue()) {
            return;
        }
        do {
            mg8Var = this.f38754m;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, Long.valueOf(((Number) value).longValue() + 1)));
        Boolean bool = Boolean.FALSE;
        mg8 mg8Var2 = this.f38752k;
        mg8Var2.getClass();
        mg8Var2.m7181m(null, bool);
        mg8 mg8Var3 = this.f38756o;
        mg8Var3.getClass();
        mg8Var3.m7181m(null, bool);
        long jM11518c = m11518c();
        C0543om c0543om = this.f38766y;
        c0543om.m8088c(jM11518c, null, null);
        Boolean bool2 = Boolean.TRUE;
        mg8 mg8Var4 = this.f38755n;
        mg8Var4.getClass();
        mg8Var4.m7181m(null, bool2);
        this.f38764w.mo3253d(new mh5(this, (byte) 0));
        this.f38751j.m7180l(null);
        q86 q86Var = new q86(null, 0L, 0L, null, 127);
        mg8 mg8Var5 = this.f38749h;
        mg8Var5.getClass();
        mg8Var5.m7181m(null, q86Var);
        c0543om.m8091f();
    }
}
