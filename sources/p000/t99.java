package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t99 {

    /* JADX INFO: renamed from: a */
    public static final ka5 f33588a;

    /* JADX INFO: renamed from: b */
    public static final fv4 f33589b;

    /* JADX INFO: renamed from: c */
    public static Paint f33590c;

    static {
        f95.m3337e("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            f33588a = new x99();
        } else if (i >= 29) {
            f33588a = new w99();
        } else if (i >= 28) {
            f33588a = new v99();
        } else {
            f33588a = new u99();
        }
        f33589b = new fv4(16);
        f33590c = null;
        Trace.endSection();
    }

    /* JADX INFO: renamed from: a */
    public static Typeface m10126a(Context context, c13 c13Var, Resources resources, int i, String str, int i2, int i3, C0888xx c0888xx, boolean z) {
        Typeface typefaceMo6153i;
        Typeface typefaceBuild;
        FontFamily fontFamilyBuild;
        if (c13Var instanceof f13) {
            f13 f13Var = (f13) c13Var;
            String str2 = f13Var.f8700d;
            typefaceMo6153i = null;
            if (TextUtils.isEmpty(str2) || (typefaceBuild = m10128c(str2)) == null) {
                ArrayList arrayList = f13Var.f8697a;
                if (arrayList.size() != 1) {
                    if (Build.VERSION.SDK_INT < 31) {
                        typefaceBuild = null;
                        break;
                    }
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList.size()) {
                            Typeface.CustomFallbackBuilder customFallbackBuilder = null;
                            int i5 = 0;
                            while (true) {
                                if (i5 < arrayList.size()) {
                                    u03 u03Var = (u03) arrayList.get(i5);
                                    if (i5 == arrayList.size() - 1 && TextUtils.isEmpty(u03Var.f34936f)) {
                                        customFallbackBuilder.setSystemFallback(u03Var.f34935e);
                                    } else {
                                        String str3 = u03Var.f34935e;
                                        String str4 = u03Var.f34936f;
                                        Font fontM10129d = m10129d(m10128c(str3));
                                        if (fontM10129d == null) {
                                            Log.w("TypefaceCompat", "Unable identify the primary font for " + u03Var.f34935e + ". Falling back to provider font.");
                                        } else {
                                            if (TextUtils.isEmpty(str4)) {
                                                fontFamilyBuild = new FontFamily.Builder(fontM10129d).build();
                                            } else {
                                                try {
                                                    fontFamilyBuild = new FontFamily.Builder(oy8.m8238c(fontM10129d).setFontVariationSettings(str4).build()).build();
                                                } catch (IOException unused) {
                                                    Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                                }
                                            }
                                            if (customFallbackBuilder == null) {
                                                customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyBuild);
                                            } else {
                                                customFallbackBuilder.addCustomFallback(fontFamilyBuild);
                                            }
                                            i5++;
                                        }
                                    }
                                }
                                typefaceBuild = customFallbackBuilder.build();
                                break;
                            }
                        }
                        if (m10128c(((u03) arrayList.get(i4)).f34935e) != null) {
                            i4++;
                        }
                        typefaceBuild = null;
                        break;
                    }
                }
                typefaceBuild = m10128c(((u03) arrayList.get(0)).f34935e);
            }
            if (typefaceBuild != null) {
                if (c0888xx != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0172ek(c0888xx, typefaceBuild, (byte) 28));
                }
                f33589b.m3682d(m10127b(resources, i, str, i2, i3), typefaceBuild);
                return typefaceBuild;
            }
            boolean z2 = !z ? c0888xx != null : f13Var.f8699c != 0;
            int i6 = z ? f13Var.f8698b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            ct7 ct7Var = new ct7((byte) 23, false);
            ct7Var.f5083j = c0888xx;
            ArrayList arrayList2 = f13Var.f8697a;
            wr2 wr2Var = new wr2(handler, (byte) 1);
            d65 d65Var = new d65(ct7Var, wr2Var, (byte) 5);
            if (!z2) {
                String strM32a = a13.m32a(i3, arrayList2);
                Typeface typeface = (Typeface) a13.f34a.m3681c(strM32a);
                if (typeface != null) {
                    wr2Var.execute(new a93(ct7Var, typeface, (byte) 2));
                    typefaceMo6153i = typeface;
                } else {
                    y03 y03Var = new y03(d65Var, (byte) 0);
                    synchronized (a13.f36c) {
                        fa8 fa8Var = a13.f37d;
                        ArrayList arrayList3 = (ArrayList) fa8Var.get(strM32a);
                        if (arrayList3 != null) {
                            arrayList3.add(y03Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(y03Var);
                            fa8Var.put(strM32a, arrayList4);
                            x03 x03Var = new x03(strM32a, context, arrayList2, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = a13.f35b;
                            y03 y03Var2 = new y03(strM32a, (byte) 1);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            RunnableC0579pl runnableC0579pl = new RunnableC0579pl();
                            runnableC0579pl.f27418j = x03Var;
                            runnableC0579pl.f27419k = y03Var2;
                            runnableC0579pl.f27420l = handler2;
                            threadPoolExecutor.execute(runnableC0579pl);
                        }
                    }
                }
            } else {
                if (arrayList2.size() > 1) {
                    fr2.m3618q("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                u03 u03Var2 = (u03) arrayList2.get(0);
                fv4 fv4Var = a13.f34a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj = new Object[]{u03Var2}[0];
                Objects.requireNonNull(obj);
                arrayList5.add(obj);
                String strM32a2 = a13.m32a(i3, Collections.unmodifiableList(arrayList5));
                Typeface typeface2 = (Typeface) a13.f34a.m3681c(strM32a2);
                if (typeface2 != null) {
                    wr2Var.execute(new a93(ct7Var, typeface2, (byte) 2));
                    typefaceMo6153i = typeface2;
                } else if (i6 == -1) {
                    Object[] objArr = {u03Var2};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2);
                    arrayList6.add(obj2);
                    z03 z03VarM33b = a13.m33b(strM32a2, context, Collections.unmodifiableList(arrayList6), i3);
                    d65Var.m2264t(z03VarM33b);
                    typefaceMo6153i = z03VarM33b.f42564a;
                } else {
                    try {
                        try {
                            z03 z03Var = (z03) a13.f35b.submit(new x03(strM32a2, context, u03Var2, i3, (byte) 0)).get(i6, TimeUnit.MILLISECONDS);
                            d65Var.m2264t(z03Var);
                            typefaceMo6153i = z03Var.f42564a;
                        } catch (InterruptedException e) {
                            throw e;
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        } catch (TimeoutException unused2) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused3) {
                        ((wr2) d65Var.f5581k).execute(new f61((ct7) d65Var.f5580j, -3));
                    }
                }
            }
        } else {
            typefaceMo6153i = f33588a.mo6153i(context, (d13) c13Var, resources, i3);
            if (c0888xx != null) {
                if (typefaceMo6153i != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0172ek(c0888xx, typefaceMo6153i, (byte) 28));
                } else {
                    c0888xx.m12327a(-3);
                }
            }
        }
        if (typefaceMo6153i != null) {
            f33589b.m3682d(m10127b(resources, i, str, i2, i3), typefaceMo6153i);
        }
        return typefaceMo6153i;
    }

    /* JADX INFO: renamed from: b */
    public static String m10127b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m10128c(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static Font m10129d(Typeface typeface) {
        Paint paint = f33590c;
        if (paint == null) {
            paint = new Paint();
            f33590c = paint;
        }
        paint.setTextSize(10.0f);
        f33590c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, f33590c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
