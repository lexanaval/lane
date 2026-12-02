package p000;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.View;
import com.skiy.lane.activity.ActivityDatabase_Impl;
import com.skiy.lane.internal.C0103N;
import java.util.ArrayList;

/* JADX INFO: renamed from: c6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0083c6 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3745i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f3746j;

    public /* synthetic */ C0083c6(Object obj, byte b) {
        this.f3745i = b;
        this.f3746j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        zr2 zr2Var;
        boolean z;
        nx0 nx0Var;
        ue7 ue7Var;
        Bitmap bitmapCreateBitmap;
        int i;
        int iMin;
        double dMax;
        int iM2095e;
        int i2;
        wn9 wn9Var;
        byte b = this.f3745i;
        dc9 dc9Var = dc9.f5870a;
        Context context = null;
        Object obj = this.f3746j;
        switch (b) {
            case 0:
                return new C0047b6((ActivityDatabase_Impl) obj);
            case 1:
                ((m83) obj).mo5o(0, Boolean.TRUE);
                return dc9Var;
            case 2:
                return Float.valueOf(((e42) obj).mo859r0(125.0f));
            case 3:
                C0798vh c0798vh = (C0798vh) obj;
                c0798vh.f37074e--;
                c0798vh.m11030f();
                return dc9Var;
            case 4:
                C0103N.f4874a.b13(((C0432lm) obj).f20036k.get());
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                iz1.m5366m(((C0322in) obj).f14875k, null);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                md7 md7Var = (md7) obj;
                j05 j05Var = uc7.f35428b;
                j05Var.getClass();
                String str = md7Var.f22091c.f28624a;
                t07 t07Var = md7Var.f22090b;
                jc7 jc7Var = (jc7) ((se7) j05Var.f15463k).f32186i.getValue();
                return Boolean.valueOf(md7Var.f22089a == j05Var && jc7Var.f16021h && z14.m12812k(jc7Var.f16022i, t07Var) && z14.m12812k(jc7Var.f16023j, str) && jc7Var.f16029p == md7Var.f22092d && ((Boolean) ((m83) j05Var.f15464l).mo5o(t07Var, str)).booleanValue());
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                x11.m11768C((C0361jp) obj);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((vr8) obj).mo6989c0();
            case 9:
                return dc9Var;
            case 10:
                return new C0002a1((Object[]) obj, (byte) 1);
            case 11:
                return Long.valueOf(((v85) obj).f36749a.m5328h() / 5000);
            case 12:
                ((qi0) obj).f28843w.getClass();
                throw new ClassCastException();
            case 13:
                return new by5(2, new ArrayList(new d00(new Object[]{((rr0) obj).f31045a}, false)));
            case 14:
                return (C0699st) obj;
            case 15:
                qx0 qx0Var = (qx0) obj;
                BitmapFactory.Options options = new BitmapFactory.Options();
                yu5 yu5Var = qx0Var.f29499b;
                nx0 nx0Var2 = new nx0(qx0Var.f29498a.mo2382T(), (byte) 0);
                ue7 ue7Var2 = new ue7(nx0Var2);
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(new fy0(new ue7(new h06(ue7Var2)), (byte) 3), null, options);
                Exception exc = (Exception) nx0Var2.f24509k;
                if (exc != null) {
                    throw exc;
                }
                options.inJustDecodeBounds = false;
                Paint paint = js2.f16732a;
                String str2 = options.outMimeType;
                qx0Var.f29501d.getClass();
                if (str2 != null && (str2.equals("image/jpeg") || str2.equals("image/webp") || str2.equals("image/heic") || str2.equals("image/heif"))) {
                    gs2 gs2Var = new gs2(new hs2(new fy0(new ue7(new h06(ue7Var2)), (byte) 3)));
                    cs2 cs2VarM4269c = gs2Var.m4269c("Orientation");
                    if (cs2VarM4269c != null) {
                        try {
                            iM2095e = cs2VarM4269c.m2095e(gs2Var.f11742g);
                        } catch (NumberFormatException unused) {
                            iM2095e = 1;
                        }
                    } else {
                        iM2095e = 1;
                    }
                    zr2Var = new zr2(gs2Var.m4277k(), iM2095e == 2 || iM2095e == 7 || iM2095e == 4 || iM2095e == 5);
                } else {
                    zr2Var = zr2.f43802c;
                }
                int i3 = zr2Var.f43804b;
                boolean z2 = zr2Var.f43803a;
                Exception exc2 = (Exception) nx0Var2.f24509k;
                if (exc2 != null) {
                    throw exc2;
                }
                options.inMutable = false;
                ColorSpace colorSpaceM3151c = er3.m3151c(yu5Var);
                Context context2 = yu5Var.f42367a;
                if (colorSpaceM3151c != null) {
                    options.inPreferredColorSpace = (ColorSpace) C0863x8.m11933H(yu5Var, er3.f8260c);
                }
                options.inPremultiplied = ((Boolean) C0863x8.m11933H(yu5Var, er3.f8261d)).booleanValue();
                Bitmap.Config config = (Bitmap.Config) C0863x8.m11933H(yu5Var, er3.f8259b);
                if ((z2 || i3 > 0) && (config == null || C0823w5.m11387z(config))) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (((Boolean) C0863x8.m11933H(yu5Var, er3.f8264g)).booleanValue() && config == Bitmap.Config.ARGB_8888 && z14.m12812k(options.outMimeType, "image/jpeg")) {
                    config = Bitmap.Config.RGB_565;
                }
                Bitmap.Config config2 = options.outConfig;
                Bitmap.Config config3 = Bitmap.Config.RGBA_F16;
                if (config2 == config3 && config != Bitmap.Config.HARDWARE) {
                    config = config3;
                }
                options.inPreferredConfig = config;
                int i4 = options.outWidth;
                try {
                    if (i4 <= 0 || (i = options.outHeight) <= 0) {
                        z = z2;
                        nx0Var = nx0Var2;
                        ue7Var = ue7Var2;
                        options.inSampleSize = 1;
                        options.inScaled = false;
                    } else {
                        int i5 = (i3 == 90 || i3 == 270) ? i : i4;
                        if (i3 != 90 && i3 != 270) {
                            i4 = i;
                        }
                        hb8 hb8Var = yu5Var.f42368b;
                        dx7 dx7Var = yu5Var.f42369c;
                        C0826w8 c0826w8 = dr3.f6559b;
                        long jM4775g0 = hz0.m4775g0(i5, i4, hb8Var, dx7Var, (hb8) C0863x8.m11933H(yu5Var, c0826w8));
                        int i6 = (int) (jM4775g0 >> 32);
                        nx0Var = nx0Var2;
                        int i7 = (int) (jM4775g0 & 4294967295L);
                        int iHighestOneBit = Integer.highestOneBit(i5 / i6);
                        int iHighestOneBit2 = Integer.highestOneBit(i4 / i7);
                        z = z2;
                        int iOrdinal = dx7Var.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                iMin = Math.max(iHighestOneBit, iHighestOneBit2);
                            } else {
                                fr2.m3615n();
                            }
                            return null;
                        }
                        iMin = Math.min(iHighestOneBit, iHighestOneBit2);
                        if (iMin < 1) {
                            iMin = 1;
                        }
                        options.inSampleSize = iMin;
                        double d = i5;
                        ue7Var = ue7Var2;
                        double d2 = iMin;
                        double d3 = d / d2;
                        double d4 = ((double) i4) / d2;
                        hb8 hb8Var2 = (hb8) C0863x8.m11933H(yu5Var, c0826w8);
                        double d5 = ((double) i6) / d3;
                        double d6 = ((double) i7) / d4;
                        int iOrdinal2 = dx7Var.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 == 1) {
                                dMax = Math.min(d5, d6);
                            } else {
                                fr2.m3615n();
                            }
                            return null;
                        }
                        dMax = Math.max(d5, d6);
                        w82 w82Var = hb8Var2.f12502a;
                        if (w82Var instanceof u82) {
                            double d7 = ((double) ((u82) w82Var).f35270a) / d3;
                            if (dMax > d7) {
                                dMax = d7;
                            }
                        }
                        w82 w82Var2 = hb8Var2.f12503b;
                        if (w82Var2 instanceof u82) {
                            double d8 = ((double) ((u82) w82Var2).f35270a) / d4;
                            if (dMax > d8) {
                                dMax = d8;
                            }
                        }
                        if (yu5Var.f42370d == tu6.f34696j && dMax > 1.0d) {
                            dMax = 1.0d;
                        }
                        boolean z3 = dMax == 1.0d;
                        options.inScaled = !z3;
                        if (!z3) {
                            if (dMax > 1.0d) {
                                options.inDensity = j15.m5434B(2.147483647E9d / dMax);
                                options.inTargetDensity = Integer.MAX_VALUE;
                            } else {
                                options.inDensity = Integer.MAX_VALUE;
                                options.inTargetDensity = j15.m5434B(2.147483647E9d * dMax);
                            }
                        }
                    }
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new fy0(ue7Var, (byte) 3), null, options);
                    ue7Var.close();
                    Exception exc3 = (Exception) nx0Var.f24509k;
                    if (exc3 != null) {
                        throw exc3;
                    }
                    if (bitmapDecodeStream == null) {
                        fr2.m3619r("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the image source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                        return null;
                    }
                    bitmapDecodeStream.setDensity(context2.getResources().getDisplayMetrics().densityDpi);
                    if (z || i3 > 0) {
                        Matrix matrix = new Matrix();
                        float width = bitmapDecodeStream.getWidth() / 2.0f;
                        float height = bitmapDecodeStream.getHeight() / 2.0f;
                        if (z) {
                            matrix.postScale(-1.0f, 1.0f, width, height);
                        }
                        if (i3 > 0) {
                            matrix.postRotate(i3, width, height);
                        }
                        RectF rectF = new RectF(0.0f, 0.0f, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                        matrix.mapRect(rectF);
                        float f = rectF.left;
                        if (f != 0.0f || rectF.top != 0.0f) {
                            matrix.postTranslate(-f, -rectF.top);
                        }
                        if (i3 == 90 || i3 == 270) {
                            int height2 = bitmapDecodeStream.getHeight();
                            int width2 = bitmapDecodeStream.getWidth();
                            Bitmap.Config config4 = bitmapDecodeStream.getConfig();
                            if (config4 == null) {
                                config4 = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(height2, width2, config4);
                        } else {
                            int width3 = bitmapDecodeStream.getWidth();
                            int height3 = bitmapDecodeStream.getHeight();
                            Bitmap.Config config5 = bitmapDecodeStream.getConfig();
                            if (config5 == null) {
                                config5 = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(width3, height3, config5);
                        }
                        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, js2.f16732a);
                        bitmapDecodeStream.recycle();
                        bitmapDecodeStream = bitmapCreateBitmap;
                    }
                    return new mz1(ld0.m6759l(new BitmapDrawable(context2.getResources(), bitmapDecodeStream)), options.inSampleSize > 1 || options.inScaled);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        b04.m775m(ue7Var, th);
                        throw th2;
                    }
                }
                break;
            case 16:
                return (uj7) obj;
            case 17:
                t41 t41Var = (t41) obj;
                sx7 sx7Var = t41Var.f33333y;
                if (sx7Var == null) {
                    sx7Var = new sx7();
                    t41Var.f33333y = sx7Var;
                }
                if (sx7Var.f33067b == null) {
                    ad3 ad3VarM11353P = C0823w5.m11353P(t41Var);
                    sx7Var.m9961d();
                    sx7Var.f33067b = ad3VarM11353P;
                }
                return sx7Var;
            case 18:
                return ((Iterable) obj).iterator();
            case 19:
                w73 w73Var = ((gd1) obj).f10892T;
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return Boolean.TRUE;
            case 20:
                return zl5.m13004D((ox5) obj);
            case 21:
                View view = ((ri1) obj).f30516a;
                if (!x04.m11749a(0L, 0L)) {
                    return new n42(0L, r00.m9075a(view.getContext()).mo861w(x11.m11778O(0L)));
                }
                Context context3 = view.getContext();
                Context baseContext = context3;
                while (baseContext instanceof ContextWrapper) {
                    if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService) || (baseContext instanceof Application)) {
                        context = baseContext;
                    } else {
                        ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                        if (contextWrapper.getBaseContext() != null) {
                            baseContext = contextWrapper.getBaseContext();
                        }
                    }
                    if (context != null) {
                        Configuration configuration = context3.getResources().getConfiguration();
                        j42 j42VarM9075a = r00.m9075a(context3);
                        long jM336e = AbstractC0021ak.m336e(configuration.screenWidthDp, configuration.screenHeightDp);
                        long jMo850P0 = j42VarM9075a.mo850P0(jM336e);
                        return new n42((((long) ((int) Float.intBitsToFloat((int) (jMo850P0 >> 32)))) << 32) | (((long) ((int) Float.intBitsToFloat((int) (jMo850P0 & 4294967295L)))) & 4294967295L), jM336e);
                    }
                    un9.f35934a.getClass();
                    tn9 tn9Var = tn9.f34433a;
                    vn9 vn9Var = tn9.f34434b;
                    vn9Var.getClass();
                    i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 34) {
                        wn9Var = g42.f10463j;
                    } else if (i2 >= 30) {
                        wn9Var = mz0.f23024j;
                    } else {
                        wn9Var = fv7.f10104i0;
                    }
                    sn9 sn9VarMo3691d = wn9Var.mo3691d(context, vn9Var.f37339b);
                    long jWidth = (((long) sn9VarMo3691d.m9907a().width()) << 32) | (((long) sn9VarMo3691d.m9907a().height()) & 4294967295L);
                    return new n42(jWidth, r00.m9075a(context).mo861w(x11.m11778O(jWidth)));
                }
                if (context != null) {
                    Configuration configuration2 = context3.getResources().getConfiguration();
                    j42 j42VarM9075a2 = r00.m9075a(context3);
                    long jM336e2 = AbstractC0021ak.m336e(configuration2.screenWidthDp, configuration2.screenHeightDp);
                    long jMo850P1 = j42VarM9075a2.mo850P0(jM336e2);
                    return new n42((((long) ((int) Float.intBitsToFloat((int) (jMo850P1 >> 32)))) << 32) | (((long) ((int) Float.intBitsToFloat((int) (jMo850P1 & 4294967295L)))) & 4294967295L), jM336e2);
                }
                un9.f35934a.getClass();
                tn9 tn9Var2 = tn9.f34433a;
                vn9 vn9Var2 = tn9.f34434b;
                vn9Var2.getClass();
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 34) {
                    wn9Var = g42.f10463j;
                } else if (i2 >= 30) {
                    wn9Var = mz0.f23024j;
                } else {
                    wn9Var = fv7.f10104i0;
                }
                sn9 sn9VarMo3691d2 = wn9Var.mo3691d(context, vn9Var2.f37339b);
                long jWidth2 = (((long) sn9VarMo3691d2.m9907a().width()) << 32) | (((long) sn9VarMo3691d2.m9907a().height()) & 4294967295L);
                return new n42(jWidth2, r00.m9075a(context).mo861w(x11.m11778O(jWidth2)));
            case 22:
                return ((sj4) obj).m9871d();
            case 23:
                return new ru8((bv5) obj, 0.0f);
            case 24:
                return ((fu1) obj).m3666a();
            case 25:
                ((is8) obj).close();
                return dc9Var;
            case 26:
                return Boolean.valueOf(!z14.m12812k(((C0702sw) ((C0133dh) obj).f6153c.f32186i.getValue()).f32949a, Boolean.FALSE));
            case 27:
                hz5 hz5Var = (hz5) obj;
                if (hz5Var != null) {
                    return new cf7(268435456L, ku2.f18597i, hz5Var);
                }
                return null;
            case 28:
                return new xd2((yd2) obj);
            default:
                return AbstractC0454m7.m7106a(((t07) ((xg1) obj).f40263j).f33184a);
        }
    }
}
