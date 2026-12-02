package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bv2 {

    /* JADX INFO: renamed from: a */
    public final b70 f3287a;

    /* JADX INFO: renamed from: b */
    public final b70 f3288b;

    /* JADX INFO: renamed from: c */
    public final b70 f3289c;

    /* JADX INFO: renamed from: d */
    public final b70 f3290d;

    static {
        a70 a70Var = b70.Companion;
    }

    public bv2(ArrayList arrayList) {
        b70 b70Var = (b70) xb1.m12060k0(arrayList);
        b70Var = b70Var == null ? k70.f17379a : b70Var;
        this.f3287a = b70Var;
        b70 b70VarM6755h = ld0.m6755h(b70Var, (b70) (1 < arrayList.size() ? arrayList.get(1) : b70Var));
        this.f3288b = b70VarM6755h;
        b70 b70VarM6755h2 = ld0.m6755h(b70VarM6755h, (b70) (2 < arrayList.size() ? arrayList.get(2) : b70VarM6755h));
        this.f3289c = b70VarM6755h2;
        this.f3290d = ld0.m6755h(b70VarM6755h2, m1326a(m1326a(b70VarM6755h, ld0.m6755h(b70VarM6755h, b70Var), 0.32f), b70VarM6755h2, 0.16f));
    }

    /* JADX INFO: renamed from: a */
    public static b70 m1326a(b70 b70Var, b70 b70Var2, float f) {
        if (f <= 0.0f) {
            return b70Var;
        }
        if (f >= 1.0f) {
            return b70Var2;
        }
        float[] fArr = new float[24];
        float[] fArr2 = new float[24];
        float[] fArr3 = new float[4];
        ld0.m6761n(b70Var.f2192a, b70Var2.f2192a, f, fArr);
        ld0.m6761n(b70Var.f2193b, b70Var2.f2193b, f, fArr2);
        ld0.m6761n(b70Var.f2194c, b70Var2.f2194c, f, fArr3);
        double d = b70Var.f2196e;
        double d2 = f;
        double d3 = ((b70Var2.f2196e - d) * d2) + d;
        double d4 = b70Var.f2197f;
        return new b70(fArr, fArr2, fArr3, wn2.f38991i, d3, ((b70Var2.f2197f - d4) * d2) + d4, new double[0]);
    }
}
