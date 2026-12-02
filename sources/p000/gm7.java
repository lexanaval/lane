package p000;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gm7 implements jr1, dy7, zd8, qw7, c79, ab1, po1, vn8 {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ gm7 f11487j = new gm7((byte) 13);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11488i;

    public gm7(vg8 vg8Var) {
        this.f11488i = (byte) 4;
    }

    /* JADX INFO: renamed from: c */
    public static nd8 m4155c() {
        return (nd8) sd8.f32153b.get();
    }

    /* JADX INFO: renamed from: d */
    public static nd8 m4156d(nd8 nd8Var) {
        if (nd8Var instanceof e89) {
            e89 e89Var = (e89) nd8Var;
            if (e89Var.f7332t == fy4.m3732R()) {
                e89Var.f7330r = null;
                return nd8Var;
            }
        }
        if (nd8Var instanceof f89) {
            f89 f89Var = (f89) nd8Var;
            if (f89Var.f8993i == fy4.m3732R()) {
                f89Var.f8992h = null;
                return nd8Var;
            }
        }
        nd8 nd8VarM9758e = sd8.m9758e(nd8Var, null, false);
        nd8VarM9758e.m7469j();
        return nd8VarM9758e;
    }

    /* JADX INFO: renamed from: e */
    public static Object m4157e(o42 o42Var, w73 w73Var) {
        nd8 e89Var;
        nd8 nd8Var = (nd8) sd8.f32153b.get();
        if (nd8Var instanceof e89) {
            e89 e89Var2 = (e89) nd8Var;
            if (e89Var2.f7332t == fy4.m3732R()) {
                y73 y73Var = e89Var2.f7330r;
                y73 y73Var2 = e89Var2.f7331s;
                try {
                    ((e89) nd8Var).f7330r = sd8.m9762i(o42Var, y73Var, true);
                    ((e89) nd8Var).f7331s = y73Var2;
                    return w73Var.mo240b();
                } finally {
                    e89Var2.f7330r = y73Var;
                    e89Var2.f7331s = y73Var2;
                }
            }
        }
        if (nd8Var == null || (nd8Var instanceof cf5)) {
            e89Var = new e89(nd8Var instanceof cf5 ? (cf5) nd8Var : null, o42Var, null, true, false);
        } else {
            e89Var = nd8Var.mo1714u(o42Var);
        }
        try {
            nd8 nd8VarM7469j = e89Var.m7469j();
            try {
                Object objMo240b = w73Var.mo240b();
                nd8.m7467q(nd8VarM7469j);
                e89Var.mo1704c();
                return objMo240b;
            } catch (Throwable th) {
                nd8.m7467q(nd8VarM7469j);
                throw th;
            }
        } catch (Throwable th2) {
            e89Var.mo1704c();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m4158f(nd8 nd8Var, nd8 nd8Var2, y73 y73Var) {
        if (nd8Var != nd8Var2) {
            nd8Var2.getClass();
            nd8.m7467q(nd8Var);
            nd8Var2.mo1704c();
        } else if (nd8Var instanceof e89) {
            ((e89) nd8Var).f7330r = y73Var;
        } else if (nd8Var instanceof f89) {
            ((f89) nd8Var).f8992h = y73Var;
        } else {
            fr2.m3613l(nd8Var, "Non-transparent snapshot was reused: ");
        }
    }

    @Override // p000.vn8
    /* JADX INFO: renamed from: a */
    public final z3a mo2734a(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i = fu7.f10034h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? du4.m2562v(bundle) : du4.m2562v(null);
    }

    @Override // p000.ab1
    /* JADX INFO: renamed from: b */
    public final long mo213b() {
        return SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0040 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0041 A[RETURN] */
    @Override // p000.zd8
    /* JADX INFO: renamed from: h */
    public final boolean mo2373h(Object obj, Object obj2) {
        boolean z;
        eu8 eu8Var = (eu8) obj;
        eu8 eu8Var2 = (eu8) obj2;
        if (eu8Var == null) {
            z = true;
        } else {
            if (eu8Var2 != null) {
                if (eu8Var.f8421e == eu8Var2.f8421e && eu8Var.f8422f == eu8Var2.f8422f && eu8Var.f8418b == eu8Var2.f8418b && z14.m12812k(eu8Var.f8419c, eu8Var2.f8419c) && nl1.m7597b(eu8Var.f8420d, eu8Var2.f8420d)) {
                    return true;
                }
                return false;
            }
            z = false;
        }
        if (z ^ (eu8Var2 == null)) {
            return false;
        }
        return true;
    }

    @Override // p000.qw7
    /* JADX INFO: renamed from: o */
    public final Object mo2259o(Object obj) {
        obj.getClass();
        List list = (List) obj;
        Object obj2 = list.get(0);
        obj2.getClass();
        int iIntValue = ((Integer) obj2).intValue();
        Object obj3 = list.get(1);
        obj3.getClass();
        String str = (String) obj3;
        Object obj4 = list.get(2);
        obj4.getClass();
        String str2 = (String) obj4;
        Object obj5 = list.get(3);
        obj5.getClass();
        int iIntValue2 = ((Integer) obj5).intValue();
        Object obj6 = list.get(4);
        obj6.getClass();
        long jM8900c = qr4.m8900c(iIntValue2, ((Integer) obj6).intValue());
        Object obj7 = list.get(5);
        obj7.getClass();
        int iIntValue3 = ((Integer) obj7).intValue();
        Object obj8 = list.get(6);
        obj8.getClass();
        long jM8900c2 = qr4.m8900c(iIntValue3, ((Integer) obj8).intValue());
        Object obj9 = list.get(7);
        obj9.getClass();
        return new qx8(iIntValue, str, str2, jM8900c, jM8900c2, ((Long) obj9).longValue(), false, 64);
    }

    public final String toString() {
        switch (this.f11488i) {
            case 1:
                int iHashCode = hashCode();
                vv6.m11125k(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return "CreationExtras.Key@" + string + '<' + fk7.m3566a(pk9.class).m8338d() + '>';
            case 11:
                int iHashCode2 = hashCode();
                vv6.m11125k(16);
                String string2 = Integer.toString(iHashCode2, 16);
                string2.getClass();
                return "CreationExtras.Key@" + string2 + '<' + fk7.m3566a(String.class).m8338d() + '>';
            default:
                return super.toString();
        }
    }

    @Override // p000.qw7
    /* JADX INFO: renamed from: v */
    public final Object mo2266v(gv7 gv7Var, Object obj) {
        qx8 qx8Var = (qx8) obj;
        Integer numValueOf = Integer.valueOf(qx8Var.f29538a);
        String str = qx8Var.f29539b;
        String str2 = qx8Var.f29540c;
        long j = qx8Var.f29541d;
        int i = dx8.f6869c;
        Integer numValueOf2 = Integer.valueOf((int) (j >> 32));
        Integer numValueOf3 = Integer.valueOf((int) (j & 4294967295L));
        long j2 = qx8Var.f29542e;
        return zl5.m13005E(numValueOf, str, str2, numValueOf2, numValueOf3, Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) (j2 & 4294967295L)), Long.valueOf(qx8Var.f29543f));
    }

    public /* synthetic */ gm7(byte b) {
        this.f11488i = b;
    }

    @Override // p000.dy7
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // p000.dy7
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }
}
