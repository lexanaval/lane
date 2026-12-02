package p000;

import java.time.DateTimeException;
import java.time.LocalDate;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fs4 {

    /* JADX INFO: renamed from: a */
    public static final long f9915a = LocalDate.MIN.toEpochDay();

    /* JADX INFO: renamed from: b */
    public static final long f9916b = LocalDate.MAX.toEpochDay();

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f9917c = 0;

    /* JADX INFO: renamed from: a */
    public static final bs4 m3648a(bs4 bs4Var, long j, ry1 ry1Var) {
        LocalDate localDatePlusMonths;
        LocalDate localDate = bs4Var.f3198i;
        ry1Var.getClass();
        try {
            if (ry1Var instanceof ty1) {
                long jAddExact = Math.addExact(localDate.toEpochDay(), Math.multiplyExact(j, ((ty1) ry1Var).f34848d));
                long j2 = f9915a;
                if (jAddExact > f9916b || j2 > jAddExact) {
                    throw new DateTimeException("The resulting day " + jAddExact + " is out of supported LocalDate range.");
                }
                localDatePlusMonths = LocalDate.ofEpochDay(jAddExact);
                localDatePlusMonths.getClass();
            } else {
                if (!(ry1Var instanceof vy1)) {
                    throw new sf1();
                }
                localDatePlusMonths = localDate.plusMonths(Math.multiplyExact(j, ((vy1) ry1Var).f37809d));
            }
            return new bs4(localDatePlusMonths);
        } catch (Exception e) {
            if (!(e instanceof DateTimeException) && !(e instanceof ArithmeticException)) {
                throw e;
            }
            throw new sf1("The result of adding " + j + " of " + ry1Var + " to " + bs4Var + " is out of LocalDate range.", e);
        }
    }
}
