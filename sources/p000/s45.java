package p000;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s45 {

    /* JADX INFO: renamed from: g */
    public static final s45 f31557g = new xg1().m12129h();

    /* JADX INFO: renamed from: h */
    public static final String f31558h = "0";

    /* JADX INFO: renamed from: i */
    public static final String f31559i = "1";

    /* JADX INFO: renamed from: j */
    public static final String f31560j = "2";

    /* JADX INFO: renamed from: k */
    public static final String f31561k = "3";

    /* JADX INFO: renamed from: l */
    public static final String f31562l = "4";

    /* JADX INFO: renamed from: m */
    public static final String f31563m = "5";

    /* JADX INFO: renamed from: a */
    public final String f31564a;

    /* JADX INFO: renamed from: b */
    public final n45 f31565b;

    /* JADX INFO: renamed from: c */
    public final m45 f31566c;

    /* JADX INFO: renamed from: d */
    public final w45 f31567d;

    /* JADX INFO: renamed from: e */
    public final i45 f31568e;

    /* JADX INFO: renamed from: f */
    public final o45 f31569f;

    public s45(String str, i45 i45Var, n45 n45Var, m45 m45Var, w45 w45Var, o45 o45Var) {
        this.f31564a = str;
        this.f31565b = n45Var;
        this.f31566c = m45Var;
        this.f31567d = w45Var;
        this.f31568e = i45Var;
        this.f31569f = o45Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Cloneable] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX INFO: renamed from: a */
    public static s45 m9583a(int i, Bundle bundle) {
        i45 i45Var;
        o45 o45Var;
        Map mapM8130a;
        k45 k45Var;
        fl7 fl7VarM11800v;
        fl7 fl7VarM11800v2;
        n45 n45Var;
        String string = bundle.getString(f31558h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(f31559i);
        m45 m45VarM7104a = bundle2 == null ? m45.f20843f : m45.m7104a(bundle2);
        Bundle bundle3 = bundle.getBundle(f31560j);
        w45 w45VarM11336a = bundle3 == null ? w45.f38114M : w45.m11336a(i, bundle3);
        Bundle bundle4 = bundle.getBundle(f31561k);
        if (bundle4 == null) {
            i45Var = i45.f13743r;
        } else {
            g45 g45Var = new g45();
            String str = h45.f12148j;
            h45 h45Var = h45.f12147i;
            long j = h45Var.f12156a;
            long j2 = h45Var.f12159d;
            long j3 = h45Var.f12157b;
            long jM3528c = fh9.m3528c(bundle4.getLong(str, j));
            du4.m2555o(jM3528c >= 0);
            g45Var.f10487a = jM3528c;
            long jM3528c2 = fh9.m3528c(bundle4.getLong(h45.f12149k, h45Var.f12158c));
            du4.m2555o(jM3528c2 == Long.MIN_VALUE || jM3528c2 >= 0);
            g45Var.f10488b = jM3528c2;
            g45Var.f10489c = bundle4.getBoolean(h45.f12150l, h45Var.f12160e);
            g45Var.f10490d = bundle4.getBoolean(h45.f12151m, h45Var.f12161f);
            g45Var.f10491e = bundle4.getBoolean(h45.f12152n, h45Var.f12162g);
            g45Var.f10492f = bundle4.getBoolean(h45.f12155q, h45Var.f12163h);
            long j4 = bundle4.getLong(h45.f12153o, j3);
            if (j4 != j3) {
                du4.m2555o(j4 >= 0);
                g45Var.f10487a = j4;
            }
            long j5 = bundle4.getLong(h45.f12154p, j2);
            if (j5 != j2) {
                du4.m2555o(j5 == Long.MIN_VALUE || j5 >= 0);
                g45Var.f10488b = j5;
            }
            i45Var = new i45(g45Var);
        }
        i45 i45Var2 = i45Var;
        Bundle bundle5 = bundle.getBundle(f31562l);
        if (bundle5 == null) {
            o45Var = o45.f24819d;
        } else {
            j05 j05Var = new j05((byte) 1, false);
            j05Var.f15462j = (Uri) bundle5.getParcelable(o45.f24820e);
            j05Var.f15463k = bundle5.getString(o45.f24821f);
            j05Var.f15464l = fh9.m3526a(bundle5.getBundle(o45.f24822g));
            o45Var = new o45(j05Var);
        }
        o45 o45Var2 = o45Var;
        Bundle bundle6 = bundle.getBundle(f31563m);
        f45 f45Var = null;
        if (bundle6 == null) {
            n45Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(n45.f23231k);
            if (bundle7 == null) {
                k45Var = null;
            } else {
                String string2 = bundle7.getString(k45.f17277i);
                string2.getClass();
                UUID uuidFromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(k45.f17278j);
                String str2 = k45.f17279k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str2);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    mapM8130a = kl7.f18250o;
                } else {
                    HashMap map = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str3 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str3);
                            if (string3 != null) {
                                map.put(str3, string3);
                            }
                        }
                    }
                    mapM8130a = os3.m8130a(map);
                }
                boolean z = bundle7.getBoolean(k45.f17280l, false);
                boolean z2 = bundle7.getBoolean(k45.f17281m, false);
                boolean z3 = bundle7.getBoolean(k45.f17282n, false);
                String str4 = k45.f17283o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str4);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                ms3 ms3VarM7321k = ms3.m7321k(arrayList);
                byte[] byteArray = bundle7.getByteArray(k45.f17284p);
                j45 j45Var = new j45();
                j45Var.f15693d = uuidFromString;
                j45Var.f15694e = uri;
                j45Var.f15695f = os3.m8130a(mapM8130a);
                j45Var.f15690a = z;
                j45Var.f15692c = z3;
                j45Var.f15691b = z2;
                j45Var.f15696g = ms3.m7321k(ms3VarM7321k);
                j45Var.f15697h = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : 0;
                k45Var = new k45(j45Var);
            }
            Bundle bundle10 = bundle6.getBundle(n45.f23232l);
            if (bundle10 != null) {
                Uri uri2 = (Uri) bundle10.getParcelable(f45.f8798b);
                uri2.getClass();
                rg2 rg2Var = new rg2((byte) 14);
                rg2Var.f30433j = uri2;
                f45Var = new f45(rg2Var);
            }
            f45 f45Var2 = f45Var;
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(n45.f23233m);
            if (parcelableArrayList == null) {
                js3 js3Var = ms3.f22705j;
                fl7VarM11800v = fl7.f9570m;
            } else {
                fl7VarM11800v = x11.m11800v(new qt1((byte) 6), parcelableArrayList);
            }
            fl7 fl7Var = fl7VarM11800v;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(n45.f23235o);
            if (parcelableArrayList2 == null) {
                js3 js3Var2 = ms3.f22705j;
                fl7VarM11800v2 = fl7.f9570m;
            } else {
                fl7VarM11800v2 = x11.m11800v(new qt1((byte) 7), parcelableArrayList2);
            }
            fl7 fl7Var2 = fl7VarM11800v2;
            long j6 = bundle6.getLong(n45.f23236p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(n45.f23229i);
            uri3.getClass();
            n45Var = new n45(uri3, bundle6.getString(n45.f23230j), k45Var, f45Var2, fl7Var, bundle6.getString(n45.f23234n), fl7Var2, j6);
        }
        return new s45(string, i45Var2, n45Var, m45VarM7104a, w45VarM11336a, o45Var2);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m9584b(int i, boolean z) {
        n45 n45Var;
        Bundle bundle = new Bundle();
        String str = this.f31564a;
        if (!str.equals("")) {
            bundle.putString(f31558h, str);
        }
        m45 m45Var = m45.f20843f;
        m45 m45Var2 = this.f31566c;
        if (!m45Var2.equals(m45Var)) {
            bundle.putBundle(f31559i, m45Var2.m7105b());
        }
        w45 w45Var = w45.f38114M;
        w45 w45Var2 = this.f31567d;
        if (!w45Var2.equals(w45Var)) {
            bundle.putBundle(f31560j, w45Var2.m11337b(i));
        }
        h45 h45Var = h45.f12147i;
        i45 i45Var = this.f31568e;
        if (!i45Var.equals(h45Var)) {
            Bundle bundle2 = new Bundle();
            long j = i45Var.f12156a;
            if (j != h45Var.f12156a) {
                bundle2.putLong(h45.f12148j, j);
            }
            long j2 = i45Var.f12158c;
            if (j2 != h45Var.f12158c) {
                bundle2.putLong(h45.f12149k, j2);
            }
            long j3 = i45Var.f12157b;
            if (j3 != h45Var.f12157b) {
                bundle2.putLong(h45.f12153o, j3);
            }
            long j4 = i45Var.f12159d;
            if (j4 != h45Var.f12159d) {
                bundle2.putLong(h45.f12154p, j4);
            }
            boolean z2 = i45Var.f12160e;
            if (z2 != h45Var.f12160e) {
                bundle2.putBoolean(h45.f12150l, z2);
            }
            boolean z3 = i45Var.f12161f;
            if (z3 != h45Var.f12161f) {
                bundle2.putBoolean(h45.f12151m, z3);
            }
            boolean z4 = i45Var.f12162g;
            if (z4 != h45Var.f12162g) {
                bundle2.putBoolean(h45.f12152n, z4);
            }
            boolean z5 = i45Var.f12163h;
            if (z5 != h45Var.f12163h) {
                bundle2.putBoolean(h45.f12155q, z5);
            }
            bundle.putBundle(f31561k, bundle2);
        }
        o45 o45Var = o45.f24819d;
        o45 o45Var2 = this.f31569f;
        if (!o45Var2.equals(o45Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = o45Var2.f24823a;
            if (uri != null) {
                bundle3.putParcelable(o45.f24820e, uri);
            }
            String str2 = o45Var2.f24824b;
            if (str2 != null) {
                bundle3.putString(o45.f24821f, str2);
            }
            Bundle bundle4 = o45Var2.f24825c;
            if (bundle4 != null) {
                bundle3.putBundle(o45.f24822g, bundle4);
            }
            bundle.putBundle(f31562l, bundle3);
        }
        if (z && (n45Var = this.f31565b) != null) {
            fl7 fl7Var = n45Var.f23243g;
            List list = n45Var.f23241e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(n45.f23229i, n45Var.f23237a);
            String str3 = n45Var.f23238b;
            if (str3 != null) {
                bundle5.putString(n45.f23230j, str3);
            }
            k45 k45Var = n45Var.f23239c;
            if (k45Var != null) {
                String str4 = n45.f23231k;
                ms3 ms3Var = k45Var.f17291g;
                os3 os3Var = k45Var.f17287c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(k45.f17277i, k45Var.f17285a.toString());
                Uri uri2 = k45Var.f17286b;
                if (uri2 != null) {
                    bundle6.putParcelable(k45.f17278j, uri2);
                }
                if (!os3Var.isEmpty()) {
                    String str5 = k45.f17279k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : os3Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = k45Var.f17288d;
                if (z6) {
                    bundle6.putBoolean(k45.f17280l, z6);
                }
                boolean z7 = k45Var.f17289e;
                if (z7) {
                    bundle6.putBoolean(k45.f17281m, z7);
                }
                boolean z8 = k45Var.f17290f;
                if (z8) {
                    bundle6.putBoolean(k45.f17282n, z8);
                }
                if (!ms3Var.isEmpty()) {
                    bundle6.putIntegerArrayList(k45.f17283o, new ArrayList<>(ms3Var));
                }
                byte[] bArr = k45Var.f17292h;
                if (bArr != null) {
                    bundle6.putByteArray(k45.f17284p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            f45 f45Var = n45Var.f23240d;
            if (f45Var != null) {
                String str6 = n45.f23232l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(f45.f8798b, f45Var.f8799a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(n45.f23233m, x11.m11777N(list, new qt1((byte) 4)));
            }
            String str7 = n45Var.f23242f;
            if (str7 != null) {
                bundle5.putString(n45.f23234n, str7);
            }
            if (!fl7Var.isEmpty()) {
                bundle5.putParcelableArrayList(n45.f23235o, x11.m11777N(fl7Var, new qt1((byte) 5)));
            }
            long j5 = n45Var.f23244h;
            if (j5 != -9223372036854775807L) {
                bundle5.putLong(n45.f23236p, j5);
            }
            bundle.putBundle(f31563m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s45)) {
            return false;
        }
        s45 s45Var = (s45) obj;
        return Objects.equals(this.f31564a, s45Var.f31564a) && this.f31568e.equals(s45Var.f31568e) && Objects.equals(this.f31565b, s45Var.f31565b) && this.f31566c.equals(s45Var.f31566c) && Objects.equals(this.f31567d, s45Var.f31567d) && this.f31569f.equals(s45Var.f31569f);
    }

    public final int hashCode() {
        int iHashCode = this.f31564a.hashCode() * 31;
        n45 n45Var = this.f31565b;
        return this.f31569f.hashCode() + ((this.f31567d.hashCode() + ((this.f31568e.hashCode() + ((this.f31566c.hashCode() + ((iHashCode + (n45Var != null ? n45Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
