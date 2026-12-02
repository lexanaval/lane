package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class af3 implements Iterable, s64 {

    /* JADX INFO: renamed from: j */
    public static final af3 f691j = new af3(new String[0]);

    /* JADX INFO: renamed from: i */
    public final String[] f692i;

    public af3(String[] strArr) {
        strArr.getClass();
        this.f692i = strArr;
    }

    /* JADX INFO: renamed from: a */
    public final String m274a(String str) {
        String[] strArr = this.f692i;
        strArr.getClass();
        int length = strArr.length - 2;
        int iM12280o = xo4.m12280o(length, 0, -2);
        if (iM12280o > length) {
            return null;
        }
        while (!str.equalsIgnoreCase(strArr[length])) {
            if (length == iM12280o) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    /* JADX INFO: renamed from: c */
    public final List m275c(String str) {
        str.getClass();
        int size = size();
        List listUnmodifiableList = null;
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(qp4.m8852k(this, i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(qp4.m8854m(this, i));
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
        }
        return listUnmodifiableList == null ? wn2.f38991i : listUnmodifiableList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof af3) {
            return Arrays.equals(this.f692i, ((af3) obj).f692i);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f692i);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        ox5[] ox5VarArr = new ox5[size];
        for (int i = 0; i < size; i++) {
            ox5VarArr[i] = new ox5(qp4.m8852k(this, i), qp4.m8854m(this, i));
        }
        return new C0002a1(ox5VarArr, (byte) 1);
    }

    public final int size() {
        return this.f692i.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String strM8852k = qp4.m8852k(this, i);
            String strM8854m = qp4.m8854m(this, i);
            sb.append(strM8852k);
            sb.append(": ");
            if (ux9.m10828k(strM8852k)) {
                strM8854m = "██";
            }
            sb.append(strM8854m);
            sb.append("\n");
        }
        return sb.toString();
    }
}
