package p000;

import java.util.Comparator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j70 implements Comparator {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15796i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f15797j;

    public /* synthetic */ j70(Object obj, byte b) {
        this.f15796i = b;
        this.f15797j = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.f15796i;
        Object obj3 = this.f15797j;
        switch (b) {
            case 0:
                int iCompare = ((c03) obj3).compare(obj, obj2);
                return iCompare == 0 ? Double.valueOf(((e70) obj).f7239e).compareTo(Double.valueOf(((e70) obj2).f7239e)) : iCompare;
            case 1:
                int i = ((ah2) obj2).f774a;
                ei2 ei2Var = (ei2) obj3;
                Integer num = ei2Var.f7732a.f9422b.f961c;
                Boolean boolValueOf = Boolean.valueOf(num != null && i == num.intValue());
                int i2 = ((ah2) obj).f774a;
                Integer num2 = ei2Var.f7732a.f9422b.f961c;
                return boolValueOf.compareTo(Boolean.valueOf(num2 != null && i2 == num2.intValue()));
            case 2:
                int iCompare2 = ((di2) obj3).compare(obj, obj2);
                return iCompare2 == 0 ? Integer.valueOf(((ah2) obj).f774a).compareTo(Integer.valueOf(((ah2) obj2).f774a)) : iCompare2;
            case 3:
                int iCompare3 = ((c03) obj3).compare(obj, obj2);
                return iCompare3 == 0 ? C0860x5.m11861o(((rm4) obj).f30745c, ((rm4) obj2).f30745c) : iCompare3;
            case 4:
                int iCompare4 = ((ef1) obj3).compare(obj, obj2);
                return iCompare4 == 0 ? ((rm4) obj).f30744b.compareTo(((rm4) obj2).f30744b) : iCompare4;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                int iCompare5 = ((j70) obj3).compare(obj, obj2);
                return iCompare5 == 0 ? C0860x5.m11861o(((rm4) obj).f30743a.f35877c, ((rm4) obj2).f30743a.f35877c) : iCompare5;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                int iCompare6 = ((j70) obj3).compare(obj, obj2);
                return iCompare6 == 0 ? C0860x5.m11861o(((rm4) obj).f30743a.f35875a.name(), ((rm4) obj2).f30743a.f35875a.name()) : iCompare6;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                int iCompare7 = ((j70) obj3).compare(obj, obj2);
                if (iCompare7 != 0) {
                    return iCompare7;
                }
                String str = ((rm4) obj).f30743a.f35879e;
                if (str == null) {
                    str = "";
                }
                String str2 = ((rm4) obj2).f30743a.f35879e;
                return str.compareTo(str2 != null ? str2 : "");
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                int iCompare8 = ((j70) obj3).compare(obj, obj2);
                return iCompare8 == 0 ? C0860x5.m11861o(((rm4) obj).f30743a.f35876b, ((rm4) obj2).f30743a.f35876b) : iCompare8;
            case 9:
                int iCompare9 = ((c03) obj3).compare(obj, obj2);
                return iCompare9 == 0 ? C0860x5.m11861o(((rm4) obj2).f30743a.f35881g, ((rm4) obj).f30743a.f35881g) : iCompare9;
            case 10:
                int iCompare10 = ((c03) obj3).compare(obj, obj2);
                return iCompare10 == 0 ? C0860x5.m11861o(((rm4) obj2).f30743a.f35880f, ((rm4) obj).f30743a.f35880f) : iCompare10;
            case 11:
                int iCompare11 = ((j70) obj3).compare(obj, obj2);
                if (iCompare11 != 0) {
                    return iCompare11;
                }
                String str3 = ((ul4) obj).f35843c;
                Locale locale = Locale.ROOT;
                String lowerCase = str3.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((ul4) obj2).f35843c.toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 12:
                int iCompare12 = ((j70) obj3).compare(obj, obj2);
                return iCompare12 == 0 ? C0860x5.m11861o(((ul4) obj).f35843c, ((ul4) obj2).f35843c) : iCompare12;
            case 13:
                int iCompare13 = ((j70) obj3).compare(obj, obj2);
                return iCompare13 == 0 ? C0860x5.m11861o(((ul4) obj).f35841a.name(), ((ul4) obj2).f35841a.name()) : iCompare13;
            case 14:
                int iCompare14 = ((j70) obj3).compare(obj, obj2);
                return iCompare14 == 0 ? C0860x5.m11861o(((ul4) obj).f35842b, ((ul4) obj2).f35842b) : iCompare14;
            case 15:
                Long l = 0L;
                int iCompare15 = ((vk4) obj3).compare(obj, obj2);
                if (iCompare15 != 0) {
                    return iCompare15;
                }
                Long l2 = ((ul4) obj2).f35846f;
                if (l2 == null) {
                    l2 = l;
                }
                Long l3 = ((ul4) obj).f35846f;
                return l2.compareTo(l3 != null ? l3 : 0L);
            case 16:
                int iCompare16 = ((vk4) obj3).compare(obj, obj2);
                return iCompare16 == 0 ? C0860x5.m11861o(((ul4) obj).f35843c, ((ul4) obj2).f35843c) : iCompare16;
            case 17:
                int iCompare17 = ((vk4) obj3).compare(obj, obj2);
                return iCompare17 == 0 ? C0860x5.m11861o(((ul4) obj).f35843c, ((ul4) obj2).f35843c) : iCompare17;
            case 18:
                jk4 jk4Var = (jk4) obj3;
                return Boolean.valueOf(!z14.m12812k(((re9) obj).f30389g, jk4Var.f16357g)).compareTo(Boolean.valueOf(!z14.m12812k(((re9) obj2).f30389g, jk4Var.f16357g)));
            case 19:
                int iCompare18 = ((vk4) obj3).compare(obj, obj2);
                return iCompare18 == 0 ? C0860x5.m11861o(((cp7) obj).f4914c, ((cp7) obj2).f4914c) : iCompare18;
            case 20:
                int iCompare19 = ((j70) obj3).compare(obj, obj2);
                if (iCompare19 != 0) {
                    return iCompare19;
                }
                String str4 = ((cp7) obj).f4917f;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = ((cp7) obj2).f4917f;
                return str4.compareTo(str5 != null ? str5 : "");
            case 21:
                int iCompare20 = ((Comparator) obj3).compare(obj, obj2);
                if (iCompare20 != 0) {
                    return iCompare20;
                }
                te4 te4Var = ((h38) obj).f12123c;
                te4 te4Var2 = ((h38) obj2).f12123c;
                return te4Var.m10255x() == te4Var2.m10255x() ? z14.m12820t(te4Var.m10253v(), te4Var2.m10253v()) : Float.compare(te4Var.m10255x(), te4Var2.m10255x());
            case 22:
                int iCompare21 = ((j70) obj3).compare(obj, obj2);
                return iCompare21 == 0 ? Integer.valueOf(((h38) obj).f12126f).compareTo(Integer.valueOf(((h38) obj2).f12126f)) : iCompare21;
            default:
                int iCompare22 = ((vk4) obj3).compare(obj, obj2);
                return iCompare22 == 0 ? C0860x5.m11861o(((pd4) obj).f27138a, ((pd4) obj2).f27138a) : iCompare22;
        }
    }
}
