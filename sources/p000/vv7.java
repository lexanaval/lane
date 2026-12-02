package p000;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class vv7 {
    public static final uv7 Companion = new uv7();

    /* JADX INFO: renamed from: f */
    public static final kf4[] f37679f;

    /* JADX INFO: renamed from: a */
    public final String f37680a;

    /* JADX INFO: renamed from: b */
    public final String f37681b;

    /* JADX INFO: renamed from: c */
    public final fh2 f37682c;

    /* JADX INFO: renamed from: d */
    public final List f37683d;

    /* JADX INFO: renamed from: e */
    public final Map f37684e;

    static {
        ls7 ls7Var = new ls7((byte) 3);
        hj4 hj4Var = hj4.f12910j;
        f37679f = new kf4[]{null, null, null, o99.m7840K(hj4Var, ls7Var), o99.m7840K(hj4Var, new ls7((byte) 4))};
    }

    public /* synthetic */ vv7(int i, String str, String str2, fh2 fh2Var, List list, Map map) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, tv7.f34745a.mo24e());
            throw null;
        }
        this.f37680a = str;
        this.f37681b = str2;
        this.f37682c = fh2Var;
        this.f37683d = list;
        this.f37684e = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vv7)) {
            return false;
        }
        vv7 vv7Var = (vv7) obj;
        return z14.m12812k(this.f37680a, vv7Var.f37680a) && z14.m12812k(this.f37681b, vv7Var.f37681b) && z14.m12812k(this.f37682c, vv7Var.f37682c) && z14.m12812k(this.f37683d, vv7Var.f37683d) && z14.m12812k(this.f37684e, vv7Var.f37684e);
    }

    public final int hashCode() {
        return this.f37684e.hashCode() + wv8.m11682a((this.f37682c.hashCode() + wv8.m11684c(this.f37680a.hashCode() * 31, this.f37681b, 31)) * 31, 31, this.f37683d);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("SavedEdition(namespace=", this.f37680a, ", generation=", this.f37681b, ", report=");
        sbM7228p.append(this.f37682c);
        sbM7228p.append(", cues=");
        sbM7228p.append(this.f37683d);
        sbM7228p.append(", files=");
        sbM7228p.append(this.f37684e);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public vv7(String str, String str2, fh2 fh2Var, List list, LinkedHashMap linkedHashMap) {
        str.getClass();
        str2.getClass();
        list.getClass();
        linkedHashMap.getClass();
        this.f37680a = str;
        this.f37681b = str2;
        this.f37682c = fh2Var;
        this.f37683d = list;
        this.f37684e = linkedHashMap;
    }
}
