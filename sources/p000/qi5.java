package p000;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qi5 {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ int f28866m = 0;

    /* JADX INFO: renamed from: i */
    public final String f28867i;

    /* JADX INFO: renamed from: j */
    public final C0628qx f28868j;

    /* JADX INFO: renamed from: k */
    public ti5 f28869k;

    /* JADX INFO: renamed from: l */
    public final jf8 f28870l;

    public qi5(tj5 tj5Var) {
        LinkedHashMap linkedHashMap = uj5.f35777b;
        this.f28867i = tt4.m10397w(tj5Var.getClass());
        C0628qx c0628qx = new C0628qx();
        c0628qx.f29493b = this;
        c0628qx.f29494c = new ArrayList();
        c0628qx.f29495d = new LinkedHashMap();
        this.f28868j = c0628qx;
        this.f28870l = new jf8(0);
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m8723a(Bundle bundle) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f28868j.f29495d;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        Bundle bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            ((ai5) entry.getValue()).getClass();
            str.getClass();
        }
        if (bundle != null) {
            bundleM2493l.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str2 = (String) entry2.getKey();
                ai5 ai5Var = (ai5) entry2.getValue();
                boolean z = ai5Var.f859d;
                jj5 jj5Var = ai5Var.f856a;
                if (!z) {
                    str2.getClass();
                    if (ai5Var.f857b || !bundleM2493l.containsKey(str2) || !bv4.m1358z(str2, bundleM2493l)) {
                        try {
                            jj5Var.mo4572a(str2, bundleM2493l);
                        } catch (IllegalStateException unused) {
                        }
                    }
                    b85.m944n(ov6.m8188p("Wrong argument type for '", str2, "' in argument savedState. "), jj5Var.mo4115b(), " expected.");
                    return null;
                }
            }
        }
        return bundleM2493l;
    }

    /* JADX INFO: renamed from: c */
    public final Map m8724c() {
        return s05.m9497L((LinkedHashMap) this.f28868j.f29495d);
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this != obj) {
            if (obj != null && (obj instanceof qi5)) {
                C0628qx c0628qx = this.f28868j;
                ArrayList arrayList = (ArrayList) c0628qx.f29494c;
                qi5 qi5Var = (qi5) obj;
                jf8 jf8Var = qi5Var.f28870l;
                C0628qx c0628qx2 = qi5Var.f28868j;
                boolean zEquals = arrayList.equals((ArrayList) c0628qx2.f29494c);
                jf8 jf8Var2 = this.f28870l;
                if (jf8Var2.m5694e() != jf8Var.m5694e()) {
                    z = false;
                    break;
                }
                Iterator it = ((ll1) d48.m2222C0(new kf8(jf8Var2))).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    int iIntValue = ((Number) it.next()).intValue();
                    if (!z14.m12812k(j15.m5455k(jf8Var2, iIntValue), j15.m5455k(jf8Var, iIntValue))) {
                        z = false;
                        break;
                    }
                }
                if (m8724c().size() != qi5Var.m8724c().size()) {
                    z2 = false;
                    break;
                }
                Iterator it2 = ((Iterable) xb1.m12047Z(m8724c().entrySet()).f28179b).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = true;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!qi5Var.m8724c().containsKey(entry.getKey()) || !z14.m12812k(qi5Var.m8724c().get(entry.getKey()), entry.getValue())) {
                        z2 = false;
                        break;
                    }
                }
                if (c0628qx.f29492a != c0628qx2.f29492a || !z14.m12812k((String) c0628qx.f29496e, (String) c0628qx2.f29496e) || !zEquals || !z || !z2) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final String m8725f() {
        return (String) this.f28868j.f29496e;
    }

    /* JADX INFO: renamed from: g */
    public pi5 mo8726g(j05 j05Var) {
        boolean zM12222d;
        xk7 xk7Var;
        b15 b15VarM12221c;
        C0628qx c0628qx = this.f28868j;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c0628qx.f29495d;
        Uri uri = (Uri) j05Var.f15462j;
        ArrayList arrayList = (ArrayList) c0628qx.f29494c;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        pi5 pi5Var = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oi5 oi5Var = (oi5) obj;
            oi5Var.getClass();
            rp8 rp8Var = oi5Var.f25492d;
            if (((xk7) rp8Var.getValue()) == null) {
                zM12222d = true;
            } else if (uri == null) {
                zM12222d = false;
            } else {
                xk7 xk7Var2 = (xk7) rp8Var.getValue();
                xk7Var2.getClass();
                zM12222d = xk7Var2.m12222d(uri.toString());
            }
            if (zM12222d) {
                Bundle bundleM8038d = uri != null ? oi5Var.m8038d(uri, linkedHashMap) : null;
                int iM8036b = oi5Var.m8036b(uri);
                String str = (String) j05Var.f15463k;
                boolean z = str != null && str.equals(null);
                if (bundleM8038d == null) {
                    if (z) {
                        Bundle bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
                        if (uri != null && (xk7Var = (xk7) rp8Var.getValue()) != null && (b15VarM12221c = xk7Var.m12221c(uri.toString())) != null) {
                            oi5Var.m8039e(b15VarM12221c, bundleM2493l, linkedHashMap);
                            if (((Boolean) oi5Var.f25493e.getValue()).booleanValue()) {
                                oi5Var.m8040f(uri, bundleM2493l, linkedHashMap);
                            }
                        }
                        if (s05.m9524w(linkedHashMap, new mi5(bundleM2493l, (byte) 1)).isEmpty()) {
                        }
                    }
                }
                pi5 pi5Var2 = new pi5((qi5) c0628qx.f29493b, bundleM8038d, oi5Var.f25500l, iM8036b, z);
                if (pi5Var == null || pi5Var2.compareTo(pi5Var) > 0) {
                    pi5Var = pi5Var2;
                }
            }
        }
        return pi5Var;
    }

    public int hashCode() {
        C0628qx c0628qx = this.f28868j;
        int i = c0628qx.f29492a * 31;
        String str = (String) c0628qx.f29496e;
        int iHashCode = i + (str != null ? str.hashCode() : 0);
        ArrayList arrayList = (ArrayList) c0628qx.f29494c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            iHashCode = (((oi5) obj).f25489a.hashCode() + (iHashCode * 31)) * 961;
        }
        jf8 jf8Var = this.f28870l;
        jf8Var.getClass();
        if (jf8Var.m5694e() > 0) {
            jf8Var.m5695f(0).getClass();
            px7.m8567c();
            return 0;
        }
        for (String str2 : m8724c().keySet()) {
            int iM11684c = wv8.m11684c(iHashCode * 31, str2, 31);
            Object obj2 = m8724c().get(str2);
            iHashCode = iM11684c + (obj2 != null ? obj2.hashCode() : 0);
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("(0x");
        C0628qx c0628qx = this.f28868j;
        c0628qx.getClass();
        sb.append(Integer.toHexString(c0628qx.f29492a));
        sb.append(")");
        String str = (String) c0628qx.f29496e;
        if (str != null && !nl8.m7654p0(str)) {
            sb.append(" route=");
            sb.append((String) c0628qx.f29496e);
        }
        return sb.toString();
    }
}
