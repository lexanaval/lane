package p000;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48(with = ns4.class)
public final class js4 implements Comparable<js4>, Serializable {
    public static final hs4 Companion = new hs4();

    /* JADX INFO: renamed from: i */
    public final LocalDateTime f16736i;

    static {
        LocalDateTime localDateTime = LocalDateTime.MIN;
        localDateTime.getClass();
        new js4(localDateTime);
        LocalDateTime localDateTime2 = LocalDateTime.MAX;
        localDateTime2.getClass();
        new js4(localDateTime2);
    }

    public js4(bs4 bs4Var, us4 us4Var) {
        LocalDateTime localDateTimeOf = LocalDateTime.of(bs4Var.f3198i, us4Var.f36077i);
        localDateTimeOf.getClass();
        this.f16736i = localDateTimeOf;
    }

    /* JADX INFO: renamed from: a */
    public final bs4 m5841a() {
        LocalDate localDate = this.f16736i.toLocalDate();
        localDate.getClass();
        return new bs4(localDate);
    }

    @Override // java.lang.Comparable
    public final int compareTo(js4 js4Var) {
        js4 js4Var2 = js4Var;
        js4Var2.getClass();
        return this.f16736i.compareTo((ChronoLocalDateTime<?>) js4Var2.f16736i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof js4) {
            return z14.m12812k(this.f16736i, ((js4) obj).f16736i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f16736i.hashCode();
    }

    public final String toString() {
        String string = this.f16736i.toString();
        string.getClass();
        return string;
    }

    public js4(LocalDateTime localDateTime) {
        localDateTime.getClass();
        this.f16736i = localDateTime;
    }
}
