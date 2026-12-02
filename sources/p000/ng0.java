package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ng0 {
    public static final mg0 Companion = new mg0();

    /* JADX INFO: renamed from: f */
    public static final byte f23771f;

    /* JADX INFO: renamed from: g */
    public static final kf4[] f23772g;

    /* JADX INFO: renamed from: a */
    public final String f23773a;

    /* JADX INFO: renamed from: b */
    public final long f23774b;

    /* JADX INFO: renamed from: c */
    public final long f23775c;

    /* JADX INFO: renamed from: d */
    public final ch0 f23776d;

    /* JADX INFO: renamed from: e */
    public final List f23777e;

    static {
        bh0 bh0Var = ch0.Companion;
        f23771f = (byte) 8;
        f23772g = new kf4[]{null, null, null, null, o99.m7840K(hj4.f12910j, new u50((byte) 11))};
    }

    public /* synthetic */ ng0(int i, String str, long j, long j2, ch0 ch0Var, List list) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, lg0.f19711a.mo24e());
            throw null;
        }
        this.f23773a = str;
        this.f23774b = j;
        if ((i & 4) == 0) {
            this.f23775c = 0L;
        } else {
            this.f23775c = j2;
        }
        if ((i & 8) == 0) {
            this.f23776d = new ch0((eh0) null, (List) null, 7);
        } else {
            this.f23776d = ch0Var;
        }
        if ((i & 16) == 0) {
            this.f23777e = wn2.f38991i;
        } else {
            this.f23777e = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ng0)) {
            return false;
        }
        ng0 ng0Var = (ng0) obj;
        return z14.m12812k(this.f23773a, ng0Var.f23773a) && this.f23774b == ng0Var.f23774b && this.f23775c == ng0Var.f23775c && z14.m12812k(this.f23776d, ng0Var.f23776d) && z14.m12812k(this.f23777e, ng0Var.f23777e);
    }

    public final int hashCode() {
        return this.f23777e.hashCode() + ((this.f23776d.hashCode() + tc5.m10161d(tc5.m10161d(this.f23773a.hashCode() * 31, 31, this.f23774b), 31, this.f23775c)) * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f23774b, "AvatarAppearance(laneId=", this.f23773a, ", revision=");
        tc5.m10182y(sbM10177t, ", updatedAt=", this.f23775c, ", frame=");
        sbM10177t.append(this.f23776d);
        sbM10177t.append(", slots=");
        sbM10177t.append(this.f23777e);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }

    public ng0(String str, long j, long j2, ch0 ch0Var, ArrayList arrayList) {
        str.getClass();
        ch0Var.getClass();
        this.f23773a = str;
        this.f23774b = j;
        this.f23775c = j2;
        this.f23776d = ch0Var;
        this.f23777e = arrayList;
    }
}
