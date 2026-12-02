package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bx3 implements qy8, tn1 {

    /* JADX INFO: renamed from: a */
    public Integer f3387a;

    /* JADX INFO: renamed from: b */
    public Integer f3388b;

    /* JADX INFO: renamed from: c */
    public EnumC0017ag f3389c;

    /* JADX INFO: renamed from: d */
    public Integer f3390d;

    /* JADX INFO: renamed from: e */
    public Integer f3391e;

    /* JADX INFO: renamed from: f */
    public Integer f3392f;

    public bx3(Integer num, Integer num2, EnumC0017ag enumC0017ag, Integer num3, Integer num4, Integer num5) {
        this.f3387a = num;
        this.f3388b = num2;
        this.f3389c = enumC0017ag;
        this.f3390d = num3;
        this.f3391e = num4;
        this.f3392f = num5;
    }

    @Override // p000.tn1
    /* JADX INFO: renamed from: a */
    public final Object mo673a() {
        return new bx3(this.f3387a, this.f3388b, this.f3389c, this.f3390d, this.f3391e, this.f3392f);
    }

    @Override // p000.qy8
    /* JADX INFO: renamed from: c */
    public final EnumC0017ag mo675c() {
        return this.f3389c;
    }

    @Override // p000.qy8
    /* JADX INFO: renamed from: d */
    public final void mo676d(Integer num) {
        this.f3388b = num;
    }

    @Override // p000.qy8
    /* JADX INFO: renamed from: e */
    public final void mo677e(Integer num) {
        this.f3392f = num;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bx3)) {
            return false;
        }
        bx3 bx3Var = (bx3) obj;
        return z14.m12812k(this.f3387a, bx3Var.f3387a) && z14.m12812k(this.f3388b, bx3Var.f3388b) && this.f3389c == bx3Var.f3389c && z14.m12812k(this.f3390d, bx3Var.f3390d) && z14.m12812k(this.f3391e, bx3Var.f3391e) && z14.m12812k(this.f3392f, bx3Var.f3392f);
    }

    /* JADX INFO: renamed from: f */
    public final us4 m1366f() {
        int iIntValue;
        int iIntValue2;
        Integer num = this.f3387a;
        Integer num2 = this.f3388b;
        EnumC0017ag enumC0017ag = EnumC0017ag.f722i;
        Integer numValueOf = null;
        if (num != null) {
            iIntValue = num.intValue();
            if (num2 != null && ((iIntValue + 11) % 12) + 1 != (iIntValue2 = num2.intValue())) {
                fr2.m3611j(tc5.m10167j(iIntValue, iIntValue2, "Inconsistent hour and hour-of-am-pm: hour is ", ", but hour-of-am-pm is "));
                return null;
            }
            EnumC0017ag enumC0017ag2 = this.f3389c;
            if (enumC0017ag2 != null) {
                if ((enumC0017ag2 == enumC0017ag) != (iIntValue >= 12)) {
                    throw new IllegalArgumentException(("Inconsistent hour and the AM/PM marker: hour is " + iIntValue + ", but the AM/PM marker is " + enumC0017ag2).toString());
                }
            }
        } else {
            if (num2 != null) {
                int iIntValue3 = num2.intValue();
                EnumC0017ag enumC0017ag3 = this.f3389c;
                if (enumC0017ag3 != null) {
                    if (iIntValue3 == 12) {
                        iIntValue3 = 0;
                    }
                    numValueOf = Integer.valueOf(iIntValue3 + (enumC0017ag3 != enumC0017ag ? 0 : 12));
                }
            }
            if (numValueOf == null) {
                throw new jy1("Incomplete time: missing hour");
            }
            iIntValue = numValueOf.intValue();
        }
        Integer num3 = this.f3390d;
        ar9.m578a(num3, "minute");
        int iIntValue4 = num3.intValue();
        Integer num4 = this.f3391e;
        int iIntValue5 = num4 != null ? num4.intValue() : 0;
        Integer num5 = this.f3392f;
        return new us4(iIntValue, iIntValue4, iIntValue5, num5 != null ? num5.intValue() : 0);
    }

    @Override // p000.qy8
    /* JADX INFO: renamed from: g */
    public final Integer mo679g() {
        return this.f3390d;
    }

    @Override // p000.qy8
    /* JADX INFO: renamed from: h */
    public final void mo680h(Integer num) {
        this.f3390d = num;
    }

    public final int hashCode() {
        Integer num = this.f3387a;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.f3388b;
        int iIntValue2 = ((num2 != null ? num2.intValue() : 0) * 31) + iIntValue;
        EnumC0017ag enumC0017ag = this.f3389c;
        int iHashCode = ((enumC0017ag != null ? enumC0017ag.hashCode() : 0) * 31) + iIntValue2;
        Integer num3 = this.f3390d;
        int iIntValue3 = ((num3 != null ? num3.intValue() : 0) * 31) + iHashCode;
        Integer num4 = this.f3391e;
        int iIntValue4 = ((num4 != null ? num4.intValue() : 0) * 31) + iIntValue3;
        Integer num5 = this.f3392f;
        return iIntValue4 + (num5 != null ? num5.intValue() : 0);
    }

    @Override // p000.qy8
    /* JADX INFO: renamed from: l */
    public final Integer mo684l() {
        return this.f3392f;
    }

    @Override // p000.qy8
    /* JADX INFO: renamed from: m */
    public final Integer mo685m() {
        return this.f3388b;
    }

    @Override // p000.qy8
    /* JADX INFO: renamed from: p */
    public final void mo688p(EnumC0017ag enumC0017ag) {
        this.f3389c = enumC0017ag;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    public final String toString() {
        String strM7659u0;
        StringBuilder sb = new StringBuilder();
        Object obj = this.f3387a;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append(':');
        Object obj2 = this.f3390d;
        if (obj2 == null) {
            obj2 = "??";
        }
        sb.append(obj2);
        sb.append(':');
        Integer num = this.f3391e;
        sb.append(num != null ? num : "??");
        sb.append('.');
        Integer num2 = this.f3392f;
        if (num2 != null) {
            String strValueOf = String.valueOf(num2.intValue());
            strM7659u0 = nl8.m7659u0(9 - strValueOf.length(), strValueOf);
            if (strM7659u0 == null) {
                strM7659u0 = "???";
            }
        } else {
            strM7659u0 = "???";
        }
        sb.append(strM7659u0);
        return sb.toString();
    }

    @Override // p000.qy8
    /* JADX INFO: renamed from: u */
    public final void mo693u(Integer num) {
        this.f3387a = num;
    }

    @Override // p000.qy8
    /* JADX INFO: renamed from: v */
    public final Integer mo694v() {
        return this.f3387a;
    }

    @Override // p000.qy8
    /* JADX INFO: renamed from: w */
    public final Integer mo695w() {
        return this.f3391e;
    }

    @Override // p000.qy8
    /* JADX INFO: renamed from: x */
    public final void mo696x(Integer num) {
        this.f3391e = num;
    }

    public /* synthetic */ bx3() {
        this(null, null, null, null, null, null);
    }
}
