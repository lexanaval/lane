package p000;

import com.skiy.lane.data.local.PlaylistMetadataDatabase;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ts7 {

    /* JADX INFO: renamed from: a */
    public final ej6 f34619a;

    /* JADX INFO: renamed from: b */
    public final l54 f34620b = yb4.m12578h(new oa7((byte) 27));

    public ts7(PlaylistMetadataDatabase playlistMetadataDatabase) {
        this.f34619a = playlistMetadataDatabase.mo1982n();
    }

    /* JADX INFO: renamed from: a */
    public final Object m10361a(String str, fj6 fj6Var, pn1 pn1Var) {
        String str2;
        String str3;
        if (nl8.m7654p0(str)) {
            fr2.m3618q("Failed requirement.");
            return null;
        }
        jk4 jk4Var = fj6Var.f9515a;
        za4 za4Var = fj6Var.f9517c;
        za4 za4VarM8912o = za4Var != null ? qr4.m8912o(za4Var) : null;
        if (za4VarM8912o == null || (str2 = za4VarM8912o.f43073b) == null) {
            str2 = jk4Var.f16351a;
        }
        String str4 = (str2 == null || nl8.m7654p0(str2)) ? null : str2;
        if (str4 == null) {
            fr2.m3618q("Required value was null.");
            return null;
        }
        if (za4VarM8912o == null || (str3 = za4VarM8912o.f43074c) == null) {
            str3 = jk4Var.f16358h;
        }
        String lowerCase = nl8.m7639L0(str3).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str5 = za4VarM8912o == null ? "playlist" : "album";
        jk4 jk4VarM5723a = jk4.m5723a(jk4Var, null, null, null, wn2.f38991i, null, null, 0, 0L, null, null, null, null, false, 131023);
        a74 a74VarSerializer = jk4.Companion.serializer();
        l54 l54Var = this.f34620b;
        String str6 = lowerCase;
        String str7 = str4;
        String str8 = str5;
        gj6 gj6Var = new gj6(str, str6, str7, new u54(s05.m9527z(c54.m1591g(l54Var.m2763c(a74VarSerializer, jk4VarM5723a)), c54.m1591g(l54Var.m2763c(va2.Companion.serializer(), new va2(fj6Var.f9518d))))).toString(), str8, za4VarM8912o != null ? l54Var.m2764d(za4.Companion.serializer(), za4VarM8912o) : null);
        List list = fj6Var.f9516b;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(lq4.m6950j((j39) obj))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            int i3 = i2 + 1;
            if (i2 < 0) {
                zl5.m13018R();
                throw null;
            }
            j39 j39Var = (j39) obj2;
            s39 s39VarM6950j = lq4.m6950j(j39Var);
            String str9 = str8;
            String str10 = str7;
            String str11 = str6;
            sj6 sj6Var = new sj6(i2, str, str11, str10, s39VarM6950j.f31526a, s39VarM6950j.f31527b, l54Var.m2764d(j39.Companion.serializer(), j39Var), str9);
            str6 = str11;
            str7 = str10;
            str8 = str9;
            arrayList2.add(sj6Var);
            l54Var = l54Var;
            i2 = i3;
        }
        ej6 ej6Var = this.f34619a;
        Object objM2474P = ds7.m2474P(pn1Var, new C0649rg(ej6Var, gj6Var, arrayList2, null, (byte) 14), ej6Var.f7846a);
        return objM2474P == ap1.f1423i ? objM2474P : dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: b */
    public final Serializable m10362b(String str, nn1 nn1Var) {
        ss7 ss7Var;
        Object objM2762b;
        fj6 fj6Var;
        String str2;
        Object objM2762b2;
        za4 za4Var;
        Object objM2762b3;
        Object objM2762b4;
        l54 l54Var = this.f34620b;
        if (nn1Var instanceof ss7) {
            ss7Var = (ss7) nn1Var;
            int i = ss7Var.f32816n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ss7Var.f32816n = i - Integer.MIN_VALUE;
            } else {
                ss7Var = new ss7(this, nn1Var);
            }
        } else {
            ss7Var = new ss7(this, nn1Var);
        }
        Object objM2474P = ss7Var.f32814l;
        int i2 = ss7Var.f32816n;
        if (i2 == 0) {
            yy4.m12769w(objM2474P);
            if (nl8.m7654p0(str)) {
                return wn2.f38991i;
            }
            ss7Var.f32816n = 1;
            ej6 ej6Var = this.f34619a;
            objM2474P = ds7.m2474P(ss7Var, new C0007a6(ej6Var, str, null, (byte) 23), ej6Var.f7846a);
            ap1 ap1Var = ap1.f1423i;
            if (objM2474P == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM2474P);
        }
        ArrayList arrayList = new ArrayList();
        for (ji8 ji8Var : (Iterable) objM2474P) {
            gj6 gj6Var = ji8Var.f16281a;
            try {
                objM2762b = l54Var.m2762b(jk4.Companion.serializer(), gj6Var.f11212d);
            } catch (m48 unused) {
                objM2762b = null;
            }
            jk4 jk4Var = (jk4) objM2762b;
            if (jk4Var != null) {
                String str3 = gj6Var.f11213e;
                if (z14.m12812k(str3, "playlist")) {
                    za4Var = null;
                } else {
                    if (z14.m12812k(str3, "album") && (str2 = gj6Var.f11214f) != null) {
                        try {
                            objM2762b2 = l54Var.m2762b(za4.Companion.serializer(), str2);
                        } catch (m48 unused2) {
                            objM2762b2 = null;
                        }
                        za4Var = (za4) objM2762b2;
                        if (za4Var != null) {
                        }
                    }
                    fj6Var = null;
                }
                try {
                    objM2762b3 = l54Var.m2762b(va2.Companion.serializer(), gj6Var.f11212d);
                } catch (m48 unused3) {
                    objM2762b3 = null;
                }
                va2 va2Var = (va2) objM2762b3;
                boolean z = false;
                if (va2Var != null && va2Var.f36804a) {
                    z = true;
                }
                List list = ji8Var.f16282b;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    try {
                        objM2762b4 = l54Var.m2762b(j39.Companion.serializer(), ((sj6) it.next()).f32479g);
                    } catch (m48 unused4) {
                        objM2762b4 = null;
                    }
                    j39 j39Var = (j39) objM2762b4;
                    if (j39Var != null) {
                        arrayList2.add(j39Var);
                    }
                }
                fj6Var = new fj6(jk4Var, arrayList2, za4Var, z);
            } else {
                fj6Var = null;
            }
            if (fj6Var != null) {
                arrayList.add(fj6Var);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final Object m10363c(String str, String str2, String str3, sv3 sv3Var) {
        if (!nl8.m7654p0(str) && !nl8.m7654p0(str3)) {
            String lowerCase = nl8.m7639L0(str2).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object objM2475Q = ds7.m2475Q(sv3Var, new C0749u5(str, lowerCase, str3, (byte) 1), this.f34619a.f7846a, false, true);
            if (objM2475Q == ap1.f1423i) {
                return objM2475Q;
            }
        }
        return dc9.f5870a;
    }
}
