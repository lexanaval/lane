package p000;

import android.opengl.Matrix;
import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import com.google.android.filament.Engine;
import com.google.android.filament.TransformManager;
import com.google.android.filament.gltfio.FilamentAsset;

/* JADX INFO: renamed from: s3 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0673s3 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f31505p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0673s3(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f31505p = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        Object value;
        Object value2;
        ContentCaptureSession contentCaptureSessionM2133a;
        w00 w00Var;
        Object value3;
        Object value4;
        o20 o20Var;
        String str;
        Object value5;
        Object value6;
        vg7 vg7Var;
        String str2;
        String str3;
        Object value7;
        Object value8;
        n60 n60Var;
        String str4;
        byte b = this.f31505p;
        int iIntValue = 1;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f41330j;
        switch (b) {
            case 0:
                ((C0120d4) obj).m2218t();
                return dc9Var;
            case 1:
                return ((C0715t8) obj).m10101d();
            case 2:
                return ((C0715t8) obj).m10105h();
            case 3:
                return ((C0715t8) obj).m10105h();
            case 4:
                ((C0715t8) obj).m10109l();
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0795ve c0795ve = ((C0131df) obj).f6027b;
                mg8 mg8Var = c0795ve.f36939f;
                if (!((C0943ze) mg8Var.getValue()).f43212j && !((C0943ze) mg8Var.getValue()).f43207e && !((C0943ze) mg8Var.getValue()).f43208f) {
                    c0795ve.m11006d();
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0795ve c0795ve2 = ((C0131df) obj).f6027b;
                mg8 mg8Var2 = c0795ve2.f36939f;
                String str5 = c0795ve2.f36943j;
                if (str5 != null) {
                    C0943ze c0943ze = (C0943ze) mg8Var2.getValue();
                    if (c0943ze.f43203a != null && !c0943ze.f43206d && c0943ze.f43209g && !c0943ze.f43208f) {
                        long j = c0795ve2.f36944k;
                        do {
                            value = mg8Var2.getValue();
                        } while (!mg8Var2.m7179k(value, C0943ze.m12920a((C0943ze) value, null, null, null, false, true, false, false, null, false, false, false, 3935)));
                        c0795ve2.f36952s = e65.m2776G(c0795ve2.f36934a, null, null, new C0082c5(c0795ve2, str5, j, (nn1) null, (byte) 1), 3);
                    }
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                C0795ve c0795ve3 = ((C0131df) obj).f6027b;
                mg8 mg8Var3 = c0795ve3.f36939f;
                String str6 = c0795ve3.f36943j;
                if (str6 != null) {
                    C0943ze c0943ze2 = (C0943ze) mg8Var3.getValue();
                    if (c0943ze2.f43203a != null && !c0943ze2.f43206d && !c0943ze2.f43214l) {
                        long j2 = c0795ve3.f36944k;
                        boolean z = !c0943ze2.f43213k;
                        c0795ve3.f36945l++;
                        xf8 xf8Var = c0795ve3.f36948o;
                        if (xf8Var != null) {
                            xf8Var.mo895i(null);
                        }
                        do {
                            value2 = mg8Var3.getValue();
                        } while (!mg8Var3.m7179k(value2, C0943ze.m12920a((C0943ze) value2, null, null, null, false, false, false, false, null, false, false, true, 1791)));
                        c0795ve3.f36950q = e65.m2776G(c0795ve3.f36934a, null, null, new C0792vb(c0795ve3, c0943ze2, z, str6, j2, null, (byte) 1), 3);
                    }
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((C0471mo) obj).m7258c();
                return dc9Var;
            case 9:
                ((C0798vh) obj).m11030f();
                return dc9Var;
            case 10:
                ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = (ChoreographerFrameCallbackC0539oi) obj;
                ou0 ou0Var = choreographerFrameCallbackC0539oi.f25431s;
                float[] fArr = choreographerFrameCallbackC0539oi.f25433u;
                C0471mo c0471mo = choreographerFrameCallbackC0539oi.f25422j;
                Engine engine = (Engine) c0471mo.f22520a.f31635j;
                FilamentAsset filamentAsset = c0471mo.f22528i;
                if (filamentAsset == null) {
                    fr2.m3619r("Required value was null.");
                    return null;
                }
                Matrix.setIdentityM(fArr, 0);
                float[] fArr2 = c0471mo.f22530k;
                Matrix.translateM(fArr, 0, fArr2[0], fArr2[1], fArr2[2]);
                Matrix.rotateM(choreographerFrameCallbackC0539oi.f25433u, 0, (float) ou0Var.f26253a, 1.0f, 0.0f, 0.0f);
                Matrix.rotateM(choreographerFrameCallbackC0539oi.f25433u, 0, (float) ou0Var.f26254b, 0.0f, 1.0f, 0.0f);
                Matrix.translateM(fArr, 0, -fArr2[0], -fArr2[1], -fArr2[2]);
                Matrix.multiplyMM(choreographerFrameCallbackC0539oi.f25432t, 0, choreographerFrameCallbackC0539oi.f25433u, 0, c0471mo.f22529j, 0);
                TransformManager transformManager = engine.f4714b;
                transformManager.m1899b(transformManager.m1898a(filamentAsset.m1916d()), choreographerFrameCallbackC0539oi.f25432t);
                return dc9Var;
            case 11:
                View view = (View) obj;
                int i = Build.VERSION.SDK_INT;
                if (i >= 30) {
                    AbstractC0783v2.m10934h(view);
                }
                if (i < 29 || (contentCaptureSessionM2133a = AbstractC0109cu.m2133a(view)) == null) {
                    return null;
                }
                return new dz3(contentCaptureSessionM2133a, view);
            case 12:
                ((zy8) obj).getClass();
                return new yy8(vb5.m10982b());
            case 13:
                ((zy8) obj).getClass();
                return new yy8(vb5.m10982b());
            case 14:
                ((y60) obj).m12448t();
                return dc9Var;
            case 15:
                x10 x10Var = ((y60) obj).f41399g;
                o20 o20Var2 = (o20) x10Var.f39542f.f32186i.getValue();
                String str7 = o20Var2.f24707a;
                if (str7 != null && (w00Var = o20Var2.f24711e) != null && x10Var.m11762d() && !o20Var2.f24718l && !o20Var2.f24719m) {
                    long j3 = x10Var.f39543g;
                    x10Var.m11761c();
                    mg8 mg8Var4 = x10Var.f39541e;
                    do {
                        value3 = mg8Var4.getValue();
                    } while (!mg8Var4.m7179k(value3, o20.m7795a((o20) value3, false, null, null, null, false, false, null, false, null, false, true, null, null, null, 28605)));
                    x10Var.f39549m = e65.m2776G(x10Var.f39537a, null, null, new C0572pe(x10Var, str7, j3, w00Var, (nn1) null, (byte) 1), 3);
                }
                return dc9Var;
            case 16:
                ((y60) obj).f41399g.m11765g();
                return dc9Var;
            case 17:
                x10 x10Var2 = ((y60) obj).f41399g;
                Integer num = x10Var2.f39551o;
                x10Var2.m11764f(num != null ? num.intValue() : 1);
                return dc9Var;
            case 18:
                x10 x10Var3 = ((y60) obj).f41399g;
                o20 o20Var3 = (o20) x10Var3.f39542f.f32186i.getValue();
                if (o20Var3.f24714h) {
                    Integer num2 = o20Var3.f24715i;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                        x10Var3.m11764f(iIntValue);
                    }
                } else {
                    x10Var3.m11764f(iIntValue);
                }
                return dc9Var;
            case 19:
                x10 x10Var4 = ((y60) obj).f41399g;
                o20 o20Var4 = (o20) x10Var4.f39542f.f32186i.getValue();
                if (x10Var4.m11762d() && o20Var4.f24709c && !o20Var4.f24718l && !o20Var4.f24719m) {
                    mg8 mg8Var5 = x10Var4.f39541e;
                    do {
                        value4 = mg8Var5.getValue();
                        o20Var = (o20) value4;
                        w00 w00Var2 = o20Var.f24711e;
                        str = w00Var2 != null ? w00Var2.f37887b : null;
                        if (str == null) {
                            str = "";
                        }
                    } while (!mg8Var5.m7179k(value4, o20.m7795a(o20Var, false, null, null, null, false, false, null, true, str, false, false, null, null, null, 31231)));
                }
                return dc9Var;
            case 20:
                x10 x10Var5 = ((y60) obj).f41399g;
                mg8 mg8Var6 = x10Var5.f39541e;
                o20 o20Var5 = (o20) x10Var5.f39542f.f32186i.getValue();
                String str8 = o20Var5.f24707a;
                String str9 = o20Var5.f24717k;
                if (str8 != null && x10Var5.m11762d() && o20Var5.f24709c && o20Var5.f24716j && !o20Var5.f24718l && !o20Var5.f24719m) {
                    if (str9.length() > 200) {
                        do {
                            value6 = mg8Var6.getValue();
                        } while (!mg8Var6.m7179k(value6, o20.m7795a((o20) value6, false, null, null, null, false, false, null, false, null, false, false, null, null, jd4.m5641b(mc4.f21931vd, new Object[0]), 32767)));
                    } else {
                        long j4 = x10Var5.f39543g;
                        String string = nl8.m7639L0(str9).toString();
                        x10Var5.m11761c();
                        do {
                            value5 = mg8Var6.getValue();
                        } while (!mg8Var6.m7179k(value5, o20.m7795a((o20) value5, false, null, null, null, false, false, null, false, null, true, false, null, null, null, 30653)));
                        x10Var5.f39549m = e65.m2776G(x10Var5.f39537a, null, null, new C0572pe(x10Var5, str8, string, j4, (nn1) null, (byte) 2), 3);
                    }
                }
                return dc9Var;
            case 21:
                ((y60) obj).m12454z(false);
                return dc9Var;
            case 22:
                ((y60) obj).m12454z(true);
                return dc9Var;
            case 23:
                ((y60) obj).f41397e.m303g(tg7.f33930a);
                return dc9Var;
            case 24:
                ah7 ah7Var = ((y60) obj).f41397e;
                if (((lh7) ah7Var.f802i.getValue()).f19772d != null && (vg7Var = ah7Var.f808o) != null) {
                    ah7Var.m303g(vg7Var);
                }
                return dc9Var;
            case 25:
                ((y60) obj).f41397e.m298b();
                return dc9Var;
            case 26:
                y60 y60Var = (y60) obj;
                mg8 mg8Var7 = y60Var.f41396d;
                fb4 fb4Var = ((n60) mg8Var7.getValue()).f23308a;
                if (fb4Var != null && !((n60) mg8Var7.getValue()).f23315h) {
                    y60Var.f41408p++;
                    e65.m2776G(r00.m9066R(y60Var), null, null, new w60(y60Var, fb4Var, !z14.m12812k(((n60) mg8Var7.getValue()).f23314g, Boolean.TRUE), (nn1) null, (byte) 0), 3);
                }
                return dc9Var;
            case 27:
                y60 y60Var2 = (y60) obj;
                mg8 mg8Var8 = y60Var2.f41396d;
                n60 n60Var2 = (n60) mg8Var8.getValue();
                fb4 fb4Var2 = n60Var2.f23308a;
                if (fb4Var2 != null && (str2 = fb4Var2.f9151b) != null) {
                    String str10 = !nl8.m7654p0(str2) ? str2 : null;
                    if (str10 != null && (str3 = y60Var2.f41403k) != null && !n60Var2.f23318k && !n60Var2.f23317j) {
                        Boolean bool = n60Var2.f23316i;
                        if (bool != null) {
                            boolean zBooleanValue = bool.booleanValue();
                            long j5 = y60Var2.f41410r + 1;
                            y60Var2.f41410r = j5;
                            long j6 = y60Var2.f41405m;
                            do {
                                value7 = mg8Var8.getValue();
                            } while (!mg8Var8.m7179k(value7, n60.m7419a((n60) value7, null, null, null, false, null, null, false, null, false, true, null, 0L, false, 13311)));
                            e65.m2776G(r00.m9066R(y60Var2), null, null, new x60(zBooleanValue, y60Var2, str10, str3, j5, j6, null), 3);
                        } else {
                            y60Var2.m12449u();
                        }
                    }
                }
                return dc9Var;
            case 28:
                ((y60) obj).m12449u();
                return dc9Var;
            default:
                mg8 mg8Var9 = ((y60) obj).f41396d;
                do {
                    value8 = mg8Var9.getValue();
                    n60Var = (n60) value8;
                    str4 = n60Var.f23313f;
                } while (!mg8Var9.m7179k(value8, n60.m7419a(n60Var, null, null, null, false, !jd4.m5643d(mc4.f21779m4, str4) ? str4 : null, null, false, null, false, false, null, 0L, false, 14303)));
                return dc9Var;
        }
    }
}
