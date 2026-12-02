package p000;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: renamed from: cr */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0106cr implements s15 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ak9 f4978a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ te4 f4979b;

    public C0106cr(ak9 ak9Var, te4 te4Var) {
        this.f4978a = ak9Var;
        this.f4979b = te4Var;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: a */
    public final int mo1675a(t14 t14Var, List list, int i) {
        ak9 ak9Var = this.f4978a;
        ViewGroup.LayoutParams layoutParams = ak9Var.getLayoutParams();
        layoutParams.getClass();
        ak9Var.measure(0, AbstractC0179er.m3143l(0, i, layoutParams.height));
        return ak9Var.getMeasuredWidth();
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, long j) {
        ak9 ak9Var = this.f4978a;
        int childCount = ak9Var.getChildCount();
        xn2 xn2Var = xn2.f40641i;
        if (childCount == 0) {
            return u15Var.mo7507T(nl1.m7605j(j), nl1.m7604i(j), xn2Var, new C0099cm((byte) 8));
        }
        if (nl1.m7605j(j) != 0) {
            ak9Var.getChildAt(0).setMinimumWidth(nl1.m7605j(j));
        }
        if (nl1.m7604i(j) != 0) {
            ak9Var.getChildAt(0).setMinimumHeight(nl1.m7604i(j));
        }
        int iM7605j = nl1.m7605j(j);
        int iM7603h = nl1.m7603h(j);
        ViewGroup.LayoutParams layoutParams = ak9Var.getLayoutParams();
        layoutParams.getClass();
        int iM3143l = AbstractC0179er.m3143l(iM7605j, iM7603h, layoutParams.width);
        int iM7604i = nl1.m7604i(j);
        int iM7602g = nl1.m7602g(j);
        ViewGroup.LayoutParams layoutParams2 = ak9Var.getLayoutParams();
        layoutParams2.getClass();
        ak9Var.measure(iM3143l, AbstractC0179er.m3143l(iM7604i, iM7602g, layoutParams2.height));
        return u15Var.mo7507T(ak9Var.getMeasuredWidth(), ak9Var.getMeasuredHeight(), xn2Var, new C0918yq(ak9Var, this.f4979b, (byte) 2));
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: f */
    public final int mo1676f(t14 t14Var, List list, int i) {
        ak9 ak9Var = this.f4978a;
        ViewGroup.LayoutParams layoutParams = ak9Var.getLayoutParams();
        layoutParams.getClass();
        ak9Var.measure(0, AbstractC0179er.m3143l(0, i, layoutParams.height));
        return ak9Var.getMeasuredWidth();
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: g */
    public final int mo1677g(t14 t14Var, List list, int i) {
        ak9 ak9Var = this.f4978a;
        ViewGroup.LayoutParams layoutParams = ak9Var.getLayoutParams();
        layoutParams.getClass();
        ak9Var.measure(AbstractC0179er.m3143l(0, i, layoutParams.width), 0);
        return ak9Var.getMeasuredHeight();
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: i */
    public final int mo1678i(t14 t14Var, List list, int i) {
        ak9 ak9Var = this.f4978a;
        ViewGroup.LayoutParams layoutParams = ak9Var.getLayoutParams();
        layoutParams.getClass();
        ak9Var.measure(AbstractC0179er.m3143l(0, i, layoutParams.width), 0);
        return ak9Var.getMeasuredHeight();
    }
}
