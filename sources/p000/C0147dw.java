package p000;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: dw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0147dw {

    /* JADX INFO: renamed from: d */
    public static final C0431ll f6759d = new C0431ll((byte) 1);

    /* JADX INFO: renamed from: e */
    public static final i90 f6760e;

    /* JADX INFO: renamed from: a */
    public final C0552ov f6761a;

    /* JADX INFO: renamed from: b */
    public final C0813vw f6762b;

    /* JADX INFO: renamed from: c */
    public final w73 f6763c;

    static {
        r99 r99VarM3568c;
        Set set = C0552ov.f26300C;
        p91 p91VarM3566a = fk7.m3566a(C0147dw.class);
        try {
            r99VarM3568c = fk7.m3568c(C0147dw.class);
        } catch (Throwable unused) {
            r99VarM3568c = null;
        }
        f6760e = new i90("ApiEndpointRouting", new n99(p91VarM3566a, r99VarM3568c));
    }

    public C0147dw(C0923yv c0923yv) {
        C0552ov c0552ov = c0923yv.f42410a;
        if (c0552ov == null) {
            fr2.m3618q("Required value was null.");
            throw null;
        }
        this.f6761a = c0552ov;
        C0813vw c0813vw = c0923yv.f42411b;
        if (c0813vw == null) {
            fr2.m3618q("Required value was null.");
            throw null;
        }
        this.f6762b = c0813vw;
        this.f6763c = c0923yv.f42412c;
    }

    /* JADX INFO: renamed from: a */
    public final void m2579a(long j) {
        if (j != ((Number) this.f6763c.mo240b()).longValue()) {
            throw new CancellationException("Lane authorization session changed");
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m2580b(xt7 xt7Var, Exception exc, zo8 zo8Var) {
        if ((exc instanceof CancellationException) || (exc instanceof kd0) || !((exc instanceof IOException) || (exc instanceof no3))) {
            return dc9.f5870a;
        }
        return this.f6761a.m8162l(xt7Var.f40879a, C0812vv.f37602a, xt7Var.f40880b, new Long(xt7Var.f40881c), zo8Var);
    }
}
