package p000;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class cn9 extends bn9 {

    /* JADX INFO: renamed from: w */
    public static final jn9 f4679w = jn9.m5773c(null, WindowInsets.CONSUMED);

    public cn9(jn9 jn9Var, WindowInsets windowInsets) {
        super(jn9Var, windowInsets);
    }

    @Override // p000.ym9, p000.gn9
    /* JADX INFO: renamed from: i */
    public nz3 mo1826i(int i) {
        return nz3.m7782c(this.f42074c.getInsets(hn9.m4627a(i)));
    }

    @Override // p000.ym9, p000.gn9
    /* JADX INFO: renamed from: j */
    public nz3 mo1827j(int i) {
        return nz3.m7782c(this.f42074c.getInsetsIgnoringVisibility(hn9.m4627a(i)));
    }

    @Override // p000.ym9, p000.gn9
    /* JADX INFO: renamed from: u */
    public boolean mo1828u(int i) {
        return this.f42074c.isVisible(hn9.m4627a(i));
    }

    public cn9(jn9 jn9Var, cn9 cn9Var) {
        super(jn9Var, cn9Var);
    }

    @Override // p000.ym9, p000.gn9
    /* JADX INFO: renamed from: d */
    public final void mo1825d(View view) {
    }
}
