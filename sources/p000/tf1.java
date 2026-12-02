package p000;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tf1 implements tx0 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f33879i;

    /* JADX INFO: renamed from: j */
    public int f33880j;

    /* JADX INFO: renamed from: k */
    public Object f33881k;

    public tf1(ok1 ok1Var, int i) {
        this.f33879i = (byte) 13;
        tt4.m10387m(ok1Var);
        this.f33881k = ok1Var;
        this.f33880j = i;
    }

    /* JADX INFO: renamed from: h */
    public static tf1 m10273h(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        float f;
        float f2;
        Shader.TileMode tileMode;
        Object radialGradient;
        Shader.TileMode tileMode2;
        int i2;
        TypedArray typedArrayObtainStyledAttributes;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                String name = xml.getName();
                name.getClass();
                if (!name.equals("gradient")) {
                    if (name.equals("selector")) {
                        return new tf1(null, tc1.m10140b(resources, xml, attributeSetAsAttributeSet, theme).getDefaultColor(), (byte) 0);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                int[] iArr = vd7.f36916e;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0);
                float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayObtainAttributes.getFloat(8, 0.0f) : 0.0f;
                float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayObtainAttributes.getFloat(9, 0.0f) : 0.0f;
                float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayObtainAttributes.getFloat(10, 0.0f) : 0.0f;
                float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayObtainAttributes.getFloat(11, 0.0f) : 0.0f;
                float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayObtainAttributes.getFloat(3, 0.0f) : 0.0f;
                float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayObtainAttributes.getFloat(4, 0.0f) : 0.0f;
                int i3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? typedArrayObtainAttributes.getInt(2, 0) : 0;
                int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayObtainAttributes.getColor(0, 0) : 0;
                boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
                int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayObtainAttributes.getColor(7, 0) : 0;
                int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayObtainAttributes.getColor(1, 0) : 0;
                int i4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayObtainAttributes.getInt(6, 0) : 0;
                float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayObtainAttributes.getFloat(5, 0.0f) : 0.0f;
                typedArrayObtainAttributes.recycle();
                int depth = xml.getDepth() + 1;
                ArrayList arrayList = new ArrayList(20);
                float f10 = f9;
                ArrayList arrayList2 = new ArrayList(20);
                while (true) {
                    int next2 = xml.next();
                    f = f4;
                    if (next2 == 1) {
                        f2 = f5;
                        break;
                    }
                    int depth2 = xml.getDepth();
                    f2 = f5;
                    if (depth2 < depth && next2 == 3) {
                        break;
                    }
                    if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                        int[] iArr2 = vd7.f36917f;
                        if (theme == null) {
                            typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr2);
                            i2 = 0;
                        } else {
                            i2 = 0;
                            typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0);
                        }
                        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i2);
                        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(1);
                        if (!zHasValue || !zHasValue2) {
                            throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                        }
                        int color4 = typedArrayObtainStyledAttributes.getColor(0, 0);
                        float f11 = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
                        typedArrayObtainStyledAttributes.recycle();
                        arrayList2.add(Integer.valueOf(color4));
                        arrayList.add(Float.valueOf(f11));
                    }
                    f4 = f;
                    f5 = f2;
                }
                dz3 dz3Var = arrayList2.size() > 0 ? new dz3(arrayList2, arrayList) : null;
                if (dz3Var == null) {
                    dz3Var = z ? new dz3(color, color2, color3) : new dz3(color, color3);
                }
                if (i3 != 1) {
                    if (i3 != 2) {
                        int[] iArr3 = (int[]) dz3Var.f6937j;
                        float[] fArr = (float[]) dz3Var.f6938k;
                        if (i4 != 1) {
                            tileMode2 = i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                        } else {
                            tileMode2 = Shader.TileMode.REPEAT;
                        }
                        radialGradient = new LinearGradient(f3, f, f2, f6, iArr3, fArr, tileMode2);
                    } else {
                        radialGradient = new SweepGradient(f7, f8, (int[]) dz3Var.f6937j, (float[]) dz3Var.f6938k);
                    }
                } else {
                    if (f10 <= 0.0f) {
                        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
                    }
                    int[] iArr4 = (int[]) dz3Var.f6937j;
                    float[] fArr2 = (float[]) dz3Var.f6938k;
                    if (i4 != 1) {
                        tileMode = i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                    } else {
                        tileMode = Shader.TileMode.REPEAT;
                    }
                    radialGradient = new RadialGradient(f7, f8, f10, iArr4, fArr2, tileMode);
                }
                return new tf1(radialGradient, 0, (byte) 0);
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: renamed from: j */
    public static void m10274j(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = z14.m12820t(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() != 0) {
            Log.w("SupportSQLite", "deleting the database file: ".concat(str));
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception e) {
                Log.w("SupportSQLite", "delete failed: ", e);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m10275a(long j) {
        if (m10281g(j)) {
            return;
        }
        int i = this.f33880j;
        long[] jArrCopyOf = (long[]) this.f33881k;
        if (i >= jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(i + 1, jArrCopyOf.length << 1));
            this.f33881k = jArrCopyOf;
        }
        jArrCopyOf[i] = j;
        if (i >= this.f33880j) {
            this.f33880j = i + 1;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10276b(boolean z) throws ri0 {
        if (z) {
            return;
        }
        m10290u();
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final void m10277c() {
        int i = this.f33880j;
        this.f33880j = i + 1;
        if (i >= 10) {
            this.f33880j = 0;
            Iterator it = ((LinkedHashMap) this.f33881k).values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) it.next();
                if (arrayList.size() <= 1) {
                    qf7 qf7Var = (qf7) xb1.m12060k0(arrayList);
                    if ((qf7Var != null ? (oq3) qf7Var.f28712a.get() : null) == null) {
                        it.remove();
                    }
                } else {
                    int size = arrayList.size();
                    int i2 = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        int i4 = i3 - i2;
                        if (((qf7) arrayList.get(i4)).f28712a.get() == null) {
                            arrayList.remove(i4);
                            i2++;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        it.remove();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final char m10278d() throws ri0 {
        char cM10288s = m10288s();
        this.f33880j++;
        return cM10288s;
    }

    /* JADX INFO: renamed from: e */
    public final int m10279e() throws ri0 {
        String str = (String) this.f33881k;
        m10276b(Character.isDigit(m10288s()));
        int i = this.f33880j;
        int iCharAt = 0;
        while (i < str.length() && Character.isDigit(str.charAt(i))) {
            iCharAt = (iCharAt * 10) + (str.charAt(i) - '0');
            i++;
        }
        this.f33880j = i;
        return iCharAt;
    }

    /* JADX INFO: renamed from: f */
    public final void m10280f() {
        String str = (String) this.f33881k;
        while (this.f33880j < str.length() && vv6.m11133s(str.charAt(this.f33880j))) {
            this.f33880j++;
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m10281g(long j) {
        int i = this.f33880j;
        for (int i2 = 0; i2 < i; i2++) {
            if (((long[]) this.f33881k)[i2] == j) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.tx0
    /* JADX INFO: renamed from: i */
    public final up4 mo3120i(Uri uri) {
        return RunnableC0043b2.m830o(((tx0) this.f33881k).mo3120i(uri), new l75(this, (byte) 2), y82.f41511i);
    }

    /* JADX INFO: renamed from: k */
    public final void m10282k(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.f33881k;
        if (cArr.length <= i3) {
            int i4 = i << 1;
            if (i3 < i4) {
                i3 = i4;
            }
            this.f33881k = Arrays.copyOf(cArr, i3);
        }
    }

    @Override // p000.tx0
    /* JADX INFO: renamed from: l */
    public final up4 mo3122l(w45 w45Var) {
        up4 up4VarMo3122l = ((tx0) this.f33881k).mo3122l(w45Var);
        if (up4VarMo3122l == null) {
            return null;
        }
        return RunnableC0043b2.m830o(up4VarMo3122l, new l75(this, (byte) 2), y82.f41511i);
    }

    /* JADX INFO: renamed from: m */
    public final void m10283m(int i, p80 p80Var) {
        while (true) {
            int i2 = i >> 1;
            if (i2 == 0) {
                break;
            }
            p80 p80Var2 = ((p80[]) this.f33881k)[i2];
            p80Var2.getClass();
            if (z14.m12821u(0L, p80Var.f26941g - p80Var2.f26941g) <= 0) {
                break;
            }
            p80Var2.f26940f = i;
            ((p80[]) this.f33881k)[i] = p80Var2;
            i = i2;
        }
        ((p80[]) this.f33881k)[i] = p80Var;
        p80Var.f26940f = i;
    }

    /* JADX INFO: renamed from: n */
    public final y95 m10284n() throws ri0 {
        y95 y95VarM10286q = m10286q();
        while (true) {
            m10280f();
            Character chM10289t = m10289t();
            if (chM10289t == null || chM10289t.charValue() != 'a') {
                break;
            }
            m10278d();
            boolean z = false;
            m10276b(m10278d() == 'n');
            if (m10278d() == 'd') {
                z = true;
            }
            m10276b(z);
            y95VarM10286q = new rs6(y95VarM10286q, m10286q());
        }
        return y95VarM10286q;
    }

    @Override // p000.tx0
    /* JADX INFO: renamed from: o */
    public final up4 mo3125o(byte[] bArr) {
        return RunnableC0043b2.m830o(((tx0) this.f33881k).mo3125o(bArr), new l75(this, (byte) 2), y82.f41511i);
    }

    /* JADX INFO: renamed from: p */
    public final s04 m10285p() throws ri0 {
        m10280f();
        int iM10279e = m10279e();
        Character chM10289t = m10289t();
        if (chM10289t == null || chM10289t.charValue() != '.') {
            return new s04(iM10279e, iM10279e, 1);
        }
        m10278d();
        m10276b(m10278d() == '.');
        return new s04(iM10279e, m10279e(), 1);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003e  */
    /* JADX INFO: renamed from: q */
    public final vs6 m10286q() throws ri0 {
        ts6 ts6Var;
        Integer numValueOf;
        boolean z;
        m10280f();
        char cM10278d = m10278d();
        if (cM10278d == 'c') {
            ts6Var = ts6.f34617o;
        } else if (cM10278d == 'i') {
            ts6Var = ts6.f34612j;
        } else if (cM10278d == 'n') {
            ts6Var = ts6.f34611i;
        } else if (cM10278d == 't') {
            ts6Var = ts6.f34616n;
        } else if (cM10278d == 'e') {
            ts6Var = ts6.f34617o;
        } else if (cM10278d == 'f') {
            ts6Var = ts6.f34615m;
        } else if (cM10278d == 'v') {
            ts6Var = ts6.f34613k;
        } else {
            if (cM10278d != 'w') {
                m10290u();
                throw null;
            }
            ts6Var = ts6.f34614l;
        }
        m10280f();
        if (m10288s() == '%') {
            m10278d();
            m10280f();
            numValueOf = Integer.valueOf(m10279e());
        } else {
            numValueOf = null;
        }
        m10280f();
        char cM10288s = m10288s();
        if (cM10288s == '!') {
            m10278d();
            z = true;
            m10276b(m10278d() == '=');
        } else {
            if (cM10288s != '=') {
                m10290u();
                throw null;
            }
            m10278d();
            z = false;
        }
        ArrayList arrayListM13010J = zl5.m13010J(m10285p());
        while (true) {
            Character chM10289t = m10289t();
            if (chM10289t == null || chM10289t.charValue() != ',') {
                break;
            }
            m10278d();
            arrayListM13010J.add(m10285p());
        }
        return new vs6(ts6Var, numValueOf, z, (s04[]) arrayListM13010J.toArray(new s04[0]));
    }

    /* JADX INFO: renamed from: r */
    public final void m10287r(m33 m33Var, int i, int i2) {
        ((au2) this.f33881k).m613r(new ko8(m33Var), i, i2);
    }

    /* JADX INFO: renamed from: s */
    public final char m10288s() throws ri0 {
        Character chM10289t = m10289t();
        if (chM10289t != null) {
            return chM10289t.charValue();
        }
        m10290u();
        throw null;
    }

    /* JADX INFO: renamed from: t */
    public final Character m10289t() {
        String str = (String) this.f33881k;
        int i = this.f33880j;
        str.getClass();
        if (i < 0 || i >= str.length()) {
            return null;
        }
        return Character.valueOf(str.charAt(i));
    }

    public final String toString() {
        switch (this.f33879i) {
            case 3:
                return new String((char[]) this.f33881k, 0, this.f33880j);
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m10290u() throws ri0 {
        String str = (String) this.f33881k;
        int i = this.f33880j + 1;
        str.getClass();
        throw new ri0("Invalid syntax at position " + i + ": " + str);
    }

    /* JADX INFO: renamed from: v */
    public final void m10291v() {
        m81 m81Var = m81.f21004c;
        char[] cArr = (char[]) this.f33881k;
        m81Var.getClass();
        cArr.getClass();
        synchronized (m81Var) {
            int i = m81Var.f21006b;
            if (cArr.length + i < o00.f24620a) {
                m81Var.f21006b = i + cArr.length;
                m81Var.f21005a.addLast(cArr);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m10292w(long j) {
        int i = this.f33880j;
        int i2 = 0;
        while (i2 < i) {
            if (j == ((long[]) this.f33881k)[i2]) {
                int i3 = this.f33880j - 1;
                while (i2 < i3) {
                    long[] jArr = (long[]) this.f33881k;
                    int i4 = i2 + 1;
                    jArr[i2] = jArr[i4];
                    i2 = i4;
                }
                this.f33880j--;
                return;
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m10293x(p80 p80Var) {
        p80 p80Var2;
        int i = p80Var.f26940f;
        if (i == -1) {
            fr2.m3618q("Failed requirement.");
            return;
        }
        int i2 = this.f33880j;
        p80 p80Var3 = ((p80[]) this.f33881k)[i2];
        p80Var3.getClass();
        p80Var.f26940f = -1;
        ((p80[]) this.f33881k)[i2] = null;
        this.f33880j = i2 - 1;
        if (p80Var == p80Var3) {
            return;
        }
        int iM12821u = z14.m12821u(0L, p80Var3.f26941g - p80Var.f26941g);
        if (iM12821u == 0) {
            ((p80[]) this.f33881k)[i] = p80Var3;
            p80Var3.f26940f = i;
            return;
        }
        if (iM12821u >= 0) {
            m10283m(i, p80Var3);
            return;
        }
        while (true) {
            int i3 = i << 1;
            int i4 = i3 + 1;
            int i5 = this.f33880j;
            if (i4 > i5) {
                if (i3 > i5) {
                    break;
                }
                p80Var2 = ((p80[]) this.f33881k)[i3];
                p80Var2.getClass();
            } else {
                p80Var2 = ((p80[]) this.f33881k)[i3];
                p80Var2.getClass();
                p80 p80Var4 = ((p80[]) this.f33881k)[i4];
                p80Var4.getClass();
                if (z14.m12821u(0L, p80Var4.f26941g - p80Var2.f26941g) >= 0) {
                    p80Var2 = p80Var4;
                }
            }
            if (z14.m12821u(0L, p80Var2.f26941g - p80Var3.f26941g) <= 0) {
                break;
            }
            int i6 = p80Var2.f26940f;
            p80Var2.f26940f = i;
            ((p80[]) this.f33881k)[i] = p80Var2;
            i = i6;
        }
        ((p80[]) this.f33881k)[i] = p80Var3;
        p80Var3.f26940f = i;
    }

    /* JADX INFO: renamed from: y */
    public final void m10294y(x85 x85Var, oq3 oq3Var, Map map, long j) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f33881k;
        Object arrayList = linkedHashMap.get(x85Var);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(x85Var, arrayList);
        }
        ArrayList arrayList2 = (ArrayList) arrayList;
        qf7 qf7Var = new qf7(new WeakReference(oq3Var), map, j);
        if (arrayList2.isEmpty()) {
            arrayList2.add(qf7Var);
        } else {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                qf7 qf7Var2 = (qf7) arrayList2.get(i);
                if (j >= qf7Var2.f28714c) {
                    if (qf7Var2.f28712a.get() == oq3Var) {
                        arrayList2.set(i, qf7Var);
                        break;
                    } else {
                        arrayList2.add(i, qf7Var);
                        break;
                    }
                }
            }
        }
        m10277c();
    }

    /* JADX INFO: renamed from: z */
    public final void m10295z(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        m10282k(this.f33880j, length);
        str.getChars(0, str.length(), (char[]) this.f33881k, this.f33880j);
        this.f33880j += length;
    }

    public /* synthetic */ tf1(Object obj, int i, byte b) {
        this.f33879i = b;
        this.f33881k = obj;
        this.f33880j = i;
    }

    public /* synthetic */ tf1(byte b) {
        this.f33879i = b;
    }

    public tf1(int i, List list) {
        this.f33879i = (byte) 4;
        this.f33880j = i;
        this.f33881k = list;
    }

    public tf1() {
        this.f33879i = (byte) 9;
        this.f33881k = new LinkedHashMap();
    }

    public tf1(Context context) {
        this.f33879i = (byte) 1;
        this.f33881k = context;
        this.f33880j = -1;
    }

    public tf1(au2 au2Var, int i) {
        this.f33879i = (byte) 10;
        this.f33881k = au2Var;
        this.f33879i = (byte) 10;
        this.f33880j = i;
    }

    public tf1(ArrayList arrayList) {
        this.f33879i = (byte) 11;
        this.f33881k = arrayList;
    }

    public tf1(String str) {
        this.f33879i = (byte) 6;
        str.getClass();
        this.f33881k = str;
    }
}
