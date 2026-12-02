package p000;

import java.time.DayOfWeek;
import java.time.LocalDate;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zw3 implements uq9, ux1, tn1 {

    /* JADX INFO: renamed from: a */
    public final ex3 f44009a;

    /* JADX INFO: renamed from: b */
    public Integer f44010b;

    /* JADX INFO: renamed from: c */
    public Integer f44011c;

    /* JADX INFO: renamed from: d */
    public Integer f44012d;

    public zw3(ex3 ex3Var, Integer num, Integer num2, Integer num3) {
        this.f44009a = ex3Var;
        this.f44010b = num;
        this.f44011c = num2;
        this.f44012d = num3;
    }

    @Override // p000.tn1
    /* JADX INFO: renamed from: a */
    public final Object mo673a() {
        ex3 ex3Var = this.f44009a;
        return new zw3(new ex3(ex3Var.f8525a, ex3Var.f8526b), this.f44010b, this.f44011c, this.f44012d);
    }

    /* JADX INFO: renamed from: b */
    public final bs4 m13147b() {
        bs4 bs4Var;
        ex3 ex3Var = this.f44009a;
        Integer num = ex3Var.f8525a;
        ar9.m578a(num, "year");
        int iIntValue = num.intValue();
        Integer num2 = this.f44012d;
        if (num2 == null) {
            Integer num3 = ex3Var.f8526b;
            ar9.m578a(num3, "monthNumber");
            int iIntValue2 = num3.intValue();
            Integer num4 = this.f44010b;
            ar9.m578a(num4, "day");
            bs4Var = new bs4(iIntValue, iIntValue2, num4.intValue());
        } else {
            bs4 bs4Var2 = new bs4(iIntValue, 1, 1);
            int iIntValue3 = num2.intValue() - 1;
            yy1.Companion.getClass();
            ty1 ty1Var = yy1.f42520a;
            ty1Var.getClass();
            bs4 bs4VarM3648a = fs4.m3648a(bs4Var2, iIntValue3, ty1Var);
            LocalDate localDate = bs4VarM3648a.f3198i;
            if (localDate.getYear() != iIntValue) {
                throw new jy1("Can not create a LocalDate from the given input: the day of year is " + num2 + ", which is not a valid day of year for the year " + iIntValue);
            }
            if (ex3Var.f8526b != null) {
                wb5 wb5VarM1316a = bs4VarM3648a.m1316a();
                wb5VarM1316a.getClass();
                int iOrdinal = wb5VarM1316a.ordinal() + 1;
                Integer num5 = ex3Var.f8526b;
                if (num5 == null || iOrdinal != num5.intValue()) {
                    StringBuilder sb = new StringBuilder("Can not create a LocalDate from the given input: the day of year is ");
                    sb.append(num2);
                    sb.append(", which is ");
                    sb.append(bs4VarM3648a.m1316a());
                    Integer num6 = ex3Var.f8526b;
                    sb.append(", but ");
                    sb.append(num6);
                    sb.append(" was specified as the month number");
                    throw new jy1(sb.toString());
                }
            }
            if (this.f44010b != null) {
                int dayOfMonth = localDate.getDayOfMonth();
                Integer num7 = this.f44010b;
                if (num7 == null || dayOfMonth != num7.intValue()) {
                    StringBuilder sb2 = new StringBuilder("Can not create a LocalDate from the given input: the day of year is ");
                    sb2.append(num2);
                    sb2.append(", which is the day ");
                    sb2.append(localDate.getDayOfMonth());
                    sb2.append(" of ");
                    sb2.append(bs4VarM3648a.m1316a());
                    Integer num8 = this.f44010b;
                    sb2.append(", but ");
                    sb2.append(num8);
                    sb2.append(" was specified as the day of month");
                    throw new jy1(sb2.toString());
                }
            }
            bs4Var = bs4VarM3648a;
        }
        LocalDate localDate2 = bs4Var.f3198i;
        Integer num9 = this.f44011c;
        if (num9 != null) {
            int iIntValue4 = num9.intValue();
            DayOfWeek dayOfWeek = localDate2.getDayOfWeek();
            dayOfWeek.getClass();
            int value = dayOfWeek.getValue() - 1;
            cq2 cq2Var = dz1.f6933j;
            dz1 dz1Var = (dz1) cq2Var.get(value);
            dz1Var.getClass();
            if (iIntValue4 != dz1Var.ordinal() + 1) {
                StringBuilder sb3 = new StringBuilder("Can not create a LocalDate from the given input: the day of week is ");
                if (1 > iIntValue4 || iIntValue4 >= 8) {
                    fr2.m3611j(ov6.m8185m(iIntValue4, "Expected ISO day-of-week number in 1..7, got "));
                    return null;
                }
                sb3.append((dz1) cq2Var.get(iIntValue4 - 1));
                sb3.append(" but the date is ");
                sb3.append(bs4Var);
                sb3.append(", which is a ");
                DayOfWeek dayOfWeek2 = localDate2.getDayOfWeek();
                dayOfWeek2.getClass();
                sb3.append((dz1) cq2Var.get(dayOfWeek2.getValue() - 1));
                throw new jy1(sb3.toString());
            }
        }
        return bs4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zw3)) {
            return false;
        }
        zw3 zw3Var = (zw3) obj;
        return z14.m12812k(this.f44009a, zw3Var.f44009a) && z14.m12812k(this.f44010b, zw3Var.f44010b) && z14.m12812k(this.f44011c, zw3Var.f44011c) && z14.m12812k(this.f44012d, zw3Var.f44012d);
    }

    @Override // p000.uq9
    /* JADX INFO: renamed from: f */
    public final void mo678f(Integer num) {
        this.f44009a.f8526b = num;
    }

    public final int hashCode() {
        int iHashCode = this.f44009a.hashCode() * 29791;
        Integer num = this.f44010b;
        int iHashCode2 = ((num != null ? num.hashCode() : 0) * 961) + iHashCode;
        Integer num2 = this.f44011c;
        int iHashCode3 = ((num2 != null ? num2.hashCode() : 0) * 31) + iHashCode2;
        Integer num3 = this.f44012d;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    @Override // p000.uq9
    /* JADX INFO: renamed from: i */
    public final Integer mo681i() {
        return this.f44009a.f8525a;
    }

    @Override // p000.ux1
    /* JADX INFO: renamed from: j */
    public final Integer mo682j() {
        return this.f44011c;
    }

    @Override // p000.ux1
    /* JADX INFO: renamed from: n */
    public final Integer mo686n() {
        return this.f44010b;
    }

    @Override // p000.ux1
    /* JADX INFO: renamed from: o */
    public final void mo687o(Integer num) {
        this.f44010b = num;
    }

    @Override // p000.ux1
    /* JADX INFO: renamed from: q */
    public final Integer mo689q() {
        return this.f44012d;
    }

    @Override // p000.uq9
    /* JADX INFO: renamed from: r */
    public final void mo690r(Integer num) {
        this.f44009a.f8525a = num;
    }

    @Override // p000.uq9
    /* JADX INFO: renamed from: s */
    public final Integer mo691s() {
        return this.f44009a.f8526b;
    }

    @Override // p000.ux1
    /* JADX INFO: renamed from: t */
    public final void mo692t(Integer num) {
        this.f44011c = num;
    }

    public final String toString() {
        Integer num = this.f44012d;
        ex3 ex3Var = this.f44009a;
        if (num == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(ex3Var);
            sb.append('-');
            Object obj = this.f44010b;
            if (obj == null) {
                obj = "??";
            }
            sb.append(obj);
            sb.append(" (day of week is ");
            Integer num2 = this.f44011c;
            sb.append(num2 != null ? num2 : "??");
            sb.append(')');
            return sb.toString();
        }
        if (this.f44010b == null && ex3Var.f8526b == null) {
            StringBuilder sb2 = new StringBuilder("(");
            Object obj2 = ex3Var.f8525a;
            if (obj2 == null) {
                obj2 = "??";
            }
            sb2.append(obj2);
            sb2.append(")-");
            sb2.append(this.f44012d);
            sb2.append(" (day of week is ");
            Integer num3 = this.f44011c;
            sb2.append(num3 != null ? num3 : "??");
            sb2.append(')');
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(ex3Var);
        sb3.append('-');
        Object obj3 = this.f44010b;
        if (obj3 == null) {
            obj3 = "??";
        }
        sb3.append(obj3);
        sb3.append(" (day of week is ");
        Integer num4 = this.f44011c;
        sb3.append(num4 != null ? num4 : "??");
        sb3.append(", day of year is ");
        sb3.append(this.f44012d);
        sb3.append(')');
        return sb3.toString();
    }

    @Override // p000.ux1
    /* JADX INFO: renamed from: y */
    public final void mo697y(Integer num) {
        this.f44012d = num;
    }

    public /* synthetic */ zw3() {
        this(new ex3(null, null), null, null, null);
    }
}
