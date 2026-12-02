package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bf0 {

    /* JADX INFO: renamed from: a */
    public final long f2570a;

    /* JADX INFO: renamed from: b */
    public final long f2571b;

    /* JADX INFO: renamed from: c */
    public final long f2572c;

    public bf0(long j, long j2, long j3) {
        this.f2570a = j;
        this.f2571b = j2;
        this.f2572c = j3;
        long j4 = rx8.f31290c;
        if (rx8.m9444a(j, j4)) {
            fr2.m3618q("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for minFontSize. Try using other values e.g. 10.sp");
            throw null;
        }
        if (rx8.m9444a(j2, j4)) {
            fr2.m3618q("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for maxFontSize. Try using other values e.g. 100.sp");
            throw null;
        }
        if (rx8.m9444a(j3, j4)) {
            fr2.m3618q("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for stepSize. Try using other values e.g. 0.25.sp");
            throw null;
        }
        if (sx8.m9962a(rx8.m9445b(j), rx8.m9445b(j2))) {
            qu4.m8952h(j, j2);
            if (Float.compare(rx8.m9446c(j), rx8.m9446c(j2)) > 0) {
                this.f2570a = j2;
                j = j2;
            }
        }
        if (sx8.m9962a(rx8.m9445b(j3), 4294967296L)) {
            long jM8963s = qu4.m8963s(1.0E-4f, 4294967296L);
            qu4.m8952h(j3, jM8963s);
            if (Float.compare(rx8.m9446c(j3), rx8.m9446c(jM8963s)) < 0) {
                fr2.m3618q("AutoSize.StepBased: stepSize must be greater than or equal to 0.0001f.sp");
                throw null;
            }
        }
        if (rx8.m9446c(j) < 0.0f) {
            fr2.m3618q("AutoSize.StepBased: minFontSize must not be negative");
            throw null;
        }
        if (rx8.m9446c(j2) >= 0.0f) {
            return;
        }
        fr2.m3618q("AutoSize.StepBased: maxFontSize must not be negative");
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1135a(sw8 sw8Var) {
        long j = sw8Var.f32984c;
        fd5 fd5Var = sw8Var.f32983b;
        int i = sw8Var.f32982a.f31256f;
        if (i == 1 || i == 3) {
            return sw8Var.m9951d() || fd5Var.f9233c || ((float) ((int) (j & 4294967295L))) < fd5Var.f9235e;
        }
        if (i != 4 && i != 5 && i != 2) {
            fr2.m3618q(ml1.m7224l("TextOverflow type ", qp4.m8838G(i), " is not supported."));
            return false;
        }
        int i2 = fd5Var.f9236f;
        if (i2 != 0) {
            if (i2 == 1) {
                return sw8Var.m9960m(0);
            }
            if (i == 4 || i == 5) {
                return sw8Var.m9951d() || fd5Var.f9233c || ((float) ((int) (j & 4294967295L))) < fd5Var.f9235e;
            }
            if (i == 2) {
                return sw8Var.m9960m(i2 - 1);
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof bf0)) {
            return false;
        }
        bf0 bf0Var = (bf0) obj;
        return rx8.m9444a(bf0Var.f2570a, this.f2570a) && rx8.m9444a(bf0Var.f2571b, this.f2571b) && rx8.m9444a(bf0Var.f2572c, this.f2572c);
    }

    public final int hashCode() {
        sx8[] sx8VarArr = rx8.f31289b;
        return Long.hashCode(this.f2572c) + tc5.m10161d(Long.hashCode(this.f2570a) * 31, 31, this.f2571b);
    }
}
