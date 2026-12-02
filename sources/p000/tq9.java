package p000;

import java.io.Serializable;
import java.time.DateTimeException;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48(with = cr9.class)
public final class tq9 implements Comparable<tq9>, Serializable {
    public static final sq9 Companion = new sq9();

    /* JADX INFO: renamed from: i */
    public final YearMonth f34549i;

    public tq9(int i, int i2) {
        try {
            YearMonth yearMonthOf = YearMonth.of(i, i2);
            yearMonthOf.getClass();
            this.f34549i = yearMonthOf;
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(tq9 tq9Var) {
        tq9 tq9Var2 = tq9Var;
        tq9Var2.getClass();
        return this.f34549i.compareTo(tq9Var2.f34549i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tq9) {
            return z14.m12812k(this.f34549i, ((tq9) obj).f34549i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f34549i.hashCode();
    }

    public final String toString() {
        String str = ((DateTimeFormatter) br9.f3188a.getValue()).format(this.f34549i);
        str.getClass();
        return str;
    }

    public tq9(YearMonth yearMonth) {
        yearMonth.getClass();
        this.f34549i = yearMonth;
    }
}
