package p000;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class en9 extends dn9 {

    /* JADX INFO: renamed from: x */
    public static final jn9 f8050x = jn9.m5773c(null, WindowInsets.CONSUMED);

    public en9(jn9 jn9Var, WindowInsets windowInsets) {
        super(jn9Var, windowInsets);
    }

    @Override // p000.cn9, p000.ym9, p000.gn9
    /* JADX INFO: renamed from: i */
    public nz3 mo1826i(int i) {
        return nz3.m7782c(this.f42074c.getInsets(in9.m5227a(i)));
    }

    @Override // p000.cn9, p000.ym9, p000.gn9
    /* JADX INFO: renamed from: j */
    public nz3 mo1827j(int i) {
        return nz3.m7782c(this.f42074c.getInsetsIgnoringVisibility(in9.m5227a(i)));
    }

    @Override // p000.cn9, p000.ym9, p000.gn9
    /* JADX INFO: renamed from: u */
    public boolean mo1828u(int i) {
        return this.f42074c.isVisible(in9.m5227a(i));
    }

    public en9(jn9 jn9Var, en9 en9Var) {
        super(jn9Var, en9Var);
    }

    @Override // p000.ym9, p000.gn9
    /* JADX INFO: renamed from: p */
    public void mo3038p(View view) {
    }
}
