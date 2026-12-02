package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v54 implements g48 {

    /* JADX INFO: renamed from: b */
    public static final v54 f36617b = new v54();

    /* JADX INFO: renamed from: c */
    public static final String f36618c = "kotlinx.serialization.json.JsonObject";

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ re3 f36619a;

    public v54() {
        hl8 hl8Var = hl8.f12990a;
        f54 f54Var = f54.f8843a;
        g48 g48VarMo24e = hl8Var.mo24e();
        g48 g48VarMo24e2 = f54Var.mo24e();
        g48VarMo24e.getClass();
        g48VarMo24e2.getClass();
        this.f36619a = new re3("kotlin.collections.LinkedHashMap", g48VarMo24e, g48VarMo24e2);
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: a */
    public final String mo3220a() {
        return f36618c;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: c */
    public final boolean mo3925c() {
        return false;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: d */
    public final int mo3926d(String str) {
        str.getClass();
        return this.f36619a.mo3926d(str);
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: e */
    public final yy4 mo536e() {
        return wl8.f38941f;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: f */
    public final int mo3927f() {
        return 2;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: g */
    public final String mo3928g(int i) {
        return String.valueOf(i);
    }

    @Override // p000.g48
    public final List getAnnotations() {
        return wn2.f38991i;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: h */
    public final boolean mo3929h() {
        return false;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: i */
    public final List mo3930i(int i) {
        this.f36619a.mo3930i(i);
        return wn2.f38991i;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: j */
    public final g48 mo537j(int i) {
        return this.f36619a.mo537j(i);
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: k */
    public final boolean mo3931k(int i) {
        this.f36619a.mo3931k(i);
        return false;
    }
}
