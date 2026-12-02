package p000;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48(with = xd9.class)
public final class vd9 implements Serializable {
    public static final ud9 Companion = new ud9();

    /* JADX INFO: renamed from: i */
    public final String f36919i;

    /* JADX INFO: renamed from: j */
    public final int f36920j;

    /* JADX INFO: renamed from: k */
    public final ay5 f36921k;

    /* JADX INFO: renamed from: l */
    public final String f36922l;

    /* JADX INFO: renamed from: m */
    public final String f36923m;

    /* JADX INFO: renamed from: n */
    public final String f36924n;

    /* JADX INFO: renamed from: o */
    public final boolean f36925o;

    /* JADX INFO: renamed from: p */
    public final String f36926p;

    /* JADX INFO: renamed from: q */
    public final eb9 f36927q;

    /* JADX INFO: renamed from: r */
    public final eb9 f36928r;

    /* JADX INFO: renamed from: s */
    public final rp8 f36929s;

    /* JADX INFO: renamed from: t */
    public final rp8 f36930t;

    /* JADX INFO: renamed from: u */
    public final rp8 f36931u;

    /* JADX INFO: renamed from: v */
    public final rp8 f36932v;

    /* JADX INFO: renamed from: w */
    public final rp8 f36933w;

    public vd9(eb9 eb9Var, String str, int i, ArrayList arrayList, ay5 ay5Var, String str2, String str3, String str4, boolean z, String str5) {
        ay5Var.getClass();
        str2.getClass();
        this.f36919i = str;
        this.f36920j = i;
        this.f36921k = ay5Var;
        this.f36922l = str2;
        this.f36923m = str3;
        this.f36924n = str4;
        this.f36925o = z;
        this.f36926p = str5;
        if (i < 0 || i >= 65536) {
            fr2.m3611j(ov6.m8185m(i, "Port must be between 0 and 65535, or 0 if not set. Provided: "));
            throw null;
        }
        final byte b = 1;
        new rp8(new p48(arrayList, (byte) 1));
        this.f36927q = eb9Var;
        this.f36928r = eb9Var == null ? eb9.f7440k : eb9Var;
        final byte b2 = 3;
        this.f36929s = new rp8(new e29(arrayList, this, (byte) 3));
        final byte b3 = 0;
        this.f36930t = new rp8(new w73(this) { // from class: td9

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ vd9 f33788j;

            {
                this.f33788j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b4 = b3;
                vd9 vd9Var = this.f33788j;
                switch (b4) {
                    case 0:
                        String str6 = vd9Var.f36926p;
                        int iM7651m0 = nl8.m7651m0(str6, '?', 0, 6) + 1;
                        if (iM7651m0 == 0) {
                            return "";
                        }
                        int iM7651m1 = nl8.m7651m0(str6, '#', iM7651m0, 4);
                        return iM7651m1 == -1 ? str6.substring(iM7651m0) : str6.substring(iM7651m0, iM7651m1);
                    case 1:
                        String str7 = vd9Var.f36926p;
                        int iM7651m2 = nl8.m7651m0(str7, '/', vd9Var.f36928r.f7443i.length() + 3, 4);
                        if (iM7651m2 == -1) {
                            return "";
                        }
                        int iM7651m3 = nl8.m7651m0(str7, '#', iM7651m2, 4);
                        return iM7651m3 == -1 ? str7.substring(iM7651m2) : str7.substring(iM7651m2, iM7651m3);
                    case 2:
                        String str8 = vd9Var.f36926p;
                        String str9 = vd9Var.f36923m;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        int length = vd9Var.f36928r.f7443i.length() + 3;
                        return str8.substring(length, nl8.m7653o0(str8, new char[]{':', '@'}, length, false));
                    case 3:
                        String str10 = vd9Var.f36926p;
                        String str11 = vd9Var.f36924n;
                        if (str11 != null) {
                            return str11.length() == 0 ? "" : str10.substring(nl8.m7651m0(str10, ':', vd9Var.f36928r.f7443i.length() + 3, 4) + 1, nl8.m7651m0(str10, '@', 0, 6));
                        }
                        return null;
                    default:
                        String str12 = vd9Var.f36926p;
                        int iM7651m4 = nl8.m7651m0(str12, '#', 0, 6) + 1;
                        return iM7651m4 != 0 ? str12.substring(iM7651m4) : "";
                }
            }
        });
        new rp8(new w73(this) { // from class: td9

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ vd9 f33788j;

            {
                this.f33788j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b4 = b;
                vd9 vd9Var = this.f33788j;
                switch (b4) {
                    case 0:
                        String str6 = vd9Var.f36926p;
                        int iM7651m0 = nl8.m7651m0(str6, '?', 0, 6) + 1;
                        if (iM7651m0 == 0) {
                            return "";
                        }
                        int iM7651m1 = nl8.m7651m0(str6, '#', iM7651m0, 4);
                        return iM7651m1 == -1 ? str6.substring(iM7651m0) : str6.substring(iM7651m0, iM7651m1);
                    case 1:
                        String str7 = vd9Var.f36926p;
                        int iM7651m2 = nl8.m7651m0(str7, '/', vd9Var.f36928r.f7443i.length() + 3, 4);
                        if (iM7651m2 == -1) {
                            return "";
                        }
                        int iM7651m3 = nl8.m7651m0(str7, '#', iM7651m2, 4);
                        return iM7651m3 == -1 ? str7.substring(iM7651m2) : str7.substring(iM7651m2, iM7651m3);
                    case 2:
                        String str8 = vd9Var.f36926p;
                        String str9 = vd9Var.f36923m;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        int length = vd9Var.f36928r.f7443i.length() + 3;
                        return str8.substring(length, nl8.m7653o0(str8, new char[]{':', '@'}, length, false));
                    case 3:
                        String str10 = vd9Var.f36926p;
                        String str11 = vd9Var.f36924n;
                        if (str11 != null) {
                            return str11.length() == 0 ? "" : str10.substring(nl8.m7651m0(str10, ':', vd9Var.f36928r.f7443i.length() + 3, 4) + 1, nl8.m7651m0(str10, '@', 0, 6));
                        }
                        return null;
                    default:
                        String str12 = vd9Var.f36926p;
                        int iM7651m4 = nl8.m7651m0(str12, '#', 0, 6) + 1;
                        return iM7651m4 != 0 ? str12.substring(iM7651m4) : "";
                }
            }
        });
        final byte b4 = 2;
        this.f36931u = new rp8(new w73(this) { // from class: td9

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ vd9 f33788j;

            {
                this.f33788j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b5 = b4;
                vd9 vd9Var = this.f33788j;
                switch (b5) {
                    case 0:
                        String str6 = vd9Var.f36926p;
                        int iM7651m0 = nl8.m7651m0(str6, '?', 0, 6) + 1;
                        if (iM7651m0 == 0) {
                            return "";
                        }
                        int iM7651m1 = nl8.m7651m0(str6, '#', iM7651m0, 4);
                        return iM7651m1 == -1 ? str6.substring(iM7651m0) : str6.substring(iM7651m0, iM7651m1);
                    case 1:
                        String str7 = vd9Var.f36926p;
                        int iM7651m2 = nl8.m7651m0(str7, '/', vd9Var.f36928r.f7443i.length() + 3, 4);
                        if (iM7651m2 == -1) {
                            return "";
                        }
                        int iM7651m3 = nl8.m7651m0(str7, '#', iM7651m2, 4);
                        return iM7651m3 == -1 ? str7.substring(iM7651m2) : str7.substring(iM7651m2, iM7651m3);
                    case 2:
                        String str8 = vd9Var.f36926p;
                        String str9 = vd9Var.f36923m;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        int length = vd9Var.f36928r.f7443i.length() + 3;
                        return str8.substring(length, nl8.m7653o0(str8, new char[]{':', '@'}, length, false));
                    case 3:
                        String str10 = vd9Var.f36926p;
                        String str11 = vd9Var.f36924n;
                        if (str11 != null) {
                            return str11.length() == 0 ? "" : str10.substring(nl8.m7651m0(str10, ':', vd9Var.f36928r.f7443i.length() + 3, 4) + 1, nl8.m7651m0(str10, '@', 0, 6));
                        }
                        return null;
                    default:
                        String str12 = vd9Var.f36926p;
                        int iM7651m4 = nl8.m7651m0(str12, '#', 0, 6) + 1;
                        return iM7651m4 != 0 ? str12.substring(iM7651m4) : "";
                }
            }
        });
        this.f36932v = new rp8(new w73(this) { // from class: td9

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ vd9 f33788j;

            {
                this.f33788j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b5 = b2;
                vd9 vd9Var = this.f33788j;
                switch (b5) {
                    case 0:
                        String str6 = vd9Var.f36926p;
                        int iM7651m0 = nl8.m7651m0(str6, '?', 0, 6) + 1;
                        if (iM7651m0 == 0) {
                            return "";
                        }
                        int iM7651m1 = nl8.m7651m0(str6, '#', iM7651m0, 4);
                        return iM7651m1 == -1 ? str6.substring(iM7651m0) : str6.substring(iM7651m0, iM7651m1);
                    case 1:
                        String str7 = vd9Var.f36926p;
                        int iM7651m2 = nl8.m7651m0(str7, '/', vd9Var.f36928r.f7443i.length() + 3, 4);
                        if (iM7651m2 == -1) {
                            return "";
                        }
                        int iM7651m3 = nl8.m7651m0(str7, '#', iM7651m2, 4);
                        return iM7651m3 == -1 ? str7.substring(iM7651m2) : str7.substring(iM7651m2, iM7651m3);
                    case 2:
                        String str8 = vd9Var.f36926p;
                        String str9 = vd9Var.f36923m;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        int length = vd9Var.f36928r.f7443i.length() + 3;
                        return str8.substring(length, nl8.m7653o0(str8, new char[]{':', '@'}, length, false));
                    case 3:
                        String str10 = vd9Var.f36926p;
                        String str11 = vd9Var.f36924n;
                        if (str11 != null) {
                            return str11.length() == 0 ? "" : str10.substring(nl8.m7651m0(str10, ':', vd9Var.f36928r.f7443i.length() + 3, 4) + 1, nl8.m7651m0(str10, '@', 0, 6));
                        }
                        return null;
                    default:
                        String str12 = vd9Var.f36926p;
                        int iM7651m4 = nl8.m7651m0(str12, '#', 0, 6) + 1;
                        return iM7651m4 != 0 ? str12.substring(iM7651m4) : "";
                }
            }
        });
        final byte b5 = 4;
        this.f36933w = new rp8(new w73(this) { // from class: td9

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ vd9 f33788j;

            {
                this.f33788j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b6 = b5;
                vd9 vd9Var = this.f33788j;
                switch (b6) {
                    case 0:
                        String str6 = vd9Var.f36926p;
                        int iM7651m0 = nl8.m7651m0(str6, '?', 0, 6) + 1;
                        if (iM7651m0 == 0) {
                            return "";
                        }
                        int iM7651m1 = nl8.m7651m0(str6, '#', iM7651m0, 4);
                        return iM7651m1 == -1 ? str6.substring(iM7651m0) : str6.substring(iM7651m0, iM7651m1);
                    case 1:
                        String str7 = vd9Var.f36926p;
                        int iM7651m2 = nl8.m7651m0(str7, '/', vd9Var.f36928r.f7443i.length() + 3, 4);
                        if (iM7651m2 == -1) {
                            return "";
                        }
                        int iM7651m3 = nl8.m7651m0(str7, '#', iM7651m2, 4);
                        return iM7651m3 == -1 ? str7.substring(iM7651m2) : str7.substring(iM7651m2, iM7651m3);
                    case 2:
                        String str8 = vd9Var.f36926p;
                        String str9 = vd9Var.f36923m;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        int length = vd9Var.f36928r.f7443i.length() + 3;
                        return str8.substring(length, nl8.m7653o0(str8, new char[]{':', '@'}, length, false));
                    case 3:
                        String str10 = vd9Var.f36926p;
                        String str11 = vd9Var.f36924n;
                        if (str11 != null) {
                            return str11.length() == 0 ? "" : str10.substring(nl8.m7651m0(str10, ':', vd9Var.f36928r.f7443i.length() + 3, 4) + 1, nl8.m7651m0(str10, '@', 0, 6));
                        }
                        return null;
                    default:
                        String str12 = vd9Var.f36926p;
                        int iM7651m4 = nl8.m7651m0(str12, '#', 0, 6) + 1;
                        return iM7651m4 != 0 ? str12.substring(iM7651m4) : "";
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final String m11001a() {
        return (String) this.f36929s.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final int m11002b() {
        int i = this.f36920j;
        Integer numValueOf = Integer.valueOf(i);
        if (i == 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : this.f36928r.f7444j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vd9.class != obj.getClass()) {
            return false;
        }
        return this.f36926p.equals(((vd9) obj).f36926p);
    }

    public final int hashCode() {
        return this.f36926p.hashCode();
    }

    public final String toString() {
        return this.f36926p;
    }
}
