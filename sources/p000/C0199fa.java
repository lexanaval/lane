package p000;

import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: fa */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0199fa implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9053i;

    /* JADX INFO: renamed from: j */
    public final Object f9054j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f9055k;

    public /* synthetic */ C0199fa(Object obj, Object obj2, byte b) {
        this.f9053i = b;
        this.f9054j = obj;
        this.f9055k = obj2;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() throws Throwable {
        Throwable th;
        zq2 zq2Var;
        byte b = this.f9053i;
        IOException e = null;
        boolean zBooleanValue = true;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f9054j;
        Object obj2 = this.f9055k;
        switch (b) {
            case 0:
                ((y73) obj).mo37c(((C0716t9) obj2).f33562a);
                return dc9Var;
            case 1:
                ((y73) obj).mo37c(((C0568pa) obj2).f26978a);
                return dc9Var;
            case 2:
                ((y73) obj).mo37c(((ol7) obj2).f25851a);
                return dc9Var;
            case 3:
                ((y73) obj).mo37c(((wa4) obj2).f38438b);
                return dc9Var;
            case 4:
                ((y73) obj).mo37c(((kl0) obj2).f18227a);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((y73) obj).mo37c((lo0) obj2);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                pl3 pl3Var = (pl3) obj2;
                sl3 sl3Var = (sl3) obj;
                zq2 zq2Var2 = zq2.f43748m;
                try {
                    try {
                        if (!sl3Var.m9889f(true, this)) {
                            throw new IOException("Required SETTINGS preface not received");
                        }
                        do {
                            try {
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } while (sl3Var.m9889f(false, this));
                        zq2Var = zq2.f43746k;
                        try {
                            try {
                                pl3Var.m8442f(zq2Var, zq2.f43751p, null);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            zq2 zq2Var3 = zq2.f43747l;
                            pl3Var.m8442f(zq2Var3, zq2Var3, e);
                        }
                        ux9.m10819b(sl3Var);
                        return dc9Var;
                    } catch (IOException e3) {
                        e = e3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                zq2Var = zq2Var2;
                pl3Var.m8442f(zq2Var, zq2Var2, e);
                ux9.m10819b(sl3Var);
                throw th;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                String str = ((jk4) obj2).f16351a;
                if (str != null) {
                    ((y73) obj).mo37c(str);
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((y73) obj).mo37c((tk4) obj2);
                return dc9Var;
            case 9:
                ((y73) obj).mo37c((um4) obj2);
                return dc9Var;
            case 10:
                ((y73) obj).mo37c((lp5) obj2);
                return dc9Var;
            case 11:
                ((y73) obj).mo37c((j39) obj2);
                return dc9Var;
            case 12:
                ((y73) obj).mo37c((eb2) obj2);
                return dc9Var;
            case 13:
                ((y73) obj).mo37c(((ls5) obj2).f20328a);
                return dc9Var;
            case 14:
                ((y73) obj).mo37c((s39) obj2);
                return dc9Var;
            case 15:
                ((ef5) obj2).setValue(((d16) obj).f5358a);
                return dc9Var;
            case 16:
                ((ef5) obj2).setValue(((re9) obj).f30389g);
                return dc9Var;
            case 17:
                sq6 sq6Var = (sq6) obj;
                String str2 = ((j39) obj2).f15651a;
                str2.getClass();
                mg8 mg8Var = sq6Var.f32737c;
                rq6 rq6Var = (rq6) mg8Var.getValue();
                boolean z = rq6Var.f31008a;
                Set set = rq6Var.f31009b;
                if (z && !rq6Var.f31012e && !rq6Var.f31011d && !nl8.m7654p0(str2)) {
                    LinkedHashSet linkedHashSetM4845o = set.contains(str2) ? i15.m4845o(set, str2) : i15.m4849s(set, str2);
                    mg8Var.m7181m(null, rq6.m9409a(rq6Var, linkedHashSetM4845o, !linkedHashSetM4845o.isEmpty() && linkedHashSetM4845o.equals(sq6Var.f32740f), null, 25));
                }
                return dc9Var;
            case 18:
                w87 w87Var = (w87) obj2;
                ((m83) obj).mo5o(w87Var.f38364a, w87Var.f38368e);
                return dc9Var;
            case 19:
                ((y73) obj).mo37c((String) obj2);
                return dc9Var;
            case 20:
                ((y73) obj).mo37c((jz7) obj2);
                return dc9Var;
            case 21:
                String str3 = ((ke1) obj2).f17714a;
                str3.getClass();
                c39 c39Var = ((c29) obj).f3579a.f10452b;
                c39Var.getClass();
                str3.getClass();
                c39Var.m1533O();
                l19 l19Var = (l19) ((d39) c39Var.f3658j.getValue()).f5457k.get(str3);
                if (l19Var != null && c39Var.f3659k.f36466a != null && l19Var.f18944a && !l19Var.f18946c && !l19Var.f18947d) {
                    Boolean bool = (Boolean) c39Var.f3643M.get(str3);
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else if (c39Var.f3641K.containsKey(str3)) {
                        zBooleanValue = false;
                    }
                    c39Var.m1519A(str3, zBooleanValue);
                }
                return dc9Var;
            case 22:
                String str4 = ((me1) obj2).f22104a;
                str4.getClass();
                c39 c39Var2 = ((c29) obj).f3579a.f10452b;
                c39Var2.getClass();
                str4.getClass();
                c39Var2.m1533O();
                l19 l19Var2 = (l19) ((d39) c39Var2.f3658j.getValue()).f5457k.get(str4);
                if (l19Var2 != null && c39Var2.f3659k.f36466a != null && l19Var2.f18944a && l19Var2.f18949f && !l19Var2.f18946c && !l19Var2.f18947d) {
                    c39Var2.m1519A(str4, false);
                }
                return dc9Var;
            default:
                int i = le9.f19655c;
                ((ef5) obj2).setValue((String) obj);
                return dc9Var;
        }
    }

    public /* synthetic */ C0199fa(Object obj, Object obj2, boolean z, byte b) {
        this.f9053i = b;
        this.f9055k = obj;
        this.f9054j = obj2;
    }
}
