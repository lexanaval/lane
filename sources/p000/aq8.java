package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class aq8 {

    /* JADX INFO: renamed from: a */
    public final String f1490a;

    /* JADX INFO: renamed from: b */
    public final String f1491b;

    /* JADX INFO: renamed from: c */
    public final String f1492c;

    /* JADX INFO: renamed from: d */
    public final List f1493d;

    /* JADX INFO: renamed from: e */
    public final List f1494e;

    public aq8(String str, String str2, String str3, List list, List list2) {
        tc5.m10180w(str, str2, str3);
        this.f1490a = str;
        this.f1491b = str2;
        this.f1492c = str3;
        this.f1493d = list;
        this.f1494e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aq8)) {
            return false;
        }
        aq8 aq8Var = (aq8) obj;
        if (z14.m12812k(this.f1490a, aq8Var.f1490a) && z14.m12812k(this.f1491b, aq8Var.f1491b) && z14.m12812k(this.f1492c, aq8Var.f1492c) && this.f1493d.equals(aq8Var.f1493d)) {
            return this.f1494e.equals(aq8Var.f1494e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1494e.hashCode() + wv8.m11682a(wv8.m11684c(wv8.m11684c(this.f1490a.hashCode() * 31, this.f1491b, 31), this.f1492c, 31), 31, this.f1493d);
    }

    public final String toString() {
        return ol8.m8083I(ol8.m8085K("\n            |ForeignKey {\n            |   referenceTable = '" + this.f1490a + "',\n            |   onDelete = '" + this.f1491b + "',\n            |   onUpdate = '" + this.f1492c + "',\n            |   columnNames = {" + cr4.m2083t(xb1.m12031K0(this.f1493d)) + "\n            |   referenceColumnNames = {" + cr4.m2082s(xb1.m12031K0(this.f1494e)) + "\n            |}\n        "));
    }
}
