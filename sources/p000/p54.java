package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p54 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final p54 f26842a = new p54();

    /* JADX INFO: renamed from: b */
    public static final r37 f26843b = sd5.m9742o("kotlinx.serialization.json.JsonLiteral");

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        s44 s44VarM11965l = C0863x8.m11965l(rz1Var);
        b54 b54VarMo9582l = s44VarM11965l.mo9582l();
        if (b54VarMo9582l instanceof o54) {
            return (o54) b54VarMo9582l;
        }
        throw new u44(z14.m12823w(-1, "Unexpected JSON element, expected JsonLiteral, had " + fk7.m3566a(b54VarMo9582l.getClass()), null, null, s44VarM11965l.mo9581d().f7101a.f20842k ? z14.m12795I(b54VarMo9582l.toString(), -1).toString() : null));
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        Double dValueOf;
        o54 o54Var = (o54) obj;
        o54Var.getClass();
        String str = o54Var.f24848k;
        C0863x8.m11966m(eo2Var);
        if (o54Var.f24846i) {
            eo2Var.mo138F(str);
            return;
        }
        g48 g48Var = o54Var.f24847j;
        if (g48Var != null) {
            eo2Var.mo158m(g48Var).mo138F(str);
            return;
        }
        Long lM10764b0 = ul8.m10764b0(str);
        if (lM10764b0 != null) {
            eo2Var.mo135C(lM10764b0.longValue());
            return;
        }
        ua9 ua9VarM6939C = lq4.m6939C(str);
        if (ua9VarM6939C != null) {
            eo2Var.mo158m(ya9.f41620b).mo135C(ua9VarM6939C.f35363i);
            return;
        }
        Boolean bool = null;
        try {
            dValueOf = tl8.m10337L(str) ? Double.valueOf(Double.parseDouble(str)) : null;
        } catch (NumberFormatException unused) {
        }
        if (dValueOf != null) {
            eo2Var.mo153h(dValueOf.doubleValue());
            return;
        }
        if (str.equals("true")) {
            bool = Boolean.TRUE;
        } else if (str.equals("false")) {
            bool = Boolean.FALSE;
        }
        if (bool != null) {
            eo2Var.mo157l(bool.booleanValue());
        } else {
            eo2Var.mo138F(str);
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f26843b;
    }
}
