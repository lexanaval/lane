package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r03 {

    /* JADX INFO: renamed from: c */
    public static final ep1 f29672c = new ep1(ko3.f18360p, (byte) 1);

    /* JADX INFO: renamed from: a */
    public final oa1 f29673a;

    /* JADX INFO: renamed from: b */
    public final q41 f29674b;

    public r03(oa1 oa1Var) {
        this.f29673a = oa1Var;
        ge3 ge3Var = n92.f23445a;
        ep1 ep1Var = f29672c;
        ep1Var.getClass();
        this.f29674b = iz1.m5358e(x11.m11770E(ep1Var, ge3Var).mo88J(tn2.f34412i).mo88J(new co8(null)));
    }

    /* JADX INFO: renamed from: a */
    public final da9 m9122a(aa9 aa9Var, C0356jl c0356jl, y73 y73Var, l03 l03Var) {
        k03 k03Var = aa9Var.f440a;
        if (!(k03Var instanceof q03)) {
            return null;
        }
        ox5 ox5VarM2819m = e72.m2819m(kf2.m6243w(((q03) k03Var).f28184n, aa9Var.f441b, aa9Var.f442c), aa9Var, this.f29673a, c0356jl, l03Var);
        List list = (List) ox5VarM2819m.f26456i;
        Object obj = ox5VarM2819m.f26457j;
        if (list == null) {
            return new ca9(obj, true);
        }
        y70 y70Var = new y70(list, obj, aa9Var, this.f29673a, y73Var, c0356jl);
        e65.m2776G(this.f29674b, null, cp1.f4897l, new C0045b4(y70Var, null, (byte) 18), 1);
        return new ba9(y70Var);
    }
}
