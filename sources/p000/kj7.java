package p000;

import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class kj7 implements jr1, hb7, zm3, o88, qw7, on1 {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ kj7 f18002j = new kj7((byte) 13);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18003i;

    public kj7(C0083c6 c0083c6) {
        this.f18003i = (byte) 7;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    public static sz8 m6317b(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return sz8.f33139m;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return sz8.f33138l;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return sz8.f33137k;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return sz8.f33140n;
            }
        } else if (str.equals("SSLv3")) {
            return sz8.f33141o;
        }
        fr2.m3618q("Unexpected TLS version: ".concat(str));
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final CharSequence m6318d(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // p000.o88
    /* JADX INFO: renamed from: a */
    public final ex2 mo2372a(dn8 dn8Var) {
        return new iw1(dn8Var, (byte) 12);
    }

    /* JADX INFO: renamed from: c */
    public boolean mo6319c(CharSequence charSequence) {
        return false;
    }

    @Override // p000.hb7
    public final Object get() {
        de7 de7Var = new de7((byte) 12);
        HashMap map = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            fr2.m3614m("Null flags");
            return null;
        }
        map.put(u37.f35054i, new cg0(30000L, 86400000L, set));
        if (set == null) {
            fr2.m3614m("Null flags");
            return null;
        }
        map.put(u37.f35056k, new cg0(1000L, 86400000L, set));
        if (set == null) {
            fr2.m3614m("Null flags");
            return null;
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(kx7.f18798j)));
        if (setUnmodifiableSet == null) {
            fr2.m3614m("Null flags");
            return null;
        }
        map.put(u37.f35055j, new cg0(86400000L, 86400000L, setUnmodifiableSet));
        if (map.keySet().size() >= u37.values().length) {
            return new bg0(de7Var, map);
        }
        fr2.m3619r("Not all priorities have been configured");
        return null;
    }

    @Override // p000.zm3
    public final i90 getKey() {
        return n58.f23298e;
    }

    @Override // p000.zm3
    /* JADX INFO: renamed from: h */
    public final void mo6320h(Object obj, km3 km3Var) {
        n58 n58Var = (n58) obj;
        n58Var.getClass();
        bo3 bo3Var = km3Var.f18267l;
        hn2 hn2Var = bo3.f3009j;
        bo3Var.m99g(hn2Var, new jp3(n58Var, null));
        C0813vw c0813vw = n58Var.f23301c;
        f84 f84Var = n58Var.f23299a;
        xk7 xk7Var = v58.f36629a;
        f84Var.getClass();
        bo3Var.m99g(hn2Var, new t58(c0813vw, f84Var, null));
        C0958zt c0958zt = zo3.f43680b;
        zo3 zo3Var = (zo3) an3.m423a(km3Var);
        zo3Var.f43682a.add(new u58(c0813vw, f84Var, km3Var, null));
    }

    @Override // p000.on1
    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object mo127j(z3a z3aVar) {
        Intent intent = (Intent) ((Bundle) z3aVar.m12879g()).getParcelable("notification_data");
        if (intent != null) {
            return new jb1(intent);
        }
        return null;
    }

    @Override // p000.zm3
    /* JADX INFO: renamed from: n */
    public final Object mo6321n(y73 y73Var) {
        o58 o58Var = new o58();
        o58Var.f24860a = "";
        o58Var.f24861b = wn2.f38991i;
        y73Var.mo37c(o58Var);
        return new n58(o58Var);
    }

    @Override // p000.qw7
    /* JADX INFO: renamed from: o */
    public final Object mo2259o(Object obj) {
        gm7 gm7Var;
        List list = (List) obj;
        Object obj2 = list.get(0);
        obj2.getClass();
        int iIntValue = ((Integer) obj2).intValue();
        Object obj3 = list.get(1);
        obj3.getClass();
        int iIntValue2 = ((Integer) obj3).intValue();
        Object obj4 = list.get(2);
        obj4.getClass();
        int iIntValue3 = ((Integer) obj4).intValue();
        bp4 bp4VarM13037p = zl5.m13037p();
        int i = 3;
        while (true) {
            int i2 = iIntValue2 + 3;
            gm7Var = qx8.f29537i;
            if (i >= i2) {
                break;
            }
            bp4VarM13037p.add(gm7Var.mo2259o(list.get(i)));
            i++;
        }
        bp4 bp4VarM13034m = zl5.m13034m(bp4VarM13037p);
        bp4 bp4VarM13037p2 = zl5.m13037p();
        while (i < iIntValue2 + iIntValue3 + 3) {
            bp4VarM13037p2.add(gm7Var.mo2259o(list.get(i)));
            i++;
        }
        return new xb9(iIntValue, bp4VarM13034m, zl5.m13034m(bp4VarM13037p2));
    }

    public final String toString() {
        switch (this.f18003i) {
            case 1:
                int iHashCode = hashCode();
                vv6.m11125k(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return "CreationExtras.Key@" + string + '<' + fk7.m3566a(nw7.class).m8338d() + '>';
            case 4:
                return "SharingStarted.Lazily";
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return "ReusedSlotId";
            case 11:
                int iHashCode2 = hashCode();
                vv6.m11125k(16);
                String string2 = Integer.toString(iHashCode2, 16);
                string2.getClass();
                return "CreationExtras.Key@" + string2 + '<' + fk7.m3566a(Application.class).m8338d() + '>';
            default:
                return super.toString();
        }
    }

    @Override // p000.qw7
    /* JADX INFO: renamed from: v */
    public final Object mo2266v(gv7 gv7Var, Object obj) {
        gm7 gm7Var;
        xb9 xb9Var = (xb9) obj;
        bp4 bp4VarM13037p = zl5.m13037p();
        bp4VarM13037p.add(Integer.valueOf(xb9Var.f40077a));
        de8 de8Var = xb9Var.f40078b;
        bp4VarM13037p.add(Integer.valueOf(de8Var.size()));
        de8 de8Var2 = xb9Var.f40079c;
        bp4VarM13037p.add(Integer.valueOf(de8Var2.size()));
        int size = de8Var.size();
        int i = 0;
        while (true) {
            gm7Var = qx8.f29537i;
            if (i >= size) {
                break;
            }
            bp4VarM13037p.add(gm7Var.mo2266v(gv7Var, de8Var.get(i)));
            i++;
        }
        int size2 = de8Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            bp4VarM13037p.add(gm7Var.mo2266v(gv7Var, de8Var2.get(i2)));
        }
        return zl5.m13034m(bp4VarM13037p);
    }

    public /* synthetic */ kj7(byte b) {
        this.f18003i = b;
    }
}
