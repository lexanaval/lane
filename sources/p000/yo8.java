package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yo8 extends b36 {

    /* JADX INFO: renamed from: j */
    public final List f42164j;

    /* JADX INFO: renamed from: k */
    public final xo8 f42165k;

    /* JADX INFO: renamed from: l */
    public Object f42166l;

    /* JADX INFO: renamed from: m */
    public final nn1[] f42167m;

    /* JADX INFO: renamed from: n */
    public int f42168n;

    /* JADX INFO: renamed from: o */
    public int f42169o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo8(Object obj, Object obj2, List list) {
        super(obj2);
        obj.getClass();
        list.getClass();
        this.f42164j = list;
        this.f42165k = new xo8(this);
        this.f42166l = obj;
        this.f42167m = new nn1[list.size()];
        this.f42168n = -1;
    }

    @Override // p000.b36
    /* JADX INFO: renamed from: a */
    public final Object mo844a(nn1 nn1Var, Object obj) {
        this.f42169o = 0;
        if (this.f42164j.size() == 0) {
            return obj;
        }
        obj.getClass();
        this.f42166l = obj;
        if (this.f42168n < 0) {
            return mo846c(nn1Var);
        }
        fr2.m3619r("Already started");
        return null;
    }

    @Override // p000.b36
    /* JADX INFO: renamed from: b */
    public final Object mo845b() {
        return this.f42166l;
    }

    @Override // p000.b36
    /* JADX INFO: renamed from: c */
    public final Object mo846c(nn1 nn1Var) {
        Object obj;
        int i = this.f42169o;
        int size = this.f42164j.size();
        ap1 ap1Var = ap1.f1423i;
        if (i == size) {
            obj = this.f42166l;
        } else {
            nn1Var.getClass();
            int i2 = this.f42168n + 1;
            this.f42168n = i2;
            nn1[] nn1VarArr = this.f42167m;
            nn1VarArr[i2] = nn1Var;
            if (m12692e(true)) {
                int i3 = this.f42168n;
                if (i3 < 0) {
                    fr2.m3619r("No more continuations to resume");
                    return null;
                }
                this.f42168n = i3 - 1;
                nn1VarArr[i3] = null;
                obj = this.f42166l;
            } else {
                obj = ap1Var;
            }
        }
        if (obj == ap1Var) {
            nn1Var.getClass();
        }
        return obj;
    }

    @Override // p000.b36
    /* JADX INFO: renamed from: d */
    public final Object mo847d(nn1 nn1Var, Object obj) {
        obj.getClass();
        this.f42166l = obj;
        return mo846c(nn1Var);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m12692e(boolean z) {
        n83 n83Var;
        Object obj;
        xo8 xo8Var;
        do {
            int i = this.f42169o;
            List list = this.f42164j;
            if (i == list.size()) {
                if (z) {
                    return true;
                }
                m12693g(this.f42166l);
                return false;
            }
            this.f42169o = i + 1;
            n83Var = (n83) list.get(i);
            try {
                obj = this.f42166l;
                xo8Var = this.f42165k;
                n83Var.getClass();
                obj.getClass();
                xo8Var.getClass();
                o99.m7877w(3, n83Var);
            } catch (Throwable th) {
                m12693g(new oq7(th));
                return false;
            }
        } while (n83Var.mo25g(this, obj, xo8Var) != ap1.f1423i);
        return false;
    }

    @Override // p000.zo1
    /* JADX INFO: renamed from: f */
    public final qo1 mo672f() {
        return this.f42165k.mo914q();
    }

    /* JADX INFO: renamed from: g */
    public final void m12693g(Object obj) {
        int i = this.f42168n;
        if (i < 0) {
            fr2.m3619r("No more continuations to resume");
            return;
        }
        nn1[] nn1VarArr = this.f42167m;
        nn1 nn1VarM5335C = nn1VarArr[i];
        nn1VarM5335C.getClass();
        int i2 = this.f42168n;
        this.f42168n = i2 - 1;
        nn1VarArr[i2] = null;
        so1 so1Var = (so1) nn1VarM5335C.mo914q().mo89O(fv7.f10078I);
        if (!(so1Var instanceof so1) || so1Var.mo841a0(nn1VarM5335C.mo914q())) {
            nn1VarM5335C = iz1.m5335C(nn1VarM5335C);
        }
        Throwable thM9410a = rq7.m9410a(obj);
        if (thM9410a == null) {
            nn1VarM5335C.mo913k(obj);
        } else {
            try {
                thM9410a.getCause();
            } catch (Throwable unused) {
            }
            nn1VarM5335C.mo913k(new oq7(thM9410a));
        }
    }
}
