package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dx3 implements tn1 {

    /* JADX INFO: renamed from: a */
    public Boolean f6826a;

    /* JADX INFO: renamed from: b */
    public Integer f6827b;

    /* JADX INFO: renamed from: c */
    public Integer f6828c;

    /* JADX INFO: renamed from: d */
    public Integer f6829d;

    public dx3(Boolean bool, Integer num, Integer num2, Integer num3) {
        this.f6826a = bool;
        this.f6827b = num;
        this.f6828c = num2;
        this.f6829d = num3;
    }

    @Override // p000.tn1
    /* JADX INFO: renamed from: a */
    public final Object mo673a() {
        return new dx3(this.f6826a, this.f6827b, this.f6828c, this.f6829d);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dx3)) {
            return false;
        }
        dx3 dx3Var = (dx3) obj;
        return z14.m12812k(this.f6826a, dx3Var.f6826a) && z14.m12812k(this.f6827b, dx3Var.f6827b) && z14.m12812k(this.f6828c, dx3Var.f6828c) && z14.m12812k(this.f6829d, dx3Var.f6829d);
    }

    public final int hashCode() {
        Boolean bool = this.f6826a;
        int iHashCode = bool != null ? bool.hashCode() : 0;
        Integer num = this.f6827b;
        int iHashCode2 = iHashCode + (num != null ? num.hashCode() : 0);
        Integer num2 = this.f6828c;
        int iHashCode3 = iHashCode2 + (num2 != null ? num2.hashCode() : 0);
        Integer num3 = this.f6829d;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        String str;
        Boolean bool = this.f6826a;
        if (bool != null) {
            str = bool.booleanValue() ? "-" : "+";
        } else {
            str = " ";
        }
        StringBuilder sb = new StringBuilder(str);
        Object obj = this.f6827b;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append(':');
        Object obj2 = this.f6828c;
        if (obj2 == null) {
            obj2 = "??";
        }
        sb.append(obj2);
        sb.append(':');
        Integer num = this.f6829d;
        sb.append(num != null ? num : "??");
        return sb.toString();
    }
}
