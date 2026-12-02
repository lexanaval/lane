package p000;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x99 extends w99 {
    @Override // p000.w99
    /* JADX INFO: renamed from: V */
    public final Font mo11431V(r13 r13Var) {
        Font fontM10129d;
        Uri uri = r13Var.f29723a;
        boolean zEquals = Objects.equals(uri.getScheme(), "systemfont");
        String str = r13Var.f29727e;
        String authority = zEquals ? uri.getAuthority() : null;
        if (authority != null) {
            Typeface typefaceCreate = Typeface.create(authority, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                typefaceCreate = null;
            }
            if (typefaceCreate != null && (fontM10129d = t99.m10129d(typefaceCreate)) != null) {
                if (TextUtils.isEmpty(str)) {
                    return fontM10129d;
                }
                try {
                    return new Font.Builder(fontM10129d).setFontVariationSettings(str).build();
                } catch (IOException unused) {
                    Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
                    return null;
                }
            }
        }
        return null;
    }
}
