package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class b70 {
    public static final a70 Companion = new a70();

    /* JADX INFO: renamed from: h */
    public static final kf4[] f2191h = {null, null, null, o99.m7840K(hj4.f12910j, new u50(1)), null, null, null};

    /* JADX INFO: renamed from: a */
    public final float[] f2192a;

    /* JADX INFO: renamed from: b */
    public final float[] f2193b;

    /* JADX INFO: renamed from: c */
    public final float[] f2194c;

    /* JADX INFO: renamed from: d */
    public final List f2195d;

    /* JADX INFO: renamed from: e */
    public final double f2196e;

    /* JADX INFO: renamed from: f */
    public final double f2197f;

    /* JADX INFO: renamed from: g */
    public final double[] f2198g;

    public /* synthetic */ b70(int i, float[] fArr, float[] fArr2, float[] fArr3, List list, double d, double d2, double[] dArr) {
        if (63 != (i & 63)) {
            s85.m9651F(i, 63, z60.f42956a.mo24e());
            throw null;
        }
        this.f2192a = fArr;
        this.f2193b = fArr2;
        this.f2194c = fArr3;
        this.f2195d = list;
        this.f2196e = d;
        this.f2197f = d2;
        if ((i & 64) == 0) {
            this.f2198g = new double[0];
        } else {
            this.f2198g = dArr;
        }
    }

    public b70(float[] fArr, float[] fArr2, float[] fArr3, List list, double d, double d2, double[] dArr) {
        fArr3.getClass();
        list.getClass();
        dArr.getClass();
        this.f2192a = fArr;
        this.f2193b = fArr2;
        this.f2194c = fArr3;
        this.f2195d = list;
        this.f2196e = d;
        this.f2197f = d2;
        this.f2198g = dArr;
    }
}
