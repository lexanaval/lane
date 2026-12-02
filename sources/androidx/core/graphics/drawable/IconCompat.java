package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;
import p000.b85;
import p000.fr2;
import p000.gn1;
import p000.pv6;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k */
    public static final PorterDuff.Mode f1308k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a */
    public int f1309a;

    /* JADX INFO: renamed from: b */
    public Object f1310b;

    /* JADX INFO: renamed from: c */
    public byte[] f1311c = null;

    /* JADX INFO: renamed from: d */
    public Parcelable f1312d = null;

    /* JADX INFO: renamed from: e */
    public int f1313e = 0;

    /* JADX INFO: renamed from: f */
    public int f1314f = 0;

    /* JADX INFO: renamed from: g */
    public ColorStateList f1315g = null;

    /* JADX INFO: renamed from: h */
    public PorterDuff.Mode f1316h = f1308k;

    /* JADX INFO: renamed from: i */
    public String f1317i = null;

    /* JADX INFO: renamed from: j */
    public String f1318j;

    public IconCompat(int i) {
        this.f1309a = i;
    }

    /* JADX INFO: renamed from: a */
    public static IconCompat m477a(Resources resources, String str, int i) {
        str.getClass();
        if (i == 0) {
            fr2.m3618q("Drawable resource ID must not be 0");
            return null;
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f1313e = i;
        if (resources != null) {
            try {
                iconCompat.f1310b = resources.getResourceName(i);
            } catch (Resources.NotFoundException unused) {
                fr2.m3618q("Icon resource cannot be found");
                return null;
            }
        } else {
            iconCompat.f1310b = str;
        }
        iconCompat.f1318j = str;
        return iconCompat;
    }

    /* JADX INFO: renamed from: b */
    public final int m478b() {
        int i = this.f1309a;
        if (i != -1) {
            if (i == 2) {
                return this.f1313e;
            }
            b85.m951u(this, "called getResId() on ");
            return 0;
        }
        Object obj = this.f1310b;
        if (Build.VERSION.SDK_INT >= 28) {
            return gn1.m4185i(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon resource", e);
            return 0;
        } catch (NoSuchMethodException e2) {
            Log.e("IconCompat", "Unable to get icon resource", e2);
            return 0;
        } catch (InvocationTargetException e3) {
            Log.e("IconCompat", "Unable to get icon resource", e3);
            return 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m479c() {
        int i = this.f1309a;
        if (i != -1) {
            return i;
        }
        Object obj = this.f1310b;
        if (Build.VERSION.SDK_INT >= 28) {
            return gn1.m4192p(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e);
            return -1;
        } catch (NoSuchMethodException e2) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e2);
            return -1;
        } catch (InvocationTargetException e3) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e3);
            return -1;
        }
    }

    /* JADX INFO: renamed from: d */
    public final Uri m480d() {
        int i = this.f1309a;
        if (i != -1) {
            if (i == 4 || i == 6) {
                return Uri.parse((String) this.f1310b);
            }
            b85.m951u(this, "called getUri() on ");
            return null;
        }
        Object obj = this.f1310b;
        if (Build.VERSION.SDK_INT >= 28) {
            return gn1.m4193q(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon uri", e);
            return null;
        } catch (NoSuchMethodException e2) {
            Log.e("IconCompat", "Unable to get icon uri", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Log.e("IconCompat", "Unable to get icon uri", e3);
            return null;
        }
    }

    public final String toString() {
        String str;
        if (this.f1309a == -1) {
            return String.valueOf(this.f1310b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f1309a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                str = "BITMAP_MASKABLE";
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f1309a) {
            case 1:
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                sb.append(" size=");
                sb.append(((Bitmap) this.f1310b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f1310b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f1318j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m478b())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f1313e);
                if (this.f1314f != 0) {
                    sb.append(" off=");
                    sb.append(this.f1314f);
                }
                break;
            case 4:
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                sb.append(" uri=");
                sb.append(this.f1310b);
                break;
        }
        if (this.f1315g != null) {
            sb.append(" tint=");
            sb.append(this.f1315g);
        }
        if (this.f1316h != f1308k) {
            sb.append(" mode=");
            sb.append(this.f1316h);
        }
        sb.append(")");
        return sb.toString();
    }
}
