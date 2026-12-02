package p000;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Movie;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xh2 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40295i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f40296j;

    public /* synthetic */ xh2(Object obj, byte b) {
        this.f40295i = b;
        this.f40296j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01dd  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        ai2 ai2Var;
        int largeMemoryClass;
        hj1 hj1Var;
        byte b = this.f40295i;
        boolean z = true;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f40296j;
        switch (b) {
            case 0:
                bi2 bi2Var = (bi2) obj;
                int i = bi2Var.f2686k - 1;
                bi2Var.f2686k = i;
                if (i == 0 && (ai2Var = bi2Var.f2685j) != null) {
                    ai2Var.m312d();
                }
                return dc9Var;
            case 1:
                ((ai2) obj).m310b(false);
                return dc9Var;
            case 2:
                Object value = ((c82) obj).f3858n.getValue();
                if (!((h62) value).m4387a()) {
                    value = null;
                }
                h62 h62Var = (h62) value;
                if (h62Var != null) {
                    return h62Var.f12235a;
                }
                return null;
            case 3:
                ((zz2) obj).m13181p1();
                return dc9Var;
            case 4:
                r33 r33Var = (r33) obj;
                Context context = r33Var.f29878i;
                String str = r33Var.f29879j;
                jl9 jl9Var = new jl9((byte) 11, false);
                jl9Var.f16407j = null;
                q33 q33Var = new q33(context, str, jl9Var, r33Var.f29880k);
                q33Var.setWriteAheadLoggingEnabled(r33Var.f29882m);
                return q33Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((x53) obj).m11876a();
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return (ch6) ((eh6) obj).f7698c.getValue();
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                j39 j39VarM9709c = ((sa6) ((u73) obj).f35230b.f19399y.f32186i.getValue()).m9709c();
                if (j39VarM9709c != null) {
                    return new kh7(EnumC0527o6.f24866j, j39VarM9709c.f15651a, j39VarM9709c.f15652b, j39VarM9709c.f15653c);
                }
                return null;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                pa3 pa3Var = (pa3) obj;
                jr3 jr3Var = pa3Var.f26996a;
                yu5 yu5Var = pa3Var.f26997b;
                jr3 jr3VarM13009I = zl5.m13009I(jr3Var, true);
                try {
                    Movie movieDecodeStream = Movie.decodeStream(jr3VarM13009I.mo2382T().mo5428X());
                    kf2.m6232l(jr3VarM13009I, null);
                    if (movieDecodeStream == null || movieDecodeStream.width() <= 0 || movieDecodeStream.height() <= 0) {
                        fr2.m3619r("Failed to decode GIF.");
                        return null;
                    }
                    bd5 bd5Var = new bd5(movieDecodeStream, (movieDecodeStream.isOpaque() && ((Boolean) C0863x8.m11933H(yu5Var, er3.f8264g)).booleanValue()) ? Bitmap.Config.RGB_565 : C0823w5.m11387z(er3.m3150b(yu5Var)) ? Bitmap.Config.ARGB_8888 : (Bitmap.Config) C0863x8.m11933H(yu5Var, er3.f8259b), yu5Var.f42369c);
                    C0826w8 c0826w8 = vv6.f37675w;
                    if (((Number) C0863x8.m11933H(yu5Var, c0826w8)).intValue() != -2) {
                        int iIntValue = ((Number) C0863x8.m11933H(yu5Var, c0826w8)).intValue();
                        if (iIntValue < -1) {
                            fr2.m3611j(ov6.m8185m(iIntValue, "Invalid repeatCount: "));
                            return null;
                        }
                        bd5Var.f2524y = iIntValue;
                    }
                    w73 w73Var = (w73) C0863x8.m11933H(yu5Var, vv6.f37677y);
                    w73 w73Var2 = (w73) C0863x8.m11933H(yu5Var, vv6.f37678z);
                    if (w73Var != null || w73Var2 != null) {
                        bd5Var.f2512m.add(new jh9(w73Var, w73Var2));
                    }
                    if (C0863x8.m11933H(yu5Var, vv6.f37676x) != null) {
                        px7.m8567c();
                        return null;
                    }
                    bd5Var.f2525z = null;
                    bd5Var.f2506A = g36.f10447i;
                    bd5Var.f2507B = false;
                    bd5Var.invalidateSelf();
                    return new mz1(ld0.m6759l(bd5Var), false);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        kf2.m6232l(jr3VarM13009I, th);
                        throw th2;
                    }
                }
            case 9:
                pl3 pl3Var = (pl3) obj;
                pl3Var.getClass();
                try {
                    pl3Var.f27430E.m12229p(2, 0, false);
                    break;
                } catch (IOException e) {
                    zq2 zq2Var = zq2.f43747l;
                    pl3Var.m8442f(zq2Var, zq2Var, e);
                }
                return dc9Var;
            case 10:
                Context context2 = (Context) ((dc1) obj).f5823i;
                double d = 0.2d;
                try {
                    Object systemService = context2.getSystemService((Class<Object>) ActivityManager.class);
                    systemService.getClass();
                    if (((ActivityManager) systemService).isLowRamDevice()) {
                        d = 0.15d;
                    }
                } catch (Exception unused) {
                }
                if (0.0d > d || d > 1.0d) {
                    fr2.m3618q("percent must be in the range [0.0, 1.0].");
                    return null;
                }
                tf1 tf1Var = new tf1();
                try {
                    Object systemService2 = context2.getSystemService((Class<Object>) ActivityManager.class);
                    systemService2.getClass();
                    ActivityManager activityManager = (ActivityManager) systemService2;
                    largeMemoryClass = (context2.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                    break;
                } catch (Exception unused2) {
                    largeMemoryClass = 256;
                }
                return new jf7(new hv4((long) (d * (((long) largeMemoryClass) << 20)), tf1Var), tf1Var);
            case 11:
                C0086c9 c0086c9 = ((a05) obj).f15p.f41496a;
                if (c0086c9 != null) {
                    c0086c9.m1628Q("image/*");
                } else {
                    fr2.m3619r("Launcher has not been initialized");
                }
                return dc9Var;
            case 12:
                return Float.valueOf(cp4.m1995B(((zo1) obj).mo672f()));
            case 13:
                Object systemService3 = ((View) ((oa1) obj).f25076j).getContext().getSystemService("input_method");
                systemService3.getClass();
                return (InputMethodManager) systemService3;
            case 14:
                Object systemService4 = ((View) ((dz3) obj).f6937j).getContext().getSystemService("input_method");
                systemService4.getClass();
                return (InputMethodManager) systemService4;
            case 15:
                cs7 cs7Var = ((p24) obj).f26678a;
                if (cs7Var.m2104g() && !cs7Var.m2107j()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 16:
                return ((p99) obj).f26974i.mo8336a();
            case 17:
                ad7 ad7Var = (ad7) obj;
                j05 j05Var = ad7Var.f581d;
                i = !ad7Var.f590m ? 1 : 0;
                ad7Var.f590m = true;
                if (i != 0) {
                    j05Var.m5414t();
                }
                long j = ad7Var.f597t;
                ad7Var.m255g();
                ad7Var.m252d();
                if (i != 0 && ad7Var.f593p && ad7Var.f597t == j) {
                    ad7Var.m256h();
                }
                return dc9Var;
            case 18:
                return Boolean.valueOf(e72.m2825s(((jj2) obj).f16294c));
            case 19:
                xe4 xe4Var = ((te4) obj).f33829O;
                xe4Var.f40198p.f29738I = true;
                ev4 ev4Var = xe4Var.f40199q;
                if (ev4Var != null) {
                    ev4Var.f8446C = true;
                }
                return dc9Var;
            case 20:
                ze4 ze4Var = (ze4) obj;
                if (!((Boolean) ze4Var.f43231g.getValue()).booleanValue() && (hj1Var = ze4Var.f43227c) != null) {
                    hj1Var.m4552l();
                }
                return dc9Var;
            case 21:
                u92 u92Var = ((gh4) obj).f11114j;
                if (u92Var != null) {
                    x11.m11768C(u92Var);
                }
                return dc9Var;
            case 22:
                return new BaseInputConnection(((tj4) obj).f34049a, false);
            case 23:
                b05 b05Var = (b05) ((un4) obj).f35917a.f5083j;
                if (!b05Var.f1930j) {
                    if (b05Var.f1931k) {
                        zu6.m13146a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    b05Var.m789a();
                    b05Var.f1931k = true;
                }
                return dc9Var;
            case 24:
                if (((qn4) obj).f29073h != en4.f8027m) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 25:
                x05 x05Var = (x05) obj;
                hy5 hy5Var = x05Var.f39502A;
                if (hy5Var.m4727h() <= x05Var.f39503B.m4727h()) {
                    return null;
                }
                ((t05) x05Var.f39508G.getValue()).getClass();
                return Float.valueOf(x05Var.m11751n1() + hy5Var.m4727h());
            case 26:
                pb5 pb5Var = (pb5) obj;
                pb5Var.f27081f = false;
                HashSet hashSet = new HashSet();
                pe5 pe5Var = pb5Var.f27079d;
                if (pe5Var != null) {
                    Object[] objArr = pe5Var.f27193a;
                    int i2 = pe5Var.f27194b;
                    for (int i3 = 0; i3 < i2; i3++) {
                        te4 te4Var = (te4) objArr[i3];
                        pe5 pe5Var2 = pb5Var.f27080e;
                        if (pe5Var2 == null) {
                            pe5Var2 = new pe5();
                            pb5Var.f27080e = pe5Var2;
                        }
                        db7 db7Var = (db7) pe5Var2.m8399g(i3);
                        nb5 nb5Var = (nb5) te4Var.f33828N.f13144g;
                        if (nb5Var.f23514v) {
                            pb5.m8377b(nb5Var, db7Var);
                        }
                    }
                    pe5Var.m8396d();
                    pe5 pe5Var3 = pb5Var.f27080e;
                    if (pe5Var3 != null) {
                        pe5Var3.m8396d();
                    }
                }
                pe5 pe5Var4 = pb5Var.f27077b;
                if (pe5Var4 != null) {
                    Object[] objArr2 = pe5Var4.f27193a;
                    int i4 = pe5Var4.f27194b;
                    for (int i5 = 0; i5 < i4; i5++) {
                        qi0 qi0Var = (qi0) objArr2[i5];
                        pe5 pe5Var5 = pb5Var.f27078c;
                        if (pe5Var5 == null) {
                            pe5Var5 = new pe5();
                            pb5Var.f27078c = pe5Var5;
                        }
                        db7 db7Var2 = (db7) pe5Var5.m8399g(i5);
                        if (qi0Var.f23514v) {
                            pb5.m8377b(qi0Var, db7Var2);
                        }
                    }
                    pe5Var4.m8396d();
                    pe5 pe5Var6 = pb5Var.f27078c;
                    if (pe5Var6 != null) {
                        pe5Var6.m8396d();
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((qi0) it.next()).m8722p1();
                }
                return dc9Var;
            case 27:
                byte[] bArr = (byte[]) obj;
                t01 t01Var = new t01();
                t01Var.m9983y(bArr.length, bArr);
                return t01Var;
            case 28:
                ei5 ei5Var = ((bi5) obj).f2697p;
                if (!ei5Var.f7761i) {
                    fr2.m3619r("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
                    return null;
                }
                if (ei5Var.f7762j.f29073h == en4.f8023i) {
                    fr2.m3619r("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
                    return null;
                }
                bi5 bi5Var = ei5Var.f7753a;
                kk9 kk9Var = (kk9) ei5Var.f7764l.getValue();
                yd5 yd5VarMo1182c = bi5Var.mo1182c();
                kk9Var.getClass();
                s58 s58Var = new s58(bi5Var.mo1183e(), kk9Var, yd5VarMo1182c);
                p91 p91VarM3566a = fk7.m3566a(di5.class);
                String strM8337c = p91VarM3566a.m8337c();
                if (strM8337c != null) {
                    return ((di5) s58Var.m9604M(p91VarM3566a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strM8337c))).f6211b;
                }
                fr2.m3618q("Local and anonymous classes can not be ViewModels");
                return null;
            default:
                return new oi5((String) obj);
        }
    }
}
