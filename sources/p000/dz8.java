package p000;

import java.time.ZoneId;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48(with = ez8.class)
public class dz8 {
    public static final cz8 Companion = new cz8();

    /* JADX INFO: renamed from: b */
    public static final hw2 f6955b;

    /* JADX INFO: renamed from: a */
    public final ZoneId f6956a;

    static {
        rg9.Companion.getClass();
        rg9 rg9Var = rg9.f30461j;
        ZoneId zoneIdOf = ZoneId.of("UTC");
        zoneIdOf.getClass();
        rg9Var.getClass();
        f6955b = new hw2(zoneIdOf);
    }

    public dz8(ZoneId zoneId) {
        this.f6956a = zoneId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof dz8) {
            return this.f6956a.equals(((dz8) obj).f6956a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6956a.hashCode();
    }

    public final String toString() {
        String string = this.f6956a.toString();
        string.getClass();
        return string;
    }
}
