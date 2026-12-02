package p000;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l03 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18884i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ n03 f18885j;

    public /* synthetic */ l03(n03 n03Var, byte b) {
        this.f18884i = b;
        this.f18885j = n03Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        Typeface typefaceMo6539f;
        ca9 ca9Var;
        byte b = this.f18884i;
        n03 n03Var = this.f18885j;
        aa9 aa9Var = (aa9) obj;
        switch (b) {
            case 0:
                da9 da9VarM9122a = n03Var.f23078d.m9122a(aa9Var, n03Var.f23075a, new iq2((byte) 14), n03Var.f23080f);
                if (da9VarM9122a != null) {
                    return da9VarM9122a;
                }
                l56 l56Var = (l56) n03Var.f23079e.f16407j;
                k03 k03Var = aa9Var.f440a;
                int i = aa9Var.f442c;
                p13 p13Var = aa9Var.f441b;
                if (k03Var == null || (k03Var instanceof o02)) {
                    typefaceMo6539f = l56Var.mo6539f(p13Var, i);
                } else {
                    if (!(k03Var instanceof x93)) {
                        if (k03Var instanceof rr4) {
                            typefaceMo6539f = (Typeface) ((rr4) k03Var).f31055n.f30433j;
                        } else {
                            ca9Var = null;
                        }
                        if (ca9Var != null) {
                            return ca9Var;
                        }
                        fr2.m3619r("Could not load font");
                        return null;
                    }
                    typefaceMo6539f = l56Var.mo6540k((x93) k03Var, p13Var, i);
                }
                ca9Var = new ca9(typefaceMo6539f, true);
                if (ca9Var != null) {
                    return ca9Var;
                }
                fr2.m3619r("Could not load font");
                return null;
            default:
                return n03Var.m7393b(new aa9(null, aa9Var.f441b, aa9Var.f442c, aa9Var.f443d)).getValue();
        }
    }
}
