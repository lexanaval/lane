package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rn3 {

    /* JADX INFO: renamed from: b */
    public static final rn3 f30808b;

    /* JADX INFO: renamed from: c */
    public static final rn3 f30809c;

    /* JADX INFO: renamed from: d */
    public static final rn3 f30810d;

    /* JADX INFO: renamed from: e */
    public static final rn3 f30811e;

    /* JADX INFO: renamed from: f */
    public static final rn3 f30812f;

    /* JADX INFO: renamed from: g */
    public static final rn3 f30813g;

    /* JADX INFO: renamed from: h */
    public static final rn3 f30814h;

    /* JADX INFO: renamed from: i */
    public static final rn3 f30815i;

    /* JADX INFO: renamed from: j */
    public static final rn3 f30816j;

    /* JADX INFO: renamed from: k */
    public static final List f30817k;

    /* JADX INFO: renamed from: a */
    public final String f30818a;

    static {
        rn3 rn3Var = new rn3("GET");
        f30808b = rn3Var;
        rn3 rn3Var2 = new rn3("POST");
        f30809c = rn3Var2;
        rn3 rn3Var3 = new rn3("PUT");
        f30810d = rn3Var3;
        rn3 rn3Var4 = new rn3("PATCH");
        f30811e = rn3Var4;
        rn3 rn3Var5 = new rn3("DELETE");
        f30812f = rn3Var5;
        rn3 rn3Var6 = new rn3("HEAD");
        f30813g = rn3Var6;
        rn3 rn3Var7 = new rn3("OPTIONS");
        f30814h = rn3Var7;
        f30815i = new rn3("TRACE");
        f30816j = new rn3("QUERY");
        f30817k = zl5.m13005E(rn3Var, rn3Var2, rn3Var3, rn3Var4, rn3Var5, rn3Var6, rn3Var7);
    }

    public rn3(String str) {
        str.getClass();
        this.f30818a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rn3) && z14.m12812k(this.f30818a, ((rn3) obj).f30818a);
    }

    public final int hashCode() {
        return this.f30818a.hashCode();
    }

    public final String toString() {
        return this.f30818a;
    }
}
