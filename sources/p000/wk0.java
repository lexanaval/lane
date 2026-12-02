package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class wk0 {
    public static final vk0 Companion = new vk0();

    /* JADX INFO: renamed from: e */
    public static final kf4[] f38854e = {null, null, null, o99.m7840K(hj4.f12910j, new u50((byte) 22))};

    /* JADX INFO: renamed from: a */
    public final String f38855a;

    /* JADX INFO: renamed from: b */
    public final double f38856b;

    /* JADX INFO: renamed from: c */
    public final double f38857c;

    /* JADX INFO: renamed from: d */
    public final List f38858d;

    public /* synthetic */ wk0(int i, String str, double d, double d2, List list) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, uk0.f35806a.mo24e());
            throw null;
        }
        this.f38855a = str;
        this.f38856b = d;
        this.f38857c = d2;
        this.f38858d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wk0)) {
            return false;
        }
        wk0 wk0Var = (wk0) obj;
        return z14.m12812k(this.f38855a, wk0Var.f38855a) && Double.compare(this.f38856b, wk0Var.f38856b) == 0 && Double.compare(this.f38857c, wk0Var.f38857c) == 0 && z14.m12812k(this.f38858d, wk0Var.f38858d);
    }

    public final int hashCode() {
        return this.f38858d.hashCode() + ((Double.hashCode(this.f38857c) + ((Double.hashCode(this.f38856b) + (this.f38855a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "BadgeCamera(projection=" + this.f38855a + ", verticalFovDegrees=" + this.f38856b + ", distance=" + this.f38857c + ", target=" + this.f38858d + ")";
    }
}
