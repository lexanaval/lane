package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f54 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final f54 f8843a = new f54();

    /* JADX INFO: renamed from: b */
    public static final i48 f8844b = sd5.m9749v("kotlinx.serialization.json.JsonElement", xt6.f40878e, new g48[0], new q24((byte) 6));

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        return C0863x8.m11965l(rz1Var).mo9582l();
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        b54 b54Var = (b54) obj;
        b54Var.getClass();
        C0863x8.m11966m(eo2Var);
        if (b54Var instanceof y54) {
            eo2Var.mo152g(b64.f2173a, b54Var);
            return;
        }
        if (b54Var instanceof u54) {
            eo2Var.mo152g(w54.f38233a, b54Var);
        } else if (b54Var instanceof g44) {
            eo2Var.mo152g(i44.f13741a, b54Var);
        } else {
            fr2.m3615n();
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f8844b;
    }
}
