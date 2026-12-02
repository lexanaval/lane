package p000;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oi5 {

    /* JADX INFO: renamed from: m */
    public static final xk7 f25483m = new xk7("^[a-zA-Z]+[+\\w\\-.]*:");

    /* JADX INFO: renamed from: n */
    public static final xk7 f25484n = new xk7("\\{(.+?)\\}");

    /* JADX INFO: renamed from: o */
    public static final xk7 f25485o = new xk7("http[s]?://");

    /* JADX INFO: renamed from: p */
    public static final xk7 f25486p = new xk7(".*");

    /* JADX INFO: renamed from: q */
    public static final xk7 f25487q = new xk7("([^/]*?|)");

    /* JADX INFO: renamed from: r */
    public static final xk7 f25488r = new xk7("^[^?#]+\\?([^#]*).*");

    /* JADX INFO: renamed from: a */
    public final String f25489a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f25490b;

    /* JADX INFO: renamed from: c */
    public final String f25491c;

    /* JADX INFO: renamed from: d */
    public final rp8 f25492d;

    /* JADX INFO: renamed from: e */
    public final rp8 f25493e;

    /* JADX INFO: renamed from: f */
    public final kf4 f25494f;

    /* JADX INFO: renamed from: g */
    public boolean f25495g;

    /* JADX INFO: renamed from: h */
    public final kf4 f25496h;

    /* JADX INFO: renamed from: i */
    public final kf4 f25497i;

    /* JADX INFO: renamed from: j */
    public final kf4 f25498j;

    /* JADX INFO: renamed from: k */
    public final rp8 f25499k;

    /* JADX INFO: renamed from: l */
    public final boolean f25500l;

    public oi5(String str) {
        this.f25489a = str;
        ArrayList arrayList = new ArrayList();
        this.f25490b = arrayList;
        boolean z = false;
        z = false;
        final byte b = z ? (byte) 1 : (byte) 0;
        this.f25492d = new rp8(new w73(this) { // from class: li5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ oi5 f19812j;

            {
                this.f19812j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                List list;
                byte b2 = b;
                oi5 oi5Var = this.f19812j;
                switch (b2) {
                    case 0:
                        String str2 = oi5Var.f25491c;
                        if (str2 != null) {
                            return new xk7(0, str2);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(oi5.f25488r.m12222d(oi5Var.f25489a));
                    case 2:
                        String str3 = oi5Var.f25489a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) oi5Var.f25493e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    fr2.m3611j(tc5.m10170m("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) xb1.m12060k0(queryParameters);
                                if (str5 == null) {
                                    oi5Var.f25495g = true;
                                    str5 = str4;
                                }
                                xk7 xk7Var = oi5.f25484n;
                                xk7Var.getClass();
                                str5.getClass();
                                Matcher matcher = xk7Var.f40522i.matcher(str5);
                                matcher.getClass();
                                ni5 ni5Var = new ni5();
                                int i = 0;
                                for (b15 b15VarM12276k = xo4.m12276k(matcher, 0, str5); b15VarM12276k != null; b15VarM12276k = b15VarM12276k.m824c()) {
                                    y05 y05VarM35c = b15VarM12276k.f1952c.m35c(1);
                                    y05VarM35c.getClass();
                                    ni5Var.f23881b.add(y05VarM35c.f41106a);
                                    if (b15VarM12276k.m823b().f28185i > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, b15VarM12276k.m823b().f28185i));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = b15VarM12276k.m823b().f28186j + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                ni5Var.f23880a = oi5.m8035h(sb.toString());
                                linkedHashMap.put(str4, ni5Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = oi5Var.f25489a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        oi5.m8033a(fragment, arrayList2, sb2);
                        return new ox5(arrayList2, sb2.toString());
                    case 4:
                        ox5 ox5Var = (ox5) oi5Var.f25496h.getValue();
                        return (ox5Var == null || (list = (List) ox5Var.f26456i) == null) ? new ArrayList() : list;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ox5 ox5Var2 = (ox5) oi5Var.f25496h.getValue();
                        if (ox5Var2 != null) {
                            return (String) ox5Var2.f26457j;
                        }
                        return null;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        String str7 = (String) oi5Var.f25498j.getValue();
                        if (str7 != null) {
                            return new xk7(0, str7);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final byte b2 = 1;
        this.f25493e = new rp8(new w73(this) { // from class: li5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ oi5 f19812j;

            {
                this.f19812j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                List list;
                byte b3 = b2;
                oi5 oi5Var = this.f19812j;
                switch (b3) {
                    case 0:
                        String str2 = oi5Var.f25491c;
                        if (str2 != null) {
                            return new xk7(0, str2);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(oi5.f25488r.m12222d(oi5Var.f25489a));
                    case 2:
                        String str3 = oi5Var.f25489a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) oi5Var.f25493e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    fr2.m3611j(tc5.m10170m("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) xb1.m12060k0(queryParameters);
                                if (str5 == null) {
                                    oi5Var.f25495g = true;
                                    str5 = str4;
                                }
                                xk7 xk7Var = oi5.f25484n;
                                xk7Var.getClass();
                                str5.getClass();
                                Matcher matcher = xk7Var.f40522i.matcher(str5);
                                matcher.getClass();
                                ni5 ni5Var = new ni5();
                                int i = 0;
                                for (b15 b15VarM12276k = xo4.m12276k(matcher, 0, str5); b15VarM12276k != null; b15VarM12276k = b15VarM12276k.m824c()) {
                                    y05 y05VarM35c = b15VarM12276k.f1952c.m35c(1);
                                    y05VarM35c.getClass();
                                    ni5Var.f23881b.add(y05VarM35c.f41106a);
                                    if (b15VarM12276k.m823b().f28185i > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, b15VarM12276k.m823b().f28185i));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = b15VarM12276k.m823b().f28186j + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                ni5Var.f23880a = oi5.m8035h(sb.toString());
                                linkedHashMap.put(str4, ni5Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = oi5Var.f25489a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        oi5.m8033a(fragment, arrayList2, sb2);
                        return new ox5(arrayList2, sb2.toString());
                    case 4:
                        ox5 ox5Var = (ox5) oi5Var.f25496h.getValue();
                        return (ox5Var == null || (list = (List) ox5Var.f26456i) == null) ? new ArrayList() : list;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ox5 ox5Var2 = (ox5) oi5Var.f25496h.getValue();
                        if (ox5Var2 != null) {
                            return (String) ox5Var2.f26457j;
                        }
                        return null;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        String str7 = (String) oi5Var.f25498j.getValue();
                        if (str7 != null) {
                            return new xk7(0, str7);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final byte b3 = 2;
        w73 w73Var = new w73(this) { // from class: li5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ oi5 f19812j;

            {
                this.f19812j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                List list;
                byte b4 = b3;
                oi5 oi5Var = this.f19812j;
                switch (b4) {
                    case 0:
                        String str2 = oi5Var.f25491c;
                        if (str2 != null) {
                            return new xk7(0, str2);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(oi5.f25488r.m12222d(oi5Var.f25489a));
                    case 2:
                        String str3 = oi5Var.f25489a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) oi5Var.f25493e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    fr2.m3611j(tc5.m10170m("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) xb1.m12060k0(queryParameters);
                                if (str5 == null) {
                                    oi5Var.f25495g = true;
                                    str5 = str4;
                                }
                                xk7 xk7Var = oi5.f25484n;
                                xk7Var.getClass();
                                str5.getClass();
                                Matcher matcher = xk7Var.f40522i.matcher(str5);
                                matcher.getClass();
                                ni5 ni5Var = new ni5();
                                int i = 0;
                                for (b15 b15VarM12276k = xo4.m12276k(matcher, 0, str5); b15VarM12276k != null; b15VarM12276k = b15VarM12276k.m824c()) {
                                    y05 y05VarM35c = b15VarM12276k.f1952c.m35c(1);
                                    y05VarM35c.getClass();
                                    ni5Var.f23881b.add(y05VarM35c.f41106a);
                                    if (b15VarM12276k.m823b().f28185i > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, b15VarM12276k.m823b().f28185i));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = b15VarM12276k.m823b().f28186j + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                ni5Var.f23880a = oi5.m8035h(sb.toString());
                                linkedHashMap.put(str4, ni5Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = oi5Var.f25489a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        oi5.m8033a(fragment, arrayList2, sb2);
                        return new ox5(arrayList2, sb2.toString());
                    case 4:
                        ox5 ox5Var = (ox5) oi5Var.f25496h.getValue();
                        return (ox5Var == null || (list = (List) ox5Var.f26456i) == null) ? new ArrayList() : list;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ox5 ox5Var2 = (ox5) oi5Var.f25496h.getValue();
                        if (ox5Var2 != null) {
                            return (String) ox5Var2.f26457j;
                        }
                        return null;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        String str7 = (String) oi5Var.f25498j.getValue();
                        if (str7 != null) {
                            return new xk7(0, str7);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        };
        hj4 hj4Var = hj4.f12911k;
        this.f25494f = o99.m7840K(hj4Var, w73Var);
        final byte b4 = 3;
        this.f25496h = o99.m7840K(hj4Var, new w73(this) { // from class: li5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ oi5 f19812j;

            {
                this.f19812j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                List list;
                byte b5 = b4;
                oi5 oi5Var = this.f19812j;
                switch (b5) {
                    case 0:
                        String str2 = oi5Var.f25491c;
                        if (str2 != null) {
                            return new xk7(0, str2);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(oi5.f25488r.m12222d(oi5Var.f25489a));
                    case 2:
                        String str3 = oi5Var.f25489a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) oi5Var.f25493e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    fr2.m3611j(tc5.m10170m("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) xb1.m12060k0(queryParameters);
                                if (str5 == null) {
                                    oi5Var.f25495g = true;
                                    str5 = str4;
                                }
                                xk7 xk7Var = oi5.f25484n;
                                xk7Var.getClass();
                                str5.getClass();
                                Matcher matcher = xk7Var.f40522i.matcher(str5);
                                matcher.getClass();
                                ni5 ni5Var = new ni5();
                                int i = 0;
                                for (b15 b15VarM12276k = xo4.m12276k(matcher, 0, str5); b15VarM12276k != null; b15VarM12276k = b15VarM12276k.m824c()) {
                                    y05 y05VarM35c = b15VarM12276k.f1952c.m35c(1);
                                    y05VarM35c.getClass();
                                    ni5Var.f23881b.add(y05VarM35c.f41106a);
                                    if (b15VarM12276k.m823b().f28185i > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, b15VarM12276k.m823b().f28185i));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = b15VarM12276k.m823b().f28186j + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                ni5Var.f23880a = oi5.m8035h(sb.toString());
                                linkedHashMap.put(str4, ni5Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = oi5Var.f25489a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        oi5.m8033a(fragment, arrayList2, sb2);
                        return new ox5(arrayList2, sb2.toString());
                    case 4:
                        ox5 ox5Var = (ox5) oi5Var.f25496h.getValue();
                        return (ox5Var == null || (list = (List) ox5Var.f26456i) == null) ? new ArrayList() : list;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ox5 ox5Var2 = (ox5) oi5Var.f25496h.getValue();
                        if (ox5Var2 != null) {
                            return (String) ox5Var2.f26457j;
                        }
                        return null;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        String str7 = (String) oi5Var.f25498j.getValue();
                        if (str7 != null) {
                            return new xk7(0, str7);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final byte b5 = 4;
        this.f25497i = o99.m7840K(hj4Var, new w73(this) { // from class: li5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ oi5 f19812j;

            {
                this.f19812j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                List list;
                byte b6 = b5;
                oi5 oi5Var = this.f19812j;
                switch (b6) {
                    case 0:
                        String str2 = oi5Var.f25491c;
                        if (str2 != null) {
                            return new xk7(0, str2);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(oi5.f25488r.m12222d(oi5Var.f25489a));
                    case 2:
                        String str3 = oi5Var.f25489a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) oi5Var.f25493e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    fr2.m3611j(tc5.m10170m("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) xb1.m12060k0(queryParameters);
                                if (str5 == null) {
                                    oi5Var.f25495g = true;
                                    str5 = str4;
                                }
                                xk7 xk7Var = oi5.f25484n;
                                xk7Var.getClass();
                                str5.getClass();
                                Matcher matcher = xk7Var.f40522i.matcher(str5);
                                matcher.getClass();
                                ni5 ni5Var = new ni5();
                                int i = 0;
                                for (b15 b15VarM12276k = xo4.m12276k(matcher, 0, str5); b15VarM12276k != null; b15VarM12276k = b15VarM12276k.m824c()) {
                                    y05 y05VarM35c = b15VarM12276k.f1952c.m35c(1);
                                    y05VarM35c.getClass();
                                    ni5Var.f23881b.add(y05VarM35c.f41106a);
                                    if (b15VarM12276k.m823b().f28185i > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, b15VarM12276k.m823b().f28185i));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = b15VarM12276k.m823b().f28186j + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                ni5Var.f23880a = oi5.m8035h(sb.toString());
                                linkedHashMap.put(str4, ni5Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = oi5Var.f25489a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        oi5.m8033a(fragment, arrayList2, sb2);
                        return new ox5(arrayList2, sb2.toString());
                    case 4:
                        ox5 ox5Var = (ox5) oi5Var.f25496h.getValue();
                        return (ox5Var == null || (list = (List) ox5Var.f26456i) == null) ? new ArrayList() : list;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ox5 ox5Var2 = (ox5) oi5Var.f25496h.getValue();
                        if (ox5Var2 != null) {
                            return (String) ox5Var2.f26457j;
                        }
                        return null;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        String str7 = (String) oi5Var.f25498j.getValue();
                        if (str7 != null) {
                            return new xk7(0, str7);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final byte b6 = 5;
        this.f25498j = o99.m7840K(hj4Var, new w73(this) { // from class: li5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ oi5 f19812j;

            {
                this.f19812j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                List list;
                byte b7 = b6;
                oi5 oi5Var = this.f19812j;
                switch (b7) {
                    case 0:
                        String str2 = oi5Var.f25491c;
                        if (str2 != null) {
                            return new xk7(0, str2);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(oi5.f25488r.m12222d(oi5Var.f25489a));
                    case 2:
                        String str3 = oi5Var.f25489a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) oi5Var.f25493e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    fr2.m3611j(tc5.m10170m("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) xb1.m12060k0(queryParameters);
                                if (str5 == null) {
                                    oi5Var.f25495g = true;
                                    str5 = str4;
                                }
                                xk7 xk7Var = oi5.f25484n;
                                xk7Var.getClass();
                                str5.getClass();
                                Matcher matcher = xk7Var.f40522i.matcher(str5);
                                matcher.getClass();
                                ni5 ni5Var = new ni5();
                                int i = 0;
                                for (b15 b15VarM12276k = xo4.m12276k(matcher, 0, str5); b15VarM12276k != null; b15VarM12276k = b15VarM12276k.m824c()) {
                                    y05 y05VarM35c = b15VarM12276k.f1952c.m35c(1);
                                    y05VarM35c.getClass();
                                    ni5Var.f23881b.add(y05VarM35c.f41106a);
                                    if (b15VarM12276k.m823b().f28185i > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, b15VarM12276k.m823b().f28185i));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = b15VarM12276k.m823b().f28186j + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                ni5Var.f23880a = oi5.m8035h(sb.toString());
                                linkedHashMap.put(str4, ni5Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = oi5Var.f25489a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        oi5.m8033a(fragment, arrayList2, sb2);
                        return new ox5(arrayList2, sb2.toString());
                    case 4:
                        ox5 ox5Var = (ox5) oi5Var.f25496h.getValue();
                        return (ox5Var == null || (list = (List) ox5Var.f26456i) == null) ? new ArrayList() : list;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ox5 ox5Var2 = (ox5) oi5Var.f25496h.getValue();
                        if (ox5Var2 != null) {
                            return (String) ox5Var2.f26457j;
                        }
                        return null;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        String str7 = (String) oi5Var.f25498j.getValue();
                        if (str7 != null) {
                            return new xk7(0, str7);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final byte b7 = 6;
        this.f25499k = new rp8(new w73(this) { // from class: li5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ oi5 f19812j;

            {
                this.f19812j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                List list;
                byte b8 = b7;
                oi5 oi5Var = this.f19812j;
                switch (b8) {
                    case 0:
                        String str2 = oi5Var.f25491c;
                        if (str2 != null) {
                            return new xk7(0, str2);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(oi5.f25488r.m12222d(oi5Var.f25489a));
                    case 2:
                        String str3 = oi5Var.f25489a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) oi5Var.f25493e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    fr2.m3611j(tc5.m10170m("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) xb1.m12060k0(queryParameters);
                                if (str5 == null) {
                                    oi5Var.f25495g = true;
                                    str5 = str4;
                                }
                                xk7 xk7Var = oi5.f25484n;
                                xk7Var.getClass();
                                str5.getClass();
                                Matcher matcher = xk7Var.f40522i.matcher(str5);
                                matcher.getClass();
                                ni5 ni5Var = new ni5();
                                int i = 0;
                                for (b15 b15VarM12276k = xo4.m12276k(matcher, 0, str5); b15VarM12276k != null; b15VarM12276k = b15VarM12276k.m824c()) {
                                    y05 y05VarM35c = b15VarM12276k.f1952c.m35c(1);
                                    y05VarM35c.getClass();
                                    ni5Var.f23881b.add(y05VarM35c.f41106a);
                                    if (b15VarM12276k.m823b().f28185i > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, b15VarM12276k.m823b().f28185i));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = b15VarM12276k.m823b().f28186j + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                ni5Var.f23880a = oi5.m8035h(sb.toString());
                                linkedHashMap.put(str4, ni5Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = oi5Var.f25489a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        oi5.m8033a(fragment, arrayList2, sb2);
                        return new ox5(arrayList2, sb2.toString());
                    case 4:
                        ox5 ox5Var = (ox5) oi5Var.f25496h.getValue();
                        return (ox5Var == null || (list = (List) ox5Var.f26456i) == null) ? new ArrayList() : list;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ox5 ox5Var2 = (ox5) oi5Var.f25496h.getValue();
                        if (ox5Var2 != null) {
                            return (String) ox5Var2.f26457j;
                        }
                        return null;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        String str7 = (String) oi5Var.f25498j.getValue();
                        if (str7 != null) {
                            return new xk7(0, str7);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final byte b8 = 7;
        new rp8(new w73(this) { // from class: li5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ oi5 f19812j;

            {
                this.f19812j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                List list;
                byte b9 = b8;
                oi5 oi5Var = this.f19812j;
                switch (b9) {
                    case 0:
                        String str2 = oi5Var.f25491c;
                        if (str2 != null) {
                            return new xk7(0, str2);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(oi5.f25488r.m12222d(oi5Var.f25489a));
                    case 2:
                        String str3 = oi5Var.f25489a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) oi5Var.f25493e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    fr2.m3611j(tc5.m10170m("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) xb1.m12060k0(queryParameters);
                                if (str5 == null) {
                                    oi5Var.f25495g = true;
                                    str5 = str4;
                                }
                                xk7 xk7Var = oi5.f25484n;
                                xk7Var.getClass();
                                str5.getClass();
                                Matcher matcher = xk7Var.f40522i.matcher(str5);
                                matcher.getClass();
                                ni5 ni5Var = new ni5();
                                int i = 0;
                                for (b15 b15VarM12276k = xo4.m12276k(matcher, 0, str5); b15VarM12276k != null; b15VarM12276k = b15VarM12276k.m824c()) {
                                    y05 y05VarM35c = b15VarM12276k.f1952c.m35c(1);
                                    y05VarM35c.getClass();
                                    ni5Var.f23881b.add(y05VarM35c.f41106a);
                                    if (b15VarM12276k.m823b().f28185i > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, b15VarM12276k.m823b().f28185i));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = b15VarM12276k.m823b().f28186j + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                ni5Var.f23880a = oi5.m8035h(sb.toString());
                                linkedHashMap.put(str4, ni5Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = oi5Var.f25489a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        oi5.m8033a(fragment, arrayList2, sb2);
                        return new ox5(arrayList2, sb2.toString());
                    case 4:
                        ox5 ox5Var = (ox5) oi5Var.f25496h.getValue();
                        return (ox5Var == null || (list = (List) ox5Var.f26456i) == null) ? new ArrayList() : list;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ox5 ox5Var2 = (ox5) oi5Var.f25496h.getValue();
                        if (ox5Var2 != null) {
                            return (String) ox5Var2.f26457j;
                        }
                        return null;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        String str7 = (String) oi5Var.f25498j.getValue();
                        if (str7 != null) {
                            return new xk7(0, str7);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        StringBuilder sb = new StringBuilder("^");
        if (!f25483m.m12219a(str)) {
            String strPattern = f25485o.f40522i.pattern();
            strPattern.getClass();
            sb.append(strPattern);
        }
        Pattern patternCompile = Pattern.compile("(\\?|#|$)");
        patternCompile.getClass();
        Matcher matcher = patternCompile.matcher(str);
        matcher.getClass();
        b15 b15VarM12276k = xo4.m12276k(matcher, 0, str);
        if (b15VarM12276k != null) {
            m8033a(str.substring(0, b15VarM12276k.m823b().f28185i), arrayList, sb);
            if (!f25486p.m12219a(sb) && !f25487q.m12219a(sb)) {
                z = true;
            }
            this.f25500l = z;
            sb.append("($|(\\?(.)*)|(#(.)*))");
        }
        this.f25491c = m8035h(sb.toString());
    }

    /* JADX INFO: renamed from: a */
    public static void m8033a(String str, ArrayList arrayList, StringBuilder sb) {
        xk7 xk7Var = f25484n;
        xk7Var.getClass();
        Matcher matcher = xk7Var.f40522i.matcher(str);
        matcher.getClass();
        int i = 0;
        for (b15 b15VarM12276k = xo4.m12276k(matcher, 0, str); b15VarM12276k != null; b15VarM12276k = b15VarM12276k.m824c()) {
            y05 y05VarM35c = b15VarM12276k.f1952c.m35c(1);
            y05VarM35c.getClass();
            arrayList.add(y05VarM35c.f41106a);
            if (b15VarM12276k.m823b().f28185i > i) {
                String strQuote = Pattern.quote(str.substring(i, b15VarM12276k.m823b().f28185i));
                strQuote.getClass();
                sb.append(strQuote);
            }
            String strPattern = f25487q.f40522i.pattern();
            strPattern.getClass();
            sb.append(strPattern);
            i = b15VarM12276k.m823b().f28186j + 1;
        }
        if (i < str.length()) {
            String strQuote2 = Pattern.quote(str.substring(i));
            strQuote2.getClass();
            sb.append(strQuote2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m8034g(Bundle bundle, String str, String str2, ai5 ai5Var) {
        if (ai5Var == null) {
            str.getClass();
            bundle.putString(str, str2);
        } else {
            jj5 jj5Var = ai5Var.f856a;
            jj5Var.getClass();
            str.getClass();
            jj5Var.mo4573e(bundle, str, jj5Var.mo4116d(str2));
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m8035h(String str) {
        if (nl8.m7641c0(str, "\\Q", false) && nl8.m7641c0(str, "\\E", false)) {
            return ul8.m10759W(str, ".*", "\\E.*\\Q");
        }
        return nl8.m7641c0(str, "\\.\\*", false) ? ul8.m10759W(str, "\\.\\*", ".*") : str;
    }

    /* JADX INFO: renamed from: b */
    public final int m8036b(Uri uri) {
        if (uri == null) {
            return 0;
        }
        List<String> pathSegments = uri.getPathSegments();
        Uri uri2 = Uri.parse(this.f25489a);
        uri2.getClass();
        return xb1.m12063n0(pathSegments, uri2.getPathSegments()).size();
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m8037c() {
        Collection collectionValues = ((Map) this.f25494f.getValue()).values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            xb1.m12045Y(arrayList, ((ni5) it.next()).f23881b);
        }
        return xb1.m12073x0(xb1.m12073x0(this.f25490b, arrayList), (List) this.f25497i.getValue());
    }

    /* JADX INFO: renamed from: d */
    public final Bundle m8038d(Uri uri, LinkedHashMap linkedHashMap) {
        b15 b15VarM12221c;
        b15 b15VarM12221c2;
        String strDecode;
        uri.getClass();
        xk7 xk7Var = (xk7) this.f25492d.getValue();
        if (xk7Var != null && (b15VarM12221c = xk7Var.m12221c(uri.toString())) != null) {
            Bundle bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
            if (m8039e(b15VarM12221c, bundleM2493l, linkedHashMap) && (!((Boolean) this.f25493e.getValue()).booleanValue() || m8040f(uri, bundleM2493l, linkedHashMap))) {
                String fragment = uri.getFragment();
                xk7 xk7Var2 = (xk7) this.f25499k.getValue();
                if (xk7Var2 != null && (b15VarM12221c2 = xk7Var2.m12221c(String.valueOf(fragment))) != null) {
                    List list = (List) this.f25497i.getValue();
                    ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                    int i = 0;
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            zl5.m13018R();
                            throw null;
                        }
                        String str = (String) obj;
                        y05 y05VarM35c = b15VarM12221c2.f1952c.m35c(i2);
                        if (y05VarM35c != null) {
                            strDecode = Uri.decode(y05VarM35c.f41106a);
                            strDecode.getClass();
                        } else {
                            strDecode = null;
                        }
                        if (strDecode == null) {
                            strDecode = "";
                        }
                        try {
                            m8034g(bundleM2493l, str, strDecode, (ai5) linkedHashMap.get(str));
                            arrayList.add(dc9.f5870a);
                            i = i2;
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                }
                if (s05.m9524w(linkedHashMap, new mi5(bundleM2493l, (byte) 0)).isEmpty()) {
                    return bundleM2493l;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m8039e(b15 b15Var, Bundle bundle, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = this.f25490b;
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            String strDecode = null;
            if (i < 0) {
                zl5.m13018R();
                throw null;
            }
            String str = (String) obj;
            y05 y05VarM35c = b15Var.f1952c.m35c(i3);
            if (y05VarM35c != null) {
                strDecode = Uri.decode(y05VarM35c.f41106a);
                strDecode.getClass();
            }
            if (strDecode == null) {
                strDecode = "";
            }
            try {
                m8034g(bundle, str, strDecode, (ai5) linkedHashMap.get(str));
                arrayList2.add(dc9.f5870a);
                i = i3;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof oi5)) {
            return false;
        }
        return this.f25489a.equals(((oi5) obj).f25489a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX INFO: renamed from: f */
    public final boolean m8040f(Uri uri, Bundle bundle, LinkedHashMap linkedHashMap) {
        b15 b15Var;
        Object objValueOf;
        boolean z;
        String query;
        oi5 oi5Var = this;
        for (Map.Entry entry : ((Map) oi5Var.f25494f.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            ni5 ni5Var = (ni5) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (oi5Var.f25495g && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = zl5.m13004D(query);
            }
            dc9 dc9Var = dc9.f5870a;
            boolean z2 = false;
            Bundle bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
            ArrayList arrayList = ni5Var.f23881b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                String str2 = (String) obj;
                ai5 ai5Var = (ai5) linkedHashMap.get(str2);
                jj5 jj5Var = ai5Var != null ? ai5Var.f856a : null;
                if ((jj5Var instanceof wb1) && !ai5Var.f858c) {
                    wb1 wb1Var = (wb1) jj5Var;
                    wb1Var.mo4573e(bundleM2493l, str2, wb1Var.mo5896g());
                }
            }
            for (String str3 : queryParameters) {
                String str4 = ni5Var.f23880a;
                if (str4 != null) {
                    Pattern patternCompile = Pattern.compile(str4);
                    patternCompile.getClass();
                    str3.getClass();
                    Matcher matcher = patternCompile.matcher(str3);
                    matcher.getClass();
                    if (matcher.matches()) {
                        b15Var = new b15(matcher, str3);
                    } else {
                        b15Var = null;
                    }
                } else {
                    b15Var = null;
                }
                if (b15Var == null) {
                    return z2;
                }
                ArrayList arrayList2 = ni5Var.f23881b;
                ArrayList arrayList3 = new ArrayList(yb1.m12566V(arrayList2, 10));
                int size2 = arrayList2.size();
                boolean z3 = z2;
                int i2 = z3 ? 1 : 0;
                ?? r14 = z3;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    int i3 = r14 + 1;
                    if (r14 < 0) {
                        zl5.m13018R();
                        throw null;
                    }
                    String str5 = (String) obj2;
                    y05 y05VarM35c = b15Var.f1952c.m35c(i3);
                    String str6 = y05VarM35c != null ? y05VarM35c.f41106a : null;
                    if (str6 == null) {
                        str6 = "";
                    }
                    ai5 ai5Var2 = (ai5) linkedHashMap.get(str5);
                    try {
                        str5.getClass();
                        if (bundleM2493l.containsKey(str5)) {
                            if (bundleM2493l.containsKey(str5)) {
                                if (ai5Var2 != null) {
                                    jj5 jj5Var2 = ai5Var2.f856a;
                                    Object objMo4572a = jj5Var2.mo4572a(str5, bundleM2493l);
                                    if (!bundleM2493l.containsKey(str5)) {
                                        throw new IllegalArgumentException("There is no previous value in this savedState.");
                                    }
                                    jj5Var2.mo4573e(bundleM2493l, str5, jj5Var2.mo5432c(objMo4572a, str6));
                                    objValueOf = dc9Var;
                                }
                                z = false;
                            } else {
                                z = true;
                            }
                            objValueOf = Boolean.valueOf(z);
                        } else {
                            m8034g(bundleM2493l, str5, str6, ai5Var2);
                            objValueOf = dc9Var;
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                    arrayList3.add(objValueOf);
                    linkedHashMap = linkedHashMap;
                    r14 = i3;
                    z2 = false;
                }
                linkedHashMap = linkedHashMap;
            }
            bundle.putAll(bundleM2493l);
            oi5Var = this;
        }
        return true;
    }

    public final int hashCode() {
        return this.f25489a.hashCode() * 961;
    }
}
