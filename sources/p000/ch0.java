package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ch0 {
    public static final bh0 Companion = new bh0();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f4272d;

    /* JADX INFO: renamed from: a */
    public final eh0 f4273a;

    /* JADX INFO: renamed from: b */
    public final List f4274b;

    /* JADX INFO: renamed from: c */
    public final float f4275c;

    static {
        u50 u50Var = new u50((byte) 15);
        hj4 hj4Var = hj4.f12910j;
        f4272d = new kf4[]{o99.m7840K(hj4Var, u50Var), o99.m7840K(hj4Var, new u50((byte) 16)), null};
    }

    public /* synthetic */ ch0(int i, eh0 eh0Var, List list, float f) {
        this.f4273a = (i & 1) == 0 ? eh0.f7669j : eh0Var;
        if ((i & 2) == 0) {
            this.f4274b = wn2.f38991i;
        } else {
            this.f4274b = list;
        }
        if ((i & 4) == 0) {
            this.f4275c = 135.0f;
        } else {
            this.f4275c = f;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ch0)) {
            return false;
        }
        ch0 ch0Var = (ch0) obj;
        return this.f4273a == ch0Var.f4273a && z14.m12812k(this.f4274b, ch0Var.f4274b) && Float.compare(this.f4275c, ch0Var.f4275c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4275c) + wv8.m11682a(this.f4273a.hashCode() * 31, 31, this.f4274b);
    }

    public final String toString() {
        return "AvatarFrame(kind=" + this.f4273a + ", colors=" + this.f4274b + ", angleDegrees=" + this.f4275c + ")";
    }

    public ch0(eh0 eh0Var, List list, float f) {
        list.getClass();
        this.f4273a = eh0Var;
        this.f4274b = list;
        this.f4275c = f;
    }

    public /* synthetic */ ch0(eh0 eh0Var, List list, int i) {
        this((i & 1) != 0 ? eh0.f7669j : eh0Var, (i & 2) != 0 ? wn2.f38991i : list, 135.0f);
    }
}
