package p000;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: qm */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0617qm {

    /* JADX INFO: renamed from: a */
    public int f28969a;

    /* JADX INFO: renamed from: b */
    public final Object f28970b;

    /* JADX INFO: renamed from: c */
    public Object f28971c;

    /* JADX INFO: renamed from: d */
    public Object f28972d;

    /* JADX INFO: renamed from: e */
    public Object f28973e;

    public C0617qm(ti5 ti5Var) {
        this.f28970b = ti5Var;
        this.f28971c = new jf8(0);
    }

    /* JADX INFO: renamed from: a */
    public final qi5 m8750a(int i) {
        return m8752c(i, (ti5) this.f28970b, null, false);
    }

    /* JADX INFO: renamed from: b */
    public final qi5 m8751b(String str, boolean z) {
        Object next;
        ti5 ti5Var;
        qi5 qi5Var;
        str.getClass();
        Iterator it = ((ll1) d48.m2222C0(new C0002a1((jf8) this.f28971c, (byte) 4))).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            qi5Var = (qi5) next;
            if (ul8.m10755S((String) qi5Var.f28868j.f29496e, str, false)) {
                break;
            }
        } while (qi5Var.f28868j.m9010c(str) == null);
        qi5 qi5Var2 = (qi5) next;
        if (qi5Var2 != null) {
            return qi5Var2;
        }
        if (!z || (ti5Var = ((ti5) this.f28970b).f28869k) == null) {
            return null;
        }
        C0617qm c0617qm = ti5Var.f33996n;
        c0617qm.getClass();
        if (nl8.m7654p0(str)) {
            return null;
        }
        return c0617qm.m8751b(str, true);
    }

    /* JADX INFO: renamed from: c */
    public final qi5 m8752c(int i, qi5 qi5Var, qi5 qi5Var2, boolean z) {
        ti5 ti5Var = (ti5) this.f28970b;
        jf8 jf8Var = (jf8) this.f28971c;
        qi5 qi5VarM8752c = (qi5) j15.m5455k(jf8Var, i);
        if (qi5Var2 != null) {
            if (z14.m12812k(qi5VarM8752c, qi5Var2) && z14.m12812k(qi5VarM8752c.f28869k, qi5Var2.f28869k)) {
                return qi5VarM8752c;
            }
            qi5VarM8752c = null;
        } else if (qi5VarM8752c != null) {
            return qi5VarM8752c;
        }
        if (z) {
            Iterator it = ((ll1) d48.m2222C0(new C0002a1(jf8Var, (byte) 4))).iterator();
            do {
                if (!it.hasNext()) {
                    qi5VarM8752c = null;
                    break;
                }
                qi5 qi5Var3 = (qi5) it.next();
                qi5VarM8752c = (!(qi5Var3 instanceof ti5) || qi5Var3.equals(qi5Var)) ? null : ((ti5) qi5Var3).f33996n.m8752c(i, ti5Var, qi5Var2, true);
            } while (qi5VarM8752c == null);
        }
        if (qi5VarM8752c != null) {
            return qi5VarM8752c;
        }
        ti5 ti5Var2 = ti5Var.f28869k;
        if (ti5Var2 == null || ti5Var2.equals(qi5Var)) {
            return null;
        }
        ti5 ti5Var3 = ti5Var.f28869k;
        ti5Var3.getClass();
        return ti5Var3.f33996n.m8752c(i, ti5Var, qi5Var2, z);
    }

    /* JADX INFO: renamed from: d */
    public final long m8753d() {
        Paint paint = (Paint) this.f28970b;
        return Build.VERSION.SDK_INT >= 29 ? iq9.f15045a.m5241a(paint) : jo7.m5799f(paint.getColor());
    }

    /* JADX INFO: renamed from: e */
    public final int m8754e() {
        Paint.Cap strokeCap = ((Paint) this.f28970b).getStrokeCap();
        int i = strokeCap == null ? -1 : AbstractC0655rm.f30712a[strokeCap.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i == 3 ? 2 : 0;
        }
        return 1;
    }

    /* JADX INFO: renamed from: f */
    public final int m8755f() {
        Paint.Join strokeJoin = ((Paint) this.f28970b).getStrokeJoin();
        int i = strokeJoin == null ? -1 : AbstractC0655rm.f30713b[strokeJoin.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i == 3 ? 1 : 0;
        }
        return 2;
    }

    /* JADX INFO: renamed from: g */
    public final pi5 m8756g(pi5 pi5Var, j05 j05Var, boolean z, qi5 qi5Var) {
        pi5 pi5VarM10319h;
        ti5 ti5Var = (ti5) this.f28970b;
        ArrayList arrayList = new ArrayList();
        Iterator it = ti5Var.iterator();
        while (true) {
            vi5 vi5Var = (vi5) it;
            pi5VarM10319h = null;
            if (!vi5Var.hasNext()) {
                break;
            }
            qi5 qi5Var2 = (qi5) vi5Var.next();
            pi5VarM10319h = z14.m12812k(qi5Var2, qi5Var) ? null : qi5Var2.mo8726g(j05Var);
            if (pi5VarM10319h != null) {
                arrayList.add(pi5VarM10319h);
            }
        }
        pi5 pi5Var2 = (pi5) xb1.m12069t0(arrayList);
        ti5 ti5Var2 = ti5Var.f28869k;
        if (ti5Var2 != null && z && !ti5Var2.equals(qi5Var)) {
            pi5VarM10319h = ti5Var2.m10319h(j05Var, ti5Var);
        }
        return (pi5) xb1.m12069t0(r00.m9055G(new pi5[]{pi5Var, pi5Var2, pi5VarM10319h}));
    }

    /* JADX INFO: renamed from: h */
    public final void m8757h(float f) {
        ((Paint) this.f28970b).setAlpha((int) Math.rint(f * 255.0f));
    }

    /* JADX INFO: renamed from: i */
    public final void m8758i(int i) {
        if (this.f28969a == i) {
            return;
        }
        this.f28969a = i;
        Paint paint = (Paint) this.f28970b;
        if (Build.VERSION.SDK_INT >= 29) {
            iq9.f15045a.m5242b(paint, i);
        } else {
            paint.setXfermode(new PorterDuffXfermode(C0823w5.m11361X(i)));
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m8759j(long j) {
        Paint paint = (Paint) this.f28970b;
        if (Build.VERSION.SDK_INT >= 29) {
            iq9.f15045a.m5243c(paint, j);
        } else {
            paint.setColor(jo7.m5793P(j));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m8760k(fc1 fc1Var) {
        this.f28972d = fc1Var;
        ((Paint) this.f28970b).setColorFilter(fc1Var != null ? fc1Var.f9182a : null);
    }

    /* JADX INFO: renamed from: l */
    public final void m8761l(int i) {
        ((Paint) this.f28970b).setFilterBitmap(!(i == 0));
    }

    /* JADX INFO: renamed from: m */
    public final void m8762m(C0024an c0024an) {
        ((Paint) this.f28970b).setPathEffect(c0024an != null ? c0024an.f1084a : null);
        this.f28973e = c0024an;
    }

    /* JADX INFO: renamed from: n */
    public final void m8763n(Shader shader) {
        this.f28971c = shader;
        ((Paint) this.f28970b).setShader(shader);
    }

    /* JADX INFO: renamed from: o */
    public final void m8764o(int i) {
        Paint.Cap cap;
        Paint paint = (Paint) this.f28970b;
        if (i == 2) {
            cap = Paint.Cap.SQUARE;
        } else if (i == 1) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = i == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    /* JADX INFO: renamed from: p */
    public final void m8765p(int i) {
        Paint.Join join;
        Paint paint = (Paint) this.f28970b;
        if (i == 0) {
            join = Paint.Join.MITER;
        } else if (i == 2) {
            join = Paint.Join.BEVEL;
        } else {
            join = i == 1 ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
    }

    /* JADX INFO: renamed from: q */
    public final void m8766q(float f) {
        ((Paint) this.f28970b).setStrokeWidth(f);
    }

    /* JADX INFO: renamed from: r */
    public final void m8767r(int i) {
        ((Paint) this.f28970b).setStyle(i == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public C0617qm(Paint paint) {
        this.f28970b = paint;
        this.f28969a = 3;
    }
}
