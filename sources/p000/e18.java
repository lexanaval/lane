package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e18 {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f7023l = 0;

    /* JADX INFO: renamed from: a */
    public final String f7024a;

    /* JADX INFO: renamed from: b */
    public final jz7 f7025b;

    /* JADX INFO: renamed from: c */
    public final g08 f7026c;

    /* JADX INFO: renamed from: d */
    public final f08 f7027d;

    /* JADX INFO: renamed from: e */
    public final d18 f7028e;

    /* JADX INFO: renamed from: f */
    public final qc8 f7029f;

    /* JADX INFO: renamed from: g */
    public final List f7030g;

    /* JADX INFO: renamed from: h */
    public final String f7031h;

    /* JADX INFO: renamed from: i */
    public final List f7032i;

    /* JADX INFO: renamed from: j */
    public final boolean f7033j;

    /* JADX INFO: renamed from: k */
    public final String f7034k;

    static {
        pc8 pc8Var = qc8.Companion;
    }

    public e18(String str, jz7 jz7Var, g08 g08Var, f08 f08Var, d18 d18Var, qc8 qc8Var, List list, String str2, List list2, boolean z, String str3) {
        jz7Var.getClass();
        g08Var.getClass();
        this.f7024a = str;
        this.f7025b = jz7Var;
        this.f7026c = g08Var;
        this.f7027d = f08Var;
        this.f7028e = d18Var;
        this.f7029f = qc8Var;
        this.f7030g = list;
        this.f7031h = str2;
        this.f7032i = list2;
        this.f7033j = z;
        this.f7034k = str3;
    }

    /* JADX INFO: renamed from: a */
    public static e18 m2729a(e18 e18Var, String str, jz7 jz7Var, g08 g08Var, f08 f08Var, d18 d18Var, qc8 qc8Var, List list, String str2, List list2, String str3, int i) {
        if ((i & 1) != 0) {
            str = e18Var.f7024a;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            jz7Var = e18Var.f7025b;
        }
        jz7 jz7Var2 = jz7Var;
        if ((i & 4) != 0) {
            g08Var = e18Var.f7026c;
        }
        g08 g08Var2 = g08Var;
        f08 f08Var2 = (i & 8) != 0 ? e18Var.f7027d : f08Var;
        d18 d18Var2 = (i & 16) != 0 ? e18Var.f7028e : d18Var;
        qc8 qc8Var2 = (i & 32) != 0 ? e18Var.f7029f : qc8Var;
        List list3 = (i & 64) != 0 ? e18Var.f7030g : list;
        String str5 = (i & 128) != 0 ? e18Var.f7031h : str2;
        List list4 = (i & 256) != 0 ? e18Var.f7032i : list2;
        boolean z = (i & 512) != 0 ? e18Var.f7033j : false;
        String str6 = (i & 1024) != 0 ? e18Var.f7034k : str3;
        e18Var.getClass();
        str4.getClass();
        jz7Var2.getClass();
        g08Var2.getClass();
        list3.getClass();
        list4.getClass();
        return new e18(str4, jz7Var2, g08Var2, f08Var2, d18Var2, qc8Var2, list3, str5, list4, z, str6);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    public final ArrayList m2730b() {
        fb4 fb4Var;
        wa4 wa4Var;
        j39 j39Var;
        wc4 wc4Var;
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f7030g) {
            dd4 dd4Var = (dd4) obj;
            String str = dd4Var.f5919d;
            String str2 = dd4Var.f5916a;
            String str3 = null;
            if (str == null) {
                switch (str2.hashCode()) {
                    case -1409097913:
                        if (str2.equals("artist") && (fb4Var = dd4Var.f5918c) != null) {
                            str3 = fb4Var.f9152c;
                        }
                        break;
                    case 92896879:
                        if (str2.equals("album") && (wa4Var = dd4Var.f5920e) != null) {
                            str3 = wa4Var.f38439c;
                        }
                        break;
                    case 110621003:
                        if (str2.equals("track") && (j39Var = dd4Var.f5917b) != null) {
                            str3 = j39Var.f15652b;
                        }
                        break;
                    case 1879474642:
                        if (str2.equals("playlist") && (wc4Var = dd4Var.f5921f) != null) {
                            str3 = wc4Var.f38520h;
                        }
                        break;
                }
            } else {
                if (nl8.m7654p0(str)) {
                    str = null;
                }
                if (str == null) {
                    switch (str2.hashCode()) {
                        case -1409097913:
                            if (str2.equals("artist")) {
                                str3 = fb4Var.f9152c;
                            }
                            break;
                        case 92896879:
                            if (str2.equals("album")) {
                                str3 = wa4Var.f38439c;
                            }
                            break;
                        case 110621003:
                            if (str2.equals("track")) {
                                str3 = j39Var.f15652b;
                            }
                            break;
                        case 1879474642:
                            if (str2.equals("playlist")) {
                                str3 = wc4Var.f38520h;
                            }
                            break;
                    }
                } else {
                    str3 = str;
                }
            }
            String str4 = this.f7025b.f17060j;
            if (str4 == null || z14.m12812k(str2, str4)) {
                g08 g08Var = g08.All;
                g08 g08Var2 = this.f7026c;
                if (g08Var2 == g08Var || (str3 != null && str3.equalsIgnoreCase(g08Var2.f10329j))) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e18)) {
            return false;
        }
        e18 e18Var = (e18) obj;
        return this.f7024a.equals(e18Var.f7024a) && this.f7025b == e18Var.f7025b && this.f7026c == e18Var.f7026c && this.f7027d == e18Var.f7027d && this.f7028e == e18Var.f7028e && z14.m12812k(this.f7029f, e18Var.f7029f) && this.f7030g.equals(e18Var.f7030g) && z14.m12812k(this.f7031h, e18Var.f7031h) && this.f7032i.equals(e18Var.f7032i) && this.f7033j == e18Var.f7033j && z14.m12812k(this.f7034k, e18Var.f7034k);
    }

    public final int hashCode() {
        int iHashCode = (this.f7028e.hashCode() + ((this.f7027d.hashCode() + ((this.f7026c.hashCode() + ((this.f7025b.hashCode() + (this.f7024a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        qc8 qc8Var = this.f7029f;
        int iM11682a = wv8.m11682a((iHashCode + (qc8Var == null ? 0 : qc8Var.hashCode())) * 31, 31, this.f7030g);
        String str = this.f7031h;
        int iM11683b = wv8.m11683b(wv8.m11682a((iM11682a + (str == null ? 0 : str.hashCode())) * 31, 31, this.f7032i), 31, this.f7033j);
        String str2 = this.f7034k;
        return iM11683b + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchUiState(query=");
        sb.append(this.f7024a);
        sb.append(", filter=");
        sb.append(this.f7025b);
        sb.append(", platform=");
        sb.append(this.f7026c);
        sb.append(", mode=");
        sb.append(this.f7027d);
        sb.append(", status=");
        sb.append(this.f7028e);
        sb.append(", hints=");
        sb.append(this.f7029f);
        sb.append(", results=");
        sb.append(this.f7030g);
        sb.append(", searchToken=");
        sb.append(this.f7031h);
        sb.append(", history=");
        sb.append(this.f7032i);
        sb.append(", historyLoading=");
        sb.append(this.f7033j);
        sb.append(", actionError=");
        return ov6.m8187o(sb, this.f7034k, ")");
    }
}
