package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ws6 {

    /* JADX INFO: renamed from: a */
    public final qs6 f39199a;

    /* JADX INFO: renamed from: b */
    public final y95 f39200b;

    public ws6(qs6 qs6Var, String str) throws ri0 {
        y95 y95VarM10284n;
        qs6Var.getClass();
        str.getClass();
        tf1 tf1Var = new tf1(str);
        tf1Var.m10280f();
        if (tf1Var.f33880j >= str.length()) {
            y95VarM10284n = ss6.f32812e;
        } else {
            y95VarM10284n = tf1Var.m10284n();
            while (true) {
                tf1Var.m10280f();
                Character chM10289t = tf1Var.m10289t();
                boolean z = false;
                if (chM10289t == null || chM10289t.charValue() != 'o') {
                    break;
                }
                tf1Var.m10278d();
                if (tf1Var.m10278d() == 'r') {
                    z = true;
                }
                tf1Var.m10276b(z);
                y95VarM10284n = new us6(y95VarM10284n, tf1Var.m10284n());
            }
            tf1Var.m10280f();
            tf1Var.m10276b(tf1Var.f33880j >= ((String) tf1Var.f33881k).length());
        }
        y95 y95VarMo9415Q = y95VarM10284n.mo9415Q();
        this.f39199a = qs6Var;
        this.f39200b = y95VarMo9415Q;
    }
}
