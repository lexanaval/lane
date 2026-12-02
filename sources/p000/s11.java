package p000;

import android.graphics.Path;
import android.graphics.RectF;
import android.os.CancellationSignal;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s11 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31412i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f31413j;

    public /* synthetic */ s11(Object obj, byte b) {
        this.f31412i = b;
        this.f31413j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x01a3  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        String str;
        String str2;
        String strConcat;
        int length;
        int i;
        String str3;
        C0255gt c0255gt;
        float f;
        int i2;
        int i3;
        byte b = this.f31412i;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f31413j;
        switch (b) {
            case 0:
                ((x92) obj).getClass();
                return new C0198f9((v11) obj2, (byte) 8);
            case 1:
                n31 n31Var = (n31) obj2;
                Throwable th = (Throwable) obj;
                if (th != null) {
                    n31Var.mo1156a(th);
                }
                return dc9Var;
            case 2:
                StringBuilder sb = (StringBuilder) obj2;
                Byte b2 = (Byte) obj;
                byte bByteValue = b2.byteValue();
                if (bByteValue == 32) {
                    sb.append("%20");
                } else if (kb1.f17554a.contains(b2) || kb1.f17556c.contains(b2)) {
                    sb.append((char) bByteValue);
                } else {
                    sb.append(kb1.m6166h(bByteValue));
                }
                return dc9Var;
            case 3:
                iy5 iy5Var = (iy5) obj2;
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                int iM7752k = nv4.m7752k((int) (((Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) / u41Var.mo184b()) * (Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) / u41Var.mo184b())) / 4200.0f), 0, 96);
                qq9 qq9Var = new qq9(1225, 0);
                float fMo184b = u41Var.mo184b() * 6.0f;
                float fIntBitsToFloat = (2.0f * fMo184b) + Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L));
                ie8[] ie8VarArr = new ie8[iM7752k];
                for (int i4 = 0; i4 < iM7752k; i4++) {
                    float fMo1128b = qq9Var.mo1128b();
                    float f2 = fMo1128b * fMo1128b;
                    double dMo1686a = (((((long) qq9Var.mo1686a(26)) << 27) + ((long) qq9Var.mo1686a(27))) / 9.007199254740992E15d) * 2.0d * 3.141592653589793d;
                    float fMo184b2 = u41Var.mo184b() * ((8.0f * f2) + 3.0f);
                    ie8VarArr[i4] = new ie8(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) * qq9Var.mo1128b(), qq9Var.mo1128b() * fIntBitsToFloat, u41Var.mo184b() * ((qq9Var.mo1128b() * 3.0f) + (19.0f * f2) + 9.0f), fMo184b2 * ((float) Math.cos(dMo1686a)), fMo184b2 * ((float) Math.sin(dMo1686a)), u41Var.mo184b() * ((1.1f * f2) + 0.55f), jo7.m5801h(f2 > 0.6f ? 4294962125L : 4293256937L), (0.49f * f2) + 0.17f, f2 > 0.72f);
                }
                return u41Var.m10604c(new we1(iy5Var, ie8VarArr, fIntBitsToFloat, fMo184b));
            case 4:
                CancellationSignal cancellationSignal = (CancellationSignal) obj2;
                if (((Throwable) obj) != null) {
                    cancellationSignal.cancel();
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ri1 ri1Var = (ri1) obj2;
                C0843wp c0843wp = ri1Var.f30539x;
                if (c0843wp != null) {
                    return c0843wp;
                }
                C0843wp c0843wp2 = new C0843wp(ri1Var.f30516a);
                ri1Var.f30539x = c0843wp2;
                return c0843wp2;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((r74) obj).getClass();
                qz2.m9038a((qz2) obj2);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                byte[] bArr = (byte[]) obj2;
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, bArr == null ? jd4.m5641b(mc4.f21932w, new Object[0]) : jd4.m5641b(mc4.f21234C0, new Object[0]));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                qr1 qr1Var = (qr1) obj2;
                fa3 fa3Var = (fa3) obj;
                fa3Var.getClass();
                qr1Var.m8877d().execute(new or1(qr1Var, fa3Var, (byte) 1));
                return dc9Var;
            case 9:
                vr1 vr1Var = (vr1) obj2;
                fa3 fa3Var2 = (fa3) obj;
                fa3Var2.getClass();
                vr1Var.m11099d().execute(new ur1(vr1Var, fa3Var2, (byte) 2));
                return dc9Var;
            case 10:
                sw1 sw1Var = (sw1) obj2;
                rp8 rp8Var = sw1Var.f32965j;
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    sw1Var.f32963h.m2132y(new av2(th2));
                }
                if (rp8Var.mo3196a()) {
                    ((iu2) rp8Var.getValue()).close();
                }
                return dc9Var;
            case 11:
                char c = ' ';
                cp7 cp7Var = (cp7) obj;
                cp7Var.getClass();
                if (((Set) obj2).contains(cp7Var.f4912a)) {
                    String str4 = cp7Var.f4914c;
                    String str5 = cp7Var.f4913b;
                    if (!nl8.m7654p0(str4)) {
                        int i5 = 0;
                        while (i5 < str5.length()) {
                            char cCharAt = str5.charAt(i5);
                            if (cCharAt > c && cCharAt != 127) {
                                i5++;
                                c = ' ';
                            }
                        }
                        String str6 = cp7Var.f4915d;
                        if (str6 == null || ul8.m10761Y(nl8.m7639L0(nl8.m7634G0(str6, ';')).toString(), "image/", true)) {
                            try {
                                vd9 vd9VarM8844c = qp4.m8844c(str5);
                                if (z14.m12812k(vd9VarM8844c.f36928r, eb9.f7441l) && !nl8.m7654p0(vd9VarM8844c.f36919i) && (((str = vd9VarM8844c.f36923m) == null || str.length() == 0) && ((str2 = vd9VarM8844c.f36924n) == null || str2.length() == 0))) {
                                    z = true;
                                }
                            } catch (bb9 | cb9 | IllegalArgumentException unused) {
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 12:
                ((r34) obj2).m9145q0();
                return dc9Var;
            case 13:
                x52 x52Var = (x52) obj2;
                sn4 sn4Var = (sn4) obj;
                sn4Var.getClass();
                x52Var.m11875t(true);
                return new C0710t3(sn4Var, x52Var, (byte) 1);
            case 14:
                ((h92) obj2).f12393t = true;
                return dc9Var;
            case 15:
                lb2 lb2Var = (lb2) obj2;
                rb2 rb2Var = (rb2) obj;
                if (!rb2Var.f23501i.f23514v) {
                    return l89.f19406j;
                }
                sb2 sb2Var = rb2Var.f30265y;
                if (sb2Var != null) {
                    sb2Var.mo8939L(lb2Var);
                }
                rb2Var.f30265y = null;
                rb2Var.f30264x = null;
                return l89.f19405i;
            case 16:
                y93 y93Var = (y93) obj;
                return Boolean.valueOf(y93Var instanceof cd2 ? ((Boolean) ((ks1) obj2).mo37c(y93Var)).booleanValue() : true);
            case 17:
                v86 v86Var = (v86) obj;
                v86Var.getClass();
                return Boolean.valueOf(!z14.m12812k(v86Var.f36753b, ((ai2) obj2).f836f));
            case 18:
                ql2 ql2Var = (ql2) obj;
                String str7 = ((ql2) obj2) == ql2Var ? " > " : "   ";
                if (!(ql2Var instanceof pe1)) {
                    if (ql2Var instanceof g68) {
                        g68 g68Var = (g68) ql2Var;
                        length = g68Var.f10631a.f32825j.length();
                        i = g68Var.f10632b;
                        str3 = "SetComposingTextCommand(text.length=";
                    } else if (ql2Var instanceof f68) {
                        strConcat = ((f68) ql2Var).toString();
                    } else if (ql2Var instanceof z32) {
                        strConcat = ((z32) ql2Var).toString();
                    } else if (ql2Var instanceof a42) {
                        strConcat = ((a42) ql2Var).toString();
                    } else if (ql2Var instanceof n68) {
                        strConcat = ((n68) ql2Var).toString();
                    } else if (ql2Var instanceof dv2) {
                        strConcat = "FinishComposingTextCommand()";
                    } else if (ql2Var instanceof y32) {
                        strConcat = "DeleteAllCommand()";
                    } else {
                        String strM8338d = fk7.m3566a(ql2Var.getClass()).m8338d();
                        if (strM8338d == null) {
                            strM8338d = "{anonymous EditCommand}";
                        }
                        strConcat = "Unknown EditCommand: ".concat(strM8338d);
                    }
                    return str7.concat(strConcat);
                }
                pe1 pe1Var = (pe1) ql2Var;
                length = pe1Var.f27170a.f32825j.length();
                i = pe1Var.f27171b;
                str3 = "CommitTextCommand(text.length=";
                strConcat = tc5.m10169l(str3, length, ", newCursorPosition=", i, ")");
                return str7.concat(strConcat);
            case 19:
                kf5 kf5Var = (kf5) obj2;
                Object[] objArr = kf5Var.f17776i;
                int i6 = kf5Var.f17778k;
                for (int i7 = 0; i7 < i6; i7++) {
                    ((t15) objArr[i7]).mo279d();
                }
                return dc9Var;
            case 20:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m575u((mt7) obj2);
                ar7Var.m565f(true);
                return dc9Var;
            case 21:
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                ar7Var2.m562c(((nc6) obj2).f23655b);
                return dc9Var;
            case 22:
                ar7 ar7Var3 = (ar7) obj;
                ar7Var3.getClass();
                ar7Var3.m560D(Float.intBitsToFloat((int) (ar7Var3.f1570z & 4294967295L)) * (1.0f - ((Number) ((ae6) obj2).f639f.getValue()).floatValue()));
                ar7Var3.m575u(ot7.m8136b(28.0f));
                ar7Var3.m565f(true);
                return dc9Var;
            case 23:
                ((x92) obj).getClass();
                return new ta3((ya3) obj2, (byte) 1);
            case 24:
                C0255gt c0255gt2 = (C0255gt) obj2;
                u41 u41Var2 = (u41) obj;
                u41Var2.getClass();
                byte b3 = 32;
                C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                C0951zm c0951zmM1818a2 = AbstractC0100cn.m1818a();
                float fMo184b3 = u41Var2.mo184b() * 6.0f;
                float fMo184b4 = u41Var2.mo184b() * 1.4f;
                float fMo184b5 = u41Var2.mo184b() * 0.9f;
                int iIntBitsToFloat = ((int) (Float.intBitsToFloat((int) (u41Var2.f35073i.mo4499h() >> 32)) / fMo184b3)) + 1;
                int iIntBitsToFloat2 = ((int) (Float.intBitsToFloat((int) (u41Var2.f35073i.mo4499h() & 4294967295L)) / fMo184b3)) + 1;
                if (Float.intBitsToFloat((int) (u41Var2.f35073i.mo4499h() >> 32)) <= 0.0f || Float.intBitsToFloat((int) (u41Var2.f35073i.mo4499h() & 4294967295L)) <= 0.0f) {
                    c0255gt = c0255gt2;
                    f = fMo184b4;
                } else {
                    int i8 = -1;
                    if (-1 <= iIntBitsToFloat2) {
                        int i9 = -1;
                        while (true) {
                            float f3 = i9 * fMo184b3;
                            byte b4 = b3;
                            f = fMo184b4;
                            float fIntBitsToFloat2 = f3 / Float.intBitsToFloat((int) (u41Var2.f35073i.mo4499h() & 4294967295L));
                            if (i8 <= iIntBitsToFloat) {
                                int i10 = i8;
                                while (true) {
                                    float f4 = i10 * fMo184b3;
                                    int i11 = iIntBitsToFloat;
                                    i3 = i9;
                                    double d = fIntBitsToFloat2;
                                    double dIntBitsToFloat = f4 / Float.intBitsToFloat((int) (u41Var2.f35073i.mo4499h() >> (b4 == true ? 1L : 0L)));
                                    float fM7751j = nv4.m7751j((float) (((Math.cos((d * 3.0d) + (dIntBitsToFloat * 7.0d)) * 0.45d) + (Math.sin((8.0d * d) - (5.0d * dIntBitsToFloat)) * 0.55d) + 1.0d) * 0.5d), 0.0f, 1.0f);
                                    float fM8198z = ov6.m8198z(fM7751j, 0.13f, 0.085f, fMo184b3);
                                    C0951zm c0951zm = fM7751j > 0.64f ? c0951zmM1818a2 : c0951zmM1818a;
                                    float f5 = f4 - fM8198z;
                                    float f6 = f3 - fM8198z;
                                    float f7 = f4 + fM8198z;
                                    float f8 = fM8198z + f3;
                                    c0255gt = c0255gt2;
                                    RectF rectF = c0951zm.f43577b;
                                    if (rectF == null) {
                                        rectF = new RectF();
                                        c0951zm.f43577b = rectF;
                                    }
                                    rectF.set(f5, f6, f7, f8);
                                    Path path = c0951zm.f43576a;
                                    RectF rectF2 = c0951zm.f43577b;
                                    rectF2.getClass();
                                    path.addOval(rectF2, Path.Direction.CCW);
                                    i2 = i11;
                                    if (i10 != i2) {
                                        i10++;
                                        i9 = i3;
                                        iIntBitsToFloat = i2;
                                        c0255gt2 = c0255gt;
                                    }
                                }
                            } else {
                                c0255gt = c0255gt2;
                                i2 = iIntBitsToFloat;
                                i3 = i9;
                            }
                            if (i3 != iIntBitsToFloat2) {
                                i9 = i3 + 1;
                                b3 = b4 == true ? 1 : 0;
                                fMo184b4 = f;
                                iIntBitsToFloat = i2;
                                c0255gt2 = c0255gt;
                                i8 = -1;
                            }
                        }
                    } else {
                        c0255gt = c0255gt2;
                        f = fMo184b4;
                    }
                }
                return u41Var2.m10604c(new bb3(c0255gt, f, fMo184b5, c0951zmM1818a, c0951zmM1818a2));
            case 25:
                f11 f11Var = (f11) obj2;
                if (xb3.f40047b.compareAndSet(false, true)) {
                    f11Var.mo3253d(dc9Var);
                }
                return dc9Var;
            case 26:
                md2 md2Var = (md2) obj;
                x61 x61VarM7923v = md2Var.mo194y0().m7923v();
                m83 m83Var = ((gd3) obj2).f10917l;
                if (m83Var != null) {
                    m83Var.mo5o(x61VarM7923v, (dd3) md2Var.mo194y0().f25077k);
                }
                return dc9Var;
            case 27:
                rd3 rd3Var = (rd3) obj2;
                xh9 xh9Var = (xh9) obj;
                rd3Var.m9249g(xh9Var);
                y73 y73Var = rd3Var.f30317i;
                if (y73Var != null) {
                    y73Var.mo37c(xh9Var);
                }
                return dc9Var;
            case 28:
                ((x92) obj).getClass();
                return new C0198f9((u71) obj2, (byte) 11);
            default:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                z64[] z64VarArr = m38.f20786a;
                o38Var2.mo1515a(l38.f19054C, zl5.m13004D((C0699st) obj2));
                return dc9Var;
        }
    }

    public /* synthetic */ s11(Object obj, Object obj2, byte b) {
        this.f31412i = b;
        this.f31413j = obj;
    }
}
