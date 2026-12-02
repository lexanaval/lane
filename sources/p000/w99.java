package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class w99 extends ka5 {
    /* JADX INFO: renamed from: T */
    public static Font m11428T(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iM11429W = m11429W(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int iM11429W2 = m11429W(fontStyle, font2.getStyle());
            if (iM11429W2 < iM11429W) {
                font = font2;
                iM11429W = iM11429W2;
            }
        }
        return font;
    }

    /* JADX INFO: renamed from: W */
    public static int m11429W(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    /* JADX INFO: renamed from: U */
    public final FontFamily m11430U(r13[] r13VarArr, ContentResolver contentResolver) {
        Font fontBuild;
        FontFamily.Builder builder = null;
        for (r13 r13Var : r13VarArr) {
            if (Objects.equals(r13Var.f29723a.getScheme(), "systemfont")) {
                fontBuild = mo11431V(r13Var);
            } else {
                try {
                    Uri uri = r13Var.f29723a;
                    String str = r13Var.f29727e;
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        }
                        fontBuild = null;
                    } else {
                        try {
                            Font.Builder ttcIndex = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(r13Var.f29725c).setSlant(r13Var.f29726d ? 1 : 0).setTtcIndex(r13Var.f29724b);
                            if (!TextUtils.isEmpty(str)) {
                                ttcIndex.setFontVariationSettings(str);
                            }
                            fontBuild = ttcIndex.build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                } catch (IOException e) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
                    fontBuild = null;
                }
            }
            if (fontBuild != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(fontBuild);
                } else {
                    builder.addFont(fontBuild);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: V */
    public Font mo11431V(r13 r13Var) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }

    @Override // p000.ka5
    /* JADX INFO: renamed from: i */
    public final Typeface mo6153i(Context context, d13 d13Var, Resources resources, int i) {
        try {
            FontFamily.Builder builder = null;
            for (e13 e13Var : d13Var.f5342a) {
                try {
                    Font fontBuild = new Font.Builder(resources, e13Var.f7014f).setWeight(e13Var.f7010b).setSlant(e13Var.f7011c ? 1 : 0).setTtcIndex(e13Var.f7013e).setFontVariationSettings(e13Var.f7012d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m11428T(fontFamilyBuild, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // p000.ka5
    /* JADX INFO: renamed from: j */
    public final Typeface mo6154j(Context context, r13[] r13VarArr, int i) {
        try {
            FontFamily fontFamilyM11430U = m11430U(r13VarArr, context.getContentResolver());
            if (fontFamilyM11430U == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(fontFamilyM11430U).setStyle(m11428T(fontFamilyM11430U, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // p000.ka5
    /* JADX INFO: renamed from: k */
    public final Typeface mo6155k(Context context, List list, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyM11430U = m11430U((r13[]) list.get(0), contentResolver);
            if (fontFamilyM11430U == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyM11430U);
            for (int i2 = 1; i2 < list.size(); i2++) {
                FontFamily fontFamilyM11430U2 = m11430U((r13[]) list.get(i2), contentResolver);
                if (fontFamilyM11430U2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyM11430U2);
                }
            }
            return customFallbackBuilder.setStyle(m11428T(fontFamilyM11430U, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // p000.ka5
    /* JADX INFO: renamed from: l */
    public final Typeface mo6156l(Context context, Resources resources, int i, String str) {
        try {
            Font fontBuild = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }
}
