package p000;

import java.time.DateTimeException;
import java.time.ZoneOffset;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tg9 extends AbstractC0189f0 {

    /* JADX INFO: renamed from: a */
    public final d51 f33932a;

    public tg9(d51 d51Var) {
        this.f33932a = d51Var;
    }

    @Override // p000.AbstractC0189f0
    /* JADX INFO: renamed from: a */
    public final d51 mo2457a() {
        return this.f33932a;
    }

    @Override // p000.AbstractC0189f0
    /* JADX INFO: renamed from: b */
    public final tn1 mo3217b() {
        return vg9.f37069d;
    }

    @Override // p000.AbstractC0189f0
    /* JADX INFO: renamed from: d */
    public final Object mo3219d(tn1 tn1Var) {
        dx3 dx3Var = (dx3) tn1Var;
        dx3Var.getClass();
        int i = z14.m12812k(dx3Var.f6826a, Boolean.TRUE) ? -1 : 1;
        Integer num = dx3Var.f6827b;
        Integer numValueOf = num != null ? Integer.valueOf(num.intValue() * i) : null;
        Integer num2 = dx3Var.f6828c;
        Integer numValueOf2 = num2 != null ? Integer.valueOf(num2.intValue() * i) : null;
        Integer num3 = dx3Var.f6829d;
        Integer numValueOf3 = num3 != null ? Integer.valueOf(num3.intValue() * i) : null;
        rp8 rp8Var = xg9.f40286a;
        try {
            if (numValueOf != null) {
                ZoneOffset zoneOffsetOfHoursMinutesSeconds = ZoneOffset.ofHoursMinutesSeconds(numValueOf.intValue(), numValueOf2 != null ? numValueOf2.intValue() : 0, numValueOf3 != null ? numValueOf3.intValue() : 0);
                zoneOffsetOfHoursMinutesSeconds.getClass();
                return new rg9(zoneOffsetOfHoursMinutesSeconds);
            }
            if (numValueOf2 != null) {
                ZoneOffset zoneOffsetOfHoursMinutesSeconds2 = ZoneOffset.ofHoursMinutesSeconds(numValueOf2.intValue() / 60, numValueOf2.intValue() % 60, numValueOf3 != null ? numValueOf3.intValue() : 0);
                zoneOffsetOfHoursMinutesSeconds2.getClass();
                return new rg9(zoneOffsetOfHoursMinutesSeconds2);
            }
            ZoneOffset zoneOffsetOfTotalSeconds = ZoneOffset.ofTotalSeconds(numValueOf3 != null ? numValueOf3.intValue() : 0);
            zoneOffsetOfTotalSeconds.getClass();
            return new rg9(zoneOffsetOfTotalSeconds);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
