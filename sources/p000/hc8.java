package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hc8 implements ej1, Iterable, s64 {

    /* JADX INFO: renamed from: i */
    public final gc8 f12540i;

    /* JADX INFO: renamed from: j */
    public final int f12541j;

    /* JADX INFO: renamed from: k */
    public final int f12542k;

    public hc8(gc8 gc8Var, int i, int i2) {
        this.f12540i = gc8Var;
        this.f12541j = i;
        this.f12542k = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hc8)) {
            return false;
        }
        hc8 hc8Var = (hc8) obj;
        return hc8Var.f12541j == this.f12541j && hc8Var.f12542k == this.f12542k && hc8Var.f12540i == this.f12540i;
    }

    public final int hashCode() {
        return (this.f12540i.hashCode() * 31) + this.f12541j;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        gc8 gc8Var = this.f12540i;
        if (gc8Var.f10869p != this.f12542k) {
            ic8.m4973e();
        }
        int i = this.f12541j;
        gc8Var.m4017i(i);
        return new td3(gc8Var, i + 1, gc8Var.f10862i[(i * 5) + 3] + i);
    }
}
