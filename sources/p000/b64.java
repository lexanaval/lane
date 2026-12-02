package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b64 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final b64 f2173a = new b64();

    /* JADX INFO: renamed from: b */
    public static final i48 f2174b = sd5.m9750w("kotlinx.serialization.json.JsonPrimitive", p37.f26756l, new g48[0]);

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        s44 s44VarM11965l = C0863x8.m11965l(rz1Var);
        b54 b54VarMo9582l = s44VarM11965l.mo9582l();
        if (b54VarMo9582l instanceof y54) {
            return (y54) b54VarMo9582l;
        }
        throw new u44(z14.m12823w(-1, "Unexpected JSON element, expected JsonPrimitive, had " + fk7.m3566a(b54VarMo9582l.getClass()), null, null, s44VarM11965l.mo9581d().f7101a.f20842k ? z14.m12795I(b54VarMo9582l.toString(), -1).toString() : null));
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        y54 y54Var = (y54) obj;
        y54Var.getClass();
        C0863x8.m11966m(eo2Var);
        if (y54Var instanceof r54) {
            eo2Var.mo152g(s54.f31616a, r54.INSTANCE);
        } else {
            eo2Var.mo152g(p54.f26842a, (o54) y54Var);
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f2174b;
    }
}
