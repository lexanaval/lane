package p000;

import java.io.Serializable;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.Month;
import java.time.chrono.ChronoLocalDate;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48(with = gs4.class)
public final class bs4 implements Comparable<bs4>, Serializable {
    public static final zr4 Companion = new zr4();

    /* JADX INFO: renamed from: i */
    public final LocalDate f3198i;

    static {
        LocalDate localDate = LocalDate.MIN;
        localDate.getClass();
        new bs4(localDate);
        LocalDate localDate2 = LocalDate.MAX;
        localDate2.getClass();
        new bs4(localDate2);
    }

    public bs4(int i, int i2, int i3) {
        try {
            LocalDate localDateOf = LocalDate.of(i, i2, i3);
            localDateOf.getClass();
            this.f3198i = localDateOf;
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final wb5 m1316a() {
        Month month = this.f3198i.getMonth();
        month.getClass();
        return (wb5) wb5.f38469j.get(month.getValue() - 1);
    }

    @Override // java.lang.Comparable
    public final int compareTo(bs4 bs4Var) {
        bs4 bs4Var2 = bs4Var;
        bs4Var2.getClass();
        return this.f3198i.compareTo((ChronoLocalDate) bs4Var2.f3198i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bs4) {
            return z14.m12812k(this.f3198i, ((bs4) obj).f3198i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3198i.hashCode();
    }

    public final String toString() {
        String string = this.f3198i.toString();
        string.getClass();
        return string;
    }

    public bs4(LocalDate localDate) {
        localDate.getClass();
        this.f3198i = localDate;
    }
}
