package p000;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import com.google.firebase.messaging.FirebaseMessaging;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutionException;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y95 {

    /* JADX INFO: renamed from: a */
    public static pr3 f41549a;

    /* JADX INFO: renamed from: b */
    public static pr3 f41550b;

    /* JADX INFO: renamed from: A */
    public static final pr3 m12505A() {
        pr3 pr3Var = f41550b;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(15.5f, 14.0f);
        vk1Var.m11048B(-0.79f);
        vk1Var.m11050D(-0.28f, -0.27f);
        vk1Var.m11065x(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f);
        vk1Var.m11065x(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
        vk1Var.m11055I(3.0f, 5.91f, 3.0f, 9.5f);
        vk1Var.m11055I(5.91f, 16.0f, 9.5f, 16.0f);
        vk1Var.m11066y(1.61f, 0.0f, 3.09f, -0.59f, 4.23f, -1.57f);
        vk1Var.m11050D(0.27f, 0.28f);
        vk1Var.m11061O(0.79f);
        vk1Var.m11050D(5.0f, 4.99f);
        vk1Var.m11049C(20.49f, 19.0f);
        vk1Var.m11050D(-4.99f, -5.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(9.5f, 14.0f);
        vk1Var.m11065x(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
        vk1Var.m11055I(7.01f, 5.0f, 9.5f, 5.0f);
        vk1Var.m11055I(14.0f, 7.01f, 14.0f, 9.5f);
        vk1Var.m11055I(11.99f, 14.0f, 9.5f, 14.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f41550b = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m12506B(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* JADX INFO: renamed from: C */
    public static final boolean m12507C(uk5 uk5Var) {
        uk5Var.getClass();
        if (m12508E(uk5Var)) {
            return true;
        }
        if (uk5Var instanceof pk5) {
            pk5 pk5Var = (pk5) uk5Var;
            if (pk5Var.f27406i == 404 && (z14.m12812k(pk5Var.f27409l, "WAVE_NOT_FOUND") || nl8.m7641c0(pk5Var.f27407j, "WAVE_NOT_FOUND", false))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    public static final boolean m12508E(uk5 uk5Var) {
        uk5Var.getClass();
        if (uk5Var instanceof pk5) {
            pk5 pk5Var = (pk5) uk5Var;
            if (pk5Var.f27406i == 409 && (z14.m12812k(pk5Var.f27409l, "WAVE_SETTINGS_CHANGED") || nl8.m7641c0(pk5Var.f27407j, "WAVE_SETTINGS_CHANGED", false))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    public static final boolean m12509F(uk5 uk5Var) {
        uk5Var.getClass();
        if (uk5Var instanceof pk5) {
            pk5 pk5Var = (pk5) uk5Var;
            if (pk5Var.f27406i == 400 && (z14.m12812k(pk5Var.f27409l, "WAVE_SOURCE_EXPIRED") || nl8.m7641c0(pk5Var.f27407j, "WAVE_SOURCE_EXPIRED", false))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
    
        r13 = r4.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0080, code lost:
    
        if (r1 < 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0082, code lost:
    
        if (r1 >= r13) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008c, code lost:
    
        if (r4.size() != r5.size()) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009e, code lost:
    
        if (p000.xb1.m12046Y0(r4).equals(p000.xb1.m12046Y0(p000.zl5.m13045x(r5))) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a4, code lost:
    
        if (r5.isEmpty() != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a6, code lost:
    
        r13 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ae, code lost:
    
        if (r13.hasNext() == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00be, code lost:
    
        if (p000.nl8.m7654p0(((p000.o26) r13.next()).f24733a.f15651a) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c3, code lost:
    
        if (r12.f29821q == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c9, code lost:
    
        if (r1 != p000.zl5.m13046y(r4)) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d3, code lost:
    
        if (p000.z14.m12812k(r12.f29820p, "One") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d5, code lost:
    
        if (r2 != false) goto L58;
     */
    /* JADX INFO: renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean m12510G(p000.r26 r12, long r13) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.y95.m12510G(r26, long):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0194  */
    /* JADX WARN: Code duplicated, block: B:103:0x019d  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:129:0x0170 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0154 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x018a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d9 A[PHI: r6
  0x00d9: PHI (r6v25 java.lang.String) = (r6v24 java.lang.String), (r6v37 java.lang.String) binds: [B:40:0x00c3, B:43:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:58:0x0100  */
    /* JADX WARN: Code duplicated, block: B:61:0x010a  */
    /* JADX WARN: Code duplicated, block: B:62:0x010c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0120  */
    /* JADX WARN: Code duplicated, block: B:70:0x0123  */
    /* JADX WARN: Code duplicated, block: B:73:0x012d  */
    /* JADX WARN: Code duplicated, block: B:74:0x012f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0138  */
    /* JADX WARN: Code duplicated, block: B:78:0x013b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0145  */
    /* JADX WARN: Code duplicated, block: B:82:0x0148  */
    /* JADX WARN: Code duplicated, block: B:89:0x0163  */
    /* JADX WARN: Code duplicated, block: B:95:0x017b  */
    /* JADX INFO: renamed from: H */
    public static void m12511H(Intent intent) {
        int iIntValue;
        int i;
        String string;
        aa5 aa5Var;
        String string2;
        byte b;
        String string3;
        String str;
        String string4;
        String str2;
        String string5;
        String str3;
        String string6;
        String str4;
        String string7;
        String str5;
        long j;
        long j2;
        iv2 iv2VarM5315b;
        bw2 bw2Var;
        String str6;
        String str7;
        String[] strArrSplit;
        String str8;
        if (m12519P(intent)) {
            m12512I("_nr", intent.getExtras());
        }
        int i2 = 0;
        if ((intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction())) ? false : m12545w()) {
            i89 i89Var = (i89) FirebaseMessaging.f4841m.get();
            if (i89Var == null) {
                Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
                return;
            }
            ca5 ca5Var = null;
            str = null;
            String str9 = null;
            if (intent != null) {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = Bundle.EMPTY;
                }
                Object obj = extras.get("google.ttl");
                if (obj instanceof Integer) {
                    iIntValue = ((Integer) obj).intValue();
                } else {
                    if (obj instanceof String) {
                        try {
                            iIntValue = Integer.parseInt((String) obj);
                        } catch (NumberFormatException unused) {
                            Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
                            i = 0;
                        }
                    }
                    i = 0;
                    string = extras.getString("google.to");
                    if (TextUtils.isEmpty(string)) {
                        try {
                            iv2 iv2VarM5315b2 = iv2.m5315b();
                            Object obj2 = tv2.f34721l;
                            iv2VarM5315b2.m5318a();
                            string = (String) du4.m2550j(((tv2) iv2VarM5315b2.f15256d.mo2304a(uv2.class)).m10414c());
                        } catch (InterruptedException | ExecutionException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    String str10 = string;
                    iv2 iv2VarM5315b3 = iv2.m5315b();
                    iv2VarM5315b3.m5318a();
                    String packageName = iv2VarM5315b3.f15253a.getPackageName();
                    if (x45.m11815k(extras)) {
                        aa5Var = aa5.f426k;
                    } else {
                        aa5Var = aa5.f425j;
                    }
                    aa5 aa5Var2 = aa5Var;
                    string2 = extras.getString("google.delivered_priority");
                    if (string2 != null) {
                        if ("high".equals(string2)) {
                            b = 1;
                        } else if ("normal".equals(string2)) {
                            b = 2;
                        } else {
                            b = 0;
                        }
                    } else if ("1".equals(extras.getString("google.priority_reduced"))) {
                        b = 2;
                    } else {
                        string2 = extras.getString("google.priority");
                        if ("high".equals(string2)) {
                            b = 1;
                        } else if ("normal".equals(string2)) {
                            b = 2;
                        } else {
                            b = 0;
                        }
                    }
                    if (b == 2) {
                        i2 = 5;
                    } else if (b == 1) {
                        i2 = 10;
                    }
                    int i3 = i2;
                    string3 = extras.getString("google.message_id");
                    if (string3 == null) {
                        string3 = extras.getString("message_id");
                    }
                    if (string3 != null) {
                        str = string3;
                    } else {
                        str = "";
                    }
                    string4 = extras.getString("from");
                    if (string4 != null && string4.startsWith("/topics/")) {
                        str9 = string4;
                    }
                    if (str9 != null) {
                        str2 = str9;
                    } else {
                        str2 = "";
                    }
                    string5 = extras.getString("collapse_key");
                    if (string5 != null) {
                        str3 = string5;
                    } else {
                        str3 = "";
                    }
                    string6 = extras.getString("google.c.a.m_l");
                    if (string6 != null) {
                        str4 = string6;
                    } else {
                        str4 = "";
                    }
                    string7 = extras.getString("google.c.a.c_l");
                    if (string7 != null) {
                        str5 = string7;
                    } else {
                        str5 = "";
                    }
                    if (extras.containsKey("google.c.sender.id")) {
                        try {
                            j = Long.parseLong(extras.getString("google.c.sender.id"));
                        } catch (NumberFormatException e2) {
                            Log.w("FirebaseMessaging", "error parsing project number", e2);
                            iv2VarM5315b = iv2.m5315b();
                            bw2Var = iv2VarM5315b.f15255c;
                            iv2VarM5315b.m5318a();
                            str6 = bw2Var.f3334e;
                            if (str6 != null) {
                                try {
                                    j = Long.parseLong(str6);
                                } catch (NumberFormatException e3) {
                                    Log.w("FirebaseMessaging", "error parsing sender ID", e3);
                                    iv2VarM5315b.m5318a();
                                    str7 = bw2Var.f3331b;
                                    if (str7.startsWith("1:")) {
                                        strArrSplit = str7.split(":");
                                        if (strArrSplit.length >= 2) {
                                            str8 = strArrSplit[1];
                                            if (str8.isEmpty()) {
                                                j = 0;
                                            } else {
                                                try {
                                                    j = Long.parseLong(str8);
                                                } catch (NumberFormatException e4) {
                                                    Log.w("FirebaseMessaging", "error parsing app ID", e4);
                                                    j = 0;
                                                }
                                            }
                                        } else {
                                            j = 0;
                                        }
                                    } else {
                                        try {
                                            j = Long.parseLong(str7);
                                        } catch (NumberFormatException e5) {
                                            Log.w("FirebaseMessaging", "error parsing app ID", e5);
                                            j = 0;
                                        }
                                    }
                                }
                            } else {
                                iv2VarM5315b.m5318a();
                                str7 = bw2Var.f3331b;
                                if (str7.startsWith("1:")) {
                                    j = Long.parseLong(str7);
                                } else {
                                    strArrSplit = str7.split(":");
                                    if (strArrSplit.length >= 2) {
                                        str8 = strArrSplit[1];
                                        if (str8.isEmpty()) {
                                            j = Long.parseLong(str8);
                                        } else {
                                            j = 0;
                                        }
                                    } else {
                                        j = 0;
                                    }
                                }
                            }
                        }
                    } else {
                        iv2VarM5315b = iv2.m5315b();
                        bw2Var = iv2VarM5315b.f15255c;
                        iv2VarM5315b.m5318a();
                        str6 = bw2Var.f3334e;
                        if (str6 != null) {
                            j = Long.parseLong(str6);
                        } else {
                            iv2VarM5315b.m5318a();
                            str7 = bw2Var.f3331b;
                            if (str7.startsWith("1:")) {
                                j = Long.parseLong(str7);
                            } else {
                                strArrSplit = str7.split(":");
                                if (strArrSplit.length >= 2) {
                                    str8 = strArrSplit[1];
                                    if (str8.isEmpty()) {
                                        j = Long.parseLong(str8);
                                    } else {
                                        j = 0;
                                    }
                                } else {
                                    j = 0;
                                }
                            }
                        }
                    }
                    if (j > 0) {
                        j2 = j;
                    } else {
                        j2 = 0;
                    }
                    ca5Var = new ca5(j2, str, str10, aa5Var2, packageName, str3, i3, i, str2, str4, str5);
                }
                i = iIntValue;
                string = extras.getString("google.to");
                if (TextUtils.isEmpty(string)) {
                    iv2 iv2VarM5315b4 = iv2.m5315b();
                    Object obj3 = tv2.f34721l;
                    iv2VarM5315b4.m5318a();
                    string = (String) du4.m2550j(((tv2) iv2VarM5315b4.f15256d.mo2304a(uv2.class)).m10414c());
                }
                String str11 = string;
                iv2 iv2VarM5315b5 = iv2.m5315b();
                iv2VarM5315b5.m5318a();
                String packageName2 = iv2VarM5315b5.f15253a.getPackageName();
                if (x45.m11815k(extras)) {
                    aa5Var = aa5.f426k;
                } else {
                    aa5Var = aa5.f425j;
                }
                aa5 aa5Var3 = aa5Var;
                string2 = extras.getString("google.delivered_priority");
                if (string2 != null) {
                    if ("high".equals(string2)) {
                        b = 1;
                    } else if ("normal".equals(string2)) {
                        b = 2;
                    } else {
                        b = 0;
                    }
                } else if ("1".equals(extras.getString("google.priority_reduced"))) {
                    string2 = extras.getString("google.priority");
                    if ("high".equals(string2)) {
                        b = 1;
                    } else if ("normal".equals(string2)) {
                        b = 2;
                    } else {
                        b = 0;
                    }
                } else {
                    b = 2;
                }
                if (b == 2) {
                    i2 = 5;
                } else if (b == 1) {
                    i2 = 10;
                }
                int i4 = i2;
                string3 = extras.getString("google.message_id");
                if (string3 == null) {
                    string3 = extras.getString("message_id");
                }
                if (string3 != null) {
                    str = string3;
                } else {
                    str = "";
                }
                string4 = extras.getString("from");
                if (string4 != null) {
                    str9 = string4;
                }
                if (str9 != null) {
                    str2 = str9;
                } else {
                    str2 = "";
                }
                string5 = extras.getString("collapse_key");
                if (string5 != null) {
                    str3 = string5;
                } else {
                    str3 = "";
                }
                string6 = extras.getString("google.c.a.m_l");
                if (string6 != null) {
                    str4 = string6;
                } else {
                    str4 = "";
                }
                string7 = extras.getString("google.c.a.c_l");
                if (string7 != null) {
                    str5 = string7;
                } else {
                    str5 = "";
                }
                if (extras.containsKey("google.c.sender.id")) {
                    j = Long.parseLong(extras.getString("google.c.sender.id"));
                } else {
                    iv2VarM5315b = iv2.m5315b();
                    bw2Var = iv2VarM5315b.f15255c;
                    iv2VarM5315b.m5318a();
                    str6 = bw2Var.f3334e;
                    if (str6 != null) {
                        j = Long.parseLong(str6);
                    } else {
                        iv2VarM5315b.m5318a();
                        str7 = bw2Var.f3331b;
                        if (str7.startsWith("1:")) {
                            j = Long.parseLong(str7);
                        } else {
                            strArrSplit = str7.split(":");
                            if (strArrSplit.length >= 2) {
                                str8 = strArrSplit[1];
                                if (str8.isEmpty()) {
                                    j = Long.parseLong(str8);
                                } else {
                                    j = 0;
                                }
                            } else {
                                j = 0;
                            }
                        }
                    }
                }
                if (j > 0) {
                    j2 = j;
                } else {
                    j2 = 0;
                }
                ca5Var = new ca5(j2, str, str11, aa5Var3, packageName2, str3, i4, i, str2, str4, str5);
            }
            if (ca5Var != null) {
                try {
                    ag0 ag0Var = new ag0(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)));
                    ho2 ho2Var = new ho2("proto");
                    b85 b85Var = new b85((byte) 7);
                    j89 j89Var = (j89) i89Var;
                    Set set = j89Var.f15906a;
                    if (!set.contains(ho2Var)) {
                        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", ho2Var, set));
                    }
                    new j05(j89Var.f15907b, ho2Var, b85Var, j89Var.f15908c).m5397B(new if0(new da5(ca5Var), ag0Var));
                } catch (RuntimeException e6) {
                    Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e6);
                }
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public static void m12512I(String str, Bundle bundle) {
        try {
            iv2.m5315b();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException e) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e);
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException e2) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e2);
                }
            }
            String str2 = x45.m11815k(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            iv2 iv2VarM5315b = iv2.m5315b();
            iv2VarM5315b.m5318a();
            if (iv2VarM5315b.f15256d.mo2304a(InterfaceC0057bg.class) == null) {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            } else {
                px7.m8567c();
            }
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    /* JADX INFO: renamed from: J */
    public static final lh6 m12513J(sa6 sa6Var) {
        sa6Var.getClass();
        j39 j39VarM9709c = sa6Var.m9709c();
        if (j39VarM9709c != null) {
            if (!sa6Var.f32010d || nl8.m7654p0(j39VarM9709c.f15651a)) {
                j39VarM9709c = null;
            }
            if (j39VarM9709c != null) {
                return new lh6(j39VarM9709c.f15651a, j39VarM9709c.f15652b);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: K */
    public static final r26 m12514K(r26 r26Var, hb6 hb6Var) {
        Object next;
        r26Var.getClass();
        int i = r26Var.f29816l;
        List list = r26Var.f29815k;
        List list2 = r26Var.f29814j;
        hb6Var.getClass();
        ArrayList arrayList = hb6Var.f12495b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        boolean z = false;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            j39 j39Var = (j39) obj;
            String lowerCase = j39Var.f15652b.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            linkedHashSet.add(new ox5(lowerCase, j39Var.f15651a));
        }
        s04 s04VarM13045x = zl5.m13045x(list2);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = s04VarM13045x.iterator();
        while (((r04) it).f29677k) {
            Object next2 = ((l04) it).next();
            o26 o26Var = (o26) list2.get(((Number) next2).intValue());
            C0563p5 c0563p5 = o26Var.f24735c;
            j39 j39Var2 = o26Var.f24733a;
            String str = o26Var.f24737e;
            if (z14.m12812k(c0563p5.f26820b, hb6Var.f12496c) && (z14.m12812k(str, hb6Var.f12497d) || (str == null && z14.m12812k(o26Var.f24734b, hb6Var.f12494a)))) {
                String lowerCase2 = j39Var2.f15652b.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                if (linkedHashSet.contains(new ox5(lowerCase2, j39Var2.f15651a))) {
                }
            }
            arrayList2.add(next2);
        }
        if (arrayList2.size() == list2.size()) {
            return r26Var;
        }
        jx3 jx3VarM12048Z0 = xb1.m12048Z0(arrayList2);
        int iM9521t = s05.m9521t(yb1.m12566V(jx3VarM12048Z0, 10));
        if (iM9521t < 16) {
            iM9521t = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t);
        Iterator it2 = jx3VarM12048Z0.iterator();
        while (true) {
            ke2 ke2Var = (ke2) it2;
            if (!ke2Var.f17718j.hasNext()) {
                break;
            }
            ix3 ix3Var = (ix3) ke2Var.next();
            linkedHashMap.put(ix3Var.f15338b, Integer.valueOf(ix3Var.f15337a));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (linkedHashMap.containsKey(Integer.valueOf(((Number) obj2).intValue()))) {
                arrayList3.add(obj2);
            }
        }
        int iIntValue = ((Number) list.get(i)).intValue();
        Iterator it3 = xb1.m12053d0(list, i).iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (!linkedHashMap.containsKey(Integer.valueOf(((Number) next).intValue())));
        Integer num = (Integer) next;
        Integer num2 = num == null ? (Integer) xb1.m12068s0(arrayList3) : num;
        ArrayList arrayList4 = new ArrayList(yb1.m12566V(arrayList2, 10));
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            arrayList4.add((o26) list2.get(((Number) obj3).intValue()));
        }
        ArrayList arrayList5 = new ArrayList(yb1.m12566V(arrayList3, 10));
        int size3 = arrayList3.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj4 = arrayList3.get(i4);
            i4++;
            arrayList5.add(Integer.valueOf(((Number) s05.m9516o(Integer.valueOf(((Number) obj4).intValue()), linkedHashMap)).intValue()));
        }
        int iIndexOf = arrayList3.indexOf(num2);
        long j = 0;
        long j2 = (num2 == null || num2.intValue() != iIntValue) ? 0L : r26Var.f29817m;
        if (num2 != null && num2.intValue() == iIntValue) {
            j = r26Var.f29818n;
        }
        long j3 = j;
        if (num2 != null && num2.intValue() == iIntValue) {
            z = r26Var.f29821q;
        } else if (num == null) {
            z = true;
        }
        return r26.m9143a(r26Var, null, null, null, null, null, null, 0L, null, false, arrayList4, arrayList5, iIndexOf, j2, j3, false, null, z, null, 180735);
    }

    /* JADX INFO: renamed from: L */
    public static final ef5 m12515L(l86 l86Var, k93 k93Var, int i) {
        l86Var.getClass();
        se7 se7Var = l86Var.f19399y;
        boolean z = (((i & 14) ^ 6) > 4 && k93Var.m6070f(l86Var)) || (i & 6) == 4;
        Object objM6051Q = k93Var.m6051Q();
        if (z || objM6051Q == ti1.f33974a) {
            objM6051Q = iz1.m5373w(new z90(se7Var, (byte) 16));
            k93Var.m6083l0(objM6051Q);
        }
        return fy5.m3830s((ex2) objM6051Q, m12513J((sa6) se7Var.f32186i.getValue()), k93Var, 0);
    }

    /* JADX INFO: renamed from: M */
    public static final m83 m12516M(k93 k93Var) {
        Context context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
        boolean zM6070f = k93Var.m6070f(context);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            objM6051Q = new e84(context, (byte) 2);
            k93Var.m6083l0(objM6051Q);
        }
        return (m83) objM6051Q;
    }

    /* JADX INFO: renamed from: N */
    public static final ex6 m12517N(Long l, k93 k93Var) {
        boolean zM6070f = k93Var.m6070f(l);
        Object objM6051Q = k93Var.m6051Q();
        Object obj = ti1.f33974a;
        if (zM6070f || objM6051Q == obj) {
            objM6051Q = i15.m4847q(l != null ? s05.m9486A(Long.valueOf(l.longValue()), false, 0L, 6) : null);
            k93Var.m6083l0(objM6051Q);
        }
        ef5 ef5Var = (ef5) objM6051Q;
        boolean zM6070f2 = k93Var.m6070f(ef5Var) | k93Var.m6070f(l);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6070f2 || objM6051Q2 == obj) {
            objM6051Q2 = new xw7(l, ef5Var, (byte) 8);
            k93Var.m6083l0(objM6051Q2);
        }
        fy5.m3817f(l, null, (y73) objM6051Q2, k93Var, 0);
        boolean zM6070f3 = k93Var.m6070f(l) | k93Var.m6070f(ef5Var);
        Object objM6051Q3 = k93Var.m6051Q();
        if (zM6070f3 || objM6051Q3 == obj) {
            objM6051Q3 = new m98(l, ef5Var, null, (byte) 5);
            k93Var.m6083l0(objM6051Q3);
        }
        ni0.m7556k((m83) objM6051Q3, k93Var, l);
        return (ex6) ef5Var.getValue();
    }

    /* JADX INFO: renamed from: O */
    public static ob5 m12518O(ob5 ob5Var, float f, mt7 mt7Var) {
        boolean z = gb2.m3990b(f, 0.0f) > 0;
        long j = hd3.f12566a;
        return (gb2.m3990b(f, 0.0f) > 0 || z) ? ob5Var.mo6714D(new h78(f, mt7Var, z, j, j)) : ob5Var;
    }

    /* JADX INFO: renamed from: P */
    public static boolean m12519P(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }

    /* JADX INFO: renamed from: R */
    public static final nq9 m12520R(e44 e44Var, g48 g48Var) {
        g48Var.getClass();
        yy4 yy4VarMo536e = g48Var.mo536e();
        if (yy4VarMo536e instanceof xt6) {
            return nq9.POLY_OBJ;
        }
        boolean zM12812k = z14.m12812k(yy4VarMo536e, wl8.f38940e);
        nq9 nq9Var = nq9.LIST;
        if (zM12812k) {
            return nq9Var;
        }
        if (!z14.m12812k(yy4VarMo536e, wl8.f38941f)) {
            return nq9.OBJ;
        }
        g48 g48VarM12543u = m12543u(g48Var.mo537j(0), e44Var.f7102b);
        yy4 yy4VarMo536e2 = g48VarM12543u.mo536e();
        if ((yy4VarMo536e2 instanceof p37) || z14.m12812k(yy4VarMo536e2, k48.f17304d)) {
            return nq9.MAP;
        }
        if (e44Var.f7101a.f20835d) {
            return nq9Var;
        }
        throw z14.m12809g(g48VarM12543u);
    }

    /* JADX INFO: renamed from: S */
    public static final m77 m12521S(C0561p3 c0561p3) {
        String str = c0561p3.f26708c;
        String str2 = c0561p3.f26706a;
        String str3 = c0561p3.f26707b;
        String str4 = c0561p3.f26709d;
        String str5 = c0561p3.f26716k;
        String str6 = c0561p3.f26722q;
        long j = c0561p3.f26715j;
        return new m77(str, str2, str3, str4, str5, str6, null, null, null, true, false, j > c04.f3512a.mo6876m().m12c(), c0561p3.f26727v, null, Long.valueOf(j), 8192);
    }

    /* JADX INFO: renamed from: T */
    public static final r26 m12522T(r26 r26Var, hb6 hb6Var) {
        String str;
        long j;
        boolean z;
        long j2;
        r26Var.getClass();
        int i = r26Var.f29816l;
        boolean z2 = r26Var.f29821q;
        List list = r26Var.f29815k;
        List<o26> list2 = r26Var.f29814j;
        String str2 = hb6Var.f12496c;
        String str3 = hb6Var.f12497d;
        f26 f26Var = new f26(str2, str3);
        List list3 = r26Var.f29822r;
        if (list3.contains(f26Var)) {
            return r26Var;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (o26 o26Var : list2) {
            String lowerCase = o26Var.f24733a.f15652b.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            linkedHashSet.add(new ox5(lowerCase, o26Var.f24733a.f15651a));
        }
        ArrayList arrayList = hb6Var.f12495b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            boolean z3 = z2;
            j39 j39Var = (j39) obj;
            String str4 = str3;
            ArrayList arrayList3 = arrayList;
            String lowerCase2 = j39Var.f15652b.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            if (linkedHashSet.add(new ox5(lowerCase2, j39Var.f15651a))) {
                arrayList2.add(obj);
            }
            z2 = z3;
            str3 = str4;
            arrayList = arrayList3;
        }
        boolean z4 = z2;
        String str5 = str3;
        ArrayList arrayList4 = new ArrayList(yb1.m12566V(arrayList2, 10));
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            j39 j39Var2 = (j39) obj2;
            ri7 ri7Var = (ri7) hb6Var.f12499f.get(j39Var2.f15651a);
            int i4 = size2;
            arrayList4.add(new o26(j39Var2, hb6Var.f12494a, new C0563p5(EnumC0309i9.f14080l, str2), ri7Var != null ? ri7Var.f30601a : null, hb6Var.f12497d, ri7Var != null ? Integer.valueOf(ri7Var.f30602b) : null));
            size2 = i4;
        }
        List listM12040T0 = xb1.m12040T0(nv4.m7740D(list2.size(), arrayList4.size() + list2.size()));
        if (r26Var.f29819o) {
            listM12040T0 = xb1.m12043W0(listM12040T0);
            Collections.shuffle(listM12040T0);
        }
        ArrayList arrayListM12073x0 = xb1.m12073x0(list, listM12040T0);
        boolean z5 = true;
        boolean z6 = z4 && i == list.size() - 1 && !arrayList4.isEmpty();
        String str6 = hb6Var.f12496c;
        long j3 = hb6Var.f12500g;
        String str7 = hb6Var.f12498e;
        if (str7 == null) {
            str = str5;
        } else {
            z5 = false;
            str = str7;
        }
        ArrayList arrayListM12073x1 = xb1.m12073x0(list2, arrayList4);
        ArrayList arrayListM12074y0 = xb1.m12074y0(list3, f26Var);
        if (z6) {
            i++;
            j = 0;
            j2 = 0;
            z = false;
        } else {
            j = r26Var.f29817m;
            z = z4;
            j2 = r26Var.f29818n;
        }
        return r26.m9143a(r26Var, null, null, null, null, str6, Long.valueOf(j3), 0L, str, z5, arrayListM12073x1, arrayListM12073x0, i, j, j2, false, null, z, arrayListM12074y0, 49231);
    }

    /* JADX INFO: renamed from: a */
    public static final void m12523a(ls5 ls5Var, boolean z, w73 w73Var, k93 k93Var, int i) {
        String lowerCase;
        ox5 ox5Var;
        boolean z2;
        dc4 dc4Var;
        ls5 ls5Var2 = ls5Var;
        k93 k93Var2 = k93Var;
        w73Var.getClass();
        k93Var2.m6067d0(1468561417);
        int i2 = i | (k93Var2.m6070f(ls5Var2) ? 4 : 2) | (k93Var2.m6072g(z) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128);
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new ee5();
                k93Var2.m6083l0(objM6051Q);
            }
            ee5 ee5Var = (ee5) objM6051Q;
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(z ? 0.88f : 1.0f, x11.m11775L(0.5f, 200.0f, null, 4), "scale", k93Var2, 3120, 20);
            jg8 jg8VarM8872a = AbstractC0622qr.m8872a(z ? 3.0f : 0.0f, x11.m11780Q(200, 0, null, 6), "border", k93Var, 432, 8);
            jg8 jg8VarM12565a = ya8.m12565a(z ? bc1.f2451e : bc1.f2454h, x11.m11780Q(200, 0, null, 6), "borderColor", k93Var, 432, 8);
            jg8 jg8VarM8873b2 = AbstractC0622qr.m8873b(z ? 0.4f : 0.0f, x11.m11780Q(200, 0, null, 6), "overlay", k93Var, 3120, 20);
            jg8 jg8VarM8873b3 = AbstractC0622qr.m8873b(z ? 1.0f : 0.0f, x11.m11775L(0.5f, 200.0f, null, 4), "checkmarkScale", k93Var, 3120, 20);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM2497p = ds7.m2497p(ob8.m7962f(lb5Var, 1.0f), ee5Var, null, false, null, w73Var, 28);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2497p);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z3 = k93Var.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z3) {
                k93Var.m6080k(dc4Var2);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 90.0f);
            mx0 mx0Var = fv7.f10109n;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7970n);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var2);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            String str = ls5Var2.f20330c;
            String str2 = ls5Var2.f20329b;
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            float fFloatValue = ((Number) jg8VarM8873b.getValue()).floatValue();
            ob5 ob5VarM1404r = bz4.m1404r(ob5VarM7960d, fFloatValue, fFloatValue);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM2814h = e72.m2814h(ob5VarM1404r, mt7Var);
            long jM5801h = jo7.m5801h(4281084972L);
            nk3 nk3Var = e65.f7205r;
            l14.m6457d(str, str2, kg3.m6292o(C0863x8.m11969p(ob5VarM2814h, jM5801h, nk3Var), ((gb2) jg8VarM8872a.getValue()).f10801i, ((bc1) jg8VarM12565a.getValue()).f2457a, mt7Var), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12582912, 0, 8056);
            k93 k93Var3 = k93Var;
            ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
            float fFloatValue2 = ((Number) jg8VarM8873b.getValue()).floatValue();
            ob5 ob5VarM2814h2 = e72.m2814h(bz4.m1404r(ob5VarM7960d2, fFloatValue2, fFloatValue2), mt7Var);
            long j = bc1.f2448b;
            qz0.m9034a(C0863x8.m11969p(ob5VarM2814h2, bc1.m1005c(((Number) jg8VarM8873b2.getValue()).floatValue(), j), nk3Var), k93Var3, 0);
            if (((Number) jg8VarM8873b3.getValue()).floatValue() > 0.0f) {
                k93Var3.m6065c0(-932747637);
                pr3 pr3VarM8125e = AbstractC0021ak.f921J;
                if (pr3VarM8125e == null) {
                    or3 or3Var = new or3("Rounded.CheckCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i3 = hi9.f12865a;
                    te8 te8Var = new te8(j);
                    vk1 vk1VarM7216d = ml1.m7216d(12.0f, 2.0f);
                    vk1VarM7216d.m11065x(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                    vk1VarM7216d.m11056J(4.48f, 10.0f, 10.0f, 10.0f);
                    vk1VarM7216d.m11056J(10.0f, -4.48f, 10.0f, -10.0f);
                    vk1VarM7216d.m11055I(17.52f, 2.0f, 12.0f, 2.0f);
                    vk1VarM7216d.m11064w();
                    vk1VarM7216d.m11052F(9.29f, 16.29f);
                    vk1VarM7216d.m11049C(5.7f, 12.7f);
                    vk1VarM7216d.m11066y(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
                    vk1VarM7216d.m11066y(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
                    vk1VarM7216d.m11049C(10.0f, 14.17f);
                    vk1VarM7216d.m11050D(6.88f, -6.88f);
                    vk1VarM7216d.m11066y(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
                    vk1VarM7216d.m11066y(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
                    vk1VarM7216d.m11050D(-7.59f, 7.59f);
                    vk1VarM7216d.m11066y(-0.38f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
                    vk1VarM7216d.m11064w();
                    or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
                    pr3VarM8125e = or3Var.m8125e();
                    AbstractC0021ak.f921J = pr3VarM8125e;
                }
                pr3 pr3Var = pr3VarM8125e;
                String strM2880a = ec4.m2880a((dl8) ok8.f25798p0.getValue(), new Object[0], k93Var3);
                long j2 = bc1.f2451e;
                ob5 ob5VarM7970n2 = ob8.m7970n(lb5Var, 32.0f);
                float fFloatValue3 = ((Number) jg8VarM8873b3.getValue()).floatValue();
                lq3.m6935a(pr3Var, strM2880a, bz4.m1404r(ob5VarM7970n2, fFloatValue3, fFloatValue3), j2, k93Var, 3072, 0);
                k93Var3 = k93Var;
                k93Var3.m6090p(false);
            } else {
                k93Var3.m6065c0(-932416619);
                k93Var3.m6090p(false);
            }
            ls5Var2 = ls5Var;
            String str3 = ls5Var2.f20331d;
            if (str3 != null) {
                lowerCase = str3.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            } else {
                lowerCase = "";
            }
            String str4 = lowerCase;
            if (str4.equals("soundcloud")) {
                ox5Var = new ox5((ae2) ud2.f35476r.getValue(), new bc1(jo7.m5801h(4294923520L)));
            } else {
                ox5Var = str4.equals("spotify") ? new ox5((ae2) ud2.f35477s.getValue(), new bc1(jo7.m5801h(4280138068L))) : new ox5(null, null);
            }
            ae2 ae2Var = (ae2) ox5Var.f26456i;
            bc1 bc1Var = (bc1) ox5Var.f26457j;
            if (ae2Var == null || bc1Var == null) {
                z2 = true;
                k93Var3.m6065c0(-930983179);
                k93Var3.m6090p(false);
            } else {
                k93Var3.m6065c0(-931971087);
                ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(jo7.m5783F(uz0.f36301a.m10834b(lb5Var, fv7.f10113r), 2.0f, 2.0f), 24.0f), mt7Var), jo7.m5801h(4279374354L), nk3Var);
                s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                int iHashCode3 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l3 = k93Var3.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, ob5VarM11969p);
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    dc4Var = dc4Var2;
                    k93Var3.m6080k(dc4Var);
                } else {
                    dc4Var = dc4Var2;
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var3, s15VarM9036c2);
                tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var3, qh1Var3, k93Var3);
                tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P3);
                ob5 ob5VarM11969p2 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 20.0f), mt7Var), bc1Var.f2457a, nk3Var);
                s15 s15VarM9036c3 = qz0.m9036c(mx0Var, false);
                int iHashCode4 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l4 = k93Var3.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var3, ob5VarM11969p2);
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(dc4Var);
                } else {
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var3, s15VarM9036c3);
                tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var3, qh1Var3, k93Var3);
                tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P4);
                lq3.m6936b(hr3.m4698b(ae2Var, k93Var3, 0), str4, ob8.m7970n(lb5Var, 12.0f), bc1.f2451e, k93Var, 3464, 0);
                k93Var3 = k93Var;
                z2 = true;
                ov6.m8196x(k93Var3, true, true, false);
            }
            ov6.m8170A(k93Var3, z2, lb5Var, 12.0f, k93Var3);
            k93 k93Var4 = k93Var3;
            pw8.m8565b(ls5Var2.f20329b, ni0.m7531R(lb5Var, 4.0f, 0.0f, 2), jo7.m5801h(4291611852L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var3), 0L, null, new ir8(3), qu4.m8959o(16), 2, false, 2, 0, null, null, k93Var4, 25008, 25008, 238440);
            k93Var2 = k93Var4;
            k93Var2.m6090p(z2);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0827w9(ls5Var2, z, w73Var, i, (byte) 9);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m12524b(String str, ob5 ob5Var, k93 k93Var, int i) {
        k93Var.m6067d0(-1495186481);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (z || objM6051Q == obj) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            boolean z2 = i3 == 4;
            Object objM6051Q2 = k93Var.m6051Q();
            if (z2 || objM6051Q2 == obj) {
                objM6051Q2 = l14.m6454a(0.0f);
                k93Var.m6083l0(objM6051Q2);
            }
            C0585pr c0585pr = (C0585pr) objM6051Q2;
            Boolean bool = (Boolean) ef5Var.getValue();
            bool.booleanValue();
            boolean zM6070f = k93Var.m6070f(ef5Var) | k93Var.m6074h(c0585pr);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f || objM6051Q3 == obj) {
                objM6051Q3 = new zs5(c0585pr, ef5Var, null, (byte) 0);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7558l(bool, str, (m83) objM6051Q3, k93Var);
            boolean zM6074h = k93Var.m6074h(c0585pr);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h || objM6051Q4 == obj) {
                objM6051Q4 = new z63(c0585pr, (byte) 1);
                k93Var.m6083l0(objM6051Q4);
            }
            ob5 ob5VarM12788B = z14.m12788B(ob5Var, (y73) objM6051Q4);
            boolean zM6070f2 = k93Var.m6070f(ef5Var);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q5 == obj) {
                objM6051Q5 = new a53(ef5Var, (byte) 25);
                k93Var.m6083l0(objM6051Q5);
            }
            y73 y73Var = (y73) objM6051Q5;
            boolean zM6070f3 = k93Var.m6070f(ef5Var);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q6 == obj) {
                objM6051Q6 = new a53(ef5Var, (byte) 26);
                k93Var.m6083l0(objM6051Q6);
            }
            l14.m6457d(str, null, ob5VarM12788B, y73Var, (y73) objM6051Q6, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, i3 | 12582960, 0, 8008);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new vs5(str, ob5Var, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0140  */
    /* JADX WARN: Code duplicated, block: B:104:0x0150  */
    /* JADX WARN: Code duplicated, block: B:107:0x0191  */
    /* JADX WARN: Code duplicated, block: B:108:0x0195  */
    /* JADX WARN: Code duplicated, block: B:111:0x0238  */
    /* JADX WARN: Code duplicated, block: B:114:0x023d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0284  */
    /* JADX WARN: Code duplicated, block: B:119:0x0287  */
    /* JADX WARN: Code duplicated, block: B:122:0x029f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:126:0x0337  */
    /* JADX WARN: Code duplicated, block: B:128:0x033f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0357  */
    /* JADX WARN: Code duplicated, block: B:132:0x0395 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x0397  */
    /* JADX WARN: Code duplicated, block: B:135:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:138:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:141:0x040e  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0081  */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:46:0x0099  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00be  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00da  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:78:0x0108  */
    /* JADX WARN: Code duplicated, block: B:79:0x010a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0115  */
    /* JADX WARN: Code duplicated, block: B:85:0x0118  */
    /* JADX WARN: Code duplicated, block: B:86:0x011b  */
    /* JADX WARN: Code duplicated, block: B:88:0x011f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0122  */
    /* JADX WARN: Code duplicated, block: B:91:0x0126  */
    /* JADX WARN: Code duplicated, block: B:94:0x012c  */
    /* JADX WARN: Code duplicated, block: B:95:0x012f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0133  */
    /* JADX WARN: Code duplicated, block: B:98:0x0136  */
    /* JADX INFO: renamed from: c */
    public static final void m12525c(final String str, final String str2, final y73 y73Var, final String str3, String str4, bh1 bh1Var, String str5, long j, boolean z, boolean z2, final int i, k93 k93Var, final int i2, final int i3) {
        String str6;
        int i4;
        bh1 bh1Var2;
        int i5;
        int i6;
        String str7;
        int i7;
        int i8;
        int i9;
        long j2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z3;
        final boolean z4;
        final String str8;
        final bh1 bh1Var3;
        final String str9;
        final boolean z5;
        final long j3;
        hj7 hj7VarM6095u;
        bh1 bh1Var4;
        String str10;
        long j4;
        boolean z6;
        boolean z7;
        Object objM6051Q;
        C0769up c0769up;
        Object objM6051Q2;
        kz2 kz2Var;
        lb5 lb5Var;
        boolean z8;
        dc4 dc4Var;
        String str11;
        boolean zM6074h;
        Object objM6051Q3;
        C0769up c0769up2;
        int i19;
        boolean zM6074h2;
        Object objM6051Q4;
        String str12;
        boolean z9;
        k93 k93Var2 = k93Var;
        str.getClass();
        str2.getClass();
        y73Var.getClass();
        str3.getClass();
        k93Var2.m6067d0(1037058299);
        int i20 = (k93Var2.m6070f(str) ? 4 : 2) | i2 | (k93Var2.m6070f(str2) ? 32 : 16) | (k93Var2.m6074h(y73Var) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i20 |= k93Var2.m6070f(str3) ? 2048 : 1024;
        }
        int i21 = i3 & 16;
        if (i21 == 0) {
            if ((i2 & 24576) == 0) {
                str6 = str4;
                i20 |= k93Var2.m6070f(str6) ? 16384 : 8192;
            }
            i4 = i3 & 32;
            if (i4 != 0) {
                if ((i2 & 196608) == 0) {
                    bh1Var2 = bh1Var;
                    if (k93Var2.m6074h(bh1Var2)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i20 |= i5;
                }
                i6 = i3 & 64;
                if (i6 != 0) {
                    i8 = i20 | 1572864;
                    str7 = str5;
                } else {
                    str7 = str5;
                    if (k93Var2.m6070f(str7)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i8 = i20 | i7;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    i11 = i8 | 12582912;
                    j2 = j;
                } else {
                    int i22 = i8;
                    j2 = j;
                    if (k93Var2.m6068e(j2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i11 = i22 | i10;
                }
                i12 = i3 & 256;
                if (i12 != 0) {
                    i14 = i11 | 100663296;
                } else {
                    if (k93Var2.m6072g(z)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i14 = i11 | i13;
                }
                i15 = i3 & 512;
                if (i15 != 0) {
                    i17 = i14 | 805306368;
                } else {
                    if (k93Var2.m6072g(z2)) {
                        i16 = 536870912;
                    } else {
                        i16 = 268435456;
                    }
                    i17 = i14 | i16;
                }
                i18 = i17;
                if ((i18 & 306783379) == 306783378) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (k93Var2.m6053T(i18 & 1, z3)) {
                    if (i21 != 0) {
                        str6 = null;
                    }
                    if (i4 != 0) {
                        bh1Var4 = null;
                    } else {
                        bh1Var4 = bh1Var2;
                    }
                    if (i6 != 0) {
                        str10 = null;
                    } else {
                        str10 = str7;
                    }
                    if (i9 != 0) {
                        j2 = bc1.f2450d;
                    }
                    j4 = j2;
                    if (i12 != 0) {
                        z6 = false;
                    } else {
                        z6 = z;
                    }
                    if (i15 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    objM6051Q = k93Var2.m6051Q();
                    c0769up = ti1.f33974a;
                    if (objM6051Q == c0769up) {
                        objM6051Q = new d01();
                        k93Var2.m6083l0(objM6051Q);
                    }
                    d01 d01Var = (d01) objM6051Q;
                    objM6051Q2 = k93Var2.m6051Q();
                    if (objM6051Q2 == c0769up) {
                        objM6051Q2 = ni0.m7578z(k93Var2);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    zo1 zo1Var = (zo1) objM6051Q2;
                    kz2Var = (kz2) k93Var2.m6078j(oj1.f25526i);
                    lb5Var = lb5.f19503i;
                    ob5 ob5VarM53g = a25.m53g(ob8.m7962f(lb5Var, 1.0f), d01Var);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM53g);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    z8 = k93Var2.f17469S;
                    dc4Var = te4.f33812a0;
                    if (z8) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                    tt4.m10369D(k93Var2);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                    str11 = str6;
                    pw8.m8565b(str, null, bc1.f2450d, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i18 & 14) | 24960, 0, 261994);
                    k93Var2 = k93Var;
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 17.0f));
                    zM6074h = k93Var2.m6074h(zo1Var) | k93Var2.m6074h(d01Var);
                    objM6051Q3 = k93Var2.m6051Q();
                    if (zM6074h) {
                        c0769up2 = c0769up;
                    } else {
                        c0769up2 = c0769up;
                        if (objM6051Q3 == c0769up2) {
                        }
                        ob5 ob5VarM2827u = e72.m2827u(lb5Var, (y73) objM6051Q3);
                        long j5 = bc1.f2451e;
                        lx8 lx8Var = new lx8(j5, qu4.m8959o(16), null, null, null, 0L, null, null, 0, 0, 0L, null, 16777212);
                        te8 te8Var = new te8(j5);
                        if (z14.m12812k(str11, "@")) {
                            i19 = 2;
                        } else {
                            i19 = 1;
                        }
                        u74 u74Var = new u74(0, i19, i, 113);
                        zM6074h2 = k93Var2.m6074h(kz2Var);
                        objM6051Q4 = k93Var2.m6051Q();
                        if (zM6074h2 || objM6051Q4 == c0769up2) {
                            objM6051Q4 = new u20(kz2Var, (byte) 6);
                            k93Var2.m6083l0(objM6051Q4);
                        }
                        bh1 bh1Var5 = bh1Var4;
                        boolean z10 = z7;
                        int i23 = i18 >> 3;
                        gw0.m4313b(str2, y73Var, ob5VarM2827u, false, lx8Var, u74Var, new s74((y73) objM6051Q4, null, null, 62), false, 0, 0, null, null, null, te8Var, e72.m2831y(747094894, new dk2(z10, bh1Var5, str2, str11, str3, (byte) 5), k93Var2), k93Var2, (i23 & 14) | 196608 | (i23 & 112), 221184, 16152);
                        ob5 ob5VarM7533T = ni0.m7533T(ob8.m7957a(ob8.m7962f(lb5Var, 1.0f), Float.NaN, 28.0f), 4.0f, 8.0f, 4.0f, 0.0f, 8);
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                        int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l2 = k93Var2.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7533T);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                        if (z6) {
                            k93Var2.m6065c0(1269944557);
                            qz0.m9034a(C0863x8.m11969p(e72.m2814h(kf2.m6216A(ob8.m7964h(ob8.m7974r(lb5Var, 120.0f), 14.0f), null, k93Var2, 6, 1), ot7.m8136b(6.0f)), jo7.m5801h(4281545523L), e65.f7205r), k93Var2, 0);
                            k93Var2.m6090p(false);
                            z9 = true;
                            str12 = str10;
                            j2 = j4;
                        } else {
                            if (str10 != null) {
                                k93Var2.m6065c0(1270308001);
                                str12 = str10;
                                j2 = j4;
                                pw8.m8565b(str12, null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, ((i18 >> 18) & 14) | 24576 | ((i18 >> 15) & 896), 0, 261994);
                                k93Var2 = k93Var;
                                k93Var2.m6090p(false);
                            } else {
                                str12 = str10;
                                j2 = j4;
                                k93Var2.m6065c0(1270516011);
                                k93Var2.m6090p(false);
                            }
                            z9 = true;
                        }
                        k93Var2.m6090p(z9);
                        k93Var2.m6090p(z9);
                        str9 = str12;
                        bh1Var3 = bh1Var5;
                        z4 = z10;
                        z5 = z6;
                        str8 = str11;
                    }
                    objM6051Q3 = new mw4(zo1Var, d01Var, (byte) 17);
                    k93Var2.m6083l0(objM6051Q3);
                    ob5 ob5VarM2827u2 = e72.m2827u(lb5Var, (y73) objM6051Q3);
                    long j6 = bc1.f2451e;
                    lx8 lx8Var2 = new lx8(j6, qu4.m8959o(16), null, null, null, 0L, null, null, 0, 0, 0L, null, 16777212);
                    te8 te8Var2 = new te8(j6);
                    if (z14.m12812k(str11, "@")) {
                        i19 = 2;
                    } else {
                        i19 = 1;
                    }
                    u74 u74Var2 = new u74(0, i19, i, 113);
                    zM6074h2 = k93Var2.m6074h(kz2Var);
                    objM6051Q4 = k93Var2.m6051Q();
                    if (zM6074h2) {
                        objM6051Q4 = new u20(kz2Var, (byte) 6);
                        k93Var2.m6083l0(objM6051Q4);
                    } else {
                        objM6051Q4 = new u20(kz2Var, (byte) 6);
                        k93Var2.m6083l0(objM6051Q4);
                    }
                    bh1 bh1Var6 = bh1Var4;
                    boolean z11 = z7;
                    int i24 = i18 >> 3;
                    gw0.m4313b(str2, y73Var, ob5VarM2827u2, false, lx8Var2, u74Var2, new s74((y73) objM6051Q4, null, null, 62), false, 0, 0, null, null, null, te8Var2, e72.m2831y(747094894, new dk2(z11, bh1Var6, str2, str11, str3, (byte) 5), k93Var2), k93Var2, (i24 & 14) | 196608 | (i24 & 112), 221184, 16152);
                    ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7957a(ob8.m7962f(lb5Var, 1.0f), Float.NaN, 28.0f), 4.0f, 8.0f, 4.0f, 0.0f, 8);
                    s15 s15VarM9036c2 = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l3 = k93Var2.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7533T2);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, s15VarM9036c2);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
                    if (z6) {
                        k93Var2.m6065c0(1269944557);
                        qz0.m9034a(C0863x8.m11969p(e72.m2814h(kf2.m6216A(ob8.m7964h(ob8.m7974r(lb5Var, 120.0f), 14.0f), null, k93Var2, 6, 1), ot7.m8136b(6.0f)), jo7.m5801h(4281545523L), e65.f7205r), k93Var2, 0);
                        k93Var2.m6090p(false);
                        z9 = true;
                        str12 = str10;
                        j2 = j4;
                    } else {
                        if (str10 != null) {
                            k93Var2.m6065c0(1270308001);
                            str12 = str10;
                            j2 = j4;
                            pw8.m8565b(str12, null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, ((i18 >> 18) & 14) | 24576 | ((i18 >> 15) & 896), 0, 261994);
                            k93Var2 = k93Var;
                            k93Var2.m6090p(false);
                        } else {
                            str12 = str10;
                            j2 = j4;
                            k93Var2.m6065c0(1270516011);
                            k93Var2.m6090p(false);
                        }
                        z9 = true;
                    }
                    k93Var2.m6090p(z9);
                    k93Var2.m6090p(z9);
                    str9 = str12;
                    bh1Var3 = bh1Var6;
                    z4 = z11;
                    z5 = z6;
                    str8 = str11;
                } else {
                    k93Var2.m6056W();
                    z4 = z2;
                    str8 = str6;
                    bh1Var3 = bh1Var2;
                    str9 = str7;
                    z5 = z;
                }
                j3 = j2;
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: ts5
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(i2 | 1);
                            y95.m12525c(str, str2, y73Var, str3, str8, bh1Var3, str9, j3, z5, z4, i, (k93) obj, iM4828F, i3);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i20 |= 196608;
            bh1Var2 = bh1Var;
            i6 = i3 & 64;
            if (i6 != 0) {
                i8 = i20 | 1572864;
                str7 = str5;
            } else {
                str7 = str5;
                if (k93Var2.m6070f(str7)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i8 = i20 | i7;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                i11 = i8 | 12582912;
                j2 = j;
            } else {
                int i25 = i8;
                j2 = j;
                if (k93Var2.m6068e(j2)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i11 = i25 | i10;
            }
            i12 = i3 & 256;
            if (i12 != 0) {
                i14 = i11 | 100663296;
            } else {
                if (k93Var2.m6072g(z)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i14 = i11 | i13;
            }
            i15 = i3 & 512;
            if (i15 != 0) {
                i17 = i14 | 805306368;
            } else {
                if (k93Var2.m6072g(z2)) {
                    i16 = 536870912;
                } else {
                    i16 = 268435456;
                }
                i17 = i14 | i16;
            }
            i18 = i17;
            if ((i18 & 306783379) == 306783378) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (k93Var2.m6053T(i18 & 1, z3)) {
                if (i21 != 0) {
                    str6 = null;
                }
                if (i4 != 0) {
                    bh1Var4 = null;
                } else {
                    bh1Var4 = bh1Var2;
                }
                if (i6 != 0) {
                    str10 = null;
                } else {
                    str10 = str7;
                }
                if (i9 != 0) {
                    j2 = bc1.f2450d;
                }
                j4 = j2;
                if (i12 != 0) {
                    z6 = false;
                } else {
                    z6 = z;
                }
                if (i15 != 0) {
                    z7 = false;
                } else {
                    z7 = z2;
                }
                objM6051Q = k93Var2.m6051Q();
                c0769up = ti1.f33974a;
                if (objM6051Q == c0769up) {
                    objM6051Q = new d01();
                    k93Var2.m6083l0(objM6051Q);
                }
                d01 d01Var2 = (d01) objM6051Q;
                objM6051Q2 = k93Var2.m6051Q();
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = ni0.m7578z(k93Var2);
                    k93Var2.m6083l0(objM6051Q2);
                }
                zo1 zo1Var2 = (zo1) objM6051Q2;
                kz2Var = (kz2) k93Var2.m6078j(oj1.f25526i);
                lb5Var = lb5.f19503i;
                ob5 ob5VarM53g2 = a25.m53g(ob8.m7962f(lb5Var, 1.0f), d01Var2);
                xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l4 = k93Var2.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM53g2);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                z8 = k93Var2.f17469S;
                dc4Var = te4.f33812a0;
                if (z8) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                qh1 qh1Var5 = fv7.f10075F;
                tt4.m10372G(qh1Var5, k93Var2, xc1VarM11457a2);
                qh1 qh1Var6 = fv7.f10074E;
                tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l4);
                Integer numValueOf2 = Integer.valueOf(iHashCode4);
                qh1 qh1Var7 = fv7.f10076G;
                tt4.m10372G(qh1Var7, k93Var2, numValueOf2);
                tt4.m10369D(k93Var2);
                qh1 qh1Var8 = fv7.f10073D;
                tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P4);
                str11 = str6;
                pw8.m8565b(str, null, bc1.f2450d, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i18 & 14) | 24960, 0, 261994);
                k93Var2 = k93Var;
                xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 17.0f));
                zM6074h = k93Var2.m6074h(zo1Var2) | k93Var2.m6074h(d01Var2);
                objM6051Q3 = k93Var2.m6051Q();
                if (zM6074h) {
                    c0769up2 = c0769up;
                    if (objM6051Q3 == c0769up2) {
                    }
                    ob5 ob5VarM2827u3 = e72.m2827u(lb5Var, (y73) objM6051Q3);
                    long j7 = bc1.f2451e;
                    lx8 lx8Var3 = new lx8(j7, qu4.m8959o(16), null, null, null, 0L, null, null, 0, 0, 0L, null, 16777212);
                    te8 te8Var3 = new te8(j7);
                    if (z14.m12812k(str11, "@")) {
                        i19 = 2;
                    } else {
                        i19 = 1;
                    }
                    u74 u74Var3 = new u74(0, i19, i, 113);
                    zM6074h2 = k93Var2.m6074h(kz2Var);
                    objM6051Q4 = k93Var2.m6051Q();
                    if (zM6074h2) {
                        objM6051Q4 = new u20(kz2Var, (byte) 6);
                        k93Var2.m6083l0(objM6051Q4);
                    } else {
                        objM6051Q4 = new u20(kz2Var, (byte) 6);
                        k93Var2.m6083l0(objM6051Q4);
                    }
                    bh1 bh1Var7 = bh1Var4;
                    boolean z12 = z7;
                    int i26 = i18 >> 3;
                    gw0.m4313b(str2, y73Var, ob5VarM2827u3, false, lx8Var3, u74Var3, new s74((y73) objM6051Q4, null, null, 62), false, 0, 0, null, null, null, te8Var3, e72.m2831y(747094894, new dk2(z12, bh1Var7, str2, str11, str3, (byte) 5), k93Var2), k93Var2, (i26 & 14) | 196608 | (i26 & 112), 221184, 16152);
                    ob5 ob5VarM7533T3 = ni0.m7533T(ob8.m7957a(ob8.m7962f(lb5Var, 1.0f), Float.NaN, 28.0f), 4.0f, 8.0f, 4.0f, 0.0f, 8);
                    s15 s15VarM9036c3 = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode5 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l5 = k93Var2.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var2, ob5VarM7533T3);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var5, k93Var2, s15VarM9036c3);
                    tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l5);
                    ml1.m7232t(iHashCode5, k93Var2, qh1Var7, k93Var2);
                    tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P5);
                    if (z6) {
                        k93Var2.m6065c0(1269944557);
                        qz0.m9034a(C0863x8.m11969p(e72.m2814h(kf2.m6216A(ob8.m7964h(ob8.m7974r(lb5Var, 120.0f), 14.0f), null, k93Var2, 6, 1), ot7.m8136b(6.0f)), jo7.m5801h(4281545523L), e65.f7205r), k93Var2, 0);
                        k93Var2.m6090p(false);
                        z9 = true;
                        str12 = str10;
                        j2 = j4;
                    } else {
                        if (str10 != null) {
                            k93Var2.m6065c0(1270308001);
                            str12 = str10;
                            j2 = j4;
                            pw8.m8565b(str12, null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, ((i18 >> 18) & 14) | 24576 | ((i18 >> 15) & 896), 0, 261994);
                            k93Var2 = k93Var;
                            k93Var2.m6090p(false);
                        } else {
                            str12 = str10;
                            j2 = j4;
                            k93Var2.m6065c0(1270516011);
                            k93Var2.m6090p(false);
                        }
                        z9 = true;
                    }
                    k93Var2.m6090p(z9);
                    k93Var2.m6090p(z9);
                    str9 = str12;
                    bh1Var3 = bh1Var7;
                    z4 = z12;
                    z5 = z6;
                    str8 = str11;
                } else {
                    c0769up2 = c0769up;
                }
                objM6051Q3 = new mw4(zo1Var2, d01Var2, (byte) 17);
                k93Var2.m6083l0(objM6051Q3);
                ob5 ob5VarM2827u4 = e72.m2827u(lb5Var, (y73) objM6051Q3);
                long j8 = bc1.f2451e;
                lx8 lx8Var4 = new lx8(j8, qu4.m8959o(16), null, null, null, 0L, null, null, 0, 0, 0L, null, 16777212);
                te8 te8Var4 = new te8(j8);
                if (z14.m12812k(str11, "@")) {
                    i19 = 2;
                } else {
                    i19 = 1;
                }
                u74 u74Var4 = new u74(0, i19, i, 113);
                zM6074h2 = k93Var2.m6074h(kz2Var);
                objM6051Q4 = k93Var2.m6051Q();
                if (zM6074h2) {
                    objM6051Q4 = new u20(kz2Var, (byte) 6);
                    k93Var2.m6083l0(objM6051Q4);
                } else {
                    objM6051Q4 = new u20(kz2Var, (byte) 6);
                    k93Var2.m6083l0(objM6051Q4);
                }
                bh1 bh1Var8 = bh1Var4;
                boolean z13 = z7;
                int i27 = i18 >> 3;
                gw0.m4313b(str2, y73Var, ob5VarM2827u4, false, lx8Var4, u74Var4, new s74((y73) objM6051Q4, null, null, 62), false, 0, 0, null, null, null, te8Var4, e72.m2831y(747094894, new dk2(z13, bh1Var8, str2, str11, str3, (byte) 5), k93Var2), k93Var2, (i27 & 14) | 196608 | (i27 & 112), 221184, 16152);
                ob5 ob5VarM7533T4 = ni0.m7533T(ob8.m7957a(ob8.m7962f(lb5Var, 1.0f), Float.NaN, 28.0f), 4.0f, 8.0f, 4.0f, 0.0f, 8);
                s15 s15VarM9036c4 = qz0.m9036c(fv7.f10105j, false);
                int iHashCode6 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l6 = k93Var2.m6082l();
                ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var2, ob5VarM7533T4);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var5, k93Var2, s15VarM9036c4);
                tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l6);
                ml1.m7232t(iHashCode6, k93Var2, qh1Var7, k93Var2);
                tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P6);
                if (z6) {
                    k93Var2.m6065c0(1269944557);
                    qz0.m9034a(C0863x8.m11969p(e72.m2814h(kf2.m6216A(ob8.m7964h(ob8.m7974r(lb5Var, 120.0f), 14.0f), null, k93Var2, 6, 1), ot7.m8136b(6.0f)), jo7.m5801h(4281545523L), e65.f7205r), k93Var2, 0);
                    k93Var2.m6090p(false);
                    z9 = true;
                    str12 = str10;
                    j2 = j4;
                } else {
                    if (str10 != null) {
                        k93Var2.m6065c0(1270308001);
                        str12 = str10;
                        j2 = j4;
                        pw8.m8565b(str12, null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, ((i18 >> 18) & 14) | 24576 | ((i18 >> 15) & 896), 0, 261994);
                        k93Var2 = k93Var;
                        k93Var2.m6090p(false);
                    } else {
                        str12 = str10;
                        j2 = j4;
                        k93Var2.m6065c0(1270516011);
                        k93Var2.m6090p(false);
                    }
                    z9 = true;
                }
                k93Var2.m6090p(z9);
                k93Var2.m6090p(z9);
                str9 = str12;
                bh1Var3 = bh1Var8;
                z4 = z13;
                z5 = z6;
                str8 = str11;
            } else {
                k93Var2.m6056W();
                z4 = z2;
                str8 = str6;
                bh1Var3 = bh1Var2;
                str9 = str7;
                z5 = z;
            }
            j3 = j2;
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: ts5
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM4828F = i15.m4828F(i2 | 1);
                        y95.m12525c(str, str2, y73Var, str3, str8, bh1Var3, str9, j3, z5, z4, i, (k93) obj, iM4828F, i3);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i20 |= 24576;
        str6 = str4;
        i4 = i3 & 32;
        if (i4 != 0) {
            if ((i2 & 196608) == 0) {
                bh1Var2 = bh1Var;
                if (k93Var2.m6074h(bh1Var2)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i20 |= i5;
            }
            i6 = i3 & 64;
            if (i6 != 0) {
                i8 = i20 | 1572864;
                str7 = str5;
            } else {
                str7 = str5;
                if (k93Var2.m6070f(str7)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i8 = i20 | i7;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                i11 = i8 | 12582912;
                j2 = j;
            } else {
                int i28 = i8;
                j2 = j;
                if (k93Var2.m6068e(j2)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i11 = i28 | i10;
            }
            i12 = i3 & 256;
            if (i12 != 0) {
                i14 = i11 | 100663296;
            } else {
                if (k93Var2.m6072g(z)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i14 = i11 | i13;
            }
            i15 = i3 & 512;
            if (i15 != 0) {
                i17 = i14 | 805306368;
            } else {
                if (k93Var2.m6072g(z2)) {
                    i16 = 536870912;
                } else {
                    i16 = 268435456;
                }
                i17 = i14 | i16;
            }
            i18 = i17;
            if ((i18 & 306783379) == 306783378) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (k93Var2.m6053T(i18 & 1, z3)) {
                if (i21 != 0) {
                    str6 = null;
                }
                if (i4 != 0) {
                    bh1Var4 = null;
                } else {
                    bh1Var4 = bh1Var2;
                }
                if (i6 != 0) {
                    str10 = null;
                } else {
                    str10 = str7;
                }
                if (i9 != 0) {
                    j2 = bc1.f2450d;
                }
                j4 = j2;
                if (i12 != 0) {
                    z6 = false;
                } else {
                    z6 = z;
                }
                if (i15 != 0) {
                    z7 = false;
                } else {
                    z7 = z2;
                }
                objM6051Q = k93Var2.m6051Q();
                c0769up = ti1.f33974a;
                if (objM6051Q == c0769up) {
                    objM6051Q = new d01();
                    k93Var2.m6083l0(objM6051Q);
                }
                d01 d01Var3 = (d01) objM6051Q;
                objM6051Q2 = k93Var2.m6051Q();
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = ni0.m7578z(k93Var2);
                    k93Var2.m6083l0(objM6051Q2);
                }
                zo1 zo1Var3 = (zo1) objM6051Q2;
                kz2Var = (kz2) k93Var2.m6078j(oj1.f25526i);
                lb5Var = lb5.f19503i;
                ob5 ob5VarM53g3 = a25.m53g(ob8.m7962f(lb5Var, 1.0f), d01Var3);
                xc1 xc1VarM11457a3 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                int iHashCode7 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l7 = k93Var2.m6082l();
                ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var2, ob5VarM53g3);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                z8 = k93Var2.f17469S;
                dc4Var = te4.f33812a0;
                if (z8) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                qh1 qh1Var9 = fv7.f10075F;
                tt4.m10372G(qh1Var9, k93Var2, xc1VarM11457a3);
                qh1 qh1Var10 = fv7.f10074E;
                tt4.m10372G(qh1Var10, k93Var2, n16VarM6082l7);
                Integer numValueOf3 = Integer.valueOf(iHashCode7);
                qh1 qh1Var11 = fv7.f10076G;
                tt4.m10372G(qh1Var11, k93Var2, numValueOf3);
                tt4.m10369D(k93Var2);
                qh1 qh1Var12 = fv7.f10073D;
                tt4.m10372G(qh1Var12, k93Var2, ob5VarM11941P7);
                str11 = str6;
                pw8.m8565b(str, null, bc1.f2450d, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i18 & 14) | 24960, 0, 261994);
                k93Var2 = k93Var;
                xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 17.0f));
                zM6074h = k93Var2.m6074h(zo1Var3) | k93Var2.m6074h(d01Var3);
                objM6051Q3 = k93Var2.m6051Q();
                if (zM6074h) {
                    c0769up2 = c0769up;
                    if (objM6051Q3 == c0769up2) {
                    }
                    ob5 ob5VarM2827u5 = e72.m2827u(lb5Var, (y73) objM6051Q3);
                    long j9 = bc1.f2451e;
                    lx8 lx8Var5 = new lx8(j9, qu4.m8959o(16), null, null, null, 0L, null, null, 0, 0, 0L, null, 16777212);
                    te8 te8Var5 = new te8(j9);
                    if (z14.m12812k(str11, "@")) {
                        i19 = 2;
                    } else {
                        i19 = 1;
                    }
                    u74 u74Var5 = new u74(0, i19, i, 113);
                    zM6074h2 = k93Var2.m6074h(kz2Var);
                    objM6051Q4 = k93Var2.m6051Q();
                    if (zM6074h2) {
                        objM6051Q4 = new u20(kz2Var, (byte) 6);
                        k93Var2.m6083l0(objM6051Q4);
                    } else {
                        objM6051Q4 = new u20(kz2Var, (byte) 6);
                        k93Var2.m6083l0(objM6051Q4);
                    }
                    bh1 bh1Var9 = bh1Var4;
                    boolean z14 = z7;
                    int i29 = i18 >> 3;
                    gw0.m4313b(str2, y73Var, ob5VarM2827u5, false, lx8Var5, u74Var5, new s74((y73) objM6051Q4, null, null, 62), false, 0, 0, null, null, null, te8Var5, e72.m2831y(747094894, new dk2(z14, bh1Var9, str2, str11, str3, (byte) 5), k93Var2), k93Var2, (i29 & 14) | 196608 | (i29 & 112), 221184, 16152);
                    ob5 ob5VarM7533T5 = ni0.m7533T(ob8.m7957a(ob8.m7962f(lb5Var, 1.0f), Float.NaN, 28.0f), 4.0f, 8.0f, 4.0f, 0.0f, 8);
                    s15 s15VarM9036c5 = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode8 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l8 = k93Var2.m6082l();
                    ob5 ob5VarM11941P8 = C0863x8.m11941P(k93Var2, ob5VarM7533T5);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var9, k93Var2, s15VarM9036c5);
                    tt4.m10372G(qh1Var10, k93Var2, n16VarM6082l8);
                    ml1.m7232t(iHashCode8, k93Var2, qh1Var11, k93Var2);
                    tt4.m10372G(qh1Var12, k93Var2, ob5VarM11941P8);
                    if (z6) {
                        k93Var2.m6065c0(1269944557);
                        qz0.m9034a(C0863x8.m11969p(e72.m2814h(kf2.m6216A(ob8.m7964h(ob8.m7974r(lb5Var, 120.0f), 14.0f), null, k93Var2, 6, 1), ot7.m8136b(6.0f)), jo7.m5801h(4281545523L), e65.f7205r), k93Var2, 0);
                        k93Var2.m6090p(false);
                        z9 = true;
                        str12 = str10;
                        j2 = j4;
                    } else {
                        if (str10 != null) {
                            k93Var2.m6065c0(1270308001);
                            str12 = str10;
                            j2 = j4;
                            pw8.m8565b(str12, null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, ((i18 >> 18) & 14) | 24576 | ((i18 >> 15) & 896), 0, 261994);
                            k93Var2 = k93Var;
                            k93Var2.m6090p(false);
                        } else {
                            str12 = str10;
                            j2 = j4;
                            k93Var2.m6065c0(1270516011);
                            k93Var2.m6090p(false);
                        }
                        z9 = true;
                    }
                    k93Var2.m6090p(z9);
                    k93Var2.m6090p(z9);
                    str9 = str12;
                    bh1Var3 = bh1Var9;
                    z4 = z14;
                    z5 = z6;
                    str8 = str11;
                } else {
                    c0769up2 = c0769up;
                }
                objM6051Q3 = new mw4(zo1Var3, d01Var3, (byte) 17);
                k93Var2.m6083l0(objM6051Q3);
                ob5 ob5VarM2827u6 = e72.m2827u(lb5Var, (y73) objM6051Q3);
                long j10 = bc1.f2451e;
                lx8 lx8Var6 = new lx8(j10, qu4.m8959o(16), null, null, null, 0L, null, null, 0, 0, 0L, null, 16777212);
                te8 te8Var6 = new te8(j10);
                if (z14.m12812k(str11, "@")) {
                    i19 = 2;
                } else {
                    i19 = 1;
                }
                u74 u74Var6 = new u74(0, i19, i, 113);
                zM6074h2 = k93Var2.m6074h(kz2Var);
                objM6051Q4 = k93Var2.m6051Q();
                if (zM6074h2) {
                    objM6051Q4 = new u20(kz2Var, (byte) 6);
                    k93Var2.m6083l0(objM6051Q4);
                } else {
                    objM6051Q4 = new u20(kz2Var, (byte) 6);
                    k93Var2.m6083l0(objM6051Q4);
                }
                bh1 bh1Var10 = bh1Var4;
                boolean z15 = z7;
                int i210 = i18 >> 3;
                gw0.m4313b(str2, y73Var, ob5VarM2827u6, false, lx8Var6, u74Var6, new s74((y73) objM6051Q4, null, null, 62), false, 0, 0, null, null, null, te8Var6, e72.m2831y(747094894, new dk2(z15, bh1Var10, str2, str11, str3, (byte) 5), k93Var2), k93Var2, (i210 & 14) | 196608 | (i210 & 112), 221184, 16152);
                ob5 ob5VarM7533T6 = ni0.m7533T(ob8.m7957a(ob8.m7962f(lb5Var, 1.0f), Float.NaN, 28.0f), 4.0f, 8.0f, 4.0f, 0.0f, 8);
                s15 s15VarM9036c6 = qz0.m9036c(fv7.f10105j, false);
                int iHashCode9 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l9 = k93Var2.m6082l();
                ob5 ob5VarM11941P9 = C0863x8.m11941P(k93Var2, ob5VarM7533T6);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var9, k93Var2, s15VarM9036c6);
                tt4.m10372G(qh1Var10, k93Var2, n16VarM6082l9);
                ml1.m7232t(iHashCode9, k93Var2, qh1Var11, k93Var2);
                tt4.m10372G(qh1Var12, k93Var2, ob5VarM11941P9);
                if (z6) {
                    k93Var2.m6065c0(1269944557);
                    qz0.m9034a(C0863x8.m11969p(e72.m2814h(kf2.m6216A(ob8.m7964h(ob8.m7974r(lb5Var, 120.0f), 14.0f), null, k93Var2, 6, 1), ot7.m8136b(6.0f)), jo7.m5801h(4281545523L), e65.f7205r), k93Var2, 0);
                    k93Var2.m6090p(false);
                    z9 = true;
                    str12 = str10;
                    j2 = j4;
                } else {
                    if (str10 != null) {
                        k93Var2.m6065c0(1270308001);
                        str12 = str10;
                        j2 = j4;
                        pw8.m8565b(str12, null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, ((i18 >> 18) & 14) | 24576 | ((i18 >> 15) & 896), 0, 261994);
                        k93Var2 = k93Var;
                        k93Var2.m6090p(false);
                    } else {
                        str12 = str10;
                        j2 = j4;
                        k93Var2.m6065c0(1270516011);
                        k93Var2.m6090p(false);
                    }
                    z9 = true;
                }
                k93Var2.m6090p(z9);
                k93Var2.m6090p(z9);
                str9 = str12;
                bh1Var3 = bh1Var10;
                z4 = z15;
                z5 = z6;
                str8 = str11;
            } else {
                k93Var2.m6056W();
                z4 = z2;
                str8 = str6;
                bh1Var3 = bh1Var2;
                str9 = str7;
                z5 = z;
            }
            j3 = j2;
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: ts5
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM4828F = i15.m4828F(i2 | 1);
                        y95.m12525c(str, str2, y73Var, str3, str8, bh1Var3, str9, j3, z5, z4, i, (k93) obj, iM4828F, i3);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i20 |= 196608;
        bh1Var2 = bh1Var;
        i6 = i3 & 64;
        if (i6 != 0) {
            i8 = i20 | 1572864;
            str7 = str5;
        } else {
            str7 = str5;
            if (k93Var2.m6070f(str7)) {
                i7 = 1048576;
            } else {
                i7 = 524288;
            }
            i8 = i20 | i7;
        }
        i9 = i3 & 128;
        if (i9 != 0) {
            i11 = i8 | 12582912;
            j2 = j;
        } else {
            int i211 = i8;
            j2 = j;
            if (k93Var2.m6068e(j2)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i11 = i211 | i10;
        }
        i12 = i3 & 256;
        if (i12 != 0) {
            i14 = i11 | 100663296;
        } else {
            if (k93Var2.m6072g(z)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i14 = i11 | i13;
        }
        i15 = i3 & 512;
        if (i15 != 0) {
            i17 = i14 | 805306368;
        } else {
            if (k93Var2.m6072g(z2)) {
                i16 = 536870912;
            } else {
                i16 = 268435456;
            }
            i17 = i14 | i16;
        }
        i18 = i17;
        if ((i18 & 306783379) == 306783378) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (k93Var2.m6053T(i18 & 1, z3)) {
            if (i21 != 0) {
                str6 = null;
            }
            if (i4 != 0) {
                bh1Var4 = null;
            } else {
                bh1Var4 = bh1Var2;
            }
            if (i6 != 0) {
                str10 = null;
            } else {
                str10 = str7;
            }
            if (i9 != 0) {
                j2 = bc1.f2450d;
            }
            j4 = j2;
            if (i12 != 0) {
                z6 = false;
            } else {
                z6 = z;
            }
            if (i15 != 0) {
                z7 = false;
            } else {
                z7 = z2;
            }
            objM6051Q = k93Var2.m6051Q();
            c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new d01();
                k93Var2.m6083l0(objM6051Q);
            }
            d01 d01Var4 = (d01) objM6051Q;
            objM6051Q2 = k93Var2.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = ni0.m7578z(k93Var2);
                k93Var2.m6083l0(objM6051Q2);
            }
            zo1 zo1Var4 = (zo1) objM6051Q2;
            kz2Var = (kz2) k93Var2.m6078j(oj1.f25526i);
            lb5Var = lb5.f19503i;
            ob5 ob5VarM53g4 = a25.m53g(ob8.m7962f(lb5Var, 1.0f), d01Var4);
            xc1 xc1VarM11457a4 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode10 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l10 = k93Var2.m6082l();
            ob5 ob5VarM11941P10 = C0863x8.m11941P(k93Var2, ob5VarM53g4);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            z8 = k93Var2.f17469S;
            dc4Var = te4.f33812a0;
            if (z8) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var13 = fv7.f10075F;
            tt4.m10372G(qh1Var13, k93Var2, xc1VarM11457a4);
            qh1 qh1Var14 = fv7.f10074E;
            tt4.m10372G(qh1Var14, k93Var2, n16VarM6082l10);
            Integer numValueOf4 = Integer.valueOf(iHashCode10);
            qh1 qh1Var15 = fv7.f10076G;
            tt4.m10372G(qh1Var15, k93Var2, numValueOf4);
            tt4.m10369D(k93Var2);
            qh1 qh1Var16 = fv7.f10073D;
            tt4.m10372G(qh1Var16, k93Var2, ob5VarM11941P10);
            str11 = str6;
            pw8.m8565b(str, null, bc1.f2450d, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i18 & 14) | 24960, 0, 261994);
            k93Var2 = k93Var;
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 17.0f));
            zM6074h = k93Var2.m6074h(zo1Var4) | k93Var2.m6074h(d01Var4);
            objM6051Q3 = k93Var2.m6051Q();
            if (zM6074h) {
                c0769up2 = c0769up;
                if (objM6051Q3 == c0769up2) {
                }
                ob5 ob5VarM2827u7 = e72.m2827u(lb5Var, (y73) objM6051Q3);
                long j11 = bc1.f2451e;
                lx8 lx8Var7 = new lx8(j11, qu4.m8959o(16), null, null, null, 0L, null, null, 0, 0, 0L, null, 16777212);
                te8 te8Var7 = new te8(j11);
                if (z14.m12812k(str11, "@")) {
                    i19 = 2;
                } else {
                    i19 = 1;
                }
                u74 u74Var7 = new u74(0, i19, i, 113);
                zM6074h2 = k93Var2.m6074h(kz2Var);
                objM6051Q4 = k93Var2.m6051Q();
                if (zM6074h2) {
                    objM6051Q4 = new u20(kz2Var, (byte) 6);
                    k93Var2.m6083l0(objM6051Q4);
                } else {
                    objM6051Q4 = new u20(kz2Var, (byte) 6);
                    k93Var2.m6083l0(objM6051Q4);
                }
                bh1 bh1Var11 = bh1Var4;
                boolean z16 = z7;
                int i212 = i18 >> 3;
                gw0.m4313b(str2, y73Var, ob5VarM2827u7, false, lx8Var7, u74Var7, new s74((y73) objM6051Q4, null, null, 62), false, 0, 0, null, null, null, te8Var7, e72.m2831y(747094894, new dk2(z16, bh1Var11, str2, str11, str3, (byte) 5), k93Var2), k93Var2, (i212 & 14) | 196608 | (i212 & 112), 221184, 16152);
                ob5 ob5VarM7533T7 = ni0.m7533T(ob8.m7957a(ob8.m7962f(lb5Var, 1.0f), Float.NaN, 28.0f), 4.0f, 8.0f, 4.0f, 0.0f, 8);
                s15 s15VarM9036c7 = qz0.m9036c(fv7.f10105j, false);
                int iHashCode11 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l11 = k93Var2.m6082l();
                ob5 ob5VarM11941P11 = C0863x8.m11941P(k93Var2, ob5VarM7533T7);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var13, k93Var2, s15VarM9036c7);
                tt4.m10372G(qh1Var14, k93Var2, n16VarM6082l11);
                ml1.m7232t(iHashCode11, k93Var2, qh1Var15, k93Var2);
                tt4.m10372G(qh1Var16, k93Var2, ob5VarM11941P11);
                if (z6) {
                    k93Var2.m6065c0(1269944557);
                    qz0.m9034a(C0863x8.m11969p(e72.m2814h(kf2.m6216A(ob8.m7964h(ob8.m7974r(lb5Var, 120.0f), 14.0f), null, k93Var2, 6, 1), ot7.m8136b(6.0f)), jo7.m5801h(4281545523L), e65.f7205r), k93Var2, 0);
                    k93Var2.m6090p(false);
                    z9 = true;
                    str12 = str10;
                    j2 = j4;
                } else {
                    if (str10 != null) {
                        k93Var2.m6065c0(1270308001);
                        str12 = str10;
                        j2 = j4;
                        pw8.m8565b(str12, null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, ((i18 >> 18) & 14) | 24576 | ((i18 >> 15) & 896), 0, 261994);
                        k93Var2 = k93Var;
                        k93Var2.m6090p(false);
                    } else {
                        str12 = str10;
                        j2 = j4;
                        k93Var2.m6065c0(1270516011);
                        k93Var2.m6090p(false);
                    }
                    z9 = true;
                }
                k93Var2.m6090p(z9);
                k93Var2.m6090p(z9);
                str9 = str12;
                bh1Var3 = bh1Var11;
                z4 = z16;
                z5 = z6;
                str8 = str11;
            } else {
                c0769up2 = c0769up;
            }
            objM6051Q3 = new mw4(zo1Var4, d01Var4, (byte) 17);
            k93Var2.m6083l0(objM6051Q3);
            ob5 ob5VarM2827u8 = e72.m2827u(lb5Var, (y73) objM6051Q3);
            long j12 = bc1.f2451e;
            lx8 lx8Var8 = new lx8(j12, qu4.m8959o(16), null, null, null, 0L, null, null, 0, 0, 0L, null, 16777212);
            te8 te8Var8 = new te8(j12);
            if (z14.m12812k(str11, "@")) {
                i19 = 2;
            } else {
                i19 = 1;
            }
            u74 u74Var8 = new u74(0, i19, i, 113);
            zM6074h2 = k93Var2.m6074h(kz2Var);
            objM6051Q4 = k93Var2.m6051Q();
            if (zM6074h2) {
                objM6051Q4 = new u20(kz2Var, (byte) 6);
                k93Var2.m6083l0(objM6051Q4);
            } else {
                objM6051Q4 = new u20(kz2Var, (byte) 6);
                k93Var2.m6083l0(objM6051Q4);
            }
            bh1 bh1Var12 = bh1Var4;
            boolean z17 = z7;
            int i213 = i18 >> 3;
            gw0.m4313b(str2, y73Var, ob5VarM2827u8, false, lx8Var8, u74Var8, new s74((y73) objM6051Q4, null, null, 62), false, 0, 0, null, null, null, te8Var8, e72.m2831y(747094894, new dk2(z17, bh1Var12, str2, str11, str3, (byte) 5), k93Var2), k93Var2, (i213 & 14) | 196608 | (i213 & 112), 221184, 16152);
            ob5 ob5VarM7533T8 = ni0.m7533T(ob8.m7957a(ob8.m7962f(lb5Var, 1.0f), Float.NaN, 28.0f), 4.0f, 8.0f, 4.0f, 0.0f, 8);
            s15 s15VarM9036c8 = qz0.m9036c(fv7.f10105j, false);
            int iHashCode12 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l12 = k93Var2.m6082l();
            ob5 ob5VarM11941P12 = C0863x8.m11941P(k93Var2, ob5VarM7533T8);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var13, k93Var2, s15VarM9036c8);
            tt4.m10372G(qh1Var14, k93Var2, n16VarM6082l12);
            ml1.m7232t(iHashCode12, k93Var2, qh1Var15, k93Var2);
            tt4.m10372G(qh1Var16, k93Var2, ob5VarM11941P12);
            if (z6) {
                k93Var2.m6065c0(1269944557);
                qz0.m9034a(C0863x8.m11969p(e72.m2814h(kf2.m6216A(ob8.m7964h(ob8.m7974r(lb5Var, 120.0f), 14.0f), null, k93Var2, 6, 1), ot7.m8136b(6.0f)), jo7.m5801h(4281545523L), e65.f7205r), k93Var2, 0);
                k93Var2.m6090p(false);
                z9 = true;
                str12 = str10;
                j2 = j4;
            } else {
                if (str10 != null) {
                    k93Var2.m6065c0(1270308001);
                    str12 = str10;
                    j2 = j4;
                    pw8.m8565b(str12, null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, ((i18 >> 18) & 14) | 24576 | ((i18 >> 15) & 896), 0, 261994);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(false);
                } else {
                    str12 = str10;
                    j2 = j4;
                    k93Var2.m6065c0(1270516011);
                    k93Var2.m6090p(false);
                }
                z9 = true;
            }
            k93Var2.m6090p(z9);
            k93Var2.m6090p(z9);
            str9 = str12;
            bh1Var3 = bh1Var12;
            z4 = z17;
            z5 = z6;
            str8 = str11;
        } else {
            k93Var2.m6056W();
            z4 = z2;
            str8 = str6;
            bh1Var3 = bh1Var2;
            str9 = str7;
            z5 = z;
        }
        j3 = j2;
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: ts5
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i2 | 1);
                    y95.m12525c(str, str2, y73Var, str3, str8, bh1Var3, str9, j3, z5, z4, i, (k93) obj, iM4828F, i3);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m12526d(String str, y73 y73Var, k93 k93Var, int i) {
        str.getClass();
        y73Var.getClass();
        k93Var.m6067d0(-2106380461);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            kz2 kz2Var = (kz2) k93Var.m6078j(oj1.f25526i);
            long j = bc1.f2451e;
            lx8 lx8Var = new lx8(j, qu4.m8959o(16), null, null, cp4.m1997D(k93Var), 0L, null, null, 0, 0, 0L, null, 16777180);
            te8 te8Var = new te8(j);
            u74 u74Var = new u74(0, 0, 7, 119);
            boolean zM6074h = k93Var.m6074h(kz2Var);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6074h || objM6051Q == ti1.f33974a) {
                objM6051Q = new u20(kz2Var, (byte) 7);
                k93Var.m6083l0(objM6051Q);
            }
            gw0.m4313b(str, y73Var, null, false, lx8Var, u74Var, new s74((y73) objM6051Q, null, null, 62), true, 0, 0, null, null, null, te8Var, e72.m2831y(-1023871946, new zm0((byte) 2, y73Var, str), k93Var), k93Var, (i2 & 14) | 102236160 | (i2 & 112), 221184, 15900);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ws5(str, y73Var, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m12527e(ob5 ob5Var, final int i, final boolean z, w73 w73Var, k93 k93Var, int i2) {
        ob5 ob5Var2;
        k93 k93Var2;
        float f;
        k93 k93Var3 = k93Var;
        k93Var3.m6067d0(-179621844);
        int i3 = i2 | 6 | (k93Var3.m6066d(i) ? 32 : 16) | (k93Var3.m6072g(z) ? 2048 : 1024) | (k93Var3.m6074h(w73Var) ? 16384 : 8192);
        if (k93Var3.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            lb5 lb5Var = lb5.f19503i;
            float f2 = 24.0f;
            ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(ni0.m7533T(C0863x8.m11968o(ob8.m7962f(lb5Var, 1.0f), new oo4(zl5.m13005E(new bc1(bc1.f2454h), new bc1(bc1.m1005c(0.3f, jo7.m5801h(4279374354L))), new bc1(bc1.m1005c(0.8f, jo7.m5801h(4279374354L))), new bc1(jo7.m5801h(4279374354L)), new bc1(jo7.m5801h(4279374354L))), null, 0L, 2139095040L, 0), null, 6), 0.0f, 90.0f, 0.0f, 0.0f, 13), 24.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, 0);
            int iHashCode = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l = k93Var3.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM7533T);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            boolean z2 = k93Var3.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var3, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var3, numValueOf);
            tt4.m10369D(k93Var3);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P);
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var3, 6);
            int iHashCode2 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l2 = k93Var3.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM7962f);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var3, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P2);
            k93Var3.m6065c0(949882559);
            int i4 = 1;
            while (true) {
                k93Var2 = k93Var3;
                f = f2;
                qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob8.m7964h(new if4(1.0f, true), 4.0f), ot7.f26218a), ((bc1) ya8.m12565a(i4 <= i ? bc1.f2451e : jo7.m5801h(4281545523L), x11.m11780Q(300, 0, null, 6), ov6.m8185m(i4, "onboarding_step_"), k93Var2, 48, 8).getValue()).f2457a, e65.f7205r), k93Var2, 0);
                if (i4 == 3) {
                    break;
                }
                i4++;
                f2 = f;
                k93Var3 = k93Var2;
            }
            xo4.m12268c(k93Var2, ov6.m8179g(k93Var2, false, true, lb5Var, f));
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 56.0f);
            iw5 iw5Var = h21.f12063a;
            o99.m7857c(w73Var, ob5VarM7964h, !z, ot7.m8136b(23.0f), h21.m4358a(bc1.f2451e, bc1.f2448b, bc1.f2450d, 0L, k93Var, 8), null, null, null, e72.m2831y(-2073554938, new n83() { // from class: rs5
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj, Object obj2, Object obj3) {
                    String strM2880a;
                    k93 k93Var4 = (k93) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((du7) obj).getClass();
                    if (!k93Var4.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                        k93Var4.m6056W();
                    } else if (z) {
                        k93Var4.m6065c0(1239512523);
                        la7.m6675a(ob8.m7970n(lb5.f19503i, 24.0f), bc1.f2448b, 2.0f, 0L, 0, 0.0f, k93Var4, 438, 56);
                        k93Var4.m6090p(false);
                    } else {
                        k93Var4.m6065c0(1239729771);
                        if (i == 3) {
                            k93Var4.m6065c0(178540400);
                            strM2880a = ec4.m2880a((dl8) xj8.f40433N0.getValue(), new Object[0], k93Var4);
                        } else {
                            k93Var4.m6065c0(178541929);
                            strM2880a = ec4.m2880a((dl8) gk8.f11411n0.getValue(), new Object[0], k93Var4);
                        }
                        k93Var4.m6090p(false);
                        pw8.m8565b(strM2880a, null, 0L, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var4), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var4, 1597440, 0, 261934);
                        k93Var4.m6090p(false);
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, ((i3 >> 12) & 14) | 805306416, 480);
            k93Var3 = k93Var;
            k93Var3.m6090p(true);
            ob5Var2 = lb5Var;
        } else {
            k93Var3.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var3.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new eo0(ob5Var2, i, z, w73Var, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0180  */
    /* JADX WARN: Code duplicated, block: B:41:0x018c  */
    /* JADX WARN: Code duplicated, block: B:47:0x01e1  */
    /* JADX INFO: renamed from: f */
    public static final void m12528f(it5 it5Var, k93 k93Var, int i) {
        Object obj;
        Context context;
        boolean zM6070f;
        Object objM6051Q;
        String str;
        ef5 ef5VarM9511j;
        e42 e42Var;
        ce4 ce4Var;
        boolean zM6070f2;
        Object objM6051Q2;
        e42 e42Var2;
        it5Var.getClass();
        k93Var.m6067d0(-296889708);
        int i2 = i | (k93Var.m6074h(it5Var) ? 4 : 2);
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            se7 se7Var = it5Var.f15170g;
            ef5 ef5VarM9511j2 = s05.m9511j(se7Var, se7Var.getValue(), k93Var, 0, 0);
            se7 se7Var2 = it5Var.f15168e;
            ef5 ef5VarM9511j3 = s05.m9511j(se7Var2, se7Var2.getValue(), k93Var, 0, 0);
            qx7 qx7VarM1626a = c84.m1626a(k93Var);
            boolean zM6070f3 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
            Object objM6051Q3 = k93Var.m6051Q();
            Object obj2 = ti1.f33974a;
            if (zM6070f3 || objM6051Q3 == obj2) {
                objM6051Q3 = ov6.m8183k(gs1.class, qx7VarM1626a, null, null, k93Var);
            }
            Object obj3 = (gs1) objM6051Q3;
            boolean zM6074h = k93Var.m6074h(obj3) | ((i2 & 14) == 4 || k93Var.m6074h(it5Var));
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h || objM6051Q4 == obj2) {
                objM6051Q4 = new iw3(obj3, it5Var, (byte) 11);
                k93Var.m6083l0(objM6051Q4);
            }
            w73 w73VarM2476R = ds7.m2476R((m83) objM6051Q4, k93Var);
            se7 se7Var3 = it5Var.f15180q;
            ef5 ef5VarM9511j4 = s05.m9511j(se7Var3, se7Var3.getValue(), k93Var, 0, 0);
            long jM5801h = jo7.m5801h(4293059327L);
            long jM5801h2 = jo7.m5801h(4294951090L);
            Object objM6051Q5 = k93Var.m6051Q();
            if (objM6051Q5 == obj2) {
                objM6051Q5 = i15.m4847q(zl5.m13005E(new bc1(jM5801h), new bc1(jM5801h2)));
                k93Var.m6083l0(objM6051Q5);
            }
            ef5 ef5Var = (ef5) objM6051Q5;
            jg8 jg8VarM12565a = ya8.m12565a(((bc1) ((List) ef5Var.getValue()).get(0)).f2457a, x11.m11780Q(700, 0, null, 6), "c1", k93Var, 432, 8);
            jg8 jg8VarM12565a2 = ya8.m12565a(((bc1) ((List) ef5Var.getValue()).get(1)).f2457a, x11.m11780Q(700, 0, null, 6), "c2", k93Var, 432, 8);
            boolean zM6068e = k93Var.m6068e(((bc1) jg8VarM12565a.getValue()).f2457a) | k93Var.m6068e(((bc1) jg8VarM12565a2.getValue()).f2457a);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6068e) {
                obj = obj2;
            } else {
                obj = obj2;
                if (objM6051Q6 == obj) {
                }
                o01 o01Var = (o01) objM6051Q6;
                context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
                zM6070f = k93Var.m6070f((String) ef5VarM9511j4.getValue());
                objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == obj) {
                    str = (String) ef5VarM9511j4.getValue();
                    if (nl8.m7654p0(str)) {
                        str = "";
                    }
                    objM6051Q = C0863x8.m11977x(context, str);
                    k93Var.m6083l0(objM6051Q);
                }
                i80 i80VarM6447B = l14.m6447B((br3) objM6051Q, k93Var, 14);
                se7 se7Var4 = i80VarM6447B.f14042B;
                ef5VarM9511j = s05.m9511j(se7Var4, se7Var4.getValue(), k93Var, 0, 0);
                e42Var = (e42) k93Var.m6078j(oj1.f25525h);
                ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
                h80 h80Var = (h80) ef5VarM9511j.getValue();
                zM6070f2 = k93Var.m6070f(ef5VarM9511j) | k93Var.m6070f(e42Var) | k93Var.m6066d(ce4Var.ordinal()) | k93Var.m6070f(ef5VarM9511j4);
                objM6051Q2 = k93Var.m6051Q();
                if (!zM6070f2 || objM6051Q2 == obj) {
                    e42Var2 = e42Var;
                    objM6051Q2 = new C0157e5(e42Var2, ce4Var, jM5801h, jM5801h2, ef5VarM9511j, ef5Var, ef5VarM9511j4, null);
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    e42Var2 = e42Var;
                }
                ni0.m7556k((m83) objM6051Q2, k93Var, h80Var);
                sd5.m9743p(ob8.m7960d(lb5.f19503i, 1.0f), null, null, null, null, 0, jo7.m5801h(4279374354L), 0L, null, e72.m2831y(216441701, new zd1(e42Var2, jg8VarM12565a, ef5VarM9511j2, it5Var, o01Var, i80VarM6447B, w73VarM2476R, ef5VarM9511j3), k93Var), k93Var, 806879238);
            }
            bc1 bc1Var = (bc1) jg8VarM12565a.getValue();
            long j = bc1Var.f2457a;
            bc1 bc1Var2 = (bc1) jg8VarM12565a2.getValue();
            long j2 = bc1Var2.f2457a;
            objM6051Q6 = new oo4(zl5.m13005E(bc1Var, bc1Var2), null, 0L, 9187343239835811840L, 0);
            k93Var.m6083l0(objM6051Q6);
            o01 o01Var2 = (o01) objM6051Q6;
            context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
            zM6070f = k93Var.m6070f((String) ef5VarM9511j4.getValue());
            objM6051Q = k93Var.m6051Q();
            if (zM6070f) {
                str = (String) ef5VarM9511j4.getValue();
                if (nl8.m7654p0(str)) {
                    str = "";
                }
                objM6051Q = C0863x8.m11977x(context, str);
                k93Var.m6083l0(objM6051Q);
            } else {
                str = (String) ef5VarM9511j4.getValue();
                if (nl8.m7654p0(str)) {
                    str = "";
                }
                objM6051Q = C0863x8.m11977x(context, str);
                k93Var.m6083l0(objM6051Q);
            }
            i80 i80VarM6447B2 = l14.m6447B((br3) objM6051Q, k93Var, 14);
            se7 se7Var5 = i80VarM6447B2.f14042B;
            ef5VarM9511j = s05.m9511j(se7Var5, se7Var5.getValue(), k93Var, 0, 0);
            e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
            h80 h80Var2 = (h80) ef5VarM9511j.getValue();
            zM6070f2 = k93Var.m6070f(ef5VarM9511j) | k93Var.m6070f(e42Var) | k93Var.m6066d(ce4Var.ordinal()) | k93Var.m6070f(ef5VarM9511j4);
            objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2) {
                e42Var2 = e42Var;
                objM6051Q2 = new C0157e5(e42Var2, ce4Var, jM5801h, jM5801h2, ef5VarM9511j, ef5Var, ef5VarM9511j4, null);
                k93Var.m6083l0(objM6051Q2);
            } else {
                e42Var2 = e42Var;
                objM6051Q2 = new C0157e5(e42Var2, ce4Var, jM5801h, jM5801h2, ef5VarM9511j, ef5Var, ef5VarM9511j4, null);
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7556k((m83) objM6051Q2, k93Var, h80Var2);
            sd5.m9743p(ob8.m7960d(lb5.f19503i, 1.0f), null, null, null, null, 0, jo7.m5801h(4279374354L), 0L, null, e72.m2831y(216441701, new zd1(e42Var2, jg8VarM12565a, ef5VarM9511j2, it5Var, o01Var2, i80VarM6447B2, w73VarM2476R, ef5VarM9511j3), k93Var), k93Var, 806879238);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new qs5(it5Var, i, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static final qt7 m12529g(float[] fArr, mo1 mo1Var, AbstractList abstractList, float f, float f2) {
        float f3;
        int i;
        List listM13004D;
        nt1 nt1VarM49c;
        mo1 mo1Var2;
        float f4 = 1.0f;
        Float fValueOf = Float.valueOf(1.0f);
        qt7 qt7Var = null;
        if (fArr.length < 6) {
            fr2.m3618q("Polygons must have at least 3 vertices");
            return null;
        }
        int i2 = 2;
        int i3 = 1;
        if (fArr.length % 2 == 1) {
            fr2.m3618q("The vertices array should have even size");
            return null;
        }
        if (abstractList != null && (abstractList.size() << 1) != fArr.length) {
            fr2.m3618q("perVertexRounding list should be either null or the same size as the number of vertices (vertices.size / 2)");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = fArr.length / 2;
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        int i5 = 0;
        while (i5 < length) {
            mo1 mo1Var3 = (abstractList == null || (mo1Var2 = (mo1) abstractList.get(i5)) == null) ? mo1Var : mo1Var2;
            int i6 = (((i5 + length) - 1) % length) << 1;
            int i7 = i5 + 1;
            int i8 = (i7 % length) << 1;
            int i9 = i5 << 1;
            arrayList2.add(new kt7(xw2.m12326a(fArr[i6], fArr[i6 + 1]), xw2.m12326a(fArr[i9], fArr[i9 + 1]), xw2.m12326a(fArr[i8], fArr[i8 + 1]), mo1Var3));
            i5 = i7;
            f4 = f4;
        }
        float f5 = f4;
        s04 s04VarM7740D = nv4.m7740D(0, length);
        ArrayList arrayList3 = new ArrayList(yb1.m12566V(s04VarM7740D, 10));
        Iterator it = s04VarM7740D.iterator();
        while (true) {
            f3 = 0.0f;
            if (!((r04) it).f29677k) {
                break;
            }
            int iNextInt = ((l04) it).nextInt();
            int i10 = (iNextInt + 1) % length;
            float f6 = ((kt7) arrayList2.get(iNextInt)).f18583g + ((kt7) arrayList2.get(i10)).f18583g;
            float fM6390c = ((kt7) arrayList2.get(i10)).m6390c() + ((kt7) arrayList2.get(iNextInt)).m6390c();
            int i11 = iNextInt << 1;
            float f7 = fArr[i11];
            float f8 = fArr[i11 + 1];
            int i12 = i10 << 1;
            float f9 = f7 - fArr[i12];
            float f10 = f8 - fArr[i12 + 1];
            float f11 = hh9.f12826b;
            float fSqrt = (float) Math.sqrt((f10 * f10) + (f9 * f9));
            arrayList3.add(f6 > fSqrt ? new ox5(Float.valueOf(fSqrt / f6), Float.valueOf(0.0f)) : fM6390c > fSqrt ? new ox5(fValueOf, Float.valueOf((fSqrt - f6) / (fM6390c - f6))) : new ox5(fValueOf, fValueOf));
        }
        for (int i13 = 0; i13 < length; i13 = i + 1) {
            float[] fArrCopyOf = new float[i2];
            int i14 = i4;
            int i15 = i14;
            while (i14 < i2) {
                qt7 qt7Var2 = qt7Var;
                ox5 ox5Var = (ox5) arrayList3.get((((i13 + length) - 1) + i14) % length);
                int i16 = i4;
                float f12 = f3;
                int i17 = i2;
                float fM8174b = ov6.m8174b(((kt7) arrayList2.get(i13)).m6390c(), ((kt7) arrayList2.get(i13)).f18583g, ((Number) ox5Var.f26457j).floatValue(), ((kt7) arrayList2.get(i13)).f18583g * ((Number) ox5Var.f26456i).floatValue());
                int i18 = i15 + 1;
                if (fArrCopyOf.length < i18) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, Math.max(i18, (fArrCopyOf.length * 3) / 2));
                }
                fArrCopyOf[i15] = fM8174b;
                i14++;
                f3 = f12;
                i15 = i18;
                fArrCopyOf = fArrCopyOf;
                i4 = i16;
                qt7Var = qt7Var2;
                i2 = i17;
            }
            int i19 = i2;
            qt7 qt7Var3 = qt7Var;
            int i20 = i4;
            float f13 = f3;
            kt7 kt7Var = (kt7) arrayList2.get(i13);
            if (i15 > 0) {
                float f14 = fArrCopyOf[i20];
                if (i3 < i15) {
                    float f15 = fArrCopyOf[i3];
                    long j = kt7Var.f18581e;
                    long j2 = kt7Var.f18580d;
                    int i21 = i3;
                    float f16 = kt7Var.f18582f;
                    ArrayList arrayList4 = arrayList;
                    long j3 = kt7Var.f18578b;
                    float fMin = Math.min(f14, f15);
                    float f17 = kt7Var.f18583g;
                    if (f17 < 1.0E-4f || fMin < 1.0E-4f || f16 < 1.0E-4f) {
                        i = i13;
                        kt7Var.f18584h = j3;
                        float fM12284s = xo4.m12284s(j3);
                        float fM12285t = xo4.m12285t(j3);
                        float fM12284s2 = xo4.m12284s(j3);
                        float fM12285t2 = xo4.m12285t(j3);
                        listM13004D = zl5.m13004D(a25.m49c(fM12284s, fM12285t, hh9.m4537b(fM12284s, fM12284s2, 0.33333334f), hh9.m4537b(fM12285t, fM12285t2, 0.33333334f), hh9.m4537b(fM12284s, fM12284s2, 0.6666667f), hh9.m4537b(fM12285t, fM12285t2, 0.6666667f), fM12284s2, fM12285t2));
                    } else {
                        float fMin2 = Math.min(fMin, f17);
                        float fM6389a = kt7Var.m6389a(f14);
                        float fM6389a2 = kt7Var.m6389a(f15);
                        float f18 = (f16 * fMin2) / f17;
                        float f19 = hh9.f12826b;
                        int i22 = i13;
                        float fSqrt2 = (float) Math.sqrt((fMin2 * fMin2) + (f18 * f18));
                        long jM12273h = xo4.m12273h(2.0f, xo4.m12291z(j2, j));
                        float fM12277l = xo4.m12277l(jM12273h);
                        if (fM12277l <= f13) {
                            fr2.m3618q("Can't get the direction of a 0-length vector");
                            return qt7Var3;
                        }
                        kt7Var.f18584h = xo4.m12291z(j3, xo4.m12264D(fSqrt2, xo4.m12273h(fM12277l, jM12273h)));
                        long jM12291z = xo4.m12291z(j3, xo4.m12264D(fMin2, j2));
                        long jM12291z2 = xo4.m12291z(j3, xo4.m12264D(fMin2, j));
                        nt1 nt1VarM6388b = kt7.m6388b(fMin2, fM6389a, kt7Var.f18578b, kt7Var.f18577a, jM12291z, jM12291z2, kt7Var.f18584h, f18);
                        nt1 nt1VarM6388b2 = kt7.m6388b(fMin2, fM6389a2, kt7Var.f18578b, kt7Var.f18579c, jM12291z2, jM12291z, kt7Var.f18584h, f18);
                        float fM7703a = nt1VarM6388b2.m7703a();
                        float fM7704b = nt1VarM6388b2.m7704b();
                        float[] fArr2 = nt1VarM6388b2.f24338a;
                        nt1 nt1VarM49c2 = a25.m49c(fM7703a, fM7704b, fArr2[4], fArr2[5], fArr2[i19], fArr2[3], fArr2[i20], fArr2[i21]);
                        float fM12284s3 = xo4.m12284s(kt7Var.f18584h);
                        float fM12285t3 = xo4.m12285t(kt7Var.f18584h);
                        float fM7703a2 = nt1VarM6388b.m7703a();
                        float fM7704b2 = nt1VarM6388b.m7704b();
                        float[] fArr3 = nt1VarM49c2.f24338a;
                        float f20 = fArr3[i20];
                        float f21 = fArr3[i21];
                        float f22 = fM7703a2 - fM12284s3;
                        float f23 = fM7704b2 - fM12285t3;
                        long jM4536a = hh9.m4536a(f22, f23);
                        float f24 = f20 - fM12284s3;
                        float f25 = f21 - fM12285t3;
                        i = i22;
                        long jM4536a2 = hh9.m4536a(f24, f25);
                        long jM12326a = xw2.m12326a(-xo4.m12285t(jM4536a), xo4.m12284s(jM4536a));
                        long jM12326a2 = xw2.m12326a(-xo4.m12285t(jM4536a2), xo4.m12284s(jM4536a2));
                        int i23 = (xo4.m12285t(jM12326a) * f25) + (xo4.m12284s(jM12326a) * f24) >= f13 ? i21 : i20;
                        float fM12274i = xo4.m12274i(jM4536a, jM4536a2);
                        if (fM12274i > 0.999f) {
                            nt1VarM49c = a25.m49c(fM7703a2, fM7704b2, hh9.m4537b(fM7703a2, f20, 0.33333334f), hh9.m4537b(fM7704b2, f21, 0.33333334f), hh9.m4537b(fM7703a2, f20, 0.6666667f), hh9.m4537b(fM7704b2, f21, 0.6666667f), f20, f21);
                        } else {
                            float f26 = f5 - fM12274i;
                            float fSqrt3 = (((((float) Math.sqrt(2.0f * f26)) - ((float) Math.sqrt(f5 - (fM12274i * fM12274i)))) * ((((float) Math.sqrt((f23 * f23) + (f22 * f22))) * 4.0f) / 3.0f)) / f26) * (i23 != 0 ? f5 : -1.0f);
                            nt1VarM49c = a25.m49c(fM7703a2, fM7704b2, (xo4.m12284s(jM12326a) * fSqrt3) + fM7703a2, (xo4.m12285t(jM12326a) * fSqrt3) + fM7704b2, f20 - (xo4.m12284s(jM12326a2) * fSqrt3), f21 - (xo4.m12285t(jM12326a2) * fSqrt3), f20, f21);
                        }
                        listM13004D = zl5.m13005E(nt1VarM6388b, nt1VarM49c, nt1VarM49c2);
                    }
                    arrayList4.add(listM13004D);
                    f3 = f13;
                    arrayList = arrayList4;
                    arrayList3 = arrayList3;
                    arrayList2 = arrayList2;
                    i4 = i20;
                    qt7Var = qt7Var3;
                    i3 = i21;
                    i2 = i19;
                }
            }
            fr2.m3616o("Index must be between 0 and size");
            return qt7Var3;
        }
        ArrayList arrayList5 = arrayList;
        int i24 = i2;
        qt7 qt7Var4 = qt7Var;
        int i25 = i3;
        int i26 = i4;
        float f27 = f3;
        ArrayList arrayList6 = new ArrayList();
        int i27 = i26;
        while (i27 < length) {
            int i28 = i27 + 1;
            int i29 = i28 % length;
            int i30 = i27 << 1;
            long jM12326a3 = xw2.m12326a(fArr[i30], fArr[i30 + 1]);
            int i31 = (((i27 + length) - 1) % length) << 1;
            long jM12326a4 = xw2.m12326a(fArr[i31], fArr[i31 + 1]);
            int i32 = i29 << 1;
            long jM12326a5 = xw2.m12326a(fArr[i32], fArr[i32 + 1]);
            float f28 = hh9.f12826b;
            long jM12288w = xo4.m12288w(jM12326a3, jM12326a4);
            long jM12288w2 = xo4.m12288w(jM12326a5, jM12326a3);
            arrayList6.add(new it2((List) arrayList5.get(i27), (xo4.m12285t(jM12288w2) * xo4.m12284s(jM12288w)) - (xo4.m12284s(jM12288w2) * xo4.m12285t(jM12288w)) > f27 ? i25 : i26));
            float fM7703a3 = ((nt1) xb1.m12067r0((List) arrayList5.get(i27))).m7703a();
            float fM7704b3 = ((nt1) xb1.m12067r0((List) arrayList5.get(i27))).m7704b();
            float f29 = ((nt1) xb1.m12058i0((List) arrayList5.get(i29))).f24338a[i26];
            float f30 = ((nt1) xb1.m12058i0((List) arrayList5.get(i29))).f24338a[i25];
            arrayList6.add(new jt2(zl5.m13004D(a25.m49c(fM7703a3, fM7704b3, hh9.m4537b(fM7703a3, f29, 0.33333334f), hh9.m4537b(fM7704b3, f30, 0.33333334f), hh9.m4537b(fM7703a3, f29, 0.6666667f), hh9.m4537b(fM7704b3, f30, 0.6666667f), f29, f30))));
            i27 = i28;
        }
        long jM12542t = (f == Float.MIN_VALUE || f2 == Float.MIN_VALUE) ? m12542t(fArr) : xw2.m12326a(f, f2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM12542t >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM12542t & 4294967295L));
        if (arrayList6.size() < i24) {
            fr2.m3618q("Polygons must have at least 2 features");
            return qt7Var4;
        }
        bp4 bp4VarM13037p = zl5.m13037p();
        int size = arrayList6.size();
        int i33 = i26;
        while (i33 < size) {
            Object obj = arrayList6.get(i33);
            i33++;
            for (nt1 nt1Var : ((lt2) obj).f20364a) {
                bp4VarM13037p.add(Float.valueOf(nt1Var.f24338a[i26]));
                bp4VarM13037p.add(Float.valueOf(nt1Var.f24338a[i25]));
            }
        }
        float[] fArrM12038R0 = xb1.m12038R0(zl5.m13034m(bp4VarM13037p));
        if (Float.isNaN(fIntBitsToFloat)) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (m12542t(fArrM12038R0) >> 32));
        }
        if (Float.isNaN(fIntBitsToFloat2)) {
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (m12542t(fArrM12038R0) & 4294967295L));
        }
        return new qt7(arrayList6, xw2.m12326a(fIntBitsToFloat, fIntBitsToFloat2));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f3  */
    /* JADX INFO: renamed from: h */
    public static final void m12530h(String str, lx8 lx8Var, int i, boolean z, k93 k93Var, int i2) {
        C0769up c0769up;
        Object objM6051Q;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-56551092);
        int i3 = i2 | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6070f(lx8Var) ? 32 : 16);
        if (k93Var2.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            Object objM6051Q2 = k93Var2.m6051Q();
            float f = 0.0f;
            C0769up c0769up2 = ti1.f33974a;
            if (objM6051Q2 == c0769up2) {
                objM6051Q2 = i15.m4847q(Float.valueOf(0.0f));
                k93Var2.m6083l0(objM6051Q2);
            }
            ef5 ef5Var = (ef5) objM6051Q2;
            cy3 cy3VarM5787J = jo7.m5787J("marquee", k93Var2, 0);
            float f2 = -1.0f;
            if (!z) {
                f2 = 0.0f;
                f = -1.0f;
            }
            by3 by3VarM5806m = jo7.m5806m(cy3VarM5787J, f2, f, x11.m11767B(x11.m11780Q(i, 0, cf2.f4166c, 2), an7.f1112i, 0L, 4), "offset", k93Var2, 28680, 0);
            kx0 kx0Var = fv7.f10117v;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7980x = ob8.m7980x(lb5Var, kx0Var, true);
            boolean zM6070f = k93Var2.m6070f(by3VarM5806m);
            Object objM6051Q3 = k93Var2.m6051Q();
            if (zM6070f) {
                c0769up = c0769up2;
            } else {
                c0769up = c0769up2;
                if (objM6051Q3 == c0769up) {
                }
                ob5 ob5VarM12788B = z14.m12788B(ob5VarM7980x, (y73) objM6051Q3);
                cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10114s, k93Var2, 0);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM12788B);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                objM6051Q = k93Var2.m6051Q();
                if (objM6051Q == c0769up) {
                    objM6051Q = new a53(ef5Var, (byte) 24);
                    k93Var2.m6083l0(objM6051Q);
                }
                int i4 = i3 & 14;
                int i5 = ((i3 << 18) & 29360128) | 27648;
                pw8.m8565b(str, ds7.m2470L(lb5Var, (y73) objM6051Q), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, lx8Var, k93Var, i4 | 48, i5, 106492);
                pw8.m8565b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, lx8Var, k93Var, i4, i5, 106494);
                k93Var2 = k93Var;
                k93Var2.m6090p(true);
            }
            objM6051Q3 = new mw4(by3VarM5806m, ef5Var, (byte) 18);
            k93Var2.m6083l0(objM6051Q3);
            ob5 ob5VarM12788B2 = z14.m12788B(ob5VarM7980x, (y73) objM6051Q3);
            cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10114s, k93Var2, 0);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM12788B2);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a2);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l2);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode2));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P2);
            objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == c0769up) {
                objM6051Q = new a53(ef5Var, (byte) 24);
                k93Var2.m6083l0(objM6051Q);
            }
            int i6 = i3 & 14;
            int i7 = ((i3 << 18) & 29360128) | 27648;
            pw8.m8565b(str, ds7.m2470L(lb5Var, (y73) objM6051Q), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, lx8Var, k93Var, i6 | 48, i7, 106492);
            pw8.m8565b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, lx8Var, k93Var, i6, i7, 106494);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new us5(str, lx8Var, i, z, i2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m12531i(int i, k93 k93Var) {
        k93Var.m6067d0(-1137334343);
        if (k93Var.m6053T(i & 1, i != 0)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            ob5 ob5VarM2814h = e72.m2814h(kf2.m6216A(ob8.m7970n(lb5Var, 90.0f), null, k93Var, 6, 1), ot7.f26218a);
            long jM5801h = jo7.m5801h(4281084972L);
            nk3 nk3Var = e65.f7205r;
            qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, jM5801h, nk3Var), k93Var, 0);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 12.0f));
            qz0.m9034a(C0863x8.m11969p(e72.m2814h(kf2.m6216A(ob8.m7974r(ob8.m7964h(lb5Var, 12.0f), 70.0f), null, k93Var, 6, 1), ot7.m8136b(4.0f)), jo7.m5801h(4281084972L), nk3Var), k93Var, 0);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 4.0f));
            qz0.m9034a(C0863x8.m11969p(e72.m2814h(kf2.m6216A(ob8.m7974r(ob8.m7964h(lb5Var, 12.0f), 40.0f), null, k93Var, 6, 1), ot7.m8136b(4.0f)), jo7.m5801h(4281084972L), nk3Var), k93Var, 0);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new yi5(i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m12532j(it5 it5Var, o01 o01Var, i80 i80Var, w73 w73Var, k93 k93Var, int i) {
        int i2;
        C0769up c0769up;
        it5 it5Var2 = it5Var;
        k93Var.m6067d0(1732578091);
        int i3 = i | (k93Var.m6074h(it5Var2) ? 4 : 2) | (k93Var.m6070f(o01Var) ? 32 : 16) | (k93Var.m6070f(i80Var) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024);
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            se7 se7Var = it5Var2.f15173j;
            ef5 ef5VarM9511j = s05.m9511j(se7Var, se7Var.getValue(), k93Var, 0, 0);
            se7 se7Var2 = it5Var2.f15175l;
            ef5 ef5VarM9511j2 = s05.m9511j(se7Var2, se7Var2.getValue(), k93Var, 0, 0);
            se7 se7Var3 = it5Var2.f15180q;
            ef5 ef5VarM9511j3 = s05.m9511j(se7Var3, se7Var3.getValue(), k93Var, 0, 0);
            se7 se7Var4 = it5Var2.f15177n;
            ef5 ef5VarM9511j4 = s05.m9511j(se7Var4, se7Var4.getValue(), k93Var, 0, 0);
            se7 se7Var5 = it5Var2.f15182s;
            ef5 ef5VarM9511j5 = s05.m9511j(se7Var5, se7Var5.getValue(), k93Var, 0, 0);
            String str = (String) ef5VarM9511j.getValue();
            String str2 = (String) ef5VarM9511j2.getValue();
            String str3 = (String) ef5VarM9511j3.getValue();
            pg9 pg9Var = (pg9) ef5VarM9511j4.getValue();
            int i4 = i3 & 14;
            boolean z = i4 == 4 || k93Var.m6074h(it5Var2);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (z || objM6051Q == c0769up2) {
                i2 = i4;
                c0769up = c0769up2;
                bt5 bt5Var = new bt5(1, it5Var, it5.class, "onNameChange", "onNameChange(Ljava/lang/String;)V", 0, (byte) 0);
                it5Var2 = it5Var;
                k93Var.m6083l0(bt5Var);
                objM6051Q = bt5Var;
            } else {
                i2 = i4;
                c0769up = c0769up2;
            }
            y73 y73Var = (y73) ((x83) objM6051Q);
            boolean z2 = i2 == 4 || k93Var.m6074h(it5Var2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (z2 || objM6051Q2 == c0769up) {
                objM6051Q2 = new ps5(it5Var2, (byte) 1);
                k93Var.m6083l0(objM6051Q2);
            }
            m12533k(str, str2, str3, pg9Var, o01Var, i80Var, y73Var, (y73) objM6051Q2, w73Var, ((Boolean) ef5VarM9511j5.getValue()).booleanValue(), k93Var, ((i3 << 9) & 516096) | ((i3 << 15) & 234881024));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d20((Object) it5Var, (Object) o01Var, (Object) i80Var, w73Var, i, (byte) 23);
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:130:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:134:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:137:0x0600  */
    /* JADX WARN: Code duplicated, block: B:142:0x060d  */
    /* JADX INFO: renamed from: k */
    public static final void m12533k(final String str, final String str2, final String str3, pg9 pg9Var, final o01 o01Var, final i80 i80Var, final y73 y73Var, y73 y73Var2, final w73 w73Var, final boolean z, k93 k93Var, final int i) {
        k93 k93Var2;
        boolean z2;
        String strM2880a;
        nk3 nk3Var;
        mt7 mt7Var;
        int i2;
        k93 k93Var3;
        boolean z3;
        String strM2880a2;
        long jM5801h;
        long j;
        boolean z4;
        Object objM6051Q;
        ef5 ef5Var;
        boolean zM6070f;
        Object objM6051Q2;
        final pg9 pg9Var2 = pg9Var;
        final y73 y73Var3 = y73Var2;
        nk3 nk3Var2 = e65.f7205r;
        mx0 mx0Var = fv7.f10109n;
        k93Var.m6067d0(-1058335289);
        int i3 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6070f(str2) ? 32 : 16) | (k93Var.m6070f(str3) ? 256 : 128) | (k93Var.m6070f(pg9Var2) ? 2048 : 1024) | (k93Var.m6070f(o01Var) ? 16384 : 8192) | (k93Var.m6070f(i80Var) ? 131072 : 65536) | (k93Var.m6074h(y73Var) ? 1048576 : 524288) | (k93Var.m6074h(y73Var3) ? 8388608 : 4194304) | (k93Var.m6074h(w73Var) ? 67108864 : 33554432) | (k93Var.m6072g(z) ? 536870912 : 268435456);
        if (k93Var.m6053T(i3 & 1, (i3 & 306783379) != 306783378)) {
            jy7 jy7VarM6740H = ld0.m6740H(k93Var);
            kz2 kz2Var = (kz2) k93Var.m6078j(oj1.f25526i);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM5463s = j15.m5463s(ob8.m7960d(lb5Var, 1.0f));
            boolean zM6074h = k93Var.m6074h(kz2Var);
            Object objM6051Q3 = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6074h || objM6051Q3 == c0769up) {
                objM6051Q3 = new n40(kz2Var, (byte) 1);
                k93Var.m6083l0(objM6051Q3);
            }
            ob5 ob5VarM1243a = bp8.m1243a(ob5VarM5463s, dc9.f5870a, (PointerInputEventHandler) objM6051Q3);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM1243a);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z5 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z5) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            ob5 ob5VarM7531R = ni0.m7531R(ld0.m6747Q(ob8.m7960d(lb5Var, 1.0f), jy7VarM6740H, false, 14), 24.0f, 0.0f, 2);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7531R);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            WeakHashMap weakHashMap = nn9.f24117w;
            xo4.m12268c(k93Var, yb4.m12570D(lb5Var, s05.m9513l(k93Var).f24123f));
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 85.0f));
            String strM2880a3 = ec4.m2880a((dl8) gj8.f11229G.getValue(), new Object[0], k93Var);
            long j2 = bc1.f2450d;
            pw8.m8565b(strM2880a3, null, j2, qu4.m8959o(16), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 15.0f));
            k93Var.m6065c0(1294071510);
            if (str.length() == 0) {
                z2 = false;
                strM2880a = ec4.m2880a((dl8) gk8.f11407l0.getValue(), new Object[0], k93Var);
            } else {
                z2 = false;
                strM2880a = str;
            }
            k93Var.m6090p(z2);
            pw8.m8565b(strM2880a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new lx8(o01Var, qu4.m8959o(27), p13.f26601m, cp4.m1996C(k93Var), 33554354), k93Var, 0, 0, 131070);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 32.0f));
            rp8 rp8Var = cj8.f4428I0;
            pw8.m8565b(ec4.m2880a((dl8) rp8Var.getValue(), new Object[0], k93Var), null, j2, qu4.m8959o(16), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            k93 k93Var4 = k93Var;
            xo4.m12268c(k93Var4, ob8.m7964h(lb5Var, 22.0f));
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 100.0f);
            boolean z6 = (i3 & 234881024) == 67108864;
            Object objM6051Q4 = k93Var4.m6051Q();
            if (z6 || objM6051Q4 == c0769up) {
                objM6051Q4 = new C0346jb(w73Var, (byte) 18);
                k93Var4.m6083l0(objM6051Q4);
            }
            ob5 ob5VarM2498q = ds7.m2498q(ob5VarM7970n, false, null, null, (w73) objM6051Q4, 15);
            s15 s15VarM9036c2 = qz0.m9036c(fv7.f10113r, false);
            int iHashCode3 = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l3 = k93Var4.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var4, ob5VarM2498q);
            k93Var4.m6071f0();
            if (k93Var4.f17469S) {
                k93Var4.m6080k(dc4Var);
            } else {
                k93Var4.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var4, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var4, qh1Var3, k93Var4);
            tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P3);
            if (nl8.m7654p0(str3)) {
                nk3Var = nk3Var2;
                k93Var4.m6065c0(1213488377);
                ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                mt7 mt7Var2 = ot7.f26218a;
                qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob5VarM7960d, mt7Var2), bc1.f2449c, nk3Var), k93Var4, 0);
                k93Var4.m6090p(false);
                mt7Var = mt7Var2;
            } else {
                k93Var4.m6065c0(1213043000);
                String strM2880a4 = ec4.m2880a((dl8) rp8Var.getValue(), new Object[0], k93Var4);
                ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
                mt7 mt7Var3 = ot7.f26218a;
                nk3Var = nk3Var2;
                vv6.m11118d(i80Var, strM2880a4, C0863x8.m11969p(e72.m2814h(ob5VarM7960d2, mt7Var3), bc1.f2449c, nk3Var), null, tm1.f34371a, 0.0f, null, k93Var4, ((i3 >> 15) & 14) | 24576, 104);
                k93Var4 = k93Var4;
                k93Var4.m6090p(false);
                mt7Var = mt7Var3;
            }
            if (z) {
                k93Var4.m6065c0(1213783032);
                k93 k93Var5 = k93Var4;
                la7.m6675a(ob8.m7970n(uz0.f36301a.m10834b(lb5Var, mx0Var), 24.0f), bc1.f2451e, 2.0f, 0L, 0, 0.0f, k93Var5, 432, 56);
                k93Var3 = k93Var5;
                k93Var3.m6090p(false);
                i2 = 0;
                z3 = true;
            } else {
                k93Var4.m6065c0(1214058746);
                ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 28.0f), mt7Var), jo7.m5801h(4281084972L), nk3Var), 2.0f, jo7.m5801h(4279374354L), mt7Var);
                s15 s15VarM9036c3 = qz0.m9036c(mx0Var, false);
                int iHashCode4 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l4 = k93Var4.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var4, ob5VarM6292o);
                k93Var4.m6071f0();
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(dc4Var);
                } else {
                    k93Var4.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var4, s15VarM9036c3);
                tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var4, qh1Var3, k93Var4);
                tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P4);
                pr3 pr3VarM8125e = e65.f7208u;
                if (pr3VarM8125e == null) {
                    or3 or3Var = new or3("Filled.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i4 = hi9.f12865a;
                    te8 te8Var = new te8(bc1.f2448b);
                    vk1 vk1Var = new vk1((byte) 14);
                    vk1Var.m11052F(3.0f, 17.25f);
                    vk1Var.m11060N(21.0f);
                    vk1Var.m11048B(3.75f);
                    vk1Var.m11049C(17.81f, 9.94f);
                    vk1Var.m11050D(-3.75f, -3.75f);
                    vk1Var.m11049C(3.0f, 17.25f);
                    vk1Var.m11064w();
                    vk1Var.m11052F(20.71f, 7.04f);
                    vk1Var.m11066y(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                    vk1Var.m11050D(-2.34f, -2.34f);
                    vk1Var.m11066y(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                    vk1Var.m11050D(-1.83f, 1.83f);
                    vk1Var.m11050D(3.75f, 3.75f);
                    vk1Var.m11050D(1.83f, -1.83f);
                    vk1Var.m11064w();
                    or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                    pr3VarM8125e = or3Var.m8125e();
                    e65.f7208u = pr3VarM8125e;
                }
                i2 = 0;
                k93 k93Var6 = k93Var4;
                lq3.m6935a(pr3VarM8125e, ec4.m2880a((dl8) xj8.f40481r.getValue(), new Object[0], k93Var4), ob8.m7970n(lb5Var, 14.0f), bc1.f2451e, k93Var6, 3456, 0);
                k93Var3 = k93Var6;
                z3 = true;
                k93Var3.m6090p(true);
                k93Var3.m6090p(false);
            }
            ov6.m8170A(k93Var3, z3, lb5Var, 32.0f, k93Var3);
            String strM2880a5 = ec4.m2880a((dl8) tj8.f34124a0.getValue(), new Object[i2], k93Var3);
            boolean z7 = (i3 & 3670016) == 1048576;
            Object objM6051Q5 = k93Var3.m6051Q();
            if (z7 || objM6051Q5 == c0769up) {
                objM6051Q5 = new C0534od(y73Var, (byte) 10);
                k93Var3.m6083l0(objM6051Q5);
            }
            k93 k93Var7 = k93Var3;
            m12525c(strM2880a5, str, (y73) objM6051Q5, ec4.m2880a((dl8) xj8.f40426K.getValue(), new Object[0], k93Var3), null, null, null, 0L, false, false, 6, k93Var7, (i3 << 3) & 112, 1008);
            xo4.m12268c(k93Var7, ob8.m7964h(lb5Var, 24.0f));
            pg9Var2 = pg9Var;
            boolean z8 = pg9Var2 instanceof og9;
            boolean z9 = z8 || (pg9Var2 instanceof mg9);
            boolean z10 = pg9Var2 instanceof lg9;
            if (z10) {
                k93Var7.m6065c0(1294180042);
                strM2880a2 = ec4.m2880a((dl8) oj8.f25601D.getValue(), new Object[0], k93Var7);
                k93Var7.m6090p(false);
            } else if (pg9Var2 instanceof kg9) {
                k93Var7.m6065c0(1294182967);
                strM2880a2 = ec4.m2880a((dl8) gj8.f11296w.getValue(), new Object[0], k93Var7);
                k93Var7.m6090p(false);
            } else if (z8) {
                k93Var7.m6065c0(1294186163);
                strM2880a2 = ec4.m2880a((dl8) gj8.f11298x.getValue(), new Object[0], k93Var7);
                k93Var7.m6090p(false);
            } else if (pg9Var2 instanceof mg9) {
                k93Var7.m6065c0(1294189802);
                k93Var7.m6090p(false);
                strM2880a2 = ((mg9) pg9Var2).f22220a;
            } else {
                k93Var7.m6065c0(1465209850);
                k93Var7.m6090p(false);
                strM2880a2 = null;
            }
            String str4 = strM2880a2;
            if (pg9Var2 instanceof kg9) {
                jM5801h = jo7.m5801h(4286695300L);
            } else {
                if (z8 || (pg9Var2 instanceof mg9)) {
                    jM5801h = jo7.m5801h(4293227379L);
                } else {
                    j = j2;
                }
                if ((i3 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objM6051Q = k93Var7.m6051Q();
                if (z4 || objM6051Q == c0769up) {
                    objM6051Q = i15.m4847q(str2);
                    k93Var7.m6083l0(objM6051Q);
                }
                ef5Var = (ef5) objM6051Q;
                String strM2880a6 = ec4.m2880a((dl8) gj8.f11290t.getValue(), new Object[0], k93Var7);
                String str5 = (String) ef5Var.getValue();
                zM6070f = k93Var7.m6070f(ef5Var) | ((i3 & 29360128) == 8388608);
                objM6051Q2 = k93Var7.m6051Q();
                if (!zM6070f || objM6051Q2 == c0769up) {
                    y73Var3 = y73Var2;
                    objM6051Q2 = new C0275hc(y73Var3, ef5Var, (byte) 1);
                    k93Var7.m6083l0(objM6051Q2);
                } else {
                    y73Var3 = y73Var2;
                }
                m12525c(strM2880a6, str5, (y73) objM6051Q2, "username", "@", e72.m2831y(1816750952, new pt3(pg9Var2, (byte) 14), k93Var7), str4, j, z10, z9, 7, k93Var7, 224256, 0);
                k93Var2 = k93Var7;
                xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 180.0f));
                k93Var2.m6090p(true);
                k93Var2.m6090p(true);
            }
            j = jM5801h;
            if ((i3 & 112) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            objM6051Q = k93Var7.m6051Q();
            if (z4) {
                objM6051Q = i15.m4847q(str2);
                k93Var7.m6083l0(objM6051Q);
            } else {
                objM6051Q = i15.m4847q(str2);
                k93Var7.m6083l0(objM6051Q);
            }
            ef5Var = (ef5) objM6051Q;
            String strM2880a7 = ec4.m2880a((dl8) gj8.f11290t.getValue(), new Object[0], k93Var7);
            String str6 = (String) ef5Var.getValue();
            zM6070f = k93Var7.m6070f(ef5Var) | ((i3 & 29360128) == 8388608);
            objM6051Q2 = k93Var7.m6051Q();
            if (zM6070f) {
                y73Var3 = y73Var2;
                objM6051Q2 = new C0275hc(y73Var3, ef5Var, (byte) 1);
                k93Var7.m6083l0(objM6051Q2);
            } else {
                y73Var3 = y73Var2;
                objM6051Q2 = new C0275hc(y73Var3, ef5Var, (byte) 1);
                k93Var7.m6083l0(objM6051Q2);
            }
            m12525c(strM2880a7, str6, (y73) objM6051Q2, "username", "@", e72.m2831y(1816750952, new pt3(pg9Var2, (byte) 14), k93Var7), str4, j, z10, z9, 7, k93Var7, 224256, 0);
            k93Var2 = k93Var7;
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 180.0f));
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(str, str2, str3, pg9Var2, o01Var, i80Var, y73Var, y73Var3, w73Var, z, i) { // from class: ss5

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f32801i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f32802j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ String f32803k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ pg9 f32804l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ o01 f32805m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ i80 f32806n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ y73 f32807o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ y73 f32808p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ w73 f32809q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ boolean f32810r;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    y95.m12533k(this.f32801i, this.f32802j, this.f32803k, this.f32804l, this.f32805m, this.f32806n, this.f32807o, this.f32808p, this.f32809q, this.f32810r, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m12534l(it5 it5Var, k93 k93Var, int i) {
        C0769up c0769up;
        int i2;
        it5 it5Var2 = it5Var;
        it5Var2.getClass();
        k93Var.m6067d0(1442494131);
        int i3 = (k93Var.m6074h(it5Var2) ? 4 : 2) | i;
        if (k93Var.m6053T(i3 & 1, (i3 & 3) != 2)) {
            se7 se7Var = it5Var2.f15186w;
            ef5 ef5VarM9511j = s05.m9511j(se7Var, se7Var.getValue(), k93Var, 0, 0);
            se7 se7Var2 = it5Var2.f15189z;
            ef5 ef5VarM9511j2 = s05.m9511j(se7Var2, se7Var2.getValue(), k93Var, 0, 0);
            se7 se7Var3 = it5Var2.f15159B;
            ef5 ef5VarM9511j3 = s05.m9511j(se7Var3, se7Var3.getValue(), k93Var, 0, 0);
            se7 se7Var4 = it5Var2.f15161D;
            ef5 ef5VarM9511j4 = s05.m9511j(se7Var4, se7Var4.getValue(), k93Var, 0, 0);
            List list = (List) ef5VarM9511j.getValue();
            Set set = (Set) ef5VarM9511j2.getValue();
            String str = (String) ef5VarM9511j3.getValue();
            boolean zBooleanValue = ((Boolean) ef5VarM9511j4.getValue()).booleanValue();
            int i4 = i3 & 14;
            boolean z = i4 == 4 || k93Var.m6074h(it5Var2);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (z || objM6051Q == c0769up2) {
                c0769up = c0769up2;
                i2 = i4;
                bt5 bt5Var = new bt5(1, it5Var2, it5.class, "onSearchQueryChange", "onSearchQueryChange(Ljava/lang/String;)V", 0, (byte) 1);
                k93Var.m6083l0(bt5Var);
                objM6051Q = bt5Var;
            } else {
                i2 = i4;
                c0769up = c0769up2;
            }
            y73 y73Var = (y73) ((x83) objM6051Q);
            boolean z2 = i2 == 4 || k93Var.m6074h(it5Var2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (z2 || objM6051Q2 == c0769up) {
                objM6051Q2 = new bt5(1, it5Var2, it5.class, "toggleArtistSelection", "toggleArtistSelection(Ljava/lang/String;)V", 0, (byte) 2);
                k93Var.m6083l0(objM6051Q2);
            }
            m12535m(list, set, str, zBooleanValue, y73Var, (y73) ((x83) objM6051Q2), k93Var, 0);
        } else {
            it5Var2 = it5Var2;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new qs5(it5Var2, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m12535m(List list, Set set, String str, boolean z, y73 y73Var, y73 y73Var2, k93 k93Var, int i) {
        C0964zz c0964zz;
        Object co1Var;
        k93Var.m6067d0(-2051033446);
        int i2 = i | (k93Var.m6070f(list) ? 4 : 2) | (k93Var.m6070f(set) ? 32 : 16) | (k93Var.m6070f(str) ? 256 : 128) | (k93Var.m6072g(z) ? 2048 : 1024) | (k93Var.m6074h(y73Var) ? 16384 : 8192) | (k93Var.m6074h(y73Var2) ? 131072 : 65536);
        if (k93Var.m6053T(i2 & 1, (74899 & i2) != 74898)) {
            kz2 kz2Var = (kz2) k93Var.m6078j(oj1.f25526i);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM5463s = j15.m5463s(ob8.m7960d(lb5Var, 1.0f));
            boolean zM6074h = k93Var.m6074h(kz2Var);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6074h || objM6051Q == obj) {
                objM6051Q = new n40(kz2Var, (byte) 2);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM1243a = bp8.m1243a(ob5VarM5463s, dc9.f5870a, (PointerInputEventHandler) objM6051Q);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM1243a);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            od3 od3Var = new od3();
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            iw5 iw5Var = new iw5(24.0f, 32.0f, 24.0f, 180.0f);
            C0964zz c0964zz2 = new C0964zz(16.0f, true, new fr2((byte) 3));
            C0964zz c0964zz3 = new C0964zz(24.0f, true, new fr2((byte) 3));
            boolean z2 = ((i2 & 896) == 256) | ((57344 & i2) == 16384) | ((i2 & 7168) == 2048) | ((i2 & 14) == 4) | ((i2 & 112) == 32) | ((i2 & 458752) == 131072);
            Object objM6051Q2 = k93Var.m6051Q();
            if (z2 || objM6051Q2 == obj) {
                c0964zz = c0964zz3;
                co1Var = new co1(z, list, str, y73Var, set, y73Var2);
                k93Var.m6083l0(co1Var);
            } else {
                co1Var = objM6051Q2;
                c0964zz = c0964zz3;
            }
            fy5.m3816e(od3Var, ob5VarM7960d, null, iw5Var, c0964zz, c0964zz2, null, false, null, (y73) co1Var, k93Var, 1769520, 916);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new is1(list, set, str, z, y73Var, y73Var2, i);
        }
    }

    /* JADX INFO: renamed from: n */
    public static final void m12536n(o01 o01Var, ob5 ob5Var, k93 k93Var, int i, int i2) {
        ob5 ob5Var2;
        int i3;
        ob5 ob5Var3;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-837127275);
        int i4 = i | (k93Var2.m6070f(o01Var) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            ob5Var2 = ob5Var;
        } else {
            ob5Var2 = ob5Var;
            i3 = i4 | (k93Var2.m6070f(ob5Var2) ? 32 : 16);
        }
        if (k93Var2.m6053T(i3 & 1, (i3 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5Var4 = i5 != 0 ? lb5Var : ob5Var2;
            ob5 ob5VarM7531R = ni0.m7531R(ob5Var4, 24.0f, 0.0f, 2);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            String strM2880a = ec4.m2880a((dl8) cj8.f4429J.getValue(), new Object[0], k93Var2);
            ob5 ob5Var5 = ob5Var4;
            long j = bc1.f2450d;
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            long jM8959o = qu4.m8959o(16);
            p13 p13Var = p13.f26601m;
            pw8.m8565b(strM2880a, null, j, jM8959o, null, p13Var, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 1597824, 0, 261930);
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 24.0f));
            k93Var2.m6065c0(374962221);
            C0624qt c0624qt = new C0624qt();
            c0624qt.m8930b(jd4.m5641b(mc4.f21337Id, new Object[0]));
            k93Var2.m6065c0(374965546);
            int iM8932d = c0624qt.m8932d(new ff8(o01Var));
            try {
                c0624qt.m8930b(ec4.m2880a((dl8) gk8.f11420s.getValue(), new Object[0], k93Var2));
                c0624qt.m8931c(iM8932d);
                k93Var2.m6090p(false);
                c0624qt.m8930b(ec4.m2880a((dl8) tk8.f34248N.getValue(), new Object[0], k93Var2));
                C0699st c0699stM8933e = c0624qt.m8933e();
                k93Var2.m6090p(false);
                pw8.m8566c(c0699stM8933e, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, new lx8(bc1.f2451e, qu4.m8959o(26), p13Var, null, cp4.m1996C(k93Var2), 0L, null, null, 3, 0, qu4.m8959o(36), null, 16613336), k93Var2, 0, 0, 262142);
                k93Var2 = k93Var2;
                k93Var2.m6090p(true);
                ob5Var3 = ob5Var5;
            } catch (Throwable th) {
                c0624qt.m8931c(iM8932d);
                throw th;
            }
        } else {
            k93Var2.m6056W();
            ob5Var3 = ob5Var2;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ce1(o01Var, ob5Var3, i, i2, (byte) 7);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final void m12537o(List list, o01 o01Var, boolean z, k93 k93Var, int i) {
        list.getClass();
        o01Var.getClass();
        k93Var.m6067d0(462300130);
        int i2 = (k93Var.m6070f(list) ? 4 : 2) | i | (k93Var.m6070f(o01Var) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            yb4.m12575e(Boolean.valueOf(z), null, x11.m11780Q(350, 0, null, 6), "finish_effects_reveal", e72.m2831y(517613763, new C0821w3(list, o01Var, (byte) 20), k93Var), k93Var, ((i2 >> 6) & 14) | 28032, 2);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0827w9(list, o01Var, z, i, (byte) 8);
        }
    }

    /* JADX INFO: renamed from: p */
    public static final void m12538p(List list, o01 o01Var, k93 k93Var, int i) {
        o01 o01Var2;
        k93 k93Var2;
        C0769up c0769up;
        mx0 mx0Var;
        uz0 uz0Var;
        dc4 dc4Var;
        k93 k93Var3 = k93Var;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        mx0 mx0Var2 = fv7.f10109n;
        mx0 mx0Var3 = fv7.f10105j;
        k93Var3.m6067d0(-401141188);
        int i2 = i | (k93Var3.m6070f(list) ? 4 : 2) | (k93Var3.m6070f(o01Var) ? 32 : 16);
        if (k93Var3.m6053T(i2 & 1, (i2 & 19) != 18)) {
            by3 by3VarM5806m = jo7.m5806m(jo7.m5787J("onboarding_effects", k93Var3, 0), 0.0f, 6.2831855f, x11.m11767B(x11.m11780Q(4500, 0, cf2.f4166c, 2), an7.f1112i, 0L, 4), "floating_progress", k93Var, 28728, 0);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (objM6051Q == c0769up2) {
                jx7 jx7Var = new jx7(fv7.f10107l, 4759178909477502976L, 160.0f, 5, 0.08f, 0.2f);
                k93Var2 = k93Var;
                c0769up = c0769up2;
                jx7 jx7Var2 = new jx7(mx0Var3, -4472074428866887680L, 100.0f, 4, 0.09f, 1.5f);
                mx0Var = mx0Var3;
                mx0 mx0Var4 = fv7.f10108m;
                objM6051Q = zl5.m13005E(jx7Var, jx7Var2, new jx7(mx0Var4, -4464193127359315968L, 125.0f, 6, 0.07f, 0.8f), new jx7(mx0Var4, 4792392956749938688L, 75.0f, 5, 0.08f, 2.1f), new jx7(fv7.f10110o, -4458563627825102848L, 110.0f, 4, 0.09f, 3.4f), new jx7(fv7.f10111p, 4740038611081756672L, 130.0f, 5, 0.08f, 1.9f), new jx7(fv7.f10113r, -4494592424838823936L, 90.0f, 6, 0.07f, 4.5f), new jx7(fv7.f10112q, 4764808409027182592L, 95.0f, 4, 0.09f, 0.9f));
                k93Var2.m6083l0(objM6051Q);
            } else {
                k93Var2 = k93Var;
                c0769up = c0769up2;
                mx0Var = mx0Var3;
            }
            List list2 = (List) objM6051Q;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob8.m7960d(lb5Var, 1.0f), jo7.m5801h(4279374354L), e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11969p);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, s15VarM9036c);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var2, qh1Var2, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P);
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
            mx0 mx0Var5 = mx0Var;
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7960d);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, s15VarM9036c2);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var2, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P2);
            ob5 ob5VarM340i = AbstractC0021ak.m340i(v15.m10875G(bz4.m1404r(ob8.m7960d(lb5Var, 1.0f), 1.4f, 1.4f), -15.0f), 0.07f);
            s15 s15VarM9036c3 = qz0.m9036c(mx0Var2, false);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM340i);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, s15VarM9036c3);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var2, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P3);
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(32.0f, false, new C0161e9(fv7.f10115t, (byte) 1)), fv7.f10117v, k93Var2, 6);
            int iHashCode4 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l4 = k93Var2.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM7962f);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l4);
            ml1.m7232t(iHashCode4, k93Var2, qh1Var2, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P4);
            long jM8959o = qu4.m8959o(68);
            q03 q03VarM1996C = cp4.m1996C(k93Var2);
            p13 p13Var = p13.f26604p;
            long j = bc1.f2451e;
            lx8 lx8Var = new lx8(j, jM8959o, p13Var, null, q03VarM1996C, 0L, null, null, 0, 0, 0L, null, 16777176);
            mc4 mc4Var = mc4.f21773le;
            dc4 dc4Var3 = dc4Var2;
            m12530h(jd4.m5641b(mc4Var, new Object[0]), lx8Var, 28000, false, k93Var2, 3456);
            mc4 mc4Var2 = mc4.f21307Gd;
            by3 by3Var = by3VarM5806m;
            k93Var3 = k93Var;
            m12530h(jd4.m5641b(mc4Var2, new Object[0]), lx8Var, 32000, true, k93Var3, 3456);
            m12530h(jd4.m5641b(mc4Var, new Object[0]), lx8Var, 29000, false, k93Var3, 3456);
            m12530h(jd4.m5641b(mc4Var2, new Object[0]), lx8Var, 31000, true, k93Var3, 3456);
            k93Var3.m6090p(true);
            k93Var3.m6090p(true);
            ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
            ox5 ox5Var = new ox5(Float.valueOf(0.0f), new bc1(jo7.m5801h(4279374354L)));
            Float fValueOf = Float.valueOf(0.25f);
            float f = 1.0f;
            long j2 = bc1.f2454h;
            char c = 14;
            qz0.m9034a(C0863x8.m11968o(ob5VarM7960d2, C0958zt.m13108E(new ox5[]{ox5Var, new ox5(fValueOf, new bc1(j2)), new ox5(Float.valueOf(0.6f), new bc1(j2)), new ox5(Float.valueOf(1.0f), new bc1(bc1.m1005c(0.95f, j)))}, 0.0f, 14), null, 6), k93Var3, 6);
            k93Var3.m6090p(true);
            int iMin = Math.min(list.size(), list2.size());
            k93Var3.m6065c0(1784452409);
            int i3 = 0;
            while (true) {
                uz0Var = uz0.f36301a;
                if (i3 >= iMin) {
                    break;
                }
                jx7 jx7Var3 = (jx7) list2.get(i3);
                String str = (String) list.get(i3);
                ob5 ob5VarM7960d3 = ob8.m7960d(lb5Var, f);
                char c2 = c;
                mx0 mx0Var6 = mx0Var5;
                s15 s15VarM9036c4 = qz0.m9036c(mx0Var6, false);
                List list3 = list2;
                int iHashCode5 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l5 = k93Var3.m6082l();
                ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var3, ob5VarM7960d3);
                ni1.f23866d.getClass();
                k93Var3.m6071f0();
                int i4 = iMin;
                if (k93Var3.f17469S) {
                    dc4Var = dc4Var3;
                    k93Var3.m6080k(dc4Var);
                } else {
                    dc4Var = dc4Var3;
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var3, s15VarM9036c4);
                tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l5);
                ml1.m7232t(iHashCode5, k93Var3, qh1Var2, k93Var3);
                tt4.m10372G(qh1Var, k93Var3, ob5VarM11941P5);
                mx0 mx0Var7 = jx7Var3.f16982a;
                long j3 = jx7Var3.f16983b;
                ob5 ob5VarM7970n = ob8.m7970n(jo7.m5783F(uz0Var.m10834b(lb5Var, mx0Var7), ib2.m4924a(j3), ib2.m4925b(j3)), jx7Var3.f16984c);
                by3 by3Var2 = by3Var;
                boolean zM6070f = k93Var3.m6070f(by3Var2) | k93Var3.m6066d(i3);
                Object objM6051Q2 = k93Var3.m6051Q();
                C0769up c0769up3 = c0769up;
                if (zM6070f || objM6051Q2 == c0769up3) {
                    objM6051Q2 = new zb4(by3Var2, i3, (byte) 3);
                    k93Var3.m6083l0(objM6051Q2);
                }
                by3Var = by3Var2;
                ob5 ob5VarM2814h = e72.m2814h(z14.m12788B(ob5VarM7970n, (y73) objM6051Q2), new zx0(jx7Var3.f16986e, jx7Var3.f16987f, jx7Var3.f16985d));
                s15 s15VarM9036c5 = qz0.m9036c(mx0Var6, false);
                int i5 = i3;
                int iHashCode6 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l6 = k93Var3.m6082l();
                ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var3, ob5VarM2814h);
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(dc4Var);
                } else {
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var3, s15VarM9036c5);
                tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l6);
                ml1.m7232t(iHashCode6, k93Var3, qh1Var2, k93Var3);
                tt4.m10372G(qh1Var, k93Var3, ob5VarM11941P6);
                m12524b(str, ob8.m7960d(lb5Var, 1.0f), k93Var3, 48);
                k93Var3.m6090p(true);
                k93Var3.m6090p(true);
                i3 = i5 + 1;
                dc4Var3 = dc4Var;
                f = 1.0f;
                list2 = list3;
                mx0Var5 = mx0Var6;
                c0769up = c0769up3;
                c = c2;
                iMin = i4;
            }
            C0769up c0769up4 = c0769up;
            k93Var3.m6090p(false);
            ob5 ob5VarM7960d4 = ob8.m7960d(lb5Var, f);
            Object objM6051Q3 = k93Var3.m6051Q();
            if (objM6051Q3 == c0769up4) {
                objM6051Q3 = new wl5((byte) 26);
                k93Var3.m6083l0(objM6051Q3);
            }
            qz0.m9034a(ld0.m6765r(ob5VarM7960d4, (y73) objM6051Q3), k93Var3, 0);
            o01Var2 = o01Var;
            m12536n(o01Var2, uz0Var.m10834b(lb5Var, mx0Var2), k93Var3, (i2 >> 3) & 14, 0);
            k93Var3.m6090p(true);
        } else {
            o01Var2 = o01Var;
            k93Var3.m6056W();
        }
        hj7 hj7VarM6095u = k93Var3.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new iw3(list, o01Var2, i, (byte) 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:107:0x0206  */
    /* JADX WARN: Code duplicated, block: B:112:0x0212  */
    /* JADX WARN: Code duplicated, block: B:115:0x0222  */
    /* JADX WARN: Code duplicated, block: B:116:0x022e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0238  */
    /* JADX WARN: Code duplicated, block: B:122:0x024b  */
    /* JADX WARN: Code duplicated, block: B:125:0x025e  */
    /* JADX WARN: Code duplicated, block: B:128:0x026f  */
    /* JADX WARN: Code duplicated, block: B:129:0x027c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0285  */
    /* JADX WARN: Code duplicated, block: B:133:0x028c  */
    /* JADX WARN: Code duplicated, block: B:137:0x029a  */
    /* JADX WARN: Code duplicated, block: B:140:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:143:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:148:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:153:0x033e  */
    /* JADX WARN: Code duplicated, block: B:156:0x037c  */
    /* JADX WARN: Code duplicated, block: B:157:0x037f  */
    /* JADX WARN: Code duplicated, block: B:160:0x0389  */
    /* JADX WARN: Code duplicated, block: B:162:0x0391  */
    /* JADX WARN: Code duplicated, block: B:164:0x0399  */
    /* JADX WARN: Code duplicated, block: B:165:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:169:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:182:0x042c  */
    /* JADX WARN: Code duplicated, block: B:185:0x0444  */
    /* JADX WARN: Code duplicated, block: B:187:0x044e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0452  */
    /* JADX WARN: Code duplicated, block: B:190:0x0514  */
    /* JADX WARN: Code duplicated, block: B:191:0x0516 A[PHI: r34
  0x0516: PHI (r34v1 ex6) = (r34v0 ex6), (r34v6 ex6) binds: [B:184:0x0442, B:190:0x0514] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:194:0x0526  */
    /* JADX WARN: Code duplicated, block: B:195:0x0529  */
    /* JADX WARN: Code duplicated, block: B:200:0x053a  */
    /* JADX WARN: Code duplicated, block: B:206:0x0553  */
    /* JADX WARN: Code duplicated, block: B:211:0x0564  */
    /* JADX WARN: Code duplicated, block: B:217:0x057d  */
    /* JADX WARN: Code duplicated, block: B:222:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:225:0x05df  */
    /* JADX WARN: Code duplicated, block: B:226:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:231:0x060b  */
    /* JADX WARN: Code duplicated, block: B:236:0x0641  */
    /* JADX WARN: Code duplicated, block: B:239:0x0666  */
    /* JADX WARN: Code duplicated, block: B:250:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x01ba A[EDGE_INSN: B:252:0x01ba->B:86:0x01ba BREAK  A[LOOP:1: B:72:0x018c->B:84:0x01b1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x016b  */
    /* JADX WARN: Code duplicated, block: B:65:0x016d  */
    /* JADX WARN: Code duplicated, block: B:68:0x017b  */
    /* JADX WARN: Code duplicated, block: B:70:0x017e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0183  */
    /* JADX WARN: Code duplicated, block: B:74:0x0192  */
    /* JADX WARN: Code duplicated, block: B:76:0x019d  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01af  */
    /* JADX WARN: Code duplicated, block: B:87:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ea  */
    /* JADX WARN: Instruction removed from duplicated block: B:189:0x0452, please report this as an issue */
    /* JADX INFO: renamed from: q */
    public static final void m12539q(final w73 w73Var, final w73 w73Var2, final float f, id0 id0Var, ig9 ig9Var, p12 p12Var, zz6 zz6Var, k93 k93Var, final int i) {
        final id0 id0Var2;
        final ig9 ig9Var2;
        final p12 p12Var2;
        final zz6 zz6Var2;
        id0 id0Var3;
        ig9 ig9Var3;
        int i2;
        p12 p12Var3;
        zz6 zz6Var3;
        long j;
        h07 h07Var;
        int i3;
        cq2 cq2Var;
        qz6 qz6Var;
        int i4;
        qz6 qz6Var2;
        final LinkedHashSet linkedHashSet;
        C0002a1 c0002a1;
        C0561p3 c0561p3;
        boolean z;
        boolean z2;
        Object objM6051Q;
        hy5 hy5Var;
        Object objM6051Q2;
        ef5 ef5Var;
        Object objM6051Q3;
        ef5 ef5Var2;
        Object objM6051Q4;
        ef5 ef5Var3;
        Object objM6051Q5;
        iy5 iy5Var;
        Object objValueOf;
        boolean zM6070f;
        Object objM6051Q6;
        Map map;
        Object objM6051Q7;
        ef5 ef5Var4;
        Object objM6051Q8;
        ef5 ef5Var5;
        boolean zM6074h;
        Object objM6051Q9;
        id0 id0Var4;
        t07 t07Var;
        ig9 ig9Var4;
        zo1 zo1Var;
        final t07 t07Var2;
        id0 id0Var5;
        ig9 ig9Var5;
        boolean zM6074h2;
        Object objM6051Q10;
        zz6 zz6Var4;
        ef5 ef5Var6;
        Map map2;
        iy5 iy5Var2;
        boolean z3;
        ex6 ex6Var;
        final p12 p12Var4;
        final zz6 zz6Var5;
        String str;
        boolean z4;
        h07 h07Var2;
        final ef5 ef5Var7;
        ef5 ef5Var8;
        id0 id0Var6;
        ig9 ig9Var6;
        w73 w73Var3;
        String str2;
        xe9 xe9Var;
        xe9 xe9Var2;
        boolean z5;
        String str3;
        boolean z6;
        String str4;
        boolean z7;
        final boolean z8;
        int iOrdinal;
        boolean zM6066d;
        Object objM6051Q11;
        id0 id0Var7;
        ig9 ig9Var7;
        boolean zM6074h3;
        Object objM6051Q12;
        zz6 zz6Var6;
        Object objM6051Q13;
        Long lValueOf;
        Long l;
        Long lValueOf2;
        Object next;
        qz6 qz6Var3;
        List list;
        C0002a1 c0002a2;
        Object next2;
        qz6 qz6Var4;
        String str5;
        String str6;
        h07 h07Var3;
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(1786179172);
        int i5 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6074h(w73Var2) ? 32 : 16) | (k93Var.m6064c(f) ? 256 : 128) | 599040;
        if (k93Var.m6053T(i5 & 1, (599187 & i5) != 599186)) {
            k93Var.m6058Y();
            int i6 = i & 1;
            Object obj = ti1.f33974a;
            if (i6 == 0 || k93Var.m6036B()) {
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f2 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q14 = k93Var.m6051Q();
                if (zM6070f2 || objM6051Q14 == obj) {
                    objM6051Q14 = ov6.m8183k(id0.class, qx7VarM1626a, null, null, k93Var);
                }
                id0Var3 = (id0) objM6051Q14;
                qx7 qx7VarM1626a2 = c84.m1626a(k93Var);
                boolean zM6070f3 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a2);
                Object objM6051Q15 = k93Var.m6051Q();
                if (zM6070f3 || objM6051Q15 == obj) {
                    objM6051Q15 = ov6.m8183k(ig9.class, qx7VarM1626a2, null, null, k93Var);
                }
                ig9Var3 = (ig9) objM6051Q15;
                qx7 qx7VarM1626a3 = c84.m1626a(k93Var);
                boolean zM6070f4 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a3);
                Object objM6051Q16 = k93Var.m6051Q();
                if (zM6070f4 || objM6051Q16 == obj) {
                    objM6051Q16 = ov6.m8183k(p12.class, qx7VarM1626a3, null, null, k93Var);
                }
                p12 p12Var5 = (p12) objM6051Q16;
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i5 & (-4193281);
                    p12Var3 = p12Var5;
                    zz6Var3 = (zz6) x11.m11772I(fk7.m3566a(zz6.class), pk9VarM13103a.mo1183e(), "subscription-management", kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                }
            } else {
                k93Var.m6056W();
                i2 = i5 & (-4193281);
                id0Var3 = id0Var;
                ig9Var3 = ig9Var;
                p12Var3 = p12Var;
                zz6Var3 = zz6Var;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(id0Var3.f14322p, k93Var, 0);
            k93Var.m6061a0(-1468714311, (t07) ef5VarM3832u.getValue());
            t07 t07Var3 = (t07) ef5VarM3832u.getValue();
            ef5 ef5VarM3830s = fy5.m3830s(ig9Var3.f14559i, null, k93Var, 48);
            Object objM6051Q17 = k93Var.m6051Q();
            if (objM6051Q17 == obj) {
                objM6051Q17 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q17);
            }
            zo1 zo1Var2 = (zo1) objM6051Q17;
            C0561p3 c0561p4 = (t07Var3 == null || !z14.m12812k(id0Var3.f14322p.f32186i.getValue(), t07Var3)) ? null : (C0561p3) ef5VarM3830s.getValue();
            ex6 ex6VarM12517N = m12517N(c0561p4 != null ? Long.valueOf(c0561p4.f26715j) : null, k93Var);
            ex6 ex6Var2 = ex6.f8570j;
            if (c0561p4 == null || (h07Var3 = c0561p4.f26728w) == null) {
                j = 0;
            } else {
                j = 0;
                if (h07Var3.f11994a >= 0 && ex6VarM12517N == ex6Var2) {
                    h07Var = h07Var3;
                }
                if (ex6VarM12517N == null) {
                    i3 = -1;
                } else {
                    i3 = gn8.f11532a[ex6VarM12517N.ordinal()];
                }
                cq2Var = qz6.f29611n;
                qz6Var = qz6.f29609l;
                if (i3 != 1) {
                    i4 = i2;
                    qz6Var2 = qz6Var;
                } else if (i3 != 2) {
                    i4 = i2;
                    qz6Var2 = null;
                } else {
                    cq2Var.getClass();
                    c0002a2 = new C0002a1(cq2Var, (byte) 0);
                    while (true) {
                        if (c0002a2.hasNext()) {
                            i4 = i2;
                            next2 = null;
                            break;
                        }
                        next2 = c0002a2.next();
                        i4 = i2;
                        qz6Var4 = (qz6) next2;
                        if (qz6Var4 != qz6Var) {
                            str5 = qz6Var4.f29612i;
                            if (h07Var != null) {
                                str6 = h07Var.f11995b;
                            } else {
                                str6 = null;
                            }
                            if (str5.equals(str6)) {
                                break;
                            }
                        }
                        i2 = i4;
                        c0002a2 = c0002a2;
                    }
                    qz6Var2 = (qz6) next2;
                }
                linkedHashSet = new LinkedHashSet();
                cq2Var.getClass();
                c0561p3 = c0561p4;
                c0002a1 = new C0002a1(cq2Var, (byte) 0);
                while (c0002a1.hasNext()) {
                    next = c0002a1.next();
                    qz6Var3 = (qz6) next;
                    C0002a1 c0002a3 = c0002a1;
                    if (qz6Var3 == qz6Var2) {
                        if (h07Var != null) {
                            list = h07Var.f11999f;
                        } else {
                            list = null;
                        }
                        if (list == null) {
                            list = wn2.f38991i;
                        }
                        if (list.contains(qz6Var3.f29612i)) {
                            linkedHashSet.add(next);
                        }
                    }
                    c0002a1 = c0002a3;
                }
                if (h07Var == null && h07Var.f11998e && qz6Var2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && linkedHashSet.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ef5 ef5VarM3832u2 = fy5.m3832u(zz6Var3.f44145h, k93Var, 0);
                objM6051Q = k93Var.m6051Q();
                if (objM6051Q == obj) {
                    objM6051Q = new hy5(0);
                    k93Var.m6083l0(objM6051Q);
                }
                hy5Var = (hy5) objM6051Q;
                objM6051Q2 = k93Var.m6051Q();
                if (objM6051Q2 == obj) {
                    objM6051Q2 = i15.m4847q(Boolean.FALSE);
                    k93Var.m6083l0(objM6051Q2);
                }
                ef5Var = (ef5) objM6051Q2;
                objM6051Q3 = k93Var.m6051Q();
                if (objM6051Q3 == obj) {
                    objM6051Q3 = i15.m4847q(Boolean.FALSE);
                    k93Var.m6083l0(objM6051Q3);
                }
                ef5Var2 = (ef5) objM6051Q3;
                objM6051Q4 = k93Var.m6051Q();
                if (objM6051Q4 == obj) {
                    objM6051Q4 = i15.m4847q(null);
                    k93Var.m6083l0(objM6051Q4);
                }
                ef5Var3 = (ef5) objM6051Q4;
                objM6051Q5 = k93Var.m6051Q();
                if (objM6051Q5 == obj) {
                    objM6051Q5 = new iy5(j);
                    k93Var.m6083l0(objM6051Q5);
                }
                iy5Var = (iy5) objM6051Q5;
                if (h07Var != null) {
                    objValueOf = Long.valueOf(h07Var.f11994a);
                } else {
                    objValueOf = null;
                }
                zM6070f = k93Var.m6070f(objValueOf);
                objM6051Q6 = k93Var.m6051Q();
                if (zM6070f || objM6051Q6 == obj) {
                    objM6051Q6 = new LinkedHashMap();
                    k93Var.m6083l0(objM6051Q6);
                }
                map = (Map) objM6051Q6;
                objM6051Q7 = k93Var.m6051Q();
                if (objM6051Q7 == obj) {
                    objM6051Q7 = i15.m4847q(null);
                    k93Var.m6083l0(objM6051Q7);
                }
                ef5Var4 = (ef5) objM6051Q7;
                objM6051Q8 = k93Var.m6051Q();
                if (objM6051Q8 == obj) {
                    objM6051Q8 = i15.m4847q(null);
                    k93Var.m6083l0(objM6051Q8);
                }
                ef5Var5 = (ef5) objM6051Q8;
                Integer numValueOf = Integer.valueOf(hy5Var.m4727h());
                zM6074h = k93Var.m6074h(zo1Var2) | k93Var.m6074h(t07Var3) | k93Var.m6074h(id0Var3) | k93Var.m6074h(ig9Var3);
                objM6051Q9 = k93Var.m6051Q();
                if (!zM6074h || objM6051Q9 == obj) {
                    id0Var4 = id0Var3;
                    t07Var = t07Var3;
                    ig9Var4 = ig9Var3;
                    zo1Var = zo1Var2;
                    objM6051Q9 = new C0125d9(zo1Var, t07Var, id0Var4, ig9Var4, ef5Var, (byte) 17);
                    k93Var.m6083l0(objM6051Q9);
                } else {
                    id0Var4 = id0Var3;
                    t07Var = t07Var3;
                    ig9Var4 = ig9Var3;
                    zo1Var = zo1Var2;
                }
                y73 y73Var = (y73) objM6051Q9;
                zo1 zo1Var3 = zo1Var;
                t07Var2 = t07Var;
                id0Var5 = id0Var4;
                ig9Var5 = ig9Var4;
                int i7 = i4;
                fy5.m3818g(t07Var2, numValueOf, null, y73Var, k93Var, 0);
                zM6074h2 = k93Var.m6074h(map) | k93Var.m6074h(zz6Var3);
                objM6051Q10 = k93Var.m6051Q();
                if (!zM6074h2 || objM6051Q10 == obj) {
                    zz6Var4 = zz6Var3;
                    objM6051Q10 = new C0533oc((Object) zz6Var4, (Object) ef5Var4, (Object) map, (Object) iy5Var, (byte) 27);
                    ef5Var6 = ef5Var4;
                    map2 = map;
                    iy5Var2 = iy5Var;
                    k93Var.m6083l0(objM6051Q10);
                } else {
                    zz6Var4 = zz6Var3;
                    ef5Var6 = ef5Var4;
                    map2 = map;
                    iy5Var2 = iy5Var;
                }
                z3 = z2;
                iy5 iy5Var3 = iy5Var2;
                ex6Var = ex6VarM12517N;
                p12Var4 = p12Var3;
                zz6Var5 = zz6Var4;
                xo4.m12267b(zz6Var5, z3, (w73) objM6051Q10, null, null, null, k93Var, 8, 56);
                if (h07Var != null) {
                    str = h07Var.f11996c;
                } else {
                    str = null;
                }
                if (z14.m12812k(str, "cancelled")) {
                    z4 = true;
                } else {
                    if (((Long) ef5Var5.getValue()) != null) {
                        l = (Long) ef5Var5.getValue();
                        if (h07Var != null) {
                            lValueOf2 = Long.valueOf(h07Var.f11994a);
                        } else {
                            lValueOf2 = null;
                        }
                        if (!z14.m12812k(l, lValueOf2)) {
                            z4 = true;
                        }
                    }
                    z4 = false;
                }
                if (h07Var == null && h07Var.f11997d && z14.m12812k(h07Var.f11996c, "active") && !z4) {
                    k93Var.m6065c0(1716930985);
                    id0Var6 = id0Var5;
                    ig9Var6 = ig9Var5;
                    boolean zM6074h4 = k93Var.m6074h(zz6Var5) | k93Var.m6074h(id0Var6) | k93Var.m6074h(t07Var2) | k93Var.m6074h(map2) | k93Var.m6074h(zo1Var3) | k93Var.m6074h(p12Var4) | k93Var.m6074h(h07Var) | k93Var.m6074h(ig9Var6);
                    Object objM6051Q18 = k93Var.m6051Q();
                    if (zM6074h4 || objM6051Q18 == obj) {
                        h07 h07Var4 = h07Var;
                        ef5Var8 = ef5Var3;
                        objM6051Q18 = new fr0(zz6Var5, id0Var6, t07Var2, map2, zo1Var3, ef5Var2, ef5Var8, p12Var4, h07Var4, ig9Var6, ef5Var5);
                        h07Var2 = h07Var4;
                        ef5Var7 = ef5Var2;
                        k93Var.m6083l0(objM6051Q18);
                    } else {
                        h07Var2 = h07Var;
                        ef5Var7 = ef5Var2;
                        ef5Var8 = ef5Var3;
                    }
                    w73Var3 = (w73) objM6051Q18;
                    k93Var.m6090p(false);
                } else {
                    h07Var2 = h07Var;
                    ef5Var7 = ef5Var2;
                    ef5Var8 = ef5Var3;
                    id0Var6 = id0Var5;
                    ig9Var6 = ig9Var5;
                    k93Var.m6065c0(1718002809);
                    k93Var.m6090p(false);
                    w73Var3 = null;
                }
                w73 w73Var4 = w73Var3;
                if (c0561p3 != null) {
                    lValueOf = Long.valueOf(c0561p3.f26715j);
                    if (ex6Var != ex6Var2) {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        long jLongValue = lValueOf.longValue();
                        dz8.Companion.getClass();
                        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                        zoneIdSystemDefault.getClass();
                        dz8 dz8VarM2183b = cz8.m2183b(zoneIdSystemDefault);
                        a04 a04Var = a04.f11k;
                        bs4 bs4VarM5841a = vz4.m11174M(C0958zt.m13112r(jLongValue), dz8VarM2183b).m5841a();
                        LocalDate localDate = bs4VarM5841a.f3198i;
                        ex6Var = ex6Var;
                        str2 = localDate.getDayOfMonth() + " " + zl5.m13005E(jd4.m5641b(mc4.f21510U6, new Object[0]), jd4.m5641b(mc4.f21464R5, new Object[0]), jd4.m5641b(mc4.f21556X7, new Object[0]), jd4.m5641b(mc4.f21473S, new Object[0]), jd4.m5641b(mc4.f21631c8, new Object[0]), jd4.m5641b(mc4.f21600a7, new Object[0]), jd4.m5641b(mc4.f21540W6, new Object[0]), jd4.m5641b(mc4.f21608b0, new Object[0]), jd4.m5641b(mc4.f21634cb, new Object[0]), jd4.m5641b(mc4.f21527V8, new Object[0]), jd4.m5641b(mc4.f21467R8, new Object[0]), jd4.m5641b(mc4.f21283F4, new Object[0])).get(bs4VarM5841a.m1316a().ordinal()) + " " + localDate.getYear();
                    } else {
                        ex6Var = ex6Var;
                        str2 = null;
                    }
                } else {
                    str2 = null;
                }
                xe9Var = ((wz6) ef5VarM3832u2.getValue()).f39479b;
                ex6 ex6Var3 = ex6Var;
                if (z3 != 0) {
                    xe9Var2 = xe9Var;
                } else {
                    xe9Var2 = null;
                }
                if (z3 == 0 && ((wz6) ef5VarM3832u2.getValue()).f39478a) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String str7 = ((wz6) ef5VarM3832u2.getValue()).f39482e;
                if (z3 == 0 && ((wz6) ef5VarM3832u2.getValue()).f39479b == null) {
                    str3 = str7;
                } else {
                    str3 = null;
                }
                if (z3 == 0 && ((wz6) ef5VarM3832u2.getValue()).f39481d) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                String str8 = ((wz6) ef5VarM3832u2.getValue()).f39482e;
                if (z3 || ((wz6) ef5VarM3832u2.getValue()).f39479b == null) {
                    str4 = null;
                } else {
                    str4 = str8;
                }
                long jM5328h = iy5Var3.m5328h();
                boolean z9 = !linkedHashSet.isEmpty();
                boolean zContains = linkedHashSet.contains(qz6Var);
                boolean zBooleanValue = ((Boolean) ef5Var7.getValue()).booleanValue();
                String str9 = (String) ef5Var8.getValue();
                if (((Boolean) ef5Var.getValue()).booleanValue() || c0561p3 != null) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                sn8 sn8Var = new sn8(ex6Var3, str2, qz6Var2, xe9Var2, z5, str3, z6, str4, z, z9, zContains, linkedHashSet, z4, zBooleanValue, str9, z7, jM5328h);
                z8 = z;
                boolean zM6074h5 = k93Var.m6074h(zz6Var5) | k93Var.m6074h(h07Var2) | k93Var.m6074h(id0Var6) | k93Var.m6074h(t07Var2) | k93Var.m6072g(z8);
                if (qz6Var2 == 0) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = qz6Var2.ordinal();
                }
                zM6066d = zM6074h5 | k93Var.m6066d(iOrdinal) | k93Var.m6074h(linkedHashSet) | k93Var.m6074h(map2) | k93Var.m6074h(p12Var4) | k93Var.m6074h(ig9Var6);
                objM6051Q11 = k93Var.m6051Q();
                if (!zM6066d || objM6051Q11 == obj) {
                    final h07 h07Var5 = h07Var2;
                    final id0 id0Var8 = id0Var6;
                    final ig9 ig9Var8 = ig9Var6;
                    final Map map3 = map2;
                    final qz6 qz6Var5 = qz6Var2;
                    final ef5 ef5Var9 = ef5Var6;
                    objM6051Q11 = new y73() { // from class: en8
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj2) {
                            h07 h07Var6;
                            String str10;
                            qz6 qz6Var6 = (qz6) obj2;
                            qz6Var6.getClass();
                            if (!((Boolean) ef5Var7.getValue()).booleanValue()) {
                                zz6 zz6Var7 = zz6Var5;
                                if (!((wz6) zz6Var7.f44145h.f32186i.getValue()).f39481d && (h07Var6 = h07Var5) != null) {
                                    id0 id0Var9 = id0Var8;
                                    Object value = id0Var9.f14322p.f32186i.getValue();
                                    t07 t07Var4 = t07Var2;
                                    if (z14.m12812k(value, t07Var4)) {
                                        if (z8 && qz6Var6 == qz6Var5) {
                                            str10 = "renew";
                                        } else {
                                            str10 = linkedHashSet.contains(qz6Var6) ? "change" : null;
                                        }
                                        String str11 = str10;
                                        if (str11 != null) {
                                            ef5Var9.setValue(qz6Var6);
                                            String str12 = qz6Var6.f29612i;
                                            Map map4 = map3;
                                            Object string = map4.get(str12);
                                            if (string == null) {
                                                string = f95.m3330B().toString();
                                                map4.put(str12, string);
                                            }
                                            zz6Var7.m13189B(qz6Var6, new sf5(id0Var9, t07Var4, str11, qz6Var6, h07Var6, (String) string, p12Var4, ig9Var8, null));
                                        }
                                    }
                                }
                            }
                            return dc9.f5870a;
                        }
                    };
                    id0Var7 = id0Var8;
                    ig9Var7 = ig9Var8;
                    k93Var.m6083l0(objM6051Q11);
                } else {
                    id0Var7 = id0Var6;
                    ig9Var7 = ig9Var6;
                }
                y73 y73Var2 = (y73) objM6051Q11;
                zM6074h3 = k93Var.m6074h(zz6Var5);
                objM6051Q12 = k93Var.m6051Q();
                if (!zM6074h3 || objM6051Q12 == obj) {
                    objM6051Q12 = new bs7(0, zz6Var5, zz6.class, "retryPricing", "retryPricing()V", 0, (byte) 11);
                    zz6Var6 = zz6Var5;
                    k93Var.m6083l0(objM6051Q12);
                } else {
                    zz6Var6 = zz6Var5;
                }
                w73 w73Var5 = (w73) ((x83) objM6051Q12);
                objM6051Q13 = k93Var.m6051Q();
                if (objM6051Q13 == obj) {
                    objM6051Q13 = new hx4(hy5Var, (byte) 2);
                    k93Var.m6083l0(objM6051Q13);
                }
                kn8.m6354c(sn8Var, w73Var, f, y73Var2, w73Var2, w73Var5, w73Var4, (w73) objM6051Q13, k93Var, 12582912 | ((i7 << 3) & 112) | (i7 & 896) | ((i7 << 9) & 57344));
                k93Var.m6090p(false);
                p12Var2 = p12Var4;
                zz6Var2 = zz6Var6;
                ig9Var2 = ig9Var7;
                id0Var2 = id0Var7;
            }
            h07Var = null;
            if (ex6VarM12517N == null) {
                i3 = -1;
            } else {
                i3 = gn8.f11532a[ex6VarM12517N.ordinal()];
            }
            cq2Var = qz6.f29611n;
            qz6Var = qz6.f29609l;
            if (i3 != 1) {
                i4 = i2;
                qz6Var2 = qz6Var;
            } else if (i3 != 2) {
                i4 = i2;
                qz6Var2 = null;
            } else {
                cq2Var.getClass();
                c0002a2 = new C0002a1(cq2Var, (byte) 0);
                while (true) {
                    if (c0002a2.hasNext()) {
                        i4 = i2;
                        next2 = null;
                        break;
                    }
                    next2 = c0002a2.next();
                    i4 = i2;
                    qz6Var4 = (qz6) next2;
                    if (qz6Var4 != qz6Var) {
                        str5 = qz6Var4.f29612i;
                        if (h07Var != null) {
                            str6 = h07Var.f11995b;
                        } else {
                            str6 = null;
                        }
                        if (str5.equals(str6)) {
                            break;
                            break;
                        }
                    }
                    i2 = i4;
                    c0002a2 = c0002a2;
                }
                qz6Var2 = (qz6) next2;
            }
            linkedHashSet = new LinkedHashSet();
            cq2Var.getClass();
            c0561p3 = c0561p4;
            c0002a1 = new C0002a1(cq2Var, (byte) 0);
            while (c0002a1.hasNext()) {
                next = c0002a1.next();
                qz6Var3 = (qz6) next;
                C0002a1 c0002a4 = c0002a1;
                if (qz6Var3 == qz6Var2) {
                    if (h07Var != null) {
                        list = h07Var.f11999f;
                    } else {
                        list = null;
                    }
                    if (list == null) {
                        list = wn2.f38991i;
                    }
                    if (list.contains(qz6Var3.f29612i)) {
                        linkedHashSet.add(next);
                    }
                }
                c0002a1 = c0002a4;
            }
            if (h07Var == null) {
                z = false;
            } else {
                z = false;
            }
            if (z) {
                z2 = true;
            } else {
                z2 = true;
            }
            ef5 ef5VarM3832u3 = fy5.m3832u(zz6Var3.f44145h, k93Var, 0);
            objM6051Q = k93Var.m6051Q();
            if (objM6051Q == obj) {
                objM6051Q = new hy5(0);
                k93Var.m6083l0(objM6051Q);
            }
            hy5Var = (hy5) objM6051Q;
            objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q2);
            }
            ef5Var = (ef5) objM6051Q2;
            objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj) {
                objM6051Q3 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q3);
            }
            ef5Var2 = (ef5) objM6051Q3;
            objM6051Q4 = k93Var.m6051Q();
            if (objM6051Q4 == obj) {
                objM6051Q4 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q4);
            }
            ef5Var3 = (ef5) objM6051Q4;
            objM6051Q5 = k93Var.m6051Q();
            if (objM6051Q5 == obj) {
                objM6051Q5 = new iy5(j);
                k93Var.m6083l0(objM6051Q5);
            }
            iy5Var = (iy5) objM6051Q5;
            if (h07Var != null) {
                objValueOf = Long.valueOf(h07Var.f11994a);
            } else {
                objValueOf = null;
            }
            zM6070f = k93Var.m6070f(objValueOf);
            objM6051Q6 = k93Var.m6051Q();
            if (zM6070f) {
                objM6051Q6 = new LinkedHashMap();
                k93Var.m6083l0(objM6051Q6);
            } else {
                objM6051Q6 = new LinkedHashMap();
                k93Var.m6083l0(objM6051Q6);
            }
            map = (Map) objM6051Q6;
            objM6051Q7 = k93Var.m6051Q();
            if (objM6051Q7 == obj) {
                objM6051Q7 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q7);
            }
            ef5Var4 = (ef5) objM6051Q7;
            objM6051Q8 = k93Var.m6051Q();
            if (objM6051Q8 == obj) {
                objM6051Q8 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q8);
            }
            ef5Var5 = (ef5) objM6051Q8;
            Integer numValueOf2 = Integer.valueOf(hy5Var.m4727h());
            zM6074h = k93Var.m6074h(zo1Var2) | k93Var.m6074h(t07Var3) | k93Var.m6074h(id0Var3) | k93Var.m6074h(ig9Var3);
            objM6051Q9 = k93Var.m6051Q();
            if (zM6074h) {
                id0Var4 = id0Var3;
                t07Var = t07Var3;
                ig9Var4 = ig9Var3;
                zo1Var = zo1Var2;
                objM6051Q9 = new C0125d9(zo1Var, t07Var, id0Var4, ig9Var4, ef5Var, (byte) 17);
                k93Var.m6083l0(objM6051Q9);
            } else {
                id0Var4 = id0Var3;
                t07Var = t07Var3;
                ig9Var4 = ig9Var3;
                zo1Var = zo1Var2;
                objM6051Q9 = new C0125d9(zo1Var, t07Var, id0Var4, ig9Var4, ef5Var, (byte) 17);
                k93Var.m6083l0(objM6051Q9);
            }
            y73 y73Var3 = (y73) objM6051Q9;
            zo1 zo1Var4 = zo1Var;
            t07Var2 = t07Var;
            id0Var5 = id0Var4;
            ig9Var5 = ig9Var4;
            int i8 = i4;
            fy5.m3818g(t07Var2, numValueOf2, null, y73Var3, k93Var, 0);
            zM6074h2 = k93Var.m6074h(map) | k93Var.m6074h(zz6Var3);
            objM6051Q10 = k93Var.m6051Q();
            if (zM6074h2) {
                zz6Var4 = zz6Var3;
                objM6051Q10 = new C0533oc((Object) zz6Var4, (Object) ef5Var4, (Object) map, (Object) iy5Var, (byte) 27);
                ef5Var6 = ef5Var4;
                map2 = map;
                iy5Var2 = iy5Var;
                k93Var.m6083l0(objM6051Q10);
            } else {
                zz6Var4 = zz6Var3;
                objM6051Q10 = new C0533oc((Object) zz6Var4, (Object) ef5Var4, (Object) map, (Object) iy5Var, (byte) 27);
                ef5Var6 = ef5Var4;
                map2 = map;
                iy5Var2 = iy5Var;
                k93Var.m6083l0(objM6051Q10);
            }
            z3 = z2;
            iy5 iy5Var4 = iy5Var2;
            ex6Var = ex6VarM12517N;
            p12Var4 = p12Var3;
            zz6Var5 = zz6Var4;
            xo4.m12267b(zz6Var5, z3, (w73) objM6051Q10, null, null, null, k93Var, 8, 56);
            if (h07Var != null) {
                str = h07Var.f11996c;
            } else {
                str = null;
            }
            if (z14.m12812k(str, "cancelled")) {
                z4 = true;
            } else {
                if (((Long) ef5Var5.getValue()) != null) {
                    l = (Long) ef5Var5.getValue();
                    if (h07Var != null) {
                        lValueOf2 = Long.valueOf(h07Var.f11994a);
                    } else {
                        lValueOf2 = null;
                    }
                    if (!z14.m12812k(l, lValueOf2)) {
                        z4 = true;
                    }
                }
                z4 = false;
            }
            if (h07Var == null) {
                h07Var2 = h07Var;
                ef5Var7 = ef5Var2;
                ef5Var8 = ef5Var3;
                id0Var6 = id0Var5;
                ig9Var6 = ig9Var5;
                k93Var.m6065c0(1718002809);
                k93Var.m6090p(false);
                w73Var3 = null;
            } else {
                h07Var2 = h07Var;
                ef5Var7 = ef5Var2;
                ef5Var8 = ef5Var3;
                id0Var6 = id0Var5;
                ig9Var6 = ig9Var5;
                k93Var.m6065c0(1718002809);
                k93Var.m6090p(false);
                w73Var3 = null;
            }
            w73 w73Var6 = w73Var3;
            if (c0561p3 != null) {
                lValueOf = Long.valueOf(c0561p3.f26715j);
                if (ex6Var != ex6Var2) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    long jLongValue2 = lValueOf.longValue();
                    dz8.Companion.getClass();
                    ZoneId zoneIdSystemDefault2 = ZoneId.systemDefault();
                    zoneIdSystemDefault2.getClass();
                    dz8 dz8VarM2183b2 = cz8.m2183b(zoneIdSystemDefault2);
                    a04 a04Var2 = a04.f11k;
                    bs4 bs4VarM5841a2 = vz4.m11174M(C0958zt.m13112r(jLongValue2), dz8VarM2183b2).m5841a();
                    LocalDate localDate2 = bs4VarM5841a2.f3198i;
                    ex6Var = ex6Var;
                    str2 = localDate2.getDayOfMonth() + " " + zl5.m13005E(jd4.m5641b(mc4.f21510U6, new Object[0]), jd4.m5641b(mc4.f21464R5, new Object[0]), jd4.m5641b(mc4.f21556X7, new Object[0]), jd4.m5641b(mc4.f21473S, new Object[0]), jd4.m5641b(mc4.f21631c8, new Object[0]), jd4.m5641b(mc4.f21600a7, new Object[0]), jd4.m5641b(mc4.f21540W6, new Object[0]), jd4.m5641b(mc4.f21608b0, new Object[0]), jd4.m5641b(mc4.f21634cb, new Object[0]), jd4.m5641b(mc4.f21527V8, new Object[0]), jd4.m5641b(mc4.f21467R8, new Object[0]), jd4.m5641b(mc4.f21283F4, new Object[0])).get(bs4VarM5841a2.m1316a().ordinal()) + " " + localDate2.getYear();
                } else {
                    ex6Var = ex6Var;
                    str2 = null;
                }
            } else {
                str2 = null;
            }
            xe9Var = ((wz6) ef5VarM3832u3.getValue()).f39479b;
            ex6 ex6Var4 = ex6Var;
            if (z3 != 0) {
                xe9Var2 = xe9Var;
            } else {
                xe9Var2 = null;
            }
            if (z3 == 0) {
                z5 = false;
            } else {
                z5 = false;
            }
            String str10 = ((wz6) ef5VarM3832u3.getValue()).f39482e;
            if (z3 == 0) {
                str3 = null;
            } else {
                str3 = null;
            }
            if (z3 == 0) {
                z6 = false;
            } else {
                z6 = false;
            }
            String str11 = ((wz6) ef5VarM3832u3.getValue()).f39482e;
            if (z3) {
                str4 = null;
            } else {
                str4 = null;
            }
            long jM5328h2 = iy5Var4.m5328h();
            boolean z10 = !linkedHashSet.isEmpty();
            boolean zContains2 = linkedHashSet.contains(qz6Var);
            boolean zBooleanValue2 = ((Boolean) ef5Var7.getValue()).booleanValue();
            String str12 = (String) ef5Var8.getValue();
            if (((Boolean) ef5Var.getValue()).booleanValue()) {
                z7 = false;
            } else {
                z7 = false;
            }
            sn8 sn8Var2 = new sn8(ex6Var4, str2, qz6Var2, xe9Var2, z5, str3, z6, str4, z, z10, zContains2, linkedHashSet, z4, zBooleanValue2, str12, z7, jM5328h2);
            z8 = z;
            boolean zM6074h6 = k93Var.m6074h(zz6Var5) | k93Var.m6074h(h07Var2) | k93Var.m6074h(id0Var6) | k93Var.m6074h(t07Var2) | k93Var.m6072g(z8);
            if (qz6Var2 == 0) {
                iOrdinal = -1;
            } else {
                iOrdinal = qz6Var2.ordinal();
            }
            zM6066d = zM6074h6 | k93Var.m6066d(iOrdinal) | k93Var.m6074h(linkedHashSet) | k93Var.m6074h(map2) | k93Var.m6074h(p12Var4) | k93Var.m6074h(ig9Var6);
            objM6051Q11 = k93Var.m6051Q();
            if (zM6066d) {
                final h07 h07Var6 = h07Var2;
                final id0 id0Var9 = id0Var6;
                final ig9 ig9Var9 = ig9Var6;
                final Map map4 = map2;
                final qz6 qz6Var6 = qz6Var2;
                final ef5 ef5Var10 = ef5Var6;
                objM6051Q11 = new y73() { // from class: en8
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj2) {
                        h07 h07Var7;
                        String str13;
                        qz6 qz6Var7 = (qz6) obj2;
                        qz6Var7.getClass();
                        if (!((Boolean) ef5Var7.getValue()).booleanValue()) {
                            zz6 zz6Var7 = zz6Var5;
                            if (!((wz6) zz6Var7.f44145h.f32186i.getValue()).f39481d && (h07Var7 = h07Var6) != null) {
                                id0 id0Var10 = id0Var9;
                                Object value = id0Var10.f14322p.f32186i.getValue();
                                t07 t07Var4 = t07Var2;
                                if (z14.m12812k(value, t07Var4)) {
                                    if (z8 && qz6Var7 == qz6Var6) {
                                        str13 = "renew";
                                    } else {
                                        str13 = linkedHashSet.contains(qz6Var7) ? "change" : null;
                                    }
                                    String str14 = str13;
                                    if (str14 != null) {
                                        ef5Var10.setValue(qz6Var7);
                                        String str15 = qz6Var7.f29612i;
                                        Map map5 = map4;
                                        Object string = map5.get(str15);
                                        if (string == null) {
                                            string = f95.m3330B().toString();
                                            map5.put(str15, string);
                                        }
                                        zz6Var7.m13189B(qz6Var7, new sf5(id0Var10, t07Var4, str14, qz6Var7, h07Var7, (String) string, p12Var4, ig9Var9, null));
                                    }
                                }
                            }
                        }
                        return dc9.f5870a;
                    }
                };
                id0Var7 = id0Var9;
                ig9Var7 = ig9Var9;
                k93Var.m6083l0(objM6051Q11);
            } else {
                final h07 h07Var7 = h07Var2;
                final id0 id0Var10 = id0Var6;
                final ig9 ig9Var10 = ig9Var6;
                final Map map5 = map2;
                final qz6 qz6Var7 = qz6Var2;
                final ef5 ef5Var11 = ef5Var6;
                objM6051Q11 = new y73() { // from class: en8
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj2) {
                        h07 h07Var8;
                        String str13;
                        qz6 qz6Var8 = (qz6) obj2;
                        qz6Var8.getClass();
                        if (!((Boolean) ef5Var7.getValue()).booleanValue()) {
                            zz6 zz6Var7 = zz6Var5;
                            if (!((wz6) zz6Var7.f44145h.f32186i.getValue()).f39481d && (h07Var8 = h07Var7) != null) {
                                id0 id0Var11 = id0Var10;
                                Object value = id0Var11.f14322p.f32186i.getValue();
                                t07 t07Var4 = t07Var2;
                                if (z14.m12812k(value, t07Var4)) {
                                    if (z8 && qz6Var8 == qz6Var7) {
                                        str13 = "renew";
                                    } else {
                                        str13 = linkedHashSet.contains(qz6Var8) ? "change" : null;
                                    }
                                    String str14 = str13;
                                    if (str14 != null) {
                                        ef5Var11.setValue(qz6Var8);
                                        String str15 = qz6Var8.f29612i;
                                        Map map6 = map5;
                                        Object string = map6.get(str15);
                                        if (string == null) {
                                            string = f95.m3330B().toString();
                                            map6.put(str15, string);
                                        }
                                        zz6Var7.m13189B(qz6Var8, new sf5(id0Var11, t07Var4, str14, qz6Var8, h07Var8, (String) string, p12Var4, ig9Var10, null));
                                    }
                                }
                            }
                        }
                        return dc9.f5870a;
                    }
                };
                id0Var7 = id0Var10;
                ig9Var7 = ig9Var10;
                k93Var.m6083l0(objM6051Q11);
            }
            y73 y73Var4 = (y73) objM6051Q11;
            zM6074h3 = k93Var.m6074h(zz6Var5);
            objM6051Q12 = k93Var.m6051Q();
            if (zM6074h3) {
                objM6051Q12 = new bs7(0, zz6Var5, zz6.class, "retryPricing", "retryPricing()V", 0, (byte) 11);
                zz6Var6 = zz6Var5;
                k93Var.m6083l0(objM6051Q12);
            } else {
                objM6051Q12 = new bs7(0, zz6Var5, zz6.class, "retryPricing", "retryPricing()V", 0, (byte) 11);
                zz6Var6 = zz6Var5;
                k93Var.m6083l0(objM6051Q12);
            }
            w73 w73Var7 = (w73) ((x83) objM6051Q12);
            objM6051Q13 = k93Var.m6051Q();
            if (objM6051Q13 == obj) {
                objM6051Q13 = new hx4(hy5Var, (byte) 2);
                k93Var.m6083l0(objM6051Q13);
            }
            kn8.m6354c(sn8Var2, w73Var, f, y73Var4, w73Var2, w73Var7, w73Var6, (w73) objM6051Q13, k93Var, 12582912 | ((i8 << 3) & 112) | (i8 & 896) | ((i8 << 9) & 57344));
            k93Var.m6090p(false);
            p12Var2 = p12Var4;
            zz6Var2 = zz6Var6;
            ig9Var2 = ig9Var7;
            id0Var2 = id0Var7;
        } else {
            k93Var.m6056W();
            id0Var2 = id0Var;
            ig9Var2 = ig9Var;
            p12Var2 = p12Var;
            zz6Var2 = zz6Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(w73Var2, f, id0Var2, ig9Var2, p12Var2, zz6Var2, i) { // from class: fn8

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ w73 f9681j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ float f9682k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ id0 f9683l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ ig9 f9684m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ p12 f9685n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ zz6 f9686o;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM4828F = i15.m4828F(1);
                    y95.m12539q(this.f9680i, this.f9681j, this.f9682k, this.f9683l, this.f9684m, this.f9685n, this.f9686o, (k93) obj2, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: r */
    public static final void m12540r(final j39 j39Var, final String str, final ob5 ob5Var, boolean z, final w73 w73Var, k93 k93Var, final int i, final int i2) {
        boolean z2;
        int i3;
        k93 k93Var2;
        final boolean z3;
        ob5 ob5VarM8834C;
        boolean z4;
        lb5 lb5Var;
        dc4 dc4Var;
        qh1 qh1Var;
        j39Var.getClass();
        str.getClass();
        k93Var.m6067d0(517624442);
        int i4 = i | ((i & 8) == 0 ? k93Var.m6070f(j39Var) : k93Var.m6074h(j39Var) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6070f(ob5Var) ? 256 : 128);
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 = i4 | 3072;
            z2 = z;
        } else {
            z2 = z;
            i3 = i4 | (k93Var.m6072g(z2) ? 2048 : 1024);
        }
        int i6 = i3 | (k93Var.m6074h(w73Var) ? 16384 : 8192);
        if (k93Var.m6053T(i6 & 1, (i6 & 9363) != 9362)) {
            boolean z5 = i5 != 0 ? false : z2;
            k93Var.m6065c0(-779108086);
            List listM13005E = zl5.m13005E(j39Var.f15654d, j39Var.f15653c);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM13005E) {
                if (!nl8.m7654p0((String) obj)) {
                    arrayList.add(obj);
                }
            }
            String strM12066q0 = xb1.m12066q0(arrayList, " - ", null, null, null, 62);
            if (nl8.m7654p0(strM12066q0)) {
                strM12066q0 = ec4.m2880a((dl8) tk8.f34229D0.getValue(), new Object[0], k93Var);
            }
            String str2 = strM12066q0;
            k93Var.m6090p(false);
            ob5 ob5VarM7962f = ob8.m7962f(ob5Var, 1.0f);
            lb5 lb5Var2 = lb5.f19503i;
            if (w73Var != null) {
                k93Var.m6065c0(1617595247);
                ob5VarM8834C = qp4.m8834C(lb5Var2, 0.98f, false, ec4.m2880a((dl8) tj8.f34122Z.getValue(), new Object[0], k93Var), new tr7(0), w73Var, 2);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-779098558);
                k93Var.m6090p(false);
                ob5VarM8834C = lb5Var2;
            }
            ob5 ob5VarM2814h = e72.m2814h(ob5VarM7962f.mo6714D(ob5VarM8834C), ot7.m8136b(24.0f));
            long jM5801h = jo7.m5801h(4279045389L);
            nk3 nk3Var = e65.f7205r;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM2814h, jM5801h, nk3Var);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new nw8((byte) 3);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7530Q = ni0.m7530Q(e38.m2744b(ob5VarM11969p, false, (y73) objM6051Q), 16.0f, 14.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z6 = k93Var.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z6) {
                k93Var.m6080k(dc4Var2);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var2 = fv7.f10075F;
            tt4.m10372G(qh1Var2, k93Var, cu7VarM628a);
            qh1 qh1Var3 = fv7.f10074E;
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var4 = fv7.f10076G;
            tt4.m10372G(qh1Var4, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var5 = fv7.f10073D;
            tt4.m10372G(qh1Var5, k93Var, ob5VarM11941P);
            ob5 ob5VarM11969p2 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var2, 48.0f), ot7.m8136b(12.0f)), jo7.m5801h(4280624421L), nk3Var);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM11969p2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var2);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var2, k93Var, s15VarM9036c);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var4, k93Var);
            tt4.m10372G(qh1Var5, k93Var, ob5VarM11941P2);
            k93 k93Var3 = k93Var;
            lq3.m6935a(yy4.m12763q(), null, ob8.m7970n(lb5Var2, 24.0f), jo7.m5801h(4286940549L), k93Var3, 3504, 0);
            String str3 = j39Var.f15655e;
            if (nl8.m7654p0(str3)) {
                str3 = null;
            }
            if (str3 == null) {
                k93Var3.m6065c0(477310065);
                k93Var3.m6090p(false);
                z4 = false;
                lb5Var = lb5Var2;
                dc4Var = dc4Var2;
                qh1Var = qh1Var3;
            } else {
                k93Var3.m6065c0(477310066);
                z4 = false;
                lb5Var = lb5Var2;
                dc4Var = dc4Var2;
                qh1Var = qh1Var3;
                l14.m6457d(str3, null, ob8.m7970n(lb5Var2, 48.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                k93Var3 = k93Var;
                k93Var3.m6090p(false);
            }
            k93Var3.m6090p(true);
            if4 if4Var = new if4(1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(4.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var3, 6);
            int iHashCode3 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l3 = k93Var3.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, if4Var);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var2, k93Var3, xc1VarM11457a);
            tt4.m10372G(qh1Var, k93Var3, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var3, qh1Var4, k93Var3);
            tt4.m10372G(qh1Var5, k93Var3, ob5VarM11941P3);
            pw8.m8565b(str2, null, jo7.m5801h(4286940549L), qu4.m8959o(14), null, null, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(20), 2, false, 1, 0, null, null, k93Var, 24960, 25008, 239466);
            long j = bc1.f2451e;
            pw8.m8565b(str, null, j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 2, false, 2, 0, null, null, k93Var, ((i6 >> 3) & 14) | 24960, 25008, 239466);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            if (z5) {
                k93Var2.m6065c0(-1060805202);
                la7.m6675a(ob8.m7970n(lb5Var, 18.0f), j, 2.0f, 0L, 0, 0.0f, k93Var, 438, 56);
                k93Var2 = k93Var;
            } else {
                k93Var2.m6065c0(1474861676);
            }
            k93Var2.m6090p(z4);
            k93Var2.m6090p(true);
            z3 = z5;
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
            z3 = z2;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: d19
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    y95.m12540r(j39Var, str, ob5Var, z3, w73Var, (k93) obj2, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: s */
    public static final kb6 m12541s(r26 r26Var) {
        r26Var.getClass();
        return new kb6(r26Var.f29808d, new ob6(r26Var.f29805a, r26Var.f29806b), r26Var.f29809e, r26Var.f29812h, r26Var.f29807c);
    }

    /* JADX INFO: renamed from: t */
    public static final long m12542t(float[] fArr) {
        float f = 0.0f;
        int i = 0;
        float f2 = 0.0f;
        while (i < fArr.length) {
            int i2 = i + 1;
            f += fArr[i];
            i += 2;
            f2 += fArr[i2];
        }
        return xw2.m12326a(f / (fArr.length / 2), f2 / (fArr.length / 2));
    }

    /* JADX INFO: renamed from: u */
    public static final g48 m12543u(g48 g48Var, de7 de7Var) {
        g48Var.getClass();
        de7Var.getClass();
        if (!z14.m12812k(g48Var.mo536e(), j48.f15700d)) {
            return g48Var.mo3929h() ? m12543u(g48Var.mo537j(0), de7Var) : g48Var;
        }
        o99.m7833D(g48Var);
        return g48Var;
    }

    /* JADX INFO: renamed from: v */
    public static final void m12544v(ui5 ui5Var, p91 p91Var, bh1 bh1Var) {
        uj5 uj5Var = ui5Var.f35708g;
        uj5Var.getClass();
        ui5Var.f35710i.add(new ai1((zh1) uj5Var.m10724b(tt4.m10397w(zh1.class)), p91Var, bh1Var).mo307a());
    }

    /* JADX INFO: renamed from: w */
    public static boolean m12545w() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            iv2.m5315b();
            iv2 iv2VarM5315b = iv2.m5315b();
            iv2VarM5315b.m5318a();
            Context context = iv2VarM5315b.f15253a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (IllegalStateException unused2) {
            Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    /* JADX INFO: renamed from: x */
    public static final boolean m12546x(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: z */
    public static String m12547z(i41 i41Var) {
        StringBuilder sb = new StringBuilder(i41Var.size());
        for (int i = 0; i < i41Var.size(); i++) {
            byte bMo3921a = i41Var.mo3921a(i);
            if (bMo3921a == 34) {
                sb.append("\\\"");
            } else if (bMo3921a == 39) {
                sb.append("\\'");
            } else if (bMo3921a != 92) {
                switch (bMo3921a) {
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        sb.append("\\a");
                        break;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bMo3921a < 32 || bMo3921a > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo3921a >>> 6) & 3) + 48));
                            sb.append((char) (((bMo3921a >>> 3) & 7) + 48));
                            sb.append((char) ((bMo3921a & 7) + 48));
                        } else {
                            sb.append((char) bMo3921a);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: D */
    public abstract boolean mo9414D(int i);

    /* JADX INFO: renamed from: Q */
    public abstract y95 mo9415Q();

    /* JADX INFO: renamed from: y */
    public abstract boolean mo9416y(y95 y95Var);
}
