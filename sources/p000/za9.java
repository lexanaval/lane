package p000;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class za9 extends jj5 {

    /* JADX INFO: renamed from: r */
    public static final za9 f43101r = new za9(0, false);

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ byte f43102q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za9(byte b, boolean z) {
        super(z);
        this.f43102q = b;
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: a */
    public final Object mo4572a(String str, Bundle bundle) {
        switch (this.f43102q) {
            case 0:
                bundle.getClass();
                str.getClass();
                return null;
            case 1:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                boolean z = bundle.getBoolean(str, false);
                if (z || !bundle.getBoolean(str, true)) {
                    return Boolean.valueOf(z);
                }
                nv4.m7766y(str);
                throw null;
            case 2:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                double d = bundle.getDouble(str, Double.MIN_VALUE);
                if (d != Double.MIN_VALUE || bundle.getDouble(str, Double.MAX_VALUE) != Double.MAX_VALUE) {
                    return Double.valueOf(d);
                }
                nv4.m7766y(str);
                throw null;
            case 3:
                bundle.getClass();
                str.getClass();
                double d2 = bundle.getDouble(str, Double.MIN_VALUE);
                if (d2 != Double.MIN_VALUE || bundle.getDouble(str, Double.MAX_VALUE) != Double.MAX_VALUE) {
                    return Double.valueOf(d2);
                }
                nv4.m7766y(str);
                throw null;
            case 4:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                float f = bundle.getFloat(str, Float.MIN_VALUE);
                if (f != Float.MIN_VALUE || bundle.getFloat(str, Float.MAX_VALUE) != Float.MAX_VALUE) {
                    return Float.valueOf(f);
                }
                nv4.m7766y(str);
                throw null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                return Integer.valueOf(bv4.m1348p(str, bundle));
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                long j = bundle.getLong(str, Long.MIN_VALUE);
                if (j != Long.MIN_VALUE || bundle.getLong(str, Long.MAX_VALUE) != Long.MAX_VALUE) {
                    return Long.valueOf(j);
                }
                nv4.m7766y(str);
                throw null;
            default:
                return (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) ? "null" : bv4.m1352t(str, bundle);
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: b */
    public final String mo4115b() {
        switch (this.f43102q) {
            case 0:
                return "unknown";
            case 1:
                return "boolean_nullable";
            case 2:
                return "double_nullable";
            case 3:
                return "double";
            case 4:
                return "float_nullable";
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return "integer_nullable";
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return "long_nullable";
            default:
                return "string_non_nullable";
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: d */
    public final Object mo4116d(String str) {
        switch (this.f43102q) {
            case 0:
                return "null";
            case 1:
                if (str.equals("null")) {
                    return null;
                }
                return (Boolean) jj5.f16324k.mo4116d(str);
            case 2:
                if (str.equals("null")) {
                    return null;
                }
                return Double.valueOf(Double.parseDouble(str));
            case 3:
                return Double.valueOf(Double.parseDouble(str));
            case 4:
                if (str.equals("null")) {
                    return null;
                }
                return Float.valueOf(Float.parseFloat(str));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                if (str.equals("null")) {
                    return null;
                }
                return (Integer) jj5.f16315b.mo4116d(str);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                if (str.equals("null")) {
                    return null;
                }
                return (Long) jj5.f16318e.mo4116d(str);
            default:
                return str;
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: e */
    public final void mo4573e(Bundle bundle, String str, Object obj) {
        switch (this.f43102q) {
            case 0:
                str.getClass();
                ((String) obj).getClass();
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                str.getClass();
                if (bool != null) {
                    jj5.f16324k.mo4573e(bundle, str, bool);
                } else {
                    bundle.putString(str, null);
                }
                break;
            case 2:
                Double d = (Double) obj;
                str.getClass();
                if (d != null) {
                    bundle.putDouble(str, d.doubleValue());
                } else {
                    bundle.putString(str, null);
                }
                break;
            case 3:
                double dDoubleValue = ((Number) obj).doubleValue();
                str.getClass();
                bundle.putDouble(str, dDoubleValue);
                break;
            case 4:
                Float f = (Float) obj;
                str.getClass();
                if (f != null) {
                    jj5.f16321h.mo4573e(bundle, str, f);
                } else {
                    bundle.putString(str, null);
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                Integer num = (Integer) obj;
                str.getClass();
                if (num != null) {
                    jj5.f16315b.mo4573e(bundle, str, num);
                } else {
                    bundle.putString(str, null);
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                Long l = (Long) obj;
                str.getClass();
                if (l != null) {
                    jj5.f16318e.mo4573e(bundle, str, l);
                } else {
                    bundle.putString(str, null);
                }
                break;
            default:
                String str2 = (String) obj;
                str.getClass();
                str2.getClass();
                bundle.putString(str, str2);
                break;
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: f */
    public final String mo5720f(Object obj) {
        switch (this.f43102q) {
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                String str = (String) obj;
                str.getClass();
                String strEncode = Uri.encode(str, null);
                strEncode.getClass();
                return strEncode;
            default:
                return super.mo5720f(obj);
        }
    }
}
