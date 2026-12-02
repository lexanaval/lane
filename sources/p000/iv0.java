package p000;

import android.os.SystemClock;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iv0 implements bc6, kl8 {

    /* JADX INFO: renamed from: i */
    public Object f15247i;

    public iv0(byte b) {
        switch (b) {
            case 1:
                this.f15247i = new ArrayList();
                break;
            case 2:
                ce5 ce5Var = o04.f24623a;
                this.f15247i = new ce5();
                break;
            case 3:
            case 4:
            default:
                this.f15247i = new jz8();
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                this.f15247i = new Object();
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                l71 l71Var = new l71();
                l71Var.f19244i = l71.f19241q;
                l71Var.f19245j = l71.f19242r;
                l71Var.f19247l = l71.f19243s;
                this.f15247i = l71Var;
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                this.f15247i = i15.m4847q(Boolean.FALSE);
                break;
        }
    }

    /* JADX INFO: renamed from: A1 */
    public boolean mo5278A1() {
        Unsafe unsafe = (Unsafe) this.f15247i;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            uc9.m10681i(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: B1 */
    public abstract boolean mo5279B1();

    @Override // p000.bc6
    /* JADX INFO: renamed from: D0 */
    public final void mo1019D0(s45 s45Var) {
        ((xh5) this).mo1041O0(ms3.m7323n(s45Var));
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: E */
    public final void mo1020E() {
        ((xh5) this).mo1044Q(false);
    }

    /* JADX INFO: renamed from: E1 */
    public void mo1695E1(String str) {
        str.getClass();
    }

    /* JADX INFO: renamed from: F1 */
    public void mo1696F1(String str) {
        str.getClass();
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: H */
    public final boolean mo1026H() {
        return true;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: I */
    public final void mo1028I(int i) {
        ((xh5) this).mo1034L(i, i + 1);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: K */
    public final void mo1032K(long j) {
        mo5310v1(((xh5) this).mo1077l0(), 5, j, false);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: K0 */
    public final void mo1033K0() {
        int iMo5386d;
        int iMo5386d2;
        xh5 xh5Var = (xh5) this;
        if (xh5Var.mo1101x0().m6432l() || xh5Var.mo1059c()) {
            m5301m1(9);
            return;
        }
        kz8 kz8VarMo1101x0 = xh5Var.mo1101x0();
        if (kz8VarMo1101x0.m6432l()) {
            iMo5386d = -1;
        } else {
            int iMo1077l0 = xh5Var.mo1077l0();
            xh5Var.mo1099w0();
            xh5Var.mo1023F0();
            iMo5386d = kz8VarMo1101x0.mo5386d(iMo1077l0, 0, false);
        }
        if (iMo5386d == -1) {
            if (mo1047R0() && mo1093t0()) {
                mo5310v1(xh5Var.mo1077l0(), 9, -9223372036854775807L, false);
                return;
            } else {
                m5301m1(9);
                return;
            }
        }
        kz8 kz8VarMo1101x1 = xh5Var.mo1101x0();
        if (kz8VarMo1101x1.m6432l()) {
            iMo5386d2 = -1;
        } else {
            int iMo1077l1 = xh5Var.mo1077l0();
            xh5Var.mo1099w0();
            xh5Var.mo1023F0();
            iMo5386d2 = kz8VarMo1101x1.mo5386d(iMo1077l1, 0, false);
        }
        if (iMo5386d2 == -1) {
            m5301m1(9);
        } else if (iMo5386d2 == xh5Var.mo1077l0()) {
            mo5310v1(xh5Var.mo1077l0(), 9, -9223372036854775807L, true);
        } else {
            mo5310v1(iMo5386d2, 9, -9223372036854775807L, false);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: L0 */
    public final void mo1035L0() {
        m5311w1(12, ((xh5) this).mo1048S());
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: M0 */
    public final void mo1037M0() {
        m5311w1(11, -((xh5) this).mo1045Q0());
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: N */
    public final void mo1038N() {
        int iMo5388h;
        xh5 xh5Var = (xh5) this;
        if (xh5Var.mo1101x0().m6432l() || xh5Var.mo1059c()) {
            m5301m1(7);
            return;
        }
        kz8 kz8VarMo1101x0 = xh5Var.mo1101x0();
        if (kz8VarMo1101x0.m6432l()) {
            iMo5388h = -1;
        } else {
            int iMo1077l0 = xh5Var.mo1077l0();
            xh5Var.mo1099w0();
            xh5Var.mo1023F0();
            iMo5388h = kz8VarMo1101x0.mo5388h(iMo1077l0, 0, false);
        }
        boolean z = iMo5388h != -1;
        if (mo1047R0() && !mo1054Y()) {
            if (z) {
                m5312x1(7);
                return;
            } else {
                m5301m1(7);
                return;
            }
        }
        if (!z || xh5Var.mo1043P0() > xh5Var.mo1082o()) {
            mo5310v1(xh5Var.mo1077l0(), 7, 0L, false);
        } else {
            m5312x1(7);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: O */
    public final void mo1040O(float f) {
        xh5 xh5Var = (xh5) this;
        xh5Var.mo1030J(new x86(f, xh5Var.mo1013A0().f39960b));
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: R */
    public final void mo1046R(int i) {
        mo5310v1(i, 10, -9223372036854775807L, false);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: R0 */
    public final boolean mo1047R0() {
        xh5 xh5Var = (xh5) this;
        kz8 kz8VarMo1101x0 = xh5Var.mo1101x0();
        return (kz8VarMo1101x0.m6432l() || kz8VarMo1101x0.mo5389j(xh5Var.mo1077l0(), (jz8) this.f15247i).f17084h == null) ? false : true;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m5282S0(String str, String str2) {
        str.getClass();
        str2.getClass();
        mo1696F1(str2);
        m5290b1(str).add(str2);
    }

    /* JADX INFO: renamed from: T0 */
    public final void m5283T0(jl8 jl8Var) {
        jl8Var.getClass();
        jl8Var.mo5730b(new pt3(this, (byte) 27));
    }

    /* JADX INFO: renamed from: U0 */
    public final boolean m5284U0(int i, m93 m93Var, Object obj) {
        ArrayList arrayList = m93Var.f21062a;
        if (arrayList == null) {
            m5285V0(i, m93Var, null);
            return true;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj2 = arrayList.get(i2);
            if (!(obj2 instanceof e93)) {
                if (!(obj2 instanceof m93)) {
                    fr2.m3619r(ov6.m8186n(obj2, "Unexpected child source info "));
                    break;
                }
                if (m5284U0(i, (m93) obj2, obj)) {
                    m5285V0(0, m93Var, obj2);
                    return true;
                }
            } else if (obj2 == obj) {
                m5285V0(0, m93Var, obj2);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: V0 */
    public final void m5285V0(int i, m93 m93Var, Object obj) {
        ((ArrayList) this.f15247i).add(new mi1(i, null, null));
    }

    /* JADX INFO: renamed from: W0 */
    public abstract void mo2431W0(s58 s58Var);

    /* JADX INFO: renamed from: X0 */
    public abstract void mo5286X0(u71 u71Var);

    @Override // p000.bc6
    /* JADX INFO: renamed from: Y */
    public final boolean mo1054Y() {
        xh5 xh5Var = (xh5) this;
        kz8 kz8VarMo1101x0 = xh5Var.mo1101x0();
        return !kz8VarMo1101x0.m6432l() && kz8VarMo1101x0.mo5389j(xh5Var.mo1077l0(), (jz8) this.f15247i).f17082f;
    }

    /* JADX INFO: renamed from: Y0 */
    public abstract void mo5287Y0();

    @Override // p000.bc6
    /* JADX INFO: renamed from: Z */
    public final void mo1055Z() {
        int iMo5386d;
        xh5 xh5Var = (xh5) this;
        kz8 kz8VarMo1101x0 = xh5Var.mo1101x0();
        if (kz8VarMo1101x0.m6432l()) {
            iMo5386d = -1;
        } else {
            int iMo1077l0 = xh5Var.mo1077l0();
            xh5Var.mo1099w0();
            xh5Var.mo1023F0();
            iMo5386d = kz8VarMo1101x0.mo5386d(iMo1077l0, 0, false);
        }
        if (iMo5386d == -1) {
            m5301m1(8);
        } else if (iMo5386d == xh5Var.mo1077l0()) {
            mo5310v1(xh5Var.mo1077l0(), 8, -9223372036854775807L, true);
        } else {
            mo5310v1(iMo5386d, 8, -9223372036854775807L, false);
        }
    }

    /* JADX INFO: renamed from: Z0 */
    public abstract void mo4613Z0(yj4 yj4Var, String str);

    @Override // p000.kl8
    /* JADX INFO: renamed from: a */
    public final Set mo5288a() {
        Set setEntrySet = ((Map) this.f15247i).entrySet();
        setEntrySet.getClass();
        Set setUnmodifiableSet = Collections.unmodifiableSet(setEntrySet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }

    /* JADX INFO: renamed from: a1 */
    public abstract void mo5289a1();

    /* JADX INFO: renamed from: b1 */
    public final List m5290b1(String str) {
        Map map = (Map) this.f15247i;
        List list = (List) map.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        mo1695E1(str);
        map.put(str, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: c1 */
    public final String m5291c1(String str) {
        List listM5292d1 = m5292d1(str);
        if (listM5292d1 != null) {
            return (String) xb1.m12060k0(listM5292d1);
        }
        return null;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: d */
    public final long mo1061d() {
        jz8 jz8Var = (jz8) this.f15247i;
        xh5 xh5Var = (xh5) this;
        kz8 kz8VarMo1101x0 = xh5Var.mo1101x0();
        if (kz8VarMo1101x0.m6432l() || kz8VarMo1101x0.mo5389j(xh5Var.mo1077l0(), jz8Var).f17080d == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j = jz8Var.f17081e;
        return ((j == -9223372036854775807L ? System.currentTimeMillis() : j + SystemClock.elapsedRealtime()) - jz8Var.f17080d) - xh5Var.mo1050U();
    }

    /* JADX INFO: renamed from: d1 */
    public final List m5292d1(String str) {
        str.getClass();
        return (List) ((Map) this.f15247i).get(str);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: e0 */
    public final boolean mo1064e0() {
        xh5 xh5Var = (xh5) this;
        return xh5Var.mo1056a0() == 3 && xh5Var.mo1071i() && xh5Var.mo1095u0() == 0;
    }

    /* JADX INFO: renamed from: e1 */
    public abstract oh4 mo5293e1(int i, int i2, int i3, long j);

    @Override // p000.bc6
    /* JADX INFO: renamed from: f */
    public final void mo1065f(int i, long j) {
        mo5310v1(i, 10, j, false);
    }

    /* JADX INFO: renamed from: f1 */
    public abstract boolean mo5294f1(long j, Object obj);

    /* JADX INFO: renamed from: g1 */
    public String mo2432g1() {
        return null;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: h */
    public final void mo1069h(s45 s45Var, long j) {
        ((xh5) this).mo1029I0(0, j, ms3.m7323n(s45Var));
    }

    /* JADX INFO: renamed from: h1 */
    public abstract Object mo5295h1();

    @Override // p000.bc6
    /* JADX INFO: renamed from: i0 */
    public final void mo1072i0() {
        ((xh5) this).mo1044Q(true);
    }

    /* JADX INFO: renamed from: i1 */
    public abstract double mo5296i1(long j, Object obj);

    @Override // p000.bc6
    /* JADX INFO: renamed from: j */
    public final void mo1073j() {
        ((xh5) this).mo1034L(0, Integer.MAX_VALUE);
    }

    @Override // p000.kl8
    /* JADX INFO: renamed from: j0 */
    public final void mo5297j0(String str, Iterable iterable) {
        str.getClass();
        iterable.getClass();
        List listM5290b1 = m5290b1(str);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            mo1696F1((String) it.next());
        }
        xb1.m12045Y(listM5290b1, iterable);
    }

    /* JADX INFO: renamed from: j1 */
    public abstract float mo5298j1(long j, Object obj);

    @Override // p000.bc6
    /* JADX INFO: renamed from: k */
    public final s45 mo1074k() {
        xh5 xh5Var = (xh5) this;
        kz8 kz8VarMo1101x0 = xh5Var.mo1101x0();
        if (kz8VarMo1101x0.m6432l()) {
            return null;
        }
        return kz8VarMo1101x0.mo5389j(xh5Var.mo1077l0(), (jz8) this.f15247i).f17078b;
    }

    /* JADX INFO: renamed from: k1 */
    public final List m5299k1(nh4 nh4Var, int i, long j) {
        ce5 ce5Var = (ce5) this.f15247i;
        List list = (List) ce5Var.m7396b(i);
        if (list != null) {
            return list;
        }
        List listM7508a = nh4Var.m7508a(i);
        int size = listM7508a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((o15) listM7508a.get(i2)).mo30s(j));
        }
        ce5Var.m1685i(i, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: l1 */
    public abstract Object mo5300l1();

    @Override // p000.bc6
    /* JADX INFO: renamed from: m0 */
    public final boolean mo1079m0(int i) {
        return ((xh5) this).mo1067g().m12077a(i);
    }

    /* JADX INFO: renamed from: m1 */
    public final void m5301m1(int i) {
        mo5310v1(-1, i, -9223372036854775807L, false);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: n */
    public final int mo1080n() {
        if (mo1079m0(16)) {
            xh5 xh5Var = (xh5) this;
            long jMo1053X = xh5Var.mo1053X();
            long duration = xh5Var.getDuration();
            if (jMo1053X != -9223372036854775807L && duration != -9223372036854775807L) {
                if (duration == 0) {
                    return 100;
                }
                return Math.max(0, Math.min(fh9.m3530e(jMo1053X, duration), 100));
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: n1 */
    public final void m5302n1(yj4 yj4Var, String str) {
        if (((yj4) this.f15247i).compareTo(yj4Var) <= 0) {
            mo4613Z0(yj4Var, str);
        }
    }

    /* JADX INFO: renamed from: o1 */
    public final void m5303o1(int i, Object obj, m93 m93Var, Object obj2) {
        if (z14.m12812k(obj, ti1.f33974a)) {
            m5285V0(i, m93Var, null);
        }
    }

    /* JADX INFO: renamed from: p1 */
    public abstract void mo5304p1(Object obj, long j, boolean z);

    @Override // p000.bc6
    /* JADX INFO: renamed from: q */
    public final long mo1086q() {
        xh5 xh5Var = (xh5) this;
        kz8 kz8VarMo1101x0 = xh5Var.mo1101x0();
        if (kz8VarMo1101x0.m6432l()) {
            return -9223372036854775807L;
        }
        return fh9.m3535j(kz8VarMo1101x0.mo5389j(xh5Var.mo1077l0(), (jz8) this.f15247i).f17087k);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: q0 */
    public final void mo1087q0(s45 s45Var) {
        ((xh5) this).mo1041O0(ms3.m7323n(s45Var));
    }

    /* JADX INFO: renamed from: q1 */
    public abstract void mo5305q1(long j, Object obj, byte b);

    @Override // p000.bc6
    /* JADX INFO: renamed from: r0 */
    public final void mo1089r0(int i, int i2) {
        if (i != i2) {
            ((xh5) this).mo1091s0(i, i + 1, i2);
        }
    }

    /* JADX INFO: renamed from: r1 */
    public abstract void mo5306r1(Object obj, long j, double d);

    /* JADX INFO: renamed from: s1 */
    public abstract void mo5307s1(Object obj, long j, float f);

    @Override // p000.bc6
    /* JADX INFO: renamed from: t0 */
    public final boolean mo1093t0() {
        xh5 xh5Var = (xh5) this;
        kz8 kz8VarMo1101x0 = xh5Var.mo1101x0();
        return !kz8VarMo1101x0.m6432l() && kz8VarMo1101x0.mo5389j(xh5Var.mo1077l0(), (jz8) this.f15247i).f17083g;
    }

    /* JADX INFO: renamed from: t1 */
    public abstract y73 mo5308t1(u71 u71Var);

    @Override // p000.bc6
    /* JADX INFO: renamed from: u */
    public final void mo1094u() {
        m5312x1(6);
    }

    /* JADX INFO: renamed from: u1 */
    public abstract void mo5309u1(u71 u71Var);

    @Override // p000.bc6
    /* JADX INFO: renamed from: v0 */
    public final void mo1097v0(List list) {
        ((xh5) this).mo1051V(Integer.MAX_VALUE, list);
    }

    /* JADX INFO: renamed from: v1 */
    public abstract void mo5310v1(int i, int i2, long j, boolean z);

    @Override // p000.bc6
    /* JADX INFO: renamed from: w */
    public final void mo1098w() {
        mo5310v1(((xh5) this).mo1077l0(), 4, -9223372036854775807L, false);
    }

    /* JADX INFO: renamed from: w1 */
    public final void m5311w1(int i, long j) {
        xh5 xh5Var = (xh5) this;
        long jMo1043P0 = xh5Var.mo1043P0() + j;
        long duration = xh5Var.getDuration();
        if (duration != -9223372036854775807L) {
            jMo1043P0 = Math.min(jMo1043P0, duration);
        }
        mo5310v1(xh5Var.mo1077l0(), i, Math.max(jMo1043P0, 0L), false);
    }

    /* JADX INFO: renamed from: x1 */
    public final void m5312x1(int i) {
        int iMo5388h;
        xh5 xh5Var = (xh5) this;
        kz8 kz8VarMo1101x0 = xh5Var.mo1101x0();
        if (kz8VarMo1101x0.m6432l()) {
            iMo5388h = -1;
        } else {
            int iMo1077l0 = xh5Var.mo1077l0();
            xh5Var.mo1099w0();
            xh5Var.mo1023F0();
            iMo5388h = kz8VarMo1101x0.mo5388h(iMo1077l0, 0, false);
        }
        if (iMo5388h == -1) {
            m5301m1(i);
        } else if (iMo5388h == xh5Var.mo1077l0()) {
            mo5310v1(xh5Var.mo1077l0(), i, -9223372036854775807L, true);
        } else {
            mo5310v1(iMo5388h, i, -9223372036854775807L, false);
        }
    }

    /* JADX INFO: renamed from: y1 */
    public final void m5313y1(String str, String str2) {
        str.getClass();
        str2.getClass();
        mo1696F1(str2);
        List listM5290b1 = m5290b1(str);
        listM5290b1.clear();
        listM5290b1.add(str2);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: z0 */
    public final void mo1105z0(int i, s45 s45Var) {
        ((xh5) this).mo1022F(i, i + 1, ms3.m7323n(s45Var));
    }

    /* JADX INFO: renamed from: z1 */
    public abstract void mo5314z1(Object obj);

    /* JADX INFO: renamed from: D1 */
    public void mo5281D1() {
    }

    /* JADX INFO: renamed from: C1 */
    public void mo5280C1(b89 b89Var) {
    }
}
