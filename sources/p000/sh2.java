package p000;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class sh2 {
    public static final rh2 Companion = new rh2();

    /* JADX INFO: renamed from: s */
    public static final kf4[] f32270s;

    /* JADX INFO: renamed from: a */
    public final int f32271a;

    /* JADX INFO: renamed from: b */
    public final String f32272b;

    /* JADX INFO: renamed from: c */
    public final String f32273c;

    /* JADX INFO: renamed from: d */
    public final int f32274d;

    /* JADX INFO: renamed from: e */
    public final String f32275e;

    /* JADX INFO: renamed from: f */
    public final tf2 f32276f;

    /* JADX INFO: renamed from: g */
    public final Long f32277g;

    /* JADX INFO: renamed from: h */
    public final Long f32278h;

    /* JADX INFO: renamed from: i */
    public final Long f32279i;

    /* JADX INFO: renamed from: j */
    public final List f32280j;

    /* JADX INFO: renamed from: k */
    public final List f32281k;

    /* JADX INFO: renamed from: l */
    public final List f32282l;

    /* JADX INFO: renamed from: m */
    public final List f32283m;

    /* JADX INFO: renamed from: n */
    public final List f32284n;

    /* JADX INFO: renamed from: o */
    public final List f32285o;

    /* JADX INFO: renamed from: p */
    public final boolean f32286p;

    /* JADX INFO: renamed from: q */
    public final ug2 f32287q;

    /* JADX INFO: renamed from: r */
    public final Set f32288r;

    static {
        td2 td2Var = new td2((byte) 16);
        hj4 hj4Var = hj4.f12910j;
        f32270s = new kf4[]{null, null, null, null, null, null, null, null, null, o99.m7840K(hj4Var, td2Var), o99.m7840K(hj4Var, new td2((byte) 17)), o99.m7840K(hj4Var, new td2((byte) 18)), o99.m7840K(hj4Var, new td2((byte) 19)), o99.m7840K(hj4Var, new td2((byte) 20)), o99.m7840K(hj4Var, new td2((byte) 21)), null, null, o99.m7840K(hj4Var, new td2((byte) 22))};
    }

    public /* synthetic */ sh2(int i, int i2, String str, String str2, int i3, String str3, tf2 tf2Var, Long l, Long l2, Long l3, List list, List list2, List list3, List list4, List list5, List list6, boolean z, ug2 ug2Var, Set set) {
        if (63 != (i & 63)) {
            s85.m9651F(i, 63, qh2.f28806a.mo24e());
            throw null;
        }
        this.f32271a = i2;
        this.f32272b = str;
        this.f32273c = str2;
        this.f32274d = i3;
        this.f32275e = str3;
        this.f32276f = tf2Var;
        if ((i & 64) == 0) {
            this.f32277g = null;
        } else {
            this.f32277g = l;
        }
        if ((i & 128) == 0) {
            this.f32278h = null;
        } else {
            this.f32278h = l2;
        }
        if ((i & 256) == 0) {
            this.f32279i = null;
        } else {
            this.f32279i = l3;
        }
        int i4 = i & 512;
        wn2 wn2Var = wn2.f38991i;
        if (i4 == 0) {
            this.f32280j = wn2Var;
        } else {
            this.f32280j = list;
        }
        if ((i & 1024) == 0) {
            this.f32281k = wn2Var;
        } else {
            this.f32281k = list2;
        }
        if ((i & 2048) == 0) {
            this.f32282l = wn2Var;
        } else {
            this.f32282l = list3;
        }
        if ((i & 4096) == 0) {
            this.f32283m = wn2Var;
        } else {
            this.f32283m = list4;
        }
        if ((i & 8192) == 0) {
            this.f32284n = wn2Var;
        } else {
            this.f32284n = list5;
        }
        if ((i & 16384) == 0) {
            this.f32285o = wn2Var;
        } else {
            this.f32285o = list6;
        }
        this.f32286p = (32768 & i) == 0 ? false : z;
        if ((65536 & i) == 0) {
            this.f32287q = null;
        } else {
            this.f32287q = ug2Var;
        }
        this.f32288r = (i & 131072) == 0 ? co2.f4694i : set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh2)) {
            return false;
        }
        sh2 sh2Var = (sh2) obj;
        return this.f32271a == sh2Var.f32271a && z14.m12812k(this.f32272b, sh2Var.f32272b) && z14.m12812k(this.f32273c, sh2Var.f32273c) && this.f32274d == sh2Var.f32274d && z14.m12812k(this.f32275e, sh2Var.f32275e) && z14.m12812k(this.f32276f, sh2Var.f32276f) && z14.m12812k(this.f32277g, sh2Var.f32277g) && z14.m12812k(this.f32278h, sh2Var.f32278h) && z14.m12812k(this.f32279i, sh2Var.f32279i) && z14.m12812k(this.f32280j, sh2Var.f32280j) && z14.m12812k(this.f32281k, sh2Var.f32281k) && z14.m12812k(this.f32282l, sh2Var.f32282l) && z14.m12812k(this.f32283m, sh2Var.f32283m) && z14.m12812k(this.f32284n, sh2Var.f32284n) && z14.m12812k(this.f32285o, sh2Var.f32285o) && this.f32286p == sh2Var.f32286p && z14.m12812k(this.f32287q, sh2Var.f32287q) && z14.m12812k(this.f32288r, sh2Var.f32288r);
    }

    public final int hashCode() {
        int iHashCode = (this.f32276f.hashCode() + wv8.m11684c(tc5.m10160c(this.f32274d, wv8.m11684c(wv8.m11684c(Integer.hashCode(this.f32271a) * 31, this.f32272b, 31), this.f32273c, 31), 31), this.f32275e, 31)) * 31;
        Long l = this.f32277g;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f32278h;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.f32279i;
        int iM11683b = wv8.m11683b(wv8.m11682a(wv8.m11682a(wv8.m11682a(wv8.m11682a(wv8.m11682a(wv8.m11682a((iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31, 31, this.f32280j), 31, this.f32281k), 31, this.f32282l), 31, this.f32283m), 31, this.f32284n), 31, this.f32285o), 31, this.f32286p);
        ug2 ug2Var = this.f32287q;
        return this.f32288r.hashCode() + ((iM11683b + (ug2Var != null ? ug2Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f32271a, "EchoSnapshot(schemaVersion=", ", snapshotId=", this.f32272b, ", revision=");
        sbM7226n.append(this.f32273c);
        sbM7226n.append(", year=");
        sbM7226n.append(this.f32274d);
        sbM7226n.append(", provenance=");
        sbM7226n.append(this.f32275e);
        sbM7226n.append(", coverage=");
        sbM7226n.append(this.f32276f);
        sbM7226n.append(", totalListeningSeconds=");
        sbM7226n.append(this.f32277g);
        sbM7226n.append(", totalPlays=");
        sbM7226n.append(this.f32278h);
        sbM7226n.append(", uniqueTracks=");
        sbM7226n.append(this.f32279i);
        sbM7226n.append(", artists=");
        sbM7226n.append(this.f32280j);
        sbM7226n.append(", albums=");
        sbM7226n.append(this.f32281k);
        sbM7226n.append(", topTracks=");
        sbM7226n.append(this.f32282l);
        sbM7226n.append(", topArtistIds=");
        sbM7226n.append(this.f32283m);
        sbM7226n.append(", monthlyArtists=");
        sbM7226n.append(this.f32284n);
        sbM7226n.append(", discoveries=");
        sbM7226n.append(this.f32285o);
        sbM7226n.append(", priorHistoryComplete=");
        sbM7226n.append(this.f32286p);
        sbM7226n.append(", memory=");
        sbM7226n.append(this.f32287q);
        sbM7226n.append(", disabledChapters=");
        sbM7226n.append(this.f32288r);
        sbM7226n.append(")");
        return sbM7226n.toString();
    }

    public sh2(int i, String str, String str2, int i2, String str3, tf2 tf2Var, Long l, Long l2, Long l3, List list, List list2, List list3, List list4, List list5, List list6, boolean z, ug2 ug2Var, Set set) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        tf2Var.getClass();
        list4.getClass();
        list5.getClass();
        list6.getClass();
        set.getClass();
        this.f32271a = i;
        this.f32272b = str;
        this.f32273c = str2;
        this.f32274d = i2;
        this.f32275e = str3;
        this.f32276f = tf2Var;
        this.f32277g = l;
        this.f32278h = l2;
        this.f32279i = l3;
        this.f32280j = list;
        this.f32281k = list2;
        this.f32282l = list3;
        this.f32283m = list4;
        this.f32284n = list5;
        this.f32285o = list6;
        this.f32286p = z;
        this.f32287q = ug2Var;
        this.f32288r = set;
    }
}
