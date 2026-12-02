package p000;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: renamed from: aj */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0020aj implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f875i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ck7 f876j;

    public /* synthetic */ C0020aj(ck7 ck7Var, byte b) {
        this.f875i = b;
        this.f876j = ck7Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f875i;
        boolean z = true;
        ck7 ck7Var = this.f876j;
        switch (b) {
            case 0:
                ck7Var.f4584i = (zz2) obj;
                return Boolean.TRUE;
            case 1:
                y93 y93Var = (y93) obj;
                if (z14.m12812k(y93Var.mo10149a0(), "waiting")) {
                    ck7Var.f4584i = y93Var;
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                rk3 rk3Var = (rk3) obj;
                if (ck7Var.f4584i != null) {
                    rk3Var.getClass();
                } else if (rk3Var.f30678y) {
                    ck7Var.f4584i = rk3Var;
                }
                return Boolean.TRUE;
            case 3:
                String str = (String) obj;
                str.getClass();
                Object obj2 = ck7Var.f4584i;
                if (obj2 != null && ((Bundle) obj2).containsKey(str)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 4:
                j32 j32Var = (m89) obj;
                if (((nb5) j32Var).f23501i.f23514v) {
                    ck7Var.f4584i = j32Var;
                    z = false;
                }
                return Boolean.valueOf(z);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                m89 m89Var = (m89) obj;
                m89Var.getClass();
                xh4 xh4Var = ((o89) m89Var).f25001w;
                List listM13010J = (List) ck7Var.f4584i;
                if (listM13010J != null) {
                    listM13010J.add(xh4Var);
                } else {
                    listM13010J = zl5.m13010J(xh4Var);
                }
                ck7Var.f4584i = listM13010J;
                return l89.f19406j;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((u39) obj).getClass();
                return u39.m10602a((u39) ck7Var.f4584i, false, false, true, false, null, 27);
            default:
                b54 b54Var = (b54) obj;
                b54Var.getClass();
                ck7Var.f4584i = b54Var;
                return dc9.f5870a;
        }
    }
}
