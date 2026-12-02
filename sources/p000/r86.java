package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r86 {

    /* JADX INFO: renamed from: c */
    public static final byte f30129c;

    /* JADX INFO: renamed from: d */
    public static final r86 f30130d;

    /* JADX INFO: renamed from: e */
    public static final List f30131e;

    /* JADX INFO: renamed from: a */
    public final String f30132a;

    /* JADX INFO: renamed from: b */
    public final s86 f30133b;

    static {
        List list = s86.f31793b;
        f30129c = (byte) 8;
        r86 r86Var = new r86("Flat", new s86());
        f30130d = r86Var;
        Float fValueOf = Float.valueOf(6.0f);
        Float fValueOf2 = Float.valueOf(4.0f);
        Float fValueOf3 = Float.valueOf(2.0f);
        Float fValueOf4 = Float.valueOf(0.0f);
        r86 r86Var2 = new r86("Bass Boost", new s86(zl5.m13005E(fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf4, fValueOf4)));
        Float fValueOf5 = Float.valueOf(-1.0f);
        Float fValueOf6 = Float.valueOf(1.0f);
        Float fValueOf7 = Float.valueOf(3.0f);
        f30131e = zl5.m13005E(r86Var, r86Var2, new r86("Pop", new s86(zl5.m13005E(fValueOf5, fValueOf6, fValueOf7, fValueOf3, fValueOf4, fValueOf5))), new r86("Rock", new s86(zl5.m13005E(fValueOf2, fValueOf3, Float.valueOf(-2.0f), fValueOf5, fValueOf3, fValueOf2))), new r86("Acoustic", new s86(zl5.m13005E(fValueOf7, fValueOf3, fValueOf6, fValueOf6, fValueOf3, fValueOf7))));
    }

    public r86(String str, s86 s86Var) {
        str.getClass();
        s86Var.getClass();
        this.f30132a = str;
        this.f30133b = s86Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r86)) {
            return false;
        }
        r86 r86Var = (r86) obj;
        return z14.m12812k(this.f30132a, r86Var.f30132a) && z14.m12812k(this.f30133b, r86Var.f30133b);
    }

    public final int hashCode() {
        return this.f30133b.f31794a.hashCode() + (this.f30132a.hashCode() * 31);
    }

    public final String toString() {
        return "PlaybackEqualizerPreset(name=" + this.f30132a + ", settings=" + this.f30133b + ")";
    }
}
