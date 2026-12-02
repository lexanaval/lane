package p000;

import java.io.Serializable;
import java.time.DateTimeException;
import java.time.LocalTime;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48(with = ys4.class)
public final class us4 implements Comparable<us4>, Serializable {
    public static final ts4 Companion = new ts4();

    /* JADX INFO: renamed from: i */
    public final LocalTime f36077i;

    static {
        LocalTime localTime = LocalTime.MIN;
        localTime.getClass();
        new us4(localTime);
        LocalTime localTime2 = LocalTime.MAX;
        localTime2.getClass();
        new us4(localTime2);
    }

    public us4(int i, int i2, int i3, int i4) {
        try {
            LocalTime localTimeOf = LocalTime.of(i, i2, i3, i4);
            localTimeOf.getClass();
            this.f36077i = localTimeOf;
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(us4 us4Var) {
        us4 us4Var2 = us4Var;
        us4Var2.getClass();
        return this.f36077i.compareTo(us4Var2.f36077i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof us4) {
            return z14.m12812k(this.f36077i, ((us4) obj).f36077i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f36077i.hashCode();
    }

    public final String toString() {
        String string = this.f36077i.toString();
        string.getClass();
        return string;
    }

    public us4(LocalTime localTime) {
        localTime.getClass();
        this.f36077i = localTime;
    }
}
