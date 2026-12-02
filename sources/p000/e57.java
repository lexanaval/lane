package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class e57 {
    public static final d57 Companion = new d57();

    /* JADX INFO: renamed from: f */
    public static final kf4[] f7150f = {null, null, null, null, o99.m7840K(hj4.f12910j, new ct6((byte) 17))};

    /* JADX INFO: renamed from: a */
    public final String f7151a;

    /* JADX INFO: renamed from: b */
    public final long f7152b;

    /* JADX INFO: renamed from: c */
    public final long f7153c;

    /* JADX INFO: renamed from: d */
    public final ch0 f7154d;

    /* JADX INFO: renamed from: e */
    public final List f7155e;

    public /* synthetic */ e57(int i, String str, long j, long j2, ch0 ch0Var, List list) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, c57.f3737a.mo24e());
            throw null;
        }
        this.f7151a = str;
        this.f7152b = j;
        this.f7153c = j2;
        if ((i & 8) == 0) {
            this.f7154d = new ch0((eh0) null, (List) null, 7);
        } else {
            this.f7154d = ch0Var;
        }
        if ((i & 16) == 0) {
            this.f7155e = wn2.f38991i;
        } else {
            this.f7155e = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e57)) {
            return false;
        }
        e57 e57Var = (e57) obj;
        return z14.m12812k(this.f7151a, e57Var.f7151a) && this.f7152b == e57Var.f7152b && this.f7153c == e57Var.f7153c && z14.m12812k(this.f7154d, e57Var.f7154d) && z14.m12812k(this.f7155e, e57Var.f7155e);
    }

    public final int hashCode() {
        return this.f7155e.hashCode() + ((this.f7154d.hashCode() + tc5.m10161d(tc5.m10161d(this.f7151a.hashCode() * 31, 31, this.f7152b), 31, this.f7153c)) * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f7152b, "ProfileAppearance(laneId=", this.f7151a, ", revision=");
        tc5.m10182y(sbM10177t, ", updatedAt=", this.f7153c, ", frame=");
        sbM10177t.append(this.f7154d);
        sbM10177t.append(", slots=");
        sbM10177t.append(this.f7155e);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }

    public e57(String str) {
        ch0 ch0Var = new ch0((eh0) null, (List) null, 7);
        str.getClass();
        this.f7151a = str;
        this.f7152b = 0L;
        this.f7153c = 0L;
        this.f7154d = ch0Var;
        this.f7155e = wn2.f38991i;
    }
}
