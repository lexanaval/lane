package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n58 {

    /* JADX INFO: renamed from: d */
    public static final kj7 f23297d = new kj7((byte) 3);

    /* JADX INFO: renamed from: e */
    public static final i90 f23298e;

    /* JADX INFO: renamed from: a */
    public final f84 f23299a;

    /* JADX INFO: renamed from: b */
    public final C0249gn f23300b;

    /* JADX INFO: renamed from: c */
    public final C0813vw f23301c;

    static {
        r99 r99VarM3568c;
        p91 p91VarM3566a = fk7.m3566a(n58.class);
        try {
            r99VarM3568c = fk7.m3568c(n58.class);
        } catch (Throwable unused) {
            r99VarM3568c = null;
        }
        f23298e = new i90("ServiceInfoPlugin", new n99(p91VarM3566a, r99VarM3568c));
    }

    public n58(o58 o58Var) {
        f84 f84Var = o58Var.f24862c;
        if (f84Var == null) {
            fr2.m3618q("authRepositoryProvider is required!");
            throw null;
        }
        this.f23299a = f84Var;
        C0249gn c0249gn = o58Var.f24863d;
        if (c0249gn == null) {
            fr2.m3618q("platformInfoProvider is required!");
            throw null;
        }
        this.f23300b = c0249gn;
        List list = o58Var.f24861b;
        this.f23301c = new C0813vw(list.isEmpty() ? zl5.m13004D(o58Var.f24860a) : list);
    }
}
