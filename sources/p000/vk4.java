package p000;

import com.google.android.gms.common.api.Scope;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vk4 implements Comparator {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ vk4 f37220j = new vk4((byte) 24);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f37221i;

    public /* synthetic */ vk4(byte b) {
        this.f37221i = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f37221i) {
            case 0:
                return C0860x5.m11861o(((rm4) obj2).f30743a.f35881g, ((rm4) obj).f30743a.f35881g);
            case 1:
                return Boolean.valueOf(((ul4) obj).f35846f == null).compareTo(Boolean.valueOf(((ul4) obj2).f35846f == null));
            case 2:
                String str = ((ul4) obj).f35843c;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((ul4) obj2).f35843c.toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 3:
                String str2 = ((ul4) obj).f35843c;
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = str2.toLowerCase(locale2);
                lowerCase3.getClass();
                String lowerCase4 = ((ul4) obj2).f35843c.toLowerCase(locale2);
                lowerCase4.getClass();
                return lowerCase3.compareTo(lowerCase4);
            case 4:
                return Integer.valueOf(((py5) obj2).f28132a).compareTo(Integer.valueOf(((py5) obj).f28132a));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return C0860x5.m11861o(((ue6) obj).f35563b, ((ue6) obj2).f35563b);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return Integer.valueOf(((dn6) ((Map.Entry) obj).getKey()).f6408c).compareTo(Integer.valueOf(((dn6) ((Map.Entry) obj2).getKey()).f6408c));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return C0860x5.m11861o((Long) ((Map.Entry) obj).getKey(), (Long) ((Map.Entry) obj2).getKey());
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return Integer.valueOf(((zg0) obj).f43330a).compareTo(Integer.valueOf(((zg0) obj2).f43330a));
            case 9:
                return Integer.valueOf(((wg0) obj).f38650a).compareTo(Integer.valueOf(((wg0) obj2).f38650a));
            case 10:
                return Integer.valueOf(((wg0) obj).f38650a).compareTo(Integer.valueOf(((wg0) obj2).f38650a));
            case 11:
                return Integer.valueOf(((wg0) obj).f38650a).compareTo(Integer.valueOf(((wg0) obj2).f38650a));
            case 12:
                return Integer.valueOf(((wg0) obj).f38650a).compareTo(Integer.valueOf(((wg0) obj2).f38650a));
            case 13:
                ((ga4) obj2).getClass();
                Integer num = 1;
                ((ga4) obj).getClass();
                return num.compareTo(num);
            case 14:
                ((qa3) obj2).getClass();
                Integer num2 = 0;
                ((qa3) obj).getClass();
                return num2.compareTo(num2);
            case 15:
                return Integer.valueOf(((i42) obj).f13716i).compareTo(Integer.valueOf(((i42) obj2).f13716i));
            case 16:
                return Integer.valueOf(((i42) obj2).f13716i).compareTo(Integer.valueOf(((i42) obj).f13716i));
            case 17:
                return C0860x5.m11861o(((cp7) obj).f4912a, ((cp7) obj2).f4912a);
            case 18:
                return C0860x5.m11861o((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 19:
                return C0860x5.m11861o((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 20:
                return C0860x5.m11861o(((zp8) obj).f43730a, ((zp8) obj2).f43730a);
            case 21:
                return C0860x5.m11861o(((bq8) obj).f3134a, ((bq8) obj2).f3134a);
            case 22:
                return Long.valueOf(((pd4) obj).f27147j).compareTo(Long.valueOf(((pd4) obj2).f27147j));
            case 23:
                return C0860x5.m11861o(((ir9) obj).f15079a, ((ir9) obj2).f15079a);
            case 24:
                return ((Scope) obj).f4785j.compareTo(((Scope) obj2).f4785j);
            case 25:
                return ((Scope) obj).f4785j.compareTo(((Scope) obj2).f4785j);
            default:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                Objects.requireNonNull(entry);
                Objects.requireNonNull(entry2);
                Comparable comparable = (Comparable) entry.getKey();
                Comparable comparable2 = (Comparable) entry2.getKey();
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
        }
    }
}
