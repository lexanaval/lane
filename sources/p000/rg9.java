package p000;

import java.io.Serializable;
import java.time.ZoneOffset;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48(with = ah9.class)
public final class rg9 implements Serializable {
    public static final qg9 Companion = new qg9();

    /* JADX INFO: renamed from: j */
    public static final rg9 f30461j;

    /* JADX INFO: renamed from: i */
    public final ZoneOffset f30462i;

    static {
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        zoneOffset.getClass();
        f30461j = new rg9(zoneOffset);
    }

    public rg9(ZoneOffset zoneOffset) {
        zoneOffset.getClass();
        this.f30462i = zoneOffset;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rg9) {
            return z14.m12812k(this.f30462i, ((rg9) obj).f30462i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f30462i.hashCode();
    }

    public final String toString() {
        String string = this.f30462i.toString();
        string.getClass();
        return string;
    }
}
