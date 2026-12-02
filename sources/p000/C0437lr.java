package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: lr */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0437lr implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20250i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f20251j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f20252k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f20253l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f20254m;

    public /* synthetic */ C0437lr(xj7 xj7Var, ii5 ii5Var, qi5 qi5Var, Bundle bundle) {
        this.f20250i = (byte) 22;
        this.f20254m = xj7Var;
        this.f20251j = ii5Var;
        this.f20252k = qi5Var;
        this.f20253l = bundle;
    }

    /* JADX INFO: renamed from: a */
    private final Object m6969a(Object obj) {
        c40 c40Var = (c40) this.f20251j;
        xi5 xi5Var = (xi5) this.f20252k;
        C0715t8 c0715t8 = (C0715t8) this.f20253l;
        ef5 ef5Var = (ef5) this.f20254m;
        String str = (String) obj;
        str.getClass();
        fy4.m3719E(xi5Var, c0715t8, ef5Var, str, new C0563p5(EnumC0309i9.f14083o, c40Var.f3681a));
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: e */
    private final Object m6970e(Object obj) {
        String strM5004m;
        uz4 uz4Var = (uz4) this.f20251j;
        C0715t8 c0715t8 = (C0715t8) this.f20252k;
        xi5 xi5Var = (xi5) this.f20253l;
        ef5 ef5Var = (ef5) this.f20254m;
        fg3 fg3Var = (fg3) obj;
        fg3Var.getClass();
        ri7 ri7Var = fg3Var.f9352d;
        String str = fg3Var.f9350b;
        EnumC0527o6 enumC0527o6 = fg3Var.f9349a;
        EnumC0527o6 enumC0527o7 = EnumC0527o6.f24866j;
        if (enumC0527o6 != enumC0527o7) {
            uz4Var.m10843t();
        }
        String strM10105h = c0715t8.m10105h();
        int iOrdinal = enumC0527o6.ordinal();
        boolean zM3776s0 = true;
        if (iOrdinal == 0) {
            lh4 lh4Var = new lh4(ef5Var, (byte) 26);
            id0 id0Var = uz4Var.f36311c;
            if (enumC0527o6 != enumC0527o7 || nl8.m7654p0(str) || (strM5004m = id0Var.m5004m()) == null) {
                zM3776s0 = false;
            } else {
                long jM5005n = id0Var.m5005n();
                uz4Var.m10843t();
                uz4Var.f36321m = e65.m2776G(r00.m9066R(uz4Var), null, null, new nz4(uz4Var, fg3Var, lh4Var, uz4Var.f36322n, strM5004m, jM5005n, (nn1) null), 3);
            }
        } else if (iOrdinal == 1) {
            zM3776s0 = fy4.m3776s0(xi5Var, str, ri7Var != null ? ri7Var.f30601a : null, strM10105h);
        } else if (iOrdinal == 2) {
            zM3776s0 = fy4.m3774r0(xi5Var, str, ri7Var != null ? ri7Var.f30601a : null, strM10105h);
        } else {
            if (iOrdinal != 3) {
                fr2.m3615n();
                return null;
            }
            zM3776s0 = fy4.m3778t0(xi5Var, str, fg3Var.f9351c, ri7Var != null ? ri7Var.f30601a : null, strM10105h);
        }
        return Boolean.valueOf(zM3776s0);
    }

    /* JADX INFO: renamed from: h */
    private final Object m6971h(Object obj) {
        xi5 xi5Var = (xi5) this.f20251j;
        ef5 ef5Var = (ef5) this.f20252k;
        ef5 ef5Var2 = (ef5) this.f20253l;
        ef5 ef5Var3 = (ef5) this.f20254m;
        zy4 zy4Var = (zy4) obj;
        zy4Var.getClass();
        ef5Var.setValue(null);
        ef5Var2.setValue(null);
        if (zy4Var != zy4.Search) {
            ef5Var3.setValue(Boolean.FALSE);
        }
        bz4.m1405s(xi5Var, zy4Var);
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: i */
    private final Object m6972i(Object obj) {
        s96 s96Var = (s96) this.f20251j;
        xi5 xi5Var = (xi5) this.f20252k;
        C0715t8 c0715t8 = (C0715t8) this.f20253l;
        ef5 ef5Var = (ef5) this.f20254m;
        C0563p5 c0563p5 = (C0563p5) obj;
        c0563p5.getClass();
        if (s96Var instanceof r96) {
            r96 r96Var = (r96) s96Var;
            String str = r96Var.f30179a;
            fy4.m3721G(c0715t8, ef5Var, EnumC0527o6.f24869m, str, c0563p5, new qw4((Object) xi5Var, (Object) str, (Object) r96Var.f30181c, (byte) 2));
        } else if (s96Var instanceof k96) {
            fy4.m3719E(xi5Var, c0715t8, ef5Var, ((k96) s96Var).f17501a, c0563p5);
        } else {
            if (!(s96Var instanceof n96)) {
                fr2.m3615n();
                return null;
            }
            fy4.m3720F(xi5Var, c0715t8, ef5Var, ((n96) s96Var).f23454a, c0563p5);
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: j */
    private final Object m6973j(Object obj) {
        zj7 zj7Var = (zj7) this.f20251j;
        yc5 yc5Var = (yc5) this.f20252k;
        xy7 xy7Var = (xy7) this.f20253l;
        C0125d9 c0125d9 = (C0125d9) this.f20254m;
        C0144dt c0144dt = (C0144dt) obj;
        float fFloatValue = ((Number) c0144dt.f6650e.getValue()).floatValue() - zj7Var.f43474i;
        boolean zM1357y = bv4.m1357y(fFloatValue);
        dc9 dc9Var = dc9.f5870a;
        if (!zM1357y) {
            if (!bv4.m1357y(fFloatValue - yc5Var.m12604E(xy7Var, fFloatValue))) {
                c0144dt.m2508a();
                return dc9Var;
            }
            zj7Var.f43474i += fFloatValue;
        }
        if (((Boolean) c0125d9.mo37c(Float.valueOf(zj7Var.f43474i))).booleanValue()) {
            c0144dt.m2508a();
        }
        return dc9Var;
    }

    /* JADX INFO: renamed from: k */
    private final Object m6974k(Object obj) {
        xj7 xj7Var = (xj7) this.f20254m;
        ii5 ii5Var = (ii5) this.f20251j;
        qi5 qi5Var = (qi5) this.f20252k;
        Bundle bundle = (Bundle) this.f20253l;
        bi5 bi5Var = (bi5) obj;
        bi5Var.getClass();
        xj7Var.f40405i = true;
        ii5Var.m5109a(qi5Var, bundle, bi5Var, wn2.f38991i);
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: n */
    private final Object m6975n(Object obj) throws SocketTimeoutException {
        Object oq7Var;
        ak7 ak7Var = (ak7) this.f20251j;
        j11 j11Var = (j11) this.f20252k;
        xg1 xg1Var = (xg1) this.f20253l;
        qo1 qo1Var = (qo1) this.f20254m;
        try {
            ak7Var.f987i = j11Var.read((ByteBuffer) obj);
            return dc9.f5870a;
        } catch (Throwable th) {
            th = th;
            try {
                oq7Var = b04.m737A(qo1Var).mo907w();
            } catch (Throwable th2) {
                oq7Var = new oq7(th2);
            }
            if (oq7Var instanceof oq7) {
                oq7Var = null;
            }
            CancellationException cancellationException = (CancellationException) oq7Var;
            if (cancellationException != null) {
                th = cancellationException;
            }
            if (th instanceof SocketTimeoutException) {
                throw kp3.m6372a(xg1Var, th);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: q */
    private final Object m6976q(Object obj) {
        zo1 zo1Var = (zo1) this.f20251j;
        ef5 ef5Var = (ef5) this.f20252k;
        ef5 ef5Var2 = (ef5) this.f20253l;
        m83 m83Var = (m83) this.f20254m;
        r86 r86Var = (r86) obj;
        r86Var.getClass();
        if (((r86) ef5Var.getValue()) == null) {
            ef5Var.setValue(r86Var);
            ef5Var2.setValue(Boolean.FALSE);
            e65.m2776G(zo1Var, null, null, new C0280hh(m83Var, r86Var, ef5Var2, ef5Var, null, (byte) 19), 3);
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: r */
    private final Object m6977r(Object obj) {
        jg8 jg8Var = (jg8) this.f20251j;
        jg8 jg8Var2 = (jg8) this.f20252k;
        w73 w73Var = (w73) this.f20253l;
        ef5 ef5Var = (ef5) this.f20254m;
        ar7 ar7Var = (ar7) obj;
        ar7Var.getClass();
        float fFloatValue = ((Number) jg8Var.getValue()).floatValue();
        ar7Var.m572q(fFloatValue);
        ar7Var.m573r(fFloatValue);
        float fMo184b = ar7Var.f1547B.mo184b() * 12.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (ar7Var.f1570z >> 32));
        if (fIntBitsToFloat < 1.0f) {
            fIntBitsToFloat = 1.0f;
        }
        float fM7751j = nv4.m7751j(fMo184b / fIntBitsToFloat, 0.0f, 0.5f);
        sw8 sw8Var = (sw8) ef5Var.getValue();
        if ((sw8Var != null ? sw8Var.m9957j(0) : null) == co7.f4707j) {
            fM7751j = 1.0f - fM7751j;
        }
        ar7Var.m577z(yy4.m12756i(fM7751j, 0.5f));
        ar7Var.m562c(nv4.m7751j(((Number) jg8Var2.getValue()).floatValue(), 0.0f, 1.0f));
        ar7Var.m568j((gy0) w73Var.mo240b());
        ar7Var.m565f(false);
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: t */
    private final Object m6978t(Object obj) {
        ud7 ud7Var = (ud7) this.f20251j;
        mm7 mm7Var = (mm7) this.f20253l;
        j05 j05Var = mm7Var.f22482g;
        String str = (String) this.f20254m;
        nt6 nt6Var = (nt6) obj;
        if (ud7Var.f35517a == this.f20252k && z14.m12812k(j05Var.m5402g(), str)) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (cp4.m2003J(nt6Var, false) & 4294967295L));
            gy5 gy5Var = mm7Var.f22485j;
            if (j05Var.m5402g() != null) {
                gy5Var.m4325i(gy5Var.m4324h() + fIntBitsToFloat);
                mm7Var.m7243e();
            }
        }
        nt6Var.m7707a();
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: u */
    private final Object m6979u(Object obj) {
        jg8 jg8Var = (jg8) this.f20251j;
        ef5 ef5Var = (ef5) this.f20252k;
        jg8 jg8Var2 = (jg8) this.f20253l;
        ef5 ef5Var2 = (ef5) this.f20254m;
        md2 md2Var = (md2) obj;
        md2Var.getClass();
        float fFloatValue = ((Number) jg8Var.getValue()).floatValue();
        dc9 dc9Var = dc9.f5870a;
        if (fFloatValue <= 0.0f) {
            return dc9Var;
        }
        iq6 iq6Var = (iq6) ((w73) ef5Var.getValue()).mo240b();
        float fMo859r0 = md2Var.mo859r0(48.0f);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L));
        if (fMo859r0 > fIntBitsToFloat) {
            fMo859r0 = fIntBitsToFloat;
        }
        float fMo859r1 = md2Var.mo859r0((((Number) jg8Var2.getValue()).floatValue() * 2.0f) + 4.0f);
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) - md2Var.mo859r0(3.0f)) - fMo859r1;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) - fMo859r0;
        Float f = (Float) ef5Var2.getValue();
        float fFloatValue2 = fIntBitsToFloat3 * (f != null ? f.floatValue() : iq6Var.f15039g);
        long jM1005c = bc1.m1005c(((((Number) jg8Var2.getValue()).floatValue() * 0.5f) + 0.38f) * fFloatValue, bc1.f2451e);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fFloatValue2)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fMo859r1)) << 32) | (((long) Float.floatToRawIntBits(fMo859r0)) & 4294967295L);
        float f2 = fMo859r1 / 2.0f;
        md2.m7142N0(md2Var, jM1005c, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), null, 240);
        return dc9Var;
    }

    /* JADX INFO: renamed from: v */
    private final Object m6980v(Object obj) {
        zz6 zz6Var = (zz6) this.f20251j;
        sz6 sz6Var = (sz6) this.f20252k;
        ef5 ef5Var = (ef5) this.f20253l;
        ef5 ef5Var2 = (ef5) this.f20254m;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zz6Var.m13191t(sz6Var.f33125a, zBooleanValue)) {
            (zBooleanValue ? (w73) ef5Var.getValue() : (w73) ef5Var2.getValue()).mo240b();
        }
        return dc9.f5870a;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        String lowerCase;
        Object value;
        Object value2;
        md2 md2Var;
        float fHypot;
        int i;
        boolean z;
        boolean z2;
        byte b = this.f20250i;
        byte b2 = 4;
        float f = 0.0f;
        byte b3 = 2;
        kq4 kq4Var = null;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f20254m;
        Object obj3 = this.f20253l;
        Object obj4 = this.f20252k;
        float f2 = 1.0f;
        Object obj5 = this.f20251j;
        switch (b) {
            case 0:
                C0585pr c0585pr = (C0585pr) obj5;
                C0255gt c0255gt = (C0255gt) obj4;
                y73 y73Var = (y73) obj3;
                xj7 xj7Var = (xj7) obj2;
                C0144dt c0144dt = (C0144dt) obj;
                cp4.m2016W(c0144dt, c0585pr.f27702c);
                ky5 ky5Var = c0144dt.f6650e;
                Object objM8476c = c0585pr.m8476c(ky5Var.getValue());
                if (!z14.m12812k(objM8476c, ky5Var.getValue())) {
                    c0585pr.f27702c.f11763j.setValue(objM8476c);
                    c0255gt.f11763j.setValue(objM8476c);
                    if (y73Var != null) {
                        y73Var.mo37c(c0585pr);
                    }
                    c0144dt.m2508a();
                    xj7Var.f40405i = true;
                } else if (y73Var != null) {
                    y73Var.mo37c(c0585pr);
                }
                return dc9Var;
            case 1:
                n83 n83Var = (n83) obj4;
                Object obj6 = (String) obj3;
                ef5 ef5Var = (ef5) obj2;
                String str = (String) obj;
                str.getClass();
                n60 n60Var = (n60) ((y60) obj5).f41396d.getValue();
                fb4 fb4Var = n60Var.f23308a;
                if (fb4Var != null) {
                    String str2 = fb4Var.f9151b;
                    fb4 fb4Var2 = ((n60) ef5Var.getValue()).f23308a;
                    if (z14.m12812k(str2, fb4Var2 != null ? fb4Var2.f9151b : null)) {
                        List list = n60Var.f23310c.f31506a;
                        Iterator it = list.iterator();
                        int i2 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i2 = -1;
                            } else if (!z14.m12812k(((j39) it.next()).f15651a, str)) {
                                i2++;
                            }
                        }
                        if (i2 >= 0) {
                            n83Var.mo25g(list, Integer.valueOf(i2), obj6);
                        }
                    }
                }
                return dc9Var;
            case 2:
                C0951zm c0951zm = (C0951zm) obj5;
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                md2.m7147Z0(md2Var2, c0951zm, bc1.m1005c(0.15f, bc1.f2448b), 0.0f, (vl8) obj4, 52);
                md2.m7153t(md2Var2, c0951zm, (oo4) obj3, 0.0f, (vl8) obj2, null, 0, 52);
                return dc9Var;
            case 3:
                sj4 sj4Var = (sj4) obj5;
                iw8 iw8Var = (iw8) obj4;
                bw8 bw8Var = (bw8) obj3;
                zr3 zr3Var = (zr3) obj2;
                if (sj4Var.m9869b()) {
                    ep3 ep3Var = sj4Var.f32450d;
                    yn1 yn1Var = sj4Var.f32468v;
                    yn1 yn1Var2 = sj4Var.f32469w;
                    ck7 ck7Var = new ck7();
                    iv7 iv7Var = new iv7(ep3Var, yn1Var, ck7Var, b2);
                    i56 i56Var = iw8Var.f15320a;
                    i56Var.mo3007e(bw8Var, zr3Var, iv7Var, yn1Var2);
                    lw8 lw8Var = new lw8(iw8Var, i56Var);
                    iw8Var.f15321b.set(lw8Var);
                    ck7Var.f4584i = lw8Var;
                    sj4Var.f32451e = lw8Var;
                }
                return new C0730tn((byte) 1);
            case 4:
                ox5 ox5Var = (ox5) obj4;
                id0 id0Var = (id0) obj3;
                eq1 eq1Var = (eq1) obj2;
                b45 b45Var = (b45) obj;
                b45Var.getClass();
                if (((Boolean) ((ef5) obj5).getValue()).booleanValue() && z14.m12812k(ox5Var, new ox5(id0Var.m5004m(), Long.valueOf(id0Var.m5005n())))) {
                    cq1 cq1Var = eq1Var.f8193b;
                    mg8 mg8Var = cq1Var.f4938g;
                    if (cq1Var.m2045a()) {
                        cq1Var.m2047c();
                        if (C0823w5.m11384u(b45Var)) {
                            lowerCase = "image/gif";
                        } else {
                            lowerCase = nl8.m7639L0(nl8.m7634G0(b45Var.f2060b, ';')).toString().toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                        }
                        if (r00.m9108q0(new String[]{"image/jpeg", "image/png", "image/gif"}).contains(lowerCase)) {
                            byte[] bArr = b45Var.f2059a;
                            if (bArr.length == 0 || bArr.length >= 5242880) {
                                do {
                                    value = mg8Var.getValue();
                                } while (!mg8Var.m7179k(value, dq1.m2444a((dq1) value, null, null, null, false, jd4.m5641b(mc4.f21560Xb, new Object[0]), false, null, 111)));
                            } else {
                                b45 b45Var2 = new b45(Arrays.copyOf(bArr, bArr.length), lowerCase);
                                if (C0823w5.m11384u(b45Var2)) {
                                    long j = cq1Var.f4940i;
                                    long j2 = cq1Var.f4941j;
                                    ox5 ox5Var2 = cq1Var.f4942k;
                                    do {
                                        value2 = mg8Var.getValue();
                                    } while (!mg8Var.m7179k(value2, dq1.m2444a((dq1) value2, null, null, null, false, null, true, null, 79)));
                                    xf8 xf8VarM2776G = e65.m2776G(cq1Var.f4933b, null, cp1.f4895j, new C0758ue((Object) cq1Var, j, ox5Var2, j2, b45Var2, (nn1) null, (byte) 3), 1);
                                    cq1Var.f4944m = xf8VarM2776G;
                                    xf8VarM2776G.start();
                                } else {
                                    while (true) {
                                        Object value3 = mg8Var.getValue();
                                        b45 b45Var3 = b45Var2;
                                        if (!mg8Var.m7179k(value3, dq1.m2444a((dq1) value3, null, null, b45Var2, false, null, false, null, 107))) {
                                            b45Var2 = b45Var3;
                                        }
                                    }
                                }
                            }
                        } else {
                            cq1Var.m2052h();
                        }
                    }
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                fg2 fg2Var = (fg2) obj4;
                m83 m83Var = (m83) obj3;
                C0765ul c0765ul = (C0765ul) obj2;
                md2 md2Var3 = (md2) obj;
                md2Var3.getClass();
                dn7 dn7Var = (dn7) ((w73) obj5).mo240b();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var3.mo7155h() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var3.mo7155h() & 4294967295L));
                float[] fArr = fg2Var.f9348f;
                float[] fArr2 = fg2Var.f9345c;
                dn7Var.getClass();
                float[] fArr3 = dn7Var.f6413d;
                float[] fArr4 = dn7Var.f6412c;
                float[] fArr5 = dn7Var.f6415f;
                float[] fArr6 = dn7Var.f6411b;
                int i3 = 2;
                float[] fArr7 = dn7Var.f6414e;
                float f3 = fArr7[0];
                float f4 = fArr7[1];
                float f5 = f3 > 0.5f ? fArr7[2] : 0.0f;
                boolean z3 = f3 > 3.5f;
                float f6 = (!z3 || f3 < 4.5f) ? 1.5f : f3 < 5.5f ? 1.28f : 1.58f;
                float f7 = fArr5[0];
                float[] fArr8 = dn7Var.f6416g;
                float f8 = fArr8[0];
                fArr2[0] = fIntBitsToFloat;
                fArr2[1] = fIntBitsToFloat2;
                fArr2[2] = dn7Var.f6410a[0];
                fArr2[3] = f4;
                float[] fArr9 = fg2Var.f9346d;
                fArr9[0] = f3;
                fArr9[1] = f5;
                fArr9[2] = fArr5[1] * f7;
                fArr9[3] = fArr8[1] > 1.5f ? 1.0f : 0.0f;
                float[] fArr10 = fg2Var.f9347e;
                fArr10[0] = f7;
                fArr10[1] = f8;
                fArr10[2] = fArr5[3];
                fArr10[3] = fArr3[3];
                int i4 = 6;
                r00.m9119x(3, 6, fArr3, fg2Var.f9348f);
                fArr[3] = ((((0.092f * f8) + 0.018f) - 0.06f) * f5) + 0.06f;
                int i5 = 0;
                while (i5 < i4) {
                    int i6 = i5 << 2;
                    float f9 = fArr4[i6];
                    float[] fArr11 = fArr2;
                    float f10 = fArr4[i6 + 1];
                    float[] fArr12 = fArr3;
                    float[] fArr13 = fArr4;
                    float fMax = Math.max(0.001f, fArr4[i6 + 2]);
                    int i7 = i6 + 3;
                    float f11 = f5;
                    float fMax2 = Math.max(0.001f, fArr13[i7]);
                    float f12 = i5;
                    boolean z4 = z3;
                    float[] fArr14 = fArr5;
                    float fSin = (float) Math.sin((1.9f * f12) + (0.7f * f4));
                    float fCos = (float) Math.cos((2.1f * f12) + (f4 * 0.47f));
                    float f13 = z4 ? 0.095f * f7 : (fArr12[3] * 0.024f) + 0.014f;
                    int i8 = i5;
                    float[] fArr15 = fg2Var.f9344b[i8];
                    float f14 = f13;
                    float fSin2 = (((float) Math.sin((fArr11[2] * 0.16f) + f12)) * 0.006f) + f9;
                    float fCos2 = (((float) Math.cos((fArr11[2] * 0.12f) + f12)) * 0.006f) + f10;
                    fArr15[0] = ((((f14 * fSin) + ov6.m8174b(f9, 0.5f, f6, 0.5f)) - fSin2) * f11) + fSin2;
                    fArr15[1] = (((((f14 * fCos) * 0.8f) + ov6.m8174b(f10, 0.5f, f6, 0.5f)) - fCos2) * f11) + fCos2;
                    float f15 = f2;
                    float fM7751j = nv4.m7751j(((fArr6[i6] - fArr[0]) - 0.08f) / 0.32f, 0.0f, f15);
                    float f16 = ((((f15 - ((3.0f - (fM7751j * 2.0f)) * (((f8 * 0.22f) * fM7751j) * fM7751j))) * ((fArr14[2] * 0.44f) + 0.47f)) - f15) * f11) + f15;
                    fArr15[2] = f15 / (fMax * f16);
                    fArr15[3] = f15 / (f16 * fMax2);
                    float[] fArr16 = fg2Var.f9343a[i8];
                    r00.m9113t(fArr6, fArr16, 0, i6, i7);
                    fArr16[3] = fArr6[i7] / Math.max(0.025f, fMax * fMax2);
                    i5 = i8 + 1;
                    fArr4 = fArr13;
                    fArr2 = fArr11;
                    fArr3 = fArr12;
                    f5 = f11;
                    fArr5 = fArr14;
                    z3 = z4;
                    i4 = 6;
                    f2 = 1.0f;
                }
                if (m83Var != null) {
                    m83Var.mo5o(md2Var3, fg2Var);
                } else {
                    hj2.m4568b(md2Var3, fg2Var);
                }
                eo9 eo9Var = dn7Var.f6417h;
                if (eo9Var != null) {
                    float f17 = eo9Var.f8145d;
                    if (c0765ul != null && f17 > 0.0f) {
                        bp4 bp4Var = fl2.f9553a;
                        float f18 = eo9Var.f8150i;
                        float f19 = eo9Var.f8149h;
                        float f20 = eo9Var.f8151j;
                        oa1 oa1VarMo194y0 = md2Var3.mo194y0();
                        long jM7889E = oa1VarMo194y0.m7889E();
                        oa1VarMo194y0.m7923v().mo9341i();
                        try {
                            ct7 ct7Var = (ct7) oa1VarMo194y0.f25076j;
                            oa1 oa1Var = (oa1) ct7Var.f5083j;
                            ct7Var.m2128u(0L, Float.intBitsToFloat((int) (oa1Var.m7889E() >> 32)) / 400.0f, Float.intBitsToFloat((int) (oa1Var.m7889E() & 4294967295L)) / 806.0f);
                            fl2.m3571a(md2Var3, eo9Var, false);
                            float fM7751j2 = nv4.m7751j(f17 * eo9Var.f8146e, 0.0f, 1.0f);
                            if (fM7751j2 > 0.0f) {
                                md2Var3.mo179H(bc1.m1005c(fM7751j2 * 0.22f, bc1.f2448b), (((long) Float.floatToRawIntBits(f19 - (0.2f * f20))) << 32) | (((long) Float.floatToRawIntBits(f18 + 2.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(0.4f * f20)) << 32) | (((long) Float.floatToRawIntBits(0.042f * f20)) & 4294967295L));
                                md2 md2Var4 = md2Var3;
                                float f21 = f20 / 780.0f;
                                float width = c0765ul.f35826a.getWidth() * f21;
                                float height = c0765ul.f35826a.getHeight() * f21;
                                long jM5435C = (((long) j15.m5435C(f19 - (width / 2.0f))) << 32) | (((long) j15.m5435C(f18 - (f21 * 810.0f))) & 4294967295L);
                                int iM5435C = j15.m5435C(width);
                                if (iM5435C < 1) {
                                    iM5435C = 1;
                                }
                                int iM5435C2 = j15.m5435C(height);
                                if (iM5435C2 < 1) {
                                    iM5435C2 = 1;
                                }
                                md2.m7152n0(md2Var4, c0765ul, 0L, 0L, jM5435C, (((long) iM5435C) << 32) | (((long) iM5435C2) & 4294967295L), fM7751j2, null, 0, 966);
                                ListIterator listIterator = fl2.f9553a.listIterator(0);
                                while (true) {
                                    ag3 ag3Var = (ag3) listIterator;
                                    if (ag3Var.hasNext()) {
                                        o11 o11Var = (o11) ag3Var.next();
                                        float f22 = eo9Var.f8147f - 0.05f;
                                        float f23 = o11Var.f24664b;
                                        float f24 = o11Var.f24666d;
                                        float fM7751j3 = nv4.m7751j((f22 - (f23 * 0.38f)) / 0.45f, 0.0f, 1.0f) * fM7751j2;
                                        if (fM7751j3 > 0.0f) {
                                            float f25 = o11Var.f24665c;
                                            float f26 = f20 / (1.0f - (0.24f * f25));
                                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(((o11Var.f24663a - (eo9Var.f8152k * f25)) * f26) + f19)) << 32) | (((long) Float.floatToRawIntBits(f18 - (o11Var.f24664b * f26))) & 4294967295L);
                                            int i9 = i3;
                                            float f27 = f24 * (eo9Var.f8143b == i9 ? 7.0f : 5.3f);
                                            long j3 = fl2.f9557e;
                                            md2.m7150h0(md2Var4, j3, f27 * 0.75f, jFloatToRawIntBits, fM7751j3 * 0.05f, null, 112);
                                            md2.m7150h0(md2Var4, j3, f27 * 0.38f, jFloatToRawIntBits, fM7751j3 * 0.15f, null, 112);
                                            md2.m7150h0(md2Var4, fl2.f9556d, f27 * 0.14f, jFloatToRawIntBits, fM7751j3 * 0.88f, null, 112);
                                            md2Var4 = md2Var4;
                                            i3 = i9;
                                        }
                                    } else {
                                        md2Var = md2Var4;
                                    }
                                }
                            } else {
                                md2Var = md2Var3;
                            }
                            fl2.m3571a(md2Var, eo9Var, true);
                        } finally {
                            ov6.m8194v(oa1VarMo194y0, jM7889E);
                        }
                    }
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                xv4 xv4Var = (xv4) obj4;
                yi4 yi4Var = (yi4) obj3;
                jy7 jy7Var = (jy7) obj2;
                ((x92) obj).getClass();
                int iOrdinal = ((r43) obj5).ordinal();
                vv4 vv4Var = vv4.f37615j;
                if (iOrdinal != 1) {
                    if (iOrdinal == 2 && xv4Var != null) {
                        yi4Var.getClass();
                        xv4Var.f40959a.put(vv4Var, new wv4(new C0128dc(yi4Var, (byte) 19), new ik2(yi4Var, b3), yi4Var));
                    }
                } else if (xv4Var != null) {
                    jy7Var.getClass();
                    xv4Var.f40959a.put(vv4Var, new wv4(new g50(jy7Var, (byte) 2), new ae1(jy7Var, (byte) 1), jy7Var));
                }
                return new C0882xr(xv4Var, yi4Var, jy7Var, (byte) 4);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ef5 ef5Var2 = (ef5) obj3;
                ef5 ef5Var3 = (ef5) obj2;
                ((u73) obj5).f35235g.m11910j((Integer) obj);
                Boolean bool = Boolean.FALSE;
                ((ef5) obj4).setValue(bool);
                if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                    ef5Var3.setValue(Boolean.TRUE);
                }
                ef5Var2.setValue(bool);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                CancellationSignal cancellationSignal = (CancellationSignal) obj5;
                da3 da3Var = (da3) obj4;
                Context context = da3Var.f5764c;
                Executor executor = (Executor) obj3;
                lr1 lr1Var = (lr1) obj2;
                w06 w06Var = (w06) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!as1.m580a(cancellationSignal)) {
                    Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
                    rr1.m9413a(da3Var.f5768g, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", w06Var.f37901i);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!as1.m580a(cancellationSignal)) {
                            executor.execute(new xr1(lr1Var, (byte) 7));
                        }
                    }
                    break;
                }
                return dc9Var;
            case 9:
                vd3 vd3Var = (vd3) obj5;
                e42 e42Var = (e42) obj4;
                bc1[] bc1VarArr = (bc1[]) obj2;
                md2 md2Var5 = (md2) obj;
                md2Var5.getClass();
                ((hy5) obj3).m4727h();
                if (vd3Var != null) {
                    float[] fArr17 = vd3Var.f36876a.f15954a;
                    float fMo184b = e42Var.mo184b();
                    float fMo184b2 = e42Var.mo184b();
                    oa1 oa1VarMo194y1 = md2Var5.mo194y0();
                    long jM7889E2 = oa1VarMo194y1.m7889E();
                    oa1VarMo194y1.m7923v().mo9341i();
                    try {
                        ((ct7) oa1VarMo194y1.f25076j).m2128u(0L, fMo184b, fMo184b2);
                        int i10 = 0;
                        while (i10 < fArr17.length) {
                            float f28 = fArr17[i10];
                            int i11 = i10 + 1;
                            float f29 = fArr17[i11];
                            float f30 = fArr17[i10 + 4];
                            float f31 = fArr17[i10 + 5];
                            float f32 = vd3Var.f36881f;
                            if (f32 > f) {
                                fHypot = ((float) Math.hypot(f28 - f30, f29 - f31)) / f32;
                                if (fHypot > 1.0f) {
                                    fHypot = 1.0f;
                                }
                            } else {
                                fHypot = f;
                            }
                            md2.m7150h0(md2Var5, bc1VarArr[nv4.m7752k(j15.m5435C(fHypot * 255.0f), 0, 255)].f2457a, fArr17[i10 + 6], (((long) Float.floatToRawIntBits(fArr17[i10])) << 32) | (((long) Float.floatToRawIntBits(fArr17[i11])) & 4294967295L), 0.0f, null, 120);
                            i10 += 7;
                            f = 0.0f;
                        }
                    } finally {
                        ov6.m8194v(oa1VarMo194y1, jM7889E2);
                    }
                    break;
                }
                return dc9Var;
            case 10:
                cy3 cy3Var = (cy3) obj4;
                zj7 zj7Var = (zj7) obj3;
                zo1 zo1Var = (zo1) obj2;
                long jLongValue = ((Long) obj).longValue();
                jg8 jg8Var = (jg8) ((ef5) obj5).getValue();
                long jLongValue2 = jg8Var != null ? ((Number) jg8Var.getValue()).longValue() : jLongValue;
                long j4 = cy3Var.f5264c;
                kf5 kf5Var = cy3Var.f5262a;
                if (j4 == Long.MIN_VALUE || zj7Var.f43474i != cp4.m1995B(zo1Var.mo672f())) {
                    cy3Var.f5264c = jLongValue;
                    Object[] objArr = kf5Var.f17776i;
                    int i12 = kf5Var.f17778k;
                    for (int i13 = 0; i13 < i12; i13++) {
                        ((by3) objArr[i13]).f3438n = true;
                    }
                    zj7Var.f43474i = cp4.m1995B(zo1Var.mo672f());
                }
                float f33 = zj7Var.f43474i;
                if (f33 == 0.0f) {
                    Object[] objArr2 = kf5Var.f17776i;
                    int i14 = kf5Var.f17778k;
                    for (int i15 = 0; i15 < i14; i15++) {
                        by3 by3Var = (by3) objArr2[i15];
                        by3Var.f3435k.setValue(by3Var.f3436l.f31017c);
                        by3Var.f3438n = true;
                    }
                } else {
                    long j5 = (long) ((jLongValue2 - cy3Var.f5264c) / f33);
                    Object[] objArr3 = kf5Var.f17776i;
                    int i16 = kf5Var.f17778k;
                    boolean z5 = true;
                    for (int i17 = 0; i17 < i16; i17++) {
                        by3 by3Var2 = (by3) objArr3[i17];
                        boolean zM13099e = by3Var2.f3437m;
                        if (!zM13099e) {
                            by3Var2.f3440p.f5263b.setValue(Boolean.FALSE);
                            if (by3Var2.f3438n) {
                                by3Var2.f3438n = false;
                                by3Var2.f3439o = j5;
                            }
                            long j6 = j5 - by3Var2.f3439o;
                            by3Var2.f3435k.setValue(by3Var2.f3436l.mo5905f(j6));
                            zM13099e = by3Var2.f3436l.m13099e(j6);
                            by3Var2.f3437m = zM13099e;
                        }
                        if (!zM13099e) {
                            z5 = false;
                        }
                    }
                    cy3Var.f5265d.setValue(Boolean.valueOf(!z5));
                }
                return dc9Var;
            case 11:
                ArrayList arrayList = (ArrayList) obj5;
                ak7 ak7Var = (ak7) obj4;
                List list2 = (List) obj3;
                cg4 cg4Var = (cg4) obj2;
                rv6 rv6Var = (rv6) obj;
                um8 um8Var = rv6Var.f31204e;
                int iMo3491d = um8Var != null ? um8Var.mo3491d() : 0;
                int iMo3490c = 0;
                for (int i18 = 0; i18 < iMo3491d; i18++) {
                    bv5 bv5Var = cg4Var.f4251r;
                    um8 um8Var2 = rv6Var.f31204e;
                    iMo3490c += (int) (bv5Var == bv5.f3294i ? (um8Var2 != null ? um8Var2.mo3490c(i18) : 0L) & 4294967295L : (um8Var2 != null ? um8Var2.mo3490c(i18) : 0L) >> 32);
                }
                if (arrayList != null) {
                    arrayList.add(Integer.valueOf(iMo3490c));
                }
                if (ak7Var.f987i != list2.size()) {
                    ak7Var.f987i++;
                }
                return dc9Var;
            case 12:
                xh4 xh4Var = (xh4) obj5;
                xh4Var.f40300c = new d92((ih4) obj4, (vm8) obj3, (sv6) obj2);
                return new C0198f9(xh4Var, (byte) 16);
            case 13:
                ir4 ir4Var = (ir4) obj5;
                ef5 ef5Var4 = (ef5) obj4;
                sn4 sn4Var = (sn4) obj;
                sn4Var.getClass();
                ef5Var4.setValue(Boolean.TRUE);
                ir4Var.m5246u(true);
                return new qq4(sn4Var, (r49) obj3, ir4Var, ef5Var4, (ef5) obj2, (byte) 0);
            case 14:
                ir4 ir4Var2 = (ir4) obj5;
                ef5 ef5Var5 = (ef5) obj3;
                m83 m83Var2 = (m83) obj2;
                String str3 = (String) obj;
                str3.getClass();
                if (((Boolean) ((ef5) obj4).getValue()).booleanValue() && ir4Var2.m5245t(((fr4) ef5Var5.getValue()).f9854i)) {
                    List<eq4> list3 = ((fr4) ef5Var5.getValue()).f9846a;
                    list3.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    for (eq4 eq4Var : list3) {
                        j39 j39VarM6959t = lq4.m6959t(eq4Var);
                        ox5 ox5Var3 = j39VarM6959t != null ? new ox5(eq4Var.f8198a, j39VarM6959t) : null;
                        if (ox5Var3 != null) {
                            arrayList2.add(ox5Var3);
                        }
                    }
                    int size = arrayList2.size();
                    int i19 = 0;
                    int i20 = 0;
                    while (true) {
                        if (i20 < size) {
                            Object obj7 = arrayList2.get(i20);
                            i20++;
                            if (z14.m12812k(((ox5) obj7).f26456i, str3)) {
                                i = i19;
                            } else {
                                i19++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        ArrayList arrayList3 = new ArrayList(yb1.m12566V(arrayList2, 10));
                        int size2 = arrayList2.size();
                        int i21 = 0;
                        while (i21 < size2) {
                            Object obj8 = arrayList2.get(i21);
                            i21++;
                            arrayList3.add((j39) ((ox5) obj8).f26457j);
                        }
                        kq4Var = new kq4(i, arrayList3);
                    }
                    if (kq4Var != null) {
                        m83Var2.mo5o(kq4Var.f18478a, Integer.valueOf(kq4Var.f18479b));
                    }
                }
                return dc9Var;
            case 15:
                ir4 ir4Var3 = (ir4) obj5;
                ef5 ef5Var6 = (ef5) obj3;
                ef5 ef5Var7 = (ef5) obj2;
                String str4 = (String) obj;
                str4.getClass();
                if (((Boolean) ((ef5) obj4).getValue()).booleanValue() && ir4Var3.m5245t(((fr4) ef5Var6.getValue()).f9854i)) {
                    ef5Var7.setValue(str4);
                }
                return dc9Var;
            case 16:
                bk7 bk7Var = (bk7) obj5;
                v80 v80Var = (v80) obj4;
                y80 y80Var = (y80) obj3;
                jg8 jg8Var2 = (jg8) obj2;
                long jLongValue3 = ((Long) obj).longValue();
                long j7 = bk7Var.f2804i;
                if (j7 >= 0) {
                    long j8 = jLongValue3 - j7;
                    boolean zM10975a = v80Var.m10975a();
                    hy5 hy5Var = v80Var.f36736a;
                    if (zM10975a || j8 >= 32000000) {
                        double dM7754m = nv4.m7754m(j8, 0L, 100000000L) / 1.0E9d;
                        float fFloatValue = ((Number) jg8Var2.getValue()).floatValue();
                        short s = y80Var.f41505h;
                        float[] fArr18 = v80Var.f36738c;
                        v80Var.f36737b = (((double) fFloatValue) * dM7754m) + v80Var.f36737b;
                        v80Var.f36743h = Math.min(1.0d, (dM7754m / 0.65d) + v80Var.f36743h);
                        double d = v80Var.f36742g;
                        if (d < 1.0d) {
                            z = true;
                            double dMin = Math.min(1.0d, ((dM7754m * 1000.0d) / ((double) s)) + d);
                            v80Var.f36742g = dMin;
                            float f34 = (float) dMin;
                            float fM10159b = tc5.m10159b(f34, 2.0f, 3.0f, f34 * f34);
                            int length = fArr18.length;
                            for (int i22 = 0; i22 < length; i22++) {
                                float f35 = v80Var.f36739d[i22];
                                fArr18[i22] = ov6.m8174b(v80Var.f36740e[i22], f35, fM10159b, f35);
                            }
                        } else {
                            z = true;
                        }
                        hy5Var.m4728i(hy5Var.m4727h() + 1);
                    } else {
                        z2 = false;
                    }
                    return Boolean.valueOf(z2);
                }
                z = true;
                bk7Var.f2804i = jLongValue3;
                z2 = z;
                return Boolean.valueOf(z2);
            case 17:
                return m6969a(obj);
            case 18:
                return m6970e(obj);
            case 19:
                return m6971h(obj);
            case 20:
                return m6972i(obj);
            case 21:
                return m6973j(obj);
            case 22:
                return m6974k(obj);
            case 23:
                return m6975n(obj);
            case 24:
                return m6976q(obj);
            case 25:
                return m6977r(obj);
            case 26:
                return m6978t(obj);
            case 27:
                return m6979u(obj);
            case 28:
                return m6980v(obj);
            default:
                z37 z37Var = (z37) obj5;
                m83 m83Var3 = (m83) obj4;
                a47 a47Var = (a47) obj3;
                z37 z37Var2 = (z37) obj;
                z37Var2.getClass();
                ((ef5) obj2).setValue(null);
                if (z37Var2 != z37Var) {
                    m83Var3.mo5o(a47Var.f152a, z37Var2);
                }
                return dc9Var;
        }
    }

    public /* synthetic */ C0437lr(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.f20250i = b;
        this.f20251j = obj;
        this.f20252k = obj2;
        this.f20253l = obj3;
        this.f20254m = obj4;
    }

    public /* synthetic */ C0437lr(ArrayList arrayList, ak7 ak7Var, List list, int i, cg4 cg4Var) {
        this.f20250i = (byte) 11;
        this.f20251j = arrayList;
        this.f20252k = ak7Var;
        this.f20253l = list;
        this.f20254m = cg4Var;
    }
}
