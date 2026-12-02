package p000;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v80 {

    /* JADX INFO: renamed from: a */
    public final hy5 f36736a;

    /* JADX INFO: renamed from: b */
    public double f36737b;

    /* JADX INFO: renamed from: c */
    public final float[] f36738c;

    /* JADX INFO: renamed from: d */
    public final float[] f36739d;

    /* JADX INFO: renamed from: e */
    public float[] f36740e;

    /* JADX INFO: renamed from: f */
    public List f36741f;

    /* JADX INFO: renamed from: g */
    public double f36742g;

    /* JADX INFO: renamed from: h */
    public double f36743h;

    public v80(List list) {
        list.getClass();
        this.f36736a = new hy5(0);
        float[] fArrM10913x = v15.m10913x(list);
        this.f36738c = fArrM10913x;
        this.f36739d = Arrays.copyOf(fArrM10913x, 12);
        this.f36740e = Arrays.copyOf(fArrM10913x, 12);
        this.f36741f = list;
        this.f36742g = 1.0d;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10975a() {
        return this.f36742g < 1.0d || this.f36743h < 1.0d;
    }
}
