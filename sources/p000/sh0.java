package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sh0 {

    /* JADX INFO: renamed from: d */
    public static final C0431ll f32264d = new C0431ll(3);

    /* JADX INFO: renamed from: e */
    public static final i90 f32265e;

    /* JADX INFO: renamed from: a */
    public final l94 f32266a;

    /* JADX INFO: renamed from: b */
    public final ph0 f32267b;

    /* JADX INFO: renamed from: c */
    public final C0813vw f32268c;

    static {
        r99 r99VarM3568c;
        p91 p91VarM3566a = fk7.m3566a(sh0.class);
        try {
            r99VarM3568c = fk7.m3568c(sh0.class);
        } catch (Throwable unused) {
            r99VarM3568c = null;
        }
        f32265e = new i90("BNITPlugin", new n99(p91VarM3566a, r99VarM3568c));
    }

    public sh0(th0 th0Var) {
        this.f32266a = th0Var.f33941c;
        ph0 ph0Var = th0Var.f33942d;
        if (ph0Var == null) {
            fr2.m3618q("BNITManager is required!");
            throw null;
        }
        this.f32267b = ph0Var;
        List list = th0Var.f33940b;
        this.f32268c = new C0813vw(list.isEmpty() ? zl5.m13004D(th0Var.f33939a) : list);
    }
}
