package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vh4 {

    /* JADX INFO: renamed from: a */
    public final int f37089a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f37090b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ xh4 f37091c;

    public vh4(xh4 xh4Var, int i) {
        this.f37091c = xh4Var;
        this.f37089a = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m11031a(int i) {
        xh4 xh4Var = this.f37091c;
        d92 d92Var = xh4Var.f40300c;
        if (d92Var == null) {
            return;
        }
        this.f37090b.add(new rv6(d92Var, i, xh4Var.f40299b, null));
    }
}
