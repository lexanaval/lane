package p000;

import android.view.ViewTreeObserver;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zy7 {

    /* JADX INFO: renamed from: a */
    public uy7 f44106a;

    /* JADX INFO: renamed from: b */
    public C0098cl f44107b;

    /* JADX INFO: renamed from: c */
    public qw2 f44108c;

    /* JADX INFO: renamed from: d */
    public bv5 f44109d;

    /* JADX INFO: renamed from: e */
    public boolean f44110e;

    /* JADX INFO: renamed from: f */
    public ck5 f44111f;

    /* JADX INFO: renamed from: g */
    public final ty7 f44112g;

    /* JADX INFO: renamed from: h */
    public final sy7 f44113h;

    /* JADX INFO: renamed from: i */
    public boolean f44114i;

    /* JADX INFO: renamed from: j */
    public byte f44115j = 1;

    /* JADX INFO: renamed from: k */
    public iy7 f44116k = py7.f28134a;

    /* JADX INFO: renamed from: l */
    public final xy7 f44117l = new xy7(this);

    /* JADX INFO: renamed from: m */
    public final j17 f44118m = new j17(this, (byte) 16);

    public zy7(uy7 uy7Var, C0098cl c0098cl, qw2 qw2Var, bv5 bv5Var, boolean z, ck5 ck5Var, ty7 ty7Var, sy7 sy7Var) {
        this.f44106a = uy7Var;
        this.f44107b = c0098cl;
        this.f44108c = qw2Var;
        this.f44109d = bv5Var;
        this.f44110e = z;
        this.f44111f = ck5Var;
        this.f44112g = ty7Var;
        this.f44113h = sy7Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m13166a(long j, pn1 pn1Var) throws Throwable {
        wy7 wy7Var;
        zy7 zy7Var;
        Throwable th;
        bk7 bk7Var;
        if (pn1Var instanceof wy7) {
            wy7Var = (wy7) pn1Var;
            int i = wy7Var.f39457o;
            if ((i & Integer.MIN_VALUE) != 0) {
                wy7Var.f39457o = i - Integer.MIN_VALUE;
            } else {
                wy7Var = new wy7(this, pn1Var);
            }
        } else {
            wy7Var = new wy7(this, pn1Var);
        }
        Object obj = wy7Var.f39455m;
        int i2 = wy7Var.f39457o;
        if (i2 != 0) {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bk7Var = wy7Var.f39454l;
            try {
                yy4.m12769w(obj);
                zy7Var = this;
                zy7Var.f44114i = false;
                return new wi9(bk7Var.f2804i);
            } catch (Throwable th2) {
                th = th2;
                zy7Var = this;
                zy7Var.f44114i = false;
                throw th;
            }
        }
        yy4.m12769w(obj);
        bk7 bk7Var2 = new bk7();
        bk7Var2.f2804i = j;
        this.f44114i = true;
        try {
            nf5 nf5Var = nf5.f23753i;
            zy7Var = this;
            try {
                C0157e5 c0157e5 = new C0157e5(zy7Var, bk7Var2, j, null);
                wy7Var.f39454l = bk7Var2;
                wy7Var.f39457o = 1;
                Object objM13172g = zy7Var.m13172g(nf5Var, c0157e5, wy7Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM13172g == ap1Var) {
                    return ap1Var;
                }
                bk7Var = bk7Var2;
                zy7Var.f44114i = false;
                return new wi9(bk7Var.f2804i);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                zy7Var.f44114i = false;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            zy7Var = this;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13167b() {
        C0098cl c0098cl;
        return this.f44106a.mo2593d() || this.f44106a.mo2592c() || ((c0098cl = this.f44107b) != null && c0098cl.m1804e());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:20:0x0041 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m13168c(long j, boolean z, zo8 zo8Var) {
        int i;
        long jM11534a;
        C0098cl c0098cl;
        ap1 ap1Var;
        Object objMo7w;
        dc9 dc9Var = dc9.f5870a;
        if (z) {
            qw2 qw2Var = this.f44108c;
            ny7 ny7Var = py7.f28134a;
            if (!(qw2Var instanceof n02)) {
                if (this.f44109d == bv5.f3295j) {
                    i = 1;
                } else {
                    i = 2;
                }
                jM11534a = wi9.m11534a(j, 0.0f, 0.0f, i);
                yy7 yy7Var = new yy7(this, null);
                c0098cl = this.f44107b;
                ap1Var = ap1.f1423i;
                if (c0098cl == null && m13167b()) {
                    Object objM1801b = c0098cl.m1801b(jM11534a, yy7Var, zo8Var);
                    if (objM1801b == ap1Var) {
                        return objM1801b;
                    }
                } else {
                    yy7 yy7Var2 = new yy7(this, zo8Var);
                    yy7Var2.f42534o = jM11534a;
                    objMo7w = yy7Var2.mo7w(dc9Var);
                    if (objMo7w == ap1Var) {
                        return objMo7w;
                    }
                }
            }
        } else {
            if (this.f44109d == bv5.f3295j) {
                i = 1;
            } else {
                i = 2;
            }
            jM11534a = wi9.m11534a(j, 0.0f, 0.0f, i);
            yy7 yy7Var3 = new yy7(this, null);
            c0098cl = this.f44107b;
            ap1Var = ap1.f1423i;
            if (c0098cl == null) {
                yy7 yy7Var4 = new yy7(this, zo8Var);
                yy7Var4.f42534o = jM11534a;
                objMo7w = yy7Var4.mo7w(dc9Var);
                if (objMo7w == ap1Var) {
                    return objMo7w;
                }
            } else {
                yy7 yy7Var5 = new yy7(this, zo8Var);
                yy7Var5.f42534o = jM11534a;
                objMo7w = yy7Var5.mo7w(dc9Var);
                if (objMo7w == ap1Var) {
                    return objMo7w;
                }
            }
        }
        return dc9Var;
    }

    /* JADX INFO: renamed from: d */
    public final long m13169d(iy7 iy7Var, long j, int i) {
        gk5 gk5Var = this.f44111f.f4574a;
        gk5 gk5VarM4129o1 = gk5Var != null ? gk5Var.m4129o1() : null;
        long jMo4004W = gk5VarM4129o1 != null ? gk5VarM4129o1.mo4004W(i, j) : 0L;
        long jM7694f = nq5.m7694f(j, jMo4004W);
        long jM13171f = m13171f(m13174i(iy7Var.mo4360a(m13173h(m13171f(this.f44109d == bv5.f3295j ? nq5.m7689a(jM7694f, 1, 0.0f) : nq5.m7689a(jM7694f, 2, 0.0f))))));
        ty7 ty7Var = this.f44112g;
        if (ty7Var.f23514v) {
            ViewTreeObserver viewTreeObserver = C0823w5.m11356S(ty7Var).getViewTreeObserver();
            try {
                Method declaredMethod = ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19823W0;
                if (declaredMethod == null) {
                    declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19823W0 = declaredMethod;
                }
                declaredMethod.invoke(viewTreeObserver, null);
            } catch (Exception unused) {
            }
        }
        long jM7694f2 = nq5.m7694f(jM7694f, jM13171f);
        gk5 gk5Var2 = this.f44111f.f4574a;
        gk5 gk5VarM4129o2 = gk5Var2 != null ? gk5Var2.m4129o1() : null;
        return nq5.m7695g(nq5.m7695g(jMo4004W, jM13171f), gk5VarM4129o2 != null ? gk5VarM4129o2.mo589I(jM13171f, i, jM7694f2) : 0L);
    }

    /* JADX INFO: renamed from: e */
    public final float m13170e(float f) {
        return this.f44110e ? f * (-1.0f) : f;
    }

    /* JADX INFO: renamed from: f */
    public final long m13171f(long j) {
        return this.f44110e ? nq5.m7696h(-1.0f, j) : j;
    }

    /* JADX INFO: renamed from: g */
    public final Object m13172g(nf5 nf5Var, m83 m83Var, pn1 pn1Var) {
        Object objMo2591b = this.f44106a.mo2591b(nf5Var, new j27(this, m83Var, (nn1) null, (byte) 11), pn1Var);
        return objMo2591b == ap1.f1423i ? objMo2591b : dc9.f5870a;
    }

    /* JADX INFO: renamed from: h */
    public final float m13173h(long j) {
        return Float.intBitsToFloat((int) (this.f44109d == bv5.f3295j ? j >> 32 : j & 4294967295L));
    }

    /* JADX INFO: renamed from: i */
    public final long m13174i(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        return this.f44109d == bv5.f3295j ? ((long) Float.floatToRawIntBits(f)) << 32 : ((long) Float.floatToRawIntBits(f)) & 4294967295L;
    }

    /* JADX INFO: renamed from: j */
    public final float m13175j(long j) {
        int i = (int) (4294967295L & j);
        int i2 = (int) (j >> 32);
        double dAtan2 = (float) Math.atan2(Math.abs(Float.intBitsToFloat(i)), Math.abs(Float.intBitsToFloat(i2)));
        bv5 bv5Var = this.f44109d;
        if (dAtan2 >= 0.7853981633974483d) {
            if (bv5Var == bv5.f3294i) {
                return Float.intBitsToFloat(i);
            }
            return 0.0f;
        }
        if (bv5Var == bv5.f3295j) {
            return Float.intBitsToFloat(i2);
        }
        return 0.0f;
    }
}
