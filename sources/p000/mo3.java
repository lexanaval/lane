package p000;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mo3 {

    /* JADX INFO: renamed from: a */
    public static final i90 f22550a;

    static {
        r99 r99VarM3569d;
        r99 r99VarM3568c;
        r99 r99VarM3570e;
        r99 r99VarM3570e2;
        r99 r99VarM3570e3;
        Class cls = Boolean.TYPE;
        Class cls2 = Integer.TYPE;
        st4.m9925b("io.ktor.client.plugins.HttpRequestRetry");
        int i = lo3.f20131p;
        p91 p91VarM3566a = fk7.m3566a(pa1.class);
        r99 r99VarM3570e4 = null;
        try {
            d74 d74Var = d74.f5629c;
            p91 p91VarM3566a2 = fk7.m3566a(oa1.class);
            fk7.f9542a.getClass();
            p99 p99Var = new p99(p91VarM3566a2);
            fk7.m3567b(p99Var, fk7.m3568c(Object.class));
            List list = Collections.EMPTY_LIST;
            list.getClass();
            r99VarM3569d = fk7.m3569d(pa1.class, fy5.m3799I(new r99(p99Var, list, 0)));
        } catch (Throwable unused) {
            r99VarM3569d = null;
        }
        new i90("RetryFeature", new n99(p91VarM3566a, r99VarM3569d));
        p91 p91VarM3566a3 = fk7.m3566a(Integer.class);
        try {
            r99VarM3568c = fk7.m3568c(cls2);
        } catch (Throwable unused2) {
            r99VarM3568c = null;
        }
        f22550a = new i90("MaxRetriesPerRequestAttributeKey", new n99(p91VarM3566a3, r99VarM3568c));
        p91 p91VarM3566a4 = fk7.m3566a(n83.class);
        try {
            d74 d74Var2 = d74.f5629c;
            r99VarM3570e = fk7.m3570e(n83.class, fy5.m3799I(fk7.m3568c(uo3.class)), fy5.m3799I(fk7.m3568c(go3.class)), fy5.m3799I(fk7.m3568c(v02.class)), fy5.m3799I(fk7.m3568c(cls)));
        } catch (Throwable unused3) {
            r99VarM3570e = null;
        }
        new i90("ShouldRetryPerRequestAttributeKey", new n99(p91VarM3566a4, r99VarM3570e));
        p91 p91VarM3566a5 = fk7.m3566a(n83.class);
        try {
            d74 d74Var3 = d74.f5629c;
            r99VarM3570e2 = fk7.m3570e(n83.class, fy5.m3799I(fk7.m3568c(uo3.class)), fy5.m3799I(fk7.m3568c(ho3.class)), fy5.m3799I(fk7.m3568c(Throwable.class)), fy5.m3799I(fk7.m3568c(cls)));
        } catch (Throwable unused4) {
            r99VarM3570e2 = null;
        }
        new i90("ShouldRetryOnExceptionPerRequestAttributeKey", new n99(p91VarM3566a5, r99VarM3570e2));
        p91 p91VarM3566a6 = fk7.m3566a(m83.class);
        try {
            d74 d74Var4 = d74.f5629c;
            r99VarM3570e3 = fk7.m3570e(m83.class, fy5.m3799I(fk7.m3568c(to3.class)), fy5.m3799I(fk7.m3568c(ho3.class)), fy5.m3799I(fk7.m3568c(dc9.class)));
        } catch (Throwable unused5) {
            r99VarM3570e3 = null;
        }
        new i90("ModifyRequestPerRequestAttributeKey", new n99(p91VarM3566a6, r99VarM3570e3));
        p91 p91VarM3566a7 = fk7.m3566a(m83.class);
        try {
            d74 d74Var5 = d74.f5629c;
            r99VarM3570e4 = fk7.m3570e(m83.class, fy5.m3799I(fk7.m3568c(so3.class)), fy5.m3799I(fk7.m3568c(cls2)), fy5.m3799I(fk7.m3568c(Long.TYPE)));
        } catch (Throwable unused6) {
        }
        new i90("RetryDelayPerRequestAttributeKey", new n99(p91VarM3566a7, r99VarM3570e4));
    }
}
