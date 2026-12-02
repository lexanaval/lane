package p000;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eg7 {

    /* JADX INFO: renamed from: a */
    public final String f7653a;

    /* JADX INFO: renamed from: b */
    public final long f7654b;

    /* JADX INFO: renamed from: c */
    public final Set f7655c;

    public eg7(String str, long j, Set set) {
        str.getClass();
        this.f7653a = str;
        this.f7654b = j;
        this.f7655c = set;
    }

    /* JADX INFO: renamed from: a */
    public static eg7 m2894a(eg7 eg7Var, LinkedHashSet linkedHashSet) {
        String str = eg7Var.f7653a;
        long j = eg7Var.f7654b;
        str.getClass();
        return new eg7(str, j, linkedHashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eg7)) {
            return false;
        }
        eg7 eg7Var = (eg7) obj;
        return z14.m12812k(this.f7653a, eg7Var.f7653a) && this.f7654b == eg7Var.f7654b && this.f7655c.equals(eg7Var.f7655c);
    }

    public final int hashCode() {
        return this.f7655c.hashCode() + tc5.m10161d(this.f7653a.hashCode() * 31, 31, this.f7654b);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f7654b, "Entry(sessionKey=", this.f7653a, ", revision=");
        sbM10177t.append(", items=");
        sbM10177t.append(this.f7655c);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
