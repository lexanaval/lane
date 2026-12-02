package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zh6 extends x83 implements m83 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f43397p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh6(ms6 ms6Var) {
        super(2, ms6Var, ms6.class, "findTrackForJump", "findTrackForJump(Lcom/skiy/lane/ui/components/PlayingTrack;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.f43397p = (byte) 6;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        z37 z37VarM5857e;
        byte b = this.f43397p;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f41330j;
        switch (b) {
            case 0:
                return ((sh6) obj3).m9797g((String) obj, (nn1) obj2);
            case 1:
                return ((sh6) obj3).m9794a((String) obj, (nn1) obj2);
            case 2:
                return ((sh6) obj3).m9795b((String) obj, (nn1) obj2);
            case 3:
                return ((sh6) obj3).m9797g((String) obj, (nn1) obj2);
            case 4:
                return ((sh6) obj3).m9794a((String) obj, (nn1) obj2);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                String str = (String) obj;
                nn1 nn1Var = (nn1) obj2;
                sh6 sh6Var = (sh6) obj3;
                sh6Var.getClass();
                return !th6.f33960a.m12222d(str) ? sh6.m9791f("Invalid invitation link token") : sh6.m9789d(sh6Var, new oh6(sh6Var, str, null, (byte) 3), null, new ph6(sh6Var, null, (byte) 2), nn1Var, 6);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((ms6) obj3).f22710c.m3630e((lh6) obj, (nn1) obj2);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((v78) obj3).m10973a("track", (String) obj, (nn1) obj2);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((sh6) obj3).m9795b((String) obj, (nn1) obj2);
            case 9:
                return ((wo6) obj3).m11635L((String) obj, (nn1) obj2);
            case 10:
                return ((wo6) obj3).m11661r((jk4) obj, (nn1) obj2);
            case 11:
                jk4 jk4Var = (jk4) obj;
                nn1 nn1Var2 = (nn1) obj2;
                wo6 wo6Var = (wo6) obj3;
                id0 id0Var = wo6Var.f39054b;
                String str2 = jk4Var.f16351a;
                if (str2 != null) {
                    String str3 = !nl8.m7654p0(str2) ? str2 : null;
                    if (str3 != null) {
                        if (str3.equals("lane_likes") || jk4Var.f16365o != lk4.f19989j || !jk4Var.f16366p.f11327e) {
                            return new nq7(new pk5(403, "Playlist cannot be deleted", null, null, 12));
                        }
                        String strM5004m = id0Var.m5004m();
                        return strM5004m == null ? new nq7(sk5.f32500i) : wo6Var.m11646a0(str3, new hn6(id0Var.m5005n(), null, jk4Var, wo6Var, str3, strM5004m), nn1Var2);
                    }
                }
                return new nq7(new pk5(400, "Playlist has no ID", null, null, 12));
            case 12:
                return ((wo6) obj3).m11644Z((jk4) obj, (nn1) obj2);
            case 13:
                zt0 zt0Var = (zt0) obj3;
                zt0Var.getClass();
                return zt0Var.m13139s(new vs0((byte) 1, zt0Var, null, (String) obj), (nn1) obj2);
            case 14:
                return ((zt0) obj3).m13133j((ij0) obj, (nn1) obj2);
            case 15:
                q12 q12Var = (q12) obj3;
                q12Var.getClass();
                return e65.m2782O(q12Var.f28214b, new yr0(q12Var, (Set) obj, true, null), (nn1) obj2);
            case 16:
                b47 b47Var = (b47) obj;
                z37 z37Var = (z37) obj2;
                b47Var.getClass();
                z37Var.getClass();
                n47 n47Var = (n47) obj3;
                n47Var.getClass();
                k47 k47Var = n47Var.f23245b;
                mg8 mg8Var = k47Var.f17298f;
                j47 j47Var = k47Var.f17300h;
                if (j47Var != null) {
                    long j = k47Var.f17301i;
                    if (k47Var.m6021a(j47Var, j)) {
                        l47 l47Var = (l47) mg8Var.getValue();
                        af9 af9Var = l47Var.f19124b;
                        Set set = l47Var.f19125c;
                        if (af9Var != null && !l47Var.f19123a && !set.contains(b47Var) && jt4.m5859g(af9Var, b47Var, z37Var) && (z37VarM5857e = jt4.m5857e(af9Var, b47Var)) != z37Var) {
                            kd9 kd9VarM5858f = jt4.m5858f(af9Var, b47Var, z37Var);
                            kd9 kd9VarM5858f2 = jt4.m5858f(af9Var, b47Var, z37VarM5857e);
                            mg8Var.m7181m(null, l47.m6533a(l47Var, af9Var.m289b(kd9VarM5858f), i15.m4849s(set, b47Var), null, 9));
                            k47Var.f17303k.put(b47Var, e65.m2776G(k47Var.f17293a, null, null, new C0160e8(k47Var, kd9VarM5858f, j47Var, j, b47Var, kd9VarM5858f2, (nn1) null), 3));
                        }
                    }
                }
                return dc9Var;
            case 17:
                l57 l57Var = (l57) obj3;
                l57Var.getClass();
                return l57Var.m6552l(new C0349je(l57Var, (c67) obj, (nn1) null, (byte) 11), (nn1) obj2);
            case 18:
                return ((ig9) obj3).m5078b((String) obj, (nn1) obj2);
            case 19:
                return ((ig9) obj3).m5080d((km2) obj, (nn1) obj2);
            case 20:
                return ((zt0) obj3).m13133j((ij0) obj, (nn1) obj2);
            case 21:
                return ((ig9) obj3).m5083g((String) obj, (nn1) obj2);
            case 22:
                return ((id0) obj3).m5000h((t07) obj, (nn1) obj2);
            case 23:
                return ((xh7) obj3).m12164g((nd9) obj, (nn1) obj2);
            case 24:
                String str4 = (String) obj;
                int iIntValue = ((Number) obj2).intValue();
                str4.getClass();
                zm7 zm7Var = (zm7) obj3;
                zm7Var.getClass();
                zm7Var.m13062t(new ru0(zm7Var, str4, iIntValue, (byte) 5));
                return dc9Var;
            case 25:
                return ((wo6) obj3).m11666x((String) obj, (nn1) obj2);
            case 26:
                return ds7.m2501t((nn1) obj2, (y73) obj, (cs7) obj3);
            case 27:
                return ds7.m2501t((nn1) obj2, (y73) obj, (cs7) obj3);
            case 28:
                String str5 = (String) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                str5.getClass();
                j18 j18Var = (j18) obj3;
                j18Var.getClass();
                long j2 = j18Var.f15539e + 1;
                j18Var.f15539e = j2;
                e65.m2776G(r00.m9066R(j18Var), null, null, new i18(j18Var, str5, iIntValue2, j2, null), 3);
                return dc9Var;
            default:
                return ((v78) obj3).m10973a("track", (String) obj, (nn1) obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zh6(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f43397p = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh6(v78 v78Var) {
        super(2, v78Var, v78.class, "createTrackLink", "createTrackLink(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.f43397p = (byte) 7;
    }
}
