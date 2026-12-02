package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ri5 {

    /* JADX INFO: renamed from: a */
    public final tj5 f30573a;

    /* JADX INFO: renamed from: b */
    public final int f30574b;

    /* JADX INFO: renamed from: c */
    public final String f30575c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f30576d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f30577e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f30578f;

    public ri5(tj5 tj5Var, p91 p91Var, Map map) {
        String str;
        int iM6143q = p91Var != null ? ka5.m6143q(vz4.m11164A(p91Var)) : -1;
        int i = 0;
        if (p91Var != null) {
            a74 a74VarM11164A = vz4.m11164A(p91Var);
            if (a74VarM11164A instanceof yt6) {
                StringBuilder sb = new StringBuilder("Cannot generate route pattern from polymorphic class ");
                p91 p91VarM7833D = o99.m7833D(((yt6) a74VarM11164A).mo24e());
                throw new IllegalArgumentException(ov6.m8187o(sb, p91VarM7833D != null ? p91VarM7833D.m8338d() : null, ". Routes can only be generated from concrete classes or objects."));
            }
            s58 s58Var = new s58(a74VarM11164A);
            C0867xc c0867xc = new C0867xc((Object) s58Var, (byte) 27);
            int iMo3927f = a74VarM11164A.mo24e().mo3927f();
            for (int i2 = 0; i2 < iMo3927f; i2++) {
                String strMo3928g = a74VarM11164A.mo24e().mo3928g(i2);
                jj5 jj5VarM6138h = ka5.m6138h(a74VarM11164A.mo24e().mo537j(i2), map);
                if (jj5VarM6138h == null) {
                    fr2.m3618q(ka5.m6130S(strMo3928g, a74VarM11164A.mo24e().mo537j(i2).mo3220a(), a74VarM11164A.mo24e().mo3220a(), map.toString()));
                    throw null;
                }
                c0867xc.mo25g(Integer.valueOf(i2), strMo3928g, jj5VarM6138h);
            }
            str = ((String) s58Var.f31635j) + ((String) s58Var.f31637l) + ((String) s58Var.f31638m);
        } else {
            str = null;
        }
        this.f30573a = tj5Var;
        this.f30574b = iM6143q;
        this.f30575c = str;
        this.f30576d = new LinkedHashMap();
        this.f30577e = new ArrayList();
        this.f30578f = new LinkedHashMap();
        if (p91Var != null) {
            a74 a74VarM11164A2 = vz4.m11164A(p91Var);
            if (a74VarM11164A2 instanceof yt6) {
                b85.m952v(a74VarM11164A2, ". Arguments can only be generated from concrete classes or objects.", "Cannot generate NavArguments for polymorphic serializer ");
                throw null;
            }
            int iMo3927f2 = a74VarM11164A2.mo24e().mo3927f();
            ArrayList arrayList = new ArrayList(iMo3927f2);
            for (int i3 = 0; i3 < iMo3927f2; i3++) {
                String strMo3928g2 = a74VarM11164A2.mo24e().mo3928g(i3);
                strMo3928g2.getClass();
                g48 g48VarMo537j = a74VarM11164A2.mo24e().mo537j(i3);
                boolean zMo3925c = g48VarMo537j.mo3925c();
                jj5 jj5VarM6138h2 = ka5.m6138h(g48VarMo537j, map);
                if (jj5VarM6138h2 == null) {
                    fr2.m3618q(ka5.m6130S(strMo3928g2, g48VarMo537j.mo3220a(), a74VarM11164A2.mo24e().mo3220a(), map.toString()));
                    throw null;
                }
                arrayList.add(new bg5(strMo3928g2, new ai5(jj5VarM6138h2, zMo3925c, a74VarM11164A2.mo24e().mo3931k(i3))));
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                bg5 bg5Var = (bg5) obj;
                this.f30576d.put(bg5Var.f2614a, bg5Var.f2615b);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public qi5 mo307a() {
        qi5 qi5VarMo308b = mo308b();
        qi5VarMo308b.getClass();
        C0628qx c0628qx = qi5VarMo308b.f28868j;
        for (Map.Entry entry : this.f30576d.entrySet()) {
            String str = (String) entry.getKey();
            ai5 ai5Var = (ai5) entry.getValue();
            str.getClass();
            ai5Var.getClass();
            c0628qx.getClass();
            ((LinkedHashMap) c0628qx.f29495d).put(str, ai5Var);
        }
        ArrayList arrayList = this.f30577e;
        int size = arrayList.size();
        final byte b = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            final oi5 oi5Var = (oi5) obj;
            oi5Var.getClass();
            c0628qx.getClass();
            ArrayList arrayListM9524w = s05.m9524w((LinkedHashMap) c0628qx.f29495d, new y73() { // from class: si5
                @Override // p000.y73
                /* JADX INFO: renamed from: c */
                public final Object mo37c(Object obj2) {
                    boolean zContains;
                    byte b2 = b;
                    oi5 oi5Var2 = oi5Var;
                    String str2 = (String) obj2;
                    switch (b2) {
                        case 0:
                            str2.getClass();
                            zContains = oi5Var2.m8037c().contains(str2);
                            break;
                        default:
                            str2.getClass();
                            zContains = oi5Var2.m8037c().contains(str2);
                            break;
                    }
                    return Boolean.valueOf(!zContains);
                }
            });
            if (!arrayListM9524w.isEmpty()) {
                throw new IllegalArgumentException(("Deep link " + oi5Var.f25489a + " can't be used to open destination " + ((qi5) c0628qx.f29493b) + ".\nFollowing required arguments are missing: " + arrayListM9524w).toString());
            }
            ((ArrayList) c0628qx.f29494c).add(oi5Var);
        }
        Iterator it = this.f30578f.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            ((Number) entry2.getKey()).intValue();
            entry2.getValue().getClass();
            px7.m8567c();
            return null;
        }
        String str2 = this.f30575c;
        if (str2 != null) {
            c0628qx.getClass();
            if (nl8.m7654p0(str2)) {
                fr2.m3618q("Cannot have an empty route");
                return null;
            }
            String strConcat = "android-app://androidx.navigation/".concat(str2);
            final oi5 oi5Var2 = new oi5(strConcat);
            final byte b2 = 1;
            ArrayList arrayListM9524w2 = s05.m9524w((LinkedHashMap) c0628qx.f29495d, new y73() { // from class: si5
                @Override // p000.y73
                /* JADX INFO: renamed from: c */
                public final Object mo37c(Object obj2) {
                    boolean zContains;
                    byte b3 = b2;
                    oi5 oi5Var3 = oi5Var2;
                    String str3 = (String) obj2;
                    switch (b3) {
                        case 0:
                            str3.getClass();
                            zContains = oi5Var3.m8037c().contains(str3);
                            break;
                        default:
                            str3.getClass();
                            zContains = oi5Var3.m8037c().contains(str3);
                            break;
                    }
                    return Boolean.valueOf(!zContains);
                }
            });
            if (!arrayListM9524w2.isEmpty()) {
                StringBuilder sbM8188p = ov6.m8188p("Cannot set route \"", str2, "\" for destination ");
                sbM8188p.append((qi5) c0628qx.f29493b);
                sbM8188p.append(". Following required arguments are missing: ");
                sbM8188p.append(arrayListM9524w2);
                throw new IllegalArgumentException(sbM8188p.toString().toString());
            }
            c0628qx.f29497f = new rp8(new xh2(strConcat, (byte) 29));
            c0628qx.f29492a = strConcat.hashCode();
            c0628qx.f29496e = str2;
        }
        int i2 = this.f30574b;
        if (i2 != -1) {
            c0628qx.f29492a = i2;
        }
        return qi5VarMo308b;
    }

    /* JADX INFO: renamed from: b */
    public qi5 mo308b() {
        return this.f30573a.mo7447a();
    }
}
