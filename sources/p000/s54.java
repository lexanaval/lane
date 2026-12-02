package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s54 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final s54 f31616a = new s54();

    /* JADX INFO: renamed from: b */
    public static final i48 f31617b = sd5.m9750w("kotlinx.serialization.json.JsonNull", k48.f17304d, new g48[0]);

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        C0863x8.m11965l(rz1Var);
        if (rz1Var.mo2677w()) {
            throw new u44(z14.m12823w(-1, "Expected 'null' literal", null, null, null));
        }
        return r54.INSTANCE;
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ((r54) obj).getClass();
        C0863x8.m11966m(eo2Var);
        eo2Var.mo150e();
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f31617b;
    }
}
