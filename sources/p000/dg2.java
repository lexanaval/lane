package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dg2 {

    /* JADX INFO: renamed from: i */
    public static final xk7 f6094i = new xk7("art-[0-9a-f]{1,16}");

    /* JADX INFO: renamed from: j */
    public static final xk7 f6095j = new xk7("[0-9a-f]{64}");

    /* JADX INFO: renamed from: a */
    public final C0731to f6096a;

    /* JADX INFO: renamed from: b */
    public final String f6097b;

    /* JADX INFO: renamed from: c */
    public final ku2 f6098c;

    /* JADX INFO: renamed from: d */
    public final so1 f6099d;

    /* JADX INFO: renamed from: e */
    public final o83 f6100e;

    /* JADX INFO: renamed from: f */
    public final n83 f6101f;

    /* JADX INFO: renamed from: g */
    public final xf5 f6102g;

    /* JADX INFO: renamed from: h */
    public final l54 f6103h;

    public dg2(C0731to c0731to, String str) {
        o64 o64Var = ku2.f18597i;
        f22 f22Var = p92.f26968a;
        b12 b12Var = b12.f1947k;
        zf2 zf2Var = zf2.f43283p;
        ag2 ag2Var = ag2.f727p;
        str.getClass();
        o64Var.getClass();
        b12Var.getClass();
        this.f6096a = c0731to;
        this.f6097b = str;
        this.f6098c = o64Var;
        this.f6099d = b12Var;
        this.f6100e = zf2Var;
        this.f6101f = ag2Var;
        this.f6102g = new xf5();
        this.f6103h = yb4.m12578h(new yf2((byte) 0));
    }

    /* JADX INFO: renamed from: a */
    public final long m2386a(hz5 hz5Var) {
        Long l;
        au2 au2VarMo3974B = this.f6098c.mo3974B(hz5Var);
        if (au2VarMo3974B == null) {
            return 0L;
        }
        if (!au2VarMo3974B.f1679b || ((hz5) au2VarMo3974B.f1681d) != null) {
            au2VarMo3974B = null;
        }
        if (au2VarMo3974B == null || (l = (Long) au2VarMo3974B.f1682e) == null) {
            return 0L;
        }
        return l.longValue();
    }

    /* JADX INFO: renamed from: b */
    public final String m2387b(t07 t07Var) {
        k41 k41Var = k41.f17258l;
        return C0769up.m10779s(t07Var.f33186c + "\n" + this.f6097b).mo1485c("SHA-256").mo1487e();
    }

    /* JADX INFO: renamed from: c */
    public final void m2388c(hz5 hz5Var) {
        try {
            this.f6098c.m6396t(hz5Var);
        } catch (IOException unused) {
        }
    }
}
