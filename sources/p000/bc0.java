package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bc0 {

    /* JADX INFO: renamed from: a */
    public long f2439a;

    /* JADX INFO: renamed from: b */
    public boolean f2440b;

    /* JADX INFO: renamed from: c */
    public final Object f2441c;

    /* JADX INFO: renamed from: d */
    public final Object f2442d;

    /* JADX INFO: renamed from: e */
    public final Serializable f2443e;

    /* JADX INFO: renamed from: f */
    public final Object f2444f;

    /* JADX INFO: renamed from: g */
    public final Object f2445g;

    /* JADX INFO: renamed from: h */
    public final Object f2446h;

    /* JADX INFO: renamed from: i */
    public Object f2447i;

    public bc0(u56 u56Var, String str, String str2, Long l, y22 y22Var, String str3, long j, Long l2, boolean z) {
        u56Var.getClass();
        str.getClass();
        str2.getClass();
        this.f2441c = u56Var;
        this.f2442d = str;
        this.f2443e = str2;
        this.f2444f = l;
        this.f2445g = y22Var;
        this.f2446h = str3;
        this.f2439a = j;
        this.f2447i = l2;
        this.f2440b = z;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1001a(long j, long j2) {
        if (this.f2440b || j != this.f2439a) {
            return false;
        }
        if (((Number) ((ud0) this.f2442d).mo240b()).longValue() == j2) {
            return true;
        }
        mg8 mg8Var = (mg8) this.f2446h;
        String str = (String) ((ud0) this.f2445g).mo240b();
        mg8Var.m7181m(null, str != null ? new xt4(str) : zt4.f43921a);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m1002b(y73 y73Var) {
        if (this.f2440b) {
            return;
        }
        xf8 xf8Var = (xf8) this.f2447i;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        long j = this.f2439a + 1;
        this.f2439a = j;
        long jLongValue = ((Number) ((ud0) this.f2442d).mo240b()).longValue();
        ((mg8) this.f2446h).m7181m(null, au4.f1688a);
        xf8 xf8VarM2776G = e65.m2776G((db1) this.f2441c, null, cp1.f4895j, new ac0(this, j, jLongValue, y73Var, null), 1);
        this.f2447i = xf8VarM2776G;
        xf8VarM2776G.start();
    }

    public bc0(db1 db1Var, ud0 ud0Var, C0960zv c0960zv, ud0 ud0Var2, ud0 ud0Var3) {
        this.f2441c = db1Var;
        this.f2442d = ud0Var;
        this.f2443e = c0960zv;
        this.f2444f = ud0Var2;
        this.f2445g = ud0Var3;
        this.f2446h = a25.m51e(zt4.f43921a);
    }
}
