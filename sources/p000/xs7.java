package p000;

import com.skiy.lane.data.local.PlaylistMetadataDatabase;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xs7 {

    /* JADX INFO: renamed from: a */
    public final il6 f40840a;

    /* JADX INFO: renamed from: b */
    public final l54 f40841b = yb4.m12578h(new oa7(28));

    public xs7(PlaylistMetadataDatabase playlistMetadataDatabase) {
        this.f40840a = playlistMetadataDatabase.mo1983o();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Serializable m12309a(String str, String str2, nn1 nn1Var) {
        us7 us7Var;
        LinkedHashSet linkedHashSet;
        j39 j39Var;
        if (nn1Var instanceof us7) {
            us7Var = (us7) nn1Var;
            int i = us7Var.f36088o;
            if ((i & Integer.MIN_VALUE) != 0) {
                us7Var.f36088o = i - Integer.MIN_VALUE;
            } else {
                us7Var = new us7(this, nn1Var);
            }
        } else {
            us7Var = new us7(this, nn1Var);
        }
        Object obj = us7Var.f36086m;
        int i2 = us7Var.f36088o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (nl8.m7654p0(str) || nl8.m7654p0(str2)) {
                return wn2.f38991i;
            }
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            us7Var.f36085l = linkedHashSet2;
            us7Var.f36088o = 1;
            Object objM2475Q = ds7.m2475Q(us7Var, new C0924yw(str, str2, (byte) 7), this.f40840a.f14742a, true, false);
            ap1 ap1Var = ap1.f1423i;
            if (objM2475Q == ap1Var) {
                return ap1Var;
            }
            obj = objM2475Q;
            linkedHashSet = linkedHashSet2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            linkedHashSet = us7Var.f36085l;
            yy4.m12769w(obj);
        }
        ArrayList arrayList = new ArrayList();
        for (a84 a84Var : (Iterable) obj) {
            if (linkedHashSet.contains(new Long(a84Var.f351a))) {
                j39Var = null;
            } else {
                try {
                    j39Var = (j39) this.f40841b.m2762b(j39.Companion.serializer(), a84Var.f352b);
                } catch (m48 unused) {
                    j39Var = null;
                }
                if (j39Var != null) {
                    linkedHashSet.add(new Long(a84Var.f351a));
                } else {
                    j39Var = null;
                }
            }
            if (j39Var != null) {
                arrayList.add(j39Var);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m12310b(String str, String str2, nn1 nn1Var) {
        vs7 vs7Var;
        String str3;
        if (nn1Var instanceof vs7) {
            vs7Var = (vs7) nn1Var;
            int i = vs7Var.f37524n;
            if ((i & Integer.MIN_VALUE) != 0) {
                vs7Var.f37524n = i - Integer.MIN_VALUE;
            } else {
                vs7Var = new vs7(this, nn1Var);
            }
        } else {
            vs7Var = new vs7(this, nn1Var);
        }
        Object objM2475Q = vs7Var.f37522l;
        int i2 = vs7Var.f37524n;
        if (i2 == 0) {
            yy4.m12769w(objM2475Q);
            if (!nl8.m7654p0(str) && !nl8.m7654p0(str2)) {
                vs7Var.f37524n = 1;
                objM2475Q = ds7.m2475Q(vs7Var, new C0924yw(str, str2, (byte) 4), this.f40840a.f14742a, true, false);
                ap1 ap1Var = ap1.f1423i;
                if (objM2475Q == ap1Var) {
                    return ap1Var;
                }
            }
            return null;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(objM2475Q);
        kl6 kl6Var = (kl6) objM2475Q;
        if (kl6Var != null && (str3 = kl6Var.f18249c) != null) {
            try {
                return (jk4) this.f40841b.m2762b(jk4.Companion.serializer(), str3);
            } catch (m48 unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: c */
    public final Object m12311c(String str, String str2, int i, int i2, nn1 nn1Var) {
        ws7 ws7Var;
        j39 j39Var;
        if (nn1Var instanceof ws7) {
            ws7Var = (ws7) nn1Var;
            int i3 = ws7Var.f39203n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ws7Var.f39203n = i3 - Integer.MIN_VALUE;
            } else {
                ws7Var = new ws7(this, nn1Var);
            }
        } else {
            ws7Var = new ws7(this, nn1Var);
        }
        Object objM2474P = ws7Var.f39201l;
        int i4 = ws7Var.f39203n;
        if (i4 == 0) {
            yy4.m12769w(objM2474P);
            if (!nl8.m7654p0(str) && !nl8.m7654p0(str2)) {
                ws7Var.f39203n = 1;
                il6 il6Var = this.f40840a;
                objM2474P = ds7.m2474P(ws7Var, new hl6(il6Var, str, str2, i, i2, (nn1) null), il6Var.f14742a);
                ap1 ap1Var = ap1.f1423i;
                if (objM2474P == ap1Var) {
                    return ap1Var;
                }
            }
            return null;
        }
        if (i4 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(objM2474P);
        ni8 ni8Var = (ni8) objM2474P;
        if (ni8Var != null) {
            List list = ni8Var.f23896b;
            ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    j39Var = (j39) this.f40841b.m2762b(j39.Companion.serializer(), (String) it.next());
                } catch (m48 unused) {
                    j39Var = null;
                }
                if (j39Var != null) {
                    arrayList.add(j39Var);
                }
            }
            as6 as6Var = ni8Var.f23895a;
            return new kx5(arrayList, as6Var.f1600g, as6Var.f1598e, as6Var.f1599f, as6Var.f1601h);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final Object m12312d(String str, String str2, nn1 nn1Var) {
        if (!nl8.m7654p0(str) && !nl8.m7654p0(str2)) {
            Object objM2475Q = ds7.m2475Q(nn1Var, new C0924yw(str, str2, (byte) 5), this.f40840a.f14742a, false, true);
            if (objM2475Q == ap1.f1423i) {
                return objM2475Q;
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: e */
    public final Object m12313e(String str, String str2, zo8 zo8Var) {
        if (!nl8.m7654p0(str) && !nl8.m7654p0(str2)) {
            Object objM2475Q = ds7.m2475Q(zo8Var, new C0924yw(str, str2, (byte) 6), this.f40840a.f14742a, false, true);
            if (objM2475Q == ap1.f1423i) {
                return objM2475Q;
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: f */
    public final Object m12314f(String str, jk4 jk4Var, nn1 nn1Var) {
        if (nl8.m7654p0(str)) {
            fr2.m3618q("A user ID is required for local playlist metadata");
            return null;
        }
        String str2 = jk4Var.f16351a;
        if (str2 == null || nl8.m7654p0(str2)) {
            str2 = null;
        }
        if (str2 == null) {
            fr2.m3618q("A playlist ID is required for local playlist metadata");
            return null;
        }
        kl6 kl6Var = new kl6(str, str2, this.f40841b.m2764d(jk4.Companion.serializer(), jk4Var));
        il6 il6Var = this.f40840a;
        Object objM2475Q = ds7.m2475Q(nn1Var, new eg6((Object) il6Var, (Object) kl6Var, (byte) 8), il6Var.f14742a, false, true);
        return objM2475Q == ap1.f1423i ? objM2475Q : dc9.f5870a;
    }

    /* JADX INFO: renamed from: g */
    public final Object m12315g(String str, String str2, int i, int i2, kx5 kx5Var, nn1 nn1Var) {
        l54 l54Var;
        if (nl8.m7654p0(str)) {
            fr2.m3618q("A user ID is required for local track metadata");
            return null;
        }
        if (nl8.m7654p0(str2)) {
            fr2.m3618q("A playlist ID is required for local track metadata");
            return null;
        }
        int i3 = kx5Var.f18782c;
        List list = kx5Var.f18780a;
        as6 as6Var = new as6(str, str2, i, i2, i3, kx5Var.f18783d, kx5Var.f18781b, kx5Var.f18784e, list.size());
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            l54Var = this.f40841b;
            if (!zHasNext) {
                break;
            }
            j39 j39Var = (j39) it.next();
            arrayList.add(new q49(str, j39Var.f15652b, j39Var.f15651a, l54Var.m2764d(j39.Companion.serializer(), j39Var)));
        }
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(list, 10));
        int i4 = 0;
        for (Object obj : list) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                zl5.m13018R();
                throw null;
            }
            j39 j39Var2 = (j39) obj;
            arrayList2.add(new bs6(str, str2, i, i2, i4, j39Var2.f15652b, j39Var2.f15651a, l54Var.m2764d(j39.Companion.serializer(), j39Var2)));
            i4 = i5;
        }
        il6 il6Var = this.f40840a;
        Object objM2474P = ds7.m2474P(nn1Var, new lt0(il6Var, as6Var, arrayList, arrayList2, null, (byte) 7), il6Var.f14742a);
        return objM2474P == ap1.f1423i ? objM2474P : dc9.f5870a;
    }
}
