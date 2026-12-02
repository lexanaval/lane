package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.os.Bundle;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cr4 {

    /* JADX INFO: renamed from: a */
    public static pr3 f4996a;

    /* JADX INFO: renamed from: A */
    public static final jk4 m2062A(za4 za4Var) {
        String str = za4Var.f43073b;
        String str2 = za4Var.f43072a;
        String str3 = za4Var.f43076e;
        String str4 = za4Var.f43079h;
        String str5 = za4Var.f43074c;
        int iM7754m = (int) nv4.m7754m(za4Var.f43083l.f41727b, 0L, 2147483647L);
        lk4 lk4Var = lk4.f19991l;
        gk4 gk4Var = new gk4(false, false, false, false, false, false, false, false, false);
        wn2 wn2Var = wn2.f38991i;
        return new jk4(str, str3, str2, str4, wn2Var, wn2Var, "", str5, iM7754m, 0L, "public", 0L, null, wn2Var, lk4Var, gk4Var, false);
    }

    /* JADX INFO: renamed from: B */
    public static final ImageDecoder.Source m2063B(jr3 jr3Var, yu5 yu5Var, boolean z) {
        hz5 hz5VarMo2381N;
        if (jr3Var.getFileSystem() == ku2.f18597i && (hz5VarMo2381N = jr3Var.mo2381N()) != null) {
            return ImageDecoder.createSource(hz5VarMo2381N.toFile());
        }
        mr9 mr9VarMo2383v = jr3Var.mo2383v();
        if (mr9VarMo2383v instanceof r70) {
            return ImageDecoder.createSource(yu5Var.f42367a.getAssets(), ((r70) mr9VarMo2383v).f30068p);
        }
        if ((mr9VarMo2383v instanceof im1) && Build.VERSION.SDK_INT >= 29) {
            try {
                AssetFileDescriptor assetFileDescriptor = ((im1) mr9VarMo2383v).f14762p;
                Os.lseek(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), OsConstants.SEEK_SET);
                return ImageDecoder.createSource(new m34(assetFileDescriptor, (byte) 1));
            } catch (ErrnoException unused) {
                return null;
            }
        }
        if (mr9VarMo2383v instanceof ro7) {
            ro7 ro7Var = (ro7) mr9VarMo2383v;
            if (ro7Var.f30890p.equals(yu5Var.f42367a.getPackageName())) {
                return ImageDecoder.createSource(yu5Var.f42367a.getResources(), ro7Var.f30891q);
            }
        }
        if (!(mr9VarMo2383v instanceof w21)) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30 || !z || ((w21) mr9VarMo2383v).f37985p.isDirect()) {
            return ImageDecoder.createSource(((w21) mr9VarMo2383v).f37985p);
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public static final void m2064C(StringBuilder sb, Iterator it, kj7 kj7Var) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(kj7.m6318d(entry.getKey()));
            sb.append(" : ");
            sb.append(kj7.m6318d(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(kj7.m6318d(entry2.getKey()));
                sb.append(" : ");
                sb.append(kj7.m6318d(entry2.getValue()));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m2065a(w73 w73Var, float f, n47 n47Var, k93 k93Var, int i) {
        n47 n47Var2;
        int i2;
        n47 n47Var3;
        w73Var.getClass();
        k93Var.m6067d0(-799264312);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6064c(f) ? 32 : 16) | 128;
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-897);
                    n47Var3 = (n47) x11.m11772I(fk7.m3566a(n47.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                }
            } else {
                k93Var.m6056W();
                i2 = i3 & (-897);
                n47Var3 = n47Var;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(n47Var3.f23246c, k93Var, 0);
            boolean zM6074h = k93Var.m6074h(n47Var3);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6074h || objM6051Q == c0769up) {
                objM6051Q = new C0935z6(n47Var3, null, (byte) 21);
                k93Var.m6083l0(objM6051Q);
            }
            ni0.m7556k((m83) objM6051Q, k93Var, n47Var3);
            l47 l47Var = (l47) ef5VarM3832u.getValue();
            boolean zM6074h2 = k93Var.m6074h(n47Var3);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q2 == c0769up) {
                uh6 uh6Var = new uh6(0, n47Var3, n47.class, "load", "load()V", 0, (byte) 23);
                k93Var.m6083l0(uh6Var);
                objM6051Q2 = uh6Var;
            }
            w73 w73Var2 = (w73) ((x83) objM6051Q2);
            boolean zM6074h3 = k93Var.m6074h(n47Var3);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q3 == c0769up) {
                objM6051Q3 = new zh6(2, n47Var3, n47.class, "setAudience", "setAudience(Lcom/skiy/lane/ui/screens/settings/PrivacySetting;Lcom/skiy/lane/data/model/PrivacyAudience;)V", 0, (byte) 16);
                k93Var.m6083l0(objM6051Q3);
            }
            int i4 = l47.f19122f;
            i47.m4874f(l47Var, w73Var, w73Var2, (m83) ((x83) objM6051Q3), f, null, null, k93Var, ((i2 << 3) & 112) | ((i2 << 9) & 57344));
            n47Var2 = n47Var3;
        } else {
            k93Var.m6056W();
            n47Var2 = n47Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0425lf(w73Var, f, n47Var2, i, (byte) 6);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m2066b(ob5 ob5Var, bh1 bh1Var, k93 k93Var, int i) {
        k93Var.m6067d0(-1854833411);
        int i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = C0801vk.f37201i;
                k93Var.m6083l0(objM6051Q);
            }
            s15 s15Var = (s15) objM6051Q;
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15Var);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            ml1.m7230r(6, bh1Var, k93Var, true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new c78(ob5Var, bh1Var, i, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m2067c(r49 r49Var, k93 k93Var, int i) {
        C0769up c0769up;
        w73 w73Var;
        r49 r49Var2 = r49Var;
        r49Var2.getClass();
        k93Var.m6067d0(1341874405);
        int i2 = (k93Var.m6070f(r49Var2) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            List list = (List) r49Var2.f29994b.getValue();
            if (list == null) {
                k93Var.m6065c0(-1775092209);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-1775092208);
                int i3 = i2 & 14;
                boolean z = i3 == 4;
                Object objM6051Q = k93Var.m6051Q();
                C0769up c0769up2 = ti1.f33974a;
                if (z || objM6051Q == c0769up2) {
                    c0769up = c0769up2;
                    bs7 bs7Var = new bs7(0, r49Var2, r49.class, "dismiss", "dismiss()V", 0, (byte) 21);
                    k93Var.m6083l0(bs7Var);
                    objM6051Q = bs7Var;
                } else {
                    c0769up = c0769up2;
                }
                w73 w73Var2 = (w73) ((x83) objM6051Q);
                boolean z2 = i3 == 4;
                Object objM6051Q2 = k93Var.m6051Q();
                if (z2 || objM6051Q2 == c0769up) {
                    w73Var = w73Var2;
                    r49Var2 = r49Var;
                    objM6051Q2 = new s49(1, r49Var2, r49.class, "select", "select(Ljava/lang/String;)V", 0, (byte) 0);
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    r49Var2 = r49Var;
                    w73Var = w73Var2;
                }
                AbstractC0865xa.m11991c(list, w73Var, (y73) ((x83) objM6051Q2), k93Var, 0);
                k93Var.m6090p(false);
            }
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new as8(r49Var2, i, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m2068d(uk5 uk5Var) {
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            return true;
        }
        return (uk5Var instanceof pk5) && zl5.m13005E(401, 403, 404).contains(Integer.valueOf(((pk5) uk5Var).f27406i));
    }

    /* JADX INFO: renamed from: e */
    public static final long m2069e(int i, int i2, p79 p79Var) {
        hx3 hx3Var;
        n79 n79Var;
        if (i == -1) {
            return (((long) i2) << 32) | 4294967295L;
        }
        boolean z = i > i2;
        q42 q42Var = p79Var.f26929d;
        y04 y04Var = (q42Var == null || (n79Var = (n79) q42Var.getValue()) == null) ? null : n79Var.f23405b;
        long jM12373a = y04Var != null ? y04Var.m12373a(i, false) : qr4.m8900c(i, i);
        long jM8329f = p79Var.m8329f(jM12373a);
        if (dx8.m2611d(jM12373a) && dx8.m2611d(jM8329f)) {
            hx3Var = hx3.f13429i;
        } else if (dx8.m2611d(jM12373a) || dx8.m2611d(jM8329f)) {
            hx3Var = (!dx8.m2611d(jM12373a) || dx8.m2611d(jM8329f)) ? hx3.f13432l : hx3.f13430j;
        } else {
            hx3Var = hx3.f13431k;
        }
        int iOrdinal = hx3Var.ordinal();
        xl9 xl9Var = xl9.f40582j;
        xl9 xl9Var2 = xl9.f40581i;
        if (iOrdinal == 0) {
            if (z) {
                xl9Var = xl9Var2;
            }
            return fy5.m3833v(i, xl9Var);
        }
        if (iOrdinal == 1) {
            if (z) {
                return i == ((int) (jM8329f >> 32)) ? fy5.m3833v(i, xl9Var2) : fy5.m3833v((int) (jM8329f & 4294967295L), xl9Var);
            }
            return i == ((int) (4294967295L & jM8329f)) ? fy5.m3833v(i, xl9Var) : fy5.m3833v((int) (jM8329f >> 32), xl9Var2);
        }
        if (iOrdinal == 2) {
            return z ? fy5.m3833v((int) (jM8329f & 4294967295L), xl9Var2) : fy5.m3833v((int) (jM8329f >> 32), xl9Var);
        }
        if (iOrdinal == 3) {
            return (((long) i) << 32) | 4294967295L;
        }
        fr2.m3615n();
        return 0L;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m2070f(uk5 uk5Var) {
        int i;
        if (!(uk5Var instanceof pk5) || (i = ((pk5) uk5Var).f27406i) == 401 || i == 429) {
            return false;
        }
        pk5 pk5Var = (pk5) uk5Var;
        return (pk5Var.f27406i == 403 && ul8.m10755S(pk5Var.f27409l, "PREMIUM_REQUIRED", true)) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public static Intent m2071g(Context context, int i, Bundle bundle, String str, Class cls) {
        du4.m2555o(m2080q(i));
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setData(n65.m7422b(str));
        intent.setComponent(new ComponentName(context, (Class<?>) cls));
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, i));
        return intent;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m2072h(String str, String str2) {
        str.getClass();
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                int i4 = i3 + 1;
                if (i3 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i2++;
                    } else if (cCharAt != ')' || (i2 = i2 - 1) != 0 || i3 == str.length() - 1) {
                    }
                    i++;
                    i3 = i4;
                }
            }
            if (i2 == 0) {
                return z14.m12812k(nl8.m7639L0(str.substring(1, str.length() - 1)).toString(), str2);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static final void m2073i(ku7 ku7Var, String str) {
        ku7Var.getClass();
        qu7 qu7VarMo2194W = ku7Var.mo2194W(str);
        try {
            qu7VarMo2194W.mo2568U();
            kf2.m6232l(qu7VarMo2194W, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kf2.m6232l(qu7VarMo2194W, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static final a74 m2074j(AbstractC0411l1 abstractC0411l1, yi1 yi1Var, String str) {
        a74 a74VarMo3869f = abstractC0411l1.mo3869f(yi1Var, str);
        if (a74VarMo3869f != null) {
            return a74VarMo3869f;
        }
        l14.m6450E(abstractC0411l1.mo3871h(), str);
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public static final a74 m2075k(AbstractC0411l1 abstractC0411l1, eo2 eo2Var, Object obj) {
        obj.getClass();
        a74 a74VarMo3870g = abstractC0411l1.mo3870g(eo2Var, obj);
        if (a74VarMo3870g != null) {
            return a74VarMo3870g;
        }
        p91 p91VarM3566a = fk7.m3566a(obj.getClass());
        p91 p91VarMo3871h = abstractC0411l1.mo3871h();
        p91VarMo3871h.getClass();
        String strM8338d = p91VarM3566a.m8338d();
        if (strM8338d == null) {
            strM8338d = String.valueOf(p91VarM3566a);
        }
        l14.m6450E(p91VarMo3871h, strM8338d);
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public static final double m2076l(double d) {
        return (((((8.0d * d) * d) * d) * d) + (d - (((6.0d * d) * d) * d))) - (((((3.0d * d) * d) * d) * d) * d);
    }

    /* JADX INFO: renamed from: m */
    public static final String m2077m(Collection collection) {
        return !collection.isEmpty() ? ol8.m8083I(xb1.m12066q0(collection, ",\n", "\n", "\n", null, 56)).concat("},") : " }";
    }

    /* JADX INFO: renamed from: o */
    public static final h12 m2078o(sw8 sw8Var, int i, int i2, int i3, long j, boolean z, boolean z2) {
        m28 m28Var;
        if (z) {
            m28Var = null;
        } else {
            int i4 = dx8.f6869c;
            int i5 = (int) (j >> 32);
            int i6 = (int) (4294967295L & j);
            m28Var = new m28(new l28(i5, rq4.m9400r(sw8Var, i5)), new l28(i6, rq4.m9400r(sw8Var, i6)), dx8.m2615h(j));
        }
        return new h12(z2, m28Var, new ob1(i, i2, i3, sw8Var));
    }

    /* JADX INFO: renamed from: p */
    public static final List m2079p(List list, za4 za4Var, List list2) {
        if (za4Var == null) {
            return list;
        }
        int iM9521t = s05.m9521t(yb1.m12566V(list, 10));
        if (iM9521t < 16) {
            iM9521t = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t);
        for (Object obj : list) {
            linkedHashMap.put(lq4.m6950j((j39) obj), obj);
        }
        HashSet hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            hashSet.add(lq4.m6950j((j39) it.next()));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            j39 j39Var = (j39) linkedHashMap.get(lq4.m6950j((j39) it2.next()));
            if (j39Var != null) {
                arrayList.add(j39Var);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (!hashSet.contains(lq4.m6950j((j39) obj2))) {
                arrayList2.add(obj2);
            }
        }
        return xb1.m12073x0(arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: q */
    public static boolean m2080q(int i) {
        return i == 87 || i == 88 || i == 86 || i == 90 || i == 89 || i == 85;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: r */
    public static final Object m2081r(v02 v02Var, pn1 pn1Var) {
        cj9 cj9Var;
        if (pn1Var instanceof cj9) {
            cj9Var = (cj9) pn1Var;
            int i = cj9Var.f4511m;
            if ((i & Integer.MIN_VALUE) != 0) {
                cj9Var.f4511m = i - Integer.MIN_VALUE;
            } else {
                cj9Var = new cj9(pn1Var);
            }
        } else {
            cj9Var = new cj9(pn1Var);
        }
        Object objM6230j = cj9Var.f4510l;
        int i2 = cj9Var.f4511m;
        boolean z = true;
        if (i2 == 0) {
            yy4.m12769w(objM6230j);
            if (z14.m12812k(v02Var.m10861e(), fp3.f9749k)) {
                cj9Var.f4511m = 1;
                objM6230j = kf2.m6230j(v02Var, z81.f43002a, cj9Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM6230j == ap1Var) {
                    return ap1Var;
                }
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(objM6230j);
        String string = nl8.m7639L0((String) objM6230j).toString();
        if (!z14.m12812k(string, "Logged") && !z14.m12812k(string, "Already logged")) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: s */
    public static final String m2082s(Collection collection) {
        return ol8.m8083I(xb1.m12066q0(collection, ",", null, null, null, 62)).concat(ol8.m8083I(" }"));
    }

    /* JADX INFO: renamed from: t */
    public static final String m2083t(Collection collection) {
        return ol8.m8083I(xb1.m12066q0(collection, ",", null, null, null, 62)).concat(ol8.m8083I("},"));
    }

    /* JADX INFO: renamed from: u */
    public static final String m2084u(jk4 jk4Var, za4 za4Var) {
        if (za4Var != null) {
            String lowerCase = nl8.m7639L0(za4Var.f43074c).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            return wv8.m11687f("album:", lowerCase, ":", za4Var.f43073b);
        }
        String lowerCase2 = nl8.m7639L0(jk4Var.f16358h).toString().toLowerCase(Locale.ROOT);
        lowerCase2.getClass();
        String str = jk4Var.f16351a;
        if (str == null) {
            str = "";
        }
        return wv8.m11687f("playlist:", lowerCase2, ":", str);
    }

    /* JADX INFO: renamed from: v */
    public static final String m2085v(uk5 uk5Var) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21362K8, new Object[0]);
        }
        return m2068d(uk5Var) ? jd4.m5641b(mc4.f21622be, new Object[0]) : jd4.m5641b(mc4.f21476S2, new Object[0]);
    }

    /* JADX INFO: renamed from: w */
    public static final String m2086w(uk5 uk5Var) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21294G0, new Object[0]);
        }
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            return jd4.m5641b(mc4.f21866rb, new Object[0]);
        }
        if (!(uk5Var instanceof pk5)) {
            return jd4.m5641b(mc4.f21979z1, new Object[0]);
        }
        String str = ((pk5) uk5Var).f27409l;
        if (z14.m12812k(str, "PREMIUM_REQUIRED")) {
            return jd4.m5641b(mc4.f21711hd, new Object[0]);
        }
        return z14.m12812k(str, "TRACK_NOT_FOUND") ? jd4.m5641b(mc4.f21531Vc, new Object[0]) : jd4.m5641b(mc4.f21979z1, new Object[0]);
    }

    /* JADX INFO: renamed from: x */
    public static final String m2087x(String str) {
        if (str == null || str.length() <= 0 || str.length() > 256 || str.equals("unknown")) {
            return null;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!Character.isLetterOrDigit(cCharAt) && !nl8.m7642d0("_-:.", cCharAt)) {
                return null;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: y */
    public static final r49 m2088y(y73 y73Var, k93 k93Var) {
        y73Var.getClass();
        ef5 ef5VarM4851u = i15.m4851u(y73Var, k93Var);
        Object objM6051Q = k93Var.m6051Q();
        if (objM6051Q == ti1.f33974a) {
            objM6051Q = new r49(new h19(ef5VarM4851u, (byte) 2));
            k93Var.m6083l0(objM6051Q);
        }
        return (r49) objM6051Q;
    }

    /* JADX INFO: renamed from: z */
    public static final ox5 m2089z(fq4 fq4Var) {
        j39 j39VarM6959t = lq4.m6959t(fq4Var.f9802a);
        if (j39VarM6959t != null) {
            String lowerCase = nl8.m7639L0(j39VarM6959t.f15652b).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (lowerCase.length() <= 0) {
                lowerCase = null;
            }
            if (lowerCase != null) {
                return new ox5(j39VarM6959t.f15651a, lowerCase);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public abstract uj7 mo2090n();
}
