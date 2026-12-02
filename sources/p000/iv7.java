package p000;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iv7 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15270i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f15271j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f15272k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f15273l;

    public /* synthetic */ iv7(Object obj, tx9 tx9Var, String str, String str2, byte b) {
        this.f15270i = b;
        this.f15271j = obj;
        this.f15272k = str;
        this.f15273l = str2;
    }

    /* JADX INFO: renamed from: a */
    private final Object m5322a(Object obj) {
        bq7 bq7Var = (bq7) this.f15271j;
        String str = (String) this.f15272k;
        String str2 = (String) this.f15273l;
        ho3 ho3Var = (ho3) obj;
        ho3Var.getClass();
        rn3 rn3Var = rn3.f30808b;
        ho3Var.f13109b = iz1.m5339G("POST");
        wv8.m11692k("https://beta.laneapi.com/playlist-invites/", kb1.m6164f(3, String.valueOf(str)), "/response", ho3Var.f13108a);
        r99 r99VarM3568c = null;
        if (bq7Var == null) {
            ho3Var.f13111d = lo5.f20136a;
        } else {
            ho3Var.f13111d = bq7Var;
        }
        p91 p91VarM3566a = fk7.m3566a(bq7.class);
        try {
            r99VarM3568c = fk7.m3568c(bq7.class);
        } catch (Throwable unused) {
        }
        wv8.m11688g(p91VarM3566a, r99VarM3568c, ho3Var);
        cf3 cf3Var = ho3Var.f13110c;
        cf3Var.m5282S0("Authorization", str2);
        cf3Var.m5282S0("Content-Type", "application/json");
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: e */
    private final Object m5323e(Object obj) {
        j68 j68Var = (j68) this.f15271j;
        String str = (String) this.f15272k;
        String str2 = (String) this.f15273l;
        ho3 ho3Var = (ho3) obj;
        ho3Var.getClass();
        rn3 rn3Var = rn3.f30808b;
        ho3Var.f13109b = iz1.m5339G("PUT");
        wv8.m11692k("https://beta.laneapi.com/playlists/", kb1.m6164f(3, String.valueOf(str)), "/collaboration", ho3Var.f13108a);
        r99 r99VarM3568c = null;
        if (j68Var == null) {
            ho3Var.f13111d = lo5.f20136a;
        } else {
            ho3Var.f13111d = j68Var;
        }
        p91 p91VarM3566a = fk7.m3566a(j68.class);
        try {
            r99VarM3568c = fk7.m3568c(j68.class);
        } catch (Throwable unused) {
        }
        wv8.m11688g(p91VarM3566a, r99VarM3568c, ho3Var);
        cf3 cf3Var = ho3Var.f13110c;
        cf3Var.m5282S0("Authorization", str2);
        cf3Var.m5282S0("Content-Type", "application/json");
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:441:0x0ad8  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        C0662rt c0662rt;
        Integer numM7720e;
        Integer numM7719d;
        Integer numM7719d2;
        Integer numM7720e2;
        sw8 sw8Var;
        sw8 sw8Var2;
        tw8 tw8Var;
        tw8 tw8Var2;
        sw8 sw8Var3;
        sw8 sw8Var4;
        tw8 tw8Var3;
        tw8 tw8Var4;
        Integer numM7719d3;
        Integer numM7720e3;
        Integer numM7720e4;
        Integer numM7719d4;
        bw8 bw8Var;
        d65 d65Var;
        bw8 bw8Var2;
        boolean z;
        r99 r99VarM3568c;
        r99 r99VarM3568c2;
        r99 r99VarM3568c3;
        r99 r99VarM3568c4;
        r99 r99VarM3568c5;
        r99 r99VarM3568c6;
        r99 r99VarM3568c7;
        byte b = this.f15270i;
        lo5 lo5Var = lo5.f20136a;
        dc9 dc9Var = dc9.f5870a;
        final byte b2 = 0;
        Object obj2 = this.f15273l;
        Object obj3 = this.f15272k;
        Object obj4 = this.f15271j;
        final byte b3 = 1;
        switch (b) {
            case 0:
                jv7 jv7Var = (jv7) obj4;
                ov7 ov7Var = (ov7) obj2;
                xe5 xe5Var = jv7Var.f16829j;
                if (xe5Var.m12111b(obj3)) {
                    b85.m950t(obj3, " was used multiple times ", "Key ");
                    return null;
                }
                jv7Var.f16828i.remove(obj3);
                xe5Var.m12122m(obj3, ov7Var);
                return new C0882xr(jv7Var, obj3, ov7Var, (byte) 7);
            case 1:
                xj7 xj7Var = (xj7) obj2;
                nt6 nt6Var = (nt6) obj;
                if (((rc5) obj4).mo3701d(nt6Var.f24345c, (px7) obj3)) {
                    nt6Var.m7707a();
                    xj7Var.f40405i = true;
                }
                return dc9Var;
            case 2:
                qh1 qh1Var = (qh1) obj2;
                Throwable th = (Throwable) obj;
                ((s11) obj4).mo37c(th);
                f11 f11Var = (f11) ((s58) obj3).f31637l;
                f11Var.m3254e(th, false);
                while (true) {
                    Object objM3967a = g81.m3967a(f11Var.mo3264o());
                    if (objM3967a == null) {
                        return dc9Var;
                    }
                    qh1Var.mo5o(objM3967a, th);
                }
                break;
            case 3:
                xj7 xj7Var2 = (xj7) obj4;
                C0662rt c0662rt2 = (C0662rt) obj3;
                ff8 ff8Var = (ff8) obj2;
                C0662rt c0662rt3 = (C0662rt) obj;
                if (xj7Var2.f40405i) {
                    Object obj5 = c0662rt3.f31100a;
                    int i = c0662rt3.f31102c;
                    int i2 = c0662rt3.f31101b;
                    if ((obj5 instanceof ff8) && i2 == c0662rt2.f31101b && i == c0662rt2.f31102c) {
                        if (ff8Var == null) {
                            ff8Var = new ff8(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65535);
                        }
                        c0662rt = new C0662rt(i2, i, ff8Var);
                    } else {
                        c0662rt = c0662rt3;
                    }
                } else {
                    c0662rt = c0662rt3;
                }
                xj7Var2.f40405i = c0662rt2.equals(c0662rt3);
                return c0662rt;
            case 4:
                yn1 yn1Var = (yn1) obj3;
                lw8 lw8Var = (lw8) ((ck7) obj2).f4584i;
                bw8 bw8VarM3124n = ((ep3) obj4).m3124n((List) obj);
                if (lw8Var != null) {
                    lw8Var.m6998a(null, bw8VarM3124n);
                }
                yn1Var.mo37c(bw8VarM3124n);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                au8 au8Var = (au8) obj3;
                xj7 xj7Var3 = (xj7) obj2;
                nu8 nu8Var = (nu8) obj;
                switch (((j74) obj4).ordinal()) {
                    case 0:
                        nu8Var.f24413e.f5255a = null;
                        if (nu8Var.f24415g.f32825j.length() > 0) {
                            if (!dx8.m2611d(nu8Var.f24414f)) {
                                boolean zM7721f = nu8Var.m7721f();
                                long j = nu8Var.f24414f;
                                if (!zM7721f) {
                                    int iM2613f = dx8.m2613f(j);
                                    nu8Var.m7732q(iM2613f, iM2613f);
                                } else {
                                    int iM2614g = dx8.m2614g(j);
                                    nu8Var.m7732q(iM2614g, iM2614g);
                                }
                            } else {
                                nu8Var.m7724i();
                            }
                        }
                        break;
                    case 1:
                        nu8Var.f24413e.f5255a = null;
                        if (nu8Var.f24415g.f32825j.length() > 0) {
                            if (!dx8.m2611d(nu8Var.f24414f)) {
                                boolean zM7721f2 = nu8Var.m7721f();
                                long j2 = nu8Var.f24414f;
                                if (!zM7721f2) {
                                    int iM2614g2 = dx8.m2614g(j2);
                                    nu8Var.m7732q(iM2614g2, iM2614g2);
                                } else {
                                    int iM2613f2 = dx8.m2613f(j2);
                                    nu8Var.m7732q(iM2613f2, iM2613f2);
                                }
                            } else {
                                nu8Var.m7728m();
                            }
                        }
                        break;
                    case 2:
                        cx8 cx8Var = nu8Var.f24413e;
                        cx8Var.f5255a = null;
                        C0699st c0699st = nu8Var.f24415g;
                        String str = c0699st.f32825j;
                        String str2 = c0699st.f32825j;
                        if (str.length() > 0) {
                            if (!nu8Var.m7721f()) {
                                cx8Var.f5255a = null;
                                if (str2.length() > 0 && (numM7720e = nu8Var.m7720e()) != null) {
                                    int iIntValue = numM7720e.intValue();
                                    nu8Var.m7732q(iIntValue, iIntValue);
                                }
                            } else {
                                cx8Var.f5255a = null;
                                if (str2.length() > 0 && (numM7719d = nu8Var.m7719d()) != null) {
                                    int iIntValue2 = numM7719d.intValue();
                                    nu8Var.m7732q(iIntValue2, iIntValue2);
                                }
                            }
                        }
                        break;
                    case 3:
                        cx8 cx8Var2 = nu8Var.f24413e;
                        cx8Var2.f5255a = null;
                        C0699st c0699st2 = nu8Var.f24415g;
                        String str3 = c0699st2.f32825j;
                        String str4 = c0699st2.f32825j;
                        if (str3.length() > 0) {
                            if (!nu8Var.m7721f()) {
                                cx8Var2.f5255a = null;
                                if (str4.length() > 0 && (numM7719d2 = nu8Var.m7719d()) != null) {
                                    int iIntValue3 = numM7719d2.intValue();
                                    nu8Var.m7732q(iIntValue3, iIntValue3);
                                }
                            } else {
                                cx8Var2.f5255a = null;
                                if (str4.length() > 0 && (numM7720e2 = nu8Var.m7720e()) != null) {
                                    int iIntValue4 = numM7720e2.intValue();
                                    nu8Var.m7732q(iIntValue4, iIntValue4);
                                }
                            }
                        }
                        break;
                    case 4:
                        nu8Var.m7725j();
                        break;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        nu8Var.m7727l();
                        break;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        nu8Var.m7730o();
                        break;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        nu8Var.m7729n();
                        break;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        nu8Var.f24413e.f5255a = null;
                        if (nu8Var.f24415g.f32825j.length() > 0) {
                            if (!nu8Var.m7721f()) {
                                nu8Var.m7729n();
                            } else {
                                nu8Var.m7730o();
                            }
                        }
                        break;
                    case 9:
                        nu8Var.f24413e.f5255a = null;
                        if (nu8Var.f24415g.f32825j.length() > 0) {
                            if (!nu8Var.m7721f()) {
                                nu8Var.m7730o();
                            } else {
                                nu8Var.m7729n();
                            }
                        }
                        break;
                    case 10:
                        if (nu8Var.f24415g.f32825j.length() > 0 && (sw8Var = nu8Var.f24411c) != null) {
                            int iM7722g = nu8Var.m7722g(sw8Var, -1);
                            nu8Var.m7732q(iM7722g, iM7722g);
                        }
                        break;
                    case 11:
                        if (nu8Var.f24415g.f32825j.length() > 0 && (sw8Var2 = nu8Var.f24411c) != null) {
                            int iM7722g2 = nu8Var.m7722g(sw8Var2, 1);
                            nu8Var.m7732q(iM7722g2, iM7722g2);
                        }
                        break;
                    case 12:
                    case 48:
                        break;
                    case 13:
                        if (nu8Var.f24415g.f32825j.length() > 0 && (tw8Var = nu8Var.f24417i) != null) {
                            int iM7723h = nu8Var.m7723h(tw8Var, -1);
                            nu8Var.m7732q(iM7723h, iM7723h);
                        }
                        break;
                    case 14:
                        if (nu8Var.f24415g.f32825j.length() > 0 && (tw8Var2 = nu8Var.f24417i) != null) {
                            int iM7723h2 = nu8Var.m7723h(tw8Var2, 1);
                            nu8Var.m7732q(iM7723h2, iM7723h2);
                        }
                        break;
                    case 15:
                        nu8Var.f24413e.f5255a = null;
                        if (nu8Var.f24415g.f32825j.length() > 0) {
                            nu8Var.m7732q(0, 0);
                        }
                        break;
                    case 16:
                        nu8Var.f24413e.f5255a = null;
                        C0699st c0699st3 = nu8Var.f24415g;
                        if (c0699st3.f32825j.length() > 0) {
                            int length = c0699st3.f32825j.length();
                            nu8Var.m7732q(length, length);
                        }
                        break;
                    case 17:
                        au8Var.f1702b.m12722a(false);
                        break;
                    case 18:
                        au8Var.f1702b.m12735o();
                        break;
                    case 19:
                        au8Var.f1702b.m12723c();
                        break;
                    case 20:
                        List listM7716a = nu8Var.m7716a(new a78((byte) 17));
                        if (listM7716a != null) {
                            au8Var.m629a(listM7716a);
                        }
                        break;
                    case 21:
                        List listM7716a2 = nu8Var.m7716a(new a78((byte) 18));
                        if (listM7716a2 != null) {
                            au8Var.m629a(listM7716a2);
                        }
                        break;
                    case 22:
                        List listM7716a3 = nu8Var.m7716a(new a78((byte) 19));
                        if (listM7716a3 != null) {
                            au8Var.m629a(listM7716a3);
                        }
                        break;
                    case 23:
                        List listM7716a4 = nu8Var.m7716a(new a78((byte) 20));
                        if (listM7716a4 != null) {
                            au8Var.m629a(listM7716a4);
                        }
                        break;
                    case 24:
                        List listM7716a5 = nu8Var.m7716a(new a78((byte) 21));
                        if (listM7716a5 != null) {
                            au8Var.m629a(listM7716a5);
                        }
                        break;
                    case 25:
                        List listM7716a6 = nu8Var.m7716a(new a78((byte) 22));
                        if (listM7716a6 != null) {
                            au8Var.m629a(listM7716a6);
                        }
                        break;
                    case 26:
                        nu8Var.f24413e.f5255a = null;
                        C0699st c0699st4 = nu8Var.f24415g;
                        if (c0699st4.f32825j.length() > 0) {
                            nu8Var.m7732q(0, c0699st4.f32825j.length());
                        }
                        break;
                    case 27:
                        nu8Var.m7724i();
                        nu8Var.m7731p();
                        break;
                    case 28:
                        nu8Var.m7728m();
                        nu8Var.m7731p();
                        break;
                    case 29:
                        if (nu8Var.f24415g.f32825j.length() > 0 && (sw8Var3 = nu8Var.f24411c) != null) {
                            int iM7722g3 = nu8Var.m7722g(sw8Var3, -1);
                            nu8Var.m7732q(iM7722g3, iM7722g3);
                        }
                        nu8Var.m7731p();
                        break;
                    case 30:
                        if (nu8Var.f24415g.f32825j.length() > 0 && (sw8Var4 = nu8Var.f24411c) != null) {
                            int iM7722g4 = nu8Var.m7722g(sw8Var4, 1);
                            nu8Var.m7732q(iM7722g4, iM7722g4);
                        }
                        nu8Var.m7731p();
                        break;
                    case 31:
                        if (nu8Var.f24415g.f32825j.length() > 0 && (tw8Var3 = nu8Var.f24417i) != null) {
                            int iM7723h3 = nu8Var.m7723h(tw8Var3, -1);
                            nu8Var.m7732q(iM7723h3, iM7723h3);
                        }
                        nu8Var.m7731p();
                        break;
                    case 32:
                        if (nu8Var.f24415g.f32825j.length() > 0 && (tw8Var4 = nu8Var.f24417i) != null) {
                            int iM7723h4 = nu8Var.m7723h(tw8Var4, 1);
                            nu8Var.m7732q(iM7723h4, iM7723h4);
                        }
                        nu8Var.m7731p();
                        break;
                    case 33:
                        nu8Var.f24413e.f5255a = null;
                        if (nu8Var.f24415g.f32825j.length() > 0) {
                            nu8Var.m7732q(0, 0);
                        }
                        nu8Var.m7731p();
                        break;
                    case 34:
                        nu8Var.f24413e.f5255a = null;
                        C0699st c0699st5 = nu8Var.f24415g;
                        if (c0699st5.f32825j.length() > 0) {
                            int length2 = c0699st5.f32825j.length();
                            nu8Var.m7732q(length2, length2);
                        }
                        nu8Var.m7731p();
                        break;
                    case 35:
                        cx8 cx8Var3 = nu8Var.f24413e;
                        cx8Var3.f5255a = null;
                        C0699st c0699st6 = nu8Var.f24415g;
                        String str5 = c0699st6.f32825j;
                        String str6 = c0699st6.f32825j;
                        if (str5.length() > 0) {
                            if (nu8Var.m7721f()) {
                                cx8Var3.f5255a = null;
                                if (str6.length() > 0 && (numM7720e3 = nu8Var.m7720e()) != null) {
                                    int iIntValue5 = numM7720e3.intValue();
                                    nu8Var.m7732q(iIntValue5, iIntValue5);
                                }
                            } else {
                                cx8Var3.f5255a = null;
                                if (str6.length() > 0 && (numM7719d3 = nu8Var.m7719d()) != null) {
                                    int iIntValue6 = numM7719d3.intValue();
                                    nu8Var.m7732q(iIntValue6, iIntValue6);
                                }
                            }
                        }
                        nu8Var.m7731p();
                        break;
                    case 36:
                        cx8 cx8Var4 = nu8Var.f24413e;
                        cx8Var4.f5255a = null;
                        C0699st c0699st7 = nu8Var.f24415g;
                        String str7 = c0699st7.f32825j;
                        String str8 = c0699st7.f32825j;
                        if (str7.length() > 0) {
                            if (nu8Var.m7721f()) {
                                cx8Var4.f5255a = null;
                                if (str8.length() > 0 && (numM7719d4 = nu8Var.m7719d()) != null) {
                                    int iIntValue7 = numM7719d4.intValue();
                                    nu8Var.m7732q(iIntValue7, iIntValue7);
                                }
                            } else {
                                cx8Var4.f5255a = null;
                                if (str8.length() > 0 && (numM7720e4 = nu8Var.m7720e()) != null) {
                                    int iIntValue8 = numM7720e4.intValue();
                                    nu8Var.m7732q(iIntValue8, iIntValue8);
                                }
                            }
                        }
                        nu8Var.m7731p();
                        break;
                    case 37:
                        nu8Var.m7725j();
                        nu8Var.m7731p();
                        break;
                    case 38:
                        nu8Var.m7727l();
                        nu8Var.m7731p();
                        break;
                    case 39:
                        nu8Var.m7730o();
                        nu8Var.m7731p();
                        break;
                    case 40:
                        nu8Var.m7729n();
                        nu8Var.m7731p();
                        break;
                    case 41:
                        nu8Var.f24413e.f5255a = null;
                        if (nu8Var.f24415g.f32825j.length() > 0) {
                            if (nu8Var.m7721f()) {
                                nu8Var.m7730o();
                            } else {
                                nu8Var.m7729n();
                            }
                        }
                        nu8Var.m7731p();
                        break;
                    case 42:
                        nu8Var.f24413e.f5255a = null;
                        if (nu8Var.f24415g.f32825j.length() > 0) {
                            if (nu8Var.m7721f()) {
                                nu8Var.m7729n();
                            } else {
                                nu8Var.m7730o();
                            }
                        }
                        nu8Var.m7731p();
                        break;
                    case 43:
                        nu8Var.f24413e.f5255a = null;
                        if (nu8Var.f24415g.f32825j.length() > 0) {
                            long j3 = nu8Var.f24414f;
                            int i3 = dx8.f6869c;
                            int i4 = (int) (j3 & 4294967295L);
                            nu8Var.m7732q(i4, i4);
                        }
                        break;
                    case 44:
                        if (!au8Var.f1705e) {
                            au8Var.m629a(zl5.m13004D(new pe1(1, "\n")));
                        } else {
                            xj7Var3.f40405i = au8Var.f1701a.f32470x.f42091j.f32464r.m8667b(au8Var.f1711k);
                        }
                        break;
                    case 45:
                        if (!au8Var.f1705e) {
                            au8Var.m629a(zl5.m13004D(new pe1(1, "\t")));
                        } else {
                            xj7Var3.f40405i = false;
                        }
                        break;
                    case 46:
                        au8Var.f1708h.m12599a(bw8.m1360a(nu8Var.f24416h, nu8Var.f24415g, nu8Var.f24414f, 4));
                        yb9 yb9Var = au8Var.f1708h;
                        d65 d65Var2 = yb9Var.f41652a;
                        if (d65Var2 == null || (d65Var = (d65) d65Var2.f5580j) == null) {
                            bw8Var = null;
                        } else {
                            yb9Var.f41652a = d65Var;
                            yb9Var.f41654c -= ((bw8) d65Var2.f5581k).f3361a.f32825j.length();
                            yb9Var.f41653b = new d65(yb9Var.f41653b, (bw8) d65Var2.f5581k, (byte) 29);
                            bw8Var = (bw8) d65Var.f5581k;
                        }
                        if (bw8Var != null) {
                            au8Var.f1710j.mo37c(bw8Var);
                        }
                        break;
                    case 47:
                        yb9 yb9Var2 = au8Var.f1708h;
                        d65 d65Var3 = yb9Var2.f41653b;
                        if (d65Var3 != null) {
                            yb9Var2.f41653b = (d65) d65Var3.f5580j;
                            bw8 bw8Var3 = (bw8) d65Var3.f5581k;
                            yb9Var2.f41652a = new d65(yb9Var2.f41652a, bw8Var3, (byte) 29);
                            yb9Var2.f41654c = bw8Var3.f3361a.f32825j.length() + yb9Var2.f41654c;
                            bw8Var2 = (bw8) d65Var3.f5581k;
                        } else {
                            bw8Var2 = null;
                        }
                        if (bw8Var2 != null) {
                            au8Var.f1710j.mo37c(bw8Var2);
                        }
                        break;
                    default:
                        fr2.m3615n();
                        return null;
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                yu8 yu8Var = (yu8) obj4;
                final zo1 zo1Var = (zo1) obj3;
                Context context = (Context) obj2;
                sr8 sr8Var = (sr8) obj;
                sr8Var.m9919a();
                pe5 pe5Var = sr8Var.f32770a;
                ds8 ds8Var = ds8.Autofill;
                boolean z2 = (dx8.m2611d(yu8Var.m12732l().f3362b) || !yu8Var.m12728h() || yu8Var.f42387g == null) ? false : true;
                final tu8 tu8Var = new tu8(yu8Var, null, (byte) 1);
                w73 w73Var = new w73() { // from class: bv8
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        byte b4 = b2;
                        dc9 dc9Var2 = dc9.f5870a;
                        cp1 cp1Var = cp1.f4897l;
                        y73 y73Var = tu8Var;
                        zo1 zo1Var2 = zo1Var;
                        switch (b4) {
                            case 0:
                                e65.m2776G(zo1Var2, null, cp1Var, new w70((byte) 2, null, y73Var), 1);
                                break;
                            default:
                                e65.m2776G(zo1Var2, null, cp1Var, new w70((byte) 3, null, y73Var), 1);
                                break;
                        }
                        return dc9Var2;
                    }
                };
                Resources resources = context.getResources();
                xw7 xw7Var = new xw7(w73Var, (Object) null, (byte) 10);
                if (z2) {
                    pe5Var.m8393a(new cs8(AbstractC0021ak.f916E, resources.getString(R.string.cut), R.attr.actionModeCutDrawable, xw7Var));
                }
                ds8 ds8Var2 = ds8.Autofill;
                boolean z3 = (dx8.m2611d(yu8Var.m12732l().f3362b) || yu8Var.f42387g == null) ? false : true;
                final tu8 tu8Var2 = new tu8(yu8Var, null, (byte) 2);
                w73 w73Var2 = new w73() { // from class: bv8
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        byte b4 = b2;
                        dc9 dc9Var2 = dc9.f5870a;
                        cp1 cp1Var = cp1.f4897l;
                        y73 y73Var = tu8Var2;
                        zo1 zo1Var2 = zo1Var;
                        switch (b4) {
                            case 0:
                                e65.m2776G(zo1Var2, null, cp1Var, new w70((byte) 2, null, y73Var), 1);
                                break;
                            default:
                                e65.m2776G(zo1Var2, null, cp1Var, new w70((byte) 3, null, y73Var), 1);
                                break;
                        }
                        return dc9Var2;
                    }
                };
                Resources resources2 = context.getResources();
                xw7 xw7Var2 = new xw7(w73Var2, (Object) null, (byte) 10);
                if (z3) {
                    pe5Var.m8393a(new cs8(AbstractC0021ak.f917F, resources2.getString(R.string.copy), R.attr.actionModeCopyDrawable, xw7Var2));
                }
                ds8 ds8Var3 = ds8.Autofill;
                boolean z4 = yu8Var.m12728h() && ((Boolean) yu8Var.f42403w.getValue()).booleanValue() && yu8Var.f42387g != null;
                final tu8 tu8Var3 = new tu8(yu8Var, null, (byte) 3);
                w73 w73Var3 = new w73() { // from class: bv8
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        byte b4 = b2;
                        dc9 dc9Var2 = dc9.f5870a;
                        cp1 cp1Var = cp1.f4897l;
                        y73 y73Var = tu8Var3;
                        zo1 zo1Var2 = zo1Var;
                        switch (b4) {
                            case 0:
                                e65.m2776G(zo1Var2, null, cp1Var, new w70((byte) 2, null, y73Var), 1);
                                break;
                            default:
                                e65.m2776G(zo1Var2, null, cp1Var, new w70((byte) 3, null, y73Var), 1);
                                break;
                        }
                        return dc9Var2;
                    }
                };
                Resources resources3 = context.getResources();
                xw7 xw7Var3 = new xw7(w73Var3, (Object) null, (byte) 10);
                if (z4) {
                    pe5Var.m8393a(new cs8(AbstractC0021ak.f918G, resources3.getString(R.string.paste), R.attr.actionModePasteDrawable, xw7Var3));
                }
                ds8 ds8Var4 = ds8.Autofill;
                boolean z5 = dx8.m2612e(yu8Var.m12732l().f3362b) != yu8Var.m12732l().f3361a.f32825j.length();
                cv8 cv8Var = new cv8(yu8Var, (byte) 0);
                cv8 cv8Var2 = new cv8(yu8Var, (byte) 1);
                Resources resources4 = context.getResources();
                xw7 xw7Var4 = new xw7(cv8Var2, cv8Var, (byte) 10);
                if (z5) {
                    pe5Var.m8393a(new cs8(AbstractC0021ak.f919H, resources4.getString(R.string.selectAll), R.attr.actionModeSelectAllDrawable, xw7Var4));
                }
                ds8 ds8Var5 = ds8.Autofill;
                if (yu8Var.m12728h() && dx8.m2611d(yu8Var.m12732l().f3362b)) {
                    b2 = 1;
                }
                cv8 cv8Var3 = new cv8(yu8Var, (byte) 2);
                Resources resources5 = context.getResources();
                xw7 xw7Var5 = new xw7(cv8Var3, (Object) null, (byte) 10);
                if (b2 != 0) {
                    pe5Var.m8393a(new cs8(ds8Var5.f6640i, resources5.getString(ds8Var5.f6641j), ds8Var5.f6642k, xw7Var5));
                }
                sr8Var.m9919a();
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                bk7 bk7Var = (bk7) obj4;
                pv8 pv8Var = (pv8) obj3;
                bk7Var.f2804i = w28.m11316a(pv8Var.m8546k().m10729c());
                ((bk7) obj2).f2804i = 0L;
                pv8Var.m8557v(true);
                be4 be4VarM8552q = pv8Var.m8552q();
                pv8Var.f27979o.setValue(new nq5(be4VarM8552q != null ? be4VarM8552q.mo638d(0L) : 9205357640488583168L));
                pv8Var.m8536A(ce3.f4126i, bk7Var.f2804i);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                pv8 pv8Var2 = (pv8) obj3;
                ft8 ft8Var = (ft8) obj2;
                nq5 nq5Var = (nq5) obj;
                ((my6) obj4).mo240b();
                boolean z6 = pv8Var2.f27973i;
                uw8 uw8Var = pv8Var2.f27966b;
                if (z6 && pv8Var2.f27972h) {
                    if (!pv8Var2.f27974j) {
                        ft8Var.mo240b();
                        if (pv8Var2.f27965a.m8327d().f37527k.length() > 0) {
                            pv8Var2.m8558w(true);
                        }
                    }
                    pv8Var2.m8559x(px8.f28111i);
                    pv8Var2.m8556u(cp4.m2043z(uw8Var, uw8Var.m10812a(nq5Var.f24231a)));
                }
                return dc9Var;
            case 9:
                pv8 pv8Var3 = (pv8) obj4;
                final zo1 zo1Var2 = (zo1) obj3;
                Context context2 = (Context) obj2;
                sr8 sr8Var2 = (sr8) obj;
                sr8Var2.m9919a();
                pe5 pe5Var2 = sr8Var2.f32770a;
                ds8 ds8Var6 = ds8.Autofill;
                boolean z7 = !dx8.m2611d(pv8Var3.f27965a.m8327d().f37528l) && pv8Var3.m8548m();
                final sv8 sv8Var = new sv8(pv8Var3, null, (byte) 0);
                w73 w73Var4 = new w73() { // from class: bv8
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        byte b4 = b3;
                        dc9 dc9Var2 = dc9.f5870a;
                        cp1 cp1Var = cp1.f4897l;
                        y73 y73Var = sv8Var;
                        zo1 zo1Var3 = zo1Var2;
                        switch (b4) {
                            case 0:
                                e65.m2776G(zo1Var3, null, cp1Var, new w70((byte) 2, null, y73Var), 1);
                                break;
                            default:
                                e65.m2776G(zo1Var3, null, cp1Var, new w70((byte) 3, null, y73Var), 1);
                                break;
                        }
                        return dc9Var2;
                    }
                };
                Resources resources6 = context2.getResources();
                px8 px8Var = px8.f28111i;
                q57 q57Var = new q57(w73Var4, (Object) null, pv8Var3, px8Var, (byte) 5);
                if (z7) {
                    pe5Var2.m8393a(new cs8(AbstractC0021ak.f916E, resources6.getString(R.string.cut), R.attr.actionModeCutDrawable, q57Var));
                }
                ds8 ds8Var7 = ds8.Autofill;
                boolean zM2611d = dx8.m2611d(pv8Var3.f27965a.m8327d().f37528l);
                final sv8 sv8Var2 = new sv8(pv8Var3, null, (byte) 1);
                w73 w73Var5 = new w73() { // from class: bv8
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        byte b4 = b3;
                        dc9 dc9Var2 = dc9.f5870a;
                        cp1 cp1Var = cp1.f4897l;
                        y73 y73Var = sv8Var2;
                        zo1 zo1Var3 = zo1Var2;
                        switch (b4) {
                            case 0:
                                e65.m2776G(zo1Var3, null, cp1Var, new w70((byte) 2, null, y73Var), 1);
                                break;
                            default:
                                e65.m2776G(zo1Var3, null, cp1Var, new w70((byte) 3, null, y73Var), 1);
                                break;
                        }
                        return dc9Var2;
                    }
                };
                Resources resources7 = context2.getResources();
                q57 q57Var2 = new q57(w73Var5, (Object) null, pv8Var3, px8Var, (byte) 5);
                if (!zM2611d) {
                    pe5Var2.m8393a(new cs8(AbstractC0021ak.f917F, resources7.getString(R.string.copy), R.attr.actionModeCopyDrawable, q57Var2));
                }
                ds8 ds8Var8 = ds8.Autofill;
                if (!pv8Var3.m8548m()) {
                    z = false;
                } else if (pv8Var3.f27990z.f40003j) {
                    z = true;
                } else {
                    ft8 ft8Var2 = pv8Var3.f27978n;
                    if (ft8Var2 != null) {
                        ft8Var2.mo240b();
                    }
                    z = false;
                }
                final sv8 sv8Var3 = new sv8(pv8Var3, null, (byte) 2);
                w73 w73Var6 = new w73() { // from class: bv8
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        byte b4 = b3;
                        dc9 dc9Var2 = dc9.f5870a;
                        cp1 cp1Var = cp1.f4897l;
                        y73 y73Var = sv8Var3;
                        zo1 zo1Var3 = zo1Var2;
                        switch (b4) {
                            case 0:
                                e65.m2776G(zo1Var3, null, cp1Var, new w70((byte) 2, null, y73Var), 1);
                                break;
                            default:
                                e65.m2776G(zo1Var3, null, cp1Var, new w70((byte) 3, null, y73Var), 1);
                                break;
                        }
                        return dc9Var2;
                    }
                };
                Resources resources8 = context2.getResources();
                q57 q57Var3 = new q57(w73Var6, (Object) null, pv8Var3, px8Var, (byte) 5);
                if (z) {
                    pe5Var2.m8393a(new cs8(AbstractC0021ak.f918G, resources8.getString(R.string.paste), R.attr.actionModePasteDrawable, q57Var3));
                }
                ds8 ds8Var9 = ds8.Autofill;
                p79 p79Var = pv8Var3.f27965a;
                boolean z8 = dx8.m2612e(p79Var.m8327d().f37528l) != p79Var.m8327d().f37527k.length();
                vv0 vv0Var = new vv0(pv8Var3, (byte) 7);
                vv0 vv0Var2 = new vv0(pv8Var3, (byte) 8);
                Resources resources9 = context2.getResources();
                q57 q57Var4 = new q57(vv0Var2, vv0Var, pv8Var3, px8.f28113k, (byte) 5);
                if (z8) {
                    pe5Var2.m8393a(new cs8(AbstractC0021ak.f919H, resources9.getString(R.string.selectAll), R.attr.actionModeSelectAllDrawable, q57Var4));
                }
                ds8 ds8Var10 = ds8.Autofill;
                if (pv8Var3.m8548m() && dx8.m2611d(pv8Var3.f27965a.m8327d().f37528l)) {
                    b2 = 1;
                }
                vv0 vv0Var3 = new vv0(pv8Var3, (byte) 9);
                Resources resources10 = context2.getResources();
                q57 q57Var5 = new q57(vv0Var3, (Object) null, pv8Var3, px8Var, (byte) 5);
                if (b2 != 0) {
                    pe5Var2.m8393a(new cs8(ds8Var10.f6640i, resources10.getString(ds8Var10.f6641j), ds8Var10.f6642k, q57Var5));
                }
                sr8Var2.m9919a();
                return dc9Var;
            case 10:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                ((w73) obj4).mo240b();
                ((m83) obj3).mo5o(md2Var, ((w73) obj2).mo240b());
                return dc9Var;
            case 11:
                c49 c49Var = (c49) obj4;
                String str9 = (String) obj2;
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("POST");
                wv8.m11692k("https://beta.laneapi.com/tracks/", kb1.m6164f(3, String.valueOf((String) obj3)), "/listens", ho3Var.f13108a);
                if (c49Var == null) {
                    ho3Var.f13111d = lo5Var;
                } else {
                    ho3Var.f13111d = c49Var;
                }
                p91 p91VarM3566a = fk7.m3566a(c49.class);
                try {
                    r99VarM3568c = fk7.m3568c(c49.class);
                    break;
                } catch (Throwable unused) {
                    r99VarM3568c = null;
                }
                wv8.m11688g(p91VarM3566a, r99VarM3568c, ho3Var);
                cf3 cf3Var = ho3Var.f13110c;
                if (str9 != null) {
                    cf3Var.m5282S0("Authorization", str9);
                }
                cf3Var.m5282S0("Content-Type", "application/json");
                return dc9Var;
            case 12:
                q66 q66Var = (q66) obj4;
                String str10 = (String) obj2;
                ho3 ho3Var2 = (ho3) obj;
                ho3Var2.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var2.f13109b = iz1.m5339G("POST");
                wv8.m11692k("https://beta.laneapi.com/tracks/", kb1.m6164f(3, String.valueOf((String) obj3)), "/playback-checkpoints/recover", ho3Var2.f13108a);
                if (q66Var == null) {
                    ho3Var2.f13111d = lo5Var;
                } else {
                    ho3Var2.f13111d = q66Var;
                }
                p91 p91VarM3566a2 = fk7.m3566a(q66.class);
                try {
                    r99VarM3568c2 = fk7.m3568c(q66.class);
                    break;
                } catch (Throwable unused2) {
                    r99VarM3568c2 = null;
                }
                wv8.m11688g(p91VarM3566a2, r99VarM3568c2, ho3Var2);
                cf3 cf3Var2 = ho3Var2.f13110c;
                cf3Var2.m5282S0("Authorization", str10);
                cf3Var2.m5282S0("Content-Type", "application/json");
                return dc9Var;
            case 13:
                j36 j36Var = (j36) obj4;
                String str11 = (String) obj2;
                ho3 ho3Var3 = (ho3) obj;
                ho3Var3.getClass();
                rn3 rn3Var3 = rn3.f30808b;
                ho3Var3.f13109b = iz1.m5339G("POST");
                wv8.m11692k("https://beta.laneapi.com/artist/", kb1.m6164f(3, String.valueOf((String) obj3)), "/candle", ho3Var3.f13108a);
                if (j36Var == null) {
                    ho3Var3.f13111d = lo5Var;
                } else {
                    ho3Var3.f13111d = j36Var;
                }
                p91 p91VarM3566a3 = fk7.m3566a(j36.class);
                try {
                    r99VarM3568c3 = fk7.m3568c(j36.class);
                    break;
                } catch (Throwable unused3) {
                    r99VarM3568c3 = null;
                }
                wv8.m11688g(p91VarM3566a3, r99VarM3568c3, ho3Var3);
                cf3 cf3Var3 = ho3Var3.f13110c;
                if (str11 != null) {
                    cf3Var3.m5282S0("Authorization", str11);
                }
                cf3Var3.m5282S0("Content-Type", "application/json");
                return dc9Var;
            case 14:
                oq1 oq1Var = (oq1) obj4;
                String str12 = (String) obj2;
                ho3 ho3Var4 = (ho3) obj;
                ho3Var4.getClass();
                rn3 rn3Var4 = rn3.f30808b;
                ho3Var4.f13109b = iz1.m5339G("POST");
                wv8.m11692k("https://beta.laneapi.com/comment/", kb1.m6164f(3, String.valueOf((String) obj3)), "/reply", ho3Var4.f13108a);
                if (oq1Var == null) {
                    ho3Var4.f13111d = lo5Var;
                } else {
                    ho3Var4.f13111d = oq1Var;
                }
                p91 p91VarM3566a4 = fk7.m3566a(oq1.class);
                try {
                    r99VarM3568c4 = fk7.m3568c(oq1.class);
                    break;
                } catch (Throwable unused4) {
                    r99VarM3568c4 = null;
                }
                wv8.m11688g(p91VarM3566a4, r99VarM3568c4, ho3Var4);
                cf3 cf3Var4 = ho3Var4.f13110c;
                if (str12 != null) {
                    cf3Var4.m5282S0("Authorization", str12);
                }
                cf3Var4.m5282S0("Content-Type", "application/json");
                return dc9Var;
            case 15:
                lq1 lq1Var = (lq1) obj4;
                String str13 = (String) obj3;
                String str14 = (String) obj2;
                ho3 ho3Var5 = (ho3) obj;
                ho3Var5.getClass();
                rn3 rn3Var5 = rn3.f30808b;
                ho3Var5.f13109b = iz1.m5339G("POST");
                db9.m2295b(ho3Var5.f13108a, "https://beta.laneapi.com/users/me/recommendation-waves");
                if (lq1Var == null) {
                    ho3Var5.f13111d = lo5Var;
                } else {
                    ho3Var5.f13111d = lq1Var;
                }
                p91 p91VarM3566a5 = fk7.m3566a(lq1.class);
                try {
                    r99VarM3568c5 = fk7.m3568c(lq1.class);
                    break;
                } catch (Throwable unused5) {
                    r99VarM3568c5 = null;
                }
                wv8.m11688g(p91VarM3566a5, r99VarM3568c5, ho3Var5);
                cf3 cf3Var5 = ho3Var5.f13110c;
                if (str13 != null) {
                    cf3Var5.m5282S0("Authorization", str13);
                }
                if (str14 != null) {
                    cf3Var5.m5282S0("TZ", str14);
                }
                cf3Var5.m5282S0("Content-Type", "application/json");
                return dc9Var;
            case 16:
                m68 m68Var = (m68) obj4;
                String str15 = (String) obj2;
                ho3 ho3Var6 = (ho3) obj;
                ho3Var6.getClass();
                rn3 rn3Var6 = rn3.f30808b;
                ho3Var6.f13109b = iz1.m5339G("PUT");
                wv8.m11692k("https://beta.laneapi.com/playlists/", kb1.m6164f(3, String.valueOf((String) obj3)), "/visibility", ho3Var6.f13108a);
                if (m68Var == null) {
                    ho3Var6.f13111d = lo5Var;
                } else {
                    ho3Var6.f13111d = m68Var;
                }
                p91 p91VarM3566a6 = fk7.m3566a(m68.class);
                try {
                    r99VarM3568c6 = fk7.m3568c(m68.class);
                    break;
                } catch (Throwable unused6) {
                    r99VarM3568c6 = null;
                }
                wv8.m11688g(p91VarM3566a6, r99VarM3568c6, ho3Var6);
                cf3 cf3Var6 = ho3Var6.f13110c;
                cf3Var6.m5282S0("Authorization", str15);
                cf3Var6.m5282S0("Content-Type", "application/json");
                return dc9Var;
            case 17:
                return m5322a(obj);
            case 18:
                return m5323e(obj);
            default:
                c34 c34Var = (c34) obj4;
                String str16 = (String) obj2;
                ho3 ho3Var7 = (ho3) obj;
                ho3Var7.getClass();
                rn3 rn3Var7 = rn3.f30808b;
                ho3Var7.f13109b = iz1.m5339G("POST");
                wv8.m11692k("https://beta.laneapi.com/playlists/", kb1.m6164f(3, String.valueOf((String) obj3)), "/invites", ho3Var7.f13108a);
                if (c34Var == null) {
                    ho3Var7.f13111d = lo5Var;
                } else {
                    ho3Var7.f13111d = c34Var;
                }
                p91 p91VarM3566a7 = fk7.m3566a(c34.class);
                try {
                    r99VarM3568c7 = fk7.m3568c(c34.class);
                    break;
                } catch (Throwable unused7) {
                    r99VarM3568c7 = null;
                }
                wv8.m11688g(p91VarM3566a7, r99VarM3568c7, ho3Var7);
                cf3 cf3Var7 = ho3Var7.f13110c;
                cf3Var7.m5282S0("Authorization", str16);
                cf3Var7.m5282S0("Content-Type", "application/json");
                return dc9Var;
        }
    }

    public /* synthetic */ iv7(Object obj, Object obj2, Object obj3, byte b) {
        this.f15270i = b;
        this.f15271j = obj;
        this.f15272k = obj2;
        this.f15273l = obj3;
    }
}
