package p000;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ky0 extends jj5 {

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ byte f18816q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ky0(byte b, boolean z) {
        super(z);
        this.f18816q = b;
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: a */
    public final Object mo4572a(String str, Bundle bundle) {
        switch (this.f18816q) {
            case 0:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                boolean z = bundle.getBoolean(str, false);
                if (z || !bundle.getBoolean(str, true)) {
                    return Boolean.valueOf(z);
                }
                nv4.m7766y(str);
                throw null;
            case 1:
                bundle.getClass();
                str.getClass();
                float f = bundle.getFloat(str, Float.MIN_VALUE);
                if (f != Float.MIN_VALUE || bundle.getFloat(str, Float.MAX_VALUE) != Float.MAX_VALUE) {
                    return Float.valueOf(f);
                }
                nv4.m7766y(str);
                throw null;
            case 2:
                bundle.getClass();
                str.getClass();
                return Integer.valueOf(bv4.m1348p(str, bundle));
            case 3:
                bundle.getClass();
                str.getClass();
                long j = bundle.getLong(str, Long.MIN_VALUE);
                if (j != Long.MIN_VALUE || bundle.getLong(str, Long.MAX_VALUE) != Long.MAX_VALUE) {
                    return Long.valueOf(j);
                }
                nv4.m7766y(str);
                throw null;
            default:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                return bv4.m1352t(str, bundle);
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: b */
    public final String mo4115b() {
        switch (this.f18816q) {
            case 0:
                return "boolean";
            case 1:
                return "float";
            case 2:
                return "integer";
            case 3:
                return "long";
            default:
                return "string";
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: d */
    public final Object mo4116d(String str) {
        int i;
        long j;
        boolean z = true;
        switch (this.f18816q) {
            case 0:
                if (!str.equals("true")) {
                    if (!str.equals("false")) {
                        fr2.m3618q("A boolean NavType only accepts \"true\" or \"false\" values.");
                        return null;
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                return Float.valueOf(Float.parseFloat(str));
            case 2:
                if (ul8.m10761Y(str, "0x", false)) {
                    String strSubstring = str.substring(2);
                    vv6.m11125k(16);
                    i = Integer.parseInt(strSubstring, 16);
                } else {
                    i = Integer.parseInt(str);
                }
                return Integer.valueOf(i);
            case 3:
                String strSubstring2 = ul8.m10754R(str, "L", false) ? str.substring(0, str.length() - 1) : str;
                if (ul8.m10761Y(str, "0x", false)) {
                    String strSubstring3 = strSubstring2.substring(2);
                    vv6.m11125k(16);
                    j = Long.parseLong(strSubstring3, 16);
                } else {
                    j = Long.parseLong(strSubstring2);
                }
                return Long.valueOf(j);
            default:
                str.getClass();
                if (str.equals("null")) {
                    return null;
                }
                return str;
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: e */
    public final void mo4573e(Bundle bundle, String str, Object obj) {
        switch (this.f18816q) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                str.getClass();
                bundle.putBoolean(str, zBooleanValue);
                break;
            case 1:
                float fFloatValue = ((Number) obj).floatValue();
                str.getClass();
                bundle.putFloat(str, fFloatValue);
                break;
            case 2:
                int iIntValue = ((Number) obj).intValue();
                str.getClass();
                bundle.putInt(str, iIntValue);
                break;
            case 3:
                long jLongValue = ((Number) obj).longValue();
                str.getClass();
                bundle.putLong(str, jLongValue);
                break;
            default:
                String str2 = (String) obj;
                str.getClass();
                if (str2 == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putString(str, str2);
                }
                break;
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: f */
    public final String mo5720f(Object obj) {
        switch (this.f18816q) {
            case 4:
                String str = (String) obj;
                if (str == null) {
                    return "null";
                }
                String strEncode = Uri.encode(str, null);
                strEncode.getClass();
                return strEncode;
            default:
                return super.mo5720f(obj);
        }
    }
}
