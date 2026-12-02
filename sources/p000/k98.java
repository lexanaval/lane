package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k98 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0181et f17508a;

    /* JADX INFO: renamed from: b */
    public final List f17509b;

    /* JADX INFO: renamed from: c */
    public final List f17510c;

    /* JADX INFO: renamed from: d */
    public final float f17511d;

    /* JADX INFO: renamed from: e */
    public final C0585pr f17512e = l14.m6454a(0.0f);

    /* JADX INFO: renamed from: f */
    public final float[] f17513f = l15.m6480a();

    /* JADX INFO: renamed from: g */
    public final p01 f17514g;

    /* JADX INFO: renamed from: h */
    public final C0617qm f17515h;

    public k98(InterfaceC0181et interfaceC0181et, List list, List list2, float f) {
        this.f17508a = interfaceC0181et;
        this.f17509b = list;
        this.f17510c = list2;
        this.f17511d = f;
        long jFloatToRawIntBits = ((long) Float.floatToRawIntBits((-f) / 2.0f)) << 32;
        this.f17514g = new p01(o99.m7855a(jFloatToRawIntBits, jFloatToRawIntBits ^ (-9223372034707292160L), list, list2, 0));
        this.f17515h = zl5.m13028g();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k98.class != obj.getClass()) {
            return false;
        }
        k98 k98Var = (k98) obj;
        return this.f17508a.equals(k98Var.f17508a) && this.f17509b.equals(k98Var.f17509b) && this.f17510c.equals(k98Var.f17510c) && this.f17511d == k98Var.f17511d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f17511d) + wv8.m11682a(wv8.m11682a(((((this.f17508a.hashCode() * 31) + 6) * 31) + 1097859072) * 31, 31, this.f17509b), 31, this.f17510c);
    }
}
