package p000;

/* JADX INFO: renamed from: kw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0405kw {

    /* JADX INFO: renamed from: a */
    public static final l54 f18622a = yb4.m12578h(new C0099cm((byte) 12));

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m6409a(v02 v02Var, C0239gd c0239gd, nn1 nn1Var) {
        C0368jw c0368jw;
        C0330iw c0330iw;
        Long l;
        String str;
        String str2;
        String string;
        if (nn1Var instanceof C0368jw) {
            c0368jw = (C0368jw) nn1Var;
            int i = c0368jw.f16839o;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0368jw.f16839o = i - Integer.MIN_VALUE;
            } else {
                c0368jw = new C0368jw(nn1Var);
            }
        } else {
            c0368jw = new C0368jw(nn1Var);
        }
        Object objM6230j = c0368jw.f16838n;
        int i2 = c0368jw.f16839o;
        String str3 = null;
        if (i2 == 0) {
            yy4.m12769w(objM6230j);
            c0368jw.f16836l = v02Var;
            c0368jw.f16837m = c0239gd;
            c0368jw.f16839o = 1;
            objM6230j = kf2.m6230j(v02Var, z81.f43002a, c0368jw);
            ap1 ap1Var = ap1.f1423i;
            if (objM6230j == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c0239gd = c0368jw.f16837m;
            v02Var = c0368jw.f16836l;
            yy4.m12769w(objM6230j);
        }
        String str4 = (String) objM6230j;
        try {
            l54 l54Var = f18622a;
            l54Var.getClass();
            c0330iw = (C0330iw) l54Var.m2762b(C0330iw.Companion.serializer(), str4);
        } catch (m48 unused) {
            c0330iw = null;
        }
        String strMo5733e = v02Var.mo671a().mo5733e("Retry-After");
        if (strMo5733e == null || (string = nl8.m7639L0(strMo5733e).toString()) == null) {
            l = null;
        } else {
            Long lM10763a0 = ul8.m10763a0(10, string);
            if (lM10763a0 != null) {
                l = new Long(nv4.m7754m(lM10763a0.longValue(), 0L, 86400L) * 1000);
            } else {
                try {
                    long jM12c = az1.m708a(string).f5706q - c04.f3512a.mo6876m().m12c();
                    if (jM12c < 0) {
                        jM12c = 0;
                    }
                    l = new Long(jM12c);
                } catch (IllegalArgumentException unused2) {
                    l = null;
                }
            }
        }
        if (c0330iw != null && (str2 = c0330iw.f15283a) != null) {
            str3 = str2;
        } else if (c0239gd != null) {
            str3 = (String) c0239gd.mo5o(v02Var.m10861e(), nl8.m7639L0(str4).toString());
        }
        int i3 = v02Var.m10861e().f9762i;
        if (c0330iw == null || (str = c0330iw.f15284b) == null) {
            str = v02Var.m10861e().f9763j;
        }
        return new pk5(i3, l, str, str3);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m6410b(v02 v02Var, nn1 nn1Var) {
        return m6409a(v02Var, null, nn1Var);
    }
}
