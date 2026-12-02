package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iq6 {

    /* JADX INFO: renamed from: a */
    public final List f15033a;

    /* JADX INFO: renamed from: b */
    public final int f15034b;

    /* JADX INFO: renamed from: c */
    public final int f15035c;

    /* JADX INFO: renamed from: d */
    public final int f15036d;

    /* JADX INFO: renamed from: e */
    public final boolean f15037e;

    /* JADX INFO: renamed from: f */
    public final float f15038f;

    /* JADX INFO: renamed from: g */
    public final float f15039g;

    public iq6(List list, int i, int i2, int i3, boolean z, float f, float f2) {
        this.f15033a = list;
        this.f15034b = i;
        this.f15035c = i2;
        this.f15036d = i3;
        this.f15037e = z;
        this.f15038f = f;
        this.f15039g = f2;
    }

    /* JADX INFO: renamed from: a */
    public final void m5240a(yi4 yi4Var, float f) {
        float fM7751j = nv4.m7751j(f, 0.0f, 1.0f);
        if (fM7751j == 0.0f) {
            d65 d65Var = yi4.f41911y;
            yi4Var.m12648l(0, 0);
            return;
        }
        boolean z = this.f15037e;
        int i = this.f15036d;
        List list = this.f15033a;
        if (fM7751j == 1.0f) {
            int size = (list.size() + i) - (!z ? 1 : 0);
            d65 d65Var2 = yi4.f41911y;
            yi4Var.m12648l(size, 0);
            return;
        }
        float f2 = fM7751j * this.f15038f;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                zl5.m13018R();
                throw null;
            }
            float fIntValue = ((Number) obj).intValue() + this.f15034b;
            if (f2 < fIntValue) {
                yi4Var.m12648l(i2, j15.m5435C(f2));
                return;
            } else {
                f2 -= fIntValue;
                i2 = i3;
            }
        }
        int i4 = this.f15035c;
        int i5 = (int) (f2 / i4);
        if (!z) {
            i--;
        }
        int iM7752k = nv4.m7752k(i5, 0, i);
        int size2 = list.size() + iM7752k;
        int iM5435C = j15.m5435C(f2 - (iM7752k * i4));
        yi4Var.m12648l(size2, iM5435C >= 0 ? iM5435C : 0);
    }
}
