package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f52 {

    /* JADX INFO: renamed from: e */
    public static final f52 f8833e;

    /* JADX INFO: renamed from: f */
    public static final String f8834f;

    /* JADX INFO: renamed from: g */
    public static final String f8835g;

    /* JADX INFO: renamed from: h */
    public static final String f8836h;

    /* JADX INFO: renamed from: i */
    public static final String f8837i;

    /* JADX INFO: renamed from: a */
    public final int f8838a;

    /* JADX INFO: renamed from: b */
    public final int f8839b;

    /* JADX INFO: renamed from: c */
    public final int f8840c;

    /* JADX INFO: renamed from: d */
    public final String f8841d;

    static {
        ob1 ob1Var = new ob1(0);
        du4.m2555o(ob1Var.f25132c <= ob1Var.f25133d);
        f8833e = new f52(ob1Var);
        String str = fh9.f9454a;
        f8834f = "0";
        f8835g = "1";
        f8836h = "2";
        f8837i = "3";
    }

    public f52(ob1 ob1Var) {
        this.f8838a = ob1Var.f25131b;
        this.f8839b = ob1Var.f25132c;
        this.f8840c = ob1Var.f25133d;
        this.f8841d = (String) ob1Var.f25134e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f52)) {
            return false;
        }
        f52 f52Var = (f52) obj;
        return this.f8838a == f52Var.f8838a && this.f8839b == f52Var.f8839b && this.f8840c == f52Var.f8840c && Objects.equals(this.f8841d, f52Var.f8841d);
    }

    public final int hashCode() {
        int i = (((((527 + this.f8838a) * 31) + this.f8839b) * 31) + this.f8840c) * 31;
        String str = this.f8841d;
        return i + (str == null ? 0 : str.hashCode());
    }
}
