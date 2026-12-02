package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t70 implements ot2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f33462a;

    /* JADX INFO: renamed from: b */
    public final rd9 f33463b;

    /* JADX INFO: renamed from: c */
    public final yu5 f33464c;

    public /* synthetic */ t70(rd9 rd9Var, yu5 yu5Var, byte b) {
        this.f33462a = b;
        this.f33463b = rd9Var;
        this.f33464c = yu5Var;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:22:0x0087  */
    @Override // p000.ot2
    /* JADX INFO: renamed from: a */
    public final Object mo367a(ro2 ro2Var) throws XmlPullParserException, IOException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        List listM2531B;
        int size;
        Bundle bundle;
        Integer numM10762Z;
        String mimeTypeFromExtension;
        Drawable drawable;
        byte b = this.f33462a;
        cv1 cv1Var = cv1.f5137k;
        rd9 rd9Var = this.f33463b;
        yu5 yu5Var = this.f33464c;
        String mimeTypeFromExtension2 = null;
        switch (b) {
            case 0:
                String strM12066q0 = xb1.m12066q0(xb1.m12053d0(du4.m2531B(rd9Var), 1), "/", null, null, null, 62);
                df8 df8Var = new df8(new ue7(m15.m7036A(yu5Var.f42367a.getAssets().open(strM12066q0))), yu5Var.f42372f, new r70(strM12066q0));
                if (!nl8.m7654p0(strM12066q0)) {
                    String strM7635H0 = nl8.m7635H0(nl8.m7635H0(strM12066q0, '#'), '?');
                    String strM7633F0 = nl8.m7633F0('.', nl8.m7633F0('/', strM7635H0, strM7635H0), "");
                    if (!nl8.m7654p0(strM7633F0)) {
                        String lowerCase = strM7633F0.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        mimeTypeFromExtension2 = (String) oa5.f25081a.get(lowerCase);
                        if (mimeTypeFromExtension2 == null) {
                            mimeTypeFromExtension2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
                        }
                    }
                }
                return new cf8(df8Var, mimeTypeFromExtension2, cv1Var);
            case 1:
                Uri uri = Uri.parse(rd9Var.f30336a);
                ContentResolver contentResolver = yu5Var.f42367a.getContentResolver();
                String str = rd9Var.f30339d;
                if (z14.m12812k(str, "com.android.contacts") && z14.m12812k(xb1.m12068s0(du4.m2531B(rd9Var)), "display_photo")) {
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                        fr2.m3612k(uri, "'.", "Unable to find a contact photo associated with '");
                        return null;
                    }
                } else if (Build.VERSION.SDK_INT >= 29 && z14.m12812k(str, "media") && (size = (listM2531B = du4.m2531B(rd9Var)).size()) >= 3 && z14.m12812k(listM2531B.get(size - 3), "audio") && z14.m12812k(listM2531B.get(size - 2), "albums")) {
                    hb8 hb8Var = yu5Var.f42368b;
                    w82 w82Var = hb8Var.f12502a;
                    u82 u82Var = w82Var instanceof u82 ? (u82) w82Var : null;
                    if (u82Var != null) {
                        int i = u82Var.f35270a;
                        w82 w82Var2 = hb8Var.f12503b;
                        u82 u82Var2 = w82Var2 instanceof u82 ? (u82) w82Var2 : null;
                        if (u82Var2 != null) {
                            int i2 = u82Var2.f35270a;
                            bundle = new Bundle(1);
                            bundle.putParcelable("android.content.extra.SIZE", new Point(i, i2));
                        } else {
                            bundle = null;
                        }
                    } else {
                        bundle = null;
                    }
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
                    if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                        fr2.m3612k(uri, "'.", "Unable to find a music thumbnail associated with '");
                        return null;
                    }
                } else {
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                        fr2.m3612k(uri, "'.", "Unable to open '");
                        return null;
                    }
                }
                return new cf8(new df8(new ue7(m15.m7036A(assetFileDescriptorOpenAssetFileDescriptor.createInputStream())), yu5Var.f42372f, new im1(assetFileDescriptorOpenAssetFileDescriptor)), contentResolver.getType(uri), cv1Var);
            case 2:
                String str2 = rd9Var.f30336a;
                int iM7652n0 = nl8.m7652n0(str2, ";base64,", 0, false, 6);
                if (iM7652n0 == -1) {
                    b85.m938g(rd9Var, "invalid data uri: ");
                    return null;
                }
                int iM7651m0 = nl8.m7651m0(str2, ':', 0, 6);
                if (iM7651m0 == -1) {
                    b85.m938g(rd9Var, "invalid data uri: ");
                    return null;
                }
                String strSubstring = str2.substring(iM7651m0 + 1, iM7652n0);
                byte[] bArrM2151a = cv0.m2151a(cv0.f5129e, str2, iM7652n0 + 8, 4);
                s01 s01Var = new s01();
                s01Var.write(bArrM2151a, 0, bArrM2151a.length);
                return new cf8(AbstractC0021ak.m338g(s01Var, yu5Var.f42372f), strSubstring, cv1.f5136j);
            case 3:
                String str3 = hz5.f13543j;
                String strM2564x = du4.m2564x(rd9Var);
                if (strM2564x == null) {
                    fr2.m3619r("filePath == null");
                    return null;
                }
                hz5 hz5VarM6871q = C0431ll.m6871q(strM2564x);
                zt2 zt2VarM337f = AbstractC0021ak.m337f(hz5VarM6871q, yu5Var.f42372f, null, null, 28);
                String strM7633F1 = nl8.m7633F0('.', hz5VarM6871q.m4801b(), "");
                if (!nl8.m7654p0(strM7633F1)) {
                    String lowerCase2 = strM7633F1.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    mimeTypeFromExtension2 = (String) oa5.f25081a.get(lowerCase2);
                    if (mimeTypeFromExtension2 == null) {
                        mimeTypeFromExtension2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase2);
                    }
                }
                return new cf8(zt2VarM337f, mimeTypeFromExtension2, cv1Var);
            case 4:
                String str4 = rd9Var.f30340e;
                if (str4 == null) {
                    str4 = "";
                }
                int iM7651m1 = nl8.m7651m0(str4, '!', 0, 6);
                if (iM7651m1 == -1) {
                    b85.m938g(rd9Var, "Invalid jar:file URI: ");
                    return null;
                }
                String str5 = hz5.f13543j;
                hz5 hz5VarM6871q2 = C0431ll.m6871q(str4.substring(0, iM7651m1));
                hz5 hz5VarM6871q3 = C0431ll.m6871q(str4.substring(iM7651m1 + 1, str4.length()));
                ku2 ku2Var = yu5Var.f42372f;
                ku2Var.getClass();
                zt2 zt2VarM337f2 = AbstractC0021ak.m337f(hz5VarM6871q3, gp4.m4254w(hz5VarM6871q2, ku2Var, new gp9((byte) 5)), null, null, 28);
                String strM7633F2 = nl8.m7633F0('.', hz5VarM6871q3.m4801b(), "");
                if (!nl8.m7654p0(strM7633F2)) {
                    String lowerCase3 = strM7633F2.toLowerCase(Locale.ROOT);
                    lowerCase3.getClass();
                    mimeTypeFromExtension2 = (String) oa5.f25081a.get(lowerCase3);
                    if (mimeTypeFromExtension2 == null) {
                        mimeTypeFromExtension2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase3);
                    }
                }
                return new cf8(zt2VarM337f2, mimeTypeFromExtension2, cv1Var);
            default:
                String str6 = rd9Var.f30339d;
                if (str6 != null) {
                    if (nl8.m7654p0(str6)) {
                        str6 = null;
                    }
                    if (str6 != null) {
                        String str7 = (String) xb1.m12068s0(du4.m2531B(rd9Var));
                        if (str7 == null || (numM10762Z = ul8.m10762Z(str7)) == null) {
                            b85.m951u(rd9Var, "Invalid android.resource URI: ");
                            return null;
                        }
                        int iIntValue = numM10762Z.intValue();
                        Context context = yu5Var.f42367a;
                        Resources resources = str6.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(str6);
                        TypedValue typedValue = new TypedValue();
                        resources.getValue(iIntValue, typedValue, true);
                        String string = typedValue.string.toString();
                        if (nl8.m7654p0(string)) {
                            mimeTypeFromExtension = null;
                        } else {
                            String strM7635H1 = nl8.m7635H0(nl8.m7635H0(string, '#'), '?');
                            String strM7633F3 = nl8.m7633F0('.', nl8.m7633F0('/', strM7635H1, strM7635H1), "");
                            if (nl8.m7654p0(strM7633F3)) {
                                mimeTypeFromExtension = null;
                            } else {
                                String lowerCase4 = strM7633F3.toLowerCase(Locale.ROOT);
                                lowerCase4.getClass();
                                mimeTypeFromExtension = (String) oa5.f25081a.get(lowerCase4);
                                if (mimeTypeFromExtension == null) {
                                    mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase4);
                                }
                            }
                        }
                        if (!z14.m12812k(mimeTypeFromExtension, "text/xml")) {
                            return new cf8(new df8(new ue7(m15.m7036A(resources.openRawResource(iIntValue, new TypedValue()))), yu5Var.f42372f, new ro7(iIntValue, str6)), mimeTypeFromExtension, cv1Var);
                        }
                        if (str6.equals(context.getPackageName())) {
                            drawable = e72.m2821o(context, iIntValue);
                            if (drawable == null) {
                                b85.m935d(ov6.m8185m(iIntValue, "Invalid resource ID: "));
                                return null;
                            }
                        } else {
                            XmlResourceParser xml = resources.getXml(iIntValue);
                            for (int next = xml.next(); next != 2; next = xml.next()) {
                                if (next == 1) {
                                    throw new XmlPullParserException("No start tag found.");
                                }
                            }
                            Resources.Theme theme = context.getTheme();
                            ThreadLocal threadLocal = xp7.f40749a;
                            drawable = resources.getDrawable(iIntValue, theme);
                            if (drawable == null) {
                                b85.m935d(ov6.m8185m(iIntValue, "Invalid resource ID: "));
                                return null;
                            }
                        }
                        Bitmap.Config[] configArr = qh9.f28839a;
                        boolean z = drawable instanceof VectorDrawable;
                        if (z) {
                            drawable = new BitmapDrawable(context.getResources(), C0860x5.m11862p(drawable, (Bitmap.Config) C0863x8.m11933H(yu5Var, er3.f8259b), yu5Var.f42368b, yu5Var.f42369c, (hb8) C0863x8.m11933H(yu5Var, dr3.f6559b), yu5Var.f42370d == tu6.f34696j));
                        }
                        return new uq3(ld0.m6759l(drawable), z, cv1Var);
                    }
                }
                b85.m951u(rd9Var, "Invalid android.resource URI: ");
                return null;
        }
    }
}
