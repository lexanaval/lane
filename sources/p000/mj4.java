package p000;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mj4 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f22315a = 0;

    static {
        int i = ps3.f27771k;
        Object[] objArr = new Object[32];
        objArr[0] = "android.media.metadata.TITLE";
        objArr[1] = "android.media.metadata.ARTIST";
        objArr[2] = "android.media.metadata.DURATION";
        objArr[3] = "android.media.metadata.ALBUM";
        objArr[4] = "android.media.metadata.AUTHOR";
        objArr[5] = "android.media.metadata.WRITER";
        System.arraycopy(new String[]{"android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"}, 0, objArr, 6, 26);
        ps3.m8491k(32, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static long m7198a(int i) {
        switch (i) {
            case 0:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case 4:
                return 4L;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return 5L;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return 6L;
            default:
                fr2.m3618q(ov6.m8185m(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    /* JADX INFO: renamed from: b */
    public static y45 m7199b(w45 w45Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        x45 x45Var = new x45();
        x45Var.m11831p("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = w45Var.f38163a;
        Bundle bundle = w45Var.f38161K;
        Integer num = w45Var.f38179q;
        Uri uri2 = w45Var.f38176n;
        if (charSequence != null) {
            x45Var.m11832q(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = w45Var.f38167e;
        if (charSequence2 != null) {
            x45Var.m11832q(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = w45Var.f38168f;
        if (charSequence3 != null) {
            x45Var.m11832q(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = w45Var.f38169g;
        if (charSequence4 != null) {
            x45Var.m11832q(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = w45Var.f38164b;
        if (charSequence5 != null) {
            x45Var.m11832q(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = w45Var.f38165c;
        if (charSequence6 != null) {
            x45Var.m11832q(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = w45Var.f38166d;
        if (charSequence7 != null) {
            x45Var.m11832q(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = w45Var.f38183u;
        if (num2 != null) {
            x45Var.m11829n(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = w45Var.f38151A;
        if (charSequence8 != null) {
            x45Var.m11832q(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = w45Var.f38152B;
        if (charSequence9 != null) {
            x45Var.m11832q(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            x45Var.m11831p("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            x45Var.m11831p("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            x45Var.m11831p("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            x45Var.m11831p("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            x45Var.m11828m("android.media.metadata.DISPLAY_ICON", bitmap);
            x45Var.m11828m("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            x45Var.m11829n(m7198a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = w45Var.f38170h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        x45Var.m11829n(j, "android.media.metadata.DURATION");
        fe7 fe7VarM7201d = m7201d(w45Var.f38171i);
        if (fe7VarM7201d != null) {
            x45Var.m11830o("android.media.metadata.USER_RATING", fe7VarM7201d);
        }
        fe7 fe7VarM7201d2 = m7201d(w45Var.f38172j);
        if (fe7VarM7201d2 != null) {
            x45Var.m11830o("android.media.metadata.RATING", fe7VarM7201d2);
        }
        Integer num3 = w45Var.f38160J;
        if (num3 != null) {
            x45Var.m11829n(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    x45Var.m11832q((CharSequence) obj, str2);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    x45Var.m11829n(((Number) obj).longValue(), str2);
                }
            }
        }
        return new y45(x45Var.f39710a);
    }

    /* JADX INFO: renamed from: c */
    public static ee7 m7200c(fe7 fe7Var) {
        if (fe7Var == null) {
            return null;
        }
        float f = fe7Var.f9286j;
        int i = fe7Var.f9285i;
        switch (i) {
            case 1:
                if (fe7Var.m3482b()) {
                    return new mf3(i == 1 && f == 1.0f);
                }
                return new mf3();
            case 2:
                if (fe7Var.m3482b()) {
                    return new ny8(i == 2 && f == 1.0f);
                }
                return new ny8();
            case 3:
                return fe7Var.m3482b() ? new ag8(3, fe7Var.m3481a()) : new ag8(3);
            case 4:
                return fe7Var.m3482b() ? new ag8(4, fe7Var.m3481a()) : new ag8(4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return fe7Var.m3482b() ? new ag8(5, fe7Var.m3481a()) : new ag8(5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                if (!fe7Var.m3482b()) {
                    return new l16();
                }
                if (i != 6 || !fe7Var.m3482b()) {
                    f = -1.0f;
                }
                return new l16(f);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static fe7 m7201d(ee7 ee7Var) {
        if (ee7Var != null) {
            int iM7203f = m7203f(ee7Var);
            if (!ee7Var.mo295b()) {
                switch (iM7203f) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new fe7(iM7203f, -1.0f);
                    default:
                        return null;
                }
            }
            switch (iM7203f) {
                case 1:
                    return new fe7(1, ((mf3) ee7Var).f22149c ? 1.0f : 0.0f);
                case 2:
                    return new fe7(2, ((ny8) ee7Var).f24577c ? 1.0f : 0.0f);
                case 3:
                case 4:
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    return fe7.m3480d(iM7203f, ((ag8) ee7Var).f751c);
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    return fe7.m3479c(((l16) ee7Var).f18934b);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static void m7202e(up4 up4Var) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        long j = 3000;
        while (true) {
            try {
                try {
                    up4Var.get(j, TimeUnit.MILLISECONDS);
                    if (z) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                } catch (InterruptedException unused) {
                    z = true;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime2 >= 3000) {
                        throw new TimeoutException();
                    }
                    j = 3000 - jElapsedRealtime2;
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m7203f(ee7 ee7Var) {
        if (ee7Var instanceof mf3) {
            return 1;
        }
        if (ee7Var instanceof ny8) {
            return 2;
        }
        if (!(ee7Var instanceof ag8)) {
            return ee7Var instanceof l16 ? 6 : 0;
        }
        int i = ((ag8) ee7Var).f750b;
        int i2 = 3;
        if (i != 3) {
            i2 = 4;
            if (i != 4) {
                i2 = 5;
                if (i != 5) {
                    return 0;
                }
            }
        }
        return i2;
    }
}
