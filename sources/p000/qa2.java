package p000;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qa2 {

    /* JADX INFO: renamed from: a */
    public static final i90 f28556a;

    /* JADX INFO: renamed from: b */
    public static final i90 f28557b;

    /* JADX INFO: renamed from: c */
    public static final rp8 f28558c;

    /* JADX INFO: renamed from: d */
    public static final oa1 f28559d;

    static {
        r99 r99VarM3568c;
        r99 r99VarM3568c2;
        p91 p91VarM3566a = fk7.m3566a(dc9.class);
        r99 r99VarM3569d = null;
        try {
            r99VarM3568c = fk7.m3568c(dc9.class);
        } catch (Throwable unused) {
            r99VarM3568c = null;
        }
        f28556a = new i90("SkipSaveBody", new n99(p91VarM3566a, r99VarM3568c));
        p91 p91VarM3566a2 = fk7.m3566a(dc9.class);
        try {
            r99VarM3568c2 = fk7.m3568c(dc9.class);
        } catch (Throwable unused2) {
            r99VarM3568c2 = null;
        }
        f28557b = new i90("ResponseBodySaved", new n99(p91VarM3566a2, r99VarM3568c2));
        f28558c = new rp8(new u42((byte) 6));
        byte b = 24;
        f28559d = new oa1("SaveBody", new mj1(b), new xp1(b));
        int i = pa2.f26995p;
        p91 p91VarM3566a3 = fk7.m3566a(pa1.class);
        try {
            d74 d74Var = d74.f5629c;
            p91 p91VarM3566a4 = fk7.m3566a(oa1.class);
            fk7.f9542a.getClass();
            p99 p99Var = new p99(p91VarM3566a4);
            fk7.m3567b(p99Var, fk7.m3568c(Object.class));
            List list = Collections.EMPTY_LIST;
            list.getClass();
            r99VarM3569d = fk7.m3569d(pa1.class, fy5.m3799I(new r99(p99Var, list, 0)));
        } catch (Throwable unused3) {
        }
        new i90("DoubleReceivePlugin", new n99(p91VarM3566a3, r99VarM3569d));
    }
}
