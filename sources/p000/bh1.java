package p000;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bh1 implements m83, n83, o83, p83, q83, r83, s83, t83, x73, z73, b83, c83, d83, e83, f83, g83, h83, j83, k83 {

    /* JADX INFO: renamed from: i */
    public final int f2636i;

    /* JADX INFO: renamed from: j */
    public final boolean f2637j;

    /* JADX INFO: renamed from: k */
    public Object f2638k;

    /* JADX INFO: renamed from: l */
    public hj7 f2639l;

    /* JADX INFO: renamed from: m */
    public ArrayList f2640m;

    public bh1(int i, boolean z, Object obj) {
        this.f2636i = i;
        this.f2637j = z;
        this.f2638k = obj;
    }

    /* JADX INFO: renamed from: a */
    public final Object m1162a(int i, k93 k93Var) {
        k93Var.m6067d0(this.f2636i);
        m1171q(k93Var);
        int iM2812f = i | (k93Var.m6070f(this) ? e72.m2812f(2, 0) : e72.m2812f(1, 0));
        Object obj = this.f2638k;
        o99.m7877w(2, obj);
        Object objMo5o = ((m83) obj).mo5o(k93Var, Integer.valueOf(iM2812f));
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ah1(2, this, bh1.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8, (byte) 0);
        }
        return objMo5o;
    }

    /* JADX INFO: renamed from: e */
    public final Object m1163e(Object obj, k93 k93Var, int i) {
        k93Var.m6067d0(this.f2636i);
        m1171q(k93Var);
        int iM2812f = k93Var.m6070f(this) ? e72.m2812f(2, 1) : e72.m2812f(1, 1);
        Object obj2 = this.f2638k;
        o99.m7877w(3, obj2);
        Object objMo25g = ((n83) obj2).mo25g(obj, k93Var, Integer.valueOf(iM2812f | i));
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0773ut(this, obj, i, (byte) 5);
        }
        return objMo25g;
    }

    @Override // p000.s83
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ Object mo1164f(Object obj, Object obj2, Boolean bool, Object obj3, Object obj4, Object obj5, k93 k93Var, Integer num) {
        return m1167j(obj, obj2, bool, obj3, obj4, obj5, k93Var, num.intValue());
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ Object mo25g(Object obj, Object obj2, Object obj3) {
        return m1163e(obj, (k93) obj2, ((Number) obj3).intValue());
    }

    /* JADX INFO: renamed from: h */
    public final Object m1165h(Object obj, Object obj2, k93 k93Var, int i) {
        k93Var.m6067d0(this.f2636i);
        m1171q(k93Var);
        int iM2812f = k93Var.m6070f(this) ? e72.m2812f(2, 2) : e72.m2812f(1, 2);
        Object obj3 = this.f2638k;
        o99.m7877w(4, obj3);
        Object objMo272m = ((o83) obj3).mo272m(obj, obj2, k93Var, Integer.valueOf(iM2812f | i));
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk(this, obj, obj2, i);
        }
        return objMo272m;
    }

    /* JADX INFO: renamed from: i */
    public final Object m1166i(Object obj, Object obj2, ib8 ib8Var, Float f, nq5 nq5Var, k93 k93Var, int i) {
        k93Var.m6067d0(this.f2636i);
        m1171q(k93Var);
        int iM2812f = k93Var.m6070f(this) ? e72.m2812f(2, 5) : e72.m2812f(1, 5);
        Object obj3 = this.f2638k;
        o99.m7877w(7, obj3);
        Object objMo1169l = ((r83) obj3).mo1169l(obj, obj2, ib8Var, f, nq5Var, k93Var, Integer.valueOf(i | iM2812f));
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new zg1(this, obj, obj2, ib8Var, f, nq5Var, i, (byte) 0);
        }
        return objMo1169l;
    }

    /* JADX INFO: renamed from: j */
    public final Object m1167j(Object obj, Object obj2, Boolean bool, Object obj3, Object obj4, Object obj5, k93 k93Var, int i) {
        k93Var.m6067d0(this.f2636i);
        m1171q(k93Var);
        int iM2812f = k93Var.m6070f(this) ? e72.m2812f(2, 6) : e72.m2812f(1, 6);
        Object obj6 = this.f2638k;
        o99.m7877w(8, obj6);
        Object objMo1164f = ((s83) obj6).mo1164f(obj, obj2, bool, obj3, obj4, obj5, k93Var, Integer.valueOf(i | iM2812f));
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new yg1(this, obj, obj2, bool, obj3, obj4, obj5, i);
        }
        return objMo1164f;
    }

    /* JADX INFO: renamed from: k */
    public final Object m1168k(Object obj, Object obj2, Object obj3, k93 k93Var, int i) {
        k93Var.m6067d0(this.f2636i);
        m1171q(k93Var);
        int iM2812f = k93Var.m6070f(this) ? e72.m2812f(2, 3) : e72.m2812f(1, 3);
        Object obj4 = this.f2638k;
        o99.m7877w(5, obj4);
        Object objMo359p = ((p83) obj4).mo359p(obj, obj2, obj3, k93Var, Integer.valueOf(iM2812f | i));
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0278hf(this, obj, obj2, obj3, i);
        }
        return objMo359p;
    }

    @Override // p000.r83
    /* JADX INFO: renamed from: l */
    public final /* bridge */ /* synthetic */ Object mo1169l(Object obj, Object obj2, ib8 ib8Var, Float f, nq5 nq5Var, Object obj3, Object obj4) {
        return m1166i(obj, obj2, ib8Var, f, nq5Var, (k93) obj3, ((Number) obj4).intValue());
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final /* bridge */ /* synthetic */ Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        return m1165h(obj, obj2, (k93) obj3, ((Number) obj4).intValue());
    }

    /* JADX INFO: renamed from: n */
    public final Object m1170n(Object obj, Object obj2, Object obj3, Object obj4, k93 k93Var, int i) {
        k93Var.m6067d0(this.f2636i);
        m1171q(k93Var);
        int iM2812f = k93Var.m6070f(this) ? e72.m2812f(2, 4) : e72.m2812f(1, 4);
        Object obj5 = this.f2638k;
        o99.m7877w(6, obj5);
        Object objMo1172s = ((q83) obj5).mo1172s(obj, obj2, obj3, obj4, k93Var, Integer.valueOf(i | iM2812f));
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0830wc(this, obj, obj2, obj3, obj4, i, (byte) 4);
        }
        return objMo1172s;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final /* bridge */ /* synthetic */ Object mo5o(Object obj, Object obj2) {
        return m1162a(((Number) obj2).intValue(), (k93) obj);
    }

    @Override // p000.p83
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo359p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m1168k(obj, obj2, obj3, (k93) obj4, ((Number) obj5).intValue());
    }

    /* JADX INFO: renamed from: q */
    public final void m1171q(k93 k93Var) {
        hj7 hj7VarM6035A;
        if (!this.f2637j || (hj7VarM6035A = k93Var.m6035A()) == null) {
            return;
        }
        hj7VarM6035A.f12918b |= 1;
        hj7 hj7Var = this.f2639l;
        if (hj7Var == null || !hj7Var.m4574a() || hj7Var == hj7VarM6035A || z14.m12812k(hj7Var.f12919c, hj7VarM6035A.f12919c)) {
            this.f2639l = hj7VarM6035A;
            return;
        }
        ArrayList arrayList = this.f2640m;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f2640m = arrayList2;
            arrayList2.add(hj7VarM6035A);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            hj7 hj7Var2 = (hj7) arrayList.get(i);
            if (hj7Var2 == null || !hj7Var2.m4574a() || hj7Var2 == hj7VarM6035A || z14.m12812k(hj7Var2.f12919c, hj7VarM6035A.f12919c)) {
                arrayList.set(i, hj7VarM6035A);
                return;
            }
        }
        arrayList.add(hj7VarM6035A);
    }

    @Override // p000.q83
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ Object mo1172s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        return m1170n(obj, obj2, obj3, obj4, (k93) obj5, ((Number) serializable).intValue());
    }
}
